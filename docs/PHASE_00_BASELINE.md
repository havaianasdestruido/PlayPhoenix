# PHASE 00 — Baseline Inventory, Risk Register, and Local-Playback Acceptance Plan

**Status:** Complete (Phase 00 exit criteria satisfied; build has not been attempted yet)  
**Source snapshot commit:** `33a516d88c0c4c1490ebc37a6491a1042535b9f9` (`main` before Phase 00)  
**Audit command (stdlib only, ~13 s):** `python3 scripts/phase00_audit.py --strict-snapshot`  
**Optional full Java grammar audit (~25 s):** `python3 scripts/phase00_audit.py --strict-snapshot --javalang`  
**Baseline result:** **42 PASS / 0 FAIL** (stdlib, `--strict-snapshot`); **43 PASS / 0 FAIL** with `--javalang`; **40 PASS / 0 FAIL** in non-strict repair mode

This document is the Phase 00 deliverable required by [`PLAN.md`](../PLAN.md#phase-00--establish-a-reproducible-baseline). Every count below was measured programmatically against the original APK, `resources/`, and `sources/` by `scripts/phase00_audit.py` (and upstream JADX tag comparison via the GitHub API), not estimated from directory names.

---

## Table of contents

1. [How to reproduce the audit](#1-how-to-reproduce-the-audit)
2. [Repository layout & Git state](#2-repository-layout--git-state)
3. [Original APK provenance & signing metadata](#3-original-apk-provenance--signing-metadata)
4. [Decompiler / toolchain identification](#4-decompiler--toolchain-identification)
5. [Full APK ↔ `resources/` ↔ DEX comparison](#5-full-apk--resources--dex-comparison)
6. [Resource inventory & consistency](#6-resource-inventory--consistency)
7. [Manifest inventory & consistency](#7-manifest-inventory--consistency)
8. [Android, Google & third-party dependency inventory](#8-android-google--third-party-dependency-inventory)
9. [Compile-risk & runtime-risk register](#9-compile-risk--runtime-risk-register)
10. [Planned Phase 01 build path (present / missing / planned)](#10-planned-phase-01-build-path-present--missing--planned)
11. [Smallest real E2E local-playback scenario (`OFFLINE_LOCAL_PLAYBACK_V1`)](#11-smallest-real-e2e-local-playback-scenario-offline_local_playback_v1)
12. [Phase 00 exit-criteria checklist](#12-phase-00-exit-criteria-checklist)

---

## 1. How to reproduce the audit

No JDK, Android SDK, or third-party Python packages are needed for the default audit:

```sh
# Regenerate/verify the deterministic 440 Hz test fixture
python3 scripts/generate_fixture.py --check

# Phase 00 frozen-baseline gate (fails if original snapshot files or trees changed)
python3 scripts/phase00_audit.py --strict-snapshot

# Optional: parse all 7,587 Java files with javalang (requires `pip install javalang`)
python3 scripts/phase00_audit.py --strict-snapshot --javalang

# Unit tests for the auditor parsers/matchers/ratchets and fixture generator (~1 s, 13 tests)
python3 -m unittest discover -s tests -v

# Emit machine-readable JSON metrics (stdout stays human-readable PASS/INFO lines)
python3 scripts/phase00_audit.py --strict-snapshot --json /tmp/phase00-report.json
```

Generated / checked-in audit artifacts:

| Artifact | Purpose |
| --- | --- |
| `docs/phase00/baseline-checksums.json` | SHA-256 of 6 **immutable** reference files (original APK, `classes.dex`, `classes2.dex`, `CERT.RSA`, `build-data.properties`, `android-support-multidex.version.txt`), the WAV fixture, plus frozen Phase 00 tree digests for `PLAN.md`, `resources/AndroidManifest.xml`, `resources/assets`, `resources/res`, `sources`. |
| `docs/phase00/decompiler_stubs.tsv` | All **330** `throw new UnsupportedOperationException("Method not decompiled: ...")` rows: `file`, `line`, `bucket`, `startup_library_playback_candidate`, `dex_verification`, `method`. Re-verified on every run (`--write-stubs` refreshes it). |
| `docs/phase00/public_only_symbols.tsv` | All **297** resource symbols (296 `id`s + 1 `layout` alias) that exist **only** as `<public>` pins in `values/public.xml` because JADX omitted their value definitions, with exact ARSC alias targets. Must be materialized before removing `public.xml` (`--write-public-only` refreshes it). |

Flag semantics:
- **Without `--strict-snapshot`** (Phase 01–03 ongoing work): immutable reference files still hard-fail if modified; mutable-tree hash drift is reported as `INFO` so documented repairs under `resources/` and `sources/` are allowed; known baseline defect counts become **downward ratchets** (fixing syntax errors, UOE stubs, missing manifest classes, `exported` gaps, or public-only symbols passes; introducing new ones fails; intentional vendor-source removal for Maven replacement is reported as `INFO`).
- **With `--strict-snapshot`** (Phase 00 gate / `main` baseline check until Phase 01 lands): any change to `resources/`, `sources/`, or `PLAN.md` fails, `git status --porcelain` must show zero changes under `bin/`, `resources/`, `sources/`, or `PLAN.md`, and both TSV manifests must match the frozen snapshot byte-for-byte.

Sandbox limitation observed during Phase 00: this workspace has Python 3.11, `openssl`, `unzip`, and `gh`, but **no `java`/`javac`, Android SDK, `aapt`/`aapt2`, `apktool`, or `jadx` binaries**. Therefore DEX/ARSC/AXML decoding in `phase00_audit.py` is implemented directly against the published Dalvik DEX 035 and Android chunked binary XML / resource-table formats (stdlib only). Real `aapt2 link`, `javac`, D8/R8, lint, and emulator execution are **Phase 01–03** gates and are not claimed as executed here.

---

## 2. Repository layout & Git state

### 2.1 Git history (unshallowed from `origin/main`)

```
33a516d  Add recovery plan (PLAN.md)              <- Phase 00 base
94adb5d  (pre-plan commit on main)
356d538  wrong ver.. oops                        <- replaced 8.13 APK with 8.22.8261-1.P
c131410  apk                                     <- initial APK upload (8.13, superseded)
962d7f7  init
```

Notes:
- At `33a516d`, `main` tracks **11,104 files**, all mode `100644` (no symlinks, no executables, no Git LFS, no submodules).
- GitHub PR #1 (ImgBot, merged earlier as `dd26371f`) is **not an ancestor** of current `main` — history was rewritten/re-uploaded afterward (`git merge-base` with PR #1 head is empty). Current `resources/res/` files must be treated as the authoritative snapshot, not the ImgBot branch.
- PR #2 (`94adb5d` → `33a516d`) added `PLAN.md`.
- Working tree before Phase 00 was clean. Phase 00 adds only `README.md`, `.gitignore`, `docs/**`, `scripts/**`, and `tests/**`.

### 2.2 Layout at base commit `33a516d`

| Path | Files | Bytes | Role / mutability policy |
| --- | ---: | ---: | --- |
| `PLAN.md` | 1 | 11,181 | Authoritative recovery plan & release gates. |
| `bin/og/com.google.android.music_8.22.8261-1.P-82611_minAPI16(nodpi)_apkmirror.com.apk` | 1 | 15,921,930 | **Immutable** original reference APK. Never overwritten by Gradle (`build/`, `out/` ignored in `.gitignore`). |
| `resources/AndroidManifest.xml` | 1 | 56,717 | Decoded AXML manifest (593 lines). Phase 01 app manifest input. |
| `resources/res/` | 3,498 | 11,461,028 | Decoded resources across **305** directories. Phase 01 `res` input. |
| `resources/assets/` | 5 | 9,309 | 2 XML configs + 2 DIAL CA certs + 1 cert README. Phase 01 `assets` input. |
| `resources/classes.dex` | 1 | 9,997,872 | **Immutable** byte-exact primary DEX reference (`dex 035`). |
| `resources/classes2.dex` | 1 | 8,239,764 | **Immutable** byte-exact secondary DEX reference (`dex 035`). |
| `resources/META-INF/` | 4 | 385,522 | `CERT.RSA` (1,580), `CERT.SF` (191,937), `MANIFEST.MF` (191,846) (v1 JAR signature, not valid for a rebuilt APK) + 2 Java SPI files (39 + 120 B). |
| `resources/build-data.properties` | 1 | 1,052 | Upstream **GMS Core** Blaze build metadata (not app/decompiler config). |
| `resources/android-support-multidex.version.txt` | 1 | 53 | Upstream multidex version marker (git `802420556e424ddb3ca499b49cb9d27daf3927bf`). |
| `resources/com/google/api/client/googleapis/google.jks` | 1 | 71,764 | Legacy upstream Google API client JKS bundled in the APK. **Reference only — never used as a project keystore.** |
| `resources/org/codehaus/jackson/impl/VERSION.txt` | 1 | 6 | Jackson 1.x version marker (`1.9.4`). |
| `sources/` | 7,587 | 46,221,796 | JADX-decompiled Java (app + statically embedded vendor libraries). Repaired in Phases 01–02. |

Build inputs vs. generated/reference files:
- **Build inputs (after Phase 01 mapping):** `sources/**/*.java` (minus `R.java`, which AGP generates), `resources/AndroidManifest.xml`, `resources/res/`, `resources/assets/`, selected non-signing classpath resources.
- **Reference only (never compile into the output APK):** `bin/og/*.apk`, `resources/classes*.dex`, `resources/META-INF/CERT.*`, `resources/META-INF/MANIFEST.MF`.
- **Generated (never committed):** `.gradle/`, `**/build/`, `local.properties`, D8/R8 DEX, signed/aligned APKs/AABs, merged manifests, generated `R`/`BuildConfig`. Covered by the new `.gitignore`.

---

## 3. Original APK provenance & signing metadata

| Field | Value |
| --- | --- |
| Filename | `com.google.android.music_8.22.8261-1.P-82611_minAPI16(nodpi)_apkmirror.com.apk` |
| Package | `com.google.android.music` |
| `versionName` | `8.22.8261-1.P` |
| `versionCode` | `82611` |
| `compileSdkVersion` | `29` |
| `minSdkVersion` | `16` (Android 4.1) |
| `targetSdkVersion` | `28` (Android 9) |
| Size | `15,921,930` bytes |
| SHA-256 | `472eb568f6dc618dbfe8837d885888c98b7d25db8e775f0b87fabe5b61a6bb01` |
| ZIP entries | `3,112` |
| Signing schemes | **v1 JAR signing** (`META-INF/CERT.{RSA,SF}`, `MANIFEST.MF`) **+ v2 APK Signing Block** (`0x7109871a` ID present in Central Directory pre-block) |
| X.509 Subject / Issuer | `CN=Android, OU=Android, O=Google Inc., L=Mountain View, ST=California, C=US` (self-signed Google Android app cert) |
| Cert validity | `2008-08-21` → `2036-01-07` |
| Cert signature algorithm | `md5WithRSAEncryption` (RSA 2048) |
| Cert SHA-256 fingerprint | `F0:FD:6C:5B:41:0F:25:CB:25:C3:B5:33:46:C8:97:2F:AE:30:F8:EE:74:11:DF:91:04:80:AD:6B:2D:60:DB:83` |

Provenance caveats:
- The filename carries an `apkmirror.com` label, but the repo contains no download receipt, distribution license, or original source drop. The APK is an authentic Google-signed release binary (signature structure intact), not an open-source release.
- `resources/build-data.properties` says `build-label: gms-core_9.1_SDK_RC07`, `build-target: //java/com/google/android/gmscore/integ:minigms_release`, Blaze client `blaze.google3-...`. This belongs to the **bundled Play services SDK**, **not** to the app's own build system and **not** to JADX.
- **Install/upgrade consequence:** a locally debug-signed PlayPhoenix APK cannot update-install over the Google-signed APK (`INSTALL_FAILED_UPDATE_INCOMPATIBLE`), and any component protected by Google-signature checks (Cast/DIAL certs, Play services broker checks, app-indexing token checks) will see a different signing certificate. Emulator acceptance must install on a fresh profile (or `adb uninstall com.google.android.music` first).

---

## 4. Decompiler / toolchain identification

No `jadx` CLI command line or `README` from the decompilation run is preserved in Git, so the tool was fingerprinted from embedded diagnostics:

1. Every file header uses JADX format (`/* loaded from: classes.dex */` / `classes2.dex`), with `/* JADX WARN: ... */`, `/* JADX INFO: ... */`, `/* renamed from: ... */`, and `/* JADX ERROR: JadxRuntimeException in pass: ... */`.
2. The four JADX error stack traces contain exact upstream source line numbers:
   - `jadx.core.codegen.ClassGen.addMethod(ClassGen.java:306)` / `272` / `372`
   - `jadx.core.codegen.MethodGen.addFallbackIns(MethodGen.java:222)` / `167`
   - `jadx.core.dex.visitors.InitCodeVariables.run(InitCodeVariables.java:107)`
   - `jadx.core.dex.visitors.ssa.SSATransform.renameVar(SSATransform.java:...)` / `jadx.core.dex.visitors.InitCodeVariables.setCodeVarType` / `SSAVar.java:227`
3. Comparing upstream `skylot/jadx` tags `v1.0.0`–`v1.5.2` via `gh api`:
   - **Tags `v1.4.5`, `v1.4.6`, and `v1.4.7` match every frame line number exactly.**
   - `git compare v1.4.5...v1.4.7` shows **zero changes** to those four Java files between `1.4.5` and `1.4.7`, so the exact patch release cannot be narrowed further from stack traces alone.
   - Earlier (≤1.4.4) and later (≥1.5.0) releases shift those line numbers.
4. Manifest/resources are JADX-decoded from binary AXML/ARSC (proven by JADX's characteristic `$avd_*` filename renames for Android `@android:animator/...` references and inline scalar emission — see §6).

**Conclusion:** JADX **1.4.5–1.4.7** (JDK 9+ generation, default two-pass decompilation with method rename collision fallback), CLI flags unrecorded. If re-decompilation is ever needed for an unrecoverable method, pin **JADX 1.4.7** for reproducibility, optionally compare against a modern JADX build for individual methods, and write new outputs to a scratch directory — never over `bin/og/` or over the tracked `sources/` baseline.

---

## 5. Full APK ↔ `resources/` ↔ DEX comparison

All **3,112** APK ZIP entries are accounted for (`apk.every_res_zip_entry_is_an_arsc_file_target` + `apk.all_non_res_payload_files_accounted_for` + DEX/manifest checks):

| APK entry group | Count | Comparison against `resources/` |
| --- | ---: | --- |
| `classes.dex` | 1 | **Byte-identical**, SHA-256 `70f6e65bebe12a5f734f1123794b2beb0b12a4a61cc0d8ef1d6ad029aca7ae6c` |
| `classes2.dex` | 1 | **Byte-identical**, SHA-256 `9350a71d24127e366fc5baee556f00ef0a2289dd603e5c4180f633fa33ca3c17` |
| `AndroidManifest.xml` | 1 | Binary AXML decoded by the auditor and compared semantically against decoded XML: **0 unexplained differences** |
| `resources.arsc` | 1 | Compiled resource table (present only inside the APK, as expected); all 7,203 `0x7f` IDs, 1,552 file keys, 5,651 value keys decoded |
| `res/*` | 3,094 | All 3,094 ZIP paths are exact ARSC file targets (0 diff). Decoded into 3,498 `resources/res/*` files (the extra 404 files are `values*` XML extracted from ARSC). |
| Non-`res` payload — byte-exact | 10 | `META-INF/CERT.RSA`, 2 `META-INF/services/*`, `android-support-multidex.version.txt`, `build-data.properties`, `assets/dial/certs/{README,sonos-root--ca-new.crt,sonos-root-ca.crt}`, `com/google/api/client/googleapis/google.jks`, `org/codehaus/jackson/impl/VERSION.txt` |
| Non-`res` payload — CRLF→LF normalized | 2 | `META-INF/MANIFEST.MF`, `META-INF/CERT.SF` (JADX writes text with LF; line content identical) |
| Non-`res` payload — XML re-indented | 2 | `assets/MusicClients.xml`, `assets/config.xml` (same XML tree/text; JADX pretty-printer formatting & trailing newline) |
| Orphan / missing / mismatched files | **0** | — |

DEX structure (`dex 035`, both primary and secondary):

| Metric | `classes.dex` | `classes2.dex` | Total |
| --- | ---: | ---: | ---: |
| Class definitions | 8,615 | 8,069 | **16,684** |
| Cross-DEX duplicate class definitions | — | — | **0** |
| Concrete (non-abstract, non-native) method definitions | — | — | **88,174** |
| Native (`JNI`) methods / `.so` entries / `System.loadLibrary` calls | — | — | **0** |

Java ↔ DEX traceability:
- 7,587 top-level Java files → 7,587 non-nested DEX class definitions (**7,537** direct descriptor match + **50** matched via JADX `/* renamed from: <binary> */` comments, out of 2,541 total `renamed from` comments including nested classes).
- **0** package-vs-directory mismatches; **0** duplicate top-level types.
- The remaining **9,097** DEX class definitions are all nested/anonymous/synthetic classes (`Outer$Inner`, `Outer$1`, lambdas/access helpers) contained inside those Java files.
- All **330** `"Method not decompiled"` stubs resolve to a concrete DEX method body: 283 exact signature match, 44 after normalizing JADX inner-class names, 3 via renamed/nested class mapping.

---

## 6. Resource inventory & consistency

### 6.1 Resource table (`resources.arsc`, package `0x7f`)

**7,203** unique resource IDs across **444** type chunks (exact `arsc_keys_by_type`, summing to 7,203):

| Type | IDs | Type | IDs | Type | IDs |
| --- | ---: | --- | ---: | --- | ---: |
| `dimen` | 1,131 | `drawable` | 947 | `anim` | 52 |
| `string` | 1,127 | `color` | 559 | `plurals` | 15 |
| `id` | 981 | `layout` | 393 | `bool` | 14 |
| `style` | 956 | `integer` | 56 | `animator` | 13 |
| `attr` | 925 | — | — | `interpolator` | 13 |
| `xml` | 10 | `mipmap` | 4 | `array` | 3 |
| `menu` | 2 | `raw` | 2 | `styleable` | **0** (compile-time only) |

Every ID is decoded directly from `resources.arsc` type/chunk entries, not inferred from XML.

### 6.2 Decoded `resources/res/` files by folder type (3,498 files, 305 dirs)

| Folder type | Files | Folder type | Files |
| --- | ---: | --- | ---: |
| `drawable*` | 2,194 | `anim*` | 56 |
| `layout*` | 646 | `mipmap*` | 22 |
| `values*` | 404 | `interpolator*` | 16 |
| `color*` | 129 | `animator*` | 15 |
| — | — | `xml*` | 12 |
| — | — | `menu*` | 2 (`download_fragment.xml`, `home_activity.xml`) |
| — | — | `raw*` | 2 (`gtm_default_container_v1`, `licenses.html`) |

### 6.3 Verified consistency checks (all PASS)

1. **XML well-formedness:** all **1,691** `res/**/*.xml` files parse with `xml.etree.ElementTree`.
2. **ARSC coverage:** **1,552** file keys decoded (including 6 JADX `$avd_*` renames where the APK referenced `@android:animator/...` / platform AVD resources) and **5,651** non-file value keys decoded; **0** missing.
3. **Qualifier directories:** all **305** decoded directory qualifiers exist; **0** missing. Special case verified in ARSC: `color-watch` exists only as inline scalar color configs (JADX emitted them into `values-watch/colors.xml`), so no `color-watch/` directory is required; directories are required wherever ARSC stores a `res/` file path.
4. **Duplicates / collisions / AAPT naming:** **0** duplicate value definitions per configuration, **0** filename collisions per config, **0** invalid AAPT filenames (lowercase `[a-z0-9_.]`).
5. **`R.java` ↔ ARSC:** **27,989** non-`styleable` fields across **41** `R.java` files match ARSC IDs after style `.`↔`_` normalization and the 6 `$avd_*` renames. (`styleable` arrays/indices are flattened differently by AAPT2 and are excluded from ID equality.)
6. **Local reference resolution:** **10,741** `@type/name` / `?attr` references in XML, **948** `<style parent="...">` parents, **3,594** `R.<type>.<name>` references in Java, and **43** local resource references in `AndroidManifest.xml` all resolve against ARSC and against the on-disk symbol table (once the 297 public-only symbols below are accounted for). **0** private `@*android:` references.
7. **On-disk symbol accounting (excluding `values/public.xml`):** **6,906** symbols are genuinely defined on disk (1,552 file stems + 4,669 value definitions + 685 `@+id/` declarations in layouts/menus), and **297** exist **only** in `values/public.xml` → 6,906 + 297 = **7,203** (100% accounted for).
8. **Styleable recoverability:** **0** `<declare-styleable>` blocks exist in `res/values` (JADX omits compile-time-only styleables), but all **1,156** `int[]` arrays / **10,695** entries across **27** `R.java` files map to known local attrs or **139** platform attrs (`0x01010000`–`0x01010585`) with **0** unresolved attrs and **0** out-of-range index constants (longest-prefix array-name matching).
9. **Custom views & fragments in layouts:** **158** custom `<com...View>` / `<view class=...>` classes and **2** `<fragment>` classes all exist in DEX.

### 6.4 Resource risks for Phase 01

| Risk | Evidence | Planned handling |
| --- | --- | --- |
| **`values/public.xml` cannot be naively deleted** | 7,203 `<public>` pins. **296 `id`s** (view-tag keys `BindAdapter_*`, `BoundItemDecoration_*`, keycodes `ALT`/`SHIFT`/`META`/`FUNCTION`, etc.) have **neither** `<item type="id">` in `values/` **nor** any `@+id/` occurrence in XML — referenced by Java `setTag(R.id...)` / `setId(R.id...)`. Plus **1 dropped layout alias**: `layout/nowplaying_art_page` (default & large-land → `@layout/nowplaying_art_page_regular`; land → `@layout/nowplaying_art_page_mutant`), inflated at `ui/NowPlayingArtPageFragment.java:126`. | **Blocker if ignored:** deleting `public.xml` breaks AAPT2 link on 297 symbols; keeping `public.xml` without values leaves `nowplaying_art_page` as an empty pinned ID → runtime `Resources.NotFoundException` on Now Playing art page. Phase 01 must first materialize `values/ids.xml` (296 `<item type="id">` entries) and `values{,-land,-large-land}/` `<item type="layout" name="nowplaying_art_page">` aliases from `docs/phase00/public_only_symbols.tsv`, then remove `public.xml`. Auditor ratchets `public_only` count → 0. |
| **Missing `<declare-styleable>` blocks** | **85** non-`R.java` files reference `R.styleable.*`: 34 `android.support`, 18 `material`, 16 other `com.google.android.*` (`play`, `libraries.bind`, `flowlayoutmanager`), **11 app (`com.google.android.music`)**, 4 `androidx`, 1 `gms`, 1 `com.mobeta.android.dslv` (counted in `other:com`). | Replacing support/Material/AndroidX/GMS with Maven AARs restores their `R.styleable` from AAR `attrs.xml`. For app-owned (`com.google.android.music.R.styleable`) and any in-tree library styleables, generate `<declare-styleable>` XML from `R.java` `int[]` arrays + index constants (verified 100% recoverable in §6.3 #8) before deleting `R.java`. |
| 6 `$avd_*` ARSC keys → already normalized on disk | ARSC keys `$avd_hide_password__0..2` / `$avd_show_password__0..2` were written by JADX as `drawable-v21/res_0x7f08000{0..5}_avd_*.xml`, with matching `@drawable/res_0x7f08000*` XML refs and `R.drawable.res_0x7f08000*` fields; **0** Java callers outside `R.java` reference the inner 6 directly (only `avd_hide_password`/`avd_show_password`). | **No action needed** — all filenames on disk already satisfy `[a-z0-9_]`. Replacing design/Material with Maven AARs may shadow them harmlessly. |
| 104 unqualified `<vector>` drawables | `minSdkVersion 16`, native `VectorDrawable` only API 21+ | Set `vectorDrawables.useSupportLibrary = true` in `defaultConfig` and keep AppCompat vector inflation; audit `app:srcCompat` vs `android:src` on API <21 if tested there. |
| 51 empty `<resources/>` files | JADX emits empty `values-*` files for configs whose values were fully inlined | Harmless to AAPT2; optionally prune empty files during Phase 01 cleanup. |
| Resource-name shrinker / minify | Not configured yet | Keep `minifyEnabled false` for initial debug and release recovery until all reflection paths are mapped. |

---

## 7. Manifest inventory & consistency

Decoded `resources/AndroidManifest.xml` matches the APK's binary AXML semantically with **0 unexplained differences** (attribute types, enum/flag masks such as `configChanges=4016`, `screenOrientation`, `launchMode`, `windowSoftInputMode`, resource references, and element order all agree).

### 7.1 Components & metadata

| Item | Count | Notes |
| --- | ---: | --- |
| `<activity>` | 59 | App UI + Play services (ads, consent, Cast, wallet, auth, common) |
| `<activity-alias>` | 6 | Launcher alias: `com.android.music.activitymanagement.TopLevelActivity` → `com.google.android.music.ui.HomeActivity` |
| `<service>` | 26 | Playback (`playback2.MusicPlaybackService`), download, sync adapters, GCM, Wear, Cast, GMS |
| `<receiver>` | 32 | Media button, boot, connectivity, package/sync/GCM, widget, Wear data |
| `<provider>` | 6 | All 6 `authorities` unique (table below) |
| `<uses-permission>` | 27 | Normal + dangerous + signature/GMS/OEM permissions |
| `<permission>` | 1 | `com.google.android.music.permission.C2D_MESSAGE` (`signature`) |
| `<uses-feature>` | 4 | `screen.portrait`, `bluetooth`, `location`, `location.gps` — all `required="false"` |
| `<uses-library>` | 0 | **Not declared**, despite 108 `org.apache.http.*` imports (see §8.4) |

Providers (all 6 unique authorities):

| Provider class | Authority | Exported | Process |
| --- | --- | :---: | --- |
| `com.google.android.music.utils.MainProcessTypeInitializerContentProvider` | `com.google.android.music.dummy.main` | false | `:main` |
| `com.google.android.music.utils.UiProcessTypeInitializerContentProvider` | `com.google.android.music.dummy.ui` | false | `:ui` |
| `com.google.android.music.store.ConfigContentProvider` | `com.google.android.music.ConfigContent` | false | `:main` |
| `com.google.android.music.api.MusicPublicContentProvider` | `com.google.android.music.PublicContent` | **true** | `:main` |
| `com.google.android.music.store.MusicContentProvider` | `com.google.android.music.MusicContent` | **true** | `:main` |
| `android.arch.lifecycle.ProcessLifecycleOwnerInitializer` | `com.google.android.music.lifecycle-process` | false | default (`:main`) |

Permissions declared (27):
`WRITE_SETTINGS`, `SYSTEM_ALERT_WINDOW`, `WAKE_LOCK`, `INTERNET`, `WRITE_EXTERNAL_STORAGE`, `MANAGE_ACCOUNTS`, `GET_ACCOUNTS`, `USE_CREDENTIALS`, `AUTHENTICATE_ACCOUNTS`, `ACCESS_WIFI_STATE`, `READ_SYNC_SETTINGS`, `READ_SYNC_STATS`, `WRITE_SYNC_SETTINGS`, `ACCESS_NETWORK_STATE`, `com.google.android.providers.gsf.permission.READ_GSERVICES`, `SUBSCRIBED_FEEDS_READ`, `SUBSCRIBED_FEEDS_WRITE`, `com.google.android.c2dm.permission.RECEIVE`, `RECEIVE_BOOT_COMPLETED`, `BLUETOOTH`, `com.google.android.gms.permission.ACTIVITY_RECOGNITION`, `GET_PACKAGE_SIZE`, `FOREGROUND_SERVICE`, `BIND_JOB_SERVICE`, `com.google.android.music.permission.C2D_MESSAGE`, `com.samsung.android.providers.context.permission.WRITE_USE_APP_FEATURE_SURVEY`.

### 7.2 Multi-process model

- `<application android:process=":main" android:name="com.google.android.music.MusicApplication">`
- **61** components explicitly run in `:ui` (notably `HomeActivity` and UI activities).
- **42** components explicitly declare `:main`.
- **26** components inherit the application default (`:main`).
- `MusicApplication` calls `WebView.setDataDirectorySuffix("_ui")` on Android P+ (API 28+) for the `:ui` process, because both processes share one `Application` class and may initialize WebView.
- `ProcessTypeInitializerContentProvider` subclasses (`MainProcessTypeInitializerContentProvider` / `UiProcessTypeInitializerContentProvider`) set `ProcessTypeHolder` **before** `Application.onCreate()` — a hard ordering dependency: both dummy providers must stay in the manifest, or plugin registration in `MusicApplication.onCreate()` will take the wrong process branch.

### 7.3 Manifest risks (tracked for Phase 01–02)

| ID | Severity | Finding | Action |
| --- | --- | --- | --- |
| M-01 | **High (if targetSdk ≥31)** | **6** components with `<intent-filter>` omit `android:exported`: `ui.search.ClusteredSearchActivity`, `ui.MusicUrlHandlerActivity`, `ui.navigation.AppNavigationTrampolineActivity`, alias `MusicPicker.GetContent`, `wear.MusicWearableListenerService`, `com.google.android.wearable.datatransfer.DataSyncEventReceiver`. | Fine while `targetSdkVersion 28`; mandatory to set explicit `android:exported` on all 6 before any targetSdk bump to 31+. Do not silently drop intent filters. |
| M-02 | **High (runtime)** | **2** declared component classes do **not** exist in DEX or `sources/`: `com.google.android.music.playback.MusicPlaybackService` (legacy v1 service) and `com.google.android.music.sync.google.gcm.DeviceGroupNotificationIntentService`. | Declaring absent classes installs fine, but binding/starting them throws `ClassNotFoundException`. In Phase 01/02, point legacy callers to `playback2.MusicPlaybackService` or guard legacy entries; document each change (never silently strip components). |
| M-03 | **Medium (manifest merger)** | Duplicate `<original-package android:name="com.android.music"/>` appears **twice** (in both binary and decoded manifest). | AGP manifest merger may warn/reject duplicate nodes; deduplicate to one in Phase 01 and record the change. |
| M-04 | **High (API 23+ runtime)** | `PermissionUtils` requests `READ_EXTERNAL_STORAGE`, which is **not** in `<uses-permission>` (only `WRITE_EXTERNAL_STORAGE` is declared; on API 16–32 WRITE implied READ, but runtime grant grouping and API 33+ `READ_MEDIA_AUDIO` change behavior). | Add `READ_EXTERNAL_STORAGE` (`maxSdkVersion=32`) and API 33+ `READ_MEDIA_AUDIO` handling in Phase 02 permission flow. |
| M-05 | **Medium (security surface)** | **11** explicitly `exported="true"` components have no intent-filter and no permission guard: `HomeActivity`, `TopChartsIcingActivity`, `CreatePlaylistShortcutActivity`, `LicenseActivity`, `LmarkLicenseActivity`, `SearchResultTrampolineActivity`, `SoundSearchActivity`, aliases `com.android.music.MusicBrowserActivity` / `PlaylistShortcutActivity`, `MusicPublicContentProvider`, `MusicContentProvider`. | Preserve behavior for Phase 00 baseline; review in Phase 02 (e.g., whether `MusicContentProvider` / `MusicPublicContentProvider` should require read permissions) without breaking local-playback tests. |
| M-06 | **Medium** | `usesCleartextTraffic="true"`, legacy Google Tag Manager default container in `res/raw`, embedded `google.jks` (71,764 B, already tracked in `main`), embedded backup API key metadata. | Keep untouched in Phase 00 (snapshot integrity). Phase 01 excludes `google.jks` from build inputs/packaging; Phase 02 untracks/removes it from Git with documented rationale so the Phase 03 release gate ("No keystore ... committed") passes. Never reuse embedded keys/tokens as credentials. Offline test plan never contacts cloud endpoints. |

---

## 8. Android, Google & third-party dependency inventory

### 8.1 Java source buckets (7,587 files — all statically decompiled into `sources/`)

Exact `classify_source` buckets (sum = **7,587**):

| Bucket | Files | What it contains |
| --- | ---: | --- |
| `com.google.android.gms` | **2,210** | Play services SDK **10.2.98** (`GoogleApiAvailability` `GOOGLE_PLAY_SERVICES_VERSION_CODE = 10298000`): ads, analytics, auth, cast, clearcut, common, dynamic, feedback, fitness, gass, gcm, identity, internal, location, measurement, plus, safetyNet, stats, tagmanager, tasks, vision, wallet, wearable |
| `com.google.android.music` (app) | **2,040** | PlayPhoenix target app code: UI, store/SQLite, playback, download, sync, Cast, Wear, Nautilus/tutorial, plugins |
| Other `com.google.*` | **1,101** | `com.google.wireless` (690), `com.google.ads` (154), `com.google.internal` (63), `com.google.api` (43, Google API Client), `com.google.firebase` (34: AppIndexing/iid/messaging), `com.google.play` (20), etc. |
| Other `com.google.android.*` | **598** | Excludes `music`, `gms`, `material`, `exoplayer`: `libraries` (238: play audio/cast/bind/flowlayoutmanager), `com.google.android.play` (142: Play core/layout widgets), `finsky` (102: store/billing/trials), `wearable`/`wear` (51), `youtube` (34: YouTube player API), `volley` (14), `aidl`/`gsf`/`gtalkservice` (12), `common`/`flib`/`pseudonymous_http` (5) |
| `android.support` (excl. multidex) | **366** | Support v4, v7 (appcompat, cardview, mediarouter, palette, recyclerview), customtabs, design, percent, compat/annotations |
| `androidx.*` | **253** | Transitional Jetpack `androidx` (viewpager, coordinatorlayout, drawerlayout, swiperefreshlayout, mediarouter, core/annotation) shipped alongside legacy `android.support` |
| `com.google.common` (Guava) | **168** | Guava collect/concurrent/io/net/cache/primitives/base + `flogger` |
| `com.google.android.material` | **140** | Material Components 1.0.0-era widgets (`appbar`, `textfield`, `button`, `bottomsheet`, `datepicker`, `shape`, etc.) |
| `com.google.android.exoplayer` | **128** | **ExoPlayer 1.x** (pre-2.0 API: `com.google.android.exoplayer.ExoPlayer`, HLS/DASH/SmoothStreaming/extractor) |
| `junit` + `org.hamcrest` | **104** | Embedded JUnit 4 / Hamcrest classes shipped inside the release APK |
| `com.google.protobuf` | **103** | `protobuf-javalite` (`GeneratedMessageLite`, `MessageSchema`, `UnsafeUtil`) + generated registry loader |
| `com.squareup.okhttp` + `okhttp3` + `okio` | **95** | **OkHttp 2.7.2** (`Version.userAgent`), OkHttp 3.x subset, Okio |
| `android.arch.*` | **72** | Architecture Components 1.x: Lifecycle (`ProcessLifecycleOwnerInitializer`), Room (`RoomDatabase`), persistence |
| `org.codehaus.jackson` | **65** | **Jackson 1.9.4** (`VERSION.txt`) |
| `com.fasterxml.jackson` | **52** | Jackson 2.x core/databind/annotations |
| `com.android.volley` | **36** | Volley 1.x |
| `repackaged:google-api-client` | **18** | Repackaged Google API client / HTTP classes |
| `other:com` | **17** | `com.mobeta.android.dslv` (DragSortListView) and other `com.*` shims |
| `other:a` | **8** | Obfuscated `a/a/a/...` classes |
| `other:logs` | **8** | `logs/proto/wireless/performance/mobile/*` (Clearcut performance metric protos) |
| `android.support.multidex` | **4** | `MultiDex`, `MultiDexApplication`, `MultiDexExtractor` |
| `other:javax` | **1** | `javax/annotation` shim |

Embedded build-config & `R` classes:
- **41** `R.java` files (`com.google.android.music.R` plus 40 library `R` classes). All must be replaced by AGP-generated `R` classes (single-app namespace + Maven transitive `R` classes) in Phase 01 so AAPT2 owns ID allocation.
- **0** `BuildConfig` references anywhere in `sources/` (verified `java.no_buildconfig_references`). Still set `buildConfigField` / `generateBuildConfig` only if new PlayPhoenix code needs it.
- `android-support-multidex.version.txt`: multidex `1.0.2`-era commit `802420556e424ddb3ca499b49cb9d27daf3927bf`. `resources/build-data.properties` is GMS `9.1_SDK_RC07` metadata (not a Maven version for the app).

### 8.2 Embedded classpath resources (non-Java)

| File | Content / note |
| --- | --- |
| `resources/META-INF/services/com.fasterxml.jackson.core.JsonFactory` | Contains `com.fasterxml.jackson.core.JsonFactory` itself (not a distinct provider implementation; Jackson `ObjectMapper` instantiates `JsonFactory` directly — keep or drop harmlessly, do not treat as signing data). |
| `resources/META-INF/services/com.google.protobuf.GeneratedExtensionRegistryLoader` | `com.google.protobuf.java_com_google_android_apps_play_music_app__music_app_a8a294bGeneratedExtensionRegistryLite$Loader` — **must** be merged into `app/src/main/resources/META-INF/services/` (or Java `resources` packaging) because `GeneratedExtensionRegistryLoader` discovers it via `ServiceLoader`. |
| `resources/org/codehaus/jackson/impl/VERSION.txt` | Jackson `1.9.4` PackageVersion lookup resource — preserve on classpath. |
| `resources/com/google/api/client/googleapis/google.jks` | Embedded upstream keystore; reference only, **exclude from release packaging / credential use**. |
| `resources/assets/dial/certs/{sonos-root-ca.crt,sonos-root--ca-new.crt,README}` | Public Sonos CA roots for DIAL WebSocket TLS verification. |
| `resources/assets/{config.xml,MusicClients.xml}` | Cast/DIAL client & UPnP profile XML. |

### 8.3 Framework, hidden APIs, and reflection

- **Standard Android framework APIs:** `android.app`, `android.content`, `android.database.sqlite`, `android.media` (`MediaPlayer`, `MediaSession`, `AudioManager`, `MediaMetadataRetriever`, `AudioTrack`), `android.net.nsd` / `wifi`, `android.webkit`, `android.provider.MediaStore`, `android.service.notification`, `android.support`/`androidx`.
- **Native libraries:** **none** (`lib/` absent from APK; 0 native DEX methods; 0 `System.load`/`loadLibrary` calls). Pure Java/Dalvik + platform codecs.
- **Hidden / internal API imports (compile blockers against public `android.jar`):**
  - `android.view.ViewDebug` → `android/support/v7/view/menu/MenuItemImpl.java`, `android/support/v7/widget/ActionMenuView.java`, `com/google/android/play/layout/PlayCardLabelView.java` (3 files)
  - `dalvik.system.VMStack` → `com/google/common/flogger/backend/android/AndroidPlatform.java` (1 file)
  - `libcore.io.Memory` → `com/google/protobuf/UnsafeUtil.java` (1 file)
  - `sun.misc.Unsafe` → `com/google/common/util/concurrent/AbstractFuture.java`, `com/google/protobuf/MessageSchema.java`, `com/google/protobuf/UnsafeUtil.java` (3 files — compiles if JDK bootclasspath exposes `sun.misc.Unsafe`, runtime falls back reflectively on Android P+ hidden-API enforcement)
  - Reflection into `com.android.internal.*`, `android.os.SystemProperties`, `android.os.storage.IMountService` / `StorageManager` (mostly inside GMS/support/protobuf; guarded by try/catch in most paths).
- **Package-private / cross-package access:** JADX frequently widens access (`/* JADX INFO: Access modifiers changed ... */` appears **8,093** times). Because all sources are currently compiled together in one flat tree, most package-private calls succeed; if a vendor bucket is replaced by a Maven AAR/JAR, any app code reaching into package-private members of that vendor package will fail compilation and must be routed to public APIs.

### 8.4 Platform API compatibility risks (minSdk 16 / targetSdk 28)

| Risk | Count | Detail & mitigation |
| --- | ---: | --- |
| Legacy Apache HTTP (`org.apache.http.*`) | **108 files** import `org.apache.http.*` | Removed from bootclasspath at API 23+ unless `useLibrary 'org.apache.http.legacy'` (AGP adds `<uses-library android:name="org.apache.http.legacy" android:required="false"/>`). Phase 01 must set `useLibrary 'org.apache.http.legacy'`. |
| Java 7 `AutoCloseable` (API 19+) | **88 files** | `java.lang.AutoCloseable` / `Throwable.addSuppressed` only exist at API 19+. With minSdk 16, enable `coreLibraryDesugaring` (desugar_jdk_libs) or audit try-with-resources / `Closeable` usage. |
| `Throwable.addSuppressed` | **5 files** | Generated by try-with-resources lowering; covered by D8 desugaring / API 19+ guard. |
| `java.util.Objects` | **5 files** | API 19+; covered by `coreLibraryDesugaring` or Guava `Objects` replacement. |
| Java 8 `java.util.stream` / `java.time` / default-method regressions | **0 flagged** | No `java.util.stream` usage detected. |
| Runtime resource / font / vector inflation | `ResourcesCompat.loadFont` (stubbed), 104 `<vector>` drawables | Replace support-library stubs with Maven AndroidX/support artifacts rather than compiling broken vendor sources. |

---

## 9. Compile-risk & runtime-risk register

### R-01 — Hard Java syntax breakers (15 files fail `javalang` parse)

Verified by `--javalang`: **7,572 / 7,587** files parse cleanly; exactly **15** files fail, and all 15 are accounted for by structural checks even without `javalang`:

| File | Defect | Line(s) |
| --- | --- | --- |
| `android/support/v4/widget/AutoSizeableTextView.java` | `interface` contains illegal `static {}` initializer block | 9 |
| `android/support/v7/widget/ActionMenuView.java` | `??` placeholder declaration | 139 |
| `android/support/v7/widget/ActivityChooserView.java` | `??` placeholder declaration | 82 |
| `android/support/v7/widget/StaggeredGridLayoutManager.java` | `??` placeholder declaration | 868 |
| `com/fasterxml/jackson/core/json/ReaderBasedJsonParser.java` | **2** truncated method declarations (JADX cut parameter list at EOF of signature; unbalanced parens, not comments) | 286, 552 |
| `com/google/android/gms/ads/internal/overlay/zzy.java` | `try` block without `catch`/`finally` | 250 |
| `com/google/android/gms/internal/zzjb.java` | `??` placeholder declaration | 23 |
| `com/google/android/gms/internal/zzqv.java` | `try` block without `catch`/`finally` | 801 |
| **`com/google/android/music/store/MediaStoreImporter.java`** | **3** `??` placeholder declarations — **on local library import path** | 803, 832, 843 |
| `com/google/android/music/sync/common/AbstractSyncAdapter.java` | `try` block without `catch`/`finally` | 307 |
| `com/google/android/music/utils/MetajamLookupHelper.java` | **4** `??` placeholder declarations | 148, 195, 296, 404 |
| `com/google/api/client/util/Types.java` | `??` placeholder declaration | 131 |
| `com/google/common/collect/Sets.java` | `??` placeholder declaration | 143 |
| `com/google/protobuf/ByteString.java` | **2** `??` placeholder declarations | 60, 61 |
| `org/codehaus/jackson/impl/ReaderBasedParser.java` | **2** truncated method declarations | 528, 738 |

### R-02 — JADX diagnostics & type-inference compile risks

- **1,766 `JADX WARN` comments:**
  - removed duplicated region: **458**
  - code restructure failed: **456**
  - method name collision / rename: **417**
  - multi-variable type inference failed: **161**
  - type inference failed: **161**
  - switch order / fallthrough restructure: **34**
  - constructor call moved to top / illegal instruction before ctor: **31 + 23**
  - multi-entry loop: **8**, try/catch wrap: **7**, bad signature generic types: **5**, uninitialized register: **3**, finally extract: **2**
- **8,128 `JADX INFO` comments:** 8,093 access-modifier changes, 34 synthetic members added by JADX, 1 missing generic.
- **4 files with `JADX ERROR`:** the 2 Jackson parsers above, `ConfigSyncHelper`, and `DownloadQueueContentProviderHelper`.
- Expected Phase 02 compiler-error classes after Phase 01 Gradle wiring: `??` type inference holes (raw `Object` assignments/generics), `Illegal instruction before constructor call` (`this(...)`/`super(...)` not first statement — **illegal in Java**), label/goto reconstruction errors from multi-entry loops, and lambda/anonymous-class capture mismatches on effectively-final variables (JADX sometimes emits non-final captures of locals mutated in loops).

### R-03 — `UnsupportedOperationException("Method not decompiled")` stubs (330 total, 230 files)

Every one of the 330 stubs is listed in `docs/phase00/decompiler_stubs.tsv` with its verified DEX method.

By bucket: `app` **89**, `gms` **60**, `support` **34**, `protobuf` **22**, `jackson1` **21**, `androidx` **20**, other `com.google.android.*` **20**, `exoplayer1` **18**, `jackson2` **15**, other `com.google.*` **9**, `okhttp` **9**, `material` **5**, `guava` **3**, `arch` **1**, `repackaged` **1**, `volley` **1**, misc **2**.

**45 stubs** (in 10 support/AndroidX files and 22 app files) lie directly on or adjacent to startup, local library browsing, and local playback:

| Layer | Stubbed methods on/near critical path |
| --- | --- |
| Support v4 Fragment manager | `FragmentManagerImpl.moveToState`, `FragmentManagerImpl.enqueueAction`, `FragmentTransition.addToFirstInLastOut` — **any Fragment transaction crashes at runtime if compiled from source as-is** |
| Support v7 / AndroidX widgets | `AppCompatDelegateImpl.startSupportActionModeFromWindow`; `RecyclerView` (`onAttachedToWindow`, `scrollByInternal`, `findContainingItemView`, `findViewHolderForPosition`, `Recycler.tryGetViewHolderForPositionByDeadline`); `ViewPager.populate` |
| App UI base | `BaseActivity.onCreateDialog(int, Bundle)` |
| Playback service / media session | `playback2.MusicPlaybackService$11.onReceive` (playback/remote-control broadcast receiver), `playback2.MediaSessionCallback.lambda$playSongListOrMixDescriptor$0`, `CastRemotePlaybackClient2` (2 — Cast only) |
| Store / content provider / local import | `MusicContentProvider.query(MusicContentQuery, MusicContentQueryState)` + `handleSetAccount`; `Store` (7 methods incl. `tryToInsertOrUpdateExternalSongs`, `updateCachedFileLocation`, `deleteFromMediaStore`); `MediaStoreImporter` (`importAudioFiles`, `removeDeletedAudioFiles`, `setLocalMusicAlbumArtistBasedOnRemoteDup`); `MediaStoreImportHelper` (2); `PlaylistContentProviderHelper.query`; `MainstageContentProviderHelper.queryRecent`; `MusicFile.deleteAndGetLocalCacheFilepath`; `MusicFileDatabaseRepository.hasRemoteSongs`; `Filters.getMusicFilterIndex`; `RecentItemsManager` (2); plus cloud/podcast/radio/search helpers |

Note on other UOEs: **890** bare `new UnsupportedOperationException()` and **185** message-bearing UOEs (e.g. `"Unneeded operation for config API"`, Guava/protobuf immutable-collection mutators) are mostly intentional library code, **not** JADX failures; they are counted separately so only genuine decompiler stubs enter the repair backlog.

Mitigation strategy: vendor-library stubs (support/AndroidX, Guava, Jackson, protobuf, OkHttp, ExoPlayer, Volley) are resolved by substituting upstream Maven artifacts in Phase 01 wherever ABI-compatible; app-owned stubs on the local path are decompiled/reconstructed from `classes*.dex` in Phase 02 with focused unit tests.

### R-04 — Startup, sign-in, and offline gating blockers (runtime, not syntax)

Traced through actual source:

1. **Forced tutorial / signup on cold launch:** `TutorialUtils.launchTutorialOnStartupIfNeeded` reads `ConfigUtils` defaults (`isForceSignupEnabled=true`, `wasTutorialViewed=false`). With no signed-in Google account and no server config, `HomeActivity` is diverted into signup/tutorial on first cold launch.
2. **Home UI gated on Nautilus server state:** `HomeActivity.updateUIStateIfNeeded` inflates/shows its main fragments only when `NautilusStatus == GOT_NAUTILUS`. Offline / logged-out returns `UNAVAILABLE`, leaving a blank or non-functional home screen unless a local-library fallback state is provided.
3. **Cloud/sync/GCM plugin fan-out:** `MusicApplication.onCreate()` registers ~31 lifecycle plugins (sync, download, GCM, app indexing, Cast discovery, wear, Nautilus). Offline without Play services / credentials, several schedule background work or touch GMS availability checks; offline mode needs a deterministic gate while keeping `ProcessTypeHolder` initialization intact.
4. **Foreground service start contract (API 26+):** `ForegroundService` / playback startup must use `Context.startForegroundService()` + `Service.startForeground()` within the 5-second window on API 26+, or use `startService()` when already foreground-bound, or playback dies with `ForegroundServiceDidNotStartInTimeException` / `IllegalStateException`.
5. **Storage permission & scoped storage:** runtime permission (`READ_EXTERNAL_STORAGE` missing from manifest, M-04) is required before `MediaStoreImporter` can see pushed audio on API 23–32; on API 33+, `READ_MEDIA_AUDIO` and scoped-storage `MediaStore` queries apply. `MediaStoreImporter` also has 3 syntax errors + 3 UOE stubs (R-01/R-03).
6. **Dead manifest components:** legacy `playback.MusicPlaybackService` and `DeviceGroupNotificationIntentService` are not in DEX (M-02). The live engine is `com.google.android.music.playback2.MusicPlaybackService` (which **is** in DEX).

### R-05 — Viable local playback engine

- `PlayerControllerFactory` controller type `0` selects `MediaPlayerController` (platform `android.media.MediaPlayer`), which contains **0** UOE stubs.
- `MediaPlayerController` accepts `UrlPlayContext` with a local `file://` path, `content://media/...` URI, or an open `FileInputStream.getFD()`.
- `MediaPlayerDataSource` is the **streaming** data source (API 23+, `android.media.MediaDataSource`) — not needed for local files.
- Playback notification, audio focus (`AudioManager`), wake lock, `MediaSession` metadata (title/artist/duration), and state transitions (`IDLE → PREPARING → PLAYING → STOPPED/IDLE`) live in `playback2.MusicPlaybackService` + `PlaybackManager`.

---

## 10. Planned Phase 01 build path (present / missing / planned)

### 10.1 Present today
- Original signed APK + byte-identical DEX pair (`bin/og/`, `resources/classes*.dex`).
- Decoded manifest, 3,498 resource files, 5 assets, 7,587 Java sources, 2 SPI files.
- `.gitignore` separating build outputs (`build/`, `.gradle/`, `*.apk` outside `bin/og/`, `local.properties`, `__pycache__`, IDE files) from tracked inputs.
- Deterministic stdlib audit script and CC0 WAV fixture.
- `README.md` quickstart pointing to planned Gradle commands (explicitly marked not yet runnable).

### 10.2 Missing today (deliberately deferred to Phase 01+)
- `settings.gradle`, root `build.gradle`, `gradle.properties`, `app/build.gradle`, and checked-in `gradle/wrapper/{gradle-wrapper.jar,gradle-wrapper.properties}` + `gradlew`/`gradlew.bat`.
- Pinned JDK / Android Gradle Plugin (AGP) / Android SDK `compileSdk` versions and Maven dependency replacements.
- GitHub Actions workflow (`.github/workflows/ci.yml`).
- Unit tests (`app/src/test/`) and emulator instrumentation tests (`app/src/androidTest/`).
- Offline/local-mode gating for signup tutorial, Nautilus-gated Home UI, and cloud plugins.

### 10.3 Planned Phase 01 Gradle & AAPT2 mapping

1. **Toolchain pin (Phase 01 decision, starting from manifest values per `PLAN.md`):**
   - **`compileSdkVersion 29`**, **`minSdkVersion 16`**, **`targetSdkVersion 28`** (exact manifest values; `buildToolsVersion "29.0.3"` or the minimum build-tools required by the chosen AGP). Per `PLAN.md`, raise `compileSdk` / `targetSdk` / `minSdk` **only** when an evidenced toolchain or AAR `minCompileSdk` constraint requires it, and document each change (e.g., era-matched support 28.0.0 / Material 1.0.0 / GMS 10.2.98 AARs link against SDK 29, whereas newer Material/AndroidX AARs enforce `minCompileSdk ≥ 31–34`; any `targetSdk ≥ 31` bump requires M-01's 6 `android:exported` fixes first).
   - JDK **17** + AGP **8.2.x** + Gradle **8.2+** wrapper (AGP 8.x runs with `compileSdk 29`; alternatively AGP **7.4.2** + JDK 11/17 if an SDK-29 tooling issue is encountered — record the exact pin in `gradle/libs.versions.toml` or root `build.gradle`).
   - `namespace "com.google.android.music"` (preserves `com.google.android.music.R` imports and ContentProvider authorities; `applicationId` stays `com.google.android.music` per `PLAN.md`, with fresh emulator install / uninstall of the Google-signed build documented because debug signatures differ).
   - Java source/target compatibility **1.8** + `coreLibraryDesugaring` (`com.android.tools:desugar_jdk_libs:2.x`) for minSdk 16 `AutoCloseable`/`Objects`.
   - `useLibrary 'org.apache.http.legacy'`, `multiDexEnabled true`, `vectorDrawables.useSupportLibrary true`, `minifyEnabled false` for debug.
2. **Source-set mapping (keep original snapshot paths untouched, or copy via documented task — never generate into `resources/` or `sources/`):**
   - Map `resources/AndroidManifest.xml`, `resources/res`, `resources/assets` into `app/src/main/...` via Gradle `sourceSets` or a verified sync step.
   - **Before** excluding `values/public.xml`, materialize the **296** missing `<item type="id">` declarations (`app/src/main/res/values/ids.xml`) and the **`nowplaying_art_page`** layout alias (`values/`, `values-land/`, `values-large-land/`) from `docs/phase00/public_only_symbols.tsv`.
   - Materialize app-owned `<declare-styleable>` blocks (`com.google.android.music.R.styleable`, plus any non-Maven library styleables) from `R.java` `int[]` arrays + index constants (100% recoverable, §6.3 #8).
   - Exclude all 41 `sources/**/R.java` files from `java.srcDirs` so AGP/AAPT2 + Maven AARs generate `R` cleanly. Place any **new hand-written** PlayPhoenix helper classes under `app/src/main/java/...` (never inside `sources/`), so `sources/` remains strictly decompiler-derived and `java.every_top_level_type_traces_to_dex` stays a valid provenance check.
   - Include non-signing classpath resources (`META-INF/services/*`, `org/codehaus/jackson/impl/VERSION.txt`); **exclude** `META-INF/CERT.*`, `META-INF/MANIFEST.MF`, `classes*.dex`, `build-data.properties`, `android-support-multidex.version.txt` (AGP writes its own), and `google.jks` via source-set exclusions / `packagingOptions` (Phase 02 then untracks `google.jks` from Git with rationale per M-06).
3. **Hybrid dependency replacement (biggest risk reducer):**
   - Replace embedded `android.support.*` / `androidx.*` / `android.arch.*` / Material sources with **one coherent Maven coordinate family** (either legacy support `27.1.1`/`28.0.0` matching GMS 10.2.98 ABI, or AndroidX 1.0.x with Jetifier — **not both mixed**, since the decompiled tree straddles the 2018 support→AndroidX transition). The choice must be validated against app imports (`android.support.v4.app.*` vs `androidx.*`) before deleting any vendor file; keep any un-replaced vendor files compiling until their callers are migrated.
   - Prefer Maven artifacts for Guava, protobuf-javalite, Jackson 1 & 2, OkHttp 2/3 + Okio, Volley, and GMS 10.2.98 (`play-services-*`) **only where binary/source signatures match** the decompiled call sites; otherwise repair in-tree first and migrate incrementally. Never drop a class just because it looks like vendor code without verifying zero remaining app references.
4. **Manifest merger & AAPT2 link gate:**
   - Run `:app:processDebugMainManifest` and `:app:processDebugResources` first; resolve M-03 (duplicate `<original-package>`), materialize the 297 public-only symbols before removing `public.xml`, and verify styleable restoration compiles; record every manifest/resource edit in the Phase 01 PR description and update `docs/phase00/baseline-checksums.json` mutable-tree section only when the snapshot policy transitions from Phase 00.
5. **GitHub Actions (Phase 01):**
   - `actions/checkout` → `actions/setup-java` (temurin 17) → `python3 scripts/phase00_audit.py` (immutable reference checks always on) → `./gradlew --no-daemon :app:assembleDebug` → upload `app-debug.apk` artifact. Phase 02 adds `testDebugUnitTest` + `lintDebug`; Phase 03 adds `reactivecircus/android-emulator-runner` API 29/30 x86_64 `connectedDebugAndroidTest` running `OFFLINE_LOCAL_PLAYBACK_V1`.

---

## 11. Smallest real E2E local-playback scenario (`OFFLINE_LOCAL_PLAYBACK_V1`)

Agreed acceptance flow **before** starting build fixes (required by Phase 00 exit criteria). It exercises the app's **real** UI/library/playback classes end-to-end — not a standalone `MediaPlayer` test harness.

### 11.1 Preconditions & test environment

- **Emulators (Phase 03 CI gate + local):**
  - Primary CI: Android **API 29 (Android 10)** `x86_64` Google APIs or AOSP image — runs both `:main` and `:ui` processes with P+ WebView data-directory separation and pre-scoped-storage `MediaStore` behavior.
  - Secondary matrix (recommended): **API 33 (Android 13)** to verify `READ_MEDIA_AUDIO`, notification permission (`POST_NOTIFICATIONS`) handling, and foreground-service rules.
  - Lower-bound smoke (manual/optional): **API 24** (multi-dex + support vector path).
- **Network/account state:** Airplane mode **or** emulator with Wi-Fi/mobile data disabled; **zero Google accounts** (`adb shell dumpsys account` shows none); Google Play services absent or disabled where image permits. App data cleared before cold start (`adb shell pm clear com.google.android.music`).
- **Fresh install:** `adb install -r -t app/build/outputs/apk/debug/app-debug.apk` (no Google-signed GPM preinstalled).
- **Permissions:** grant local audio storage before launch (`READ_EXTERNAL_STORAGE` + `WRITE_EXTERNAL_STORAGE` on API 29; `READ_MEDIA_AUDIO` on API 33+; `POST_NOTIFICATIONS` on API 33+ if requested).

### 11.2 App screens, services, and components in the flow

| Step | Real app component | Expected behavior in offline local mode |
| --- | --- | --- |
| 0. Process bootstrap | `MainProcessTypeInitializerContentProvider` (`:main`) & `UiProcessTypeInitializerContentProvider` (`:ui`) → `MusicApplication.onCreate()` | `ProcessTypeHolder` set before plugins run; cloud/GCM/sign-in plugins gated to no-op safe offline mode; no crash in either process. |
| 1. Cold launch | Launcher alias `com.android.music.activitymanagement.TopLevelActivity` → `com.google.android.music.ui.HomeActivity` (`:ui`) | `TutorialUtils.launchTutorialOnStartupIfNeeded` **must not** force signup/tutorial when offline & unauthenticated; `HomeActivity.updateUIStateIfNeeded` **must** render local-library UI when `NautilusStatus == UNAVAILABLE`. |
| 2. Local library load | My Library / Recent / Songs fragment → `MusicContentProvider` (`authority com.google.android.music.MusicContent`, `:main`) → `Store` / `MediaStoreImporter` | `MediaStoreImporter` (repaired) imports the fixture from `MediaStore`; repaired `MusicContentProvider.query(...)` returns ≥1 local song row with title/artist/duration/local path. |
| 3. User taps song (or UI-driven test action) | Songs/Recent list item → `PlaybackClient` (`:ui`) → binds/sends play command to `com.google.android.music.playback2.MusicPlaybackService` (`:main`) | Service starts legally on API 26+ (`startForegroundService` + `startForeground` within timeout); `PlaybackManager` builds controller type 0 → `MediaPlayerController`. |
| 4. Audio plays | `MediaPlayerController` + `UrlPlayContext` (`content://media/...` or local file FD) | `MediaPlayer` transitions prepared → started; playback service reports `PLAYING`; audio focus held; foreground notification shows fixture title & play/pause state. |
| 5. Verify real playback progress | `PlaybackClient.getPlaybackState()` + service position / logcat marker | Observed playback position advances monotonically (≥500 ms wall progress within ~1.5 s observation window) while state is `PLAYING`, with **no** `PlaybackException` / `MediaPlayer` error (`MEDIA_ERROR_*`) and **no** `FATAL EXCEPTION` or `ANR` in logcat. |
| 6. Stop & cleanup | Stop action (notification stop / UI stop / `PlaybackClient.stop()`) → `MusicPlaybackService` | Position resets/halts, state leaves `PLAYING`, audio focus abandoned, `MediaPlayer.release()` called, foreground notification removed (`stopForeground`), service stops cleanly (`onDestroy` completed, no leaked `ServiceConnection`). |

### 11.3 Minimal Phase 02 app changes authorized by this plan

Only the smallest hooks needed to satisfy §11.2 without cloud backends:
1. **Offline mode policy** (deterministic, e.g., local-first mode default when no account/backend is reachable, plus a `BuildConfig`/test flag for instrumentation): skip forced signup tutorial (`TutorialUtils`), treat `NautilusStatus.UNAVAILABLE` as local-library mode in `HomeActivity`, and skip remote-only lifecycle plugins in `MusicApplication` while keeping process-type initialization and store/playback plugins active.
2. **Repair on-path stubs & syntax errors:** `MediaStoreImporter`, `MusicContentProvider.query`, required `Store` methods, `MusicPlaybackService$11.onReceive`, `MediaSessionCallback` play-list lambda; replace broken support-v4/v7 fragment/RecyclerView sources with Maven artifacts.
3. **Service & permission contracts:** API 26+ foreground-service start path in `ForegroundService`; manifest runtime read-audio permission alignment (M-04).
4. **No silent feature removal:** cloud/Cast/Wear UI entries may be hidden or marked unavailable offline with a clear reason, never left to crash or hang on dead endpoints.

### 11.4 Test fixture

- File: [`tests/fixtures/tone_440hz_2s.wav`](../tests/fixtures/README.md) (see `tests/fixtures/README.md`).
- 2.000 s, 440 Hz sine, 44.1 kHz 16-bit mono PCM, 10 ms click-free fades, **176,444 bytes**, SHA-256 `a7b6b3b123aedd12cf935cad0ae7a05bab3b5117b0702ae6e6b57e029559ef69`.
- License: **CC0-1.0**, generated deterministically by `scripts/generate_fixture.py` (no commercial/copyrighted audio).
- Staging onto emulator:
  - `adb push tests/fixtures/tone_440hz_2s.wav /sdcard/Music/tone_440hz_2s.wav`
  - Trigger MediaStore scan: `adb shell am broadcast -a android.intent.action.MEDIA_SCANNER_SCAN_FILE -d file:///sdcard/Music/tone_440hz_2s.wav` (API ≤29) or insert/update via `MediaStore.Audio.Media` `ContentResolver` on API 30+ so `MediaStoreImporter` observes it through the normal Android media database. Optionally tag title via test-side `MediaStore` metadata update (`TITLE="PlayPhoenix 440Hz Tone"`, `ARTIST="PlayPhoenix Fixture"`, `DURATION=2000`) — otherwise assert on filename fallback.

### 11.5 Test approach (pyramid)

1. **Phase 00–03 static gate (`scripts/phase00_audit.py` + `tests/test_phase00_tools.py`):** immutable APK/DEX hashes, resource/manifest/reference integrity, fixture byte identity, plus 13 stdlib unit tests (including negative tests proving the manifest differ, DEX stub matcher, and baseline ratchets reject regressions). After Phase 02 stub repairs, the non-strict ratchet forbids any *new* stub method signature beyond the Phase 00 TSV.
2. **JVM unit tests (Phase 02, `:app:testDebugUnitTest`, JUnit4 + Robolectric if needed):**
   - Offline policy unit tests: unauthenticated + offline ⇒ tutorial skipped, Home routes to local library, cloud plugins skipped.
   - `UrlPlayContext` / `PlayerControllerFactory` local selection: local `file://`/`content://` song ⇒ controller type 0 (`MediaPlayerController`), never streaming `MediaPlayerDataSource` or Cast client.
   - `MediaStoreImporter` / `MusicContentProvider.query` mapping tests against an in-memory/Robolectric SQLite + fake `MediaStore` cursor.
   - Foreground-service start decision logic across API <26 vs ≥26.
3. **Emulator E2E instrumentation (Phase 03, `:app:connectedDebugAndroidTest`, `OfflineLocalPlaybackTest`):**
   - Clear app data in `@Before` / orchestrator; stage `tone_440hz_2s.wav` into `MediaStore`; launch `TopLevelActivity` via `ActivityScenario`/`ActivityTestRule` with airplane/offline state.
   - Assert `HomeActivity` is resumed and **not** redirected to tutorial/signup.
   - Wait (IdlingResource/polling with explicit 15 s timeout, no blind fixed sleeps) until local library query exposes the fixture row; click the fixture row in the real UI (Espresso) — fallback to documented direct `PlaybackClient` play intent only if a UI widget requires separate repair, in which case UI browse and playback are asserted as two explicit steps rather than silently skipping UI.
   - Assert `MusicPlaybackService` is running in `:main`, playback state reaches `PLAYING`, and reported stream position advances by ≥500 ms while playing.
   - Trigger stop; assert state is stopped/paused, foreground notification gone, audio focus released, and service destroyed within 10 s.
   - Collect logcat + `dumpsys activity processes` + `dumpsys media_session` on failure and upload as CI artifacts.
4. **Lint / build checks:** `:app:lintDebug` with baseline file for pre-existing decompiled-code warnings; **new** fatal errors, missing `exported` (when targetSdk ≥31), or invalid resource/manifest issues fail CI.

### 11.6 Acceptance criteria (all must hold for release)

- [ ] Clean checkout on CI builds `app-debug.apk` reproducibly with no secrets, no local SDK paths, and zero modifications to `bin/og/` or `resources/classes*.dex`.
- [ ] Installs fresh and cold-launches on API 29 emulator offline with no Google account; neither `:ui` nor `:main` crashes or ANRs within 30 s of launch.
- [ ] User is **not** forced into sign-up/tutorial and lands on a usable local-library screen.
- [ ] `tests/fixtures/tone_440hz_2s.wav` appears in the app's real local library query and can be started from the UI.
- [ ] `playback2.MusicPlaybackService` plays it via `MediaPlayerController` with monotonically advancing position and active media session / foreground notification.
- [ ] Stop completes cleanly: playback halts, notification removed, audio focus released, service stopped.
- [ ] `testDebugUnitTest`, `lintDebug` (within documented baseline), and `connectedDebugAndroidTest` pass in CI; README documents exact commands, artifact path, manual `adb` steps, and known cloud limitations.

### 11.7 Explicitly out of scope for `OFFLINE_LOCAL_PLAYBACK_V1`

Cloud sync, streaming radio/mixes, store purchases/subscriptions, podcasts directory, top charts, Google Cast/DIAL rendering on physical receivers, Wear OS watch pairing, Android Auto head-unit UI, GCM push, and Google sign-in. None of these are claimed working from decompiled source presence.

---

## 12. Phase 00 exit-criteria checklist

| `PLAN.md` Phase 00 requirement | Evidence | Status |
| --- | --- | --- |
| Record repo layout, tracked files, APK/decompilation provenance, package/version metadata, manifest components, resource layout, current Git state | §2, §3, §6, §7; `docs/phase00/baseline-checksums.json` | ✅ |
| Identify decompiler/toolchain; compare decompiled resources & Java against DEX/APK; keep original snapshot available & never overwrite as build output | §4 (JADX 1.4.5–1.4.7 line-number match), §5 (3,112/3,112 APK entries accounted for; 7,587 top-level types & 9,097 nested classes traced to DEX); `.gitignore` + `--strict-snapshot` | ✅ |
| Inventory Android/Google-specific dependencies: framework APIs, support/AndroidX, GMS, generated `R`/`BuildConfig`, embedded vendor code, reflection, native libs, runtime resources/assets | §8 (all buckets counted; 41 `R.java`, 0 `BuildConfig`, 0 native libs, hidden APIs & 108 `org.apache.http` imports, SPI files, 5 assets) | ✅ |
| Compile-risk list from decompiler artifacts: UOE stubs, missing/invalid constructs, package-private API use, synthetic/decompiler classes, incompatible Android APIs | §9 R-01..R-03 + `docs/phase00/decompiler_stubs.tsv` (330 stubs mapped to DEX; 15 syntax-broken files; 1,766 WARNs categorized; minSdk 16 API risks in §8.4) | ✅ |
| Verify resource & manifest consistency: referenced resources exist, duplicates/invalid declarations, exported requirements, permissions, application class, launch activity, process names | §6.3 (all refs resolve, 0 dup/collisions), §7 (0 AXML diffs, launcher alias resolves, 2 absent classes M-02, 6 exported gaps M-01, 11 unprotected exported M-05, 27 permissions, 3 process buckets) | ✅ |
| Define smallest real E2E local-playback scenario: app screens, services, permissions, test fixture | §11 (`OFFLINE_LOCAL_PLAYBACK_V1`) + `tests/fixtures/tone_440hz_2s.wav` + `scripts/generate_fixture.py` | ✅ |
| Checked-in inventory/risk note (what's present, missing, planned build path) | This document + `README.md` + `.gitignore` | ✅ |
| Original sources/resources intact & build inputs distinguishable from generated files | `git.original_snapshot_paths_clean_vs_head` + `baseline.strict_snapshot_trees_unchanged` PASS; §2.2 + §10 | ✅ |
| Named local-playback acceptance flow & test approach agreed before build fixes | `OFFLINE_LOCAL_PLAYBACK_V1` (§11.2–§11.6) | ✅ |
