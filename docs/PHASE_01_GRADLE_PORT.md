# PHASE 01 — Gradle Android Project Port & Build Recovery

This document records the Phase 01 port of the decompiled **Google Play Music `8.22.8261-1.P`** (`com.google.android.music`, `versionCode = 82611`) snapshot into a reproducible, single-module Android Gradle project that builds a signed debug APK (`app-debug.apk`) and runs JVM unit tests from a clean checkout on GitHub Actions.

> **Scope honesty:** Passing `:app:assembleDebug` and JVM smoke tests fulfills the **Phase 01** exit criteria. It does **not** prove the app launches cleanly or plays local audio on a device/emulator yet — 327 decompiler `Method not decompiled` stubs (including 45 critical-path stubs) and offline/no-account startup gating are tracked for **Phase 02–03** ([`PLAN.md`](../PLAN.md)).

---

## 1. Pinned Toolchain & Module Configuration

| Setting | Value | File |
| --- | --- | --- |
| Gradle wrapper | `8.2.1` (`bin`, SHA-256 `a8451eeda314d0568b5340498b36edf147a8f0d692c5ff58082d477abe9146e4`) | `gradle/wrapper/gradle-wrapper.properties` |
| Android Gradle Plugin | `8.2.2` | `gradle/libs.versions.toml` |
| Build JDK (CI) | Eclipse Temurin `17` (`ubuntu-24.04`) | `.github/workflows/ci.yml` |
| Java bytecode / source | Java `8` (`VERSION_1_8`) + `desugar_jdk_libs:2.0.4` | `app/build.gradle` |
| `compileSdk` / `buildTools` | `29` / `34.0.0` | `gradle/libs.versions.toml` |
| `minSdk` / `targetSdk` | `16` / `28` | `gradle/libs.versions.toml` |
| `namespace` / `applicationId` | `com.google.android.music` | `app/build.gradle` |
| `versionCode` / `versionName` | `82611` / `8.22.8261-1.P` | `app/build.gradle` |
| Multidex / legacy HTTP | `multiDexEnabled = true`; `useLibrary 'org.apache.http.legacy'` (108 files import `org.apache.http.*`) | `app/build.gradle` |
| PNG crunching | `crunchPngs = false` (preserves embedded compiled `npTc` chunks inside 177 decoded 9-patch PNGs) | `app/build.gradle` |
| AGP legacy flags | `android.useAndroidX=false`, `android.enableJetifier=false`, `android.nonFinalResIds=false`, `android.nonTransitiveRClass=false` | `gradle.properties` |
| JVM memory | `-Xmx4096m -XX:MaxMetaspaceSize=1024m` | `gradle.properties` |

`compileSdk = 29`, `minSdk = 16`, and `targetSdk = 28` match the original APK manifest verbatim (no SDK bump was required for compilation). `buildTools` was pinned to `34.0.0` because AGP `8.2.2` requires build-tools `>= 34.0.0`.

---

## 2. Project Layout & Non-Destructive Source Mapping

To preserve the Phase 00 reference artifacts untouched (`bin/og/`, `resources/`), Gradle maps `../resources/` and `../sources/` into `:app` without duplicating large trees or mutating `resources/` on disk:

- `settings.gradle`, `build.gradle`, `gradle.properties`, `gradle/libs.versions.toml`, `gradlew`, `gradlew.bat`, `gradle/wrapper/gradle-wrapper.{jar,properties}`
- `app/build.gradle` — single Android application module with three `@CacheableTask` providers registered via `androidComponents`:
  1. **`SyncLegacyResourcesTask`** — incrementally mirrors `resources/res/` (all 305 qualifier directories), omitting `values/public.xml` (so AAPT2 owns `0x7f` ID assignment) and the split `values-ldrtl{,-v17}/styles.xml` files (replaced by a merged overlay), and applying four narrow JADX 1.4.x resource normalizations on the copied build output:
     - Converts raw `ATTR_MIN` pseudo-item `?0x1000001` on `itemMaxLines` in `values/attrs.xml` to `min="1"`.
     - Backslash-escapes unescaped `&apos;` / `&quot;` inside `<array>` and `<plurals>` `<item>` bodies.
     - Adds `formatted="false"` to literal non-positional `%` strings `songs_corpus_section_data` (`values/strings.xml`) and `play_percent_downloaded` (`values-ms-rMY/strings.xml`).
     - Maps raw enum literal `0x7fffffff` on `layout_flmMargin*` style items in `values/styles.xml` to its declared enum name `undefined`.
  2. **`SyncLegacyClasspathResourcesTask`** — copies only the vetted protobuf SPI file `resources/META-INF/services/com.google.protobuf.GeneratedExtensionRegistryLoader` into runtime resources. Legacy Google v1 signature files (`META-INF/CERT.{RSA,SF}`, `META-INF/MANIFEST.MF`), reference DEX snapshots (`classes*.dex`), the upstream `com/google/api/client/googleapis/google.jks` keystore (Phase 00 `M-06`), `build-data.properties`, and vendor metadata files superseded by Maven artifacts are excluded (and verified absent in CI).
  3. **`GenerateLegacyRForwardersTask`** — parses the 40 non-app `R.java` files under `sources/` and generates compile-time forwarding `R.java` classes whose `int` and `int[]` fields delegate directly to AGP/AAPT2's generated `com.google.android.music.R`. Zero hardcoded `0x7f` resource IDs survive.
