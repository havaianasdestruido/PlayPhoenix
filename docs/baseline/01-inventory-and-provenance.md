# 01 — Repository Inventory, Provenance, Snapshot Integrity, and Planned Build Path

**Phase:** PHASE 00 (Establish a reproducible baseline)  
**Base commit:** `33a516d88c0c4c1490ebc37a6491a1042535b9f9` (`main`, merge of PR #2)  
**Audit date:** 2026-12-06  
**Machine-readable companion:** [`generated/snapshot-audit.json`](generated/snapshot-audit.json)

---

## 1. Repository layout and tracked files

At `33a516d` there are **11,104 tracked files** (`PLAN.md` + `bin/` + `resources/` + `sources/`).
There was no `.gitignore`, no Gradle build, no `README.md` (intentionally deferred by `PLAN.md`), no
CI workflow, and no test source set. Phase 00 adds `.gitignore`, `tools/baseline/`, and
`docs/baseline/` only; **`bin/`, `resources/`, and `sources/` are untouched**.

| Path | Tracked files (base) | Bytes | Role | Build input status |
|---|---:|---:|---|---|
| `PLAN.md` | 1 | 11,181 | Phased recovery plan (`18274212c44779…`) | Documentation |
| `bin/og/com.google.android.music_8.22.8261-1.P-82611_minAPI16(nodpi)_apkmirror.com.apk` | 1 | 15,921,930 (15.18 MiB) | Original signed Google Play Music 8.22 APK | **Read-only reference oracle**; never an output or packaging input |
| `resources/` | 3,515 | 30,223,087 (28.82 MiB) | JADX `resources/` output: decoded `AndroidManifest.xml`, reconstructed `res/`, copied raw APK entries | **Immutable decompiler snapshot**; copied + repaired into a build source set in Phase 01/02 |
| `resources/res/` | 3,364 | — | 305 resource directories; 1,693 resource XML files + 1,807 binary/raw files | Decompiled input; requires AAPT2 normalization before packaging |
| `resources/AndroidManifest.xml` | 1 | ~58 KB | Decoded text manifest (593 lines) | Decompiled input; requires manifest repair before AGP merge |
| `resources/classes.dex`, `resources/classes2.dex` | 2 | 18,237,636 | Byte-identical copies of the APK's DEX files | **Reference oracle only** (bytecode ground truth for stub recovery); never packaged alongside rebuilt Java |
| `resources/META-INF/` | 5 | — | Original JAR/v1 signing files (`CERT.RSA`, `CERT.SF`, `MANIFEST.MF`) + 2 `META-INF/services/*` files | Signing files are **not** build inputs; service descriptors only matter if embedded libs are compiled from source |
| `sources/` | 7,587 | 46,221,796 (44.08 MiB) | JADX Java output across both DEX files (all `.java`) | **Immutable decompiler snapshot**; staged/selectively compiled in Phase 01/02 |
| `sources/com/google/android/music/` + `sources/com/android/music/` | 2,041 | 12,955,120 | Application source (4,290 DEX classes incl. inner/anonymous) | Primary Java recovery target |
| `sources/` (everything else) | 5,546 | 33,266,676 | Bundled libraries (support, AndroidX, GMS, internal Google libs, Guava, protobuf, ExoPlayer, Jackson, Volley/OkHttp, IMA, JUnit/Hamcrest, obfuscated) | Replace with pinned Maven artifacts where possible; compile only unavailable internal/vendor code |
| `docs/baseline/`, `tools/baseline/` | new in Phase 00 | — | Baseline reports + read-only audit tool | Reproducibility / verification |

### Snapshot integrity anchors

`tools/baseline/audit_snapshot.py` enforces both Git tree OIDs and deterministic working-tree content
digests (`SHA-256` over sorted `relpath\0file_sha256\n` records):

| Tree | Git tree OID at `33a516d` | Working-tree content SHA-256 |
|---|---|---|
| `bin` | `d093b1283675fd1eb9cb148aa58922b7a1f674b6` | `0e72f9e65ef1c7e70e15b7cf800c39ebd859cb74d11ddc846f46b30177c14b93` |
| `resources` | `cd5c1acc9369d13ce1c441bc9ef34ea8f696882e` | `4e05fcaecb32dbf2942a3c70295b1c88b7be9fbfdd37b246736cc38d4a117019` |
| `sources` | `dcb27494980387d65af542bad6b44e75e67e0acc` | `ef244a4a999637f986dc03b0f0c11733a18ef00ed33cd5f09472ff2aa1d1a6d0` |

Original APK SHA-256: **`472eb568f6dc618dbfe8837d885888c98b7d25db8e775f0b87fabe5b61a6bb01`**
(Git blob `bf0cb27e417cf71eba42e4f545521958be5add13`).

### Reproducible vs. generated files (Phase 01+ contract)

- **Reproducible source inputs (tracked):** `app/src/main/...` (staged, repaired Java/manifest/res/assets),
  `app/build.gradle[.kts]`, `settings.gradle[.kts]`, pinned `gradle/wrapper/gradle-wrapper.properties` +
  `gradle-wrapper.jar` + `gradlew[.bat]`, version catalog / pinned dependency versions, `.github/workflows/`,
  test fixtures generated deterministically from code (`tools/fixtures/...`).
- **Generated / never committed:** `**/build/`, `.gradle/`, `local.properties`, merged/processed manifests,
  AGP-generated `R.java` / `BuildConfig.java`, re-decompiled JADX scratch output, rebuilt `*.apk` / `*.aab`,
  generated audio fixture binaries (or CI-generated media files). Enforced by the new root `.gitignore`
  (with `!bin/og/*.apk` keeping the reference APK tracked).
- **Immutable Phase 00 reference:** `bin/og/`, `resources/`, `sources/` at commit `33a516d`.
  - While the root snapshot layout exists (all of Phase 00):
    `python tools/baseline/audit_snapshot.py` verifies `HEAD:` tree OIDs against `33a516d`, checks for
    uncommitted changes under them, and verifies working-tree content digests + exact artifact counts.
  - **Forever, even after Phase 01 relocates files** (`PLAN.md` Phase 01 says *"Move or map … avoid
    duplicating large generated trees"*):
    `python tools/baseline/audit_snapshot.py --verify-snapshot-commit 33a516d88c0c4c1490ebc37a6491a1042535b9f9`
    extracts `bin/`, `resources/`, and `sources/` from Git into a temporary directory and verifies every
    file's aggregate content SHA-256 and all decompiler-artifact counts against this Phase 00 record.
    `bin/og/*.apk` itself stays permanently at `bin/og/` and is also checked by its own SHA-256.

---

## 2. Git history and current state

The sandbox clone was initially shallow; `git fetch --unshallow origin` retrieved the full 5-commit history:

| Commit | Date / TZ | Subject | Effect |
|---|---|---|---|
| `962d7f7` | 2026-12-06 16:16:25 -03:00 | `init` | Committed JADX decompilation of Google Play Music **8.29.9113-1.W** (`compileSdk 30`, `targetSdk 29`; 2,008 files). Included `resources/stamp-cert-sha256` (20 raw binary bytes). |
| `c131410` | 2026-12-06 16:20:14 -03:00 | `apk` | Added the matching 2,801,843-byte **8.29.9113-1.W** APK. |
| `356d538` | 2026-12-06 16:31:03 -03:00 | `wrong ver.. oops` | Replaced the entire snapshot with **8.22.8261-1.P** (11,223 paths changed; 8.29 APK and `stamp-cert-sha256` removed). |
| `94adb5d` | 2026-12-06 19:37:31 +00:00 | `docs: add phased project recovery plan` | Added `PLAN.md` on `arena/04502774-playphoenix` (PR #2). |
| `33a516d` | 2026-12-06 16:38:26 -03:00 | `Merge pull request #2 …` | Merge of PR #2 into `main`; base of this Phase 00 branch. |

- Remote: `origin = https://github.com/havaianasdestruido/PlayPhoenix.git`
- Working branch: `arena/91d46345-playphoenix`
- At Phase 00 start: `HEAD == main == 33a516d`, working tree clean, no tags, no Gradle/CI configuration.
- **History implication:** `bin/`, `resources/`, and `sources/` at `33a516d` are all from the **same**
  8.22.8261-1.P decompilation pass (verified byte-for-byte and class-for-class below); the earlier 8.29
  files in Git history are **not** part of the baseline and must not be mixed in.

---

## 3. Original APK metadata and provenance

| Property | Value |
|---|---|
| Filename | `com.google.android.music_8.22.8261-1.P-82611_minAPI16(nodpi)_apkmirror.com.apk` |
| Distribution source | APKMirror universal (`nodpi`) APK, `minAPI16` |
| Application ID (`package`) | `com.google.android.music` |
| `versionCode` / `versionName` | `82611` / `8.22.8261-1.P` |
| `minSdkVersion` / `targetSdkVersion` | `16` (Android 4.1) / `28` (Android 9) |
| `compileSdkVersion` | `29` (`platformBuildVersionCode="29"`, `platformBuildVersionName="10"`) |
| Max SDK | Not set |
| Native libraries (`lib/**`) | **0** — pure Java/DEX + resources |
| DEX format | `classes.dex` and `classes2.dex`, both DEX `035` (multidex) |
| ZIP timestamps | Every entry is `2009-01-01 00:00:00` (canonical Google signing/build timestamp) |
| ZIP compression | 1,812 stored, 1,300 deflated (3,112 non-directory entries) |
| Signature schemes | **v1 (JAR) + v2 + v3** |
| Signing certificate | Self-signed Google Android release cert: `CN=Android, OU=Android, O=Google Inc., L=Mountain View, ST=California, C=US` |
| Cert validity / serial | `2008-08-21T23:13:34Z` → `2036-01-07T23:13:34Z`; serial `14042372374541250701` |
| Cert fingerprints | SHA-256 `f0fd6c5b410f25cb25c3b53346c8972fae30f8ee7411df910480ad6b2d60db83`<br>SHA-1 `38918a453d07199354f8b19af05ec6562ced5788`<br>MD5 `cde9f6208d672b54b1dacc0b7029f5eb` |

### Upstream build-system metadata (original Google build)

- Built internally at Google with **Blaze/Bazel**, Java 8 language level (72 D8-desugared `$$Lambda$N`
  classes in DEX; JADX recovered 2,347 `->` lambdas across 113 files), AutoValue generated classes,
  ProGuard/R8-style shrinking + resource-name obfuscation, and multidex (`android-support-multidex`).
- `resources/build-data.properties`: GMS `gmscore_v9.1_SDK_RC07`, Blaze changelist `149960398`,
  build date `2017-03-13` (embedded Google Play services client library metadata).
- `resources/android-support-multidex.version.txt`: `git.version=802420556e424ddb3ca499b49cb9d27daf3927bf`
  (AOSP `platform/frameworks/multidex`).
- `resources/res/values/integers.xml:17`: `google_play_services_version = 10298000` (**GMS 10.2.98**).
- `resources/org/codehaus/jackson/impl/VERSION.txt`: Jackson 1.x `1.9.4`.

### Signature and installation implications

Any rebuilt APK will be signed with a local debug/CI keystore, **not** Google's key. Consequences:
1. A rebuilt APK **cannot update-in-place over** the Play Store Google-signed `com.google.android.music`
   install (`INSTALL_FAILED_UPDATE_INCOMPATIBLE`). Tests must install on a clean emulator/profile (or the
   old package must first be uninstalled; alternatively Phase 01 may keep `applicationId`
   `com.google.android.music` on clean CI emulators so hardcoded provider authorities/intents keep working).
2. Signature-level Google/GMS checks (OAuth Android client cert SHA-1 allowlists, Google backup API key,
   Cast device-auth, GSF/Play licensing) cannot succeed with a debug signature. **This reinforces the
   offline local-playback scope**; cloud/sign-in/cast/billing are explicitly out of required scope.

---

## 4. Exact decompiler / toolchain identification

No `jadx-version` comment header or `.jadx` project file was committed, and Git history contains no
tool invocations, so the **exact patch version cannot be proven from the repository alone**. However,
several output fingerprints uniquely identify the generator and bound its version:

| Observed fingerprint in snapshot | Evidence location | Toolchain conclusion |
|---|---|---|
| `/* loaded from: classes.dex */` / `classes2.dex` on **both top-level and inner classes** | Every `.java` file, e.g. `sources/logs/proto/wireless/performance/mobile/BatteryMetric.java` | **JADX** (not apktool/dex2jar/CFR/FernFlower). Origin comments (`loaded from:`) were added in JADX **1.3.0** (PR #1219, 2021-08-01). Printing them on inner classes was removed in commit `e6fde48b69` (2024-09-21, released in **1.5.1**). |
| `/* JADX WARN: ... */` and `throw new UnsupportedOperationException("Method not decompiled: ...")` | 230 files / 330 methods | JADX fallback stub emitter (`--show-bad-code` **off**; default). |
| `?? r13;` / `?? playList = new PlayList();` | 15 files with type-inference failures | JADX failed-type placeholder syntax. |
| `/* renamed from: ... reason: invalid class name */` + `C$AutoValue_*`, `C0200a`, `AnonymousClass11` | 985 files | JADX identifier sanitizer / collision renamer (default deobfuscation naming pass). |
| Same-package single-type imports still emitted (`import logs.proto...BatteryMetric;`) and integer bitmasks inlined from unrelated classes (`NotificationCompat.FLAG_GROUP_SUMMARY`, `FragmentTransaction.TRANSIT_EXIT_MASK` = `8192`) | `BatteryMetric.java`, `logs.proto...` | Pre-fix JADX constant inliner / import generator behavior. |
| Decoded `AndroidManifest.xml` + `res/<type>[-qual]/...` at repo root under `resources/` and `sources/`, plus raw `classes.dex` copied into `resources/` | Top-level directory names | JADX default CLI output layout (`jadx -d <out>` produces `<out>/resources` and `<out>/sources`); raw `classes*.dex` copied because `--no-res` was not used and the APK ZIP was traversed. |
| CRLF → LF conversion of `META-INF/MANIFEST.MF` and `META-INF/CERT.SF` | Both files match `apk_bytes.replace(b"\r\n", b"\n")` | JADX text-resource writer normalizes line endings to `\n` when extracting text entries (not Git `core.autocrlf`: Git blob also has 0 CRLF, no `.gitattributes` ever existed). |

**Recoverable version bound:** **JADX ≥ 1.3.0 and ≤ 1.5.0** (most likely a **1.4.x** release, 2022–2024),
run with default options (`--show-bad-code` disabled, comments level ≥ INFO, resource decoding enabled).
**Recovery recommendation:** pin a current JADX release (e.g. **1.5.x**) in Phase 02 tooling and re-decompile
**only the affected classes** from the untouched `bin/og/*.apk` into scratch space (`build/` or `/tmp`),
or re-run with `--comments-level debug --show-bad-code` to obtain instruction dumps, comparing against
`androguard` DEX disassembly. Never overwrite `sources/` or `resources/`.

---

## 5. APK vs. `resources/` vs. DEX comparison

### 5.1 Byte-level ZIP comparison (`resources/` vs. APK)

| Bucket | Count | Details |
|---|---:|---|
| APK non-directory entries | 3,112 | Includes `resources.arsc`, `classes*.dex`, 2,965 obfuscated `res/<short>.*` entries |
| Files in `resources/` | 3,515 | Decoded manifest + canonical `res/` + copied non-resource APK entries |
| Common paths | 146 | 12 byte-identical + 2 CRLF-only + 132 decoded XML |
| Byte-identical common files | **12** | `META-INF/CERT.RSA`, 2 `META-INF/services/*`, `android-support-multidex.version.txt`, `assets/dial/certs/README` + 2 Sonos CA `.crt` files, `build-data.properties`, `classes.dex` (9,997,872 B), `classes2.dex` (8,239,764 B), `com/google/api/client/googleapis/google.jks` (71,764 B), `org/codehaus/jackson/impl/VERSION.txt` |
| CRLF-normalized only | **2** | `META-INF/MANIFEST.MF`, `META-INF/CERT.SF` (otherwise byte-identical) |
| Decoded binary XML | **132** | `AndroidManifest.xml`, `assets/MusicClients.xml`, `assets/config.xml`, 129 `res/color*/...xml` state-list drawables (binary AXML in APK → text XML in JADX) |
| Other differing common files | **0** | No unexplained byte drift |
| APK-only entries | **2,966** | `resources.arsc` (1) + **2,965** path-shortened `res/<obfuscated>.*` files (1,805 `.png`/`.9.png`, 1,158 `.xml`, 1 `.html`, 1 extensionless `res/hq` = `raw/gtm_default_container_v1`) from Google's resource-path shrinking |
| `resources/`-only files | **3,369** | Canonical `res/<type>[-qualifiers]/<name>` paths reconstructed by JADX from `resources.arsc` |

### 5.2 File-based resource completeness

Across **3,094** file-based resources in `resources/res/` (excluding `values*`):
- **1,807 / 1,807 non-XML files** (`.png`, `.9.png`, `.webp`, `.html`, raw container) are **byte-identical**
  to an APK `res/*` entry.
- **1,287 XML drawables/layouts/anims/etc.** differ from APK bytes **solely** because JADX decoded binary
  AXML into text XML (and inlined some framework constants into `@android:...`/hex form).
- **0** non-XML APK resources are missing; **0** unexpected/corrupted binary files exist in `resources/`.
- `res/values/public.xml` has **7,203** `<public>` entries; all match APK `resources.arsc` IDs except **12**
  drawable keys where ARSC had `$avd_*__N` names that JADX sanitized to `res_0x7f08000N_avd_*__N`
  (IDs still match; only the sanitized alias name differs).

### 5.3 Manifest equivalence (APK binary vs. JADX text)

Both manifests contain **474 elements** in identical order. Every difference in attribute values is
JADX rendering: `@7F11013B` → `@string/...`, integer enum flags → named flags (`orientation`,
`stateNotNeeded|...`), and resource booleans/integers resolved via `resources.arsc`. No components,
intent filters, permissions, or metadata were lost in decoding.

### 5.4 Java sources vs. DEX classes and methods

| DEX file | Bytes | Classes | App classes* | Methods |
|---|---:|---:|---:|---:|
| `classes.dex` | 9,997,872 | 8,615 | 1,216 | 65,508 |
| `classes2.dex` | 8,239,764 | 8,069 | 3,074 | 54,241 |
| **Total** | **18,237,636** | **16,684** | **4,290** | **119,749** |

\*App classes = `com.google.android.music.*` (4,289) + `com.android.music.*` (1: `MediaAppWidgetProvider`).

Class-level reconciliation:
- **7,660 top-level DEX classes** → **7,587 `.java` files**:
  - 7,587 map 1:1 to files (including JADX `C$` aliases such as `C$$AutoValue_MixDescriptor.java`).
  - **72** have no file because they are D8-desugared **`$$Lambda$N`** classes restored as Java lambdas.
  - **1** (`com.google.android.music.mix.$AutoValue_MixDescriptor`) was written as `C$$AutoValue_MixDescriptor.java`.
- Remaining **9,024** DEX classes are nested/anonymous classes (`Outer$Inner`, `Outer$1`, AIDL `$Stub$Proxy`,
  163 `R` / `R$*` inner classes). Nested named classes are present inside their outer `.java` files; anonymous
  classes are emitted as `AnonymousClassN` or inlined at call sites by JADX.
- **330 `Method not decompiled` stubs**: **329** resolve to concrete DEX method bodies in `classes.dex` /
  `classes2.dex` (1 via erased generic bridge return type, 1 via inner-class collision alias `C0200a`);
  **1** is an abstract method (`FifeUrlUtilsHelper$Splitter$SplittingIterator.separatorStart`) that JADX
  stubbed inside a concrete anonymous subclass whose body lives at `Splitter$1$1.separatorStart` in DEX.
- **41 `R.java` files** exist in `sources/` (1 monolithic app `R.java` + 40 library `R.java` files), all
  generated by Google's original build and recovered by JADX. **`BuildConfig.java` is absent**, and
  **0 files reference `BuildConfig`**.

**Conclusion:** `resources/` and `sources/` are a **complete, self-consistent JADX decompilation of the
exact APK in `bin/og/`**. Nothing from the original APK is missing at the file/class level; all loss is
**decompilation fidelity loss** (failed control-flow/type reconstruction), which is recoverable because
the original DEX bytecode is intact and checked in.

---

## 6. Planned build path (for Phase 01–03; no build files created in Phase 00)

### Recommended module & toolchain architecture

1. **Single app module `:app`** (`com.android.application`), Groovy or Kotlin DSL, wrapper committed:
   - **JDK 17** + **AGP 8.1.x / 8.2.x** (compatible with `compileSdk 29..34`; avoids AGP 8.13/9.x defaults
     that force newer build-tools/compileSdk behavior while CI pins SDK packages explicitly).
   - **`compileSdk 29`** initially (matches original `platformBuildVersionCode=29`), **`minSdk 16`** and
     **`targetSdk 28`** initially (preserves original runtime behavior: legacy external-storage model,
     no Android 12 `exported` mandatory build gate at target 28, no Android 13 `POST_NOTIFICATIONS` /
     `READ_MEDIA_AUDIO` runtime gate on API ≤ 32 emulators). Raising `targetSdk`/`minSdk` is an explicit
     later decision—AndroidX moved to `minSdk 19` (Oct 2023), `21` (Apr 2024), and `23` (2025), so
     keeping `minSdk 16` requires **pinned pre-Oct-2023 AndroidX versions**.
   - **Java 8 source/target compatibility** (`VERSION_1_8`) — required for lambdas, method references,
     and interface default/static methods used by Google's Blaze build.
   - `multiDexEnabled true` + `MultiDexApplication` lineage (`minSdk 16` < 21).
   - `useLibrary 'org.apache.http.legacy'` — required by 88 imported `org.apache.http.*` types
     (and matches `<uses-library android:name="org.apache.http.legacy" android:required="false"/>`).
   - `buildFeatures { buildConfig false }` initially (no `BuildConfig` references exist).
   - `androidResources { noCompress ... }` only if needed; do **not** reuse `public.xml` or `R.java`.
2. **Reviewable migration into `:app` source sets (no snapshot edits in Phase 00):**
   - Per `PLAN.md` Phase 01 (*"Move or map … Keep changes reviewable and avoid duplicating large generated
     trees"*), Phase 01 should use `git mv` into `app/src/main/{java,res,assets}` +
     `app/src/main/AndroidManifest.xml` **or** map Gradle `sourceSets` with explicit `exclude`s plus a small
     repair overlay, driven by a **repeatable, pinned transform script** (`tools/stage/...`) so provenance
     from `33a516d` to build inputs is auditable (`git diff -M` shows renames + exact repairs; Git stores
     unchanged blobs once, so no 90 MB duplication). `bin/og/` remains untouched at its original path.
   - Delete/exclude all 41 `R.java` files, `res/values/public.xml`, `META-INF/CERT.*`/`MANIFEST.MF`,
     `classes*.dex`, and raw APK metadata from build source sets.
3. **Dependency strategy (see `02-dependencies-and-runtime-surface.md`):**
   - **Do not run Jetifier blindly** over decompiled code: app code mixes `android.support.v4/v7`
     (238 + 102 app files) with `androidx.work` / `androidx.mediarouter` / `androidx.browser`
     (48 app files), and embedded `FragmentActivity` extends `androidx.activity.ComponentActivity`.
     Choose one coherent support-library vs. AndroidX boundary:
     - **Option A (preferred for minimal app diff): keep `android.support.*` 28.0.0 namespace for app UI**
       (`com.android.support:appcompat-v7:28.0.0`, `recyclerview-v7:28.0.0`, `design:28.0.0`,
       `support-v4:28.0.0`, `multidex:1.0.3/2.0.1`), and either (a) drop/replace `androidx.work` usage
       with direct scheduling for offline scope or (b) keep `androidx.work:work-runtime:2.0.1` +
       `androidx.mediarouter:mediarouter:1.0.0` (which still depended on `com.android.support` 28 /
       `android.arch.lifecycle`, before AndroidX 1.0 enforcement). Validate AAR metadata conflicts in Phase 01.
     - **Option B: migrate app + vendor code fully to AndroidX** (mechanical import rewrite to
       `androidx.appcompat:appcompat:1.1.0`–`1.2.0`, `fragment:1.1.0`–`1.2.5`, `work-runtime:2.3.x`/`2.4.0`,
       `mediarouter:1.1.0`, `media:1.1.0`–`1.2.1`) — larger diff, but avoids mixing pre-AndroidX AARs.
   - Compile unavailable internal Google libraries (`com.google.android.play`, `com.google.android.libraries.bind`,
     Skyjam/Innerjam protobufs, etc.) **only** if reachable from offline startup/playback; stub/disable
     cloud/cast/ads/billing behind `Feature` / `MusicPreferences` / no-op factories in Phase 02 where safe.
   - Keep `androidx.work.Configuration.Provider` (implemented by `MusicApplication`) satisfied: either
     supply `work-runtime` + disable automatic `WorkManagerInitializer` provider in the staged manifest
     (on-demand init via `Configuration.Provider`), or adapt `MusicApplication` if WorkManager is removed.
4. **CI (Phase 03):** GitHub Actions on `ubuntu-latest`, `actions/setup-java@v4` (Temurin 17),
   Android SDK `platforms;android-29` (+ build-tools pinned), Gradle wrapper validation + dependency
   verification/caching, `./gradlew :app:assembleDebug`, baseline audit check, then headless Android
   emulator (API 28 or 29 Google APIs / AOSP x86_64) running the `LP-01` instrumentation test from
   `05-local-playback-acceptance.md`.

### Key risks to the planned build path
- **Mixed support/AndroidX + internal Google `R` classes** (`com.google.android.play.R`,
  `com.google.android.libraries.bind.R`) are not on public Maven: if those vendor classes are compiled
  from source, their `R` references must be rewritten to `com.google.android.music.R` or satisfied by
  small local non-transitive `R` stubs generated from resource names (never hardcoded IDs).
- **`MusicContentProvider.query` stub (3,450 DEX instructions)** sits on the critical path for browsing
  local tracks. Prefer pinned modern JADX re-decompilation of `MusicContentProvider` (and the 14 other
  syntax-broken files) from the untouched APK over hand-writing SQL routing.
- **API 28/29 emulator compatibility** is the primary target; API 31–34 raises `PendingIntent`
  mutability (`FLAG_IMMUTABLE`/`FLAG_MUTABLE`, 29 app call sites), foreground-service types/permissions,
  `POST_NOTIFICATIONS`, `READ_MEDIA_AUDIO` scoped storage, and non-SDK interface greylist enforcement
  (`sun.misc.Unsafe`, `libcore.*`, `dalvik.system.VMStack`).
