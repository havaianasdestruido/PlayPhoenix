#!/usr/bin/env python3
"""Deterministically generate (or verify with --check) Phase 01 Gradle overlays.

All inputs come strictly from the checked-in Phase 00 snapshot under
`resources/`, `sources/**/R.java`, and `docs/phase00/public_only_symbols.tsv`.
The original snapshot trees are never modified by this script.

Generated files under `app/src/main/`:
  - AndroidManifest.xml
      AGP 8+ normalized manifest copied from resources/AndroidManifest.xml:
        * moves package / versionCode / versionName / compileSdk / uses-sdk to
          app/build.gradle (namespace + defaultConfig + compileSdk)
        * deduplicates the repeated <original-package android:name="com.android.music"/>
          (Phase 00 risk M-03)
        * preserves every component, permission, authority, intent-filter, and
          metadata element intact.
  - res/values/ids.xml
      Standalone <item type="id" name="..."/> entries from
      docs/phase00/public_only_symbols.tsv that are not already synthesized by
      AAPT2 from <enum>/<flag> definitions in resources/res/values*/attrs.xml.
  - res/values/layouts.xml
  - res/values-land/layouts.xml
  - res/values-large-land/layouts.xml
      Restores the JADX-dropped layout alias `nowplaying_art_page`
      (Phase 00 §6.4 / docs/phase00/public_only_symbols.tsv).
  - res/values/attrs_styleables.xml
      Losslessly recovers every <declare-styleable> block (including empty ones)
      from all sources/**/R.java files so AAPT2 generates real sorted int[]
      arrays and matching index constants without keeping legacy R.java files.
"""

from __future__ import annotations

import argparse
from collections import defaultdict
import csv
from pathlib import Path
import re
import sys
import xml.etree.ElementTree as ET

REPO_ROOT = Path(__file__).resolve().parent.parent
SRC_MANIFEST = REPO_ROOT / "resources" / "AndroidManifest.xml"
RES_ROOT = REPO_ROOT / "resources" / "res"
SOURCES_ROOT = REPO_ROOT / "sources"
PUBLIC_ONLY_TSV = REPO_ROOT / "docs" / "phase00" / "public_only_symbols.tsv"
APP_MAIN = REPO_ROOT / "app" / "src" / "main"


def build_manifest() -> str:
    raw = SRC_MANIFEST.read_text(encoding="utf-8")
    lines = raw.splitlines(keepends=True)
    out: list[str] = []
    seen_original_package = False
    removed_uses_sdk = False
    rewrote_manifest_tag = False

    for line in lines:
        stripped = line.strip()
        if stripped.startswith("<manifest ") and not rewrote_manifest_tag:
            expected_attrs = (
                'android:versionCode="82611"',
                'android:versionName="8.22.8261-1.P"',
                'android:compileSdkVersion="29"',
                'android:compileSdkVersionCodename="10"',
                'package="com.google.android.music"',
                'platformBuildVersionCode="29"',
                'platformBuildVersionName="10"',
            )
            rewritten = line
            for attr in expected_attrs:
                if attr not in rewritten:
                    raise RuntimeError(
                        f"Expected attribute {attr!r} missing in {SRC_MANIFEST}"
                    )
                rewritten = rewritten.replace(" " + attr, "")
            out.append(
                "<!-- Generated from resources/AndroidManifest.xml by "
                "scripts/generate_gradle_overlays.py.\n"
                "     Intentional AGP 8+ edits (Phase 01):\n"
                "       1. Removed package, versionCode, versionName, compileSdk*, "
                "platformBuild*, and <uses-sdk>\n"
                "          (now configured via namespace/compileSdk/defaultConfig in "
                "app/build.gradle).\n"
                "       2. Deduplicated repeated <original-package "
                "android:name=\"com.android.music\"/> (Phase 00 M-03).\n"
                "     All components, permissions, authorities, and intent-filters are "
                "preserved verbatim. -->\n"
            )
            out.append(rewritten)
            rewrote_manifest_tag = True
            continue

        if stripped == '<uses-sdk android:minSdkVersion="16" android:targetSdkVersion="28"/>':
            removed_uses_sdk = True
            continue

        if stripped == '<original-package android:name="com.android.music"/>':
            if seen_original_package:
                continue
            seen_original_package = True

        out.append(line)

    if not rewrote_manifest_tag:
        raise RuntimeError(f"Did not find <manifest ...> tag in {SRC_MANIFEST}")
    if not removed_uses_sdk:
        raise RuntimeError(f"Did not find expected <uses-sdk .../> in {SRC_MANIFEST}")
    if not seen_original_package:
        raise RuntimeError(f"Did not find <original-package .../> in {SRC_MANIFEST}")

    result = "".join(out)
    # Sanity-check XML well-formedness.
    ET.fromstring(result)
    return result


