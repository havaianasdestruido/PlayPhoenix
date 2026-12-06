# 03 — Compile-Risk and Runtime-Risk Register

**Purpose:** exhaustive inventory of decompiler artifacts and API/linkage defects that prevent compiling
or running the snapshot as-is, ranked by severity and by whether they block the Phase 03 local-playback goal.
**Evidence:** `tools/baseline/audit_snapshot.py` → [`generated/snapshot-audit.json`](generated/snapshot-audit.json).
**Boundary:** Phase 00 records and classifies these risks; **no fixes are applied in Phase 00**.

### Priority legend
- **P0 — Build/launch/play blocker:** `javac` or AAPT2/manifest-merger failure, or guaranteed crash / dead-end
  on the `LP-01` offline local-playback path.
- **P1 — High:** breaks secondary local UI flows (artists/albums/playlists, notification controls, widgets)
  or non-local plugins eagerly initialized at startup; must fix or isolate before Phase 03 exit.
- **P2 — Scoped / out-of-scope / hygiene:** cloud, sign-in, cast, ads, billing, wearables, or deferred
  `targetSdk` upgrades; fix only if compiled in or eagerly invoked.

---

## 1. Executive risk summary

| Risk ID | Category | Count / scope | Priority | Blocks `LP-01`? |
|---|---|---|---|---|
| **R-01** | No build system; mixed decompiled app + 5,546 library files in one tree | Whole repo | **P0** | Yes |
| **R-02** | Checked-in `R.java` (41 files) + `public.xml` collide with AGP-generated `R` / ID reassignment | 41 `R.java`, 1 `public.xml` | **P0** | Yes |
| **R-03** | Hard Java syntax errors (`??` unknown types, broken `try/catch`, truncated methods) | **15 files** (3 app) | **P0** | Yes (`MediaStoreImporter`) |
| **R-04** | `UnsupportedOperationException("Method not decompiled")` stubs | **330 methods / 230 files** (**89 app**) | **P0 / P1 / P2** | Yes (≥ 13 app stubs on critical path) |
| **R-05** | Illegal import collisions / self-imports (`javac` "already defined in a single-type import") | **87 sites** (**5 in app**) | **P0** | Yes (`playback2.NotificationManager`, `MusicEventLogger`) |
| **R-06** | Missing non-SDK / legacy SDK types (`org.apache.http.*`, `AndroidHttpClient`, `sun.misc.Unsafe`, `libcore.*`, `VMStack`, `IPackageStatsObserver`) | 88 Apache types + 6 platform types + 2 stripped Flogger classes | **P0 / P1** | Yes if those classes are compiled |
| **R-07** | JADX method-name collision renamer failures (`Can't rename method to resolve collision`) | **417 warnings** | **P0 / P1** | Likely (covariant/bridge & override clashes) |
| **R-08** | JADX class-rename inconsistency (`C$AutoValue_MixDescriptor` vs `C$$AutoValue_MixDescriptor`) | **1 site** | **P0** | Compile error in `mix/` |
| **R-09** | Support 28 / AndroidX / `android.arch` hybrid hierarchy + decompiled `FragmentManagerImpl` stubs | 238 support-v4 app files + 48 androidx app files | **P0** | Yes (`HomeActivity` fragment attach) |
| **R-10** | AAPT2 resource errors: unescaped apostrophes, URI-template `%` formats, unresolved `?0x1000001` | 62 apostrophes, 10 format specs, 1 attr, 1 ms-rMY format | **P0** | Yes (build fails at `:processDebugResources`) |
| **R-11** | Manifest defects: missing `READ_EXTERNAL_STORAGE`, 2 stripped service classes, duplicate `<original-package>`, misplaced `BIND_JOB_SERVICE` | 4 defects | **P0 / P1** | **Yes** (`READ_EXTERNAL_STORAGE` blocks library import on API 23+) |
| **R-12** | `PlaybackClient.stop()` action unhandled; `mCommandReceiver` stubbed; tutorial/first-run gating | 3 behavioral defects | **P0 / P1** | **Yes** (stop / first-run) |
| **R-13** | JUnit 4 + Hamcrest shipped inside production `sources/` | 104 files | **P1** | Bloat + dependency conflict if `testImplementation junit` added |
| **R-14** | Future Android API / `targetSdk` ≥ 31 incompatibilities (`PendingIntent`, receivers, FGS types, scoped storage, greylist) | 29 `PendingIntent`, 45 `registerReceiver`, 18 FGS sites | **P2** (P0 if target raised) | Not at `targetSdk 28` on API 28/29 |

