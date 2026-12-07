# PHASE 00 — Inventory and risk baseline

## Status

PHASE 00 inventory is complete. This note and its machine-readable companion are
documentation only: the original `sources/`, `resources/`, `bin/`, and `PLAN.md`
snapshot has not been repaired or rewritten. PHASE 01 (the Gradle port) has not
started.

- Snapshot base commit: `33a516d88c0c4c1490ebc37a6491a1042535b9f9`
- Machine-readable report: [`phase-00-inventory.json`](phase-00-inventory.json)
- Reproduction/check script: [`../scripts/phase00_inventory.py`](../scripts/phase00_inventory.py)
- Selected end-to-end acceptance flow: [`local-playback-acceptance.md`](local-playback-acceptance.md)

The JSON report is deterministic for the checked-in snapshot and pinned analysis
tools. It is the detailed inventory; this document summarizes the findings and
the planned response.

## 1. Method and provenance

The inventory was produced read-only from the repository and the original APK.
The APK and its compiled resource table are authoritative when decoded output is
ambiguous. The decoded tree is a JADX-style decompilation; exact JADX version
metadata was not recoverable. Source comments identify `classes.dex` and
`classes2.dex` as inputs.

`resources/build-data.properties` describes a Blaze/gmscore build
(`gmscore_v9.1_SDK_RC07`, 2017). It is bundled provenance, **not** the Play Music
app's Gradle/toolchain metadata and must not be used to select an AGP or JDK.

No Java/Gradle project, wrapper, Android SDK, `adb`, `aapt`, or `apkanalyzer` was
present at inventory time. The report records the absence of project build files;
tool installation belongs to PHASE 01.

## 2. Repository baseline

| Item | Count |
|---|---:|
| Tracked snapshot inputs | 11,104 |
| `PLAN.md` | 1 |
| Original APKs under `bin/` | 1 |
| Files under `resources/` | 3,515 |
| Files under `resources/res/` | 3,498 |
| Java files under `sources/` | 7,587 |
| XML files under `resources/` | 1,694 |
| XML files under `resources/res/` | 1,691 |

Resource extensions are dominated by 1,805 PNGs and 1,694 XML files. The source
tree also contains 41 generated `R.java` files, vendor libraries, protobuf and
AutoValue output, obfuscated code, and JADX rename aliases. There are no
`BuildConfig` files or references.

The original APK remains under `bin/og/`; the decoded DEX copies are byte-identical
to the APK entries. `resources/resources.arsc` is not present, so resource values
and configurations were read from the APK's compiled table.

## 3. APK and DEX identity

### Original APK

| Property | Value |
|---|---|
| Path | `bin/og/com.google.android.music_8.22.8261-1.P-82611_minAPI16(nodpi)_apkmirror.com.apk` |
| Size | 15,921,930 bytes |
| SHA-256 | `472eb568f6dc618dbfe8837d885888c98b7d25db8e775f0b87fabe5b61a6bb01` |
| ZIP entries | 3,112 |
| Package | `com.google.android.music` |
| Version | `8.22.8261-1.P` (`82611`) |
| SDK | min 16, target 28, compile 29 (codename 10) |
| Application | `com.google.android.music.ui.PhoneMusicApplication` |
| Native libraries | None (`.so`) |

The APK reports v1, v2, and v3 signatures with one Google Inc. Android
certificate:

- SHA-1: `38918a453d07199354f8b19af05ec6562ced5788`
- SHA-256: `f0fd6c5b410f25cb25c3b53346c8972fae30f8ee7411df910480ad6b2d60db83`

This is public certificate metadata, not a private signing key.

### DEX census

| DEX | Classes | Defined methods | Defined fields | SHA-256 |
|---|---:|---:|---:|---|
| `classes.dex` | 8,615 | 51,778 | 62,116 | `70f6e65bebe12a5f734f1123794b2beb0b12a4a61cc0d8ef1d6ad029aca7ae6c` |
| `classes2.dex` | 8,069 | 42,270 | 23,702 | `9350a71d24127e366fc5baee556f00ef0a2289dd603e5c4180f633fa33ca3c17` |
| **Total** | **16,684** | **94,048** | **85,818** | Both match APK entries |

There are no duplicate class definitions across the two DEX files. The combined
type table references 19,345 unique descriptors:

