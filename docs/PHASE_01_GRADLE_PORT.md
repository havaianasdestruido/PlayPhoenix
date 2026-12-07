# Phase 01 — Gradle Android Project Port

## Summary

Phase 01 ports the decompiled **Google Play Music 8.22.8261-1.P** (`com.google.android.music`, `versionCode 82611`) snapshot into a reproducible, single-module Android Gradle project (`:app`) with a checked-in Gradle wrapper, pinned toolchain/dependencies, deterministic resource materialization, and GitHub Actions CI that builds an unsigned-by-Google debug APK (`app-debug.apk`) and runs JVM unit tests from a clean checkout without secrets or machine-local SDK paths.

In addition to Gradle scaffolding, all **parse, name-resolution (`ATTR`), type-checking, and definite-assignment/exception-flow (`FLOW`)** defects across the 7,021 active Java sources were resolved so `./gradlew :app:assembleDebug :app:testDebugUnitTest` passes end-to-end (AAPT2, manifest merger, `javac`, D8 multidex, core library desugaring, APK packaging, debug signing, APK inspection, and JUnit 4 smoke tests) on GitHub Actions.

> **Scope honesty:** Passing Phase 01 means the project compiles cleanly and produces a verified debug APK artifact on CI (`15,490,816` bytes vs. `15,921,930` bytes for the reference APK at first green run `47860108572`). **It does not mean the APK has been booted or tested on an emulator yet.** The 330 JADX `Method not decompiled` stubs (45 on critical paths), runtime crash fixes, offline cloud/account gating, and end-to-end local audio playback testing belong to **Phases 02–03** (see [`PLAN.md`](../PLAN.md)).

### Immutability guarantees preserved

- `bin/og/com.google.android.music_8.22.8261-1.P-82611_minAPI16(nodpi)_apkmirror.com.apk` — **untouched** (SHA-256 verified by `scripts/phase00_audit.py`).
- `resources/` (3,498 `res/` files across 305 qualifier directories, `assets/`, `classes.dex`, `classes2.dex`, `META-INF/`, `google.jks`) — **untouched**; transformed only into `app/build/generated/` by deterministic Gradle tasks.
- `docs/phase00/` baseline artifacts — **untouched**.
- No new `UnsupportedOperationException("Method not decompiled: ...")` stubs introduced (`330/330` total, `45/45` critical-path, `0` new; verified by `scripts/phase00_audit.py`).
- No top-level `.java` files renamed under `sources/`, keeping 1:1 DEX class traceability (`java.every_top_level_type_traces_to_dex`).

---

## Pinned toolchain and SDK versions

All versions are pinned in [`gradle/libs.versions.toml`](../gradle/libs.versions.toml), [`gradle/wrapper/gradle-wrapper.properties`](../gradle/wrapper/gradle-wrapper.properties), and [`.github/workflows/ci.yml`](../.github/workflows/ci.yml):

| Component | Pinned Version | Verification / Rationale |
| --- | --- | --- |
| JDK | Temurin **17** | Required by AGP 8.x (`sourceCompatibility`/`targetCompatibility` set to Java 8). |
| Gradle Wrapper | **8.2.1** (`bin`) | Official wrapper validated by `gradle/actions/wrapper-validation@v6`. Distribution SHA-256: `03ec176d388f2aa99defcadc3ac6adf8dd2bce5145a129659537c0874dea5ad1`; `gradle-wrapper.jar` SHA-256: `a8451eeda314d0568b5340498b36edf147a8f0d692c5ff58082d477abe9146e4`. |
| Android Gradle Plugin | **8.2.2** | Highest AGP 8.2 patch compatible with Gradle 8.2.1 and `compileSdk 29`. |
| `compileSdk` | **29** | Matches reference APK manifest metadata. |
| `buildToolsVersion` | **34.0.0** | Minimum required by AGP 8.2.2 (provides modern AAPT2 / `d8` / `apksigner`). |
| `minSdk` / `targetSdk` | **16** / **28** | Matches reference APK (`minAPI16`, pre-Android-12 exported-component rules deferred to later API bump). |
| Core Library Desugaring | `com.android.tools:desugar_jdk_libs:2.0.4` | Enables `java.time` / Java 8 library backports down to API 16. |
| Legacy Apache HTTP | `useLibrary 'org.apache.http.legacy'` | Required by legacy Google Play Music & `repackaged` HTTP clients under API 29. |
| Multidex | `multiDexEnabled true` + `com.android.support:multidex:1.0.3` | Reference APK contains `classes.dex` + `classes2.dex` (>64K method refs). |
| Application ID / Namespace | `com.google.android.music` | Preserved from original APK (`versionCode 82611`, `versionName "8.22.8261-1.P"`). |

