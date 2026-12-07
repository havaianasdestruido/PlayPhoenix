package com.google.android.music.browse;

import android.app.Service;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.LayerDrawable;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.support.v4.media.MediaBrowserCompat;
import android.support.v4.media.MediaBrowserServiceCompat;
import android.support.v4.media.MediaDescriptionCompat;
import android.support.v4.media.session.MediaSessionCompat;
import com.google.android.music.Factory;
import com.google.android.music.Feature;
import com.google.android.music.R;
import com.google.android.music.accountsetup.AccountSetupManager;
import com.google.android.music.accountsetup.AccountSetupNotificationSender;
import com.google.android.music.activitymanagement.KeepOnManager;
import com.google.android.music.api.MediaSessionConstants;
import com.google.android.music.api.WhitelistManager;
import com.google.android.music.browse.MediaBrowserArtUtil;
import com.google.android.music.browse.config.ClientConfiguration;
import com.google.android.music.browse.config.ClientConfigurationManager;
import com.google.android.music.config.ConfigManager;
import com.google.android.music.eventlog.MessengerServiceHelper;
import com.google.android.music.eventlog.MusicEventLogger;
import com.google.android.music.keepon.KeepOnItemStateContentProviderRepository;
import com.google.android.music.keepon.KeepOnSongListToggleHelper;
import com.google.android.music.lifecycle.LifecycleLoggedBroadcastReceiver;
import com.google.android.music.lifecycle.LifecycleLoggedMediaBrowserService;
import com.google.android.music.log.Log;
import com.google.android.music.playback2.MusicPlaybackService;
import com.google.android.music.preferences.MusicPreferences;
import com.google.android.music.provider.repositories.AdaptiveHomeContentProviderRepository;
import com.google.android.music.search.SearchDocumentBuilder;
import com.google.android.music.store.MusicContent;
import com.google.android.music.sync.google.gcm.IntentUtils;
import com.google.android.music.utils.ColumnIndexableCursor;
import com.google.android.music.utils.DebugUtils;
import com.google.android.music.utils.MusicUtils;
import com.google.android.music.utils.async2.MusicExecutors;
import com.google.common.util.concurrent.ThreadFactoryBuilder;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
public class MediaBrowserService extends LifecycleLoggedMediaBrowserService {
    AccountSetupManager mAccountSetupManager;
    private Integer mBrowseIconSizePx;
    BrowserUtil mBrowserUtil;
    private LayerDrawable mCircleIconBg;
    ClientConfigurationManager mConfigurationManager;
    private BroadcastReceiver mContentChangeListener;
    AdaptiveHomeContentProviderRepository mContentProviderRepository;
    KeepOnManager mKeepOnManager;
    MusicEventLogger mMusicEventLogger;
    MusicPreferences mMusicPreferences;
    private PlaybackMessengerHelper mPlaybackMessenger;
    MediaBrowserSearchConverter mSearchResultConverter;
    private ConfigManager.Listener mTvClientConfigChangesHandler;
    WhitelistManager mWhitelistManager;
    private static final String TAG = MediaBrowserService.class.getSimpleName();
    private static final boolean LOGV = DebugUtils.isLoggable(DebugUtils.MusicTag.BROWSE);
    private final ExecutorService mExecutorService = MusicExecutors.newThreadPoolExecutorService(Runtime.getRuntime().availableProcessors(), new ThreadFactoryBuilder().setNameFormat("MediaBrowserService worker thread: %d").build());
    private BroadcastReceiver mSessionTokenListener = new LifecycleLoggedBroadcastReceiver() { // from class: com.google.android.music.browse.MediaBrowserService.1
        @Override // com.google.android.music.lifecycle.LifecycleLoggedBroadcastReceiver, android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            super.onReceive(context, intent);
            MediaSessionCompat.Token token = (MediaSessionCompat.Token) IntentUtils.getParcelable(intent, "mediaSessionToken");
            if (token != null) {
                if (MediaBrowserService.this.getSessionToken() != null) {
                    Log.w(MediaBrowserService.TAG, "MediaBrowserService already has a valid session token.");
                    return;
                } else {
                    MediaBrowserService.this.setSessionToken(token);
                    return;
                }
            }
            Log.e(MediaBrowserService.TAG, "Failed to retrieve session token! Playback control won't work!");
        }
    };
    private float mArtRatio = 1.0f;

    /* loaded from: classes.dex */
    private class PlaybackMessengerHelper extends MessengerServiceHelper<Bundle> {
        public PlaybackMessengerHelper(final MediaBrowserService this$0, Context context) {
            super(context);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.android.music.eventlog.MessengerServiceHelper
        public void populateMessage(Message message, Bundle bundle) {
            message.what = 1;
            message.setData(bundle);
        }

        @Override // com.google.android.music.eventlog.MessengerServiceHelper
        protected Class<? extends Service> getTargetService() {
            return MusicPlaybackService.class;
        }
    }

    @Override // com.google.android.music.lifecycle.LifecycleLoggedMediaBrowserService, android.support.v4.media.MediaBrowserServiceCompat, android.app.Service
    public void onCreate() {
        super.onCreate();
        injectDependencies();
        if (isTvUiMode(getResources())) {
            this.mArtRatio = 2.0f;
        }
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("com.google.android.music.mediasessiontokenresponse");
        registerReceiver(this.mSessionTokenListener, intentFilter);
        this.mPlaybackMessenger = new PlaybackMessengerHelper(this, this);
        Intent intent = new Intent("com.google.android.music.musicservicecommand.requestmediasessiontoken");
        intent.putExtra("com.google.android.music.UI_MODE", getUiMode(getResources()));
        Bundle bundle = new Bundle();
        bundle.putParcelable("intent", intent);
        this.mPlaybackMessenger.sendToMessengerService(bundle);
    }

    @Override // android.support.v4.media.MediaBrowserServiceCompat
    public MediaBrowserServiceCompat.BrowserRoot onGetRoot(String clientPkgName, int clientUid, Bundle bundle) {
        int uiMode;
        boolean z;
        boolean z2;
        Bundle bundle2;
        String str;
        String valueOf = String.valueOf(clientPkgName);
        logv(valueOf.length() != 0 ? "onGetRoot for: ".concat(valueOf) : new String("onGetRoot for: "));
        if (!this.mWhitelistManager.isWhitelistedForMediaBrowser(clientPkgName)) {
            this.mMusicEventLogger.logMediaBrowserAccessDeniedEvent(clientPkgName);
            String valueOf2 = String.valueOf(clientPkgName);
            logv(valueOf2.length() != 0 ? "Client not whitelisted: ".concat(valueOf2) : new String("Client not whitelisted: "));
            return null;
        }
        if ("com.google.android.projection.gearhead".equals(clientPkgName) && getUiMode(getResources()) != 3) {
            logv("Enforcing car UI mode.");
            uiMode = 3;
        } else {
            uiMode = getUiMode(getResources());
        }
        this.mMusicEventLogger.logMediaBrowserOnGetRootEvent(clientPkgName, bundle);
        int applicableStatus = getApplicableStatus();
        ClientConfiguration configuration = this.mConfigurationManager.getConfiguration(clientPkgName, applicableStatus);
        boolean z3 = false;
        if (bundle == null) {
            z = false;
            z2 = false;
        } else {
            z = bundle.getBoolean("android.service.media.extra.SUGGESTED", false);
            z2 = bundle.getBoolean("android.service.media.extra.RECENT", false);
            z3 = bundle.getBoolean(MediaSessionConstants.EXTRA_FITNESS_MODE_ROOT_HINT, false);
        }
        if (!this.mAccountSetupManager.isAccountSetupAlready() && !"com.android.bluetooth".equals(clientPkgName)) {
            String str2 = TAG;
            StringBuilder sb = new StringBuilder(38);
            sb.append("Running setup tasks,uiMode=");
            sb.append(uiMode);
            Log.i(str2, sb.toString());
            if (uiMode != 6) {
                this.mAccountSetupManager.runMediaStoreImportTask();
            }
            this.mAccountSetupManager.runAutoselectAccountTask();
        }
        if (isChangeUpdateRequested(bundle)) {
            registerContentChangeReceiver(uiMode);
        }
        if (z) {
            logv("Returning SUGGESTED root");
            String str3 = uiMode == 6 ? "com.google.android.music.suggested.watch" : "com.google.android.music.listennow";
            Bundle bundle3 = new Bundle();
            bundle3.putBoolean("android.service.media.extra.SUGGESTED", true);
            return getBrowserRootFromConfiguration(str3, applicableStatus, bundle3);
        } else if (z2) {
            logv("Returning RECENT root");
            Bundle bundle4 = new Bundle();
            bundle4.putBoolean("android.service.media.extra.RECENT", true);
            return getBrowserRootFromConfiguration("com.google.android.music.recents", applicableStatus, bundle4);
        } else if (!z3) {
            if (useEntityBrowseForRootContent(getApplicationContext(), clientPkgName)) {
                return new MediaBrowserServiceCompat.BrowserRoot(EntityBrowserSource.getRootMediaId(clientPkgName), null);
            }
            if (useInnerjamForRootContent(clientPkgName)) {
                logv("Returning innerjam root");
                return new MediaBrowserServiceCompat.BrowserRoot(InnerjamToMediaItemMapper.getInnerjamRootMediaId(clientPkgName, uiMode), null);
            } else if (configuration == null) {
                return getBrowserRootFromConfiguration(getPackageByUiModeType(uiMode), applicableStatus, null);
            } else {
                logv("Returning configured package root");
                if (uiMode == 3) {
                    bundle2 = createRootContentStyleExtras(configuration);
                } else {
                    bundle2 = null;
                }
                return configuration.getBrowserRoot(bundle2);
            }
        } else {
            if ("com.runtastic.android".equals(clientPkgName) || "com.runtastic.android.pro2".equals(clientPkgName)) {
                logv("Returning FITNESS RUNTASTIC root");
                str = "com.google.android.music.fitnessmode";
            } else {
                logv("Returning FITNESS root");
                str = "com.google.android.music.fitnessmode.original";
            }
            Bundle bundle5 = new Bundle();
            bundle5.putBoolean(MediaSessionConstants.EXTRA_FITNESS_MODE_ROOT_HINT, true);
            return getBrowserRootFromConfiguration(str, applicableStatus, bundle5);
        }
    }

    private MediaBrowserServiceCompat.BrowserRoot getBrowserRootFromConfiguration(String packageName, int applicableStatus, Bundle extras) {
        ClientConfiguration configuration = this.mConfigurationManager.getConfiguration(packageName, applicableStatus);
        if (LOGV) {
            StringBuilder sb = new StringBuilder(String.valueOf(packageName).length() + 42);
            sb.append("No config for package=");
            sb.append(packageName);
            sb.append(", status=");
            sb.append(applicableStatus);
            logv(sb.toString());
        }
        if (configuration != null) {
            return configuration.getBrowserRoot(extras);
        }
        return null;
    }

    private Bundle createRootContentStyleExtras(ClientConfiguration configForPackage) {
        Bundle bundle = new Bundle();
        bundle.putBoolean("android.media.browse.SEARCH_SUPPORTED", true);
        bundle.putBoolean("android.media.browse.CONTENT_STYLE_SUPPORTED", true);
        bundle.putInt("android.media.browse.CONTENT_STYLE_BROWSABLE_HINT", configForPackage.getRoot().getContentStyle());
        bundle.putInt("android.media.browse.CONTENT_STYLE_PLAYABLE_HINT", configForPackage.getRoot().getContentStyle());
        return bundle;
    }

    @Override // com.google.android.music.lifecycle.LifecycleLoggedMediaBrowserService, android.app.Service
    public void onDestroy() {
        unregisterReceiver(this.mSessionTokenListener);
        this.mPlaybackMessenger.destroy();
        BroadcastReceiver broadcastReceiver = this.mContentChangeListener;
        if (broadcastReceiver != null) {
            unregisterReceiver(broadcastReceiver);
        }
        this.mKeepOnManager.destroy();
        List<Runnable> shutdownNow = this.mExecutorService.shutdownNow();
        if (shutdownNow.size() > 0) {
            int size = shutdownNow.size();
            String valueOf = String.valueOf(shutdownNow);
            StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 44);
            sb.append("Terminated executor with ");
            sb.append(size);
            sb.append(" tasks: ");
            sb.append(valueOf);
            logv(sb.toString());
        }
        super.onDestroy();
    }

    @Override // android.support.v4.media.MediaBrowserServiceCompat
    public void onLoadChildren(final String id, final MediaBrowserServiceCompat.Result<List<MediaBrowserCompat.MediaItem>> listResult) {
        onLoadChildren(id, listResult, null);
    }

    @Override // android.support.v4.media.MediaBrowserServiceCompat
    public void onLoadChildren(final String id, final MediaBrowserServiceCompat.Result<List<MediaBrowserCompat.MediaItem>> listResult, final Bundle extras) {
        String bundleToString = DebugUtils.bundleToString(extras);
        StringBuilder sb = new StringBuilder(String.valueOf(id).length() + 38 + String.valueOf(bundleToString).length());
        sb.append("onLoadChildren, mediaId = ");
        sb.append(id);
        sb.append(", options = ");
        sb.append(bundleToString);
        logv(sb.toString());
        listResult.detach();
        if (hasContentProviderUri(id)) {
            final MediaId parseFromExportString = MediaId.parseFromExportString(id);
            if (parseFromExportString == null) {
                Log.e(TAG, "Failed to parse MediaId");
                listResult.sendResult(null);
                return;
            }
            MusicUtils.runAsync(new Runnable() { // from class: com.google.android.music.browse.MediaBrowserService.2
                @Override // java.lang.Runnable
                public void run() {
                    Bundle bundle = extras;
                    listResult.sendResult(BrowserUtil.combineSubscriptionResults(MediaBrowserService.this.mBrowserUtil.getItems(parseFromExportString.getTracksUri()), MediaBrowserService.this.mBrowserUtil.getAlbumItems(parseFromExportString.getAlbumsUri(), MediaBrowserService.this.mArtRatio), bundle != null && bundle.getBoolean("EXTRA_PROVIDE_CLUSTER_MAPPING")));
                }
            });
        } else if (id.startsWith("com.google.android.music.innerjam")) {
            MusicUtils.runAsync(new Runnable() { // from class: com.google.android.music.browse.MediaBrowserService.3
                @Override // java.lang.Runnable
                public void run() {
                    BrowserContent innerjamContent = MediaBrowserService.this.mBrowserUtil.getInnerjamContent(Uri.parse(id), MediaBrowserService.this.mArtRatio);
                    if (innerjamContent == null) {
                        listResult.sendResult(null);
                        return;
                    }
                    try {
                        listResult.sendResult(innerjamContent.getMediaItems());
                    } finally {
                        innerjamContent.releaseArtRequests();
                    }
                }
            });
        } else if (id.startsWith("com.google.android.music.entitybrowse")) {
            MusicUtils.runAsync(new Runnable() { // from class: com.google.android.music.browse.MediaBrowserService.4
                @Override // java.lang.Runnable
                public void run() {
                    Uri build = Uri.parse(id).buildUpon().appendQueryParameter("caller", MediaBrowserService.this.getPackageName()).build();
                    if (MediaBrowserService.LOGV) {
                        String str = MediaBrowserService.TAG;
                        String valueOf = String.valueOf(build);
                        StringBuilder sb2 = new StringBuilder(String.valueOf(valueOf).length() + 40);
                        sb2.append("Getting entity browser content by uri = ");
                        sb2.append(valueOf);
                        Log.d(str, sb2.toString());
                    }
                    BrowserContent entityBrowserContent = MediaBrowserService.this.mBrowserUtil.getEntityBrowserContent(build, MediaBrowserService.this.mArtRatio);
                    if (entityBrowserContent == null) {
                        listResult.sendResult(Collections.EMPTY_LIST);
                        return;
                    }
                    try {
                        listResult.sendResult(entityBrowserContent.getMediaItems());
                    } finally {
                        entityBrowserContent.releaseArtRequests();
                    }
                }
            });
        } else {
            final Uri uriFromClientConfiguration = ClientConfiguration.getUriFromClientConfiguration(id);
            if (uriFromClientConfiguration == null) {
                Log.e(TAG, "Failed to load children. ClientConfiguration is null");
                listResult.sendResult(null);
                return;
            }
            final String packageFromClientConfiguration = ClientConfiguration.getPackageFromClientConfiguration(id);
            final ClientConfiguration configuration = this.mConfigurationManager.getConfiguration(packageFromClientConfiguration, getApplicableStatus());
            if (configuration != null) {
                MusicUtils.runAsync(new Runnable() { // from class: com.google.android.music.browse.MediaBrowserService.5
                    @Override // java.lang.Runnable
                    public void run() {
                        BrowserContent browserContent = MediaBrowserService.this.getBrowserContent(configuration.getItemById(packageFromClientConfiguration, uriFromClientConfiguration), uriFromClientConfiguration, configuration.includeTracks(), configuration.includeArt(), configuration.hideEmptyFolders(), configuration.canPlayFolders());
                        try {
                            listResult.sendResult(browserContent.getMediaItems());
                        } finally {
                            browserContent.releaseArtRequests();
                        }
                    }
                });
                return;
            }
            String str = TAG;
            String valueOf = String.valueOf(packageFromClientConfiguration);
            Log.e(str, valueOf.length() != 0 ? "No client configuration registered for ".concat(valueOf) : new String("No client configuration registered for "));
        }
    }

    @Override // android.support.v4.media.MediaBrowserServiceCompat
    public void onLoadItem(String itemId, final MediaBrowserServiceCompat.Result<MediaBrowserCompat.MediaItem> result) {
        String valueOf = String.valueOf(itemId);
        logv(valueOf.length() != 0 ? "onLoadItem ".concat(valueOf) : new String("onLoadItem "));
        final MediaId parseFromExportString = MediaId.parseFromExportString(itemId);
        if (parseFromExportString != null) {
            result.detach();
            MusicUtils.runAsync(new Runnable() { // from class: com.google.android.music.browse.MediaBrowserService.6
                @Override // java.lang.Runnable
                public void run() {
                    BrowserContent mediaItem = MediaBrowserService.this.mBrowserUtil.getMediaItem(parseFromExportString, true, MediaBrowserService.this.mArtRatio);
                    if (mediaItem == null || mediaItem.getMediaItems().isEmpty()) {
                        result.sendResult(null);
                        return;
                    }
                    try {
                        result.sendResult(mediaItem.getMediaItems().get(0));
                    } finally {
                        mediaItem.releaseArtRequests();
                    }
                }
            });
            return;
        }
        result.sendResult(null);
    }

    @Override // android.support.v4.media.MediaBrowserServiceCompat
    public void onSearch(final String query, final Bundle extras, final MediaBrowserServiceCompat.Result<List<MediaBrowserCompat.MediaItem>> result) {
        final int i;
        result.detach();
        final boolean z = extras != null && extras.getBoolean("EXTRA_PROVIDE_CLUSTER_MAPPING");
        if (Feature.isAutoMediaApiEnabled(getApplicationContext()) && getUiMode(getResources()) == 3) {
            i = 5;
        } else if (extras != null) {
            i = extras.getInt("com.google.android.music.EXTRA_SEARCH_RESULT_LIMIT", -1);
        } else {
            i = -1;
        }
        final Uri clusteredSearchUri = MusicContent.Search.getClusteredSearchUri(query, 15000);
        String valueOf = String.valueOf(clusteredSearchUri);
        StringBuilder sb = new StringBuilder(String.valueOf(query).length() + 57 + String.valueOf(valueOf).length());
        sb.append("onSearch, query = ");
        sb.append(query);
        sb.append(", provideClusterMapping = ");
        sb.append(z);
        sb.append(", uri = ");
        sb.append(valueOf);
        logv(sb.toString());
        MusicUtils.query(getApplicationContext(), clusteredSearchUri, SearchDocumentBuilder.CURSOR_COLUMNS, null, null, null, false, true, new MusicUtils.QueryCallback(this, clusteredSearchUri, result, z, i) { // from class: com.google.android.music.browse.MediaBrowserService$$Lambda$0
            private final MediaBrowserService arg$1;
            private final Uri arg$2;
            private final MediaBrowserServiceCompat.Result arg$3;
            private final boolean arg$4;
            private final int arg$5;

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.arg$1 = MediaBrowserService.this;
                this.arg$2 = clusteredSearchUri;
                this.arg$3 = result;
                this.arg$4 = z;
                this.arg$5 = i;
            }

            @Override // com.google.android.music.utils.MusicUtils.QueryCallback
            public void onQueryComplete(ColumnIndexableCursor columnIndexableCursor) {
                this.arg$1.lambda$onSearch$0$MediaBrowserService(this.arg$2, this.arg$3, this.arg$4, this.arg$5, columnIndexableCursor);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void lambda$onSearch$0$MediaBrowserService(Uri uri, MediaBrowserServiceCompat.Result result, boolean z, int i, ColumnIndexableCursor columnIndexableCursor) {
        if (columnIndexableCursor == null) {
            if (LOGV) {
                String str = TAG;
                String valueOf = String.valueOf(uri);
                StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 39);
                sb.append("onQueryComplete, Cursor is null! Uri = ");
                sb.append(valueOf);
                Log.d(str, sb.toString());
            }
            result.sendResult(Collections.emptyList());
            return;
        }
        if (LOGV) {
            String str2 = TAG;
            String valueOf2 = String.valueOf(uri);
            StringBuilder sb2 = new StringBuilder(String.valueOf(valueOf2).length() + 43);
            sb2.append("onQueryComplete, Convert cursor with Uri = ");
            sb2.append(valueOf2);
            Log.d(str2, sb2.toString());
        }
        result.sendResult(this.mSearchResultConverter.convert(columnIndexableCursor, z, i));
    }

    private void injectDependencies() {
        if (this.mConfigurationManager == null) {
            this.mConfigurationManager = new ClientConfigurationManager(getResources().getXml(R.xml.browse_configuration));
        }
        if (this.mMusicPreferences == null) {
            this.mMusicPreferences = Factory.getMusicPreferences(this);
        }
        if (this.mContentProviderRepository == null) {
            this.mContentProviderRepository = new AdaptiveHomeContentProviderRepository(this);
        }
        if (this.mKeepOnManager == null) {
            this.mKeepOnManager = new KeepOnManager(this, Factory.getNetworkPolicyMonitor(this), new KeepOnItemStateContentProviderRepository(this), new KeepOnSongListToggleHelper(), this.mMusicPreferences, new Handler(Looper.getMainLooper()));
        }
        if (this.mBrowserUtil == null) {
            this.mBrowserUtil = new BrowserUtil(this, this.mKeepOnManager, this.mMusicPreferences, this.mContentProviderRepository, Factory.getEntityBrowserCache(getApplicationContext()));
        }
        if (this.mWhitelistManager == null) {
            this.mWhitelistManager = new WhitelistManager(this);
        }
        if (this.mMusicEventLogger == null) {
            this.mMusicEventLogger = Factory.getMusicEventLogger(this);
        }
        if (this.mAccountSetupManager == null) {
            this.mAccountSetupManager = new AccountSetupManager(this, null, new AccountSetupNotificationSender(this), Factory.getMediaStoreImportHelper(this), this.mMusicPreferences);
        }
        if (this.mSearchResultConverter == null) {
            this.mSearchResultConverter = new MediaBrowserSearchConverter(getApplicationContext());
        }
    }

    private boolean hasContentProviderUri(String id) {
        MediaId parseFromExportString = MediaId.parseFromExportString(id);
        if (parseFromExportString == null) {
            return false;
        }
        return validateContentUri(parseFromExportString.getTracksUri()) || validateContentUri(parseFromExportString.getAlbumsUri());
    }

    private static boolean validateContentUri(final Uri uri) {
        return uri != null && MediaSessionConstants.AUDIO_PREVIEW_CONTENT.equals(uri.getScheme()) && "com.google.android.music.MusicContent".equals(uri.getAuthority());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public BrowserContent getBrowserContent(final ClientConfiguration.BrowseItem item, final Uri configUri, final boolean includeTracks, final boolean includeArt, final boolean hideEmptyFolders, final boolean canPlayFolders) {
        if (!item.getContent().isEmpty()) {
            return this.mBrowserUtil.retrieveContent(item.getContent(), configUri, includeTracks, includeArt, this.mArtRatio);
        }
        if (!item.getItems().isEmpty()) {
            final List synchronizedList = Collections.synchronizedList(new ArrayList());
            boolean canAccessSituations = canAccessSituations();
            final CountDownLatch countDownLatch = new CountDownLatch(item.getItems().size());
            for (final ClientConfiguration.BrowseItem browseItem : item.getItems()) {
                if (shouldSkip(browseItem, configUri, canAccessSituations)) {
                    if (LOGV) {
                        String str = TAG;
                        String valueOf = String.valueOf(browseItem.getId());
                        Log.d(str, valueOf.length() != 0 ? "Skip BrowseItem with ID = ".concat(valueOf) : new String("Skip BrowseItem with ID = "));
                    }
                    countDownLatch.countDown();
                } else {
                    int displayResourceId = browseItem.getDisplayResourceId();
                    String string = getString(displayResourceId);
                    if (displayResourceId == R.string.top_menu_radio && this.mMusicPreferences.displayRadioAsInstantMix()) {
                        string = getString(R.string.top_menu_instant_mixes);
                    }
                    MediaBrowserArtUtil.ConfigData resolveConfig = MediaBrowserArtUtil.resolveConfig(browseItem.getId());
                    int iconId = resolveConfig.iconId();
                    Bundle bundle = new Bundle();
                    bundle.putInt(MediaSessionConstants.EXTRA_BT_FOLDER_TYPE_HINT, resolveConfig.folderType());
                    if (isAutoUiMode(getResources())) {
                        bundle.putInt("android.media.browse.CONTENT_STYLE_BROWSABLE_HINT", browseItem.getContentStyle());
                        bundle.putInt("android.media.browse.CONTENT_STYLE_PLAYABLE_HINT", browseItem.getContentStyle());
                    }
                    MediaDescriptionCompat.Builder extras = new MediaDescriptionCompat.Builder().setTitle(string).setMediaId(browseItem.getFullId()).setExtras(bundle);
                    boolean isTopLevelIconForTv = isTopLevelIconForTv(browseItem.getId());
                    if (iconId != 0) {
                        Resources resources = getResources();
                        if (this.mBrowseIconSizePx == null) {
                            this.mBrowseIconSizePx = Integer.valueOf(resources.getDimensionPixelSize(R.dimen.mbs_browse_icon_size));
                        }
                        if (isWatch() && this.mCircleIconBg == null) {
                            this.mCircleIconBg = (LayerDrawable) resources.getDrawable(R.drawable.mbs_browse_icon_bg_watch, null);
                        }
                        Bitmap bitmapByResourceId = MediaBrowserArtUtil.getBitmapByResourceId(this, iconId, getUiMode(getResources()), this.mBrowseIconSizePx, this.mCircleIconBg, isTopLevelIconForTv);
                        if (bitmapByResourceId != null) {
                            extras.setIconBitmap(bitmapByResourceId);
                        }
                    }
                    int i = 1;
                    if (canPlayFolders && isPlayableFolder(browseItem)) {
                        i = 3;
                    }
                    MediaDescriptionCompat build = extras.build();
                    MediaItemExtras.addMediaType(build, resolveConfig.mediaItemType());
                    final MediaBrowserCompat.MediaItem createMediaItem = BrowserUtil.createMediaItem(build, i);
                    if (LOGV) {
                        String str2 = TAG;
                        String valueOf2 = String.valueOf(createMediaItem);
                        StringBuilder sb = new StringBuilder(String.valueOf(valueOf2).length() + 23);
                        sb.append("Adding new MediaItem = ");
                        sb.append(valueOf2);
                        Log.d(str2, sb.toString());
                    }
                    synchronizedList.add(createMediaItem);
                    if (hideEmptyFolders) {
                        this.mExecutorService.execute(new Runnable() { // from class: com.google.android.music.browse.MediaBrowserService.7
                            @Override // java.lang.Runnable
                            public void run() {
                                if (MediaBrowserService.this.isEmpty(browseItem, configUri)) {
                                    if (MediaBrowserService.LOGV) {
                                        String str3 = MediaBrowserService.TAG;
                                        String id = browseItem.getId();
                                        StringBuilder sb2 = new StringBuilder(String.valueOf(id).length() + 38);
                                        sb2.append("Not displaying '");
                                        sb2.append(id);
                                        sb2.append("' because it is empty.");
                                        Log.v(str3, sb2.toString());
                                    }
                                    synchronizedList.remove(createMediaItem);
                                }
                                countDownLatch.countDown();
                            }
                        });
                    } else {
                        countDownLatch.countDown();
                    }
                }
            }
            try {
                countDownLatch.await(20L, TimeUnit.SECONDS);
            } catch (InterruptedException e) {
                Log.w(TAG, "shouldSkip interrupted. Empty folders may be returned.");
                ThrowableExtension.printStackTrace(e);
            }
            return new BrowserContent(synchronizedList);
        }
        return new BrowserContent(Collections.EMPTY_LIST);
    }

    boolean shouldSkip(ClientConfiguration.BrowseItem child, Uri configUri, boolean canAccessSituations) {
        if (child == null) {
            return false;
        }
        if (child.getDisplayResourceId() == 0) {
            Log.w(TAG, "Display name is not set or invalid! skipping...");
            return true;
        }
        String id = child.getId();
        char c = 65535;
        switch (id.hashCode()) {
            case -1719598202:
                if (id.equals("driving_situation")) {
                    c = 2;
                    break;
                }
                break;
            case 3208415:
                if (id.equals("home")) {
                    c = 0;
                    break;
                }
                break;
            case 227593663:
                if (id.equals("working_out_situation")) {
                    c = 1;
                    break;
                }
                break;
            case 2042219538:
                if (id.equals("podcast_series")) {
                    c = 3;
                    break;
                }
                break;
        }
        if (c != 0) {
            if (c != 1) {
                if (c != 2) {
                    return c == 3 && !this.mMusicPreferences.shouldShowPodcastsInHomeMenu();
                }
                return !canAccessSituations;
            } else if ("com.google.android.music.fitnessmode".equals(ClientConfiguration.getPackageFromClientConfigurationUri(configUri))) {
                return this.mMusicPreferences.isDownloadedOnlyMode() || !this.mMusicPreferences.isNautilusEnabled();
            } else {
                return !canAccessSituations;
            }
        } else if (!child.getFullId().startsWith("com.google.android.music.entitybrowse")) {
            return false;
        } else {
            boolean isNautilusOrWoodstockUser = this.mMusicPreferences.isNautilusOrWoodstockUser();
            boolean isTvUiMode = isTvUiMode(getResources());
            if (isTvUiMode && this.mTvClientConfigChangesHandler != null) {
                Factory.getConfigManager(getApplicationContext()).removeListener(this.mTvClientConfigChangesHandler);
                this.mTvClientConfigChangesHandler = null;
            }
            if (isNautilusOrWoodstockUser) {
                return false;
            }
            Log.d(TAG, "Home content is not allowed!");
            if (isTvUiMode) {
                this.mTvClientConfigChangesHandler = new TvClientConfigChangesHandler(configUri);
                Factory.getConfigManager(getApplicationContext()).addListener(this.mTvClientConfigChangesHandler);
            }
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isEmpty(ClientConfiguration.BrowseItem item, Uri configUri) {
        boolean canAccessSituations = canAccessSituations();
        if (!item.getContent().isEmpty()) {
            return this.mBrowserUtil.isEmpty(item.getContent(), configUri, canAccessSituations);
        }
        if (!item.getItems().isEmpty()) {
            for (ClientConfiguration.BrowseItem browseItem : item.getItems()) {
                if (!shouldSkip(browseItem, configUri, canAccessSituations) && !isEmpty(browseItem, configUri)) {
                    return false;
                }
            }
            return true;
        }
        return true;
    }

    private boolean canAccessSituations() {
        boolean z = !this.mMusicPreferences.isDownloadedOnlyMode() && this.mMusicPreferences.isNautilusOrWoodstockUser();
        if (!z && LOGV) {
            Log.v(TAG, "No situation radio stations available for this user.");
        }
        return z;
    }

    private boolean useInnerjamForRootContent(String pkgName) {
        return Feature.get().isAdaptiveHomeForCeDevicesEnabled() && this.mWhitelistManager.isWhitelistedForInnerjamInMediaBrowser(pkgName);
    }

    private boolean useEntityBrowseForRootContent(Context context, String pkgName) {
        return Feature.get().isEntityBrowserEnabled(context) && this.mWhitelistManager.isWhiteListedForEntityBrowser(pkgName);
    }

    private boolean isPlayableFolder(ClientConfiguration.BrowseItem item) {
        char c;
        String id = item.getId();
        int hashCode = id.hashCode();
        if (hashCode != 874228830) {
            if (hashCode == 1082295672 && id.equals("recents")) {
                c = 1;
            }
            c = 65535;
        } else {
            if (id.equals("listen_now")) {
                c = 0;
            }
            c = 65535;
        }
        return c == 0 || c == 1;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    private boolean isTopLevelIconForTv(String id) {
        char c;
        switch (id.hashCode()) {
            case -1415163932:
                if (id.equals("albums")) {
                    c = 1;
                    break;
                }
                c = 65535;
                break;
            case -732362228:
                if (id.equals("artists")) {
                    c = 0;
                    break;
                }
                c = 65535;
                break;
            case 108270587:
                if (id.equals("radio")) {
                    c = 3;
                    break;
                }
                c = 65535;
                break;
            case 1816596733:
                if (id.equals("allsongs")) {
                    c = 4;
                    break;
                }
                c = 65535;
                break;
            case 1879474642:
                if (id.equals("playlist")) {
                    c = 2;
                    break;
                }
                c = 65535;
                break;
            default:
                c = 65535;
                break;
        }
        return c == 0 || c == 1 || c == 2 || c == 3 || c == 4;
    }

    private int getApplicableStatus() {
        int i;
        if (!this.mMusicPreferences.shouldShowConciergeListenNow()) {
            i = 0;
        } else {
            i = 1;
        }
        if (this.mMusicPreferences.isNautilusEnabled()) {
            return i | 2;
        }
        return i;
    }

    private boolean isWatch() {
        return getUiMode(getResources()) == 6;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void logv(String s) {
        if (LOGV) {
            Log.v(TAG, s);
        }
    }

    private String getPackageByUiModeType(int uiModeType) {
        if (uiModeType == 3) {
            logv("Returning CAR root");
            return "com.google.android.music.uimodetype.car";
        } else if (uiModeType == 4) {
            logv("Returning TV root");
            return "com.google.android.music.uimodetype.tv";
        } else if (uiModeType == 6) {
            logv("Returning WATCH root");
            return "com.google.android.music.uimodetype.watch";
        } else {
            logv("Returning GENERIC root");
            return "com.google.android.music.generic";
        }
    }

    private boolean isChangeUpdateRequested(Bundle bundle) {
        return bundle != null && bundle.getBoolean(MediaSessionConstants.EXTRA_REQUEST_UPDATES, false);
    }

    private void registerContentChangeReceiver(int uiMode) {
        if (this.mContentChangeListener == null) {
            IntentFilter intentFilter = new IntentFilter("com.google.android.play.CONTENT_UPDATE");
            ContentChangeReceiver contentChangeReceiver = new ContentChangeReceiver(this, getPackageByUiModeType(uiMode));
            this.mContentChangeListener = contentChangeReceiver;
            registerReceiver(contentChangeReceiver, intentFilter);
        }
    }

    public static boolean isTvUiMode(final Resources resources) {
        return getUiMode(resources) == 4;
    }

    public static boolean isAutoUiMode(final Resources resources) {
        return getUiMode(resources) == 3;
    }

    private static int getUiMode(Resources resources) {
        return resources.getConfiguration().uiMode & 15;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class ContentChangeReceiver extends LifecycleLoggedBroadcastReceiver {
        private static final String[] MY_LIBRARY_CHILDREN = {"playlist", "radio", "artists", "albums", "allsongs"};
        private final MediaBrowserService mMediaBrowserService;
        private final Collection<String> mPathsToNotify;

        ContentChangeReceiver(MediaBrowserService mediaBrowserService, String basePackage) {
            this.mMediaBrowserService = mediaBrowserService;
            this.mPathsToNotify = buildPaths(basePackage);
        }

        private Collection<String> buildPaths(String packageName) {
            String[] strArr;
            ArrayList arrayList = new ArrayList();
            String valueOf = String.valueOf(packageName);
            String valueOf2 = String.valueOf("/root/recents");
            arrayList.add(valueOf2.length() != 0 ? valueOf.concat(valueOf2) : new String(valueOf));
            String valueOf3 = String.valueOf(packageName);
            String valueOf4 = String.valueOf("/root/my_library");
            String concat = valueOf4.length() != 0 ? valueOf3.concat(valueOf4) : new String(valueOf3);
            arrayList.add(concat);
            arrayList.add("com.google.android.music.entitybrowse/home");
            for (String str : MY_LIBRARY_CHILDREN) {
                StringBuilder sb = new StringBuilder(String.valueOf(concat).length() + 1 + String.valueOf(str).length());
                sb.append(concat);
                sb.append("/");
                sb.append(str);
                arrayList.add(sb.toString());
            }
            return arrayList;
        }

        @Override // com.google.android.music.lifecycle.LifecycleLoggedBroadcastReceiver, android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            super.onReceive(context, intent);
            if ("com.google.android.play.CONTENT_UPDATE".equals(intent.getAction())) {
                MediaBrowserService.logv("Sending content change notification.");
                for (String str : this.mPathsToNotify) {
                    this.mMediaBrowserService.notifyChildrenChanged(str);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public final class TvClientConfigChangesHandler implements ConfigManager.Listener {
        private final Uri mParentUri;

        public TvClientConfigChangesHandler(final Uri parentUri) {
            this.mParentUri = parentUri;
        }

        @Override // com.google.android.music.config.ConfigManager.Listener
        public void onSet(int namespace, String name) {
            if ("NautilusTimestampMillisec".equals(name)) {
                Log.d(MediaBrowserService.TAG, "User's Nautilus state changed. Retrieve root!");
                Uri uri = this.mParentUri;
                if (uri == null) {
                    Log.w(MediaBrowserService.TAG, "Cannot retrieve root content for TV client! Id is empty!");
                } else {
                    MediaBrowserService.this.notifyChildrenChanged(uri.toString());
                }
            }
        }

        @Override // com.google.android.music.config.ConfigManager.Listener
        public void onDelete(int namespace, String name) {
        }

        @Override // com.google.android.music.config.ConfigManager.Listener
        public void onDeleteAll(int namespace) {
        }

        @Override // com.google.android.music.config.ConfigManager.Listener
        public void onSync(int namespace) {
        }
    }
}
