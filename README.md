# PlayPhoenix

PlayPhoenix is a recovery project turning a decompiled snapshot of **Google Play Music 8.22.8261-1.P** (`com.google.android.music`, versionCode `82611`) into a reproducible, offline-capable local Android music player built with Gradle and verified on GitHub Actions.

> **Current status — Phase 01 complete; Phase 02 is in progress.** Phase 02 has added API-aware audio permissions, recovered local-store/playback helpers, fixed offline startup crashes, and added PlayPhoenixSrv with app-side URL selection and health checks. See [`docs/PHASE_02_RUNTIME_RECOVERY.md`](docs/PHASE_02_RUNTIME_RECOVERY.md) for verified work and remaining acceptance blockers.
> All 6,983 active Java files compile cleanly, JVM unit tests pass, and GitHub Actions assembles and uploads `app-debug.apk` from a clean checkout without secrets or machine-local SDK config (see [`docs/PHASE_01_GRADLE_PORT.md`](docs/PHASE_01_GRADLE_PORT.md)).
> **Important:** Offline launch is verified on API 29 AOSP; end-to-end local playback and PlayPhoenixSrv track streaming from the app remain incomplete — 323 `Method not decompiled` stubs remain, including 41 tagged critical-path methods.

## Origin and provenance

- Original reference APK: `bin/og/com.google.android.music_8.22.8261-1.P-82611_minAPI16(nodpi)_apkmirror.com.apk` (15,921,930 bytes; SHA-256 `472eb568f6dc618dbfe8837d885888c98b7d25db8e775f0b87fabe5b61a6bb01`). The filename carries an APKMirror label; no download receipt or redistribution license is included, so this is an interoperability/recovery study, not an official Google distribution.
- `sources/` (7,587 Java files; 6,983 active after excluding 41 `R.java`, 104 embedded test files, and 459 vendor files replaced by Maven dependencies) and `resources/` (decoded manifest, `res/`, `assets/`, extracted DEX and metadata) were produced by **JADX 1.4.5–1.4.7** on JDK 9+, fingerprinted from embedded `JADX ERROR` stack-trace line numbers against upstream `skylot/jadx` tags.
- Every one of the APK's 3,112 ZIP entries is accounted for against `resources/` (DEX and manifest/resource-table cross-checked by `scripts/phase00_audit.py`). Full evidence, checksums, dependency inventory, and risk register live in [`docs/PHASE_00_BASELINE.md`](docs/PHASE_00_BASELINE.md).
- Google Play Music and all app assets/code remain subject to their original rights holders. Embedded upstream build keys, OAuth/client metadata, and `resources/com/google/api/client/googleapis/google.jks` are legacy reference artifacts — **never reuse them as credentials or signing keys** (excluded from the built APK and verified in CI).

## Supported scope

The release target ([`PLAN.md`](PLAN.md)) is deliberately narrow and honest:

1. Reproducible clean-checkout debug APK build using a checked-in Gradle wrapper on GitHub Actions, without secrets or machine-local SDK paths. *(Complete in Phase 01.)*
2. Install and launch on an emulator **offline, with no signed-in Google account and no working Google Play Music backend**, without fatal startup exceptions. *(Planned: Phase 02.)*
3. Browse/load local audio and play a known project-created fixture through the app's real `com.google.android.music.playback2.MusicPlaybackService` → `PlaybackManager` → `MediaPlayerController` path, then stop cleanly (automated acceptance flow: **`OFFLINE_LOCAL_PLAYBACK_V1`**). *(Planned: Phases 02–03.)*
4. Unit tests, lint/build checks, and an emulator playback smoke test. *(JVM unit test scaffold green in Phase 01; full suite planned in Phases 02–03.)*

### Known service limitations (not in scope unless separately proven)

Google shut down Google Play Music consumer service in 2020. Source code being present in the APK **does not mean a remote feature works**:

- Cloud library sync, streaming catalogue, radio/instant mixes, podcasts directory, search/top charts, and adaptive home ("Listen Now") depend on retired Google backends.
- Google account sign-in, subscriptions/trials, Finsky billing, and device entitlements (`Nautilus`) cannot be revived without proprietary server infrastructure and will be gated out of the offline local-playback path.
- Google Cast, DIAL/Sonos, Wear OS data sync, Android Auto online content, GCM push, Firebase App Indexing, and ads require retired endpoints, proprietary Play services handshakes, or certificate pinning to the original Google signing key (debug builds are signed with a local debug key and cannot update-install over the original APK).

## Repository layout

