# PlayPhoenix — Project Build & Recovery Plan

## Goal

Turn the current decompiled Google Play Music 8.22.8261-1.P snapshot into a reproducible Android Gradle project. The result must **build from a clean checkout on GitHub Actions and install and run as an app**, not merely pass a Java compile or produce an APK that immediately crashes.

The repository currently contains decompiled Java under `sources/`, Android resources and a manifest under `resources/`, and the original APK under `bin/og/`. It has no Gradle project or wrapper. The manifest identifies package `com.google.android.music`, `minSdkVersion` 16, `targetSdkVersion` 28, and `compileSdkVersion` 29. Treat those as initial compatibility clues, not unquestionable final settings.

## Definition of “working”

At minimum, the Phase 03 release candidate must:

1. Build reproducibly from a clean clone using the checked-in Gradle wrapper and documented commands.
2. Produce a valid, installable debug APK in GitHub Actions.
3. Install and launch on an Android emulator without a fatal startup exception.
4. Reach a usable library/player screen and play a known local audio fixture (or a local device audio file) through the app's real playback path. Include a basic test proving playback starts and can be stopped.
5. Keep online/network-dependent behavior from preventing offline startup or local playback.
6. Run the repository's automated tests and Android lint/build checks selected by the project without failures.

This acceptance target does **not** promise that the original Google Play Music cloud service, Google account sign-in, subscriptions, casting, or remote catalogue will work: the project is based on an old decompilation and those services may be retired, gated, or dependent on unavailable proprietary infrastructure. Any such limitation must be documented honestly; do not claim a remote feature is working based solely on its source code being present.

## PHASE 00 — Establish a reproducible baseline

### Work

- Record the repository layout, tracked files, original APK/decompilation provenance, package/version metadata, manifest components, resource layout, and current Git state.
- Identify the exact decompiler/toolchain if recoverable and compare the decompiled resources and Java sources against the included DEX/APK. Keep the original snapshot available for reference; do not overwrite it as a build output.
- Inventory all Android and Google-specific dependencies: framework APIs, AndroidX/support libraries, Google Play services, generated `R`/BuildConfig classes, embedded vendor code, reflection, native libraries, and resources/assets required at runtime.
- Produce a compile-risk list from decompiler artifacts, including `UnsupportedOperationException("Method not decompiled")`, missing/invalid constructs, package-private API use, synthetic/decompiler-generated classes, and incompatible Android APIs.
- Verify resource and manifest consistency (referenced resources exist, duplicate/invalid declarations, exported-component requirements, permissions, application class, launch activity, and process names).
- Define the smallest real end-to-end local-playback scenario and identify the app screens, services, permissions, and test fixture it needs.
- Add a short `README.md` later in the project setup with the app's origin, build instructions, supported scope, and known service limitations.

### Exit criteria

- A checked-in inventory/risk note identifies what is present, what is missing, and the planned build path.
- The original sources/resources remain intact and reproducible build inputs are distinguishable from generated files.
- A named local-playback acceptance flow and test approach are agreed before build fixes begin.

## PHASE 01 — Port to a conventional Gradle Android project

### Work

- Create a standard single-module Android application project (`settings.gradle`, root and module Gradle files, `gradle.properties`, `app/`, and checked-in Gradle wrapper).
- Move or map the existing source, manifest, assets, and resources into Gradle source sets without losing resource qualifiers. Keep changes reviewable and avoid duplicating large generated trees.
- Pin compatible Gradle, Android Gradle Plugin, JDK, SDK/build-tools, and dependency versions. Start with the manifest's API 29 compile target and API 16 minimum, then adjust only when an evidenced toolchain/API constraint requires it. Document every intentional compatibility change.
- Reconstruct dependency declarations from the source/resource imports and the APK contents. Prefer supported Maven artifacts where available; use local jars only when necessary, with provenance and licenses recorded. Do not silently depend on machine-local Android SDK paths or unpublished credentials.
- Resolve manifest/resource generation under AGP (including `namespace`, generated `R`, and any formerly implicit package behavior). Keep the existing application ID unless a documented install/signing conflict requires a deliberate change.
- Add a `.gitignore` for Gradle/Android build output, local SDK settings, IDE files, and signing material. Do not commit generated APKs, keystores, credentials, or machine-specific configuration.
- Establish initial Gradle tasks for debug assemble, Java/Kotlin compile as applicable, and unit tests. Add a minimal GitHub Actions workflow that sets up the pinned JDK/Android SDK and runs the build on pushes and pull requests.

### Exit criteria