---

## 2. R-03 — Hard Java syntax errors (all 15 files)

`javalang` (Java 8 grammar) parsed **7,572 / 7,587** files; **15** fail outright before type checking:

| File (`sources/…`) | Line | Failure | Priority | Disposition |
|---|---:|---|---|---|
| `com/google/android/music/store/MediaStoreImporter.java` | 803 | `?? playList = new PlayList();` (failed type inference in `importPlaylist`) | **P0** | App code: repair from DEX / modern JADX |
| `com/google/android/music/sync/common/AbstractSyncAdapter.java` | 325 | Unmatched `try` / `catch-finally` structure (imported by 9 files) | **P2** (P1 if sync plugin kept) | Cloud sync; re-decompile or exclude sync |
| `com/google/android/music/utils/MetajamLookupHelper.java` | 148 | `?? r1 = AlbumContract.getAudioInNautilusAlbumCount(...) > 0 ? 1 : 0;` (imported by 4 files) | **P1** | Referenced by deep-link / playlist UI helpers |
| `android/support/v4/widget/AutoSizeableTextView.java` | 9 | Interface `static {}` block (invalid Java) | **P1** | Replace with upstream support `28.0.0` / AndroidX core |
| `android/support/v7/widget/ActionMenuView.java` | 139 | `?? r13;` | **P1** | Replace with upstream appcompat |
| `android/support/v7/widget/ActivityChooserView.java` | 82 | `?? r0 = ...;` | **P1** | Replace with upstream appcompat |
| `android/support/v7/widget/StaggeredGridLayoutManager.java` | 868 | `?? r9 = 0;` (imported by 4 app files) | **P1** | Replace with upstream recyclerview |
| `com/google/common/collect/Sets.java` | 143 | `?? r1 = (Object) sortedSet.last();` (imported by 14 app files) | **P0** | Replace with pinned upstream Guava |
| `com/google/protobuf/ByteString.java` | 60 | `?? iterator2 = former.iterator2();` (imported by 8 app files) | **P0** | Replace with compatible `protobuf-javalite` |
| `com/fasterxml/jackson/core/json/ReaderBasedJsonParser.java` | 309 | Truncated class / invalid member | **P2** | Replace with upstream `jackson-core` or drop |
| `org/codehaus/jackson/impl/ReaderBasedParser.java` | 551 | Truncated class / invalid member | **P2** | Replace with `jackson-core-asl:1.9.4` or drop |
| `com/google/api/client/util/Types.java` | 131 | `?? genericDeclaration = typeVariable.getGenericDeclaration();` | **P2** | Replace with upstream google-http-client or drop |
| `com/google/android/gms/ads/internal/overlay/zzy.java` | 268 | Unmatched `try/catch` | **P2** | Ads — exclude/stub |
| `com/google/android/gms/internal/zzjb.java` | 23 | `?? zzjcVar = new zzjc(...);` | **P2** | GMS internal — exclude/stub |
| `com/google/android/gms/internal/zzqv.java` | 804 | Unmatched `try/catch` | **P2** | GMS internal — exclude/stub |

Downstream effect: the **11 broken files that are on disk** cause **54 downstream import-resolution
failures** (e.g. `Sets` ×14, `AbstractSyncAdapter` ×9, `ByteString` ×8) even though those classes exist in
the DEX. Fixing or replacing these 15 files eliminates those secondary unresolved imports automatically.

---

## 3. R-04 — `Method not decompiled` stubs (330 total, 89 in app)

Every stub throws `UnsupportedOperationException` when invoked. **329 / 330** have intact DEX bytecode in
`classes.dex` / `classes2.dex` (verified by `audit_snapshot.py`), so none require guessing behavior.

