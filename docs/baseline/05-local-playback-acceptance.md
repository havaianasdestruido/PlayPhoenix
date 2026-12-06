# 05 — Local-Playback Acceptance Flow and Test Approach (`LP-01`)

**Agreed Phase 00 acceptance definition** (to be implemented in Phase 03; **no test/build code added in Phase 00**).  
**Named flow:** **`LP-01` — Offline Cold Launch → Local Songs Browse → Real-Service Play → Pause/Stop**.

---

## 1. Goal and scope boundary

Prove that an APK built reproducibly from source by Gradle on GitHub Actions:
1. Installs and **cold-launches in airplane/offline mode without crashing** on a clean emulator with **no Google account** and no Google Play Store sign-in.
2. Discovers a **synthetic, copyright-free local audio file** placed in Android's shared media library (`MediaStore`) through the app's own **`MediaStoreImporter` → `Store` → `MusicContentProvider`** path.
3. Displays the track in **My Library → Songs** (`HomeActivity` → `MyLibraryFragment` → `AllTracksFragment`).
4. Plays it when tapped via the **real cross-process playback stack** (`PlaybackClient` in `:ui` → bound `Messenger` → `playback2.MusicPlaybackService` in `:main` → `PlaybackManager` → `MediaPlayerController` / `MediaPlayer`), verified by playback state **and advancing play position**.
5. Pauses and stops cleanly via the real transport controls / service commands, leaving no uncaught exception, ANR, or leaked foreground state.

**Explicitly out of scope (per `PLAN.md`):** Google sign-in / account sync, Nautilus/Woodstock subscriptions,
cloud streaming/downloading, Cast / DIAL / Sonos remote playback, in-app billing / ads, YouTube video,
Android Auto / Wear, and commercial/copyrighted audio fixtures.

---

## 2. Traced real startup and playback call graph (from snapshot source)

### 2.1 Cold launch (`:main` and `:ui` processes)

```
Launcher MAIN/LAUNCHER intent
  └─ <activity-alias> com.android.music.activitymanagement.TopLevelActivity   [exported=true, :ui]
       └─ targetActivity: com.google.android.music.ui.HomeActivity            [:ui]

Process creation (EACH process runs ContentProviders BEFORE Application.onCreate):
  :main:
    MainProcessTypeInitializerContentProvider (initOrder=99) -> MusicApplication.setProcessType(MAIN)
    ConfigContentProvider (initOrder=3) -> MusicPublicContentProvider (initOrder=2)
    -> MusicContentProvider (initOrder=1, Store.getInstance / SQLite open)
    -> PhoneMusicApplication.onCreate()
         ├─ BuildCompat.isAtLeastP(): only calls WebView.setDataDirectorySuffix("_ui") when isUIProcess()
         └─ MusicApplication.onCreate()
              ├─ ApplicationSetup.init(this); injectDependencies()
              ├─ registerPlugins() [31 base + 6 phone plugins] -> mApplicationLifecyclePluginRegistry.onCreate()
              │    └─ MediaStoreImportHelperPlugin: registers Receiver + posts requestImport(false) after 5 s
              └─ SharedStrings.init; FlavorsHelper.appInit; TaskLogger.initialize
  :ui:
    UiProcessTypeInitializerContentProvider (initOrder=98) -> setProcessType(UI)
    -> PhoneMusicApplication.onCreate() -> WebView.setDataDirectorySuffix("_ui") on API 28+ -> super.onCreate()
```

### 2.2 Home screen gating and local-library load

