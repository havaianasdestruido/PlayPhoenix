# Local-playback acceptance flow (agreed before build fixes)

This document fixes the **named end-to-end flow** the recovery is judged by.
PHASE 00 requires it before any build fixing starts so that later work has a
single, testable target instead of "make it compile".

The flow is deliberately the smallest path that goes through the app's *real*
code: the launcher, the application class, the content provider/store, the
playback service, the `android.media.MediaPlayer` controller and the playback
broadcast. It does not depend on Google sign-in, the cloud catalogue, casting,
billing or Play services.

## 1. The acceptance scenario

**Name:** `LOCAL-01 — browse on-device songs, play one, observe state, stop`.

1. A licensed test fixture is copied to the device's public media store
   (`/sdcard/Music/PlayPhoenix-fixture.mp3`, registered with `MediaStore` so the
   platform indexes it).
2. The app is installed and the launcher intent is fired
   (`com.android.music.activitymanagement.TopLevelActivity`, which aliases
   `com.google.android.music.ui.HomeActivity`) with no account and in airplane
   mode.
3. The home/library surface opens the **on-device songs** list.
4. One song from the fixture is selected and playback is requested.
5. Assertions:
   * the process has not crashed and `HomeActivity` is the resumed activity;
   * the playback service reports the prepared/playing state for the fixture's
     store id within 10 s (`MediaPlayerController.getState()` reports 3 for
     playing; the integer state machine is what the service exposes, not an
     enum);
   * `MediaPlayer.isPlaying()` is true and the position advances;
   * a `com.android.music.playstatechanged` broadcast is emitted with the
     fixture's track id (or the equivalent playback-state callback fires);
   * `pause`/`stop` reaches the service, `isPlaying()` becomes false and the
     player is released (no leaked `MediaPlayer`, service stoppable).
6. Teardown: the fixture is removed from `MediaStore`.

## 2. Screens, services, permissions and code on that path

| step | component (manifest) | code that must exist and work |
| --- | --- | --- |
| launch | `activity-alias com.android.music.activitymanagement.TopLevelActivity` → `activity com.google.android.music.ui.HomeActivity` | `HomeActivity.onCreate`, `BaseActivity`, tutorial gate `TutorialUtils.launchTutorialOnStartupIfNeeded` (must not block offline) |
| process | `application com.google.android.music.ui.PhoneMusicApplication` | `PhoneMusicApplication.onCreate` → `MusicApplication.onCreate`, plugin registry, `LifecycleLoggedMultiDexApplication` |
| permissions | `READ_EXTERNAL_STORAGE` / `WRITE_EXTERNAL_STORAGE` requested at runtime (`PermissionUtils.DEFAULT_REQUESTED_PERMISSIONS`) | `PermissionUtils.showPermissionsRequestIfNeeded` (must degrade, not crash, if denied) |
| library data | `provider com.google.android.music.store.MusicContentProvider` (`authority com.google.android.music.MusicContent`) and `provider com.google.android.music.api.MusicPublicContentProvider` | `MusicContentProvider.query` (**stubbed**), `Store`, `Filters`, `MainstageContentProviderHelper.queryRecent` (**stubbed**) |
| on-device list | `medialist.AllOnDeviceSongsList` / `AllSongsList` over `MusicContent` (`filter=user_and_external_local_kept_and_cached`) | local-only queries must not require a market account |
| import | `service com.google.android.music.store.MediaStoreImportService`, `MediaStoreImportHelper` | `MediaStoreImporter.importAudioFiles` / `removeDeletedAudioFiles` (**stubbed**) — needed to surface the fixture |
| playback service | `service com.google.android.music.playback2.MusicPlaybackService` (`:main`, not exported; class present in `classes2.dex` and `sources/…/playback2/`) | `MusicPlaybackService`, `MediaSessionCallback` (**one stub**), `PlaybackManager`, `PlayPositionManager` |
| player | — | `playback2.players.MediaPlayerController` + `MediaPlayerWrapper` (`android.media.MediaPlayer`), `AudioFocusManager` |
| state reporting | `receiver com.google.android.music.playback2.PendingIntentReceiver`, `receiver com.google.android.music.playback.MediaButtonIntentReceiver` | `playback2.BroadcastManager` (`com.android.music.playstatechanged`), `MusicPlaybackService` media session |
| browsing bridge (optional on this path) | `service com.google.android.music.browse.MediaBrowserService` (`android.media.browse.MediaBrowserService`) | `onGetRoot` requires the client to be whitelisted **and** Google-signed (`WhitelistManager.isWhitelistedForMediaBrowser`) → not usable by our own instrumentation without a whitelist override; use it only as a secondary assertion |

Permissions needed on the path: `INTERNET` exists but is **not** required;
`WAKE_LOCK` for playback; storage read/write for the fixture; `FOREGROUND_SERVICE`
once the notification path is enabled. `ACCESS_FINE_LOCATION` and
`SYSTEM_ALERT_WINDOW` must not be requested by this flow.

