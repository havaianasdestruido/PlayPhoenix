# PlayPhoenix

PlayPhoenix is a recovery project turning a decompiled snapshot of **Google Play Music 8.22.8261-1.P** (`com.google.android.music`, versionCode `82611`) into a reproducible, offline-capable local Android music player built with Gradle and verified on GitHub Actions.

> **Current status — PHASE 01 in progress (Gradle project + ECJ fix-to-zero).**
> Gradle project/wrapper, hidden-API stubs, resource mapping, and the class-rename/metalog repairs are in place. The decompiled tree compiles with **ECJ 4.6.1 from 12,957 errors down to 2,390 (0 syntax errors)**; the fix-to-zero campaign continues (see [`docs/PHASE_01_BUILD.md`](docs/PHASE_01_BUILD.md) for the harness, progress table, and remaining clusters). CI runs the harness on every push (`.github/workflows/phase01-ecj.yml`), gating on zero syntax errors. Emulator acceptance remains [Phases 02–03](PLAN.md#phase-02--recover-compilation-and-runtime-behavior).

## Origin and provenance

- Original reference APK: `bin/og/com.google.android.music_8.22.8261-1.P-82611_minAPI16(nodpi)_apkmirror.com.apk` (15,921,930 bytes; SHA-256 `472eb568f6dc618dbfe8837d885888c98b7d25db8e775f0b87fabe5b61a6bb01`). The filename carries an APKMirror label; no download receipt or redistribution license is included, so this is an interoperability/recovery study, not an official Google distribution.
- `sources/` (7,587 Java files) and `resources/` (decoded manifest, `res/`, `assets/`, extracted DEX and metadata) were produced by **JADX 1.4.5–1.4.7** on JDK 9+, fingerprinted from embedded `JADX ERROR` stack-trace line numbers against upstream `skylot/jadx` tags.
- Every one of the APK's 3,112 ZIP entries is accounted for against `resources/` (DEX and manifest/resource-table cross-checked by `scripts/phase00_audit.py`). Full evidence, checksums, dependency inventory, and risk register live in [`docs/PHASE_00_BASELINE.md`](docs/PHASE_00_BASELINE.md).
- Google Play Music and all app assets/code remain subject to their original rights holders. Embedded upstream build keys, OAuth/client metadata, and `resources/com/google/api/client/googleapis/google.jks` are legacy reference artifacts — **never reuse them as credentials or signing keys**.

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
| `bin/og/` | Original signed reference APK | **Immutable reference** — never a build output |
| `resources/classes.dex`, `resources/classes2.dex` | Byte-identical DEX copies from the APK | **Immutable reference** for decompiler/bytecode comparison |
| `resources/AndroidManifest.xml`, `resources/res/`, `resources/assets/` | Decoded manifest, resources (305 qualifier dirs), assets | Build inputs to map in Phase 01; patched only with documented rationale |
| `resources/META-INF/`, `resources/com/`, `resources/org/`, `*.properties` | Extracted signing metadata, SPI registrations, legacy JKS, build metadata | Reference/classpath audit inputs; signing files are not reused |
| `sources/` | JADX-decompiled app + embedded vendor Java | Build inputs to repair in Phases 01–02 |
| `docs/PHASE_00_BASELINE.md` | Phase 00 inventory, risk register, acceptance flow, and build-path plan | Living baseline record |
| `docs/phase00/baseline-checksums.json` | Immutable file hashes + frozen Phase 00 tree digests | Immutable hashes permanent; mutable digests Phase 00 only |
| `docs/phase00/decompiler_stubs.tsv` | All 330 `Method not decompiled` sites with DEX verification & triage tag | Regenerated by audit script |
| `docs/phase00/public_only_symbols.tsv` | 296 IDs + 1 dropped layout alias (`nowplaying_art_page`) that exist only in `values/public.xml` | Phase 01 must materialize before removing `public.xml` |
| `scripts/phase00_audit.py` | Stdlib-only reproducible baseline/consistency auditor | Tooling |
| `scripts/generate_fixture.py`, `tests/fixtures/` | Deterministic CC0 440 Hz WAV test tone (2 s, 176,444 bytes) | Project-created test input |

## Verify the baseline today (no Android SDK or JDK required)

Requires Python 3.8+ (standard library only):

```sh
# Full Phase 00 gate: immutable hashes + frozen decompilation trees + APK/DEX/ARSC/AXML/manifest checks + WAV fixture
python3 scripts/phase00_audit.py --strict-snapshot

# Once Phase 01+ build repairs begin, drop --strict-snapshot (mutable-tree drift becomes informational;
# original APK and DEX immutability checks still fail on any change):
python3 scripts/phase00_audit.py

# Optional full Java 8 grammar parse of all 7,587 source files:
python3 -m pip install javalang
python3 scripts/phase00_audit.py --javalang

# Unit tests for the Phase 00 auditor and fixture generator (~1 s, includes negative/regression tests):
python3 -m unittest discover -s tests -v

# Verify (or regenerate) the deterministic audio fixture:
python3 scripts/generate_fixture.py --check
```

All **42** checks pass at frozen baseline (`43` with `--javalang`, which confirms the 15 known grammar-broken files; `40` in non-strict repair mode, which turns known baseline defect counts into downward ratchets so Phase 01–03 fixes pass while regressions fail).

## Build and run instructions (planned for Phase 01–03)

Gradle build commands are **not available yet**. Phase 01 will add `settings.gradle`, `app/build.gradle`, the checked-in `./gradlew` wrapper, pinned JDK/AGP/Android SDK versions, and GitHub Actions CI. Once Phase 01 lands, the documented clean-checkout entry points will be:

```sh
# Planned from Phase 01 — do not run until gradlew is checked in:
./gradlew --version
./gradlew clean :app:assembleDebug :app:testDebugUnitTest :app:lintDebug
```

Phase 03 will add emulator instrumentation commands (`:app:connectedDebugAndroidTest`), APK artifact locations (`app/build/outputs/apk/debug/app-debug.apk`), `adb install` / launch steps for `com.android.music.activitymanagement.TopLevelActivity`, and troubleshooting notes.

## Roadmap

- [x] **Phase 00 — Establish a reproducible baseline:** inventory, JADX fingerprint, 100% APK↔DEX/ARSC/AXML comparison, dependency inventory, compile/runtime risk register, `OFFLINE_LOCAL_PLAYBACK_V1` acceptance flow, and CC0 test fixture.
- [ ] **Phase 01 — Port to a conventional Gradle Android project:** wrapper, pinned toolchain, source-set mapping, materialize 297 `public.xml`-only symbols + restore app `<declare-styleable>` blocks before removing `public.xml` / `R.java`, `.gitignore` (seeded in Phase 00), GitHub Actions debug APK build.
- [ ] **Phase 02 — Recover compilation and runtime behavior:** fix syntax/type/decompiler-stub failures on startup/library/playback paths, gate cloud/sign-in/Nautilus onboarding offline, add unit tests, emulator diagnostics.
- [ ] **Phase 03 — Release-ready local player & CI:** end-to-end emulator playback + stop smoke test offline, lint, artifacts, final run/troubleshooting docs.