def collect_attr_enum_flag_names() -> set[str]:
    names: set[str] = set()
    for p in sorted(RES_ROOT.glob("values*/*.xml")):
        if p.name == "public.xml":
            continue
        root = ET.parse(p).getroot()
        for el in root.iter():
            if el.tag in ("enum", "flag") and "name" in el.attrib:
                names.add(el.attrib["name"])
    return names


def build_public_only_overlays() -> dict[Path, str]:
    enum_flag_names = collect_attr_enum_flag_names()
    standalone_ids: list[str] = []
    enum_flag_ids: list[str] = []
    layout_aliases: dict[str, list[tuple[str, str]]] = defaultdict(list)

    with PUBLIC_ONLY_TSV.open(encoding="utf-8", newline="") as fh:
        for row in csv.DictReader(fh, delimiter="\t"):
            rtype = row["type"]
            name = row["name"]
            if rtype == "id":
                if name in enum_flag_names:
                    enum_flag_ids.append(name)
                else:
                    standalone_ids.append(name)
            elif rtype == "layout" and row["kind"] == "jadx_dropped_alias":
                for part in row["arsc_targets"].split(";"):
                    part = part.strip()
                    cfg, target = [x.strip() for x in part.split("->", 1)]
                    layout_aliases[cfg].append((name, target))
            else:
                raise RuntimeError(f"Unhandled public_only_symbols row: {row}")

    standalone_ids.sort()
    enum_flag_ids.sort()

    ids_lines = [
        '<?xml version="1.0" encoding="utf-8"?>',
        "<!-- Generated by scripts/generate_gradle_overlays.py from "
        "docs/phase00/public_only_symbols.tsv.",
        f"     Materializes {len(standalone_ids)} standalone id symbols before "
        "excluding resources/res/values/public.xml.",
        f"     The other {len(enum_flag_ids)} public-only id symbols are already "
        "defined as <enum>/<flag> entries in attrs.xml",
        "     and are synthesized automatically by AAPT2 (duplicating them here "
        "would conflict). -->",
        "<resources>",
    ]
    for name in standalone_ids:
        ids_lines.append(f'    <item name="{name}" type="id" />')
    ids_lines.append("</resources>")
    ids_xml = "\n".join(ids_lines) + "\n"
    ET.fromstring(ids_xml)

    outputs: dict[Path, str] = {APP_MAIN / "res" / "values" / "ids.xml": ids_xml}

    for cfg, entries in sorted(layout_aliases.items()):
        dir_name = "values" if cfg == "default" else f"values-{cfg}"
        lines = [
            '<?xml version="1.0" encoding="utf-8"?>',
            "<!-- Generated by scripts/generate_gradle_overlays.py from "
            "docs/phase00/public_only_symbols.tsv.",
            f"     Restores JADX-dropped layout alias(es) for config '{cfg}'. -->",
            "<resources>",
        ]
        for name, target in sorted(entries):
            lines.append(f'    <item name="{name}" type="layout">{target}</item>')
        lines.append("</resources>")
        xml_str = "\n".join(lines) + "\n"
        ET.fromstring(xml_str)
        outputs[APP_MAIN / "res" / dir_name / "layouts.xml"] = xml_str

    return outputs


