package com.google.android.music.sync.google;

import android.accounts.Account;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.content.SyncResult;
import android.database.ContentObserver;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.EventLog;
import com.google.android.gsf.Gservices;
import com.google.android.music.Factory;
import com.google.android.music.api.PublicContentProviderConstants;
import com.google.android.music.cloudclient.LegacyJsonUtils;
import com.google.android.music.lifecycle.LifecycleLogHelper;
import com.google.android.music.lifecycle.LifecycleLoggable;
import com.google.android.music.log.Log;
import com.google.android.music.nano.MusicMetadataSyncState;
import com.google.android.music.preferences.MusicPreferences;
import com.google.android.music.store.BlacklistItemsManager;
import com.google.android.music.store.DatabaseWrapper;
import com.google.android.music.store.KeepOnUpdater;
import com.google.android.music.store.MediaStoreImporter;
import com.google.android.music.store.MusicContent;
import com.google.android.music.store.RecentItemsManager;
import com.google.android.music.store.Store;
import com.google.android.music.sync.api.MusicApiClient;
import com.google.android.music.sync.common.AbstractSyncAdapter;
import com.google.android.music.sync.common.AuthInfo;
import com.google.android.music.sync.common.DownstreamMerger;
import com.google.android.music.sync.common.DownstreamReader;
import com.google.android.music.sync.common.HardSyncException;
import com.google.android.music.sync.common.ProviderException;
import com.google.android.music.sync.common.SoftSyncException;
import com.google.android.music.sync.common.UpstreamReader;
import com.google.android.music.sync.common.UpstreamSender;
import com.google.android.music.sync.google.MusicSyncPolicy;
import com.google.android.music.sync.google.model.SyncHint;
import com.google.android.music.utils.ApplicationCacheManager;
import com.google.android.music.utils.ConfigUtils;
import com.google.android.music.utils.DebugUtils;
import com.google.android.music.utils.ImplicitBroadcastUtil;
import com.google.android.music.utils.MusicUtils;
import com.google.android.music.utils.async.AsyncWorkers;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes2.dex */
public class MusicSyncAdapter extends AbstractSyncAdapter implements LifecycleLoggable {
    static final long NEW_PURCHASED_NOTIFICATION_TIME_MS = TimeUnit.HOURS.toMillis(5);
    private final boolean LOGV;
    private final ApplicationCacheManager mApplicationCacheManager;
    private long mInitialBlacklistItemVersion;
    private long mInitialPlaylistEntryVersion;
    private long mInitialPlaylistVersion;
    private String mInitialPodcastEpisodeToken;
    private String mInitialPodcastSeriesToken;
    private long mInitialRadioStationVersion;
    private long mInitialTrackVersion;
    private MusicApiClient mMusicApiClient;
    private final SyncNotificationHandler mSyncNotificationHandler;

    /* loaded from: classes2.dex */
    public static abstract class DownstreamState {
        protected Feed mFeed;

        /* loaded from: classes2.dex */
        public enum Feed {
            TRACKS,
            PLAYLISTS,
            PLENTRIES,
            RADIO_STATIONS,
            CONFIG,
            SOUND_SEARCH,
            BLACKLIST_ITEMS,
            CLOUD_QUEUE,
            PODCAST_EPISODES,
            PODCAST_SERIES
        }

        public abstract void onDoneWithFeed();