- 16,684 defined descriptors;
- 2,661 external descriptors: 1,329 object types, 1,323 array types, and 9
  primitive types.

### Source-to-DEX mapping

The alias-aware mapping accounts for every defined class:

| Mapping stage | Classes |
|---|---:|
| Direct Java declarations | 12,888 |
| JADX `renamed from:` aliases | 867 |
| Enclosing-source matches for synthetic/nested classes | 2,928 |
| **Generic mapped total** | **16,683 / 16,684** |
| Explicitly explained synthetic class | 1 |

The sole generic miss is
`com.google.android.music.mix.$AutoValue_MixDescriptor`. It is the anonymous
synthetic class emitted inside
`sources/com/google/android/music/mix/AutoValue_MixDescriptor.java`; JADX renamed
the sibling base to `C$$AutoValue_MixDescriptor`. All 7,587 Java files are used by
the mapping.

An earlier naive declaration/path audit reported 869 apparent extra DEX classes.
That count is superseded by the alias-aware mapping and must not be treated as
869 missing source files. It is retained in the JSON as an audit caveat.

## 4. Manifest and components

The decoded manifest matches the APK's package/version/SDK metadata.

| Component | Count |
|---|---:|
| Activities | 59 |
| Services | 26 |
| Receivers | 32 |
| Providers | 6 |
| Activity aliases | 6 |

The application runs in `:main`. Most UI activities run in `:ui` (55 of 59);
services, receivers, and providers are split between explicit `:main`/`:ui` and
the application default.

Launcher alias:

- `com.android.music.activitymanagement.TopLevelActivity`
- targets `com.google.android.music.ui.HomeActivity`
- exported, process `:ui`

Permissions:

- 26 `uses-permission` entries;
- 1 `uses-permission-sdk-23` entry;
- 1 custom signature permission (`com.google.android.music.permission.C2D_MESSAGE`).

### Manifest/DEX mismatch

After resolving dotted nested names to DEX `$` names, only two declared service
classes are absent from the DEX:

- `com.google.android.music.playback.MusicPlaybackService`
- `com.google.android.music.sync.google.gcm.DeviceGroupNotificationIntentService`

Both are present in the original APK manifest, so this is inherited snapshot
behavior, not a decoding omission. The active playback service is
`com.google.android.music.playback2.MusicPlaybackService`.

### Exported surface

Twenty-nine exported activities, services, receivers, providers, or aliases have
no explicit component permission. Examples include both content providers,
`MediaBrowserService`, `MusicUserContentService`, `SyncAdapterService`, account
and widget receivers, the media-button receiver, and several activities. The full
list is in the JSON report. This is a security-review item for PHASE 02/03; it is
not a reason to delete components silently during PHASE 00.

The decoded manifest also retains two identical `<original-package>` elements.
That duplication exists in the APK, but may need normalization for AGP's
manifest parser.

## 5. Resources

### Compiled table

| Property | Value |
|---|---:|
| Compiled public declarations | 9,687 |
| Decoded `public.xml` entries | 7,203 |
| Unique public IDs | 7,203 |
| Repeated compiled public declarations | 2,484 |
| Unique configured entries | 69,462 |
| Locales | 115 |
| Public IDs without a value | 0 |

The 79,440 figure obtained by summing configurations once per public declaration
is not a unique-entry count; repeated declarations must be deduplicated by ID.

### Reference and definition audit

- All 1,694 decoded XML files parse successfully.
- The reproducible XML scan found 12,808 `@type/name` reference occurrences
  (3,845 unique type/name pairs) and zero unresolved references after accounting
  for file resources, value resources, aliases, generated names, raw resources,
  and `@+id` declarations.
- 296 public IDs have no ordinary source definition. All 296 are ID resources
  generated by libraries/styleable processing, and all 296 have fields in the
  generated app `R.java`. They are not broken references.
- The only ordinary same-name resource gap is the alias-like layout
  `nowplaying_art_page` (`0x7f0c00d7`). Its ARSC entry points at
  `res/TQ.xml`, `res/Ck.xml`, and `res/TQ.xml`; the decoded tree contains
  `nowplaying_art_page_mutant.xml` and `nowplaying_art_page_regular.xml` instead.
  It must be reconstructed from the APK/ARSC during the Gradle port rather than
  guessed or dropped.