- **`scripts/generate_gradle_overlays.py`** (`--check` enforced in CI) — deterministically generates 7 checked-in overlay files from `resources/`, `sources/`, and `docs/phase00/public_only_symbols.tsv`:
  - `app/src/main/AndroidManifest.xml` — derived from `resources/AndroidManifest.xml` with two AGP 8+ edits: removed `package`, `versionCode`, `versionName`, `compileSdk*`, `platformBuild*`, and `<uses-sdk>` (moved into `app/build.gradle`), and deduplicated the repeated `<original-package android:name="com.android.music"/>` (Phase 00 `M-03`). All components, permissions, authorities, and intent-filters are preserved verbatim.
  - `app/src/main/res/values/attrs_styleables.xml` — restores `<declare-styleable>` declarations (148 app/library styleables referenced across `sources/`).
  - `app/src/main/res/values/ids.xml` — materializes standalone/enum IDs that existed only in `values/public.xml`.
  - `app/src/main/res/values/layouts.xml`, `values-land/layouts.xml`, `values-large-land/layouts.xml` — restores the `nowplaying_art_page` layout aliases omitted by JADX.
  - `app/src/main/res/values-ldrtl-v17/styles.xml` — merges `values-ldrtl/styles.xml` and `values-ldrtl-v17/styles.xml` (all 29 styles preserved; AGP normalizes `values-ldrtl` to implicit `-v17`).
- **`app/src/main/aidl/android/content/pm/{IPackageStatsObserver,PackageStats}.aidl`** — minimal AOSP hidden AIDL/parcelable stubs required by embedded Google Primes `PackageStatsCapture` (removed from public `android.jar` compile stubs).
- **`app/src/test/java/com/google/android/music/Phase01ProjectConfigTest.java`** — 3 JUnit 4 smoke tests checking `BuildConfig` metadata, materialized `public.xml`-only symbols (`BindAdapter_viewResId`, `nowplaying_art_page*`), and forwarding library `R` delegation (`com.google.android.libraries.bind.R`, `android.support.v7.appcompat.R`).

---

## 3. Source-File Accounting & Maven Dependency Replacements

Out of **7,587** decompiled `.java` files in `sources/`:

- **6,726** `.java` files are compiled directly from `sources/`.
- **861** `.java` files are excluded via explicit package filters in `app/build.gradle` (no blanket error suppression):
  - **41** decompiled `**/R.java` files → replaced by AGP-generated `com.google.android.music.R` + 40 generated forwarding `R.java` classes.
  - **104** unused embedded JUnit / Hamcrest files (`junit/**`, `org/junit/**`, `org/hamcrest/**`; 0 non-test callers) → replaced by `testImplementation junit:junit:4.13.2` (EPL-1.0).
  - **716** embedded vendor library files → replaced by pinned Maven artifacts from `google()` / `mavenCentral()`:

| Maven Coordinate | Scope | Excluded `.java` | License | Notes / Retained In-Tree Files |
| --- | --- | ---: | --- | --- |
| `com.android.tools:desugar_jdk_libs:2.0.4` | `coreLibraryDesugaring` | — | GPL-2.0 w/ CPE | Java 8 library desugaring down to API 16 |
| `com.android.support:multidex:1.0.3` | `implementation` | 4 | Apache-2.0 | Replaces `android/support/multidex/**` |
| `com.android.volley:volley:1.2.1` | `implementation` | 36 | Apache-2.0 | Replaces `com/android/volley/**` |
| `com.fasterxml.jackson.core:jackson-core:2.9.10` | `implementation` | 52 | Apache-2.0 | Replaces `com/fasterxml/jackson/**` |
| `org.codehaus.jackson:jackson-core-asl:1.9.4` | `implementation` | 65 | Apache-2.0 | Replaces `org/codehaus/jackson/**` |
| `com.jakewharton:disklrucache:2.0.2` | `implementation` | 3 | Apache-2.0 | Replaces `com/jakewharton/disklrucache/**` |
| `com.squareup.okhttp:okhttp:2.7.2` | `implementation` | 74 | Apache-2.0 | Replaces `com/squareup/okhttp/**` |
| `com.squareup.okio:okio:1.6.0` | `implementation` | 21 | Apache-2.0 | Replaces `okio/**` |
| `javax.inject:javax.inject:1` | `implementation` | 1 | Apache-2.0 | Replaces `javax/inject/**` |
| `com.google.protobuf:protobuf-javalite:3.11.4` | `implementation` | 87 | BSD-3-Clause | Retains `com/google/protobuf/nano/**` (contains Blaze lite-interop extensions; `protobuf-javanano` rejected because it lacks those hooks), `DescriptorProtos.java`, `BlazeGeneratedExtensionRegistryLiteLoader.java`, and the app-generated extension registry loader |
| `com.google.guava:guava:28.2-android` | `implementation` | 121 | Apache-2.0 | Retains `com/google/common/android/base/AndroidTicker.java` |
| `com.google.flogger:{flogger,google-extensions,flogger-system-backend}:0.4` | `implementation` | 46 | Apache-2.0 | Replaces `com/google/common/flogger/**` |
| `com.google.ads.interactivemedia.v3:interactivemedia:3.14.0` (`transitive = false`) | `implementation` | 206 | Proprietary (Google Maven) | Replaces `a/a/**`, `com/google/{a,b,c,d,e}/**`, and `com/google/ads/interactivemedia/**` (eliminates 6,906 ProGuard `class Object` / package-vs-class collision errors). `transitive = false` avoids pulling `play-services-ads-identifier:17.0.0`, which would duplicate in-tree GMS 11.x `AdvertisingIdClient` |
| **Total excluded vendor files** | | **716** | | Plus 41 `R.java` + 104 `junit/hamcrest` = **861** total excluded |

No local unpublished JARs, machine-local SDK paths, or secrets are required.

---

## 4. Intentional Compatibility, Deobfuscation & Decompiler Repairs

Across `sources/`, **1,317** files were patched (`+4,897 / -5,906` lines) strictly to undo JADX 1.4.x decompilation defects and ProGuard source-level collisions discovered by JDK 17 `javac`:

1. **Hard Java syntax fixes (`5cb52c7`):** Repaired 13 files with JADX `??` unresolved-type declarations, an interface `static {}` initializer, and orphan `try` blocks.
2. **GeneratedMessageLite self-nested builders (`860e3ec`):** Qualified self-nested `Builder` generic type arguments across 697 protobuf-lite message classes.
3. **IMA SDK `~3.1.3` → `3.14.0` adapter shims (`ea6855e`):** Updated `AdsAudioPlayerImpl`, `AdsVideoPlayerImpl`, and `AudioAdPlayerController` to match the `VideoAdPlayer` interface in `interactivemedia:3.14.0`. (Ads remain non-essential/out-of-scope for offline local playback.)
4. **ProGuard source-level signature disambiguations:**
   - Renamed colliding `zzyt.zzb(Status)` → `createFailedResult(Status)` across 34 GMS `PendingResult` subclasses plus `zzyr`/`zzyt`/`zzwu` (`2cb88bc`, `fa87ffa`).
   - Renamed `com.google.android.youtube.player.internal.r.a()` → `disconnectService()` (plus 3 internal callers) (`fa87ffa`).
   - Deleted invalid JADX-emitted synthetic bridge methods in `gms/internal/zzbex` (`fc974d8`) and `gms/wearable/internal/zzu` (`04861f6`); widened `Cap(int, BitmapDescriptor, Float)` visibility to `protected`.
5. **DEX / bytecode reconstructions (resolving 3 of 330 Phase 00 stubs → 327 remaining):**
   - Reconstructed `$SwitchMap$` tables directly from `resources/classes2.dex` for `ContainerDescriptor$1` (27 entries) and `HomeActivity$3` (14 entries) (`fa87ffa`).
   - Reconstructed `HttpDataSource.InvalidContentTypeException` and `HttpDataSource.InvalidResponseCodeException` constructors (`fc974d8`).
   - Reconstructed `ThrowableExtension.<clinit>()` verbatim from the bytecode disassembly embedded by JADX (`79e37f2`).
