# PHASE 00 Baseline — Index and Traceability

**Phase:** PHASE 00 — *Establish a reproducible baseline* (`PLAN.md` lines 23–42)  
**Baseline commit:** `33a516d88c0c4c1490ebc37a6491a1042535b9f9` (`main`)  
**Snapshot:** Google Play Music **8.22.8261-1.P** (`versionCode 82611`, `minSdk 16`, `targetSdk 28`, `compileSdk 29`), APKMirror universal APK decompiled with **JADX (≥ 1.3.0, ≤ 1.5.0; likely 1.4.x)**.  
**Original APK SHA-256:** `472eb568f6dc618dbfe8837d885888c98b7d25db8e775f0b87fabe5b61a6bb01`

> **Phase 00 boundary:** this phase establishes and verifies the baseline **only**. No Gradle files,
> build fixes, source repairs, or root `README.md` (explicitly deferred by `PLAN.md` to project setup)
> are introduced here. `bin/`, `resources/`, and `sources/` are **byte-for-byte unchanged**.

---

## Documents in this baseline

| Document | Contents |
|---|---|
| [`01-inventory-and-provenance.md`](01-inventory-and-provenance.md) | Repository layout & file counts, Git history/state, APK metadata & Google signing cert, Blaze/GMS build metadata, decompiler identification & version bounds, byte-level APK vs `resources/` comparison, class-level DEX vs `sources/` reconciliation, reproducible-vs-generated file contract, and **planned build path** |
| [`02-dependencies-and-runtime-surface.md`](02-dependencies-and-runtime-surface.md) | Full Android/Google dependency inventory: framework APIs & behavioral risks, Support-28 / AndroidX / `android.arch` hybrid boundary, GMS 10.2.98 / Firebase / GSF, closed-source internal Google UI & protos, Guava/protobuf-lite/ExoPlayer/Jackson/Volley/OkHttp/IMA, JUnit-in-prod, `R` / `BuildConfig` / AutoValue / AIDL, reflection & hidden APIs, native libraries (none), assets/truststore/embedded tokens, and minimal offline dependency closure |
| [`03-compile-and-runtime-risks.md`](03-compile-and-runtime-risks.md) | Prioritized P0/P1/P2 compile & runtime risk register: all 15 syntax-broken files, 330 `Method not decompiled` stubs (89 app, with DEX instruction counts and critical-path mapping), 87 import collisions (5 in app), missing non-SDK types, 417 method-collision warnings, JADX rename/constructor hazards, `.stop` command gap, first-run/two-process/FGS risks, and recommended Phase 01→02 fix order |
| [`04-resource-and-manifest-audit.md`](04-resource-and-manifest-audit.md) | Resource layout (305 dirs, 1,694 XMLs, 0 malformed), reference closure, default-config coverage, `public.xml`/ARSC/`R.java` ID analysis, exact AAPT2 blockers with file:line citations (62 unescaped apostrophes, 10 `%` URI-template formats, `?0x1000001`, ms-rMY `%`), manifest audit (129 components, processes `:main`/`:ui`, launcher alias, missing `READ_EXTERNAL_STORAGE`, 2 stripped services, duplicate `<original-package>`, misplaced `BIND_JOB_SERVICE`, 6 implicit `exported` components, 26 permissions, providers/metadata) |
| [`05-local-playback-acceptance.md`](05-local-playback-acceptance.md) | Agreed **`LP-01`** acceptance flow (Offline Cold Launch → Local Songs Browse → Real-Service Play → Pause/Stop), traced `:ui`/`:main` call graph, `MediaStore` import filter contract, synthetic copyright-free audio fixture spec, emulator/permission/pre-state setup, step-by-step assertions & timeouts, unit/instrumentation/CI test architecture, and Phase 02 handoff checklist |
| [`generated/snapshot-audit.json`](generated/snapshot-audit.json) | Machine-readable output of the read-only audit tool (every count, failing file/line, stub→DEX match, collision list, apostrophe list, format error, manifest component/process table) |

---

## Traceability: `PLAN.md` PHASE 00 work items