### File-backed exceptions that affect the port

| Finding | Count / detail | Consequence |
|---|---:|---|
| Nine-patch PNGs without `.9.png` suffix | 177 | AAPT may treat them as plain PNGs and lose stretch metadata. Restore names from ARSC/APK. |
| `values*` XML files | 404 | These define values, not same-named files; do not flag them as missing file resources. |
| Renamed synthetic AVD drawables | 6 (`0x7f080000`–`0x7f080005`) | The compiled table names them `$avd_hide_password__0`…`$avd_show_password__2`; decoded `public.xml`/filenames use `res_0x7f080000_avd_hide_password__0`-style names. Keep the ID mapping and references together. |
| Raw `licenses` | Decoded as `resources/res/raw/licenses.html` | Map back to resource name `licenses` or intentionally rename during the port. |
| `public.xml` | Generated public metadata | Use as evidence; do not blindly compile it as an ordinary app values file. Let AGP regenerate `R`. |

The compiled and decoded public ID sets match exactly. Six resource names do
not: the compiled table uses `$avd_*` names for the generated AVD components,
while the decoded tree uses sanitized `res_0x..._avd_*` names. The JSON report
lists all six ID/name mappings; they must be preserved intentionally during the
resource port.

The generated app `R.java` has 8,382 integer-field occurrences (8,295 unique
field names across nested classes). Dotted style names in `public.xml` become
underscore Java identifiers, so a naive field-name comparison falsely reports
758 missing styles. There are 41 `R.java` files in total.

## 6. Decompiler quality and compile risk

### JADX marker census

| Marker | Occurrences | Files |
|---|---:|---:|
| Any JADX marker | — | 2,989 |
| `JADX INFO` | 8,128 | 2,803 |
| `JADX WARN` | 1,766 | 561 |
| `JADX ERROR` | 14 | 4 |
| `Method not decompiled` | 330 | 230 |
| Collision rename warnings | 417 | 231 |
| `renamed from:` aliases | 2,541 | 1,670 |
| Multi-variable inference failures | 161 | 108 |
| Switch-order warnings | 34 | 28 |
| Code restructure failures | 456 | 105 |
| Removed duplicated regions | 458 | 147 |
| Inconsistent-code notices | 327 | 227 |
| Moved `super` calls | 30 | 4 |
| Illegal instructions before constructor call | 23 | 19 |

The four JADX ERROR files are:

- `sources/com/fasterxml/jackson/core/json/ReaderBasedJsonParser.java`
- `sources/com/google/android/music/config/sync/ConfigSyncHelper.java`
- `sources/com/google/android/music/store/DownloadQueueContentProviderHelper.java`
- `sources/org/codehaus/jackson/impl/ReaderBasedParser.java`

### Syntax validation

- `javalang` rejects 15 files.
- tree-sitter reports 20 files with 78 error or missing nodes.
- These are review targets, not proof that all other files are compilable. The
  full file lists and locations are in the JSON report.

Common patterns include literal `??` tokens, malformed method signatures,
incorrectly reconstructed try/switch blocks, invalid interface static methods,
and moved constructor/super instructions. `MediaStoreImporter.java` is both a
syntax-risk file and a core local-import blocker.

### Critical stubs for the working-app scope

The JSON contains all 330 stub method descriptors. The following are on or near
the selected local-playback path and must be repaired or isolated before the
acceptance flow can pass:

| File | Stubbed method / area | Impact |
|---|---|---|
| `store/MediaStoreImporter.java` | `importAudioFiles(Cursor)` | Local audio is not inserted into the music store. |
| `store/MediaStoreImporter.java` | `removeDeletedAudioFiles()` | Deletion reconciliation path throws. |
| `store/MediaStoreImporter.java` | `setLocalMusicAlbumArtistBasedOnRemoteDup(Context)` | Post-import metadata repair throws. |
| `store/Store.java` | `tryToInsertOrUpdateExternalSongs(...)` | External/local song persistence path throws. |
| `store/Store.java` | `getAutoPlayIsAllLocal(long)` | Local autoplay decision can throw. |
| `playback2/MediaSessionCallback.java` | `lambda$playSongListOrMixDescriptor$0...` | Media-session/voice/search playback path throws. |
| `playback2/MusicPlaybackService.java` | `AnonymousClass11.onReceive(...)` | Legacy `com.android.music.musicservicecommand` receiver throws. |