- `./gradlew --version` and `./gradlew :app:assembleDebug` run from a clean checkout using documented prerequisites.
- CI executes the same Gradle wrapper command and produces an APK artifact.
- The build is reproducible without local-only files, manual IDE steps, or secrets.

## PHASE 02 — Recover compilation and runtime behavior

### Work

- Fix compile failures systematically, grouped by root cause. Make the smallest maintainable patches and document any decompiler repair; do not hide broad failures with blanket exclusions or weaken compiler checks.
- Restore or replace generated code only where needed. Resolve missing classes/dependencies, duplicate classes, removed framework APIs, obsolete support-library usage, and resource/manifest build errors.
- Review decompiler-stubbed methods on the app startup, navigation, library, and playback paths. Reconstruct the needed behavior from callers, related classes, and the original APK where possible. If a nonessential retired feature cannot be recovered, isolate it behind a clear unavailable state rather than allowing it to crash the app.
- Add unit tests for repaired logic and manifest/resource checks. Add a small licensed or project-created audio fixture for device/emulator playback testing; do not use copyrighted commercial audio.
- Make startup and local playback robust when offline, unauthenticated, or without Google Play services. Gate cloud-only entry points and provide a usable local-library path; request runtime permissions only when needed.
- Run emulator diagnostics and fix crashes, missing resources, strict-mode/permission issues, and foreground/background service behavior encountered in the acceptance flow.
- Add dependency/license and security checks appropriate to the recovered project. Remove accidental secrets and avoid treating embedded production tokens/keys from the original app as credentials to reuse.

### Exit criteria

- The app installs and launches in an emulator build locally, including without a signed-in Google account or network connection.
- The local music browsing/playback path is implemented rather than stubbed and has automated coverage.
- There are no known startup or local-playback blockers; all remaining unsupported legacy/cloud features are listed with a reason.

## PHASE 03 — Make the app and GitHub CI release-ready

### Work

- Complete the user-visible local music flow: launch, discover or load local/test audio, start playback, show playback state, and stop/exit without crashing. Preserve the existing app UI and architecture where feasible instead of substituting a blank demo screen.
- Add reliable automated checks: unit tests; Android lint (with narrowly scoped, documented suppressions only); debug APK assembly; and an emulator instrumentation/smoke test that installs and launches the APK and exercises playback using the local fixture. If emulator playback automation is not supported on a runner, provide a deterministic instrumentation test for the player state and separately document the manual device check—do not silently drop the functional acceptance requirement.
- Configure GitHub Actions for clean-checkout builds on pull requests and the main development branch. Use pinned Java/Gradle/Android SDK versions, cache only safe build dependencies, upload the debug APK and test/lint reports on success (and useful logs on failure), and never require signing or service-account secrets for CI.
- Verify the workflow from a clean checkout and fix all issues it finds: missing wrapper permissions, dependency resolution, SDK packages, resource merge, DEX/desugaring, manifest merger, tests, and emulator installation/launch.
- Add final build/run instructions and troubleshooting notes to `README.md`, including the APK artifact location and explicit limits of any unavailable Google Play Music services.
- Perform a final clean build and inspect the APK's package ID, version, manifest, launchable activity, and installability. Do not ship a release-signed APK unless a project owner supplies a legitimate signing process outside the repository.

### Release gate — all required

- [ ] Clean checkout: `./gradlew clean :app:assembleDebug` succeeds.
- [ ] GitHub Actions runs the same build successfully on a pull request and uploads the APK.
- [ ] Unit tests and lint pass (or have individually justified documented exceptions).
- [ ] Emulator smoke test installs and launches the APK with no fatal exception.
- [ ] Local audio playback is exercised end-to-end; the test verifies playback state changes and stop/cleanup behavior.
- [ ] Startup and local playback work without cloud access, account credentials, or proprietary CI secrets.
- [ ] Build/run instructions, known limitations, and dependency provenance are documented.
- [ ] No keystore, service-account credential, generated build output, or copyrighted test audio is committed.

**Phase 03 is not complete if CI only compiles code or emits an APK that cannot launch and play local audio.**

## Ongoing constraints and decisions

- Keep patches minimal, traceable, and tested; preserve a note when behavior is inferred because the decompiled method body is unavailable.
- Prefer restoring code needed for the defined working-app scope over attempting to revive every historical feature at once.
- Keep cloud streaming, Google sign-in, casting, billing, and account sync as separate follow-up capabilities unless their dependencies and service availability can be verified. The local app must not be blocked on them.
- Do not lower test quality or silently remove manifest components/resources to get a green build. Any intentional removal or replacement needs a rationale and regression coverage.
