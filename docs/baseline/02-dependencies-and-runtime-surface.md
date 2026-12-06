# 02 — Dependency and Runtime-Surface Inventory

**Scope:** every Android framework API, support/AndroidX/arch library, Google Play services / Firebase
surface, generated class, embedded vendor library, reflection / non-SDK usage, native library, and
runtime asset required or present in the 8.22.8261-1.P snapshot.  
**Source of counts:** [`generated/snapshot-audit.json`](generated/snapshot-audit.json) (`java.library_groups`,
`java.r_import_counts`, `java.unresolved_imports`, `resources.manifest`).

---

## 1. Source-file breakdown: app vs. embedded libraries

Of **7,587** `.java` files (44.08 MiB), only **2,041 (26.9%)** are application code; **5,546 (73.1%)** are
third-party or Google-internal library sources that were statically linked into Google's Blaze APK.

| Group | Packages | `.java` files | Size (MiB) | Stubs | Syntax errors | Public Maven replacement? |
|---|---|---:|---:|---:|---:|---|
| **App** | `com.google.android.music.*`, `com.android.music.*` | 2,041 | 12.35 | 89 | 3 | N/A — recovery target |
| Legacy Support Library | `android.support.*` (v4, v7 appcompat/recyclerview/cardview/preference, compat, mediacompat, customtabs, multidex, annotation, customtabs AIDL) | 370 | 3.88 | 34 | 4 | Yes (`com.android.support:*:28.0.0`, `multidex`) |
| Legacy Arch Components | `android.arch.{core,lifecycle,persistence.*}` (incl. Room) | 72 | 0.21 | 1 | 0 | Yes (`android.arch.*:1.1.1` / Room `1.1.1`) |
| AndroidX (early/hybrid) | `activity`, `browser`, `coordinatorlayout`, `core`, `cursoradapter`, `drawerlayout`, `interpolator`, `localbroadcastmanager`, `mediarouter`, `palette`, `savedstate`, `slidingpanelayout`, `swiperefreshlayout`, `transition`, `vectordrawable`, `versionedparcelable`, `viewpager`, `viewpager2`, `work` | 253 | 1.79 | 20 | 0 | Yes (`androidx.*`), version-locked (see §3) |
| Material Components | `com.google.android.material.*` | 140 | 2.82 | 5 | 0 | Partial (`com.google.android.material:material:1.0.0` / `1.1.0`) |
| GMS + Firebase + GSF | `com.google.android.gms.*`, `com.google.firebase.*`, `com.google.android.gsf.*` | 2,248 | 8.55 | 60 | 3 | **Mostly no** (GMS 10.2.98 monolithic SDK predates Maven split; internal flags/impl obfuscated) |
| Google internal UI/store/telemetry | `com.google.android.play.*` (Finsky UI/DFE), `com.google.android.finsky.*`, `com.google.android.libraries.{bind,performance.primes,phenotype}.*`, `com.google.play.*` | 502 | 3.83 | 13 | 0 | **No** — closed-source Google-internal libraries |
| Music/Skyjam/Innerjam protos | `com.google.wireless.*`, `com.google.internal.play.music.*`, `com.google.protos.*`, `com.google.apps.*`, `logs.proto.*` | 785 | 4.14 | 0 | 0 | **No** — generated internal protobuf classes; **keep from source** |
| Guava + Flogger + javax.inject | `com.google.common.*`, `javax.inject.*` | 169 | 0.53 | 3 | 1 | Guava: **pin exact** (Google's Blaze fork has extra APIs); `javax.inject:1`; Flogger Android |
| Protobuf Lite runtime | `com.google.protobuf.*` | 103 | 1.01 | 22 | 1 | **Caution**: version must match generated `Internal.ProtobufList` / `GeneratedMessageLite` ABI |
| ExoPlayer 1.x | `com.google.android.exoplayer.*` (not `exoplayer2`) | 128 | 0.75 | 18 | 0 | Only if player type = 1; default is `MediaPlayer` |
| Jackson 1.x + 2.x + Google API Client | `org.codehaus.jackson.*` (1.9.4), `com.fasterxml.jackson.*` (2.x core), `com.google.api.client.*` (shrunk) | 160 | 1.11 | 37 | 3 | Prefer clean upstream JARs or drop unused |
| Ads (IMA + AdMob client) | `com.google.ads.interactivemedia.v3.*`, `com.google.ads.*` | 154 | 0.51 | 4 | 0 | Out of offline scope (can stub `AudioAdPlayerController` / disable audio ads) |
| OkHttp 1/2 + Okio + Volley | `com.squareup.okhttp.*`, `okio.*`, `com.android.volley.*`, `com.google.android.volley.*` | 145 | 0.68 | 12 | 0 | Cloud HTTP path only; Volley depends on Apache HTTP |
| **JUnit 4 + Hamcrest in prod APK** | `org.junit.*`, `org.hamcrest.*`, `junit.*` | 104 | 0.17 | 0 | 0 | **Never ship in `:app` main source set** — move to `testImplementation` if needed |
| Obfuscated / misc vendor | `com.google.{a,b,c,d,e}.*`, `a.a.a.*`, `repackaged.*`, `com.mobeta.*` (drag-sort), `com.jakewharton.disklrucache.*`, `com.android.{common,ex,ahat,vending}.*`, `com.google.analytics.*` | 213 | 1.75 | 12 | 0 | Case-by-case (keep small widgets like drag-sort/DiskLruCache if referenced) |

---

## 2. Android framework APIs and SDK/legacy surfaces

### Declared SDK levels
- `compileSdkVersion = 29`, `minSdkVersion = 16`, `targetSdkVersion = 28`.
- `<uses-feature android:glEsVersion="0x00020000" android:required="true"/>`, `<uses-feature android:name="android.software.leanback" android:required="false"/>`, `android.hardware.touchscreen` (`required="false"`), Bluetooth (`required="false"`).
- `<uses-library android:name="org.apache.http.legacy" android:required="false"/>`.

### Framework packages used by app code (2,041 files)
- **Core/OS:** `android.app.*` (`Activity`, `Service`, `Application`, `Notification(Manager/Channel)`, `PendingIntent`, `AlarmManager`, `DialogFragment`, `backup.BackupAgentHelper`), `android.os.*` (`Handler`, `Looper`, `Messenger`, `IBinder`, `Bundle`, `Parcel`, `Parcelable`, `PowerManager.WakeLock`, `Build`, `Environment`, `AsyncTask`, `StrictMode`, `CancellationSignal`), `android.content.*` (`ContentProvider`, `ContentResolver`, `ContentObserver`, `BroadcastReceiver`, `SharedPreferences`, `AbstractThreadedSyncAdapter`, `IntentFilter`), `android.accounts.*` (`AccountManager`, `AbstractAccountAuthenticator`).
- **Media/Audio:** `android.media.MediaPlayer`, `android.media.AudioManager`, `android.media.AudioAttributes`, `android.media.MediaDataSource` (API 23+, guarded by `SDK_INT >= 23`), `android.media.session.MediaSession`/`MediaController` (API 21+, via support compat), `android.media.browse.MediaBrowserService`, `android.provider.MediaStore` (`Audio.Media`, `Audio.Playlists`, `Files`), `android.graphics.*`, `android.graphics.drawable.*`.
- **UI/View/Web:** `android.view.*`, `android.widget.*`, `android.webkit.*` (`WebView.setDataDirectorySuffix` on P+, `CookieManager`), `android.text.Html.fromHtml` (11 app call sites — 1-arg overload deprecated at API 24), `android.preference.PreferenceActivity`.
- **Hardware/System:** `android.net.wifi.WifiManager.WifiLock`, `android.bluetooth.*`, `android.location.*`, `android.app.job.JobScheduler` (via WorkManager `SystemJobService` / `JobIntentService`), `android.database.sqlite.SQLiteDatabase` / `SQLiteOpenHelper`.

### Non-SDK / hidden / removed platform types (compile + greylist risk)
Against API 29 `android.jar`, **6 distinct non-Apache platform types** imported in Java are **absent from
the public SDK**:

| Type | Files | Nature | Consequence |
|---|---:|---|---|
| `org.apache.http.*` (88 distinct types) | Volley, GMS `zzaa`/`zzu`, app `MusicHttpClient`, `MusicRequest`, `CastTokenClientImpl`, `StreamingHttpServer`, `MusicCloudImpl`, `PseudonymousCookieSource`, etc. | Removed from default bootclasspath at `targetSdk 28+` / API 29 | **Compile blocker** unless `useLibrary 'org.apache.http.legacy'` is added to Gradle |
| `android.net.http.AndroidHttpClient` | 5 imports (`com.android.volley.toolbox.Volley`, `com.google.android.gms.internal.zzad`, `MusicCloudImpl`, `MusicCloudImpl`-adjacent) | Deprecated API 22, **removed from SDK `android.jar` at API 23+** | Compile blocker: `org.apache.http.legacy` provides `android.net.http.AndroidHttpClient` at runtime on some APIs, **not** on `android.jar` compile classpath; provide a shim/stub or switch Volley to `HurlStack` and drop unused references |
| `sun.misc.Unsafe` | 3 imports (`AbstractFuture`, `MessageSchema`, `UnsafeUtil`) | JDK internal / Android non-SDK (blacklisted in parts since API 28, field offsets partially allowed) | Not in `android.jar` (`sun.misc.Unsafe` was removed from public SDK stubs). Needs compile stub or upstream Guava/protobuf guards |
| `libcore.io.Memory` | 1 import (`com.google.protobuf.UnsafeUtil`) | Hidden `libcore` class; restricted non-SDK | Protobuf probes it reflectively/conditionally; compile shim needed |
| `dalvik.system.VMStack` | 1 import (`com.google.common.flogger.backend.android.AndroidPlatform`) | Hidden ART class | Flogger stack-trace caller lookup; replace with `StackTraceElement` walk |
| `android.content.pm.IPackageStatsObserver` | 1 import (`primes.metriccapture.PackageStatsCapture`) | Hidden AIDL interface (`@hide`) | Replace with `StorageStatsManager` (API 26+) or no-op Primes metric |

Also: `com.google.common.flogger.backend.google.GooglePlatform` and `...system.DefaultPlatform` are
imported by `PlatformProvider` via `Class.forName`-style probing but were stripped by ProGuard (only
`AndroidPlatform` is in DEX); safe if caught (`ClassNotFoundException` path) or Flogger is pinned/stubbed.

### Android API-level behavioral risks in app code

| API / behavior | App occurrences | Risk | Phase 01/02 mitigation |
|---|---:|---|---|
| `PendingIntent.get*(...)` without `FLAG_IMMUTABLE` / `FLAG_MUTABLE` | **29** calls in **18** files | `targetSdk 28`: OK through API 33; **crashes at runtime on API 31+ if `targetSdk` raised to 31+** | Keep `targetSdk 28` for Phase 03, or audit mutability flags when raising target |
| `registerReceiver(...)` (context-registered, no exported flag arg) | **45** calls in **36** files | API 34+ requires `RECEIVER_EXPORTED`/`RECEIVER_NOT_EXPORTED` when targeting 34 | Keep `targetSdk 28`; note for future target bump |
| `startForegroundService` / foreground services | **18** calls in **7** files (`MusicPlaybackService`, scheduling/migration services) | API 26+ requires `startForeground()` within 5 s of `startForegroundService()`; API 28 requires `FOREGROUND_SERVICE` (present); API 34 requires FGS types (`mediaPlayback`) | `MusicPlaybackService.startForegroundService(id, notif)` calls `super.startForegroundService` (`startForeground`) **before** self-pinging `startForegroundService(Intent)`, satisfying the 5 s window; verify `NotificationChannels` init runs before first playback on API 26+ |
| `Html.fromHtml(String)` | **11** calls in **10** files | Deprecated API 24 (behavior change on block tags) | Non-fatal; optional `FROM_HTML_MODE_LEGACY` on N+ |
| `Fragment.setUserVisibleHint(boolean)` | **8** calls in **4** files (`AllTracksFragment`, `MediaListGridFragment`, etc.) | Deprecated in Fragment 1.1, **removed** in later AndroidX Fragment 1.3+/1.5+ | Pin `fragment` ≤ 1.2.x (or support-v4 `28.0.0`) unless migrated to `FragmentPagerAdapter.BEHAVIOR_RESUME_ONLY_CURRENT_FRAGMENT` / `setMaxLifecycle` |
| `BuildCompat.isAtLeastP()` | **2** files (`PhoneMusicApplication`, `ReloadStateCallable`) | Removed in AndroidX Core 1.4+ / Support 28 only | Keep support-core-utils `28.0.0` or replace with `Build.VERSION.SDK_INT >= 28` |
| External storage model | `WRITE_EXTERNAL_STORAGE` declared; **no `READ_EXTERNAL_STORAGE`** | See `04-resource-and-manifest-audit.md` §4 — **P0 local-library blocker** | Add `READ_EXTERNAL_STORAGE` (with `maxSdkVersion` appropriate to `targetSdk 28`) |
| Java 8 language features | 2,347 `->` in 113 files + 6 `::` in 4 files + interface `default`/`static` methods | Fails under Java 6/7 source level | `compileOptions { sourceCompatibility = targetCompatibility = JavaVersion.VERSION_1_8 }` |

---

## 3. Support Library / AndroidX / Arch hybrid boundary (critical)

The APK was built during Google's Blaze migration from Support Library 28 → AndroidX 1.0, **before** public
Jetifier/namespace isolation. In the embedded sources:
- `android.support.v4.app.FragmentActivity` **extends `androidx.activity.ComponentActivity`** and
  `android.support.v4.app.Fragment` uses **`android.arch.lifecycle.*`** (`ViewModelStore`, `Lifecycle`).
- App UI classes extend `android.support.v7.app.AppCompatActivity` / `android.support.v4.app.Fragment`,
  while `MusicApplication` implements **`androidx.work.Configuration.Provider`**, `MediaRouter` code uses
  **`androidx.mediarouter.media.MediaRouter`**, and `PhoneMusicApplication` uses `androidx`/`support` helpers together.

### App import footprint by library family

| Family | App import statements | Distinct app files |
|---|---:|---:|
| `android.support.v4.*` | 352 | 238 |
| `android.support.v7.*` | 124 | 102 |
| `androidx.work.*` | 69 | 12 |
| `androidx.mediarouter.*` | 54 | 35 |
| `com.google.android.gms.*` | 183 | 70 |
| `com.google.android.play.*` (Finsky UI widgets) | 70 | 38 |
| `com.google.protobuf.*` | 55 | 28 |
| `com.google.firebase.*` (appindexing / iid) | 10 | 3 |
| `com.google.android.libraries.performance.primes.*` | 10 | 2 |
| `com.google.common.*` (Guava) | 642 | 454 |
| `com.google.android.material.*` | 3 | 2 |
| `androidx.browser.*` / `android.support.multidex.*` | 1 each | 1 each |
| `org.apache.http.*` | 108 | 25 |
| `com.android.volley.*` | 11 | 4 |
| `org.codehaus.jackson.*` / `com.fasterxml.jackson.*` | 4 / 1 | 1 / 1 |
| `com.squareup.okhttp.*` | 2 | 2 |
| `android.arch.*` | **0** | **0** (transitive only via `support.v4`) |

**Why you cannot simply drop in stock `support-v4:28.0.0` unexamined:** stock `support-v4:28.0.0`
extends `android.support.v4.app.SupportActivity` (not `androidx.activity.ComponentActivity`). Meanwhile,
`androidx.activity:activity:1.0.0+` and `androidx.fragment:fragment:1.1.0+` provide the AndroidX
`ComponentActivity` hierarchy. Conversely, stock AndroidX `mediarouter:1.1.0+` depends on
`androidx.palette` / `androidx.media`, whereas this app uses `android.support.v4.media.*` (55 imports in
18 app files). **Phase 01 must verify actual class linkage** when selecting either:
- **Path A:** Support 28 namespace for UI/media + `androidx.work:2.0.1` + `androidx.mediarouter:1.0.0`
  (the 2018 hybrid releases that still used `android.arch` / support-v4 media), OR
- **Path B:** systematic namespace migration of the app's ~360 `android.support.*` imports to AndroidX
  (`appcompat:1.2.0`, `fragment:1.2.5`, `media:1.2.1`, `recyclerview:1.1.0`, `material:1.1.0`/`1.2.1`,
  `work-runtime:2.4.0`, `mediarouter:1.1.0`) with `setUserVisibleHint` / 4-arg `MediaSessionCompat`
  constructor adjusted where those versions removed them.
Compiling JADX's decompiled `android.support.*` / `androidx.*` sources directly is **strongly discouraged**:
they contain **54 library stubs + 4 syntax-broken support files**, including the core
`FragmentManagerImpl.moveToState` / `enqueueAction` stubs (every screen navigation would crash).

---

## 4. Google Play services, Firebase, GSF, and internal Google dependencies

- **GMS (`com.google.android.gms.*`, 2,200+ files):** `google_play_services_version = 10298000` (10.2.98),
  bundled `build-data.properties` from `gmscore_v9.1_SDK_RC07` Blaze CL `149960398`. Includes `ads`,
  `analytics`, `appdatasearch`, `appinvite`, `auth`, `awareness`, `base`, `cast`, `clearcut`, `common`,
  `contextmanager`, `dynamic`, `dynamite`, `feedback`, `gcm`, `googlehelp`, `herrevad`, `iid`, `internal`,
  `location`, `maps`, `people`, `plus`, `search`, `security` (ProviderInstaller/snet), `stats`, `tagmanager`,
  `tasks`, `udc`, `wearable`.
  - **Offline playback runtime need:** **none on the audio data path**. Local tracks open directly via
    `MediaPlayer.setDataSource(Context, content://...)` or `FileInputStream.getFD()`.
    `MusicPlaybackService` constructs `CastSessionManager`, `MediaRouterClientImpl`, `CastTokenClientImpl`,
    and `WoodstockManager` eagerly, but Cast routing only builds a `MediaRouteSelector` string
    (`CastUtils.getCastV2AppId`, defaults `"F05C50C9"`); **no GMS `GoogleApiClient.connect()` blocks local start**.
  - Many GMS classes are ProGuard-obfuscated `com.google.android.gms.internal.zz*` referencing
    Play-services runtime binder internals (`IPackageStatsObserver`, hidden stubs, `zza$zza`). Prefer
    removing/stubbing unused GMS entry points in Phase 02 over compiling 2,248 obfuscated decompiled files.
- **GSF (`com.google.android.gsf.Gservices`):** queries `content://com.google.android.gsf.gservices`.
  Verified `Gservices.getString` returns the supplied default when `ContentResolver.query()` returns `null`
  (no GSF provider on AOSP emulator) — **safe offline**. Requires `<uses-permission android:name="com.google.android.providers.gsf.permission.READ_GSERVICES"/>` (normal permission; ignored if GSF absent).
- **Firebase (`com.google.firebase.appindexing`, `iid`):** 3 app files; `FirebaseJobService` declared in
  `:main` (`exported=false`, `BIND_JOB_SERVICE`). Not needed for local playback.
- **Internal Google UI / telemetry / protos (must keep or isolate):**
  - `com.google.wireless.android.skyjam.*`, `com.google.internal.play.music.*`, `logs.proto.*` (785 files):
    referenced pervasively by `MusicEventLogger`, `Store`, models, and `PlaybackServiceState`. **Keep
    generated Java + matching protobuf-lite runtime.**
  - `com.google.android.libraries.bind.*` (card list UI, 13 `R` imports) and `com.google.android.play.*`
    (Finsky image loader, `PlayCardView`, header layouts, 46 `R` imports, 38 app files): closed-source
    Google UI widgets heavily used by library/Now Playing layouts. **Must be compiled from repaired
    snapshot sources** (or replaced with plain `RecyclerView` views—too invasive for Phase 02).
  - `com.google.android.libraries.performance.primes` / `phenotype`: telemetry only; `PrimesPlugin` runs
    in `MusicApplication.registerPlugins()`. Can be no-op'd in Phase 02 if compilation cost is high.

---

## 5. Generated classes (`R`, `BuildConfig`, AutoValue, protobuf, AIDL)

- **`R.java`:** **41 checked-in files** (1 app `com.google.android.music.R` with 8,382 `int` fields across
  15 inner classes + 40 library `R.java` files). All must be **excluded** from compilation so AAPT2/AGP
  generates fresh IDs.
  - **320 app files** explicitly import `com.google.android.music.R` (plus same-package references).
  - Cross-package `R` imports: `android.support.v7.appcompat.R` (57), `com.google.android.play.R` (46),
    `com.google.android.libraries.bind.R` (13), `androidx.mediarouter.R` (9), `android.support.compat.R` (8),
    and 13 other single-digit library `R` imports.
  - Because all resources are merged into the single app `R`, references to `com.google.android.play.R.*`
    and `com.google.android.libraries.bind.R.*` (internal libs with no Maven AAR) must either be rewritten
    to `com.google.android.music.R.*` during staging or satisfied by generated local non-final `R` facades.
  - **0** hardcoded `0x7f......` resource IDs exist outside `R.java` (verified by audit), so regenerating
    IDs is safe once `public.xml` and checked-in `R.java` are removed.
- **`BuildConfig`:** no `BuildConfig.java` exists and **0 files reference `BuildConfig`** (ProGuard inlined
  all `BuildConfig.DEBUG` checks during Google's release build). No `buildConfigField` reconstruction is required.
- **AutoValue:** ~90+ `AutoValue_*` concrete classes + `C$AutoValue_*` abstract classes are checked in as
  plain Java. Compile them as source (**do not** add the AutoValue annotation processor, which would
  generate duplicate `AutoValue_*` classes). **1 rename bug** must be fixed during staging:
  `mix/AutoValue_MixDescriptor.java` extends `C$AutoValue_MixDescriptor`, but the file/class in
  `mix/C$$AutoValue_MixDescriptor.java` is named `C$$AutoValue_MixDescriptor`.
- **Protobuf-lite:** `GeneratedMessageLite` subclasses + `GeneratedExtensionRegistryLite$Loader` under
  `META-INF/services/`. Must pair with a compatible `protobuf-javalite` version (or repaired embedded
  runtime) matching `Internal.ProtobufList` / `newMessageInfo` signatures.
- **AIDL:** already compiled by Blaze into Java `Stub`/`Proxy` classes (no `.aidl` files needed).

---

## 6. Reflection, native code, assets, keystores, and embedded tokens

### Reflection
- `Class.forName("...")` with string literals: **55** sites (support-v4/v7 compat probing `FontFamily`,
  `ActivityThread`, `ThemedResourceCache`, `ICU`, optional `androidx.transition.FragmentTransitionSupport`,
  `androidx.work.impl.background.gcm.GcmScheduler`, etc.).
- `getMethod(...)`: **145** sites; `getDeclaredMethod(...)`: **54** sites (mostly support-v4/v7 compat shims
  and `android.support.multidex.MultiDex` secondary-DEX installer on API 14–19).
- Hidden API string reflection: `com.android.internal.view.menu.MenuBuilder` (`TextViewCompat`), `android.app.ActivityThread`, `libcore.icu.ICU`.
- **Implication:** keep ProGuard/R8 **disabled** (`minifyEnabled false`) for debug/recovery builds;
  do not enable resource shrinking. On API 28+, some reflection targets are greylisted (warnings or
  `NoSuchMethodException` caught by support libs); raising `minSdk` ≥ 24 later eliminates many compat paths.

### Native libraries / JNI
- **0 `.so` files** in the APK and **0 `System.loadLibrary` / `System.load` calls** anywhere in Java.
- 15 GMS Ads files contain `native` *type names* (e.g. `NativeAd`, `OnNativeAdLoadedListener`), **not** JNI
  `native` method modifiers. NDK is **not** required.

### Runtime assets & raw resources
| Path | Purpose | Offline local-playback need |
|---|---|---|
| `resources/assets/MusicClients.xml` | Client streaming profiles / transcoding parameters | Cloud streaming only (keep in `assets/` to avoid `getAssets().open` failures) |
| `resources/assets/config.xml` | Embedded config | Keep in `assets/` |
| `resources/assets/dial/certs/{sonos-root-ca.crt,sonos-root--ca-new.crt,README}` | DIAL / Sonos remote playback TLS trust anchors | Remote/DIAL only (keep byte-identical) |
| `resources/res/raw/licenses.html` | Open-source license screen (`LicenseActivity`) | Keep |
| `resources/res/raw/gtm_default_container_v1` | Google Tag Manager default macro container (extensionless filename) | Telemetry only; AAPT2 raw naming concern — see `04-resource-and-manifest-audit.md` §3.4 |
| `resources/com/google/api/client/googleapis/google.jks` | **70 public CA `trustedCertEntry` certificates**, JKS password `notasecret`, **0 private keys** | Orphaned upstream Google HTTP Client truststore (`SecurityUtils` was ProGuard-stripped; 0 references in Java). **Do not package** in app root/assets; not a signing key |

### Embedded production identifiers (do NOT rely on as credentials)
- **4 Google API keys** (`AIza…`) hardcoded in `MusicUrl.java` (2 keys), `YouTubeUtils.java` /
  `VideoPlayerActivity.java` (1 YouTube key), and GMS `ads/internal/config/Flags.java` (1 ads key).
- **1 Android Backup API key** in `<meta-data android:name="com.google.android.backup.api_key" .../>`
  in `AndroidManifest.xml`.
- **0 PEM private keys** and **0 OAuth client secrets** exist in the repo.
- All of the above are Google-owned production client IDs tied to Google's package + cert SHA-1; a
  re-signed debug APK cannot use them for authenticated Google APIs. Phase 02 should neutralize or gate
  cloud/YouTube/backup calls rather than attempting to authenticate with them.

---

## 7. Minimal dependency closure for offline local playback

For the Phase 03 goal (launch offline, browse local tracks, play/pause/stop through `playback2`):
1. **Required at compile/runtime:** Android framework API 29 + `org.apache.http.legacy` (compile);
   coherent Support-28 or pinned pre-2023 AndroidX UI/media/work set; Guava (exact API superset used by app);
   protobuf-javalite matching generated `com.google.internal.*` / `com.google.wireless.*` protos;
   `javax.inject:1`; internal UI widgets `com.google.android.libraries.bind` + `com.google.android.play`
   (from repaired snapshot); app `com.google.android.music.*` sources; `R` generated by AGP.
2. **Default local audio engine:** `MediaPlayerController` (`ConfigUtils.isExoPlayerEnabled()` defaults to
   `false` via `androidEnableExoPlayer` flag), wrapping `android.media.MediaPlayer`. ExoPlayer 1.x (128 files)
   is optional unless `PlayerType` pref / config selects `1`.
3. **Optional / disable-able for Phase 03:** GMS Ads/IMA, YouTube player, Cast/DIAL cloud-queue clients,
   GCM/Firebase app-indexing, Primes/Phenotype telemetry, Finsky DFE/Volley/OkHttp network stacks, ExoPlayer.
   Prefer **build-time exclusion + narrow no-op factories/plugins** (e.g. `PrimesPlugin`, `GcmPlugin`,
   `FirebaseIndexingFeaturePlugin`, audio ads via `Feature.isAudioAdsEnabled`) over repairing hundreds of
   obfuscated GMS `zz*` classes.