### Key `gradle.properties` flags

- `org.gradle.jvmargs=-Xmx3072m -Dfile.encoding=UTF-8` and `org.gradle.parallel=true` — sized for single-pass compilation of 7,021 Java files on 2–4 core CI runners.
- `android.useAndroidX=false` / `android.enableJetifier=false` — the snapshot ships a hybrid support-library tree (`android.support.*` plus `androidx.*` Room/WorkManager/MediaRouter classes) that cannot be safely rewritten by Jetifier.
- `android.nonFinalResIds=false` / `android.nonTransitiveRClass=false` — legacy `switch (id)` statements and transitive resource references depend on `static final` resource constants.
- `android.defaults.buildfeatures.buildconfig=false` (explicitly re-enabled in `app/build.gradle`) — suppresses AGP 8 deprecation noise while exposing `com.google.android.music.BuildConfig`.

---

## Project structure and deterministic build tasks

```text
settings.gradle                      # FAIL_ON_PROJECT_REPOS (google(), mavenCentral()), :app
build.gradle                         # Root plugin declaration (AGP 8.2.2)
gradle.properties                    # JVM heap & legacy resource/support flags
gradle/libs.versions.toml            # Version catalog
gradle/wrapper/                      # Official Gradle 8.2.1 wrapper + distribution checksum
app/build.gradle                     # Application config, source mappings, 4 custom tasks, deps
app/src/main/
  AndroidManifest.xml                # Generated AGP 8 manifest (56,725 B)
  java/android/content/pm/
    IPackageStatsObserver.java       # Compile-time Apache-2.0 stub for hidden AOSP AIDL interface
  res/
    values/ids.xml                   # Generated: 296 public.xml-only <item type="id"/>
    values/styleables.xml            # Generated: 148 <declare-styleable> blocks
    values{,-land,-large-land}/
      layouts.xml                    # Generated: nowplaying_art_page layout aliases
    values-ldrtl-v17/
      styles_ldrtl_dedup.xml         # Generated: 14 non-overlapping styles from values-ldrtl
app/src/test/java/com/google/android/music/
  Phase01BuildConfigTest.java        # JUnit 4 smoke tests (BuildConfig, R, compat R)
scripts/generate_phase01_resources.py # Deterministic stdlib generator (--check verified in CI)
.github/workflows/ci.yml             # Node 24 actions (@v7/@v6), audit, assemble, APK verify
```

### Generated resources (`scripts/generate_phase01_resources.py`)

Seven tracked files under `app/src/main/` are deterministically generated from `resources/` and `sources/**/R.java` (verified via `--check` in CI):

1. **`AndroidManifest.xml`** — removes the obsolete `package="com.google.android.music"` attribute (moved to `namespace` in `app/build.gradle`), deduplicates the duplicate `<original-package android:name="com.android.music"/>` flagged in Phase 00, and strips compiled-only attributes rejected by AGP 8's manifest merger.
2. **`res/values/ids.xml`** — materializes all **296** `id` symbols that existed only in `resources/res/values/public.xml` (see `docs/phase00/public_only_symbols.tsv`).
3. **`res/values{,-land,-large-land}/layouts.xml`** — restores the **1** dropped `public.xml`-only layout alias (`nowplaying_art_page`).
4. **`res/values/styleables.xml`** — reconstructs all **148** `<declare-styleable>` attribute arrays from the decompiled `R.java` files (handling mixed `R.attr.*` references and `0x0101xxxx` Android framework IDs).
5. **`res/values-ldrtl-v17/styles_ldrtl_dedup.xml`** — extracts the 14 non-overlapping styles from `resources/res/values-ldrtl/styles.xml` to eliminate duplicate style errors against `values-ldrtl-v17/styles.xml`.

