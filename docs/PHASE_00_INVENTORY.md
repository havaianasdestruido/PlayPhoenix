# Phase 00 — Repository inventory and build-risk baseline

**Scope:** Establish the facts and acceptance path before Gradle/build fixes. This is an inventory, not evidence that the app currently builds or runs. Inspected at baseline commit `33a516d88c0c4c1490ebc37a6491a1042535b9f9` (initial working tree clean).

## 1. Repository and snapshot provenance

- The checkout initially contains 11,104 tracked files: `PLAN.md`, one original APK under `bin/og/`, and the decoded manifest, DEX, resources/assets, metadata, and decompiled Java under `resources/` and `sources/`.
- Original archive: `bin/og/com.google.android.music_8.22.8261-1.P-82611_minAPI16(nodpi)_apkmirror.com.apk` (15,921,930 bytes; SHA-256 `472eb568f6dc618dbfe8837d885888c98b7d25db8e775f0b87fabe5b61a6bb01`). The filename indicates an APKMirror-labelled artifact; no independent download receipt or source URL is preserved, so that label is not proof of provenance or redistribution rights.
- The APK contains `classes.dex` and `classes2.dex`; both extracted files in `resources/` match their APK payloads byte-for-byte (SHA-256 respectively `70f6e65bebe12a5f734f1123794b2beb0b12a4a61cc0d8ef1d6ad029aca7ae6c` and `9350a71d24127e366fc5baee556f00ef0a2289dd603e5c4180f633fa33ca3c17`). A lightweight DEX class-definition-table comparison found 16,684 class descriptors across the two DEX files and direct source-path matches for 7,537 of the 7,587 Java file paths; the remaining source filenames are mainly generated/decompiler naming cases, while DEX also has nested/synthetic classes without separate Java source files. This establishes that the Java tree is a broad reconstruction of these DEX inputs, not byte- or method-level equivalence. The APK is the immutable reference input; do not use its path for Gradle output.
- `resources/AndroidManifest.xml` is decoded XML, not byte-identical to the APK's compiled binary manifest. The APK also has `resources.arsc` (4,824,312 bytes), while no decoded `resources.arsc` is checked in. The APK's resource entries use resource-table-derived archive names, so the decoded `res/` file paths cannot be reliably matched to archive paths without a resource-table-aware tool; a full resource-to-APK check remains pending.
- Decompiled source spans 7,587 `.java` files (~46.2 MB). Source headers contain JADX-style `/* loaded from: classes.dex */` / `/* loaded from: classes2.dex */` annotations, so JADX is a plausible decompiler. No tool banner/version, invocation, mapping file, or reproducibility record is present: the exact decompiler and its version cannot be established from this checkout. `resources/build-data.properties` describes an internal Google Blaze build (`Blaze, release blaze-2016.10.31-3`, GMS Core build label `gmscore_v9.1_SDK_RC07`); it is upstream build metadata, not proof of the Java decompiler or this app's build process.
- All five decoded `assets/` entries are present in the APK under the same names: the README, two certificates, and two service/config XML files match byte-for-byte except each XML file has one additional trailing newline in the decoded tree. Their XML roots parse in both copies. The decoded `META-INF` service files, JKS, Jackson version file, and certificate signature block also have exact archive matches; signature manifest files are rewritten by extraction. Thus the ZIP, DEX, and sampled non-resource inputs are traceable, while resource-table-based path/content verification remains pending.
- Snapshot verification can be repeated without modifying inputs:
  ```sh
  sha256sum 'bin/og/com.google.android.music_8.22.8261-1.P-82611_minAPI16(nodpi)_apkmirror.com.apk' resources/classes.dex resources/classes2.dex
  unzip -p 'bin/og/com.google.android.music_8.22.8261-1.P-82611_minAPI16(nodpi)_apkmirror.com.apk' classes.dex | sha256sum
  unzip -p 'bin/og/com.google.android.music_8.22.8261-1.P-82611_minAPI16(nodpi)_apkmirror.com.apk' classes2.dex | sha256sum
  ```