def build_styleables_xml() -> str:
    styleables: dict[str, tuple[str, ...]] = {}

    for p in sorted(SOURCES_ROOT.rglob("R.java")):
        txt = p.read_text(encoding="utf-8", errors="replace")
        m = re.search(
            r"public static final class styleable\s*\{(.*?)\n    \}", txt, re.S
        )
        if not m:
            continue
        body = m.group(1)

        arrays: dict[str, list[str]] = {}
        for name, vals in re.findall(
            r"public static final int\[\]\s+(\w+)\s*=\s*\{([^}]*)\};", body
        ):
            arrays[name] = [t.strip() for t in vals.split(",") if t.strip()]
        for name in re.findall(
            r"public static final int\[\]\s+(\w+)\s*=\s*new int\[0\];", body
        ):
            arrays[name] = []

        names_sorted = sorted(arrays, key=len, reverse=True)
        idx_map: dict[str, dict[int, str]] = defaultdict(dict)
        for iname, ival in re.findall(
            r"public static final int\s+(\w+)\s*=\s*(0x[0-9a-fA-F]+|\d+);", body
        ):
            owner = next(
                (n for n in names_sorted if iname.startswith(n + "_")), None
            )
            if owner is None:
                raise RuntimeError(f"Unmatched styleable index {iname} in {p}")
            idx_map[owner][int(ival, 0)] = iname[len(owner) + 1 :]

        for name, toks in arrays.items():
            resolved: list[str] = []
            for i, tok in enumerate(toks):
                if tok.startswith("android.R.attr."):
                    resolved.append("android:" + tok[len("android.R.attr.") :])
                elif "R.attr." in tok:
                    resolved.append(tok.split("R.attr.", 1)[1])
                elif re.fullmatch(r"\d+", tok):
                    suf = idx_map[name].get(i)
                    if not suf or not suf.startswith("android_"):
                        raise RuntimeError(
                            f"Cannot map platform attr {tok} in {p} {name}[{i}]"
                        )
                    resolved.append("android:" + suf[len("android_") :])
                else:
                    raise RuntimeError(
                        f"Unexpected token {tok!r} in {p} styleable {name}"
                    )
            attr_tuple = tuple(sorted(resolved))
            if name in styleables and styleables[name] != attr_tuple:
                raise RuntimeError(
                    f"Conflicting styleable {name}: {styleables[name]} vs {attr_tuple}"
                )
            styleables[name] = attr_tuple

    lines = [
        '<?xml version="1.0" encoding="utf-8"?>',
        "<!-- Generated by scripts/generate_gradle_overlays.py from all "
        "sources/**/R.java files.",
        f"     Recovers all {len(styleables)} <declare-styleable> blocks omitted by "
        "JADX (compile-time only in Android).",
        "     Attribute formats remain declared once in "
        "resources/res/values/attrs.xml; references below allow",
        "     AAPT2 to synthesize real sorted R.styleable.* int[] arrays and "
        "matching index constants. -->",
        "<resources>",
    ]
    for name in sorted(styleables):
        attrs = styleables[name]
        if not attrs:
            lines.append(f'    <declare-styleable name="{name}" />')
        else:
            lines.append(f'    <declare-styleable name="{name}">')
            for attr in attrs:
                lines.append(f'        <attr name="{attr}" />')
            lines.append("    </declare-styleable>")
    lines.append("</resources>")
    xml_str = "\n".join(lines) + "\n"
    ET.fromstring(xml_str)
    return xml_str


