# Phase 01 — Gradle Android Project Port

This document records the Gradle build layout, pinned toolchain versions, dependency provenance, manifest/resource materialization, and decompiler compilation repairs completed in Phase 01 of [`PLAN.md`](../PLAN.md).

## Status & Exit Criteria

- **Single-module Android application project** created (`settings.gradle`, `build.gradle`, `gradle.properties`, `gradle/libs.versions.toml`, `app/build.gradle`, checked-in Gradle `8.2.1` wrapper).
- **Immutable Phase 00 reference artifacts untouched:** 0 changes under `bin/` or `resources/`; `python3 scripts/phase00_audit.py` passes **40/40** checks (`329/330` `Method not decompiled` stubs remain, `45/45` critical-path, `0` new stubs).
- **Clean compilation & packaging:** All **6,983 active Java files** compile under JDK 17 targeting Java 8 (down from 17,121 `javac` errors across 3,160 files), pass D8 dexing + core library desugaring, produce a valid debug-signed `app-debug.apk`, and pass `:app:testDebugUnitTest`.
- **GitHub Actions CI (`.github/workflows/ci.yml`):** Executes Phase 00 audit, resource-generator `--check`, Python unit tests, Gradle wrapper validation, pinned JDK 17 + Android SDK setup, `./gradlew :app:assembleDebug :app:testDebugUnitTest`, automated APK inspection, and artifact upload on pushes and PRs without requiring any secrets.
- **Honest scope note:** Phase 01 establishes a reproducible Gradle build and valid debug APK artifact. **Runtime emulator installation, offline startup without Google account/network, and end-to-end local audio playback (`OFFLINE_LOCAL_PLAYBACK_V1`) have not yet been verified** and remain the focus of Phases 02–03.

## Pinned Toolchain

| Component | Version | Verification / Rationale |
| --- | --- | --- |
| JDK (Gradle runtime) | 17 (Temurin) | Minimum required by AGP 8.2.x |
| Java bytecode level | 8 (`sourceCompatibility`/`targetCompatibility = 1.8`) | Matches JADX-decompiled sources and `minSdk 16` + desugaring |
| Gradle Wrapper | `8.2.1` (`gradle-8.2.1-bin.zip`) | Verified SHA-256 `03ec176d388f2aa99defcadc3ac6adf8dd2bce5145a129659537c0874dea5ad1`; `gradle-wrapper.jar` SHA-256 `a8451eeda314d0568b5340498b36edf147a8f0d692c5ff58082d477abe9146e4` |
| Android Gradle Plugin | `8.2.2` | Compatible with Gradle 8.2.1 and JDK 17 |
| `compileSdk` | `29` | Preserved from original manifest (`android.suppressUnsupportedCompileSdk=29` in `gradle.properties`) |
| `buildToolsVersion` | `34.0.0` | Matches AGP 8.2.2 default (`aapt2` / `apksigner` verified in CI) |
| `minSdk` / `targetSdk` | `16` / `28` | Preserved verbatim from original manifest |
| `applicationId` / `namespace` | `com.google.android.music` | Preserved verbatim (`versionCode = 82611`, `versionName = "8.22.8261-1.P"`) |
| Legacy Apache HTTP | `useLibrary "org.apache.http.legacy"` | Required by 108 source files importing `org.apache.http.*` on API 23+ |
| Core Library Desugaring | `com.android.tools:desugar_jdk_libs:2.0.4` | Java 8 library support on `minSdk 16` |

### Key `gradle.properties` flags

- `android.useAndroidX=false` & `android.enableJetifier=false`: The 8.22.8261-1.P snapshot originates from Google's internal Blaze mid-AndroidX hybrid era where in-tree `androidx.*` and `com.google.android.material.*` classes directly subclass `android.support.*` and `android.arch.*`. Swapping those libraries with standalone Maven AARs or running Jetifier would break those mixed class hierarchies.
- `android.nonFinalResIds=false` & `android.nonTransitiveRClass=false`: Preserves `final` constant resource IDs for `switch`/`case` statements and allows thin build-time delegating library `R.java` alias classes to compile under JLS §15.28.