6. **JADX generic, cast, lambda, and constructor repairs (`76b69ca`..`04861f6`):** Resolved duplicate/self-name imports, `Immutable*.Builder` and `Object → T`/`Iterable` casts, 2D array initializers, inlined lambda `this.arg` leaks, leaked-`this` `super(...)` constructor calls, catch-register shadowing, `Api.zzf` / `zzl.zzg` qualifications, and missing `super(...)` / `ViewGroup` / `ResultReceiver` constructor chains.
7. **JADX flow-analysis repairs (`0b45eae`..`1e107d8`):**
   - Dropped `final` on fields left unassigned only in ProGuard-stripped dead constructors (`Extension`, Wave 11 stub ctors, `MediaBrowserCompat`, `ImageManager`).
   - Initialized uninitialized locals where JADX merged exception paths, removed unreachable dead tail statements, and fixed misplaced or never-thrown `catch` blocks (preserving sibling `catch (Throwable)` handlers).
   - Replaced reassigned `throw th;` precise-rethrow breaks with unchecked-preserving rethrows (`178cf22`, `MetajamLookupHelper`).
   - Restored missing `break;` exits in JADX `while (true)` loops (`GlobalSearchSections`, `TagNormalizer`, `CpDecryptingInputStream`, `MultiRowClusterView`, `OggUtil`, `Dominators`) and removed spurious `continue;` statements in `DiffUtil`.
8. **`javac` inner-class lowering `this$0` collision fix (`0ac0511`):** Removed 10 explicit JADX-emitted `/* synthetic */ Outer this$0;` field declarations across 8 non-static inner classes (`WindowDecorActionBar`, `ActivityChooserView` ×2, `EditStyledText` ×2, `BorderDrawable`, `NavigationMenuPresenter`, `Slider`, `ManagedBitmapCache`, `DragSortListView`) and rewrote `this.this$0` references to genuine `Outer.this`. This both resolved `javac`'s `error while generating class DragSortListView.LiftAnimator` collision and eliminated latent runtime `NullPointerException`s where non-final `this$0` fields would have stayed `null`.

> **Git note:** `.gitignore` ignores `**/build/` (Gradle build output), which matches the tracked decompiled directory `sources/com/google/devtools/build/`. Any future edits under that directory require `git add -f`.

---

## 5. Compilation Recovery Trajectory (GitHub Actions CI)

Every milestone ran on `ubuntu-24.04` with JDK 17 (`CompileDebugJavaWithJavac` / `:app:assembleDebug`):

| Commit | CI Run | Stage / Outcome | Remaining `javac` Errors |
| --- | --- | --- | ---: |
| `81932a2` | — | Initial Gradle scaffold, wrapper, overlays, CI | — |
| `ecc191f` | `47833374768` | Manifest merge & AAPT2 link PASS | — |
| `5cb52c7` | `47834537286` | 40 legacy `R` forwarders + 13 syntax files PASS | — |
| `9328a21` | `47835135914` | Baseline `javac` attribution pass | `19,045` |
| `860e3ec` | `47837930371` | Maven deps + AIDL stubs + 697 `GeneratedMessageLite` | `4,086` |
| `76b69ca` | `47839594658` | Wave 2 (imports, protobuf casts, bridges) | `2,340` (663 files) |
| `542f3db` | `47840812796` | Wave 3 (self-name imports, builders, catch regs) | `1,571` (504 files) |
| `a62dc6a` | `47842346709` | Wave 4 (anon ifaces, `com.google.b` excl., AutoValue) | `1,347` (481 files) |
| `ea6855e` | `47844122232` | Wave 5 (IMASDK `c..e` excl. + `3.14.0` shims, ctors) | `875` (388 files) |
| `3876fcc` | `47845278145` | Wave 6 (lambdas, casts, 2D arrays, ctors) | `579` (273 files) |
| `4a8a00b` | `47847005207` | Wave 7 (34 GMS `createFailedResult`, music fixes) | `375` (166 files) |
| `168e849` | `47849351325` | Wave 8 (`r.disconnectService`, DEX `$SwitchMap$`) | `119` (51 files) |
| `fc974d8` | `47850416985` | Wave 9 (`HttpDataSource` ctors, `cga/music` = 0) | `6` (4 files) |
| `04861f6` | `47851044408` | Wave 10 — **0 attribution/type errors**; enters flow | `2` (1 file, bytodo) |
| `0b45eae` | `47852561013` | Full flow pass (`-XDcompilePolicy=simple`) | `686` (273 files) |
| `7d13256` | `47854711694` | Wave 11 + catch/final fixup (`178cf22` → `7d13256`) | `47` (27 files) |
| `d8229b1` | `47855716177` | Wave 12 (27 files) | `2` (2 files) |
| `1e107d8` | `47856219055` | Wave 13 — **0 flow errors**; enters bytecode gen | `1` (`this$0` collision) |
| `0ac0511` | `47857162017` | Wave 14 (8 `this$0` files) — **FULL GREEN BUILD** | **`0`** |