| `PLAN.md` PHASE 00 work item | Status | Where satisfied |
|---|---|---|
| Record repository layout, tracked files, original APK/decompilation provenance, package/version metadata, manifest components, resource layout, and current Git state | ✅ Complete | `01` §1–3 (layout, 11,104 files, 5-commit history, APK/cert/Blaze provenance); `04` §1 & §4 (305 res dirs, 129 components + app/backupAgent); JSON `git`, `apk`, `resources.manifest` |
| Identify exact decompiler/toolchain if recoverable; compare decompiled resources and Java sources against included DEX/APK; keep original snapshot available; do not overwrite as build output | ✅ Complete | `01` §4 (JADX fingerprint evidence, exact version bounds `1.3.0–1.5.0`, honest note that exact patch is not recorded); `01` §5 (12 identical + 2 CRLF-only + 132 AXML-decoded common files; 1,807/1,807 non-XML res byte-identical; 16,684 DEX classes reconciled to 7,587 Java files + 72 `$$Lambda` + 1 alias; 329/330 stubs mapped to concrete DEX bodies); `.gitignore` + `--verify-snapshot-commit` |
| Inventory all Android and Google-specific dependencies: framework APIs, AndroidX/support libraries, Google Play services, generated `R`/`BuildConfig` classes, embedded vendor code, reflection, native libraries, and resources/assets required at runtime | ✅ Complete | `02` §1–7 (every package group with file/stub/error counts, app import matrix, 6 non-SDK + 88 Apache HTTP types, 55 `Class.forName` / 145 `getMethod` / 54 `getDeclaredMethod`, 41 `R.java` + 320 app `R` imports, 0 `BuildConfig` refs, 0 `.so`/JNI, `google.jks` verified as 70 public CA certs / 0 private keys, 5 embedded API/backup keys flagged) |
| Produce compile-risk list from decompiler artifacts: `UnsupportedOperationException("Method not decompiled")`, missing/invalid constructs, package-private API use, synthetic/decompiler-generated classes, incompatible Android APIs | ✅ Complete | `03` §1–6 (R-01…R-14; all 15 syntax errors with line/snippet; all 89 app stubs listed/grouped with critical-path DEX sizes; all 5 app import collisions; all JADX WARN categories counted; `C$$AutoValue_MixDescriptor` mismatch; package-private/synthetic accessor notes; API 23/24/26/28/31/34 risk table) |
| Verify resource and manifest consistency (referenced resources exist, duplicate/invalid declarations, exported-component requirements, permissions, application class, launch activity, process names) | ✅ Complete | `04` §1–5 (0 malformed XML, 0 missing app resources except `?0x1000001` JADX artifact, 81/81 manifest refs have defaults, 127/129 components verified in DEX hierarchy, M-1…M-5 manifest defects with exact lines, `:main`/`:ui` split, `TopLevelActivity` alias → `HomeActivity`, 26 permissions audited) |
| Define smallest real end-to-end local-playback scenario and identify app screens, services, permissions, and test fixture needed | ✅ Complete | `05` §1–7 (`LP-01` named flow, full traced call graph, `AllTracksFragment` → `PlaybackClient` → `playback2.MusicPlaybackService` → `MediaPlayerController`, synthetic 12 s sine MP3/WAV fixture with `IS_MUSIC=1` + ID3 tags, `READ_EXTERNAL_STORAGE` + `TutorialViewed2` preconditions, broadcast/`MediaControllerCompat` assertions) |
| Add a short `README.md` later in the project setup | ⏭️ Explicitly deferred | `PLAN.md` schedules root `README.md` for project setup (Phase 01/03), not Phase 00 |

---

## Traceability: `PLAN.md` PHASE 00 exit criteria