The last two are not required by a direct `PlaybackClient` command, but they are
user-visible control paths and must not be forgotten.

## 7. Dependencies and runtime assets

### External type census

| External object category | Types |
|---|---:|
| Android framework | 782 |
| Java SE | 384 |
| Android-bundled `org.*` (HTTP/XML/JSON) | 113 |
| `javax.*` | 34 |
| Runtime/internal (`dalvik`, `sun`, `libcore`) | 14 |
| App/vendor exceptions | 2 |
| **Total** | **1,329** |

The two app/vendor exceptions are optional Flogger backends:
`GooglePlatform` and `DefaultPlatform`. `PlatformProvider` tries the bundled
`AndroidPlatform` first, so this is a fallback risk rather than evidence that
the app cannot start.

Embedded/vendor code includes AndroidX/support, WorkManager, MediaRouter,
protobuf, Jackson, OkHttp/Okio, Volley, Firebase, Google/GMS-related code,
AutoValue-generated classes, and obfuscated/repackaged code. These must be
replaced with pinned Maven dependencies where possible or retained as local
modules with provenance; they should not be silently excluded to get a green
compile.

### Import audit

There are 4,968 unique imports. Comparing exact imports against DEX definitions
produces 150 apparent misses:

| Category | Count | Interpretation |
|---|---:|---|
| JADX-renamed `C$AutoValue_*` classes | 45 | Source aliases exist; DEX names differ. |
| Legacy `org.apache.http` | 95 | Android bundled/optional legacy HTTP API. |
| Android-bundled `org.json` | 4 | Platform-provided. |
| `dalvik.*` runtime | 4 | Platform/runtime-provided. |
| Optional Flogger backends | 2 | Genuinely absent; fallback selection exists. |

The manifest requests `org.apache.http.legacy` as an optional uses-library. API
29 compatibility and any later desugaring/storage changes need explicit
validation.

### Assets, service loaders, and native code

Runtime-relevant files include:

- `resources/assets/MusicClients.xml`
- `resources/assets/config.xml`
- DIAL certificate files under `resources/assets/dial/certs/`
- `resources/res/raw/gtm_default_container_v1`
- `resources/res/raw/licenses.html` (resource name `licenses`)
- Jackson and protobuf service-loader declarations under
  `resources/META-INF/services/`
- `resources/com/google/api/client/googleapis/google.jks`, a bundled public
  trust store, not the app signing key

No native `.so` libraries are present. Reflection is used for parcelables,
media lists, media-session activity loading, storage probes, and hidden/platform
APIs; those paths need runtime tests on the chosen emulator API.

### Security markers

The reproducible pattern scan found Google API-key-like strings in four source
files (`Flags.java`, `MusicUrl.java`, `VideoPlayerActivity.java`, and
`YouTubeUtils.java`) and no PEM private-key or AWS access-key markers. A broader
manual review also flagged credential-like material in DIAL utilities and
manifest metadata. These are historical production values: do not reuse them,
do not publish them as project credentials, and replace/remove them before
release. The original signing certificate and public trust store are not
private keys.

## 8. Local playback path and immediate blockers

The selected acceptance flow uses the real local path:

```text
PlaybackClient.playSongList(...)
  -> PlaybackMessengerServiceHelper / Messenger
  -> playback2.MusicPlaybackService
  -> queued intent processing after ReloadStateTask
  -> PlaySongListTask
  -> PlaybackManager
  -> PlayerControllerFactory
  -> MediaPlayerController or ExoPlayerController
```

`AllOnDeviceSongsList` adds the
`PARAM_FILTER_USER_AND_EXTERNAL_LOCAL_KEPT_AND_CACHED` filter. Player type 0
selects `MediaPlayerController`; type 1 selects `ExoPlayerController`.

Local discovery depends on `MediaStoreImportHelperPlugin`, which schedules a
differential import five seconds after application creation in the main
process. `MediaStoreImportHelper.importMediaStore()` skips the import on API 23+
when read-storage permission is absent.

