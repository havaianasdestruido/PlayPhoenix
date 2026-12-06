# tools/phase00 — baseline analysis

`phase00_report.py` reads the decompilation snapshot and writes the PHASE 00
inventory:

```bash
python3 -m pip install -r tools/phase00/requirements.txt
python3 tools/phase00/phase00_report.py --write        # docs/phase-00/*
python3 tools/phase00/phase00_report.py                # JSON to stdout
python3 tools/phase00/phase00_report.py --no-parse     # skip javalang pass
```

Guarantees:

* **read-only** over `sources/`, `resources/` and `bin/` — the original snapshot
  is never modified;
* every figure in `docs/phase-00/PHASE_00_INVENTORY.md` is recomputed, so the
  inventory cannot drift from the tree;
* without `androguard` the APK/DEX sections are reported as skipped instead of
  failing, and the working-tree checks still run;
* exits non-zero only on a real error (missing manifest, unparsable input).

Checks performed: git state, APK provenance (hash/zip/DEX/signature/manifest
metadata), JAR-digest verification against the original APK, decompiler marker
census, stub inventory grouped by class and by startup/library/playback scope,
source↔DEX class coverage, import/namespace census, resource definition /
reference / id / duplicate / nine-patch / XML integrity, checked-in `R.java` vs
`public.xml`, manifest component resolution against the original DEX, text
manifest vs original binary manifest, assets/keystore provenance, and a
`javalang` parse pass that separates "invalid Java" from "invalid because of
JADX constructs".
