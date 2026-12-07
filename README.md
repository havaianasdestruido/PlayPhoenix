# PlayPhoenix

PlayPhoenix is a recovery project turning a decompiled snapshot of **Google Play Music 8.22.8261-1.P** (`com.google.android.music`, versionCode `82611`) into a reproducible, offline-capable local Android music player built with Gradle and verified on GitHub Actions.

> **Current status — PHASE 01 complete (clean-checkout Gradle build & debug APK green in CI).**
> `./gradlew :app:assembleDebug` and `./gradlew :app:testDebugUnitTest` succeed on GitHub Actions from a clean checkout using the pinned Gradle `8.2.1` wrapper (AGP `8.2.2`, JDK `17`, `compileSdk 29`, `buildTools 34.0.0`) and produce an installable debug APK artifact (`playphoenix-debug-apk`).
> **Runtime caveat:** The app has **not** yet been launched or verified on an Android emulator; 327 decompiler `Method not decompiled` stubs (45 on critical paths) remain to be triaged and offline/no-account startup gating is tracked in [Phase 02–03](PLAN.md#phase-02--recover-compilation-and-runtime-behavior).

## Origin and provenance

- Original reference APK: `bin/og/com.google.android.music_8.22.8261-1.P-82611_minAPI16(nodpi)_apkmirror.com.apk` (15,921,930 bytes; SHA-256 `472eb568f6dc618dbfe8837d885888c98b7d25db8e775f0b87fabe5b61a6bb01`). The filename carries an APKMirror label; no download receipt or redistribution license is included, so this is an interoperability/recovery study, not an official Google distribution.
- `sources/` (7,587 Java files) and `resources/` (decoded manifest, `res/`, `assets/`, extracted DEX and metadata) were produced by **JADX 1.4.5–1.4.7** on JDK 9+, fingerprinted from embedded `JADX ERROR` stack-trace line numbers against upstream `skylot/jadx` tags.
- Every one of the APK's 3,112 ZIP entries is accounted for against `resources/` (DEX and manifest/resource-table cross-checked by `scripts/phase00_audit.py`). Full baseline evidence lives in [`docs/PHASE_00_BASELINE.md`](docs/PHASE_00_BASELINE.md); Gradle port architecture, pinned Maven replacements, and compile-recovery notes live in [`docs/PHASE_01_GRADLE_PORT.md`](docs/PHASE_01_GRADLE_PORT.md).
- Google Play Music and all app assets/code remain subject to their original rights holders. Embedded upstream build keys, OAuth/client metadata, and `resources/com/google/api/client/googleapis/google.jks` are legacy reference artifacts — **never reuse them as credentials or signing keys** (`google.jks` and legacy `META-INF/CERT.{RSA,SF}` are excluded from the built APK and verified absent in CI).

## Supported scope

The release target ([`PLAN.md`](PLAN.md)) is deliberately narrow and honest:

1. Reproducible clean-checkout debug APK build using a checked-in Gradle wrapper on GitHub Actions, without secrets or machine-local SDK paths.
2. Install and launch on an emulator **offline, with no signed-in Google account and no working Google Play Music backend**, without fatal startup exceptions.
3. Browse/load local audio and play a known project-created fixture through the app's real `com.google.android.music.playback2.MusicPlaybackService` → `PlaybackManager` → `MediaPlayerController` path, then stop cleanly (automated acceptance flow: **`OFFLINE_LOCAL_PLAYBACK_V1`**).
4. Unit tests, lint/build checks, and an emulator playback smoke test.

### Known service limitations (not in scope unless separately proven)

Google shut down Google Play Music consumer service in 2020. Source code being present in the APK **does not mean a remote feature works**:

- Cloud library sync, streaming catalogue, radio/instant mixes, podcasts directory, search/top charts, and adaptive home ("Listen Now") depend on retired Google backends.
- Google account sign-in, subscriptions/trials, Finsky billing, and device entitlements (`Nautilus`) cannot be revived without proprietary server infrastructure and will be gated out of the offline local-playback path.
- Google Cast, DIAL/Sonos, Wear OS data sync, Android Auto online content, GCM push, Firebase App Indexing, and ads require retired endpoints, proprietary Play services handshakes, or certificate pinning to the original Google signing key (debug builds are signed with a different debug key and cannot update-install over the original APK).

## Repository layout

| Path | Role | Mutability |
| --- | --- | --- |
| `PLAN.md` | Authoritative phased goal and release gates | Project plan |
| `settings.gradle`, `build.gradle`, `gradle.properties`, `gradle/libs.versions.toml` | Root Gradle config and pinned AGP/SDK/Maven version catalog | Active build config |
| `gradlew`, `gradlew.bat`, `gradle/wrapper/` | Checked-in official Gradle `8.2.1` wrapper (SHA-256 validated in CI) | Active build tooling |
| `app/build.gradle` | `:app` Android application module + resource/classpath/R-forwarder sync tasks | Active build config |
| `app/src/main/AndroidManifest.xml`, `app/src/main/res/` | 7 deterministic overlay files (manifest, styleables, `public.xml`-only IDs, layout aliases, merged `ldrtl-v17` styles) | Generated via `scripts/generate_gradle_overlays.py` |
| `app/src/main/aidl/` | Minimal AOSP hidden AIDL stubs (`IPackageStatsObserver`, `PackageStats`) for Primes | Active build input |
| `app/src/test/java/` | JVM unit tests (`Phase01ProjectConfigTest`) | Active tests |
| `.github/workflows/ci.yml` | GitHub Actions workflow: baseline audit, wrapper validation, debug APK build, JVM unit tests, APK inspection & upload | Active CI |
| `bin/og/` | Original signed reference APK | **Immutable reference** — never a build output |
| `resources/classes.dex`, `resources/classes2.dex` | Byte-identical DEX copies from the APK | **Immutable reference** for decompiler/bytecode comparison |
| `resources/AndroidManifest.xml`, `resources/res/`, `resources/assets/` | Unmodified decoded reference manifest, resources (305 qualifier dirs), assets | Mapped read-only into `:app` build |
| `sources/` | JADX-decompiled app + embedded vendor Java (6,726 compiled; 861 excluded for `R.java`, JUnit, & Maven deps) | Repaired build inputs (Phases 01–02) |
| `docs/PHASE_00_BASELINE.md`, `docs/phase00/*` | Phase 00 inventory, risk register, checksums, `decompiler_stubs.tsv`, `public_only_symbols.tsv` | Baseline record |
| `docs/PHASE_01_GRADLE_PORT.md` | Phase 01 Gradle port, Maven provenance/licenses, compatibility & decompiler repair log | Build port record |
| `scripts/phase00_audit.py`, `scripts/generate_gradle_overlays.py` | Stdlib-only reproducible baseline auditor & overlay generator/verifier | Tooling |
| `scripts/generate_fixture.py`, `tests/` | Deterministic CC0 440 Hz WAV test tone (2 s, 176,444 bytes) + 13 Python unit tests | Project-created test inputs |

## Prerequisites & build instructions

### Build the debug APK and run JVM unit tests

Prerequisites (matching [`.github/workflows/ci.yml`](.github/workflows/ci.yml), no secrets or IDE steps required):

- **JDK 17** (CI uses Eclipse Temurin 17)
- **Android SDK** (`ANDROID_HOME` set) with:
  - `platforms;android-29`
  - `build-tools;34.0.0`
  - `platform-tools`
- Internet access on first build to resolve pinned Maven dependencies from `google()` and `mavenCentral()` (plus Gradle `8.2.1` via `./gradlew`).

```sh
# Verify pinned Gradle wrapper version (8.2.1)
./gradlew --version

# Assemble debug APK -> app/build/outputs/apk/debug/app-debug.apk
./gradlew clean :app:assembleDebug

# Run JVM unit tests -> app/build/reports/tests/testDebugUnitTest/
./gradlew :app:testDebugUnitTest
```

On GitHub Actions (`Android Build CI`), successful runs upload:
- **`playphoenix-debug-apk`** (`app/build/outputs/apk/debug/app-debug.apk`)
- **`playphoenix-unit-test-reports`** (`app/build/reports/tests/testDebugUnitTest/`)

### Verify baseline invariants & overlays (no Android SDK or JDK required)

Requires Python 3.8+ (standard library only):

```sh
# Phase 00 immutability, resource/manifest consistency, and stub ratchet (40 passed, 0 failed):
python3 scripts/phase00_audit.py

# Confirm the 7 checked-in Gradle overlay files match deterministic generator output:
python3 scripts/generate_gradle_overlays.py --check

# Unit tests for the Phase 00 auditor and fixture generator (13 tests, ~1 s):
python3 -m unittest discover -s tests -v

# Verify (or regenerate) the deterministic CC0 audio fixture:
python3 scripts/generate_fixture.py --check
```

Note: `.gitignore` ignores `**/build/` for Gradle output, which matches the tracked decompiled directory `sources/com/google/devtools/build/`. Stage any intentional changes in that path with `git add -f`.

## Roadmap

- [x] **Phase 00 — Establish a reproducible baseline:** inventory, JADX fingerprint, 100% APK↔DEX/ARSC/AXML comparison, dependency inventory, compile/runtime risk register, `OFFLINE_LOCAL_PLAYBACK_V1` acceptance flow, and CC0 test fixture.
- [x] **Phase 01 — Port to a conventional Gradle Android project:** checked-in Gradle `8.2.1` wrapper, AGP `8.2.2` / API 29 pinned toolchain, non-destructive source-set mapping, 7 deterministic overlays (`public.xml`-only symbols + `<declare-styleable>` + layout aliases + merged `ldrtl-v17`), 40 legacy `R` forwarders, 12 pinned Maven dependency replacements, full Java compilation recovery (`19,045` → `0` errors), JVM unit tests, and green GitHub Actions debug APK build ([details](docs/PHASE_01_GRADLE_PORT.md)).
- [ ] **Phase 02 — Recover runtime behavior:** emulator startup diagnostics, triage/reconstruct critical-path `Method not decompiled` stubs, gate cloud/sign-in/Nautilus onboarding offline, add targeted unit tests.
- [ ] **Phase 03 — Release-ready local player & CI:** end-to-end emulator playback + stop smoke test offline, lint, artifacts, final run/troubleshooting docs.