### 3.1 Distribution by group
App **89**, GMS/Firebase/GSF **60**, Jackson/Google-API-client **37**, `android.support` **34**, protobuf **22**,
AndroidX **20**, ExoPlayer **18**, internal Play/Bind/Primes **13**, OkHttp/Volley **12**, Material **5**,
IMA Ads **4**, Guava **3**, `android.arch` **1**, misc obfuscated **12**.

### 3.2 App stubs on the offline launch → browse → play → stop path (**P0**)

| Class.method | DEX insns | Why it blocks `LP-01` | Recovery strategy |
|---|---:|---|---|
| `MusicContentProvider.query(MusicContentQuery, MusicContentQueryState)` | **3,450** | Central dispatcher for every library cursor (`HomeActivity.updateHasAudioState` → `AudioContract.hasAudio`, `AllTracksFragment` loader) | Re-decompile with modern pinned JADX (try `--deobf`, `--no-inline-methods`, alternative version) from `bin/og`; verify URI switch table against `MusicContent` constants + DEX `packed-switch`/`sparse-switch` disassembly |
| `MediaStoreImporter.importAudioFiles(Cursor)` | **381** | Populates `MUSIC`/`LISTITEMS` tables from `MediaStore` — no local tracks appear without it | Re-decompile from `classes2.dex` |
| `Store.tryToInsertOrUpdateExternalSongs(...)` | **261** | Inserts/updates imported `MediaStore` rows into the app's SQLite DB | Re-decompile from `classes2.dex` |
| `MediaStoreImporter.removeDeletedAudioFiles()` | **83** | Prunes missing local tracks during import transaction | Re-decompile |
| `MediaStoreImporter.setLocalMusicAlbumArtistBasedOnRemoteDup(Context)` | **150** | Post-import normalization | Re-decompile or safe no-op for offline (no remote dups) |
| `MediaStoreImportHelper.Receiver.onBroadcastReceived(...)` | **88** | Receives import trigger from `:ui` → `:main` | Re-decompile |
| `MediaStoreImportHelper.AnonymousClass2.run()` | **25** | Runs differential import after permission grant (`PermissionUtils.onRequestPermissionsResult`) | Re-decompile |
| `MusicPlaybackService.AnonymousClass11.onReceive(Context, Intent)` (`mCommandReceiver`) | **132** | Registered for `com.android.music.musicservicecommand` broadcast (widget/external command entry); throws if any widget/command broadcast arrives | Re-decompile from `classes2.dex` |
| `MediaSessionCallback.lambda$playSongListOrMixDescriptor$0$MediaSessionCallback(SongList, MixDescriptor, boolean)` | **2** | Lambda body used by `MusicUtils.runAsync` when starting a `SongList` from media session | Trivial: DEX body is `playSongListOrMixDescriptorSync(songList, mixDescriptor, playWhenReady);` (verified via disassembly) |
| `Feature.isTopChartsAndNewReleasesEnabled(Context)` | **43** | Evaluated by `Feature` / navigation / drawer setup | Re-decompile; safe `false` offline fallback |
| `Filters.getMusicFilterIndex(Context, boolean, boolean)` | **37** | Determines local/library filter cursor selection | Re-decompile from `classes2.dex` |
| `Store.deleteFromMediaStore(Context, long)` | **94** | Delete/cleanup path | Re-decompile |
| `MediaStoreContentUriAction.findLocalIdBySourceId(...)` | **105** | Resolves `content://media/...` intents (useful for fixture-driven deep-link test) | Re-decompile |
| `BaseActivity.onCreateDialog(int, Bundle)` | **<200** | Dialog dispatch on legacy activity path | Re-decompile |

### 3.3 Other app stubs — local library / UI (**P1**) vs. cloud/cast/ads (**P2**)