### Custom Gradle tasks (`app/build.gradle`)

To keep `resources/` untouched and avoid renaming files inside `sources/`, `app/build.gradle` wires four variant-scoped tasks via the AGP Android Components API:

1. **`SyncLegacyResourcesTask`** — copies `resources/res/` into `app/build/generated/`, excluding `values/public.xml` and `values-ldrtl/styles.xml`, and applying narrow AAPT2 compatibility fixes on copy:
   - escaping bare apostrophes/quotes (`&apos;` / `&quot;`) in string literals,
   - fixing JADX-emitted raw theme reference `?0x1000001` and `values-ms-rMY/strings.xml:20`,
   - normalizing `0x7fffffff` integer overflow literals in `values/styles.xml:1794-1800`.
   - Note: `crunchPngs false` is set because 177 pre-compiled 9-patch PNGs (`npTc` chunks) in `resources/res/` are already crunched and fail double-crunching under AAPT2.
2. **`SyncLegacyClasspathResourcesTask`** — copies required classpath metadata such as `META-INF/services/com.google.protobuf.GeneratedExtensionRegistryLoader` while explicitly excluding `google.jks`, `build-data.properties`, `android-support-multidex.version.txt`, and upstream signing files (`META-INF/*.SF`, `*.RSA`, `*.MF`). CI asserts these excluded files are absent from `app-debug.apk`.
3. **`GenerateCompatRTask`** — generates forwarding `R.java` shims for the 40 secondary library package namespaces whose original `sources/**/R.java` files were excluded in favor of AGP's merged `com.google.android.music.R`.
4. **`SyncImaSdkTask` (`@CacheableTask`)** — mirrors the bundled Google Interactive Media Ads (IMA) SDK 3.1.3 Java sources (unavailable from Maven because historical `3.7.4–3.13.1` Bintray artifacts are defunct and Google's legacy `group-index.xml` returns HTTP 500), using a linear $O(n)$ character scanner (avoiding regex backtracking stack overflows on large JADX block comments) to disambiguate ProGuard package/class name collisions (e.g., `com.google.ads.interactivemedia.v3.a.a` → `ima_a` / `*_pkg`, including `new ` and `@` annotation prefixes).

---

## Reconstructed third-party dependencies

All external dependencies are resolved strictly from `google()` and `mavenCentral()` (`FAIL_ON_PROJECT_REPOS`), with zero local JARs and zero proprietary repositories:

| Artifact | Version | License | Excluded from `sources/` | Notes |
| --- | --- | --- | --- | --- |
| `com.android.support:multidex` | `1.0.3` | Apache-2.0 | `android/support/multidex/**` | Matches legacy multidex runtime. |
| `com.squareup.okhttp:okhttp` | `2.7.2` | Apache-2.0 | `com/squareup/okhttp/**` | Exact OkHttp 2.x API match. |
| `com.squareup.okio:okio` | `1.6.0` | Apache-2.0 | `okio/**` | Companion to OkHttp 2.7.2. |
| `org.codehaus.jackson:jackson-core-asl` | `1.9.4` | Apache-2.0 | `org/codehaus/jackson/**` | Jackson 1.x streaming parser. |
| `com.fasterxml.jackson.core:jackson-core` | `2.9.10` | Apache-2.0 | `com/fasterxml/jackson/core/**` | Jackson 2.x streaming parser. |
| `com.jakewharton:disklrucache` | `2.0.2` | Apache-2.0 | `com/jakewharton/disklrucache/**` | Exact DiskLruCache API match. |
| `javax.inject:javax.inject` | `1` | Apache-2.0 | `javax/inject/**` | JSR-330 annotations. |
| `com.android.volley:volley` | `1.2.1` | Apache-2.0 | `com/android/volley/**` | `1.1.1` incompatible; `1.2.1` preserves API. |
| `com.google.guava:guava` | `28.1-android` | Apache-2.0 | `com/google/common/**` (keeps `android/**`, `flogger/**`) | Android flavor compatible with API 16 + desugaring. |
| `com.google.protobuf:protobuf-javalite` | `3.11.1` | BSD-3-Clause | `com/google/protobuf/**` (keeps `nano/**`, `DescriptorProtos`, `GeneratedExtensionRegistryLoader`, `BlazeGeneratedExtensionRegistryLiteLoader`, `java_com_google...GeneratedExtensionRegistryLite`) | Do not upgrade past `3.11.1` without regenerating app protos; callers use `GeneratedExtensionRegistryLoader.load(ExtensionRegistryLite.class)`. |
| `junit:junit` | `4.13.2` | EPL-1.0 | `org/junit/**`, `junit/**` (104 dead main files) | `testImplementation` only. |

### Intentionally retained in `sources/` (not swapped for Maven)

- **`android/support/*` & `androidx/*`**: the APK embeds a reverse-Jetified hybrid (AndroidX Core 1.1/1.2+ classes mapped into `android.support.*`), so substituting `com.android.support:28.0.0` causes missing-API regressions.
- **`com/google/android/exoplayer`**: ExoPlayer `r1.5.16` is no longer published on Maven Central / Google Maven.
- **`com/google/ads/interactivemedia/v3`**: handled via `SyncImaSdkTask` (Bintray defunct).
- **`com/google/android/gms` & Play/Google internal packages**: tightly coupled obfuscated Play services snapshot (`zz*` symbols).

### Hidden Android API stub

- `app/src/main/java/android/content/pm/IPackageStatsObserver.java` — minimal Apache-2.0 compile-time stub matching AOSP's hidden `IPackageStatsObserver` AIDL interface. `android.view.ViewDebug` (3 references) compiles cleanly against API 29 without stubbing.

---

## Compilation recovery summary

Across **7,587** total `.java` files in `sources/` (**7,021** active after vendor/R/test exclusions), **1,380** files in `sources/` received targeted decompiler repairs to reach zero `javac` errors (OpenJDK `17.0.21.1`):

| Stage | Initial Errors (Files) | Final Errors | Principal Root Causes Fixed |
| --- | --- | --- | --- |
| AAPT2 / Resources / Manifest | Resource/manifest failures | **0** | Generated manifest/ids/styleables/layouts, `values-ldrtl-v17` dedup, XML quote escaping, `crunchPngs false`, `0x7fffffff` & `?0x1000001` fixes. |
| `javac` `PARSE` | 47 (12) | **0** | Malformed JADX syntax artifacts (`PlatformProvider.java` and 12 grammar-broken files). |
| `javac` `ENTER` / `ATTR` | 18,335 (3,081) | **0** | Duplicate & self-name imports, 720 redundant self-inner generic type args, cyclic inheritance (`impl/data/d.java:153`), `ima_a` package/type collisions, JLS §6.5.2 field-vs-member-type shadowing, duplicate `catch` parameter shadowing, `AutoValue_*` / anonymous interface constructor args, erased bridge & visibility overrides, `GeneratedExtensionRegistryLoader.load(...)`, ProGuard inner-class collisions (`c/a/a.java`). |
| `javac` `FLOW` | 526 | **0** | Unassigned blank instance `final` fields across ProGuard-stripped classes (210 + 11 fields), 9 duplicate synthetic `this$0` inner-class fields, 241 uninitialized local declarations, 76 missing trailing `return` statements, 75 dead checked-exception `catch` blocks, 62 unreported checked exceptions / JADX split-`finally` `throw th` rethrows, 20 unreachable statements, 9 final reassignments, 2 duplicate catches, and `ThrowableExtension.<clinit>` completion (preserving its UOE stub string). |
| D8 / Desugar / Packaging / Unit tests | — | **0** | Passed on the first complete `javac` run with zero D8 or packaging errors. |

### Notable JADX decompiler bugs repaired (beyond pure syntax/type noise)

- **DEX-decoded `$SwitchMap` tables:** Restored exact enum-ordinal switch arrays directly from `resources/classes2.dex` for `ContainerDescriptor$1` (27 entries) and `HomeActivity$3` (14 entries).
- **`com.google.android.gms.common.data.DataHolder`:** Fixed tail-merge corruption where `Integer`, `byte[]`, `Double`, and `Float` column writes fell through to an unconditional `cursorWindow2.putLong(j, i2, i3)`.
- **`com.google.android.exoplayer.extractor.ExtractorSampleSource`, `OggUtil`, `com.google.android.music.ui.MultiRowClusterView`, `CpDecryptingInputStream`, `com.android.ahat.dominators.Dominators`, `android.support.v7.util.DiffUtil`:** Removed bogus `continue;` statements or added missing `else { break; }` exits on `while (true)` loops that caused both unreachable-statement compile errors and would have looped infinitely at runtime.
- **`com.google.android.exoplayer.extractor.webm.WebmExtractor`:** Restored missing `(i3 = this.displayWidth)` assignment in display aspect-ratio calculation.
- **`com.google.api.client.repackaged.com.google.common.base.Throwables`:** Restored erased generic `throws X` (was `throws Throwable`).
- **`com.google.c.a.c`:** Fixed infinite self-recursion to `a((Appendable) sb, it)`.
- **`com.google.devtools.build.android.desugar.runtime.ThrowableExtension`:** Guarded the un-decompiled `<clinit>` stub behind a false system property check and initialized `API_LEVEL` / `STRATEGY` so the static initializer completes normally without altering `decompiler_stubs.tsv` count (`330`).

---

## Reproducing the build locally

Prerequisites: **JDK 17**, **Python 3.8+**, and **Android SDK** (`ANDROID_HOME` containing `platform-tools`, `platforms;android-29`, and `build-tools;34.0.0`).

```sh
# 1. Baseline audit (non-strict repair mode) + Python tests + generated-resource check
python3 scripts/phase00_audit.py
python3 -m unittest discover -s tests -v
python3 scripts/generate_phase01_resources.py --check

# 2. Check Gradle wrapper version
./gradlew --no-daemon --version

# 3. Assemble debug APK and run JVM unit tests
./gradlew --no-daemon :app:assembleDebug :app:testDebugUnitTest
```

Outputs:
- Debug APK: `app/build/outputs/apk/debug/app-debug.apk`
- Unit test report: `app/build/reports/tests/testDebugUnitTest/index.html`

---

## Phase 01 exit criteria status

- [x] `./gradlew --version` and `./gradlew :app:assembleDebug` run cleanly from a clean checkout using pinned, documented prerequisites.
- [x] GitHub Actions CI ([`.github/workflows/ci.yml`](../.github/workflows/ci.yml)) executes the same Gradle wrapper commands, verifies APK contents/exclusions and protobuf `ServiceLoader` metadata, and uploads `playphoenix-debug-apk` and `unit-test-reports` artifacts.
- [x] Reproducible without local-only files, manual IDE steps, local JARs, or CI secrets.

## Hand-off to Phase 02

With clean compilation and APK assembly achieved in Phase 01, Phase 02 can proceed directly to runtime recovery:
1. Triage and reconstruct the 45 critical-path `Method not decompiled` stubs (out of 330 total in `docs/phase00/decompiler_stubs.tsv`) affecting startup, library browsing, and `MusicPlaybackService`.
2. Boot `app-debug.apk` on an offline Android emulator (no Google account, no Play Music backend) and capture startup/navigation logcat traces.
3. Gate retired cloud/account/Nautilus/Cast/ads entry points cleanly so local audio discovery and playback (`OFFLINE_LOCAL_PLAYBACK_V1`) run without crashing.
4. Expand JVM unit tests and instrumentation tests, plus audit legacy embedded tokens/metadata.
