# 04 — Resource and Manifest Consistency Audit

**Inputs:** `resources/AndroidManifest.xml`, `resources/res/**` (305 directories), APK binary
`AndroidManifest.xml` and `resources.arsc`, DEX class hierarchy.  
**Method:** `tools/baseline/audit_snapshot.py` (lxml parsing, reference-graph closure, AAPT2 string/format
rules, default-configuration analysis, DEX superclass verification).  
**Companion JSON:** [`generated/snapshot-audit.json`](generated/snapshot-audit.json) → `resources` section.

---

## 1. Resource inventory

### 1.1 Directory and qualifier layout
- **305 `res/` subdirectories**: `values*` **210** (108 distinct locale/region qualifiers), `drawable*` **52**,
  `layout*` **21**, `mipmap*` **6**, `color*` **4**, `animator*` **3**, `xml*` **3**, `anim*` **2**,
  `interpolator*` **2**, `menu` **1**, `raw` **1**.
- **1,694 XML files** across `resources/` (1,693 under `res/` + `AndroidManifest.xml`): **0 malformed XML files**.
- **0** invalid file-based resource names (`^[a-z0-9_]+$`), **0** case-insensitive filename collisions,
  **0** duplicate resource definitions within the same `values*.xml` file.
- The 28 camelCase *value* names (`abc_config_actionMenuItemAllCaps`, `atMostApi18`, `NNNtrackstolibrary`,
  `subsCancellationReasons`, etc.) are **legal AAPT2 value symbols** (the `[a-z0-9_]` lowercase rule applies
  to file-based resources, not `<item>`/`<string>`/`<bool>` names; confirmed against AAPT2 `ResourceUtils`).

### 1.2 Defined resource counts (before `@+id` expansion)

| Type | Names | Type | Names |
|---|---:|---|---:|
| `string` | 1,127 | `style` | 956 |
| `attr` | 925 | `drawable` | 947 |
| `dimen` | 1,131 | `color` | 559 |
| `layout` | 392 | `integer` | 56 |
| `anim` | 52 | `plurals` | 15 |
| `bool` | 14 | `animator` | 13 |
| `interpolator` | 13 | `xml` | 10 |
| `mipmap` | 4 | `array` (+ `string-array`/`integer-array`) | 3 |
| `menu` | 2 | `raw` | 2 |

Plus **685** `@+id/...` declarations (layouts, menus, `ids.xml`) and `<declare-styleable>` entries.

### 1.3 `public.xml` / `resources.arsc` / `R.java` ID consistency
- `res/values/public.xml` pins **7,203** IDs copied from APK `resources.arsc` by JADX.
- All **6,445** shared `(type, name)` entries between `public.xml` and `com.google.android.music.R.java`
  have **identical integer IDs** (0 mismatches). Differences in key spelling are purely syntactic:
  `R.style` replaces dots with underscores (`Theme_AppCompat_...`), and `R.styleable` entries are not
  `<public>` resources.
- **Action for Phase 01:** **exclude `res/values/public.xml`** from staged build resources. AAPT2 forbids
  re-claiming already-assigned IDs or gaps when merging with new/changed resources, and AGP generates
  `R` constants fresh. Safe because **0 Java files outside `R.java` hardcode `0x7f......` IDs** (verified).

---

## 2. Resource reference closure and default-configuration audit

- **16,376+ app resource references** checked across layouts, drawables, menus, styles, style parents,
  style `<item name="...">` attributes, `@+id` declarations, `?attr` references, and manifest attributes.
- **Missing app resources:** **0**. The only unresolved token in the entire XML graph is the single
  JADX-unresolved **framework** attribute `?0x1000001` in `res/values/attrs.xml:1030` (see §3.3).
- **Manifest resource references:** **81** `@type/name` attributes; **all 81** exist and **all 81** have a
  default-compatible configuration.
- **Resources without an unqualified default:** **18** total, all standard upstream AppCompat/Material
  version-qualified assets (`animator-v21/design_appbar_state_list_animator`, `color-v23/abc_color_highlight_material`,
  14 `drawable-v21` items incl. `avd_*` vector-drawable frames, 2 `drawable-v23` items). None are referenced
  unguarded on API < 21 by app code; **0 app-authored resources** lack a default configuration.
- Density-only drawables (`drawable-hdpi`, `-xhdpi`, etc.) count as valid defaults on Android (Android
  scales any density bucket when `drawable/` is absent).

---

## 3. AAPT2 build blockers found in resources

