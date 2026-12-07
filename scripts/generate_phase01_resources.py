#!/usr/bin/env python3
"""Deterministically materialize AGP-compatible resources and manifest for Phase 01.

Reads the immutable/reference JADX outputs without mutating resources/ or sources/:
  - docs/phase00/public_only_symbols.tsv ->
      app/src/main/res/values/ids.xml (public-only <item type="id"/> declarations)
      app/src/main/res/values{,-land,-large-land}/layouts.xml (nowplaying_art_page aliases)
  - sources/com/google/android/music/R.java ->
      app/src/main/res/values/styleables.xml (148 <declare-styleable> blocks)
  - resources/AndroidManifest.xml ->
      app/src/main/AndroidManifest.xml (AGP 8 namespace/DSL header + M-03 dedup)

Usage:
    python3 scripts/generate_phase01_resources.py          # write/update files
    python3 scripts/generate_phase01_resources.py --check  # fail if out of date
"""

from __future__ import annotations

import argparse
import csv
from pathlib import Path
import re
import sys

REPO_ROOT = Path(__file__).resolve().parent.parent
PUBLIC_ONLY_TSV = REPO_ROOT / "docs" / "phase00" / "public_only_symbols.tsv"
MUSIC_R_JAVA = REPO_ROOT / "sources" / "com" / "google" / "android" / "music" / "R.java"
ORIG_MANIFEST = REPO_ROOT / "resources" / "AndroidManifest.xml"
APP_MAIN = REPO_ROOT / "app" / "src" / "main"

HEADER_COMMENT = (
    "<!-- Generated deterministically by scripts/generate_phase01_resources.py.\n"
    "     Do not edit by hand; update the generator and re-run. -->\n"
)


def build_public_only_files() -> dict[Path, str]:
    ids: list[str] = []
    layout_aliases: dict[str, list[tuple[str, str]]] = {}

    with PUBLIC_ONLY_TSV.open(encoding="utf-8", newline="") as f:
        for row in csv.DictReader(f, delimiter="\t"):
            rtype = row["type"].strip()
            name = row["name"].strip()
            if rtype == "id":
                ids.append(name)
            elif rtype == "layout":
                targets_raw = row["arsc_targets"].strip()
                for part in targets_raw.split(";"):
                    part = part.strip()
                    if not part:
                        continue
                    cfg, target = [x.strip() for x in part.split("->", 1)]
                    folder = "values" if cfg == "default" else f"values-{cfg}"
                    layout_aliases.setdefault(folder, []).append((name, target))
            else:
                raise ValueError(f"Unexpected public-only resource type: {rtype!r} ({name})")

    out: dict[Path, str] = {}

    id_lines = [
        '<?xml version="1.0" encoding="utf-8"?>\n',
        HEADER_COMMENT,
        "<!-- Materializes 296 id symbols that existed only as <public> pins in\n"
        "     resources/res/values/public.xml (Phase 00 §6.4) so public.xml can be\n"
        "     excluded from AAPT2 input without losing R.id.* constants. -->\n",
        "<resources>\n",
    ]
    for name in sorted(ids):
        id_lines.append(f'    <item name="{name}" type="id" />\n')
    id_lines.append("</resources>\n")
    out[APP_MAIN / "res" / "values" / "ids.xml"] = "".join(id_lines)

    for folder, entries in sorted(layout_aliases.items()):
        lines = [
            '<?xml version="1.0" encoding="utf-8"?>\n',
            HEADER_COMMENT,
            "<!-- Restores layout aliases dropped by JADX from binary resources.arsc\n"
            "     (Phase 00 §6.4: nowplaying_art_page). -->\n",
            "<resources>\n",
        ]
        for name, target in sorted(entries):
            lines.append(f'    <item name="{name}" type="layout">{target}</item>\n')
        lines.append("</resources>\n")
        out[APP_MAIN / "res" / folder / "layouts.xml"] = "".join(lines)

    return out