| Path | Role | Mutability |
| --- | --- | --- |
| `PLAN.md` | Authoritative phased goal and release gates | Project plan |
| `settings.gradle`, `build.gradle`, `gradle.properties`, `gradle/libs.versions.toml` | Root Gradle 8.2.1 / AGP 8.2.2 configuration and pinned version catalog | Build config |
| `gradlew`, `gradlew.bat`, `gradle/wrapper/` | Checked-in official Gradle 8.2.1 wrapper (validated in CI) | Build wrapper |
| `app/build.gradle` | `:app` module config, resource normalizers, delegating `R.java` generator, `platform-stubs.jar` compile-only task, Maven dependencies | Build config |
| `app/src/main/` | Deterministically generated AGP manifest, `ids.xml`, layout aliases, 148 `<declare-styleable>` blocks, merged `values-ldrtl-v17/styles.xml`, protobuf SPI | Generated overlays (`--check` enforced) |
| `app/src/compileStubs/java/` | Compile-only stubs for hidden platform classes (`VMStack`, `Memory`, `Unsafe`, `IPackageStatsObserver`; never packaged into APK) | Build stubs |
| `app/src/test/java/` | JVM unit tests (JUnit 4) | Active tests |
| `.github/workflows/ci.yml` | GitHub Actions workflow: audits, wrapper validation, debug APK build, unit tests, APK/DEX inspection, artifact upload | CI workflow |
| `bin/og/` | Original signed reference APK | **Immutable reference** — never a build output |
| `resources/` | Untouched Phase 00 snapshot (`classes*.dex`, `AndroidManifest.xml`, `res/`, `assets/`, metadata) | **Immutable reference** (mapped via Gradle; normalized in `build/` only) |
| `sources/` | JADX-decompiled app + embedded vendor Java (1,382 files minimally repaired for Java 8 compilation) | Build inputs repaired across Phases 01–02 |
| `docs/PHASE_00_BASELINE.md`, `docs/phase00/` | Phase 00 inventory, risk register, immutable checksums, `decompiler_stubs.tsv`, `public_only_symbols.tsv` | Baseline records |
| `docs/PHASE_01_GRADLE_PORT.md` | Phase 01 Gradle port architecture, dependency provenance, overlay specification, compile-repair summary | Living build record |
| `scripts/phase00_audit.py` | Stdlib-only baseline/immutability/ratchet auditor | Tooling |
| `scripts/generate_phase01_resources.py` | Deterministic generator (`--check`) for the 8 overlay files under `app/src/main/` | Tooling |
| `scripts/generate_fixture.py`, `tests/` | Deterministic CC0 440 Hz WAV test tone (2 s, 176,444 bytes) and Python unit tests | Test fixtures & tooling tests |

## PlayPhoenixSrv

A self-hosted Node.js server is in [server/README.md](server/README.md), with deploy configs for Vercel, Netlify, and Render. Use a local audio directory on a persistent Node host or a JSON track manifest with HTTPS object storage on serverless hosts. In the app, open Settings > PlayPhoenixSrv, enter the server base URL, use Test connection, then choose Browse tracks to search and stream its library. The API has no built-in login; protect the catalog and audio URLs with hosting access controls or signed storage URLs when needed.

## Build and test instructions

### Prerequisites

- **JDK 17** (e.g., Eclipse Temurin 17; required by Gradle 8.2.1 / AGP 8.2.2)
- **Android SDK** with `ANDROID_HOME` (or `ANDROID_SDK_ROOT`) set and the pinned packages installed:
  - `platforms;android-29`
  - `build-tools;34.0.0`
  - `platform-tools`
- **Python 3.8+** (standard library only) for baseline audits and overlay verification

### Build debug APK and run JVM unit tests

```sh
./gradlew --version
./gradlew clean :app:assembleDebug :app:testDebugUnitTest
```

Output debug APK: `app/build/outputs/apk/debug/app-debug.apk` (also uploaded as the `playphoenix-debug-apk` artifact on every successful GitHub Actions run). Unit test reports are written to `app/build/reports/tests/testDebugUnitTest/`.

### Verify baseline invariants and generated overlays (no Android SDK or JDK required)

```sh
# Immutable APK/DEX hashes, resource consistency, and downward stub ratchet (40 PASS checks):
python3 scripts/phase00_audit.py

# Verify checked-in app/src/main/ overlays match deterministic generator output byte-for-byte:
python3 scripts/generate_phase01_resources.py --check

# Python unit tests for the Phase 00 auditor, WAV fixture generator, and Phase 01 resource generator:
python3 -m unittest discover -s tests -v

# Verify (or regenerate) the deterministic audio fixture:
python3 scripts/generate_fixture.py --check
```

> Note: `phase00_audit.py --strict-snapshot` applies only to the frozen Phase 00 commit before `sources/` compilation repairs. In Phase 01+, `phase00_audit.py` (without `--strict-snapshot`) still strictly enforces original APK/DEX immutability while treating baseline defect/stub counts as downward ratchets (`329/330` stubs remain, `0` new).

Emulator install/launch and instrumentation commands (`:app:connectedDebugAndroidTest`, `adb install`, offline playback smoke test for `com.android.music.activitymanagement.TopLevelActivity`) will be added in Phases 02–03 once runtime behavior is verified.

## Roadmap

- [x] **Phase 00 — Establish a reproducible baseline:** inventory, JADX fingerprint, 100% APK↔DEX/ARSC/AXML comparison, dependency inventory, compile/runtime risk register, `OFFLINE_LOCAL_PLAYBACK_V1` acceptance flow, and CC0 test fixture.
- [x] **Phase 01 — Port to a conventional Gradle Android project:** Gradle 8.2.1 wrapper, AGP 8.2.2 / JDK 17 / SDK 29 toolchain pins, source-set mapping, 9 Maven dependency replacements, compile-only hidden platform stubs, deterministic overlays (manifest, 139 `ids.xml` entries, `nowplaying_art_page` aliases, 148 `<declare-styleable>` blocks, merged RTL styles, protobuf SPI), 40 delegating `R.java` aliases, Java compilation repairs (`17,121 → 0` `javac` errors across 6,983 active files), and GitHub Actions debug APK build + DEX/signing inspection.
- [ ] **Phase 02 — Recover compilation and runtime behavior:** in progress; see [`docs/PHASE_02_RUNTIME_RECOVERY.md`](docs/PHASE_02_RUNTIME_RECOVERY.md) for completed changes and remaining blockers.
- [ ] **Phase 03 — Release-ready local player & CI:** end-to-end emulator playback + stop smoke test offline, lint, artifacts, final run/troubleshooting docs.