## Source-Set & Resource Mapping

To keep diffs reviewable and preserve the immutable Phase 00 reference tree, `app/build.gradle` maps existing directories rather than copying `sources/` or `resources/`:

- **Java sources (`7,587` total → `6,983` active, `604` excluded):**
  - `app/src/main/java` (hand-written PlayPhoenix sources) + `../sources`
  - Excluded `**/R.java` (41 hardcoded-ID decompiled `R.java` files) — replaced by AGP's `com.google.android.music.R` plus `GenerateLibraryRAliasesTask` (registered via `androidComponents.onVariants` + `addGeneratedSourceDirectory`), which emits **40 delegating `R.java` alias files** referencing `com.google.android.music.R` (zero hardcoded `0x7f` literals).
  - Excluded unused embedded JUnit/Hamcrest test classes (`104` files, `0` app refs).
  - Excluded 9 standalone vendor trees (`459` files) replaced by pinned Maven artifacts (table below).
- **Assets:** `app/src/main/assets` + `../resources/assets` (no duplication).
- **Classpath resources:** `app/src/main/resources` only (contains `META-INF/services/com.google.protobuf.GeneratedExtensionRegistryLoader`). `../resources` is **never** added as a classpath resource directory so upstream signing files (`META-INF/CERT.*`), extracted `classes*.dex`, and legacy `google.jks` are never packaged.
- **Release PNG crunching:** `crunchPngs = false` in `release` because snapshot PNGs (including 177 compiled 9-patches with `npTc` chunks) are already pre-crunched.

## Deterministic Resource & Manifest Overlays (`scripts/generate_phase01_resources.py`)

Verified byte-for-byte in CI via `--check` and unit-tested in `tests/test_phase01_resources.py`:

| Generated file | Purpose |
| --- | --- |
| `app/src/main/AndroidManifest.xml` | Derived from `resources/AndroidManifest.xml`: strips `package`, `versionCode`, `versionName`, `compileSdkVersion*`, `platformBuildVersion*`, and `<uses-sdk>` (moved to `app/build.gradle`); deduplicates repeated `<original-package android:name="com.android.music"/>`; restores all **11 `$` binary inner-class component names** cross-checked against original binary AXML in `bin/og/*.apk`. |
| `app/src/main/res/values/ids.xml` | Materializes **139 standalone `R.id` entries** from `docs/phase00/public_only_symbols.tsv` (the other 157 public-only IDs are already declared as `<enum>`/`<flag>` names in `resources/res/values/attrs.xml`). |
| `app/src/main/res/values{,-land,-large-land}/layouts_aliases.xml` | Restores JADX-dropped ARSC layout alias `nowplaying_art_page` across its exact 3 configurations. |
| `app/src/main/res/values/attrs_styleables.xml` | Reconstructs all **148 `<declare-styleable>` blocks** (including empty-array styleables `ActionMenuView`, `AppDataSearch`, and `BindingConstraintLayout`, referencing global attrs and 139 public `android:*` attrs without `format=` redeclaration). |
| `app/src/main/res/values-ldrtl-v17/styles.xml` | Losslessly merges `values-ldrtl/styles.xml` and `values-ldrtl-v17/styles.xml` (**29 RTL styles**: 14 `ldrtl`-only, 1 `v17`-only, 14 `v17` strict supersets) because AGP folds implicit API 17 into `values-ldrtl`. |
| `app/src/main/resources/META-INF/services/com.google.protobuf.GeneratedExtensionRegistryLoader` | Exact copy of protobuf's `ServiceLoader` entry. |

### `syncDecodedResources` XML normalizations (applied in `build/` only; `resources/res/` unchanged)