1. **"A checked-in inventory/risk note identifies what is present, what is missing, and the planned build path."**  
   ✅ **Present:** complete, self-consistent decompilation of `8.22.8261-1.P` — 16,684 DEX classes / 119,749 methods,
   3,094 file resources (all non-XML byte-identical to APK), 474-element manifest matching the APK, 0 native libs.
   **Missing / broken for building:** no Gradle project/wrapper/CI; 15 Java syntax errors; 330 stubbed methods
   (89 app, including `MusicContentProvider.query` and `MediaStoreImporter.importAudioFiles`); 87 import collisions;
   non-SDK/Apache-HTTP compile deps; AAPT2 string/attr errors; missing `READ_EXTERNAL_STORAGE`; 2 dead manifest
   services; unhandled `PlaybackClient.stop()` action; closed-source internal Google libs (`com.google.android.play`,
   `bind`, Skyjam/Innerjam protos) and Google's signing key cannot be obtained from Maven/secrets.
   **Planned build path:** `01` §6 + `02` §3/§7 + `03` §7 (JDK 17 + AGP 8.1/8.2 + `compileSdk 29` / `minSdk 16` /
   `targetSdk 28`, Java 8, multidex, `org.apache.http.legacy`, reviewable `git mv`/mapped staging with pinned
   transform script, exclude `R.java`/`public.xml`/JUnit-in-main, resolve Support-28 vs pre-2023 AndroidX boundary,
   re-decompile broken classes from `bin/og` with pinned JADX verified against DEX).
2. **"The original sources/resources remain intact and reproducible build inputs are distinguishable from generated files."**  
   ✅ `bin/`, `resources/`, `sources/` Git tree OIDs equal `33a516d` exactly; root `.gitignore` separates
   Gradle/IDE/build/APK outputs from source inputs (preserving `!bin/og/*.apk`); `01` §1 defines the input vs
   generated contract; `tools/baseline/audit_snapshot.py` enforces both Git OIDs and content SHA-256 digests.
3. **"A named local-playback acceptance flow and test approach are agreed before build fixes begin."**  
   ✅ **`LP-01` — Offline Cold Launch → Local Songs Browse → Real-Service Play → Pause/Stop** is fully specified
   in `05` with exact screens, processes, permissions, fixture, observable state/position assertions, negative
   assertions, timeouts, and Phase 02 unit + Phase 03 emulator CI test design.

---

## How to reproduce this baseline audit (read-only)

Requires **Python 3.11+** and `git` (no JDK, Android SDK, `aapt2`, or `jadx` needed).

```bash
# 1. Create an isolated environment outside build outputs
python3 -m venv /tmp/phase00-venv
/tmp/phase00-venv/bin/pip install -r tools/baseline/requirements.txt

# 2. Audit the current working tree (fails non-zero on any drift from Phase 00)
/tmp/phase00-venv/bin/python tools/baseline/audit_snapshot.py

# 3. Optional: stricter framework import resolution with an API 29 android.jar
/tmp/phase00-venv/bin/python tools/baseline/audit_snapshot.py --android-jar /path/to/android-29/android.jar

# 4. Re-verify the pristine baseline snapshot directly from Git history
#    (works even after Phase 01 relocates sources/resources into app/)
/tmp/phase00-venv/bin/python tools/baseline/audit_snapshot.py \
    --verify-snapshot-commit 33a516d88c0c4c1490ebc37a6491a1042535b9f9

# 5. Regenerate docs/baseline/generated/snapshot-audit.json (only writes under docs/baseline/generated/)
/tmp/phase00-venv/bin/python tools/baseline/audit_snapshot.py --write-report
```

Runtime on 2 CPU cores: **~47 seconds**. All reads of `bin/`, `resources/`, and `sources/` are strictly
read-only; `--verify-snapshot-commit` extracts into a `tempfile.TemporaryDirectory()` that is deleted on exit.

### Snapshot content digests (aggregate SHA-256 over `relpath\0file_sha256\n`)

| Tree | Files | Bytes | Content SHA-256 |
|---|---:|---:|---|
| `bin` | 1 | 15,921,930 | `0e72f9e65ef1c7e70e15b7cf800c39ebd859cb74d11ddc846f46b30177c14b93` |
| `resources` | 3,515 | 30,223,087 | `4e05fcaecb32dbf2942a3c70295b1c88b7be9fbfdd37b246736cc38d4a117019` |
| `sources` | 7,587 | 46,221,796 | `ef244a4a999637f986dc03b0f0c11733a18ef00ed33cd5f09472ff2aa1d1a6d0` |