```
HomeActivity.onCreate() [HomeActivity.java:258]
  ├─ setTheme(R.style.MusicActivityTheme); BaseActivity.onCreate()
  ├─ TutorialUtils.launchTutorialOnStartupIfNeeded(this, prefs)          [line 264]
  │    └─ skipped when prefs.wasTutorialViewed() ("TutorialViewed2" == true)
  ├─ PermissionUtils.showPermissionsRequestIfNeeded(this)                [line 268, requestCode=1]
  │    └─ requests READ_EXTERNAL_STORAGE + WRITE_EXTERNAL_STORAGE (M-1: READ must be added to manifest!)
  │       onRequestPermissionsResult(1) -> if read granted: MediaStoreImportHelper.requestDifferentialImport()
  └─ mTargetScreen = Screen.fromTag(extras.getString("music:home:screen"), lastVisitedScreen)
       (test passes "music:home:screen" = "library", "myLibraryTab" = index of Songs)

HomeActivity.onStart() -> updateUIStateIfNeeded(prefs.getNautilusStatus()) [line 294]
  └─ updateUIStateIfNeeded only auto-opens screen immediately when GOT_NAUTILUS;
     otherwise registerMusicEventListeners() runs from onResume():
HomeActivity.onResume() -> registerMusicEventListeners() -> updateHasAudioState() [line 468]
  ├─ if mNautilusStatus == GOT_NAUTILUS || ConfigUtils.isWoodstockUser(): showSingleFragmentScreen(mTargetScreen)
  └─ else (offline free / no-account path):
       MusicUtils.runAsyncWithCallback:
         backgroundTask(): AudioContract.hasAudio(appContext)  -> MusicContentProvider.query(...) [STUB R-04!]
         taskCompleted():
           if hasAudio: showSingleFragmentScreen(mTargetScreen)
           else:        showSingleFragmentScreen(Screen.NO_CONTENT) [EmptyContentFragment]

MyLibraryFragment.setupFragments() [MyLibraryFragment.java:27]
  └─ tabs: Playlists(0), [Stations if streaming account], Artists, Albums, Songs (AllTracksFragment), Genres
     └─ AllTracksFragment -> AllSongsList(sortOrder) -> CursorLoader -> MusicContentProvider.query(...)
          └─ BaseTrackListView + MediaListCursorAdapter renders title/artist rows
```

> **Important offline gate detail:** if `:main` `MediaStoreImporter` has not finished importing the
> fixture before `updateHasAudioState()` checks `AudioContract.hasAudio()`, `HomeActivity` initially shows
> `Screen.NO_CONTENT`. The `ContentObserver` registered on `MusicContent.CONTENT_URI` fires when import
> commits, re-running `updateHasAudioState()` and swapping to `MY_LIBRARY` automatically. Tests must wait
> on the `MusicContent` observer / row appearance (polling with timeout), not a fixed sleep.

### 2.3 Local MediaStore import filter (fixture contract)

`MediaStoreImporter.getMediaStoreAudioCursor(...)` (`MediaStoreImporter.java:288–305`) queries
`MediaStore.Audio.Media.EXTERNAL_CONTENT_URI` with selection:

```sql
(is_music = 1 OR is_podcast = 1) AND title IS NOT NULL
-- plus on differential import:
AND (date_added >= ? OR date_modified >= ?)   -- seconds since epoch (mImportChangesSinceDate / 1000)
```

Imported rows are inserted by `Store.tryToInsertOrUpdateExternalSongs(...)` (stub — must be restored) with
`SourceAccount = 'MediaStore'` (`MusicFile.MEDIA_STORE_SOURCE_ACCOUNT_AS_STRING`).

### 2.4 Tap-to-play, pause, and stop across `:ui` → `:main`