## 3. The test fixture

* Project-created sine tone (or a CC0 public-domain clip) encoded as
  MP3 44.1 kHz mono, ~10 s, stored under `app/src/androidTest/assets/` (or
  `tools/fixtures/`) with a `LICENSE`/`README` stating it is project-generated.
  No commercial audio is committed.
* Pushed to `MediaStore` by the instrumentation test with
  `MediaStore.Audio.Media.getContentUri`, `DISPLAY_NAME`,
  `RELATIVE_PATH=Music/`, `IS_MUSIC=1`, then a `MediaScannerConnection` scan so
  the importer sees it.

## 4. Test approach (what "covered" means)

1. **Instrumentation smoke test** (`androidTest`, emulator, API 29 or 30):
   installs the debug APK, launches the launcher alias with
   `ActivityScenario`, asserts `HomeActivity` resumes and no crash, then drives
   the on-device song list (or the store query directly through the provider for
   robustness), starts playback, asserts the playback service state and
   `isPlaying`, stops it, and asserts the state returns to idle/stopped.
2. **Deterministic player-state test** (no emulator required for CI matrix):
   Robolectric or plain JVM test around the playback state machine and the
   `MediaPlayerWrapper` seam so that "start → playing → stop → released" is
   asserted independently of the emulator runner, in case a runner cannot do
   audio.
3. **Launch smoke test**: instrumentation test that only installs and launches
   the launcher activity with no network (`adb shell svc wifi disable` /
   airplane mode in the test setup) and asserts no fatal exception within 5 s.
4. **Manifest/resource guard**: a JVM unit test (already prototyped by
   `tools/phase00`) that parses `AndroidManifest.xml` and `res/` and asserts the
   launcher alias, application class, playback service and every component
   referenced by this flow exist and are consistent — so a later resource merge
   cannot silently drop one.

The emulator smoke test is the acceptance gate for PHASE 03; the JVM tests are
the belt-and-braces path for runners without audio, and they test the *same*
seam (`MediaPlayerController`/`MediaPlayerWrapper`) rather than a demo player.

## 5. Known blockers on this path (from the PHASE 00 triage)

These must be cleared in PHASE 01–02 for `LOCAL-01` to pass; the generated
report lists the evidence for each.

| blocker | why it stops `LOCAL-01` |
| --- | --- |
| `MusicContentProvider.query` stubbed | the whole on-device list and every `MusicContent` query dies |
| `store/Store` owns 7 stubs (the singles: `MusicContentProvider.query`, `handleSetAccount`; `MusicFile.deleteAndGetLocalCacheFilepath`, `MusicFileDatabaseRepository.hasRemoteSongs`, `PlaylistContentProviderHelper.query`, `Filters.getMusicFilterIndex`) | every local library read goes through this class |
| `MediaStoreImportHelper.Receiver.onBroadcastReceived`, `MediaStoreImporter.importAudioFiles` / `removeDeletedAudioFiles` stubbed | the fixture never appears in the local library |
| `BasePlayQueue.playNext`, `AutoPlaylistCursorFactory.createRow`, `ActivityEventsUtils.getActivityEvents`, `ArtistDelegatedContentProvider.getArtistByIdCursor` stubbed | the play queue cannot advance and artist/activity feeds cannot be built |
| `MediaSessionCallback.playSongListOrMixDescriptor` lambda stub | the media session cannot start the song list from a UI/voice entry point |
| `MusicApplication` plugin registry + `RequestCapabilityDelegateActivity`/`InnerjamActionsPlugin` | startup pulls in cloud modules; these must be gated so offline start works |
| `TutorialUtils.launchTutorialOnStartupIfNeeded` gate | a first launch must not jump into the tutorial/sign-up flow offline |
| `exported`/component-name normalisation (`$` vs `.`), layout `nowplaying_art_page` missing, `layout`/values defects | the build cannot link the UI the flow needs |
| no `org.apache.http` on modern devices | cloud client classes on the startup classpath must be isolated |

The flow intentionally avoids `PlaySongsActivity` (store link entry point,
requires a `storeId` + market account) and `MediaBrowserService` (whitelist +
Google signature) as primary assertions; both are secondary checks only.

## 6. Definition of done for PHASE 00

* [x] Inventory/risk note checked in (`PHASE_00_INVENTORY.md`, `phase00-report.json`)
* [x] Original `sources/`, `resources/`, `bin/og/` untouched and distinguishable
      from generated files (this docs directory + `tools/` are the only additions)
* [x] Named local-playback acceptance flow and test approach agreed (this file)
* [x] Reproducible analysis tool that recomputes every figure in the inventory
      (`tools/phase00/phase00_report.py`, read-only over the snapshot)