**Critical permission defect:** the manifest declares `WRITE_EXTERNAL_STORAGE`
but not `READ_EXTERNAL_STORAGE`. `PermissionUtils` requests both on API 23+, and
the import helper explicitly skips without read permission. Requesting an
undeclared runtime permission is not a valid fix. PHASE 02 must declare and
request the appropriate permission(s) for the chosen API/storage strategy before
the API 29 acceptance test can pass.

See [`local-playback-acceptance.md`](local-playback-acceptance.md) for the named
flow, fixture, assertions, and automation approach.

## 9. Risk register

| ID | Severity | Finding | Planned response |
|---|---|---|---|
| P00-R01 | Critical | `READ_EXTERNAL_STORAGE` is requested but undeclared; import is skipped without it. | Fix manifest/permission flow in PHASE 02; add a permission/import regression test. |
| P00-R02 | Critical | 330 decompiler stubs, including local import and playback-adjacent methods. | Repair the working-app subset first; isolate unsupported cloud paths. |
| P00-R03 | High | No Gradle project, wrapper, pinned JDK/SDK, or CI build. | Create the conventional project and pinned toolchain in PHASE 01. |
| P00-R04 | High | 15 parser failures, 20 tree-sitter failure files, and 4 JADX ERROR files. | Repair by root cause with focused tests; no blanket exclusions. |
| P00-R05 | High | Resource port must preserve 177 nine-patch files, public/library IDs, raw naming, and the `nowplaying_art_page` alias. | Reconstruct from ARSC/APK; validate with AAPT/AGP and resource tests. |
| P00-R06 | High | Generated `R`/AutoValue/protobuf/vendor classes overlap with AGP-generated code and future Maven dependencies. | Choose source-set/dependency boundaries explicitly; avoid duplicate classes. |
| P00-R07 | High | Startup, account, sync, ads, and cloud code may block offline local use. | Gate cloud-only paths and prove offline launch/playback. |
| P00-R08 | High | minSdk 16, targetSdk 28, compileSdk 29, legacy storage/HTTP, and newer embedded libraries may conflict. | Start from manifest values; adjust only with documented evidence and tests. |
| P00-R09 | Medium | Two legacy manifest services have no DEX definitions. | Decide whether to remove, replace, or document as inherited dead entries. |
| P00-R10 | Medium | 29 exported entries lack explicit component permissions. | Review the exported surface before release; add narrowly scoped protections where needed. |
| P00-R11 | Medium | Optional Flogger backends are absent. | Verify `AndroidPlatform` selection; add a startup test. |
| P00-R12 | Medium | Historical API-key/credential-like strings are embedded. | Remove/replace before release; never reuse as credentials. |
| P00-R13 | Medium | Duplicate `<original-package>` metadata may upset AGP. | Normalize during the manifest port with a documented diff. |
| P00-R14 | Low | Naive class/resource audits produce false positives. | Use the checked-in alias-aware scripts and ARSC data as the baseline. |

## 10. Planned build path

1. **PHASE 01:** create a single-module Android project using source sets that
   reference the existing trees without duplicating them. Pin Gradle, AGP, JDK,
   SDK, and build-tools. Start from compileSdk 29/minSdk 16/targetSdk 28 and record
   any evidenced change.
2. Reconstruct dependencies from imports, embedded packages, service loaders,
   and the APK. Prefer supported Maven artifacts; use local modules only with
   provenance and licenses.
3. Let AGP generate `R`/`BuildConfig`. Treat decoded `R.java` and `public.xml` as
   evidence, not unquestioned source. Reconstruct resource names/qualifiers from
   ARSC where decoding lost information.
4. **PHASE 02:** fix startup, permission/import, syntax, and core stub blockers;
   add unit and manifest/resource tests; gate cloud-only behavior.
5. **PHASE 03:** run the named emulator acceptance flow, lint, unit tests, clean
   build, and CI artifact checks. Do not claim remote Play Music features work
   unless they are actually verified.

## 11. Verification

From the repository root:

```bash
python3 -m pip install --target /tmp/playphoenix-phase00 -r scripts/requirements-phase00.txt
PYTHONPATH=/tmp/playphoenix-phase00 python3 scripts/phase00_inventory.py \
  --check docs/phase-00-inventory.json
```

The checked-in report was generated with the pinned versions recorded in its
`analysis_tools` section. The script is read-only with respect to the original
snapshot and exits non-zero if the report differs.