```
AllTracksFragment.onListItemClick() -> BaseTrackListView.onItemClick() [BaseTrackListView.java:280]
  └─ PlaybackClient.getInstance(:ui).playSongList(mSongList, position - headerViewsCount) [PlaybackClient.java:477]
       └─ IntentFactory.getPlaySongListIntent(songList, pos, false, false)
            action = "com.google.android.music.playSongList", extra Parcelable "songlist", "position"
       └─ sendIntent() -> PlaybackMessengerServiceHelper.sendToMessengerService(Bundle["intent"])
            └─ context.bindService(Intent(:ui app, playback2.MusicPlaybackService.class), conn, BIND_AUTO_CREATE)
                 └─ Messenger.send(Message.what=1, data={"intent": playSongListIntent})

playback2.MusicPlaybackService (:main) [MusicPlaybackService.java]
  onCreate():
    ├─ injectDependencies() -> PlayerControllerFactory.newLocalPlayerController()
    │    └─ MusicPreferences.getPlayerType(): Feature.isPlaybackSelectionEnabled() ?
    │         pref("PlayerType", 0) : (ConfigUtils.isExoPlayerEnabled() [default false] ? 1 : 0)
    │       => default 0 -> MediaPlayerController(context, AudioFocusManager, SilentFeedbackHandler)
    ├─ registers AUDIO_BECOMING_NOISY, playstatechanged error, and mCommandReceiver [STUB R-04!]
    └─ submit(ReloadStateTask) -> drains mQueuedIntents (mShouldQueueIntents=false)
  onStartCommand(playSongListIntent):
    └─ executeAction("com.google.android.music.playSongList") [case 8, line 1130]
         └─ PlaybackManager.playSongList(songList, position, shuffle=false, clearQueue=false, playWhenReady=true)
              └─ PlayQueueFeeder / BasePlayQueue resolves local SongList -> MediaPlayerController.play(...)
                   ├─ url "content://..." -> mPlayer.setDataSource(mContext, Uri.parse(url))   [line 314]
                   ├─ local file path     -> FileInputStream(url).getFD() -> setDataSource(fd) [line 365]
                   └─ startForegroundService(id, notification) -> startForeground() [API 26+ handshake]
  State notifications -> BroadcastManager (:main) sends implicit broadcasts (FLAG_RECEIVER_REGISTERED_ONLY):
    ├─ com.android.music.metachanged      (track id, title, artist, duration, ListPosition)
    ├─ com.android.music.playstatechanged (playerState: 1=PREPARING, 2=READY, 3=PLAYING, 4=PAUSED, <=-1=error)
    └─ com.google.android.music.fullstateupdate / mediasessiontokenresponse
         └─ Parcelable "mediaSessionCompatToken" / "mediaSessionToken" (API 21+) -> MediaControllerCompat

PAUSE:
  PlaybackClient.pause() [action com.android.music.musicservicecommand.pause] OR MediaController.pause()
    -> executeAction case 2 / MediaSessionCallback.onPause() -> PlaybackManager.pause()
       -> mPlayerController.pause(); playerState = 4 (PAUSED)

STOP:
  MediaControllerCompat.getTransportControls().stop()
    -> MediaSessionCallback.onStop() [MediaSessionCallback.java:243]
    -> PlaybackManager.stop() [PlaybackManager.java:355] -> mPlayerController.reset()
  NOTE (R-12): PlaybackClient.stop() sends "com.android.music.musicservicecommand.stop",
  which currently has NO branch in executeAction() — Phase 02 must wire it to stop/reset + cleanup.
```

**What is deliberately NOT the real playback path:** `AudioPreviewActivity` instantiates
`AudioPreviewPlayer extends MediaPlayer` directly in `:ui` (store 30-second previews). `LP-01` never uses it.

---

## 3. Test fixture specification (copyright-free, deterministic)

### Audio fixture: `phase00-fixture-tone.mp3` (primary) + optional `phase00-fixture-tone.wav`
- **Content:** purely synthetic, programmatically generated audio (e.g. a **440 Hz + 660 Hz dual sine**
  with short fade-in/out and a quiet amplitude step every second so playback position/audio energy can be
  distinguished from silence). **No commercial or third-party recordings.**
- **Duration:** **12 seconds** (long enough to play ≥ 2 s, pause, resume, seek/stop without track-end race).
- **Format:** MP3 (44.1 kHz, mono, 64 kbps CBR, ID3v2.3 tags) — universally decoded by Android's platform
  `MediaPlayer` on all API 28/29 x86_64 emulator images (unlike AAC/Opus/Vorbis patent/codec variations).
  - Preferred: generate deterministically in CI via a pinned `ffmpeg` invocation (`lavfi` `sine=`/`aevalsrc`)
    from a script `tools/fixtures/generate_fixture.sh`, or generate PCM WAV in pure Python (`wave` +
    `math.sin`, zero external deps) and encode MP3 with pinned `ffmpeg` in CI.
  - Fallback if CI has no encoder: pure-Python 16-bit PCM WAV (`tools/fixtures/generate_fixture.py`),
    inserted into `MediaStore` with `MIME_TYPE = "audio/x-wav"` and `IS_MUSIC = 1`.
- **Metadata (ID3 / MediaStore):**
  - `TITLE`: `"Phase00 Acceptance Tone"`
  - `ARTIST` / `ALBUM_ARTIST`: `"PlayPhoenix Synthetic"`
  - `ALBUM`: `"Offline Baseline Fixtures"`
  - `TRACK`: `1`, `DURATION`: `12000`, `IS_MUSIC`: `1`, `IS_PODCAST`: `0`, `IS_RINGTONE`/`IS_NOTIFICATION`/`IS_ALARM`: `0`