Although structurally complete, **4 concrete issues will fail `aapt2 compile` / `aapt2 link`** if
`resources/res` is fed to AGP verbatim:

### 3.1 Unescaped apostrophes — **62 occurrences across 16 files (P0)**
JADX writes plain text from `resources.arsc` into `<string>` / `<item>` without escaping `'`. In AAPT2,
an unescaped single quote outside `"..."` double-quotes is a **compile error** (*"unescaped apostrophe in string"*).
XML entity `&apos;` does **not** help: the XML parser decodes it to `'` before AAPT2's string scanner runs.

| File (`res/…`) | Count | Example |
|---|---:|---|
| `values/arrays.xml` | 4 | `subsCancellationReasons`: `I can't find music I like` |
| `values-ca/plurals.xml` | 11 | `S'ha afegit %d cançó…` |
| `values-fr-rCA/plurals.xml` | 5 | `Ajout de %d titre…` |
| `values-ca/arrays.xml`, `values-fr/plurals.xml` | 3 each | `No trobo la música que m'agrada` |
| `values-af/arrays.xml`, `values-fr/arrays.xml`, `values-it/arrays.xml` | 2 each | `Ek is deel van 'n gesinsintekening` |
| `values-be/arrays.xml` | 1 | `Я з'яўляюся…` |
| `values-en-rAU/arrays.xml`, `values-en-rGB/arrays.xml`, `values-en-rIN/arrays.xml`, `values-ml/arrays.xml`, `values-pa/arrays.xml`, `values-rm/arrays.xml` | 4 each | English/other locale copies of `subsCancellationReasons` |

**Fix (Phase 01 staging):** deterministically escape `'` → `\'` (or wrap the whole string value in `"..."`,
preserving leading/trailing whitespace rules) for all 62 items, unless the owning library (Finsky/Play
subscription-cancellation UI) is removed. Full list in `generated/snapshot-audit.json`.

### 3.2 Invalid format specifiers in URI-template strings — **10 strings in `res/values/strings.xml` (P0)**
App-indexing / Firebase corpus URI templates contain `%$uri`, `%album_url`, `%track_url`, `%playlist`,
`%music_id/%song_id`, which AAPT2 parses as malformed `java.util.Formatter` specifiers:

- Line **94**: `albums_corpus_section_data` (`%$uri`)
- Line **95**: `albums_corpus_section_icon_uri` (`%$uri`)
- Line **117**: `artists_corpus_section_data` (`%$uri`)
- Line **118**: `artists_corpus_section_icon_uri` (`%$uri`)
- Line **741**: `playlists_corpus_section_data` (`%$uri`)
- Line **742**: `playlists_corpus_section_icon_uri` (`%$uri`)
- Line **743**: `playlists_corpus_section_text_1` (`%playlist`)
- Line **898**: `songs_corpus_section_data` (`content://…/track/%music_id/%song_id`)
- Line **1032**: `top_tracks_corpus_section_data` (`%track_url`)
- Line **1035**: `top_tracks_corpus_section_text_1` (`%track`)

Related templates that only slipped past the strict converter check because `%album_id` / `%artist_url`
start with a valid conversion letter (`%a`) still contain non-positional mixed placeholders and must be
treated identically (`top_albums_corpus_section_data`, `top_artists_corpus_section_data`,
`songs_corpus_section_icon_uri` line 899).  
**Fix (Phase 01 staging):** add `formatted="false"` to all corpus/URL-template strings (and the Danish
`values-da/strings.xml` `music_url_share_radio_station_email_subject` containing `%sRADIO_STATION_SEED`).

### 3.3 Unresolved attribute ID — `res/values/attrs.xml:1030` (P0)
```xml
<attr name="itemMaxLines" format="integer">
    <item name="?0x1000001" value="1" />
</attr>
```
- `0x01000001` has package ID `0x01` (**Android framework**), not an app `attr`. JADX failed to map the
  resource ID inside `<declare-styleable>` / `<attr>` flag-enum rendering and emitted `?0x1000001` as an
  `<item>` child inside an `integer` attribute, which is invalid AAPT2 syntax (and not referenced by `R.attr`).
- **Fix (Phase 01 staging):** drop the spurious `<item name="?0x1000001" value="1"/>` line (keep
  `<attr name="itemMaxLines" format="integer"/>`).