- **P1 (local library browsing / Now Playing UI / artwork):**
  `ArtistDelegatedContentProvider.getArtistByIdCursor` (105 insns),
  `PlaylistContentProviderHelper.query` (109),
  `MainstageContentProviderHelper.queryRecent` (187),
  `BasePlayQueue.playNext` (299),
  `AutoPlaylistCursorFactory.createRow` (256),
  `RecentItemsManager.addRecentlyAddedAlbums` (169) / `addRecentlyPlayedRadio`,
  `ArtDescriptorHandler.addArtBySuggestedMixId`,
  `DiskCache.putString` / `putProtoLite`,
  `BaseCacheManager.getTempFileLocation` / `storeInCache` (297),
  `CacheUtils.ArtworkPathResolver.resolveArtworkPath`,
  `MusicFile.deleteAndGetLocalCacheFilepath`,
  `MusicFileDatabaseRepository.hasRemoteSongs`,
  `Store.updateCachedFileLocation` (336), `Store.getAutoPlayIsAllLocal`,
  `PlayCardViewSmall.onLayout` (529),
  `ExpandingScrollView.onTouchEvent`, `ScrollableViewGroup.onTouchEvent`,
  `ModifyPlaylistFragment.handleEdit`, `ViewUtils.getPlayCardFromChildView`,
  `ParcelFileDescriptorFactory.newForBytes`, `IOUtils.isWritableDirectory`,
  `KeeponTableHelper.exists`, `Keepon2Worker.handleProgress`,
  `ContentFiltersManager.AnonymousClass2.onServiceConnected`.
- **P2 (cloud sync, streaming HTTP, Cast/DIAL, radio/mixes, search, podcasts, ads — out of `LP-01` scope):**
  `MusicApiClientImpl.createAndExecuteMethod` (392), `ConfigSyncHelper.processConfigResult` (382),
  `MusicSyncAdapter.fetchDataFromServer` (513), `AbstractSyncAdapter.upload`, `DownstreamMerger.call`,
  `DownstreamReader.call`, `UpstreamReader.call`, `MusicUpstreamReader.*` (3), `MagicPlaylistRequest.isValid`,
  `SyncQueueRequest.onSuccess` (379), `AdaptiveHomeCloudRepository.getHome`, `MusicRequest.prepareRedirectRequestAndUpdateCookies`,
  `Throttler.isAllowed`, `MplayHandler.getDownloadStream` (1,201) / `downloadTo` (261),
  `StreamingContent.waitForContentType`, `StreamRequestHandler.handle` (215),
  `CastRemotePlaybackClient2.handleLoadCloudQueue` (277) / `processIdleOnErrorStatusUpdate` (128),
  `WebSocket.readMessages` (310) / `doTeardown` / `getSSLInterestSet`, `DialDevice` / `GenericDialEventFactory`,
  `PlayQueueFeeder.*` (3 methods), `WoodstockManager.attemptSkip`, `CloudQueuePlayQueue.applyDiffsFromCloudQueue` (352),
  `ActivityEventsUtils.getActivityEvents` (439), `SearchManagerHandler.getMixedResultsCursor` (363),
  `ClusteredSearchHelper.query`, `SoundSearchPlaylistHelper`, `BrowserUtil` / `EntityBrowserSource` / `InnerjamToMediaItemMapper`,
  `PodcastContentProviderHelper.insertEpisodes`, `GoogleTagManagerClient.getIntValue`,
  `AudioAdPlayerController.AnonymousClass3.getCurrentCompanion`, `ThumbsUpAction.lambda$run$0`,
  `MusicContentProvider.handleSetAccount` (212), `DailyWindow.getTriggerTime`,
  `Store.deleteAllMatchingLocalMusicFiles`, `Store.replaceSuggestedSeeds`, `Store.removeOrphanedSuggestedMixes`.

**Guidance for Phase 02:** any eagerly constructed `:main`/`:ui` plugin (`MusicApplication.registerPlugins`
(31 registrations) + `PhoneMusicApplication.registerPlugins` (6) = **37 plugins**) must not call a stubbed method during
`Application.onCreate()`. Audit each plugin's `onCreate()` before deciding whether to repair or disable it.

---

## 4. R-05 — Import collisions and self-imports (87 total, 5 in app)

`javac` rejects a single-type import whose simple name duplicates another single-type import or a top-level
type declared in the same compilation unit (JLS §7.5.1 / §6.4.1). JADX emitted **87** such files:

**All 5 app-level collisions (must fix in staged app sources):**
1. `com/google/android/music/playback2/NotificationManager.java` — imports both
   `android.support.v4.app.NotificationCompat` and `android.support.v4.media.app.NotificationCompat`
   (**P0**: playback notification build crash / compile error).
