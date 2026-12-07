#!/usr/bin/env python3
"""Materialize the app-owned resources that JADX's public.xml/R.java hid.

Run with --check to validate the committed Phase 01 resource inputs, or with no
arguments to regenerate them from the frozen Phase 00 symbol inventory and
JADX's app R.java. The script intentionally updates only the small, named
resource files and never rewrites the decoded resource tree wholesale.
"""
from __future__ import annotations

import argparse
import csv
import re
from pathlib import Path

ROOT = Path(__file__).resolve().parents[1]
VALUES = ROOT / "resources/res/values"
PUBLIC = VALUES / "public.xml"
IDS = VALUES / "phase01_public_ids.xml"
R_JAVA = ROOT / "sources/com/google/android/music/R.java"
STYLEABLES = VALUES / "phase01_app_styleables.xml"
ALIASES = {
    "values/phase01_layout_alias.xml": "@layout/nowplaying_art_page_regular",
    "values-land/phase01_layout_alias.xml": "@layout/nowplaying_art_page_mutant",
    "values-large-land/phase01_layout_alias.xml": "@layout/nowplaying_art_page_regular",
}
STYLEABLE_NAMES = {
    "HeaderActionButton", "KeepOnView", "MultiRowClusterView",
    "PlayCardViewGroup", "PlayPauseImages", "SimpleArtView",
    "StateListPlayButton", "SubscriptionUpsellView", "TouchDelagate",
    "VectorEnabledTextView",
}


def expected_ids() -> str:
    with (ROOT / "docs/phase00/public_only_symbols.tsv").open(encoding="utf-8", newline="") as f:
        rows = list(csv.DictReader(f, delimiter="\t"))
    ids = sorted(row["name"] for row in rows if row["type"] == "id")
    if len(ids) != 296 or len(set(ids)) != 296:
        raise ValueError(f"Expected 296 unique public-only IDs, found {len(ids)}")
    body = "\n".join(f'    <item type="id" name="{name}"/>' for name in ids)
    return '<?xml version="1.0" encoding="utf-8"?>\n<resources>\n' + body + "\n</resources>\n"


def expected_styleables() -> str:
    source = R_JAVA.read_text(encoding="utf-8")
    arrays: dict[str, list[str]] = {}
    for name, raw in re.findall(r"public static final int\[\] (\w+) = \{([^}]*)\};", source):
        arrays[name] = [part.strip() for part in raw.split(",") if part.strip()]
    constants: dict[str, dict[int, str]] = {}
    for styleable, member, raw_index in re.findall(
        r"public static final int (\w+?)_(\w+?) = 0x([0-9a-fA-F]+);", source
    ):
        constants.setdefault(styleable, {})[int(raw_index, 16)] = member
    blocks: list[str] = []
    for name in sorted(STYLEABLE_NAMES):
        if name not in arrays:
            raise ValueError(f"Missing app styleable array {name} in {R_JAVA}")
        members = constants.get(name, {})
        lines = [f'    <declare-styleable name="{name}">']
        for index, value in enumerate(arrays[name]):
            attr = members.get(index)
            if attr is None:
                raise ValueError(f"Missing styleable member {name}[{index}]")
            if value.startswith("168") or value.startswith("0x00000000"):
                # Framework attributes have the android_ prefix in R.styleable.
                if attr.startswith("android_"):
                    attr_name = attr[len("android_"):]
                else:
                    # R.java renders framework attr constants as their public ID;
                    # use the historical member name as the authoritative mapping.
                    attr_name = attr[len("android_"):] if attr.startswith("android_") else attr
                lines.append(f'        <attr name="android:{attr_name}"/>')
            elif value.startswith("R.attr."):
                lines.append(f'        <attr name="{value[len("R.attr."):]}"/>')
            else:
                raise ValueError(f"Unrecognized attribute {value!r} in {name}")
        lines.append("    </declare-styleable>")
        blocks.append("\n".join(lines))
    return '<?xml version="1.0" encoding="utf-8"?>\n<resources>\n' + "\n".join(blocks) + "\n</resources>\n"


def expected_alias(target: str) -> str:
    return ('<?xml version="1.0" encoding="utf-8"?>\n<resources>\n'
            f'    <item type="layout" name="nowplaying_art_page">{target}</item>\n'
            '</resources>\n')


def outputs() -> dict[Path, str | None]:
    result: dict[Path, str | None] = {IDS: expected_ids(), STYLEABLES: expected_styleables(), PUBLIC: None}
    for rel, target in ALIASES.items():
        result[ROOT / "resources/res" / rel] = expected_alias(target)
    return result


def stale_paths() -> list[Path]:
    stale = []
    for path, content in outputs().items():
        is_current = (not path.exists()) if content is None else (
            path.exists() and path.read_text(encoding="utf-8") == content
        )
        if not is_current:
            stale.append(path)
    return stale


def main() -> int:
    parser = argparse.ArgumentParser()
    parser.add_argument("--check", action="store_true", help="check, do not write")
    args = parser.parse_args()
    changes = stale_paths()
    if not args.check:
        for path in changes:
            content = outputs()[path]
            if content is None:
                path.unlink(missing_ok=True)
            else:
                path.parent.mkdir(parents=True, exist_ok=True)
                path.write_text(content, encoding="utf-8")
    if args.check and changes:
        print("Phase 01 resource materialization is stale:")
        for path in changes:
            print(f"  {path.relative_to(ROOT)}")
        return 1
    if changes and not args.check:
        print("Updated:")
        for path in changes:
            print(f"  {path.relative_to(ROOT)}")
    elif args.check:
        print("Phase 01 resources are materialized and current.")
    return 0


if __name__ == "__main__":
    raise SystemExit(main())