### 3.4 Locale format-string defect — `res/values-ms-rMY/strings.xml:20` (P1)
`<string name="play_percent_downloaded">%1$d% dimuat turun</string>` — bare trailing `%` after `%1$d`
(English default at `values/strings.xml:723` has `%1$d%% downloaded`). This string belongs to Finsky/Play
UI (`com.google.android.play`). **Fix:** `%%` (or remove if Play download UI is excluded).

### 3.5 Checked and confirmed **legal** (non-issues)
- `res/raw/gtm_default_container_v1` (extensionless raw file): verified against AOSP AAPT2
  `tools/aapt2/cmd/Compile.cpp:135–142` — when no `.` exists, `name = filename` and `extension = ""`;
  extensionless files in `res/raw/` are valid. **Do not rename it** (would change `R.raw` / GTM lookup).
- `res/values/public.xml`: valid XML, but must be excluded from AGP inputs for ID-reassignment reasons (§1.3).

---

## 4. Manifest audit (`resources/AndroidManifest.xml`, 593 lines, 474 elements)

### 4.1 Application, processes, and launcher

| Attribute / component | Value | Assessment |
|---|---|---|
| `<application android:name>` | `com.google.android.music.ui.PhoneMusicApplication` | Present in DEX (`classes.dex`); chain: `PhoneMusicApplication` → `MusicApplication` → `LifecycleLoggedMultiDexApplication` → `MultiDexApplication` → `Application`. Valid. |
| Application `android:process` | `:main` | Default process for application, all 26 services, all 32 receivers, 5/6 providers, 4 activities |
| UI process | `:ui` | 55 activities, 5 activity-aliases, 1 provider (`UiProcessTypeInitializerContentProvider`, `initOrder=98`) |
| Main init provider | `MainProcessTypeInitializerContentProvider` (`:main`, `initOrder=99`) | Must run before `Application.onCreate()` in `:main` |
| `taskAffinity` | `com.google.android.music.task` | Intentional (some activities override) |
| `usesCleartextTraffic` | `true` | Required by legacy HTTP/DIAL/cloud URLs at target 28 |
| `backupAgent` | `com.google.android.music.preferences.MusicPreferencesBackupAgent` | Valid (`BackupAgentHelper` subclass in DEX); `allowBackup="true"` |
| `<uses-library>` | `org.apache.http.legacy` (`required="false"`) | Must match `useLibrary 'org.apache.http.legacy'` in Gradle |
| Launcher entry | **`<activity-alias android:name="com.android.music.activitymanagement.TopLevelActivity" ... android:targetActivity="com.google.android.music.ui.HomeActivity">`** (`MAIN` / `LAUNCHER`, `exported="true"`, `:ui`) | Valid; launcher tests must resolve the **alias**, not assume `HomeActivity` has the `MAIN` filter directly. `HomeActivity.newHomeActivityIntent()` hardcodes the alias class name. |
| Activity-aliases | 6 total | All 6 `targetActivity` references exist and subclass `Activity` |

**Total declared components: 129** — **59 activities**, **6 activity-aliases**, **32 receivers**,
**26 services**, **6 providers**. **0 duplicate component names**; **0 duplicate provider authorities**.

### 4.2 Manifest defects and required Phase 01/02 repairs

#### M-1 — **P0: `READ_EXTERNAL_STORAGE` is NOT declared**
- Manifest declares `android.permission.WRITE_EXTERNAL_STORAGE` (line 14) **only**.
- `PermissionUtils.DEFAULT_REQUESTED_PERMISSIONS` (`PermissionUtils.java:12`) requests **both**
  `READ_EXTERNAL_STORAGE` and `WRITE_EXTERNAL_STORAGE`, and
  `PermissionUtils.checkReadStoragePermission()` gates `MediaStoreImportHelper.requestDifferentialImport()`.
- On Android 6.0+ (API 23+), `Activity.requestPermissions()` **immediately denies without showing a dialog**
  any permission not declared in `AndroidManifest.xml`. Result: local `MediaStore` audio cannot be read or
  imported on any API 23+ device/emulator.
- **Fix:** add `<uses-permission android:name="android.permission.READ_EXTERNAL_STORAGE"/>` in the staged manifest.

#### M-2 — **P0/P1: Two manifest components do not exist in DEX or `sources/`**
All other 127 components + application + backupAgent were verified against the DEX superclass hierarchy
(including `$` inner receivers like `ConstraintProxy$NetworkStateProxy`). Exactly **2** classes are absent:

| Manifest line | Component | Status | Fix |
|---:|---|---|---|
| **358** | `<service android:name="com.google.android.music.playback.MusicPlaybackService" android:exported="false" android:process=":main"/>` | Legacy v1 playback service — removed by ProGuard because `playback2.MusicPlaybackService` replaced it. **0 Java references.** | Remove the dead `<service>` entry from staged manifest |
| **417** | `<service android:name="com.google.android.music.sync.google.gcm.DeviceGroupNotificationIntentService" android:exported="false"/>` | Stripped GCM downstream service. **0 Java references.** | Remove the dead `<service>` entry from staged manifest |

#### M-3 — **P1: Duplicate `<original-package android:name="com.android.music"/>`**
Declared twice at top level (**lines 4 and 33**). Historically used for package rename from stock AOSP Music.
Manifest merger/AAPT2 rejects or warns on duplicate singleton top-level tags. **Fix:** keep at most one
(or remove both if no legacy `com.android.music` package-rename upgrade path is needed).

#### M-4 — **P1: `BIND_JOB_SERVICE` misdeclared as `<uses-permission>` (line 33)**
`android.permission.BIND_JOB_SERVICE` is a **signature** permission that a `JobService` *requires of its
caller* via `android:permission`, not a permission an app requests. Lines 348 and 554 already set
`android:permission="android.permission.BIND_JOB_SERVICE"` correctly on the two job services.
**Fix:** delete `<uses-permission android:name="android.permission.BIND_JOB_SERVICE"/>`.

#### M-5 — **`android:exported` completeness (Android 12 / targetSdk 31 readiness)**
- **6 components have `<intent-filter>` but no explicit `android:exported`:**

| Component | Type | Enabled | Intent actions | Current implicit value (target 28) | Recommended explicit value |
|---|---|---|---|---|---|
| `com.google.android.music.MusicPicker.GetContent` | activity-alias | `@bool/atMostApi18` | `android.intent.action.GET_CONTENT` | `true` | `true` (music picker contract) |
| `com.google.android.music.ui.search.ClusteredSearchActivity` | activity | default | `android.intent.action.SEARCH` | `true` | `true` (system search intent) |
| `com.google.android.music.ui.MusicUrlHandlerActivity` | activity | default | `VIEW` (`play.google.com/music/...`, `music.google.com`, etc.) | `true` | `true` (deep links) |
| `com.google.android.music.ui.navigation.AppNavigationTrampolineActivity` | activity | default | `VIEW` | `true` | `true` |
| `com.google.android.music.wear.MusicWearableListenerService` | service | `@bool/enableWearDataTransfer` | `com.google.android.gms.wearable.DATA_CHANGED` | `true` | `true` + `com.google.android.gms.permission.BIND_LISTENER` check |
| `com.google.android.wearable.datatransfer.DataSyncEventReceiver` | receiver | `@bool/enableWearDataTransfer` | `android.intent.action.BATTERY_LOW` | `true` | `true` (system protected broadcast) or `false` if only explicit |

- Note: `androidx.work.impl.background.systemjob.SystemJobService` (line 554) has `exported="true"` guarded
  by `android:permission="android.permission.BIND_JOB_SERVICE"` (upstream WorkManager 2.0 manifest).
- At `targetSdk 28` these 6 do **not** block installation, but AGP/lint requires explicit `android:exported`
  whenever `targetSdk` is raised to 31+. Setting them explicitly in Phase 01 is low-cost future-proofing.
- Also check `BOOT_COMPLETED` / package-replaced receivers on API 26+: all 32 receivers are `exported`
  explicitly or have no filters; `MusicPlaybackService` (`playback2`) is `exported="false"` — external
  media-button control flows through `MediaSessionCompat` / `MediaButtonIntentReceiver`, which is fine.

### 4.3 Permissions inventory (26 `<uses-permission>` entries)