Temporary diagnostic compiler flags (`-PmaxJavacErrs`, `-XDcompilePolicy=simple`, `-XDshould-stop.ifError=FLOW`) and CI error-slicing steps were removed immediately after `0ac0511` went green.

---

## 6. Verification & Build Artifacts

Verified on GitHub Actions (`Android Build CI`, run `47857162017` on `0ac0511` and clean post-cleanup run `47859493172` on `d5cfc97` with temporary javac diagnostics removed):

- `python3 scripts/phase00_audit.py` — **40 passed, 0 failed, 4 info** (`bin/og/` APK and `resources/classes*.dex` SHA-256 unchanged; `resources/` unmodified; 327/330 stubs remain, 0 new stubs).
- `python3 scripts/generate_gradle_overlays.py --check` — **7/7 overlay files verified deterministic**.
- `python3 -m unittest discover -s tests -v` — **13/13 tests OK**.
- `gradle/actions/wrapper-validation@v6` — official Gradle `8.2.1` wrapper JAR checksum verified.
- `./gradlew --no-daemon :app:assembleDebug` — **SUCCESS**, produces `app/build/outputs/apk/debug/app-debug.apk` (**`20,357,082` bytes** uncompressed unminified debug APK; uploaded as **`playphoenix-debug-apk`**, `15,801,456` bytes compressed ZIP artifact; compare original ProGuard-minified signed reference APK at `15,921,930` bytes):
  - `package`: `com.google.android.music`, `versionCode=82611`, `versionName=8.22.8261-1.P`, `compileSdkVersion=29`, `sdkVersion=16`, `targetSdkVersion=28`.
  - ZIP layout: **`3,131`** total entries — **`3,094`** `res/*` entries (exact 1:1 match with original APK's `3,094` ARSC file targets), **`5`** `assets/*` entries, and **`5`** debug multidex files (`classes.dex` 237,964 B, `classes2.dex` 2,416,804 B, `classes3.dex` 10,997,984 B, `classes4.dex` 10,489,136 B, `classes5.dex` 2,607,140 B).
- `./gradlew --no-daemon :app:testDebugUnitTest` — **SUCCESS** (`Phase01ProjectConfigTest`, **3/3** JVM unit tests passing, 0 failures, 0 errors, 0 skipped; HTML report uploaded as `playphoenix-unit-test-reports`).
- CI APK inspection confirms `google.jks` and `build-data.properties` are absent, the APK's v1 `META-INF/CERT.RSA` signature does not reuse the upstream Google certificate, and `META-INF/services/com.google.protobuf.GeneratedExtensionRegistryLoader` is packaged.

---

## 7. Hand-Off Notes for Phase 02

1. **Runtime startup & emulator testing:** Install `app-debug.apk` on an offline Android emulator (no Google account, no network) and trace `PhoneMusicApplication` → `TopLevelActivity` / `HomeActivity` startup.
2. **Critical-path decompiler stubs:** Triage and reconstruct the 45 critical-path `Method not decompiled` stubs recorded in `docs/phase00/decompiler_stubs.tsv` (`327` total remaining; run `scripts/phase00_audit.py --write-stubs` when intentionally ratcheting the TSV).
3. **Offline gating & local playback:** Isolate retired cloud/sign-in/Nautilus/billing/Cast/ads code paths so local music browsing and `MusicPlaybackService` playback of `tests/fixtures/` work without network or credentials.
4. **Target SDK / manifest hygiene:** The 6 components with intent-filters missing explicit `android:exported` remain fine at `targetSdk = 28` and are already baselined by `phase00_audit.py` if `targetSdk` is bumped to `31+` later.
5. **Two unreferenced manifest declarations:** `com.google.android.music.playback.MusicPlaybackService` and `com.google.android.music.sync.google.gcm.DeviceGroupNotificationIntentService` are declared in the original manifest but absent from the original DEX (Phase 00 baseline); verify they do not trigger runtime failures.