## 2. Layout and current build state

| Path | Contents / role | Approximate inventory |
| --- | --- | ---: |
| `bin/og/` | Original APK retained for reference | 1 APK / 15.9 MB |
| `sources/` | Decompiled Java, including app and embedded vendor/framework classes | 7,587 Java files / 46.2 MB |
| `resources/AndroidManifest.xml` | Decoded package manifest | 1 |
| `resources/res/` | Decoded Android resources, including qualifiers | 3,498 files across drawable (2,194), layout (646), values (404), color (129), and other resource directories |
| `resources/assets/` | Runtime assets/certificates/configuration | 5 files |
| `resources/classes*.dex` | Exact DEX reference copies from the APK | 2 files |
| `resources/META-INF/`, `resources/com/`, `resources/org/` | Service registrations, signing-related material, and Java classpath resources (including a JKS and Jackson version metadata) | small extracted files |
| `PLAN.md` | Multi-phase recovery goal and acceptance criteria | 1 |

There is currently **no** Gradle project, wrapper, CI workflow, README, `.gitignore`, Android test source set, emulator configuration, or build output. No installed `apktool`, `jadx`, `aapt`, or `aapt2` executable was available in the initial environment. The 1,691 XML files under `resources/res/` are well-formed XML, but this check is not a substitute for Android resource linking or `aapt` validation. A heuristic resource-reference scan is likewise not a reliable linker.

## 3. Package, SDK, manifest, and app entry points

- Application ID/package: `com.google.android.music`; original package alias `com.android.music` is also declared.
- Version: `8.22.8261-1.P` / version code `82611`.
- Snapshot compile SDK: 29 (Android 10); minimum SDK: 16; target SDK: 28. These are initial values to verify against the pinned modern Gradle/AGP toolchain, not an automatic promise that the legacy source will compile at those levels.
- Application class: `com.google.android.music.ui.PhoneMusicApplication`; its manifest process is `:main`. The launcher entry is the exported `com.android.music.activitymanagement.TopLevelActivity` alias targeting `com.google.android.music.ui.HomeActivity` in `:ui`, with `MAIN`/`LAUNCHER` intent filters. The split `:main` / `:ui` process model and WebView data-directory setup need runtime review.
- Manifest inventory: 59 activities, 6 activity aliases, 26 services, 32 receivers, 6 providers, 27 uses-permission declarations (including the signature-scoped C2D permission), and 4 optional-feature declarations. The manifest includes playback, media-browser, sync, downloads, widgets, Wear, Cast/DIAL, GCM, WorkManager, account, and content-provider components, far beyond the local playback minimum.
- Declared `android:exported` is explicit on many but not all components. Target 28 predates Android 12's component-export requirement; any target-SDK increase must audit every component and intent filter. Several exported endpoints and legacy permissions also merit a security/minimization review before making any manifest changes.
- The app manifest requests network, storage, account/authenticator, sync, wake-lock, overlay, settings-write, Bluetooth, location, boot, foreground-service, and other legacy permissions. Current Android storage/permission behavior differs substantially from the API-16/28-era assumptions; local playback should not depend on broad storage permission if a document URI with a persisted grant can serve the test path.
- Application metadata includes a Google Play services version, Wear/Cars metadata, a backup API key, `restrictedAccountType="com.google"`, and `usesCleartextTraffic="true"`. The included credentials/certificates/build metadata and hard-coded API/config values are untrusted legacy artifacts: do not treat them as project secrets, reuse them for new services, or add any new secrets. Review cleartext/network use separately.

## 4. Source/dependency inventory

The source tree is a bulk decompilation that includes app code and many embedded libraries; most apparent dependencies are source code rather than declared Maven artifacts. Approximate Java file counts by package subtree:

- App `com.google.android.music`: 2,040; Google Play services `com.google.android.gms`: 2,210; Google libraries: 238; Google Play helper code: 142.
- Android support library: 370; AndroidX: 253 (including WorkManager, media router, lifecycle, and UI/support components); ExoPlayer source: 128.
- Square/Okio: 95 combined; Jackson packages: 117 combined; protobuf, Guava/Flogger and other Google/vendor packages are also embedded.
- There are 41 `R.java` files, but no `BuildConfig.java`. Resource IDs in these decompiled `R` classes are from the original resource table and must be replaced by AGP-generated resources (or otherwise reconciled), not assumed to match a new build's IDs.
- Android framework references include UI, services, `MediaStore`, `MediaPlayer`, audio focus, media sessions, notifications, storage, accounts, sync, and modern APIs guarded by compatibility helpers. `minSdk 16` plus APIs added after 16 implies runtime guards/desugaring/dependency compatibility must be assessed. API references such as notification channels, `AudioFocusRequest`, and data-source variants are examples to audit. No native `lib/<abi>/*.so` payload is present in the APK; the project can avoid native-build setup unless a later inspection finds a separate need.
- The manifest lists many Google-specific services/APIs (GMS auth/sign-in, GCM, Wear, App Indexing, Ads, Cast/media router, protobuf/config infrastructure). Source presence alone does not establish that those services or cloud endpoints are usable without Google Play services, credentials, or retired backend services. Keep them outside the offline local-playback critical path.
- No Gradle dependency catalog, POM, local JAR/AAR directory, license inventory, or dependency provenance manifest exists. Before declaring external dependencies, distinguish embedded source from missing classes and record Maven coordinates/licenses or explain any local artifact. Avoid adding a second copy of support/AndroidX code on top of the embedded versions.

## 5. Decompiler and compilation/runtime risks

This is not a Java source release. A source scan found **330** literal `Method not decompiled` markers and **890** bare `throw new UnsupportedOperationException();` statements (some may be intentional API defaults or unsupported paths; each is not automatically a defect). Additional explicit `UnsupportedOperationException` sites are intentional compatibility/API behavior. These findings require caller- and acceptance-path triage, not blanket replacement or blanket source exclusion.

High-priority known examples include:

- `sources/com/google/android/music/store/MusicContentProvider.java`: `query(...)` has a decompiler stub. This provider/query path is central to the legacy library browsing UI and makes the original local-library route unsafe to assume functional.
- `sources/com/google/android/music/playback2/MusicPlaybackService.java`: includes a decompiler-stubbed broadcast handler. The service and its controller wiring must be reviewed to identify the minimum viable playback path.
- Legacy support/AndroidX decompilation includes stubs in fragment management, transitions, `ViewPager`, resource/font inflation, `DiffUtil`, `CoordinatorLayout`, and WorkManager. Some are library edge paths, but UI startup can transitively invoke them.
- Core third-party code is also affected (e.g. Volley `BasicNetwork`, Jackson parser/generator, Room migration and WorkManager enqueue paths), so online/config/database behavior is particularly risky.
- The Java corpus contains `R.java`, generated `AutoValue_*` classes, synthetic lambda/decompiler classes, obfuscated classes, package-private library internals, duplicate generations of support packages, and class-file/runtime constructs reconstructed from DEX. Compile errors are expected to include illegal Java constructs, missing generated symbols, duplicate classes, wrong visibility, Java/API level mismatches, and absent runtime resources. Do not suppress these wholesale.
- A source/manifest name check identifies some manifest class names with no standalone Java file. Many are nested/obfuscated or AndroidX implementation classes, but the legacy manifest entry `com.google.android.music.playback.MusicPlaybackService` is notably distinct from the checked-in `com.google.android.music.playback2.MusicPlaybackService`. Confirm against both DEX files and manifest merging before deciding whether an entry is stale or source is absent.
- There are JUnit classes embedded as vendor/runtime code, but no meaningful project test suite or instrumentation tests were found. A single `@Test`-containing source file is not evidence of an executable test suite.
- The original APK's signed metadata and decoded `META-INF` material are reference artifacts only. A debug rebuild will have a different signature and cannot update-install over the original without uninstalling it; use a clean emulator/app-data state during smoke tests.