| Category | Permissions | Local playback relevance |
|---|---|---|
| **Storage (critical)** | `WRITE_EXTERNAL_STORAGE` (declared); **`READ_EXTERNAL_STORAGE` (MISSING — M-1)** | Required to query/play `MediaStore` audio on API 16–32 |
| **Foreground / power** | `FOREGROUND_SERVICE` (API 28+, normal — granted at install), `WAKE_LOCK`, `RECEIVE_BOOT_COMPLETED` | Required for `playback2.MusicPlaybackService` (`mAsyncWakeLock` + `startForeground`) |
| **Network** | `INTERNET`, `ACCESS_NETWORK_STATE`, `ACCESS_WIFI_STATE` | Normal permissions; used by network monitors even offline |
| **Accounts / sync** | `GET_ACCOUNTS`, `MANAGE_ACCOUNTS`, `USE_CREDENTIALS`, `AUTHENTICATE_ACCOUNTS`, `READ/WRITE_SYNC_SETTINGS`, `READ_SYNC_STATS`, `SUBSCRIBED_FEEDS_READ/WRITE` | `GET_ACCOUNTS` / `USE_CREDENTIALS` are runtime-dangerous on API 23–28; local flow must work with no account |
| **GSF / GCM** | `com.google.android.providers.gsf.permission.READ_GSERVICES` (normal), `com.google.android.c2dm.permission.RECEIVE`, `com.google.android.music.permission.C2D_MESSAGE` (signature, custom `<permission>`) | Safe without GSF/GMS (`Gservices` falls back to defaults) |
| **Special / vendor / legacy** | `WRITE_SETTINGS`, `SYSTEM_ALERT_WINDOW` (special app-ops, not granted by default), `BLUETOOTH` (normal pre-31), `ACTIVITY_RECOGNITION` (GMS awareness), `GET_PACKAGE_SIZE` (Primes, deprecated), `com.samsung...WRITE_USE_APP_FEATURE_SURVEY` | Unused on core local-playback path |
| **Misdeclared** | `BIND_JOB_SERVICE` (M-4) | Remove |

### 4.4 Metadata and embedded identifiers
- `com.google.android.gms.version` = `@integer/google_play_services_version` (`10298000`).
- `com.google.android.backup.api_key` = Google production backup key (invalid for debug signature; harmless
  offline, should be removed or left non-functional rather than treated as a credential).
- `@xml/` references (`searchable`, `syncadapter`, `music_widget_info`, `widget_ifl_info`, `shortcuts`,
  `wearable_app_desc`, `automotive_app_desc`) are **all present** in `res/xml/`. There is **no** account
  authenticator service / `@xml/authenticator` (the app uses `AccountManager` directly).
- **Exported data surfaces (pre-existing Google design; do not silently widen further):**
  - `MusicContentProvider` (`com.google.android.music.MusicContent`, `initOrder=1`) and
    `MusicPublicContentProvider` (`...PublicContent`, `initOrder=2`) are `exported="true"` with **no
    provider-level read/write permission**; `MusicContentProvider` restricts only 3 `/search_suggest*`
    prefixes via `<path-permission android:readPermission="android.permission.GLOBAL_SEARCH"/>`.
  - `SyncAdapterService` (`exported="true"`, `@xml/syncadapter`) relies on `ISyncAdapter.Stub`'s internal
    `BIND_SYNC_ADAPTER` caller check; `GcmReceiver` is guarded by `com.google.android.c2dm.permission.SEND`.
- **Process/lifecycle providers in the original APK manifest (6 total):**
  `MainProcessTypeInitializerContentProvider` (`:main`, `initOrder=99`),
  `UiProcessTypeInitializerContentProvider` (`:ui`, `initOrder=98`),
  `ConfigContentProvider` (`:main`, `initOrder=3`), `MusicPublicContentProvider` (`initOrder=2`),
  `MusicContentProvider` (`initOrder=1`), and `android.arch.lifecycle.ProcessLifecycleOwnerInitializer`
  (`multiprocess="true"`).
  `WorkManagerInitializer` is **absent** from the original APK manifest (Google used on-demand init via
  `MusicApplication implements androidx.work.Configuration.Provider`). If Phase 01 pulls a Maven
  `work-runtime` AAR whose manifest re-introduces `androidx.work.impl.WorkManagerInitializer`, the staged
  manifest must remove it (`tools:node="remove"`) so `Configuration.Provider` on-demand init stays in effect.

---

## 5. Resource & manifest audit verdict

- **Structurally complete:** all XML parses; every app resource reference resolves (except 1 JADX artifact
  token); all 81 manifest resource references have defaults; 127/129 components + application + backupAgent
  match real DEX classes with valid superclasses.
- **Not yet buildable verbatim:** 62 unescaped apostrophes, 10 invalid `%` URI-template formats, 1 invalid
  `<item name="?0x1000001">`, 1 ms-rMY trailing `%`, `public.xml` ID pinning, missing `READ_EXTERNAL_STORAGE`,
  2 stripped `<service>` declarations, duplicate `<original-package>`, and misplaced `BIND_JOB_SERVICE`.
  Every fix is small, deterministic, and scriptable during Phase 01 staging.