def build_styleables_xml() -> str:
    text = MUSIC_R_JAVA.read_text(encoding="utf-8")
    match = re.search(r"public static final class styleable \{(.*?)\n    \}", text, re.S)
    if not match:
        raise RuntimeError(f"Could not locate styleable inner class in {MUSIC_R_JAVA}")
    body = match.group(1)

    arrays: dict[str, list[str]] = {}
    for am in re.finditer(
        r"public static final int\[\]\s+(\w+)\s*=\s*(?:\{([^}]*)\}|new int\[0\]);",
        body,
    ):
        name = am.group(1)
        raw = am.group(2)
        if raw is None:
            arrays[name] = []
        else:
            arrays[name] = [x.strip() for x in raw.split(",") if x.strip()]

    indices: dict[str, int] = {}
    for im in re.finditer(
        r"public static final int\s+(\w+)\s*=\s*(0x[0-9a-fA-F]+|\d+);",
        body,
    ):
        indices[im.group(1)] = int(im.group(2), 0)

    sorted_names = sorted(arrays.keys(), key=len, reverse=True)
    slots: dict[str, dict[int, str]] = {name: {} for name in arrays}
    for iname, idx in indices.items():
        owner = None
        for aname in sorted_names:
            if iname.startswith(aname + "_"):
                owner = aname
                break
        if owner is None:
            raise RuntimeError(f"Unmatched styleable index constant: {iname} = {idx}")
        suffix = iname[len(owner) + 1 :]
        if idx in slots[owner]:
            raise RuntimeError(f"Duplicate slot {idx} in styleable {owner}")
        slots[owner][idx] = suffix

    lines = [
        '<?xml version="1.0" encoding="utf-8"?>\n',
        HEADER_COMMENT,
        f"<!-- Reconstructs all {len(arrays)} <declare-styleable> blocks ({len(indices)} attribute slots)\n"
        "     omitted by JADX (compile-time only in resources.arsc) from\n"
        "     sources/com/google/android/music/R.java (Phase 00 §6.3 #8 & §6.4).\n"
        "     Top-level attribute formats remain declared in resources/res/values/attrs.xml. -->\n",
        "<resources>\n",
    ]
    for aname in sorted(arrays.keys()):
        vals = arrays[aname]
        if not vals:
            lines.append(f'    <declare-styleable name="{aname}" />\n')
            continue
        lines.append(f'    <declare-styleable name="{aname}">\n')
        for idx, val in enumerate(vals):
            if idx not in slots[aname]:
                raise RuntimeError(f"Missing index constant for {aname}[{idx}] ({val})")
            suffix = slots[aname][idx]
            if val.startswith(("R.attr.", "com.google.android.music.R.attr.")):
                attr_name = val.split(".")[-1]
                if attr_name != suffix:
                    raise RuntimeError(
                        f"Attribute mismatch in {aname}[{idx}]: {val} vs {suffix}"
                    )
                lines.append(f'        <attr name="{attr_name}" />\n')
            elif val.startswith("android.R.attr."):
                attr_name = val.split(".")[-1]
                lines.append(f'        <attr name="android:{attr_name}" />\n')
            else:
                ival = int(val, 0)
                if not (0x01010000 <= ival <= 0x0101FFFF) or not suffix.startswith("android_"):
                    raise RuntimeError(
                        f"Unexpected numeric attr in {aname}[{idx}]: {val} ({suffix})"
                    )
                attr_name = suffix[len("android_") :]
                lines.append(f'        <attr name="android:{attr_name}" />\n')
        lines.append("    </declare-styleable>\n")
    lines.append("</resources>\n")
    return "".join(lines)


def build_agp_manifest() -> str:
    orig_lines = ORIG_MANIFEST.read_text(encoding="utf-8").splitlines(keepends=True)
    out_lines: list[str] = []
    seen_orig_pkg = False
    removed_uses_sdk = False
    rewrote_manifest_tag = False

    for line in orig_lines:
        if line.startswith("<manifest "):
            if rewrote_manifest_tag:
                raise RuntimeError("Multiple <manifest> opening tags found")
            out_lines.append(
                "<!-- Derived from resources/AndroidManifest.xml for AGP 8 compatibility:\n"
                "     - package/versionCode/versionName/compileSdkVersion/minSdk/targetSdk moved to app/build.gradle.\n"
                "     - Duplicate <original-package android:name=\"com.android.music\"/> removed (Phase 00 M-03).\n"
                "     All components, permissions, intent-filters, providers, and process names are preserved. -->\n"
            )
            out_lines.append('<manifest xmlns:android="http://schemas.android.com/apk/res/android">\n')
            rewrote_manifest_tag = True
            continue
        if "<uses-sdk " in line:
            removed_uses_sdk = True
            continue
        if '<original-package android:name="com.android.music"/>' in line:
            if seen_orig_pkg:
                continue
            seen_orig_pkg = True
        out_lines.append(line)

    if not rewrote_manifest_tag or not removed_uses_sdk or not seen_orig_pkg:
        raise RuntimeError(
            f"Unexpected AndroidManifest.xml structure: "
            f"manifest={rewrote_manifest_tag} uses_sdk={removed_uses_sdk} orig_pkg={seen_orig_pkg}"
        )
    return "".join(out_lines)


def main() -> int:
    parser = argparse.ArgumentParser(description=__doc__)
    parser.add_argument(
        "--check",
        action="store_true",
        help="Verify generated files match without modifying disk.",
    )
    args = parser.parse_args()

    expected = build_public_only_files()
    expected[APP_MAIN / "res" / "values" / "styleables.xml"] = build_styleables_xml()
    expected[APP_MAIN / "AndroidManifest.xml"] = build_agp_manifest()

    if args.check:
        mismatches: list[str] = []
        for path, content in sorted(expected.items()):
            rel = path.relative_to(REPO_ROOT).as_posix()
            if not path.exists():
                mismatches.append(f"MISSING  {rel}")
            elif path.read_text(encoding="utf-8") != content:
                mismatches.append(f"DIFF     {rel}")
        if mismatches:
            for m in mismatches:
                print(m, file=sys.stderr)
            return 1
        print(f"OK  {len(expected)} generated Phase 01 resource/manifest files match deterministically.")
        return 0

    for path, content in sorted(expected.items()):
        path.parent.mkdir(parents=True, exist_ok=True)
        path.write_text(content, encoding="utf-8")
        print(f"WROTE  {path.relative_to(REPO_ROOT).as_posix()} ({len(content)} bytes)")
    return 0


if __name__ == "__main__":
    raise SystemExit(main())
