#!/usr/bin/env python3
"""PHASE 01 R-reference rewriter (stdlib only, idempotent).

AGP/AAPT2 generate exactly one ``R`` class for the app namespace
``com.google.android.music``.  The 40 decompiled *library* ``R.java`` files
(``sources/**/R.java`` except the app's own) are excluded from compilation, so
every source reference to a library ``R`` must point at the single generated
class instead:

1. qualified references  ``<libpkg>.R.<type>.<name>``
   -> ``com.google.android.music.R.<type>.<name>``
2. single-type imports   ``import <libpkg>.R[.<inner>];``
   -> ``import com.google.android.music.R[.<inner>];``
3. files whose package is exactly one of the excluded ``R`` packages (or any
   non-app package) that use bare ``R.<type>.<name>`` without importing ``R``
   get ``import com.google.android.music.R;`` inserted after ``package``.
4. exact duplicate ``import com.google.android.music.R...;`` lines are
   collapsed to one (rewrites can make two imports identical).

Only text matching a known decompiled ``R`` package is touched; ``R.java``
files themselves are left untouched (they remain audit/provenance inputs and
are excluded from the Gradle source set instead).

Usage:
    python3 scripts/phase01_rewrite_r_refs.py [--dry-run]
"""
from __future__ import annotations

import argparse
import re
import sys
from pathlib import Path

REPO_ROOT = Path(__file__).resolve().parent.parent
SOURCES = REPO_ROOT / "sources"
APP_R_PKG = "com.google.android.music"

R_TYPES = (
    "anim|animator|array|attr|bool|color|dimen|drawable|id|integer|interpolator|"
    "layout|menu|mipmap|plurals|raw|string|style|styleable|xml"
)
BARE_R_RE = re.compile(rf"(?<![\w.$])R\.(?:{R_TYPES})\.")
IMPORT_RE = re.compile(r"^import\s+([\w.]+)\.R(?:\.(\w+))?\s*;\s*$")


def r_packages() -> list[str]:
    pkgs = set()
    for p in SOURCES.rglob("R.java"):
        m = re.search(r"^package\s+([\w.]+)\s*;", p.read_text(errors="replace"), re.M)
        if m:
            pkgs.add(m.group(1))
    pkgs.discard(APP_R_PKG)
    return sorted(pkgs)


def rewrite_file(path: Path, pkgs: list[str], dry: bool) -> tuple[bool, dict[str, int]]:
    txt = path.read_text(encoding="utf-8", errors="replace")
    orig = txt
    stats = {"qualified": 0, "import": 0, "added_import": 0, "deduped": 0}

    # R.java files are excluded from compilation and kept byte-stable as
    # audit/provenance inputs; only non-R sources are rewritten.
    if path.name == "R.java":
        return False, stats

    # 1. qualified <libpkg>.R. references
    pkg_alt = "|".join(re.escape(p) for p in pkgs)
    qual_re = re.compile(rf"(?<![\w.])({pkg_alt})\.R\.")
    txt, n_q = qual_re.subn(f"{APP_R_PKG}.R.", txt)
    stats["qualified"] = n_q

    # 2. imports of library R (class or inner)
    imp_re = re.compile(rf"^import\s+(?:{pkg_alt})\.R(\.\w+)?\s*;\s*$", re.M)
    txt, n_i = imp_re.subn(lambda m: f"import {APP_R_PKG}.R{m.group(1) or ''};", txt)
    stats["import"] = n_i

    # 3. bare R usage without an R class import in a non-app package
    if BARE_R_RE.search(txt) and not re.search(
        rf"^import\s+{re.escape(APP_R_PKG)}\.R\s*;\s*$", txt, re.M
    ):
        m = re.search(r"^package\s+[\w.]+\s*;\s*$", txt, re.M)
        pkg_m = re.search(r"^package\s+([\w.]+)\s*;", txt, re.M)
        pkg = pkg_m.group(1) if pkg_m else ""
        if pkg != APP_R_PKG:
            insert = f"import {APP_R_PKG}.R;\n"
            if m:
                end = m.end()
                # place directly after the package statement
                nl = txt.find("\n", end - 1)
                pos = (nl + 1) if nl != -1 else end
                txt = txt[:pos] + insert + txt[pos:]
            else:
                txt = insert + txt
            stats["added_import"] = 1

    # 4. collapse exact duplicate generated R imports
    seen: set[str] = set()
    out_lines = []
    for line in txt.splitlines(keepends=True):
        im = IMPORT_RE.match(line.strip())
        if im and im.group(1) == APP_R_PKG:
            key = line.strip()
            if key in seen:
                stats["deduped"] += 1
                continue
            seen.add(key)
        out_lines.append(line)
    txt = "".join(out_lines)

    changed = txt != orig
    if changed and not dry:
        path.write_text(txt, encoding="utf-8")
    return changed, stats


def main(argv: list[str] | None = None) -> int:
    ap = argparse.ArgumentParser(description=__doc__)
    ap.add_argument("--dry-run", action="store_true")
    args = ap.parse_args(argv)
    pkgs = r_packages()
    print(f"library R packages: {len(pkgs)}")
    totals = {"files": 0, "qualified": 0, "import": 0, "added_import": 0, "deduped": 0}
    for p in sorted(SOURCES.rglob("*.java")):
        changed, st = rewrite_file(p, pkgs, args.dry_run)
        if changed or any(st.values()):
            totals["files"] += 1
            for k in totals:
                if k in st:
                    totals[k] += st[k]
    mode = "would change" if args.dry_run else "changed"
    print(
        f"{mode} {totals['files']} files: "
        f"{totals['qualified']} qualified refs, {totals['import']} imports rewritten, "
        f"{totals['added_import']} imports added, {totals['deduped']} duplicates collapsed"
    )
    return 0


if __name__ == "__main__":
    sys.exit(main())