- **Placement (targetSdk 28, API 28/29 emulator):**
  - Copy into `/sdcard/Music/Phase00/phase00-fixture-tone.mp3` (`Environment.getExternalStoragePublicDirectory(DIRECTORY_MUSIC)`).
  - Insert/refresh via `MediaScannerConnection.scanFile(...)` (or `MediaStore.Audio.Media` insert with
    `IS_MUSIC=1`, `TITLE`, `ARTIST`, `ALBUM`, `DATA`, `DATE_ADDED = nowSeconds`) and **wait** until
    `MediaStore.Audio.Media.EXTERNAL_CONTENT_URI` returns the row with `is_music=1`.
- **Fixture checksum:** generated artifact SHA-256 recorded in test log; generator script committed (binary
  fixture generated at test runtime/CI, not required in Git; if checked in later, keep < 200 KB).

---

## 4. Required screens, components, permissions, and test setup

| Element | Requirement | Notes / preconditions |
|---|---|---|
| **Emulator image** | **API 28 (primary)** and **API 29** `x86_64` (AOSP `default` or `google_apis`; Google Play image **not** required) | `targetSdk 28` avoids scoped-storage enforcement on API 29. Enable KVM in GH Actions (`reactivecircus/android-emulator-runner` or manual `emulator -no-window -no-audio` — **audio still routes through AudioFlinger/mediaplayer even with `-no-audio`**; `-no-audio` only disables host speaker I/O, not decoder/state clocks). |
| **Network** | Airplane mode ON (`svc wifi disable; svc data disable` + `settings put global airplane_mode_on 1`) **after** APK install | Proves zero network dependency for launch/browse/play |
| **Accounts** | Zero accounts in `AccountManager` | Exercises `getSyncAccount() == null` free/offline branch |
| **Permissions** | Manifest must declare `READ_EXTERNAL_STORAGE` + `WRITE_EXTERNAL_STORAGE`; test grants both via `GrantPermissionRule` or `UiAutomation.grantRuntimePermission` before launch | Also verifies `PermissionUtils.showPermissionsRequestIfNeeded` sees granted state |
| **First-run state** | Set `Factory.getMusicPreferences(targetContext).setTutorialViewed(true)` (writes `TutorialViewed2` through `MusicPreferencesDatasource` so both `:main` and `:ui` agree), set downloaded-only/offline-friendly state if needed, force-stop app | Alternatively pass a non-`MAIN` explicit intent in pure UI smoke tests, **but** `LP-01` should exercise the real launcher alias at least once after tutorial flag is set |
| **Launcher** | Resolve `com.android.music.activitymanagement.TopLevelActivity` alias with `MAIN` + extras `music:home:screen="library"` | `HomeActivity.onCreate` honors `music:home:screen` |
| **Processes** | Verify both `com.google.android.music:main` and `com.google.android.music:ui` are alive (`ActivityManager.getRunningAppProcesses()` / `ps`) | Catches single-process assumptions |
| **Service** | `com.google.android.music.playback2.MusicPlaybackService` started/bound in `:main` | Legacy `playback.MusicPlaybackService` entry removed per M-2 |

---

## 5. `LP-01` step-by-step procedure and pass/fail assertions