def build_merged_ldrtl_styles() -> str:
    """Merge values-ldrtl/styles.xml and values-ldrtl-v17/styles.xml.

    AGP's resource merger auto-adds the implicit -v17 qualifier to `values-ldrtl`
    (RTL layout direction was added in API 17), causing the 14 styles present in
    both AAPT1-split configs to collide. Every overlapping style in
    `values-ldrtl-v17/styles.xml` strictly extends its `values-ldrtl/styles.xml`
    counterpart with API 17 RTL attributes (paddingStart/End, marginStart/End,
    layoutDirection) and always wins on API 17+ at runtime.
    """
    base_path = RES_ROOT / "values-ldrtl" / "styles.xml"
    v17_path = RES_ROOT / "values-ldrtl-v17" / "styles.xml"

    styles: dict[str, ET.Element] = {}
    for src in (base_path, v17_path):
        root = ET.parse(src).getroot()
        for el in root:
            if el.tag != "style" or "name" not in el.attrib:
                raise RuntimeError(f"Unexpected element <{el.tag}> in {src}")
            styles[el.attrib["name"]] = el

    lines = [
        '<?xml version="1.0" encoding="utf-8"?>',
        "<!-- Generated by scripts/generate_gradle_overlays.py by merging",
        "     resources/res/values-ldrtl/styles.xml and resources/res/values-ldrtl-v17/styles.xml.",
        "     AGP normalizes `ldrtl` to implicit `-v17`; `values-ldrtl-v17` strictly supersedes",
        "     `values-ldrtl` on the 14 overlapping styles (adding API 17 start/end/layoutDirection",
        f"     items). All {len(styles)} unique RTL styles are preserved. -->",
        "<resources>",
    ]
    for name in sorted(styles):
        el = styles[name]
        parent = el.attrib.get("parent", "")
        children = list(el)
        if not children:
            lines.append(f'    <style name="{name}" parent="{parent}" />')
        else:
            lines.append(f'    <style name="{name}" parent="{parent}">')
            for item in children:
                iname = item.attrib["name"]
                itext = (item.text or "").replace("&", "&amp;").replace("<", "&lt;").replace(">", "&gt;")
                lines.append(f'        <item name="{iname}">{itext}</item>')
            lines.append("    </style>")
    lines.append("</resources>")
    xml_str = "\n".join(lines) + "\n"
    ET.fromstring(xml_str)
    return xml_str


def collect_expected_files() -> dict[Path, str]:
    files: dict[Path, str] = {
        APP_MAIN / "AndroidManifest.xml": build_manifest(),
        APP_MAIN / "res" / "values" / "attrs_styleables.xml": build_styleables_xml(),
        APP_MAIN / "res" / "values-ldrtl-v17" / "styles.xml": build_merged_ldrtl_styles(),
    }
    files.update(build_public_only_overlays())
    return files


def main(argv: list[str]) -> int:
    parser = argparse.ArgumentParser(description=__doc__)
    parser.add_argument(
        "--check",
        action="store_true",
        help="Verify checked-in overlay files match deterministic output without writing.",
    )
    args = parser.parse_args(argv)

    expected = collect_expected_files()
    if args.check:
        mismatches: list[str] = []
        for path, content in sorted(expected.items()):
            rel = path.relative_to(REPO_ROOT)
            if not path.exists():
                mismatches.append(f"MISSING {rel}")
            elif path.read_text(encoding="utf-8") != content:
                mismatches.append(f"DRIFT   {rel}")
        if mismatches:
            for m in mismatches:
                print(m, file=sys.stderr)
            print(
                "Run `python3 scripts/generate_gradle_overlays.py` to refresh.",
                file=sys.stderr,
            )
            return 1
        print(f"OK: {len(expected)} Gradle overlay files match deterministic output.")
        return 0

    for path, content in sorted(expected.items()):
        path.parent.mkdir(parents=True, exist_ok=True)
        path.write_text(content, encoding="utf-8")
        rel = path.relative_to(REPO_ROOT)
        print(f"WROTE {rel} ({len(content):,} bytes)")
    return 0


if __name__ == "__main__":
    raise SystemExit(main(sys.argv[1:]))
