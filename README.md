# PlayPhoenix

PlayPhoenix is an effort to turn the included decompiled Google Play Music
`8.22.8261-1.P` snapshot into a reproducible Android Gradle project and a usable
offline local-music app.

## Current status

**PHASE 00 inventory is complete; the app is not buildable yet.**

The repository contains the original decompiled Java, decoded resources and
manifest, and the original APK. It does not yet contain a Gradle project,
wrapper, or CI build. No startup, import, or playback stubs have been repaired in
this phase.

The selected functional target is **LP-01 — Offline On-Device Song Lifecycle**:
cold launch without an account or network, import one local audio fixture,
browse to it, play it through the app's real playback service/player, observe
state and position progress, pause/resume, and stop cleanly.

See:

- [`PLAN.md`](PLAN.md) — full recovery plan and release gates;
- [`docs/phase-00-inventory.md`](docs/phase-00-inventory.md) — inventory, risks,
  and planned build path;
- [`docs/local-playback-acceptance.md`](docs/local-playback-acceptance.md) — named
  acceptance flow and test approach;
- [`docs/phase-00-inventory.json`](docs/phase-00-inventory.json) — deterministic
  machine-readable baseline.

## Snapshot provenance

| Property | Value |
|---|---|
| Package | `com.google.android.music` |
| Version | `8.22.8261-1.P` (`82611`) |
| SDK | min 16, target 28, compile 29 |
| Original APK | `bin/og/com.google.android.music_8.22.8261-1.P-82611_minAPI16(nodpi)_apkmirror.com.apk` |
| APK SHA-256 | `472eb568f6dc618dbfe8837d885888c98b7d25db8e775f0b87fabe5b61a6bb01` |
| Decompiler | JADX-style output; exact version not recoverable |
| Java sources | 7,587 files |
| Resource files | 3,515 files |

The original APK is retained for reference. The DEX files under `resources/` are
byte-identical to the APK copies. Do not overwrite these snapshot inputs with
build output.

## Repository layout

```text
PLAN.md                 Recovery plan and acceptance gates
bin/og/                 Original APK
sources/                Decompiled Java, including generated/vendor code
resources/
  AndroidManifest.xml   Decoded manifest
  classes*.dex          Byte-identical DEX copies
  res/                  Decoded Android resources
  assets/               Runtime assets and certificates
  META-INF/             Signing metadata and service-loader declarations
docs/                   PHASE 00 inventory and acceptance documentation
scripts/                Read-only inventory tooling
```

## Reproduce the PHASE 00 inventory

The inventory script is read-only with respect to the snapshot. It uses Python
analysis packages, not an Android SDK.

```bash
python3 -m pip install --target /tmp/playphoenix-phase00 \
  -r scripts/requirements-phase00.txt

PYTHONPATH=/tmp/playphoenix-phase00 \
  python3 scripts/phase00_inventory.py --check docs/phase-00-inventory.json
```

To regenerate the report after an intentional, reviewed snapshot change:

```bash
PYTHONPATH=/tmp/playphoenix-phase00 \
  python3 scripts/phase00_inventory.py --output docs/phase-00-inventory.json
```

The script exits non-zero when the generated report differs from the checked-in
baseline.

## Build and run

There is intentionally no `./gradlew` command yet. PHASE 01 will add a pinned
Gradle wrapper, Android Gradle Plugin, JDK/SDK prerequisites, source-set mapping,
and CI. Until then, do not treat Java syntax checks or the inventory script as a
successful app build.

The future quick-start will use the same commands as CI, beginning with:

```bash
./gradlew :app:assembleDebug
```

That command is a plan, not a currently working instruction.

## Supported scope and limitations

The project targets a usable **local** music experience. The original Google Play
Music cloud service, Google account sign-in, subscriptions, casting, purchases,
and remote catalogue are not promised. Those services may be retired, gated, or
dependent on proprietary infrastructure. Source code presence alone is not
evidence that a remote feature works.

Known PHASE 00 blockers include:

- `READ_EXTERNAL_STORAGE` is requested by code but absent from the manifest;
- 330 methods are decompiler stubs, including core MediaStore import methods;
- 15 files fail `javalang` parsing and 20 contain tree-sitter errors;
- resources need ARSC-aware reconstruction, including 177 nine-patch PNGs and a
  layout alias;
- generated `R`, AutoValue, protobuf, and embedded vendor code must be separated
  from AGP-generated code and pinned dependencies.

The full risk register is in the inventory document.

## Security and licensing notes

This is a decompiled historical snapshot for recovery work. Keep the original
APK and provenance available, but do not reuse embedded production API keys or
other historical credentials. No private signing key is included; the Google
certificate and bundled `.jks` trust store are public reference material.

Any future audio fixture must be project-created or licensed for redistribution.
Do not commit copyrighted commercial music, keystores, service-account
credentials, or generated APKs.