1. Excludes `values/public.xml` (after materializing overlays above) and both unmerged `values-ldrtl{,-v17}/styles.xml`.
2. Escapes 62 unescaped `&apos;` and 19 unescaped `&quot;` across 20 `arrays.xml` / `plurals.xml` files (avoids NPE in AGP's `TableExtractor`).
3. Moves JADX's raw `ARSC ATTR_MIN` item (`?0x1000001="1"`) to `min="1"` on `<attr name="itemMaxLines">` in `values/attrs.xml`.
4. Fixes unescaped `%` in Malay translation `values-ms-rMY/strings.xml` (`%1$d%` → `%1$d%%`).
5. Replaces raw hex `0x7fffffff` with enum name `undefined` for `FlowLayoutManager` margin styles in `values/styles.xml`.

## Dependency Provenance

### Replaced with pinned Maven artifacts (`459` vendor + `104` test files excluded)

| Coordinate | Excluded tree(s) | Files | License / Source | Notes |
| --- | --- | ---: | --- | --- |
| `com.android.support:multidex:1.0.3` | `android/support/multidex/**` | 4 | Apache-2.0 (Google Maven) | MultiDex runtime for `minSdk 16` |
| `javax.inject:javax.inject:1` | `javax/inject/**` | 1 | Apache-2.0 (Maven Central) | JSR-330 annotations |
| `com.jakewharton:disklrucache:2.0.2` | `com.jakewharton.disklrucache` | 3 | Apache-2.0 (Maven Central) | Disk LRU cache |
| `com.squareup.okhttp:okhttp:2.7.2` | `com/squareup/okhttp/**` | 95 (w/ okio) | Apache-2.0 (Maven Central) | HTTP client |
| `com.squareup.okio:okio:1.6.0` | `okio/**` | (incl. above) | Apache-2.0 (Maven Central) | I/O library for OkHttp 2.7.2 |
| `org.codehaus.jackson:jackson-core-asl:1.9.4` | `org/codehaus/jackson/**` | 65 | Apache-2.0 (Maven Central) | Legacy Jackson 1 core |
| `com.fasterxml.jackson.core:jackson-core:2.9.10` | `com/fasterxml/jackson/**` | 52 | Apache-2.0 (Maven Central) | Jackson 2 core |
| `com.android.volley:volley:1.2.1` | `com/android/volley/**` | 36 | Apache-2.0 (Google Maven) | `1.1.1` was JCenter-only; `1.2.1` is source-compatible |
| `com.google.ads.interactivemedia.v3:interactivemedia:3.14.0` | `a/**`, `com/google/{a,b,c}/**`, `com/google/ads/interactivemedia/**` | 203 | Google IMA SDK (Google Maven) | `transitive = false` (`play-services-ads-identifier` is already in-tree); removes all 9 obfuscated package-vs-class clashes |
| `junit:junit:4.13.2` (`testImplementation`) | `junit/**`, `org/junit/**`, `org/hamcrest/**` | 104 | EPL-1.0 (Maven Central) | Replaces unused embedded test trees |

### Intentionally kept in-tree

- **`com/google/android/exoplayer/**` (128 files):** ExoPlayer `r1.5.16` was JCenter-only and is absent from Maven Central and Google Maven.
- **`com/google/protobuf/**` (103 files):** Custom-matched protobuf lite/nano runtime generated alongside internal Google protos.
- **`android/support/**`, `androidx/**`, `android/arch/**`, `com/google/android/material/**`, `com/google/android/gms/**`:** Hybrid Blaze snapshot with tightly coupled internal/obfuscated APIs.

### Compile-only hidden platform stubs (`app/src/compileStubs/java`)

Packaged into `platform-stubs.jar` and added via `compileOnly` (verified by CI DEX inspection never to appear in `classes*.dex`):

- `android.content.pm.IPackageStatsObserver`
- `dalvik.system.VMStack`
- `libcore.io.Memory`
- `sun.misc.Unsafe`

## Decompiler Compilation Repairs Summary

To achieve a genuine green `:app:assembleDebug` (rather than shipping a scaffold that fails compilation), systematic minimal JADX decompilation repairs were applied across **1,382** files in `sources/`, reducing `javac` errors from **17,121** (across 3,160 files) to **0**:

| Error family | Root cause in JADX 1.4.x output | Repair applied |
| --- | --- | --- |
| Protobuf `GeneratedMessageLite` inner types (701 files) | Unqualified inner builder/enum references under `javac` | Qualified outer references and deduplicated broken imports |
| Anonymous interface constructors & synthetic `this$0` | JADX emitted `new Interface(this)` and explicit `final /* synthetic */ Outer this$0;` on non-static inner classes (colliding with `javac`'s own synthetic `this$0`) | Dropped invalid `(this)` args, removed explicit `this$0` fields in non-static inner classes, rewrote `this.this$0` → `Outer.this`, restored explicit outer `this` arg on `static` inner classes |
| Generic signatures, casts, bridges, exceptions | Lost type parameters, self-delegating `/* bridge */ /* synthetic */` methods, `throws Throwable` erasure on Guava `Throwables` | Restored targeted casts/wildcards, removed self-delegating bridges while keeping visibility-widening `super.*` bridges, restored `throws X` on `Throwables` |
| Missing DEX `<clinit>` `$SwitchMap$` tables | Unrecovered enum switch maps in `ContainerDescriptor.AnonymousClass1` (27 `Type` entries) and `HomeActivity.AnonymousClass3` (14 `Screen` entries) | Extracted exact mappings directly from immutable `resources/classes2.dex` |
| `ThrowableExtension.<clinit>()` stub | JADX `Method not decompiled` stub in static initializer failed JLS `initializer must be able to complete normally` | Reconstructed bytecode-equivalent 18-line initializer from the embedded DEX disassembly (`330 → 329` stubs) |
| `Flow` analysis (732 errors across 283 files) | Misplaced `try`/`catch` boundaries (18 files, incl. `AppCompatViewInflater`, `AssetDataSource`, `ContentDataSource`, `ClientSyncStateHelpers`, `DynamiteModule`, `MusicContentProvider`), swapped `catch` specificity (`ArtDownloadTask`, `Loader`), uninitialized locals, blank `final` fields on ProGuard-stripped ctors, missing `return` tails, unreachable JADX statements, non-effectively-final captures, hoisted `throw th;` | Restored original `try`/`catch` scopes where JADX closed `try` early; reordered narrower `catch` clauses before parent types; zero-initialized uninitialized locals; removed `final` on blank fields of stripped ctors (or ended dead stripped ctors with `UnsupportedOperationException("Stripped ctor")`); added `final` capture locals before anonymous inner classes; replaced hoisted `throw th;` with runtime/error-preserving rethrow idiom; guarded never-thrown checked `catch` clauses cleanly |

## CI APK Verification

In addition to compiling and running `:app:testDebugUnitTest`, `.github/workflows/ci.yml` verifies on every build:

1. `app/build/outputs/apk/debug/app-debug.apk` exists, with byte size and SHA-256 recorded in the workflow summary.
2. `aapt2 dump badging` reports `com.google.android.music` (`82611` / `8.22.8261-1.P`) and launchable activity `com.android.music.activitymanagement.TopLevelActivity`.
3. `apksigner verify --print-certs` succeeds and confirms signing by the local `CN=Android Debug` key (not Google's upstream `CERT.RSA`).
4. No `.jks` / `.keystore` files are packaged in the APK.
5. Direct DEX `class_defs` inspection confirms none of the 4 compile-only platform stub classes leaked into any `classes*.dex`.
6. Uploads `playphoenix-debug-apk` and `unit-test-results` workflow artifacts.

## Handoff to Phase 02

With full clean-checkout compilation and debug APK assembly green in CI, Phase 02 can move directly to runtime recovery:

- Audit and resolve the **45 critical-path `Method not decompiled` stubs** (`docs/phase00/decompiler_stubs.tsv`) encountered during startup, library browsing, and local playback.
- Review any `Flow`-repaired methods on the active `OFFLINE_LOCAL_PLAYBACK_V1` code path (e.g., `Store`, `MediaStoreImporter`, `MusicPlaybackService`).
- Install and launch `app-debug.apk` on an Android emulator offline without a Google account or Play Music backend; gate cloud onboarding/sync/billing cleanly.
- Add targeted unit tests and emulator instrumentation coverage for local audio playback using `tests/fixtures/`.