## 6. Resource and manifest consistency baseline

- The decoded resource XML files parse as XML. The original package's manifest references an application class, launcher target, backup agent, activities, services, receivers, providers, permissions, styles, strings, icons, and metadata resources typical of this app; the resource tree has matching broad categories. This is a structural observation, not a completed Android linker check.
- There are 3,498 files under `resources/res/`, preserving extensive qualifiers (density, language, API level, orientation, screen dimensions, night/RTL/watch). Preserve the directory names/qualifiers intact when mapping into a Gradle source set; do not flatten/collapse them.
- The raw `resources/` tree also includes Java classpath resources (`META-INF/services`, `google.jks`, Jackson `VERSION`) that are not automatically equivalent to Android `assets/`. Determine which are used at runtime and package them in the appropriate classpath location or as explicit assets. Do not commit generated build output over the extracted reference tree.
- Full binary resource table-to-XML comparison and actual `aapt2` resource linking remain pending because build tools are absent. Phase 01 must perform that validation and resolve any duplicate/missing/invalid resource names from actual linker output.

## 7. Smallest end-to-end local playback acceptance flow (selected implementation baseline)

1. Start the existing launcher alias and enter the existing `HomeActivity`/library UI without network connectivity, account sign-in, or Google Play services. Preserve the app's UI where feasible; provide a clearly identified local-audio entry point if legacy onboarding/cloud initialization blocks library use.
2. Load one project-created short PCM WAV tone fixture (generated for the test, not copyrighted music) from app-owned test storage or the system document picker. Prefer a `content://` document URI with a persisted read grant so the flow needs no broad media/storage permission. A later MediaStore discovery path is welcome but not a prerequisite if the legacy provider path remains stubbed.
3. Queue the URI through the app's local playback path and use the existing playback service/media-session and local `MediaPlayer`-backed controller where repair is practical. Inspect `playback2/MusicPlaybackService`, `PlaybackManager`, `MediaPlayerController`/`MediaPlayerDataSource`, queue construction, and UI state listeners before selecting the narrow repair.
4. An emulator instrumentation smoke test installs and launches the built app, opens/loads the fixture, asserts the player reports a started/playing state (and, where reliable, the platform player is actually playing), issues stop, asserts stopped/idle state, and verifies service/player cleanup. Test offline and with no account. A deterministic player-state unit test supplements but does not replace the emulator flow.

This flow deliberately excludes remote catalog, cloud queue, streaming, account verification, casting, billing, and subscription behavior. The intended target is local audio playback only; unavailable Google Play Music backend features must be documented as limitations, not represented as working.

## 8. Phase 01 build path and completion status

- Map `sources/` to the app Java source set initially (after removing/regenerating decompiler `R.java` as necessary), `resources/AndroidManifest.xml` to the module manifest, `resources/res/` to Android resources, and `resources/assets/` to assets, preserving qualifiers. Explicitly handle non-Android classpath files elsewhere in `resources/`.
- Create a conventional single-module Android Gradle project and checked-in wrapper; pin a mutually compatible JDK, Gradle, AGP, Android SDK/build tools, and dependency versions. Begin with the original application ID and API 29/16/28 clues; document evidenced deviations. Add `.gitignore`, CI, a README, and APK output handling in the later setup phase.
- First establish toolchain and resource/source compilation without hiding errors; then fix root causes and prioritize application startup/library/local-player call paths. Keep original APK, DEX, decoded resources, and sources as review/reference inputs; generated artifacts belong only in ignored Gradle build directories.
- **Exit-criteria assessment:** repository/Git baseline, snapshot/layout/package inventory, compile-risk list, resource/manifest baseline, and named local playback acceptance flow are now documented. The originals were not changed. Build reproducibility and actual app functionality are intentionally not asserted in Phase 00; they are Phase 01–03 work.