        public Feed getNextFeedToSync() {
            return this.mFeed;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public static class TickledDownstreamState extends DownstreamState {
        public TickledDownstreamState(DownstreamState.Feed feed) {
            switch (AnonymousClass3.$SwitchMap$com$google$android$music$sync$google$MusicSyncAdapter$DownstreamState$Feed[feed.ordinal()]) {
                case 1:
                    this.mFeed = DownstreamState.Feed.TRACKS;
                    return;
                case 2:
                case 3:
                    this.mFeed = DownstreamState.Feed.PLAYLISTS;
                    return;
                case 4:
                    this.mFeed = DownstreamState.Feed.RADIO_STATIONS;
                    return;
                case 5:
                    this.mFeed = DownstreamState.Feed.CONFIG;
                    return;
                case 6:
                    this.mFeed = DownstreamState.Feed.SOUND_SEARCH;
                    return;
                case 7:
                    this.mFeed = DownstreamState.Feed.BLACKLIST_ITEMS;
                    return;
                case 8:
                    this.mFeed = DownstreamState.Feed.CLOUD_QUEUE;
                    return;
                case 9:
                    this.mFeed = DownstreamState.Feed.PODCAST_SERIES;
                    return;
                case 10:
                    this.mFeed = DownstreamState.Feed.PODCAST_EPISODES;
                    return;
                default:
                    return;
            }
        }

        @Override // com.google.android.music.sync.google.MusicSyncAdapter.DownstreamState
        public void onDoneWithFeed() {
            if (this.mFeed == DownstreamState.Feed.PLAYLISTS) {
                this.mFeed = DownstreamState.Feed.PLENTRIES;
            } else {
                this.mFeed = null;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.music.sync.google.MusicSyncAdapter$3  reason: invalid class name */
    /* loaded from: classes2.dex */
    public static /* synthetic */ class AnonymousClass3 {
        static final /* synthetic */ int[] $SwitchMap$com$google$android$music$sync$google$MusicSyncAdapter$DownstreamState$Feed;

        static {
            int[] iArr = new int[DownstreamState.Feed.values().length];
            $SwitchMap$com$google$android$music$sync$google$MusicSyncAdapter$DownstreamState$Feed = iArr;
            try {
                iArr[DownstreamState.Feed.TRACKS.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                $SwitchMap$com$google$android$music$sync$google$MusicSyncAdapter$DownstreamState$Feed[DownstreamState.Feed.PLAYLISTS.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                $SwitchMap$com$google$android$music$sync$google$MusicSyncAdapter$DownstreamState$Feed[DownstreamState.Feed.PLENTRIES.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            try {
                $SwitchMap$com$google$android$music$sync$google$MusicSyncAdapter$DownstreamState$Feed[DownstreamState.Feed.RADIO_STATIONS.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
            }
            try {
                $SwitchMap$com$google$android$music$sync$google$MusicSyncAdapter$DownstreamState$Feed[DownstreamState.Feed.CONFIG.ordinal()] = 5;
            } catch (NoSuchFieldError e5) {
            }
            try {
                $SwitchMap$com$google$android$music$sync$google$MusicSyncAdapter$DownstreamState$Feed[DownstreamState.Feed.SOUND_SEARCH.ordinal()] = 6;
            } catch (NoSuchFieldError e6) {
            }
            try {
                $SwitchMap$com$google$android$music$sync$google$MusicSyncAdapter$DownstreamState$Feed[DownstreamState.Feed.BLACKLIST_ITEMS.ordinal()] = 7;
            } catch (NoSuchFieldError e7) {
            }
            try {
                $SwitchMap$com$google$android$music$sync$google$MusicSyncAdapter$DownstreamState$Feed[DownstreamState.Feed.CLOUD_QUEUE.ordinal()] = 8;
            } catch (NoSuchFieldError e8) {
            }
            try {
                $SwitchMap$com$google$android$music$sync$google$MusicSyncAdapter$DownstreamState$Feed[DownstreamState.Feed.PODCAST_SERIES.ordinal()] = 9;
            } catch (NoSuchFieldError e9) {
            }
            try {
                $SwitchMap$com$google$android$music$sync$google$MusicSyncAdapter$DownstreamState$Feed[DownstreamState.Feed.PODCAST_EPISODES.ordinal()] = 10;
            } catch (NoSuchFieldError e10) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public static class AllFeedsDownstreamState extends DownstreamState {
        Context mContext;
        List<DownstreamState.Feed> mFeeds = new ArrayList();
        int mFeedsIndex = 0;
        boolean mIgnoreIsUserActive;
        boolean mIsManual;

        public AllFeedsDownstreamState(Context context, boolean isManual, boolean ignoreIsUserActive) {
            this.mContext = context;
            this.mIsManual = isManual;
            this.mIgnoreIsUserActive = ignoreIsUserActive;
            this.mFeed = DownstreamState.Feed.CONFIG;
        }

        @Override // com.google.android.music.sync.google.MusicSyncAdapter.DownstreamState
        public void onDoneWithFeed() {
            if (this.mFeeds.isEmpty()) {
                Object obj = new Object();
                try {
                    MusicSyncPolicy.MusicSyncPolicyContext createMusicSyncPolicyContext = MusicSyncPolicy.createMusicSyncPolicyContext(this.mContext, MusicPreferences.getMusicPreferences(this.mContext, obj), this.mIgnoreIsUserActive);
                    MusicPreferences.releaseMusicPreferences(obj);
                    MusicSyncPolicy musicSyncPolicy = new MusicSyncPolicy(createMusicSyncPolicyContext);
                    if (this.mIsManual || musicSyncPolicy.canSyncTracks()) {
                        this.mFeeds.add(DownstreamState.Feed.TRACKS);
                    }
                    if (this.mIsManual || musicSyncPolicy.canSyncPlaylists()) {
                        this.mFeeds.add(DownstreamState.Feed.PLAYLISTS);
                    }
                    if (this.mIsManual || musicSyncPolicy.canSyncPlaylistEntries()) {
                        this.mFeeds.add(DownstreamState.Feed.PLENTRIES);
                    }
                    if (this.mIsManual || musicSyncPolicy.canSyncRadioStations()) {
                        this.mFeeds.add(DownstreamState.Feed.RADIO_STATIONS);
                    }
                    if (this.mIsManual || musicSyncPolicy.canSyncDismissedItems()) {
                        this.mFeeds.add(DownstreamState.Feed.BLACKLIST_ITEMS);
                    }
                    if (this.mIsManual || musicSyncPolicy.canSyncCloudQueue()) {
                        this.mFeeds.add(DownstreamState.Feed.CLOUD_QUEUE);
                    }
                    if (createMusicSyncPolicyContext.isPodcastsEnabled() && (this.mIsManual || musicSyncPolicy.canSyncPodcastEpisodes())) {
                        this.mFeeds.add(DownstreamState.Feed.PODCAST_EPISODES);
                    }
                    if (createMusicSyncPolicyContext.isPodcastsEnabled() && (this.mIsManual || musicSyncPolicy.canSyncPodcastSeries())) {
                        this.mFeeds.add(DownstreamState.Feed.PODCAST_SERIES);
                    }
                } catch (Throwable th) {
                    MusicPreferences.releaseMusicPreferences(obj);
                    throw th;
                }
            }
            if (this.mFeedsIndex == this.mFeeds.size()) {
                this.mFeed = null;
            } else {
                this.mFeed = this.mFeeds.get(this.mFeedsIndex);
            }
            this.mFeedsIndex++;
        }
    }

    public MusicSyncAdapter(Context context, MusicApiClient musicApiClient, AuthInfo authInfo, ApplicationCacheManager applicationCacheManager, SyncNotificationHandler syncNotificationHandler) {
        super(context);
        this.mMusicApiClient = musicApiClient;
        this.mAuthInfo = authInfo;
        this.mApplicationCacheManager = applicationCacheManager;
        this.mSyncNotificationHandler = syncNotificationHandler;
        this.mTag = "MusicSyncAdapter";
        this.LOGV = DebugUtils.isLoggable(DebugUtils.MusicTag.SYNC);
    }

    @Override // com.google.android.music.sync.common.AbstractSyncAdapter
    protected DownstreamReader createDownstreamReader(AbstractSyncAdapter.DownstreamFetchQueue fetchQueue, int queueCapacity, Context context, Map<String, Object> protocolState) {
        return new MusicDownstreamReader(fetchQueue, queueCapacity, context, protocolState, this.mTag);
    }

    @Override // com.google.android.music.sync.common.AbstractSyncAdapter
    protected DownstreamMerger createDownstreamMerger(AbstractSyncAdapter.DownstreamMergeQueue mergeQueue, Context context, Map<String, Object> protocolState) {
        return new MusicDownstreamMerger(mergeQueue, Gservices.getInt(context.getContentResolver(), "music_merge_block_size", 100), context, protocolState, this.mTag);
    }

    @Override // com.google.android.music.sync.common.AbstractSyncAdapter
    protected UpstreamReader createUpstreamReader(AbstractSyncAdapter.UpstreamQueue upstreamQueue, Context context, Map<String, Object> protocolState) {
        boolean areUpstreamTrackDeletesEnabled = MusicUtils.areUpstreamTrackDeletesEnabled(context);
        if (!areUpstreamTrackDeletesEnabled) {
            Log.v("MusicSyncAdapter", "Upstream track deletions have been disabled.");
        }
        return new MusicUpstreamReader(upstreamQueue, context, protocolState, this.mTag, areUpstreamTrackDeletesEnabled);
    }

    @Override // com.google.android.music.sync.common.AbstractSyncAdapter
    protected UpstreamSender createUpstreamSender(AbstractSyncAdapter.UpstreamQueue upstreamQueue, Context context, Map<String, Object> protocolState) {
        return new MusicUpstreamSender(upstreamQueue, Gservices.getInt(context.getContentResolver(), "music_upstream_page_size", 250), context, protocolState, this.mTag, this.mMusicApiClient, Factory.getAppIndex(this.mContext));
    }

    @Override // com.google.android.music.sync.common.AbstractSyncAdapter
    protected void onSyncEnd(Account syncAccount, final Context context, Map<String, Object> protocolState, boolean success) {
        boolean z;
        try {
            Account syncAccount2 = MusicPreferences.getMusicPreferences(this.mContext, this).getSyncAccount();
            MusicPreferences.releaseMusicPreferences(this);
            if (syncAccount2 == null) {
                Log.w("MusicSyncAdapter", "Just synced account has been removed");
                z = true;
            } else if (!syncAccount.equals(syncAccount2)) {
                Log.w("MusicSyncAdapter", "Streaming account has changed");
                z = true;
            } else {
                z = false;
            }
            if (z) {
                final boolean z2 = syncAccount2 != null;
                AsyncWorkers.runAsync(AsyncWorkers.getBackendServiceWorker(), new Runnable(this) { // from class: com.google.android.music.sync.google.MusicSyncAdapter.1
                    @Override // java.lang.Runnable
                    public void run() {
                        Store.getInstance(context).deleteRemoteMusicAndPlaylists(z2);
                    }
                });
            }
            KeepOnUpdater.updateKeeponTables(context, false);
            ImplicitBroadcastUtil.send(context, new Intent("com.google.android.music.SYNC_COMPLETE"));
            if (!z && success) {
                this.mSyncNotificationHandler.showNotifications(syncAccount, protocolState);
            }
            if (ConfigUtils.isDeviceVersionBlacklisted()) {
                context.sendBroadcast(new Intent("com.google.android.music.DEVICE_VERSION_BLACKLISTED"));
            }
            if (this.mSyncEventLogger != null) {
                this.mSyncEventLogger.logSyncEvent();
            }
            logLifecycleEvent("Sync ended");
        } catch (Throwable th) {
            MusicPreferences.releaseMusicPreferences(this);
            throw th;
        }
    }

    @Override // com.google.android.music.sync.common.AbstractSyncAdapter
    protected void onSyncStart(Account account, Context context, Map<String, Object> protocolState, Bundle extras) throws HardSyncException, SoftSyncException {
        logLifecycleEvent("Sync started");
        if (extras.getBoolean("music_sync_adapter_clear_caches", false)) {
            this.mApplicationCacheManager.clearRequestCaches();
        }
        MusicPreferences musicPreferences = MusicPreferences.getMusicPreferences(context, this);
        Account syncAccount = musicPreferences.getSyncAccount();
        MusicPreferences.releaseMusicPreferences(this);
        if (extras.getBoolean("check_syncable_account", true) && !account.equals(syncAccount)) {
            ContentResolver.setSyncAutomatically(account, "com.google.android.music.MusicContent", false);
            ContentResolver.setIsSyncable(account, "com.google.android.music.MusicContent", 0);
            Log.w("MusicSyncAdapter", "Sync is requested with wrong account. Ignoring...");
            throw new HardSyncException("Sync requested for unexpected account.");
        }
        logvIfNecessary(this.mTag, "Reading client state from db.");
        loadClientSyncState(account, protocolState);
        if (extras.containsKey("feed")) {
            musicPreferences.setUserActiveForSyncTimestamp();
            if (Gservices.getBoolean(getContext().getContentResolver(), "music_enable_tickle_payload", true) && extras.containsKey("hint")) {
                String string = extras.getString("hint");
                if (!TextUtils.isEmpty(string)) {
                    if (this.LOGV) {
                        String valueOf = String.valueOf(string);
                        Log.d("MusicSyncAdapter", valueOf.length() != 0 ? "Received sync hint: ".concat(valueOf) : new String("Received sync hint: "));
                    }
                    try {
                        SyncHint syncHint = (SyncHint) LegacyJsonUtils.parseFromJsonString(SyncHint.class, string);
                        if (!TextUtils.isEmpty(syncHint.mContextToken)) {
                            protocolState.put("sync_hint", syncHint.mContextToken);
                        }
                    } catch (IOException e) {
                        String valueOf2 = String.valueOf(string);
                        Log.e("MusicSyncAdapter", valueOf2.length() != 0 ? "Failed to parse the sync hint: syncHintData=".concat(valueOf2) : new String("Failed to parse the sync hint: syncHintData="));
                    }
                }
            }
            String string2 = extras.getString("feed");
            protocolState.put("tickle_type", string2);
            if ("track-update".equals(string2)) {
                logvIfNecessary(this.mTag, "Sync manager specified track feed type.");
                protocolState.put("downstream_state", new TickledDownstreamState(DownstreamState.Feed.TRACKS));
            } else if ("playlist-update".equals(string2)) {
                logvIfNecessary(this.mTag, "Sync manager specified playlist feed type.");
                protocolState.put("downstream_state", new TickledDownstreamState(DownstreamState.Feed.PLAYLISTS));
            } else if ("playlist-entry-update".equals(string2)) {
                logvIfNecessary(this.mTag, "Sync manager specified playlist-entry feed type.");
                protocolState.put("downstream_state", new TickledDownstreamState(DownstreamState.Feed.PLENTRIES));
            } else if ("radio-station-update".equals(string2)) {
                logvIfNecessary(this.mTag, "Sync manager specified radio-station feed type.");
                protocolState.put("downstream_state", new TickledDownstreamState(DownstreamState.Feed.RADIO_STATIONS));
            } else if ("config-update".equals(string2)) {
                logvIfNecessary(this.mTag, "Sync manager specified config feed type.");
                protocolState.put("downstream_state", new TickledDownstreamState(DownstreamState.Feed.CONFIG));
            } else if ("sound-search-update".equals(string2)) {
                logvIfNecessary(this.mTag, "Sync manager specified sound-search playlist feed type.");
                protocolState.put("downstream_state", new TickledDownstreamState(DownstreamState.Feed.SOUND_SEARCH));
            } else if ("dismissed-item-list-update".equals(string2)) {
                logvIfNecessary(this.mTag, "Sync manager specified blacklist-item feed type.");
                protocolState.put("downstream_state", new TickledDownstreamState(DownstreamState.Feed.BLACKLIST_ITEMS));
            } else if ("cloud-queue-update".equals(string2)) {
                logvIfNecessary(this.mTag, "Sync manager specified cloud queue feed type.");
                protocolState.put("downstream_state", new TickledDownstreamState(DownstreamState.Feed.CLOUD_QUEUE));
            } else if ("podcast-series-list-update".equals(string2)) {
                logvIfNecessary(this.mTag, "Sync manager specified podcast-series feed type.");
                protocolState.put("downstream_state", new TickledDownstreamState(DownstreamState.Feed.PODCAST_SERIES));
            } else if ("podcast-episode-list-update".equals(string2)) {
                logvIfNecessary(this.mTag, "Sync manager specified podcast-episode feed type.");
                protocolState.put("downstream_state", new TickledDownstreamState(DownstreamState.Feed.PODCAST_EPISODES));
            } else {
                String str = this.mTag;
                StringBuilder sb = new StringBuilder(String.valueOf(string2).length() + 64);
                sb.append("Sync manager specified an unknown feed type ");
                sb.append(string2);
                sb.append(". Syncing all feeds.");
                logvIfNecessary(str, sb.toString());
                setProtocolStateForUnspecifiedFeed(context, musicPreferences, protocolState, extras);
            }
        } else if (extras.containsKey("localRequestFeed")) {
            String string3 = extras.getString("localRequestFeed");
            if ("config".equals(string3)) {
                logvIfNecessary(this.mTag, "Sync manager specified config feed type from local request.");
                protocolState.put("downstream_state", new TickledDownstreamState(DownstreamState.Feed.CONFIG));
            } else {
                String str2 = this.mTag;
                StringBuilder sb2 = new StringBuilder(String.valueOf(string3).length() + 83);
                sb2.append("Sync manager specified an unknown feed type ");
                sb2.append(string3);
                sb2.append(" from local request. Syncing all feeds.");
                logvIfNecessary(str2, sb2.toString());
                setProtocolStateForUnspecifiedFeed(context, musicPreferences, protocolState, extras);
            }
        } else {
            logvIfNecessary(this.mTag, "Sync manager provided no specific feed type.  Syncing all feeds.");
            setProtocolStateForUnspecifiedFeed(context, musicPreferences, protocolState, extras);
        }
        protocolState.put("new_purchased_count", new AtomicInteger(0));
        protocolState.put("new_purchased_same_album", true);
        protocolState.put("is_manual_sync", Boolean.valueOf(extras.getBoolean("force", false)));
    }

    private void setProtocolStateForUnspecifiedFeed(Context context, MusicPreferences preferences, Map<String, Object> protocolState, Bundle extras) {
        boolean z = !preferences.isValidAccount();
        boolean z2 = extras.getBoolean("force", false);
        boolean z3 = extras.getBoolean("syncUserBecameActive");
        if (!z) {
            protocolState.put("downstream_state", new AllFeedsDownstreamState(context, z2, z3));
            return;
        }
        logvIfNecessary(this.mTag, "Will only sync config because we have an invalid account.");
        protocolState.put("downstream_state", new TickledDownstreamState(DownstreamState.Feed.CONFIG));
    }

    private String getContinuationTokenKey(DownstreamState.Feed feed) {
        int i = AnonymousClass3.$SwitchMap$com$google$android$music$sync$google$MusicSyncAdapter$DownstreamState$Feed[feed.ordinal()];
        if (i != 9) {
            if (i == 10) {
                return "podcast_episode_token";
            }
            return "continuation";
        }
        return "podcast_series_token";
    }

    @Override // com.google.android.music.sync.common.AbstractSyncAdapter
    protected void onDownstreamStart(Account account, HashMap<String, Object> protocolState) {
    }

    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0350  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0361  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x036b A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:181:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0283  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x02b2  */
    /* JADX WARN: Type inference failed for: r11v1 */
    /* JADX WARN: Type inference failed for: r11v2, types: [java.util.Iterator, java.lang.String] */
    /* JADX WARN: Type inference failed for: r11v7 */
    /* JADX WARN: Type inference failed for: r11v8 */
    @Override // com.google.android.music.sync.common.AbstractSyncAdapter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected boolean fetchDataFromServer(android.accounts.Account r20, com.google.android.music.sync.common.AbstractSyncAdapter.DownstreamFetchQueue r21, java.util.HashMap<java.lang.String, java.lang.Object> r22) throws android.accounts.AuthenticatorException, com.google.android.music.sync.common.HardSyncException, com.google.android.music.sync.common.SoftSyncException {
        /*
            Method dump skipped, instructions count: 998
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.music.sync.google.MusicSyncAdapter.fetchDataFromServer(android.accounts.Account, com.google.android.music.sync.common.AbstractSyncAdapter$DownstreamFetchQueue, java.util.HashMap):boolean");
    }

    @Override // com.google.android.music.sync.common.AbstractSyncAdapter
    protected void onDownstreamComplete(Account account, HashMap<String, Object> protocolState) {
        MediaStoreImporter.updateLocalMusicBasedOnRemoteContentAsync(this.mContext);
        RecentItemsManager.updateRecentItemsAsync(this.mContext);
        BlacklistItemsManager.cleanupDuplicateItemsAsync(this.mContext);
        boolean booleanValue = ((Boolean) protocolState.get("is_manual_sync")).booleanValue();
        if (MusicPeriodicUpdater.checkAndEnablePeriodicUpdate(account, this.mContext) || booleanValue) {
            MusicPeriodicUpdater.performPeriodicUpdate(account, this.mContext, booleanValue);
        }
        if ("cloud-queue-update".equals(protocolState.get("tickle_type"))) {
            return;
        }
        Factory.getMusicEventLogger(this.mContext).flush();
        this.mContext.getContentResolver().notifyChange(MusicContent.CONTENT_URI, (ContentObserver) null, false);
        Factory.getAppIndex(this.mContext).await();
    }

    private void loadClientSyncState(Account account, Map<String, Object> protocolState) throws SoftSyncException {
        String str;
        Integer num;
        Store store = Store.getInstance(getContext().getApplicationContext());
        DatabaseWrapper beginRead = store.beginRead();
        try {
            try {
                MusicMetadataSyncState.ClientSyncState clientSyncState = ClientSyncStateHelpers.get(beginRead, account);
                store.endRead(beginRead);
                String str2 = "";
                if (clientSyncState == null) {
                    logvIfNecessary(this.mTag, "There is no sync state for this account.");
                    try {
                        try {
                            beginRead = store.beginWriteTxn();
                            MusicMetadataSyncState.ClientSyncState build = ClientSyncStateHelpers.newBuilder().setRemoteTrackVersion(0L).setRemotePlaylistVersion(0L).setRemotePlentryVersion(0L).setRemoteRadioStationVersion(0L).setRemoteBlacklistItemVersion(0L).setRemotePodcastSeriesToken("").setRemotePodcastEpisodeToken("").setRemoteAccount(Store.computeAccountHash(account)).build();
                            ClientSyncStateHelpers.set(beginRead, account, build);
                            store.endWriteTxn(beginRead, true);
                            clientSyncState = build;
                        } catch (Throwable th) {
                            store.endWriteTxn(beginRead, true);
                            throw th;
                        }
                    } catch (ProviderException e) {
                        throw new SoftSyncException("Unable to write sync state: ", e);
                    }
                }
                String str3 = this.mTag;
                String valueOf = String.valueOf(clientSyncState.toString());
                logvIfNecessary(str3, valueOf.length() != 0 ? "Current sync state:".concat(valueOf) : new String("Current sync state:"));
                this.mInitialTrackVersion = clientSyncState.hasRemoteTrackVersion() ? clientSyncState.getRemoteTrackVersion() : 0L;
                this.mInitialPlaylistVersion = clientSyncState.hasRemotePlaylistVersion() ? clientSyncState.getRemotePlaylistVersion() : 0L;
                this.mInitialPlaylistEntryVersion = clientSyncState.hasRemotePlentryVersion() ? clientSyncState.getRemotePlentryVersion() : 0L;
                this.mInitialRadioStationVersion = clientSyncState.hasRemoteRadioStationVersion() ? clientSyncState.getRemoteRadioStationVersion() : 0L;
                this.mInitialBlacklistItemVersion = clientSyncState.hasRemoteBlacklistItemVersion() ? clientSyncState.getRemoteBlacklistItemVersion() : 0L;
                if (!clientSyncState.hasRemotePodcastSeriesToken()) {
                    str = "";
                } else {
                    str = clientSyncState.getRemotePodcastSeriesToken();
                }
                this.mInitialPodcastSeriesToken = str;
                if (clientSyncState.hasRemotePodcastEpisodeToken()) {
                    str2 = clientSyncState.getRemotePodcastEpisodeToken();
                }
                this.mInitialPodcastEpisodeToken = str2;
                protocolState.put("merger_track_version", Long.valueOf(this.mInitialTrackVersion));
                protocolState.put("merger_playlist_version", Long.valueOf(this.mInitialPlaylistVersion));
                protocolState.put("merger_plentry_version", Long.valueOf(this.mInitialPlaylistEntryVersion));
                protocolState.put("merger_radio_station_version", Long.valueOf(this.mInitialRadioStationVersion));
                protocolState.put("merger_blacklist_item_version", Long.valueOf(this.mInitialBlacklistItemVersion));
                protocolState.put("podcast_series_token", this.mInitialPodcastSeriesToken);
                protocolState.put("podcast_episode_token", this.mInitialPodcastEpisodeToken);
                if (clientSyncState.hasEtagTrack()) {
                    protocolState.put("etag_track", clientSyncState.getEtagTrack());
                }
                if (clientSyncState.hasEtagPlaylist()) {
                    protocolState.put("etag_playlist", clientSyncState.getEtagPlaylist());
                }
                if (clientSyncState.hasEtagPlaylistEntry()) {
                    protocolState.put("etag_playlist_entry", clientSyncState.getEtagPlaylistEntry());
                }
                if (clientSyncState.hasRemoteAccount()) {
                    num = Integer.valueOf(clientSyncState.getRemoteAccount());
                } else {
                    num = null;
                }
                protocolState.put("remote_account", num);
                protocolState.put(PublicContentProviderConstants.Account.PATH, account);
            } catch (Throwable th2) {
                store.endRead(beginRead);
                throw th2;
            }
        } catch (ProviderException e2) {
            throw new SoftSyncException("Unable to read sync state: ", e2);
        }
    }

    @Override // com.google.android.music.sync.common.LoggingThreadedSyncAdapter
    protected void onLogSyncDetails(long bytesSent, long bytesReceived, SyncResult result) {
        StringBuffer stringBuffer = new StringBuffer();
        getStatsString(stringBuffer, result);
        EventLog.writeEvent(203001, "com.google.android.music", Long.valueOf(bytesSent), Long.valueOf(bytesReceived), stringBuffer.toString());
    }

    protected void getStatsString(StringBuffer sb, SyncResult result) {
        if (result.stats.numUpdates > 0) {
            sb.append("u");
            sb.append(result.stats.numUpdates);
        }
        if (result.stats.numInserts > 0) {
            sb.append("i");
            sb.append(result.stats.numInserts);
        }
        if (result.stats.numDeletes > 0) {
            sb.append("d");
            sb.append(result.stats.numDeletes);
        }
        if (result.stats.numEntries > 0) {
            sb.append("n");
            sb.append(result.stats.numEntries);
        }
        if (result.stats.numSkippedEntries > 0) {
            sb.append("k");
            sb.append(result.stats.numSkippedEntries);
        }
        sb.append(result.toDebugString());
    }

    public void logLifecycleEvent(String event) {
        LifecycleLogHelper.logMessage(this, event);
    }

    private void logvIfNecessary(String tag, String message) {
        if (this.LOGV) {
            Log.v(tag, message);
        }
    }
}
