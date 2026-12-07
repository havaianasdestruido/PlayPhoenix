# Phase 01 — Source build (ECJ fix-to-zero)

## Goal

Compile the decompiled `sources/` tree with ECJ 4.6.1 (Java 8 level,
`android-29` bootclasspath) until the error count reaches **0**.

## Local harness

```bash
# source list
find sources -name '*.java' | LC_ALL=C sort > build/p01-sources.txt

# compile (the canonical invocation used throughout the phase)
java -jar /path/to/ecj-4.6.1.jar \
  -source 1.8 -target 1.8 \
  -bootclasspath /path/to/android-29.jar \
  -cp "http-legacy.jar:stubs/hidden-api-stubs.jar" \
  -d build/p01-classes \
  @build/p01-sources.txt > build/p01-ecj.log 2>&1
```

Error log parsing:

```python
import re
blocks = re.split(r'(?m)^\s*\d+\. ERROR in ', open('build/p01-ecj.log').read())[1:]
# each block: "<abs path> (at line N)" header, caret line, message line
```

**Rule:** line numbers in a log are invalidated by any line-inserting fix.
Re-run ECJ between passes and re-derive sites from the fresh log.

## Progress

| date | errors | notes |
|------|--------|-------|
| start | 12,957 | raw decompiled tree |
| mid | 8,093 → 3,645 → 2,441 | mega-batch cycles |
| now | **2,390** (syntax 0, 659 files) | see commit log |

Category snapshot (see `build/p01-ecj.log` for live values):
must-implement 123, duplicate 7, bound-mismatch 8, enclosing-instance 56,
unreachable 18, unhandled 0, syntax 0.

## What Phase 01 delivered

- `phoenix_*.xml` manifests, rewritten `R` references, 82,611 resources
- Class renames (F2: 9 `git mv`s + child/root package fixes), metalog
  section→enum conversions, dex-index-driven nested stubs
- 40+ decompiler enum artifacts rebuilt (class→enum, `$VALUES` gating)
- Ctor-widening, `new X(this){}` → `new X(){}` (172), toBuilder neuter (277)
- Unhandled-exception campaign: 74 → 0 (throws-add, wraps, sneaky rethrow)
- Guava covariant-bridge dedup, dup-field/param sweeps, unreachable-catch
  removals, catch-param renames (`e_caught`, `th` shadowing)
- junit `Throwables` sneaky rethrow; HEAD-splice repair playbook

## Recovery playbook

- `git checkout HEAD -- <file>` for badly damaged files, then re-apply
  the 1-2 tiny session fixes (wrap ×4 pattern).
- Method-level splice from `git show HEAD:<file>` when a region is damaged
  but the rest of the file carries session fixes — verify the splice keeps
  the following methods (`upgradeFrom97 must survive`).
- `scripts/phase01_jparse.py` for decl scanning; `phase01_inject_nested.py`
  for dex-index nested stubs; `phase01_recover.py` (field injection disabled).

## CI

`.github/workflows/phase01-ecj.yml` runs the harness on every push/PR:
gates on **syntax == 0**, publishes an error-count table to the step
summary, uploads `p01-ecj.log` as an artifact.

## Known remaining clusters (at 2,390)

1. **must-implement (123)** — anonymous classes / interface stubs missing
   methods (zze artifact, ActionMode/MenuItem, IMA queryId/eventId/…).
2. **enclosing-instance (56)** — `X.this` qualification in static or
   wrong-outer contexts (zzqe5, FragmentTransitionImpl3, FontCallback3…).
3. **bound-mismatch (8)** and **duplicate (7)** — one-off signature fixes.
4. **type-mismatch tail (~150)** — d.a→d.a.b9, null→int, byte[][],
   Common.Offer[], Map.Entry, FileInputStream→MediaPlayer, etc.
5. **unreachable (18)** — HEAD-restored regions (TDT 6, WebSocket 4, …);
   prefer `catch (Exception)` swap for last-catch over comment-out.