2. `com/google/android/music/eventlog/MusicEventLogger.java` — imports both
   `...log.client.PlayMusicLogClient` and `...log.client.nano.PlayMusicLogClient` (**P0**: constructed by `MusicApplication`).
3. `com/google/android/music/ads/AudioAdsLatencyLogger.java` — same dual `PlayMusicLogClient` collision (**P2**).
4. `com/google/android/music/cast/CastSenderEventInfoBuilder.java` — same dual `PlayMusicLogClient` collision (**P2**).
5. `com/google/android/music/settings/RecommendationHistoryManager.java` — imports itself
   (`import com.google.android.music.settings.RecommendationHistoryManager;`) (**P1**).

**82 library-level collisions** (fix by replacing with upstream artifacts, or qualify one name):
`android.support.v4.app.{Person,RemoteInput,MediaSessionManager,NotificationCompat(media.app)}` importing
same-named `android.*` framework classes; `ActivityCompat` (`SharedElementCallback`); `AppCompatDelegateImpl`
(`android.view.ActionMode` vs `support.v7.view.ActionMode`); `MenuItemWrapperICS` (`ActionProvider`);
Finsky nano proto files importing `proto2api` classes of the same simple name; obfuscated IMA `a/g/i` classes.

---

## 5. R-07 & R-08 — JADX rename / erasure / structural decompiler hazards

| JADX warning / artifact | Count | Risk | Phase 02 action |
|---|---:|---|---|
| `Can't rename method to resolve collision` | **417** | Two methods in one class share Java name + erased parameter types (e.g. obfuscated overloads or bridge methods merged). `javac` fails with *"method is already defined"* or *"name clash"* | Compile-error-driven pass: disambiguate signatures/bridges from DEX descriptors (`audit_snapshot.py` retains DEX method table) |
| `Code restructure failed` | **456** | Partially incorrect CFG; many coincide with the 330 stubs; non-stubbed ones can have wrong fall-through | Re-decompile affected classes with pinned JADX; verify against DEX |
| `Removed duplicated region for block` | **458** | Try/catch/finally region duplication; may alter exception semantics or leave unreachable/duplicate returns | Review on critical path only |
| `Multi-variable type inference failed` / `Type inference failed for` | **161 + 161** | Source of `??` syntax errors and `Object` casts that fail `javac` conversion | Fix explicit types from DEX register types |
| `Can't fix incorrect switch cases order` | **34** | Duplicated switch bodies / wrong fall-through | Verify enum switch-map tables (`AnonymousClassN.$SwitchMap$...`) |
| `'super' / 'this' call moved to the top of the method (can break code semantics)` | **30 + 1** | Java requires `super(...)`/`this(...)` first; JADX moved or commented preceding instructions, potentially dropping field init or checks | Check each constructor against DEX `<init>` |
| `Illegal instructions before constructor call` | **23** | Commented-out bytecode before `super()`/`this()` | Restore semantics where fields were read before init |
| `Unsupported multi-entry loop pattern (BACK_EDGE…)` | **8** | Loop decompilation failure | Re-decompile |
| `Can't wrap try/catch for region` / `Finally extract failed` | **7 + 2** | Broken exception regions | Re-decompile |
| `Incorrect types in method signature` / `Not initialized variable reg` | **5 + 3** | Compile errors | Fix from DEX |
| `renamed from: …` identifier sanitization | **985** | 663 `invalid class name`, 161 `collision with root package name`, 157 `collision with other inner class name`, 4 misc | Keep consistent; fix the **1** dangling reference `C$AutoValue_MixDescriptor` → `C$$AutoValue_MixDescriptor` in `mix/AutoValue_MixDescriptor.java` |
| Package-private / synthetic access | `JADX INFO: Access modifiers changed from: package-private` | JADX widened some package-private classes/members to match cross-package accesses inlined by ProGuard; conversely, ProGuard inlined package-private calls across packages that Java forbids if two classes sit in different packages | Compile-error-driven visibility widening in staged sources only; synthetic accessors (`access$000`) were mostly inlined by JADX |

---