| Step | Action | Observable assertion (pass criteria) | Timeout |
|---|---|---|---|
| **0. Fixture seed** | Generate fixture; push to `/sdcard/Music/Phase00/`; trigger MediaScanner; wait for `MediaStore` row (`is_music=1`) | Exactly ≥ 1 `MediaStore` row with `TITLE="Phase00 Acceptance Tone"` | 15 s |
| **1. Pre-state** | Grant runtime permissions; set `TutorialViewed2=true`; enable airplane mode; `am force-stop com.google.android.music` | `checkSelfPermission(READ_EXTERNAL_STORAGE) == GRANTED`; network disconnected | 10 s |
| **2. Cold launch** | Register dynamic `BroadcastReceiver` (target context) for `fullstateupdate`, `playstatechanged`, `metachanged`; launch `TopLevelActivity` alias with `music:home:screen="library"` | Activity reaches `RESUMED`; no `FATAL EXCEPTION` / ANR in logcat; `:main` and `:ui` processes exist; **not** redirected to `TutorialLaunchActivity` | 30 s |
| **3. Import & browse** | Wait for `MediaStoreImporter` commit (`MusicContent` notify) and `AllTracksFragment` list to populate; select **Songs** tab if not selected | Track row `"Phase00 Acceptance Tone"` (artist `"PlayPhoenix Synthetic"`) visible in `ListView` / `RecyclerView`; `EmptyContentFragment` not shown after import | 45 s (import debounce is 5 s + scan) |
| **4. Real play** | Click the track row (Espresso `onData`/`onView` or UiAutomator click on text) | Within timeout, receive `metachanged` with fixture title AND `playstatechanged` / `fullstateupdate` with `playerState == 3 (PLAYING)` (no `playerState <= -1`, specifically not `-100 ERROR_NO_PERMISSIONS`); `playback2.MusicPlaybackService` running in `:main`; `MediaSessionCompat` state = `PlaybackStateCompat.STATE_PLAYING` | 20 s |
| **5. Position advances** | Sample `MediaControllerCompat` `playbackState.position` at `t0` and `t0 + 2000 ms` (build `MediaControllerCompat(targetContext, mediaSessionCompatToken)` from `fullstateupdate` extra) | `position(t0+2s) - position(t0) >= 1000 ms`; duration ≈ `12000 ± 1500 ms`; proves real decode clock, not just optimistic UI state | 10 s |
| **6. Pause** | `MediaControllerCompat.getTransportControls().pause()` (or mini-player pause button) | `playstatechanged` reaches `playerState == 4 (PAUSED)` / `PlaybackStateCompat.STATE_PAUSED`; position delta over next 1 s < 250 ms | 10 s |
| **7. Stop** | `MediaControllerCompat.getTransportControls().stop()` **and** verify `PlaybackClient.stop()` (after R-12 fix) | Player leaves `PLAYING`/`PAUSED` (`PlaybackManager.stop()` → `mPlayerController.reset()` → `IDLE`/`STOPPED`); foreground notification dismissed or service delayed-stop (`PlaybackHandler.sendDelayedStop`) completes without crash; no `IllegalStateException` from `MediaPlayer` on subsequent teardown | 15 s |
| **8. Offline & crash audit** | Dump logcat for test window; check `dumpsys activity processes` | 0 `FATAL EXCEPTION`, 0 `ANR in com.google.android.music`, 0 `UnsupportedOperationException: Method not decompiled` on the exercised path; airplane mode still on | 5 s |

### Negative / guard assertions (prevent false-positive passes)
- Fail immediately if any `playstatechanged` / `fullstateupdate` arrives with `playerState <= -1`
  (`ERROR`, `ERROR_NO_PERMISSIONS = -100`, `ERROR_AUDIO_LOAD_FAIL = -203`, `ERROR_DECODE_ERROR = -204`).
- Fail if playback state changes without `:main` `playback2.MusicPlaybackService` running (guards against
  accidentally testing `AudioPreviewActivity`).
- Fail if any network socket connection to Google endpoints is required to reach step 4 (airplane mode is on).

---

## 6. Test architecture across phases

### Phase 02 — Fast local unit tests (host JVM, `:app:testDebugUnitTest`)
Purpose: catch regressions in repaired methods without an emulator.
- **Pure JUnit 4** (move JUnit out of main sources): URI/action routing tests for
  `MusicPlaybackService.executeAction` (especially `.stop` after R-12), `PermissionUtils` selection logic,
  corpus `formatted="false"` template strings, `PlayerConstants` state mapping, staging-script golden checks.
- **Robolectric (optional, pinned SDK 28):** `Store` in-memory SQLite insert/query tests for
  `tryToInsertOrUpdateExternalSongs` using a fake `MediaStore` `MatrixCursor` (1 synthetic row) — verifies
  restored SQL logic quickly. Do **not** attempt to boot all 37 plugins in Robolectric; `LP-01` on a real
  emulator is the integration gate.
- **Staging idempotence test:** run staging script twice into temp dirs and assert byte-identical output,
  plus `audit_snapshot.py` passes (original `sources/`/`resources/`/`bin/` unchanged).

### Phase 03 — On-device instrumentation (`:app:connectedDebugAndroidTest`) on GitHub Actions
- **Runner:** `androidx.test.runner.AndroidJUnitRunner` (pinned `androidx.test:runner:1.2.0`–`1.4.0` compatible
  with `compileSdk 29` / Support-vs-AndroidX choice; if Path A Support 28 is chosen, `com.android.support.test:runner:1.0.2`
  + Espresso `3.0.2` avoids AndroidX test/app namespace clashes; if Path B AndroidX is chosen, use
  `androidx.test:runner:1.2.0` + `espresso-core:3.2.0`).
