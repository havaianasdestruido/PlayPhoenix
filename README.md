# PlayPhoenix

PlayPhoenix is a recovery project turning a decompiled snapshot of **Google Play Music 8.22.8261-1.P** (`com.google.android.music`, versionCode `82611`) into a reproducible, offline-capable local Android music player built with Gradle and verified on GitHub Actions.

> **Current status — PHASE 01 complete (reproducible Gradle debug APK builds cleanly on CI).**
> `./gradlew :app:assembleDebug :app:testDebugUnitTest` compiles all 7,021 active Java sources, packages and verifies `app/build/outputs/apk/debug/app-debug.apk` on GitHub Actions, and passes JVM smoke tests with zero local secrets or manual IDE steps. **Runtime boot and emulator playback are not yet verified** — the 330 JADX `Method not decompiled` stubs (45 critical-path), offline cloud gating, crash recovery, and emulator acceptance belong to [Phases 02–03](PLAN.md#phase-02--recover-compilation-and-runtime-behavior).

## Origin and provenance

- Original reference APK: `bin/og/com.google.android.music_8.22.8261-1.P-82611_minAPI16(nodpi)_apkmirror.com.apk` (15,921,930 bytes; SHA-256 `472eb568f6dc618dbfe8837d885888c98b7d25db8e775f0b87fabe5b61a6bb01`). The filename carries an APKMirror label; no download receipt or redistribution license is included, so this is an interoperability/recovery study, not an official Google distribution.
- `sources/` (7,587 Java files) and `resources/` (decoded manifest, `res/`, `assets/`, extracted DEX and metadata) were produced by **JADX 1.4.5–1.4.7** on JDK 9+, fingerprinted from embedded `JADX ERROR` stack-trace line numbers against upstream `skylot/jadx` tags.
- Every one of the APK's 3,112 ZIP entries is accounted for against `resources/` (DEX and manifest/resource-table cross-checked by `scripts/phase00_audit.py`). Full evidence, checksums, dependency inventory, and risk register live in [`docs/PHASE_00_BASELINE.md`](docs/PHASE_00_BASELINE.md); Gradle architecture, pinned toolchain/dependencies, and Phase 01 compile-repair notes live in [`docs/PHASE_01_GRADLE_PORT.md`](docs/PHASE_01_GRADLE_PORT.md).
- Google Play Music and all app assets/code remain subject to their original rights holders. Embedded upstream build keys, OAuth/client metadata, and `resources/com/google/api/client/googleapis/google.jks` are legacy reference artifacts — **never reuse them as credentials or signing keys** (`google.jks` and legacy signing/build files are explicitly excluded from the built APK and verified absent by CI).

## Supported scope

The release target ([`PLAN.md`](PLAN.md)) is deliberately narrow and honest:

1. Reproducible clean-checkout debug APK build using a checked-in Gradle wrapper on GitHub Actions, without secrets or machine-local SDK paths. *(Done in Phase 01.)*
2. Install and launch on an emulator **offline, with no signed-in Google account and no working Google Play Music backend**, without fatal startup exceptions. *(Planned: Phase 02.)*
3. Browse/load local audio and play a known project-created fixture through the app's real `com.google.android.music.playback2.MusicPlaybackService` → `PlaybackManager` → `MediaPlayerController` path, then stop cleanly (automated acceptance flow: **`OFFLINE_LOCAL_PLAYBACK_V1`**). *(Planned: Phases 02–03.)*
4. Unit tests, lint/build checks, and an emulator playback smoke test. *(Smoke unit tests in Phase 01; full suite & lint in Phases 02–03.)*

### Known service limitations (not in scope unless separately proven)

Google shut down Google Play Music consumer service in 2020. Source code being present in the APK **does not mean a remote feature works**:

- Cloud library sync, streaming catalogue, radio/instant mixes, podcasts directory, search/top charts, and adaptive home ("Listen Now") depend on retired Google backends.
- Google account sign-in, subscriptions/trials, Finsky billing, and device entitlements (`Nautilus`) cannot be revived without proprietary server infrastructure and will be gated out of the offline local-playback path.
- Google Cast, DIAL/Sonos, Wear OS data sync, Android Auto online content, GCM push, Firebase App Indexing, and ads require retired endpoints, proprietary Play services handshakes, or certificate pinning to the original Google signing key (debug builds are signed with a different debug key and cannot update-install over the original APK).

## Repository layout

| Path | Role | Mutability |
| --- | --- | --- |
| `PLAN.md` | Authoritative phased goal and release gates | Project plan |
| `settings.gradle`, `build.gradle`, `gradle.properties` | Root Gradle project config and legacy support/resource flags | Build config |
| `gradle/libs.versions.toml`, `gradle/wrapper/` | Pinned version catalog and official Gradle 8.2.1 wrapper | Build config |
| `app/build.gradle` | `:app` module config, custom sync/compat tasks, Maven deps | Build config |
| `app/src/main/` | Generated AGP 8 manifest, materialized `ids`/`styleables`/`layouts`/`styles_ldrtl_dedup`, `IPackageStatsObserver` stub | Generated (`--check`) + stub |
| `app/src/test/` | JVM JUnit 4 unit tests (`Phase01BuildConfigTest`) | Test suite |
| `.github/workflows/ci.yml` | GitHub Actions workflow (audit, Gradle debug APK, unit tests, APK verification, artifact upload) | CI config |
| `bin/og/` | Original signed reference APK | **Immutable reference** — never a build output |
| `resources/classes.dex`, `resources/classes2.dex` | Byte-identical DEX copies from the APK | **Immutable reference** for decompiler/bytecode comparison |
| `resources/AndroidManifest.xml`, `resources/res/`, `resources/assets/` | Decoded manifest, resources (305 qualifier dirs), assets | **Untouched** snapshot mapped via Gradle tasks |
| `resources/META-INF/`, `resources/com/`, `resources/org/`, `*.properties` | Extracted signing metadata, SPI registrations, legacy JKS, build metadata | Reference/classpath audit inputs; signing/JKS files excluded from APK |
| `sources/` | JADX-decompiled app + embedded vendor Java (7,587 files; 7,021 active) | Repaired in Phase 01 (0 compile errors; 330 UOE stubs retained for Phase 02) |
| `docs/PHASE_00_BASELINE.md` | Phase 00 inventory, risk register, acceptance flow, and build-path plan | Living baseline record |
| `docs/PHASE_01_GRADLE_PORT.md` | Phase 01 toolchain pins, custom Gradle tasks, dependencies, and compile repairs | Phase 01 record |
| `docs/phase00/` | Immutable hashes (`baseline-checksums.json`), `decompiler_stubs.tsv` (330 rows), `public_only_symbols.tsv` (297 rows) | Phase 00 baseline snapshot |
| `scripts/phase00_audit.py` | Stdlib-only reproducible baseline/consistency auditor | Tooling |
| `scripts/generate_phase01_resources.py` | Deterministic generator (`--check`) for the 7 tracked `app/src/main/` manifest/resource files | Tooling |
| `scripts/generate_fixture.py`, `tests/fixtures/` | Deterministic CC0 440 Hz WAV test tone (2 s, 176,444 bytes) | Project-created test input |

## Build and test instructions

### Prerequisites

- **JDK 17** (CI uses Temurin 17)
- **Android SDK** (`ANDROID_HOME` / `ANDROID_SDK_ROOT`) with:
  - `platform-tools`
  - `platforms;android-29`
  - `build-tools;34.0.0`
- **Python 3.8+** (standard library only, for baseline/generator verification)

### Baseline and resource checks (no Android SDK or JDK required)

```sh
# Integrity & stub-ratchet checks (original APK/DEX immutability + 0 new UOE stubs):
python3 scripts/phase00_audit.py

# Unit tests for the Phase 00 auditor and fixture generator (13 tests, ~1 s):
python3 -m unittest discover -s tests -v

# Verify generated app/src/main/ manifest & resource files match scripts/generate_phase01_resources.py:
python3 scripts/generate_phase01_resources.py --check

# Verify (or regenerate) the deterministic CC0 audio fixture:
python3 scripts/generate_fixture.py --check
```

### Build debug APK and run JVM unit tests

```sh
./gradlew --no-daemon --version
./gradlew --no-daemon :app:assembleDebug :app:testDebugUnitTest
```

Artifacts produced:
- Debug APK: `app/build/outputs/apk/debug/app-debug.apk` (also uploaded by GitHub Actions as `playphoenix-debug-apk`)
- Unit test reports: `app/build/reports/tests/testDebugUnitTest/` (uploaded by GitHub Actions as `unit-test-reports`)

> Note: Do not install and expect runtime playback yet — emulator startup, critical-path `Method not decompiled` stub reconstruction, offline gating, `:app:lintDebug`, and `:app:connectedDebugAndroidTest` will be added in Phases 02–03.

## Roadmap

- [x] **Phase 00 — Establish a reproducible baseline:** inventory, JADX fingerprint, 100% APK↔DEX/ARSC/AXML comparison, dependency inventory, compile/runtime risk register, `OFFLINE_LOCAL_PLAYBACK_V1` acceptance flow, and CC0 test fixture.
- [x] **Phase 01 — Port to a conventional Gradle Android project:** Gradle 8.2.1 wrapper, AGP 8.2.2 + pinned SDK/Maven catalog, deterministic resource/manifest generation (297 `public.xml`-only symbols + 148 `<declare-styleable>` blocks + `values-ldrtl-v17` dedup), IMA SDK disambiguation task, full Java compilation across 7,021 active sources (0 errors, 0 new UOE stubs), JVM smoke tests, and green GitHub Actions debug APK build.
- [ ] **Phase 02 — Recover runtime behavior:** reconstruct critical-path `Method not decompiled` stubs on startup/library/playback paths, gate cloud/sign-in/Nautilus onboarding offline, add unit tests, emulator diagnostics.
- [ ] **Phase 03 — Release-ready local player & CI:** end-to-end emulator playback + stop smoke test offline, lint, artifacts, final run/troubleshooting docs.