## 6. R-12 — Playback & first-run behavioral defects (non-stub logic gaps)

1. **`PlaybackClient.stop()` is a no-op on the service (`P0` for stop acceptance):**
   `PlaybackClient.IntentFactory.getStopIntent()` sends action
   `"com.android.music.musicservicecommand.stop"` (`PlaybackClient.java:166`), but
   `MusicPlaybackService.executeAction(...)` (lines 920–1199) has **no case** for `.stop`.
   - Working stop path: `MediaControllerCompat.getTransportControls().stop()` →
     `MediaSessionCallback.onStop()` (`MediaSessionCallback.java:243`) → `PlaybackManager.stop()`
     (`PlaybackManager.java:355`, calls `mPlayerController.reset()`).
   - Working pause/dismiss paths: `PlaybackClient.pause()` → action `.pause` → `mPlaybackManager.pause()`;
     action `.veto` (case 21) → `stopForegroundService(true)`.
   - Phase 02 action: map `.stop` in `executeAction` to `mPlaybackManager.stop()` (+ foreground/notification
     cleanup consistent with `PlaybackHandler.sendDelayedStop()`), and have tests assert through
     `MediaSessionCompat` state (`STATE_STOPPED`/`STATE_PAUSED`) and player reset.
2. **First-run tutorial redirect (`P1`):** `HomeActivity.onCreate()` calls
   `TutorialUtils.launchTutorialOnStartupIfNeeded(...)` for `MAIN` intents whenever
   `!prefs.wasTutorialViewed()` (and even offline, `wasTutorialViewed` starts `false`). Test setup or
   offline flavor must pre-set tutorial-viewed / skip account onboarding (see `05-local-playback-acceptance.md`).
3. **Two-process startup (`:main` + `:ui`):** `Application.onCreate()` runs in **both** processes.
   `MainProcessTypeInitializerContentProvider` (`initOrder=99`) and
   `UiProcessTypeInitializerContentProvider` (`initOrder=98`) call `setProcessType(...)` before
   `Application.onCreate()`. Any staging change that drops or reorders these providers leaves
   `mProcessType` unset and breaks process-specific plugin registration / `WebView.setDataDirectorySuffix("_ui")`.
4. **Notification channels on API 26+ (`P1`):** `NotificationChannelInitializationPlugin` must create
   playback channels before `MusicPlaybackService.startForegroundService(id, notification)` posts a
   notification; otherwise `startForeground` throws `Bad notification for startForeground` on API 26+.
5. **`AudioPreviewActivity` is a trap (`P1` test-design risk):** store-preview playback uses a raw
   `MediaPlayer` subclass (`AudioPreviewPlayer`) directly inside `:ui`, completely bypassing
   `playback2.MusicPlaybackService`. Acceptance tests must not treat preview playback as success.

---

## 7. Phase 01 → Phase 02 recommended fix order (preview only)

1. **Phase 01 (build scaffolding + staging, no behavior changes):** Gradle wrapper + AGP + JDK 17;
   staging script copying snapshot → `app/src/main` while stripping `R.java`/`public.xml`/`classes*.dex`/
   `META-INF` signing files/JUnit-in-main; deterministic resource normalization (escape apostrophes,
   `formatted="false"` on `%$uri`/`%*_url` corpus templates, fix `?0x1000001`, ms-rMY `%%`);
   manifest repairs (`READ_EXTERNAL_STORAGE`, dedupe `<original-package>`, remove 2 dead services);
   dependency resolution for Guava/protobuf/support/AndroidX boundary; `useLibrary 'org.apache.http.legacy'`.
2. **Phase 02 (source/linkage recovery):** re-decompile the 15 syntax-broken files + 89 app stubs (and any
   retained vendor classes) from `bin/og` with pinned JADX into scratch space; resolve remaining `javac`
   errors (5 app import collisions, 417 method-collision sites actually reached by retained sources,
   `C$$AutoValue_MixDescriptor`, non-SDK shims); gate cloud/ads/cast/telemetry plugins for offline safety;
   wire `.stop` handling.
3. **Phase 03 (CI + acceptance):** GitHub Actions debug APK build + headless emulator `LP-01` test.