- **UI driver:** Espresso for in-app list/tabs + **UiAutomator** (`uiautomator:2.2.0`) for cross-process
  dialogs/system permission prompts if `GrantPermissionRule` is bypassed on older APIs.
- **Cross-process observation:** dynamically registered `BroadcastReceiver` in the instrumentation test
  (using `InstrumentationRegistry.getTargetContext()`) captures `fullstateupdate` / `playstatechanged` /
  `metachanged` (sent with `FLAG_RECEIVER_REGISTERED_ONLY`) and extracts `mediaSessionCompatToken` to drive
  and assert through `MediaControllerCompat`.
- **CI job structure (`.github/workflows/android.yml`, Phase 03):**
  1. `baseline-audit`: Python 3.11 + `pip install -r tools/baseline/requirements.txt` →
     `python tools/baseline/audit_snapshot.py` (proves original snapshot untouched).
  2. `assemble-debug`: JDK 17 + Android SDK 29 + Gradle wrapper → `./gradlew :app:assembleDebug :app:assembleDebugAndroidTest`
     with `--stacktrace`, upload `app-debug.apk` artifact.
  3. `lp01-acceptance`: Linux KVM enabled (`/dev/kvm`), boot API 28 (and matrix API 29) `x86_64` emulator
     with `-no-window -no-boot-anim -no-snapshot -gpu swiftshader_indirect`, generate synthetic fixture,
     run `./gradlew :app:connectedDebugAndroidTest -Pandroid.testInstrumentationRunnerArguments.class=com.google.android.music.acceptance.LocalPlaybackAcceptanceTest`,
     upload logcat + test XML + screen capture on failure.

### Timeouts & flakiness controls
- Use condition-based waits (CountDownLatch on broadcasts, Espresso `IdlingResource` / polling on
  `MusicContent` cursor count) rather than fixed `Thread.sleep` for import readiness.
- Allow generous emulator boot (5 min) and first SQLite/import pass (45 s).
- Always capture `adb logcat -d` filtered + full ring buffer on failure so any surviving
  `UnsupportedOperationException("Method not decompiled: ...")` names the exact remaining stub.

---

## 7. Phase 02 prerequisites exposed by `LP-01` (handoff checklist)

Before `LP-01` can pass, Phase 01/02 must resolve:
1. **Manifest:** add `READ_EXTERNAL_STORAGE` (M-1); remove dead `playback.MusicPlaybackService` (M-2) and
   `DeviceGroupNotificationIntentService`; dedupe `<original-package>` (M-3).
2. **Resources:** AAPT2 fixes in `04` §3 (apostrophes, `%` templates, `?0x1000001`, ms-rMY `%`), drop `public.xml`.
3. **Java compile:** fix `MediaStoreImporter.java:803` syntax error, `playback2/NotificationManager.java` and
   `MusicEventLogger.java` import collisions, `C$$AutoValue_MixDescriptor` reference, Guava `Sets` and
   protobuf `ByteString` replacements, non-SDK compile stubs, and support/AndroidX dependency boundary.
4. **Critical stubs:** restore `MusicContentProvider.query`, `MediaStoreImporter.importAudioFiles`,
   `Store.tryToInsertOrUpdateExternalSongs`, `MediaStoreImportHelper.*`, `Filters.getMusicFilterIndex`,
   `Feature.isTopChartsAndNewReleasesEnabled`, `MediaSessionCallback.lambda$playSongListOrMixDescriptor$0`,
   and `MusicPlaybackService.mCommandReceiver` from DEX / pinned JADX.
5. **Startup plugin safety:** ensure none of the 37 `Application.onCreate` plugins (31 in `MusicApplication` + 6 in `PhoneMusicApplication`) hit a remaining stub
   or crash without GMS/network/account (especially `PrimesPlugin`, `GcmPlugin`, `SyncPlugin`,
   `FirebaseIndexingFeaturePlugin`, `AwarenessRouterPlugin`, `NotificationChannelInitializationPlugin`).
6. **Stop wiring:** handle `com.android.music.musicservicecommand.stop` in `MusicPlaybackService.executeAction`
   so `PlaybackClient.stop()` actually resets/stops playback (R-12).
