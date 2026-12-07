package com.google.android.music.mix;

import android.accounts.Account;
import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.database.ContentObserver;
import android.os.Message;
import android.support.v4.util.Pair;
import android.text.TextUtils;
import com.google.android.gsf.Gservices;
import com.google.android.music.Feature;
import com.google.android.music.cloudclient.ImageRefJson;
import com.google.android.music.cloudclient.MusicCloud;
import com.google.android.music.cloudclient.RadioEditStationsResponse;
import com.google.android.music.cloudclient.RadioFeedResponse;
import com.google.android.music.cloudclient.RemoteTrackId;
import com.google.android.music.cloudclient.SkipEvent;
import com.google.android.music.download.ContentIdentifier;
import com.google.android.music.log.Log;
import com.google.android.music.medialist.SelectedSongList;
import com.google.android.music.medialist.SongList;
import com.google.android.music.medialist.TracksSongList;
import com.google.android.music.mix.MixDescriptor;
import com.google.android.music.preferences.MusicPreferences;
import com.google.android.music.store.ContainerDescriptor;
import com.google.android.music.store.DatabaseWrapper;
import com.google.android.music.store.KeepOnRadioUtils;
import com.google.android.music.store.MusicContent;
import com.google.android.music.store.RadioStation;
import com.google.android.music.store.RecentItemsManager;
import com.google.android.music.store.Store;
import com.google.android.music.sync.api.MusicUrl;
import com.google.android.music.sync.google.model.RadioSeed;
import com.google.android.music.sync.google.model.SyncableRadioStation;
import com.google.android.music.sync.google.model.Track;
import com.google.android.music.utils.ConfigUtils;
import com.google.android.music.utils.DebugUtils;
import com.google.android.music.utils.LoggableHandler;
import com.google.android.music.utils.async.AsyncWorkers;
import com.google.common.base.Preconditions;
import com.google.common.primitives.Longs;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes2.dex */
public class PlayQueueFeeder extends LoggableHandler {
    private final MusicCloud mCloudClient;
    private final Context mContext;
    private volatile boolean mMixCancelled;
    private final MusicPreferences mMusicPreferences;
    private final Store mStore;
    private final WoodstockManager mWoodstockManager;
    private static final boolean LOGV = DebugUtils.isLoggable(DebugUtils.MusicTag.PLAYBACK_SERVICE);
    private static MixDescriptor sLastMixDescriptor = null;
    private static long sStartOfMeasuredPeriod = 0;
    private static int sRequestPerMeasuredPeriod = 0;

    /* loaded from: classes2.dex */
    public interface Listener {
        void onFailure(MixDescriptor mix, boolean isEndOfFeed);

        void onSuccess(MixDescriptor mix, MixDescriptor newMix, SongList mediaList, boolean isEndOfFeed);
    }

    /* loaded from: classes2.dex */
    private static class MixRequestData {
        public boolean canStream;
        public boolean isInitialRequest;
        public Listener listener;
        public MixDescriptor mix;
        public List<ContentIdentifier> recentlyPlayed;
        public boolean useFastFirstTrack;
    }

    /* loaded from: classes2.dex */
    public static class FeedResult {
        private final boolean mIsEndOfFeed;
        private final MixDescriptor mNewMix;
        private final MixDescriptor mOriginalMix;
        private final SongList mSongList;

        public FeedResult(MixDescriptor newMix, MixDescriptor originalMix, SongList songlist, boolean isEndOfFeed) {
            this.mNewMix = newMix;
            this.mOriginalMix = originalMix;
            this.mSongList = songlist;
            this.mIsEndOfFeed = isEndOfFeed;
        }

        public MixDescriptor getNewMix() {
            return this.mNewMix;
        }

        public SongList getSongList() {
            return this.mSongList;
        }

        public boolean isEndOfFeed() {
            return this.mIsEndOfFeed;
        }
    }

    public PlayQueueFeeder(Context context, WoodstockManager woodstockManager, MusicCloud cloudClient, Store store, MusicPreferences musicPreferences) {
        super("PlayQueueFeeder");
        this.mMixCancelled = false;
        Preconditions.checkNotNull(context, "Missing context");
        Preconditions.checkNotNull(woodstockManager, "Missing WoodstockManager");
        Preconditions.checkNotNull(cloudClient, "Missing cloud client");
        Preconditions.checkNotNull(store, "Missing store");
        Preconditions.checkNotNull(musicPreferences, "Missing music prefs");
        this.mContext = context;
        this.mCloudClient = cloudClient;
        this.mWoodstockManager = woodstockManager;
        this.mStore = store;
        this.mMusicPreferences = musicPreferences;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x01ad A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:108:0x01ce  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x01d6  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0199  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x019e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.google.android.music.mix.PlayQueueFeeder.FeedResult requestContentSync(com.google.android.music.mix.MixDescriptor r23, java.util.List<com.google.android.music.download.ContentIdentifier> r24, boolean r25, boolean r26, boolean r27) {
        /*
            Method dump skipped, instructions count: 481
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.music.mix.PlayQueueFeeder.requestContentSync(com.google.android.music.mix.MixDescriptor, java.util.List, boolean, boolean, boolean):com.google.android.music.mix.PlayQueueFeeder$FeedResult");
    }

    /* loaded from: classes2.dex */
    public static class RadioFeedResult {
        private final Boolean mIsEndOfFeed;
        private final SongList mSongList;

        public RadioFeedResult(SongList songlist, Boolean isEndOfFeed) {
            this.mSongList = songlist;
            this.mIsEndOfFeed = isEndOfFeed;
        }

        public SongList getSongList() {
            return this.mSongList;
        }

        public Boolean isEndOfFeed() {
            return this.mIsEndOfFeed;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:90:0x0254 A[Catch: InterruptedException -> 0x0268, IOException -> 0x026f, TryCatch #3 {IOException -> 0x026f, InterruptedException -> 0x0268, blocks: (B:10:0x0062, B:12:0x006f, B:14:0x0081, B:16:0x008c, B:15:0x0087, B:17:0x008f, B:22:0x00a0, B:25:0x00ab, B:27:0x00d1, B:29:0x00d5, B:31:0x00db, B:33:0x00e1, B:35:0x00eb, B:37:0x00f5, B:39:0x0114, B:40:0x0124, B:42:0x012a, B:43:0x013a, B:47:0x0179, B:85:0x0245, B:90:0x0254, B:91:0x0259, B:93:0x025d, B:26:0x00b9, B:23:0x00a5), top: B:111:0x0062 }] */
    /* JADX WARN: Removed duplicated region for block: B:93:0x025d A[Catch: InterruptedException -> 0x0268, IOException -> 0x026f, TRY_LEAVE, TryCatch #3 {IOException -> 0x026f, InterruptedException -> 0x0268, blocks: (B:10:0x0062, B:12:0x006f, B:14:0x0081, B:16:0x008c, B:15:0x0087, B:17:0x008f, B:22:0x00a0, B:25:0x00ab, B:27:0x00d1, B:29:0x00d5, B:31:0x00db, B:33:0x00e1, B:35:0x00eb, B:37:0x00f5, B:39:0x0114, B:40:0x0124, B:42:0x012a, B:43:0x013a, B:47:0x0179, B:85:0x0245, B:90:0x0254, B:91:0x0259, B:93:0x025d, B:26:0x00b9, B:23:0x00a5), top: B:111:0x0062 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static com.google.android.music.mix.PlayQueueFeeder.RadioFeedResult resetWoodstockRadioSync(android.content.Context r26, com.google.android.music.mix.WoodstockManager r27, com.google.android.music.mix.MixDescriptor r28, java.util.List<com.google.android.music.download.ContentIdentifier> r29, int r30, boolean r31, boolean r32) {
        /*
            Method dump skipped, instructions count: 664
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.music.mix.PlayQueueFeeder.resetWoodstockRadioSync(android.content.Context, com.google.android.music.mix.WoodstockManager, com.google.android.music.mix.MixDescriptor, java.util.List, int, boolean, boolean):com.google.android.music.mix.PlayQueueFeeder$RadioFeedResult");
    }

    @Override // android.os.Handler
    public void handleMessage(Message msg) {
        int i = msg.what;
        if (i == 1) {
            Preconditions.checkArgument(msg.obj instanceof MixRequestData);
            MixRequestData mixRequestData = (MixRequestData) msg.obj;
            handleMoreContent(mixRequestData.mix, mixRequestData.recentlyPlayed, mixRequestData.canStream, mixRequestData.isInitialRequest, mixRequestData.useFastFirstTrack, mixRequestData.listener);
        } else if (i == 2) {
            Preconditions.checkArgument(msg.obj instanceof MixRequestData);
            MixRequestData mixRequestData2 = (MixRequestData) msg.obj;
            handleCreateRadioStation(mixRequestData2.mix, mixRequestData2.isInitialRequest, mixRequestData2.listener);
        } else if (i == 3) {
            Preconditions.checkArgument(msg.obj == null);
            this.mMixCancelled = false;
        } else {
            int i2 = msg.what;
            StringBuilder sb = new StringBuilder(29);
            sb.append("Got unknown what: ");
            sb.append(i2);
            throw new IllegalArgumentException(sb.toString());
        }
    }

    private void handleCreateRadioStation(MixDescriptor mix, boolean isInitialRequest, Listener listener) {
        if (LOGV) {
            Log.d("PlayQueueFeeder", String.format("handleCreateRadioStation: mix=%s", mix));
        }
        if (!isRequestAllowed(mix)) {
            String valueOf = String.valueOf(mix);
            StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 47);
            sb.append("handleCreateRadioStation: request not allowed: ");
            sb.append(valueOf);
            Log.w("PlayQueueFeeder", sb.toString());
            listener.onFailure(mix, false);
            return;
        }
        Pair<MixDescriptor, List<Track>> transitionSeedToRadioStationIfNeeded = transitionSeedToRadioStationIfNeeded(mix, mix.isRecommendation(), 0);
        if (transitionSeedToRadioStationIfNeeded != null) {
            MixDescriptor mixDescriptor = transitionSeedToRadioStationIfNeeded.first;
            long localRadioId = mix.getLocalRadioId();
            if (mixDescriptor != null) {
                localRadioId = mixDescriptor.getLocalRadioId();
            }
            addRadioToRecentAsync(localRadioId, isInitialRequest);
            listener.onSuccess(mix, mixDescriptor, null, false);
            return;
        }
        Log.w("PlayQueueFeeder", "Can't generate new mix result.");
        listener.onFailure(mix, false);
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x01cb  */
    /* JADX WARN: Removed duplicated region for block: B:101:0x01d6  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0196  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x019b  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x01aa A[ADDED_TO_REGION] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void handleMoreContent(com.google.android.music.mix.MixDescriptor r24, java.util.List<com.google.android.music.download.ContentIdentifier> r25, boolean r26, boolean r27, boolean r28, com.google.android.music.mix.PlayQueueFeeder.Listener r29) {
        /*
            Method dump skipped, instructions count: 482
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.music.mix.PlayQueueFeeder.handleMoreContent(com.google.android.music.mix.MixDescriptor, java.util.List, boolean, boolean, boolean, com.google.android.music.mix.PlayQueueFeeder$Listener):void");
    }

    private boolean shouldIncludeUsedCachedSongs(boolean canStream) {
        boolean z = !canStream;
        if (!z) {
            z = this.mMusicPreferences.isDownloadedOnlyMode();
        }
        if (!z) {
            z = Gservices.getBoolean(this.mContext.getContentResolver(), "music_keepon_radio_always_use_downloaded_songs", false);
        }
        if (LOGV) {
            StringBuilder sb = new StringBuilder(24);
            sb.append("usedCachedSongsOk: ");
            sb.append(z);
            Log.d("PlayQueueFeeder", sb.toString());
        }
        return z;
    }

    private void notifyFailureAndResetCancelFlag(MixDescriptor mix, Listener listener) {
        String valueOf = String.valueOf(mix);
        StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 36);
        sb.append("Mix: ");
        sb.append(valueOf);
        sb.append(" has been cancelled by the user");
        Log.w("PlayQueueFeeder", sb.toString());
        this.mMixCancelled = false;
        listener.onFailure(mix, false);
    }

    private static SongList validateServerTracksAndCreateSongList(MixDescriptor mix, List<Track> tracks, long localRadioId) {
        TracksSongList createList;
        if (tracks != null && tracks.size() > 0) {
            if (mix.getType() == MixDescriptor.Type.LUCKY_RADIO) {
                createList = TracksSongList.createList(tracks, ContainerDescriptor.newLuckyRadioDescriptor());
            } else {
                createList = TracksSongList.createList(tracks, ContainerDescriptor.newRadioDescriptor(localRadioId, mix.getRemoteSeedId(), mix.getName()));
            }
            createList.setLockerOnly(mix.isLockerOnly());
            return createList;
        }
        Log.e("PlayQueueFeeder", "Radio station contains no tracks.");
        return null;
    }

    private Pair<List<Track>, Boolean> getTracksFromServerWrapper(MixDescriptor mix, int maxSize, List<RemoteTrackId> recentlyPlayedTrackIds, long localRadioId, boolean isInitialRequest) throws InterruptedException, IOException {
        String sessionToken;
        boolean isWoodstockUser = ConfigUtils.isWoodstockUser();
        if (isWoodstockUser) {
            WoodstockManager woodstockManager = this.mWoodstockManager;
            String valueOf = String.valueOf(mix);
            StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 11);
            sb.append("radio feed ");
            sb.append(valueOf);
            woodstockManager.acquireLock(sb.toString());
        }
        if (!isWoodstockUser) {
            sessionToken = null;
        } else {
            try {
                sessionToken = this.mWoodstockManager.getSessionToken();
            } finally {
                if (isWoodstockUser) {
                    WoodstockManager woodstockManager2 = this.mWoodstockManager;
                    String valueOf2 = String.valueOf(mix);
                    StringBuilder sb2 = new StringBuilder(String.valueOf(valueOf2).length() + 11);
                    sb2.append("radio feed ");
                    sb2.append(valueOf2);
                    woodstockManager2.releaseLock(sb2.toString());
                }
            }
        }
        return getTracksFromServer(sessionToken, mix, maxSize, recentlyPlayedTrackIds, localRadioId, isInitialRequest);
    }

    private Pair<List<Track>, Boolean> getTracksFromServer(String sessionToken, MixDescriptor mix, int maxSize, List<RemoteTrackId> recentlyPlayedTrackIds, long localRadioId, boolean isInitialRequest) throws InterruptedException, IOException {
        MusicUrl.RadioFeedReason radioFeedReason;
        RadioFeedResponse radioFeed;
        String str;
        List<Track> list;
        String str2 = null;
        int contentFilter = this.mMusicPreferences.getContentFilter();
        boolean z = mix.getType() == MixDescriptor.Type.LUCKY_RADIO;
        if (isInitialRequest) {
            radioFeedReason = MusicUrl.RadioFeedReason.START;
        } else {
            radioFeedReason = MusicUrl.RadioFeedReason.EXTENSION;
        }
        if (z) {
            radioFeed = this.mCloudClient.getLuckyRadioFeed(sessionToken, maxSize, recentlyPlayedTrackIds, contentFilter, radioFeedReason);
        } else {
            radioFeed = this.mCloudClient.getRadioFeed(this.mStore.getRadioRemoteId(localRadioId), sessionToken, maxSize, recentlyPlayedTrackIds, contentFilter, radioFeedReason, mix.getSearchEntryContext(), mix.isLockerOnly());
        }
        if (!ConfigUtils.isWoodstockUser()) {
            str = "PlayQueueFeeder";
            list = null;
        } else {
            if (radioFeed.mRadioData == null || radioFeed.mRadioData.mRadioConstraints == null || radioFeed.mRadioData.mRadioStations == null) {
                str2 = "PlayQueueFeeder";
            } else if (radioFeed.mRadioData.mRadioStations.size() == 0) {
                str2 = "PlayQueueFeeder";
            } else if (radioFeed.mRadioData.mRadioStations.get(0) == null) {
                str2 = "PlayQueueFeeder";
            } else {
                String str3 = radioFeed.mRadioData.mRadioStations.get(0).mRemoteId;
                ArrayList arrayList = new ArrayList();
                if (radioFeed.mRadioData.mRadioStations.get(0).mSkipEventHistory != null) {
                    for (SkipEvent skipEvent : radioFeed.mRadioData.mRadioStations.get(0).mSkipEventHistory) {
                        arrayList.add(Long.valueOf(skipEvent.mSkipTimeMillis));
                    }
                    this.mWoodstockManager.update(str3, z, radioFeed.mRadioData.mRadioStations.get(0).mSessionToken, arrayList, radioFeed.mRadioData.mRadioConstraints.mSkipsAllowed, radioFeed.mRadioData.mRadioConstraints.mSkipEnforcementPeriodMillis, radioFeed.mRadioData.mRadioConstraints.mPrefetchesAllowed, radioFeed.mRadioData.mRadioConstraints.mPrefetchLeadTimeMillis);
                    List<Track> list2 = radioFeed.mRadioData.mRadioStations.get(0).mTracks;
                    if (list2 != null) {
                        ArrayList arrayList2 = new ArrayList();
                        for (Track track : list2) {
                            if (LOGV) {
                                Log.d(WoodstockManager.TAG, String.format("update: nid=%s wentryId=%s ", track.mNautilusId, track.mWentryId));
                            }
                            if (track.mAudioAd) {
                                arrayList2.add(track.mStoreId);
                            }
                        }
                        if (!arrayList2.isEmpty()) {
                            SoundAdsManager.initialize(this.mContext);
                            SoundAdsManager.getInstance().addSoundAds(arrayList2);
                        }
                    }
                    str = "PlayQueueFeeder";
                    list = null;
                } else {
                    Log.wtf("PlayQueueFeeder", "getTracksFromServer: Missing skip history");
                    return new Pair<>(null, false);
                }
            }
            Log.w(str2, "getTracksFromServer: Invalid woodstock response");
            return new Pair<>(null, false);
        }
        if (LOGV) {
            if (radioFeed.mRadioData != null && radioFeed.mRadioData.mRadioStations != null) {
                int size = radioFeed.mRadioData.mRadioStations.size();
                StringBuilder sb = new StringBuilder(39);
                sb.append("Radio stations result size: ");
                sb.append(size);
                Log.d(str, sb.toString());
            } else {
                Log.d(str, "Radio stations is null");
            }
        }
        if (radioFeed.mRadioData != null && radioFeed.mRadioData.mRadioStations != null && radioFeed.mRadioData.mRadioStations.size() != 0) {
            list = radioFeed.mRadioData.mRadioStations.get(0).mTracks;
        }
        return new Pair<>(list, Boolean.valueOf(radioFeed.mRadioData != null ? radioFeed.mRadioData.mEndOfFeed : false));
    }

    private SongList getCachedRadioSongs(long localRadioId, String remoteSeedId, boolean allowUsedCachedSongs, boolean isLockerOnly) {
        List<Long> useCachedSongs = KeepOnRadioUtils.useCachedSongs(this.mContext, localRadioId, allowUsedCachedSongs);
        if (useCachedSongs != null && !useCachedSongs.isEmpty()) {
            SelectedSongList selectedSongList = new SelectedSongList(ContainerDescriptor.newRadioDescriptor(localRadioId, remoteSeedId, ""), Longs.toArray(useCachedSongs));
            selectedSongList.setLockerOnly(isLockerOnly);
            try {
                Thread.sleep(1000L);
                return selectedSongList;
            } catch (InterruptedException e) {
                Log.w("PlayQueueFeeder", "Interrupted while getting the cached songs");
                return selectedSongList;
            }
        }
        return null;
    }

    private Pair<MixDescriptor, List<Track>> transitionSeedToRadioStationIfNeeded(MixDescriptor mix, boolean feedOnCreate, int maxSize) {
        List<Track> list;
        String str;
        int i;
        long longValue;
        MixDescriptor mixDescriptor = null;
        if (!mix.getType().isPersistentSeed()) {
            list = null;
        } else if (!mix.hasLocalSeedId() && !mix.hasRemoteSeedId()) {
            throw new IllegalArgumentException("Seed has neither local nor remote id");
        } else {
            boolean z = true;
            switch (AnonymousClass2.$SwitchMap$com$google$android$music$mix$MixDescriptor$Type[mix.getType().ordinal()]) {
                case 1:
                    if (mix.hasLocalSeedId()) {
                        try {
                            RemoteTrackId serverTrackId = this.mStore.getServerTrackId(mix.getLocalSeedId());
                            String remoteId = serverTrackId.getRemoteId();
                            if (serverTrackId.getType() == RemoteTrackId.Type.LOCKER) {
                                str = remoteId;
                                i = 1;
                                break;
                            } else {
                                str = remoteId;
                                i = 2;
                                break;
                            }
                        } catch (FileNotFoundException e) {
                            Log.e("PlayQueueFeeder", "Failed to get remote track id", e);
                            return null;
                        }
                    } else {
                        str = mix.getRemoteSeedId();
                        i = 2;
                        break;
                    }
                case 2:
                    str = mix.getRemoteSeedId();
                    i = 3;
                    break;
                case 3:
                    str = mix.getRemoteSeedId();
                    i = 4;
                    break;
                case 4:
                    str = mix.getRemoteSeedId();
                    i = 5;
                    break;
                case 5:
                    str = mix.getRemoteSeedId();
                    i = 8;
                    break;
                case 6:
                    str = mix.getRemoteSeedId();
                    i = 9;
                    break;
                default:
                    throw new IllegalStateException("Unhandled seed type");
            }
            Pair<Long, String> radioIdsBySeedAndType = this.mStore.getRadioIdsBySeedAndType(str, i);
            long longValue2 = radioIdsBySeedAndType != null ? radioIdsBySeedAndType.first.longValue() : -1L;
            z = (radioIdsBySeedAndType == null || TextUtils.isEmpty(radioIdsBySeedAndType.second)) ? false : false;
            if (longValue2 != -1 && z) {
                longValue = longValue2;
                list = null;
            } else if (feedOnCreate) {
                Pair<Long, List<Track>> createRadioStationWrapper = createRadioStationWrapper(mix, mix.getArtLocation(), str, i, true, maxSize);
                if (createRadioStationWrapper != null) {
                    long longValue3 = createRadioStationWrapper.first.longValue();
                    list = createRadioStationWrapper.second;
                    longValue = longValue3;
                } else {
                    String valueOf = String.valueOf(mix);
                    StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 57);
                    sb.append("Couldn't create a radio station with track feed for mix: ");
                    sb.append(valueOf);
                    Log.w("PlayQueueFeeder", sb.toString());
                    return null;
                }
            } else {
                Pair<Long, List<Track>> createRadioStationWrapper2 = createRadioStationWrapper(mix, mix.getArtLocation(), str, i, false, maxSize);
                if (createRadioStationWrapper2 == null) {
                    String valueOf2 = String.valueOf(mix);
                    StringBuilder sb2 = new StringBuilder(String.valueOf(valueOf2).length() + 60);
                    sb2.append("Couldn't create a radio station without track feed for mix: ");
                    sb2.append(valueOf2);
                    Log.w("PlayQueueFeeder", sb2.toString());
                    return null;
                }
                longValue = createRadioStationWrapper2.first.longValue();
                list = null;
            }
            if (longValue == -1) {
                Log.w("PlayQueueFeeder", "Can't find local radio Id when starting radio.");
                return null;
            }
            mixDescriptor = MixDescriptor.forLocalRadio(longValue, mix.getName(), mix.getArtLocation(), mix.getStartContext(), mix.isLockerOnly());
        }
        return new Pair<>(mixDescriptor, list);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.music.mix.PlayQueueFeeder$2  reason: invalid class name */
    /* loaded from: classes2.dex */
    public static /* synthetic */ class AnonymousClass2 {
        static final /* synthetic */ int[] $SwitchMap$com$google$android$music$mix$MixDescriptor$Type;

        static {
            int[] iArr = new int[MixDescriptor.Type.values().length];
            $SwitchMap$com$google$android$music$mix$MixDescriptor$Type = iArr;
            try {
                iArr[MixDescriptor.Type.TRACK_SEED.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                $SwitchMap$com$google$android$music$mix$MixDescriptor$Type[MixDescriptor.Type.ALBUM_SEED.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                $SwitchMap$com$google$android$music$mix$MixDescriptor$Type[MixDescriptor.Type.ARTIST_SEED.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            try {
                $SwitchMap$com$google$android$music$mix$MixDescriptor$Type[MixDescriptor.Type.GENRE_SEED.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
            }
            try {
                $SwitchMap$com$google$android$music$mix$MixDescriptor$Type[MixDescriptor.Type.PLAYLIST_SEED.ordinal()] = 5;
            } catch (NoSuchFieldError e5) {
            }
            try {
                $SwitchMap$com$google$android$music$mix$MixDescriptor$Type[MixDescriptor.Type.CURATED_SEED.ordinal()] = 6;
            } catch (NoSuchFieldError e6) {
            }
        }
    }

    private Pair<Long, List<Track>> createRadioStationWrapper(MixDescriptor mix, String artLocation, String remoteSeedId, int seedType, boolean includeFeed, int maxSize) {
        boolean isWoodstockUser = ConfigUtils.isWoodstockUser();
        if (isWoodstockUser) {
            this.mWoodstockManager.acquireLock("create radio station");
        }
        try {
            return createRadioStation(mix, artLocation, remoteSeedId, seedType, includeFeed, maxSize);
        } finally {
            if (isWoodstockUser) {
                this.mWoodstockManager.releaseLock("create radio station");
            }
        }
    }

    private Pair<Long, List<Track>> createRadioStation(MixDescriptor mix, String artLocation, String remoteSeedId, int seedType, boolean includeFeed, int maxSize) {
        Pair<Long, List<Track>> pair;
        ImageRefJson findImage;
        int contentFilter = this.mMusicPreferences.getContentFilter();
        Account streamingAccount = this.mMusicPreferences.getStreamingAccount();
        Pair<Long, List<Track>> pair2 = null;
        if (streamingAccount == null) {
            Log.e("PlayQueueFeeder", "Failed to get account");
            return null;
        }
        try {
            try {
                SyncableRadioStation syncableRadioStation = new SyncableRadioStation();
                syncableRadioStation.mClientId = Store.generateClientId();
                syncableRadioStation.mRecentTimestampMicrosec = System.currentTimeMillis() * 1000;
                syncableRadioStation.mImageType = 1;
                syncableRadioStation.mSeed = RadioSeed.createRadioSeed(remoteSeedId, seedType);
                RadioEditStationsResponse createRadioStation = this.mCloudClient.createRadioStation(syncableRadioStation, includeFeed, maxSize, contentFilter, mix.getSearchEntryContext());
                if (RadioEditStationsResponse.validateResponse(createRadioStation)) {
                    try {
                        if (false) { throw (IOException) null; }
                        if (createRadioStation.mMutateResponses != null && createRadioStation.mMutateResponses.size() != 0) {
                            RadioEditStationsResponse.MutateResponse mutateResponse = createRadioStation.mMutateResponses.get(0);
                            if (ConfigUtils.isWoodstockUser()) {
                                if (createRadioStation.mRadioConstraints == null) {
                                    Log.w("PlayQueueFeeder", "createRadioStation: Invalid woodstock response");
                                    return null;
                                }
                                ArrayList arrayList = new ArrayList();
                                if (mutateResponse.mRadioStation.mSkipEventHistory == null) {
                                    Log.wtf("PlayQueueFeeder", "createRadioStation: Missing skip history");
                                    return null;
                                }
                                for (SkipEvent skipEvent : mutateResponse.mRadioStation.mSkipEventHistory) {
                                    arrayList.add(Long.valueOf(skipEvent.mSkipTimeMillis));
                                }
                                this.mWoodstockManager.update(mutateResponse.mId, false, mutateResponse.mRadioStation.mSessionToken, arrayList, createRadioStation.mRadioConstraints.mSkipsAllowed, createRadioStation.mRadioConstraints.mSkipEnforcementPeriodMillis, createRadioStation.mRadioConstraints.mPrefetchesAllowed, createRadioStation.mRadioConstraints.mPrefetchLeadTimeMillis);
                                List<Track> list = mutateResponse.mRadioStation.mTracks;
                                if (list != null) {
                                    ArrayList arrayList2 = new ArrayList();
                                    for (Track track : list) {
                                        Log.d(WoodstockManager.TAG, String.format("update: nid=%s wentryId=%s ", track.mNautilusId, track.mWentryId));
                                        if (track.mAudioAd) {
                                            arrayList2.add(track.mStoreId);
                                        }
                                    }
                                    if (!arrayList2.isEmpty()) {
                                        SoundAdsManager.initialize(this.mContext);
                                        SoundAdsManager.getInstance().addSoundAds(arrayList2);
                                    }
                                }
                            }
                            List<ImageRefJson> list2 = mutateResponse.mRadioStation.mImageUrls;
                            if (list2 != null) {
                                if (seedType == 4 && !list2.isEmpty()) {
                                    syncableRadioStation.setImageUrls(Collections.singletonList(SyncableRadioStation.getArtistRadioImageRefJson(list2)));
                                } else {
                                    String[] strArr = new String[list2.size()];
                                    Iterator<ImageRefJson> it = list2.iterator();
                                    for (int i = 0; i < list2.size(); i++) {
                                        strArr[i] = it.next().mUrl;
                                    }
                                    syncableRadioStation.setImageUrls(strArr);
                                }
                            }
                            String str = mutateResponse.mRadioStation.mName;
                            String str2 = mutateResponse.mId;
                            List<Track> list3 = mutateResponse.mRadioStation.mTracks;
                            String str3 = mutateResponse.mRadioStation.mByline;
                            pair2 = null;
                            RadioStation formatAsRadioStation = syncableRadioStation.formatAsRadioStation(null);
                            List<ImageRefJson> list4 = mutateResponse.mRadioStation.mArtComposites;
                            if (formatAsRadioStation.getArtCompositeSquare() == null && (findImage = ImageRefJson.findImage(list4, 1)) != null) {
                                formatAsRadioStation.setArtCompositeSquare(findImage.mUrl);
                            }
                            if (formatAsRadioStation.getArtCompositeWide() == null) {
                                ImageRefJson findImage2 = ImageRefJson.findImage(list4, 2);
                                if (findImage2 == null) {
                                    findImage2 = ImageRefJson.findImage(list4, 4);
                                }
                                if (findImage2 != null) {
                                    formatAsRadioStation.setArtCompositeSquare(findImage2.mUrl);
                                }
                            }
                            formatAsRadioStation.setName(str);
                            formatAsRadioStation.setBylineText(str3);
                            if (mix.getStartContext() != null) {
                                formatAsRadioStation.setContentCategory(mix.getStartContext().getContentCategory());
                            }
                            formatAsRadioStation.setSourceId(str2);
                            formatAsRadioStation.setSourceAccount(Store.computeAccountHash(streamingAccount));
                            formatAsRadioStation.setNeedsSync(false);
                            long saveOrTransitionRadioStation = this.mStore.saveOrTransitionRadioStation(formatAsRadioStation);
                            if (saveOrTransitionRadioStation == -1) {
                                saveOrTransitionRadioStation = this.mStore.getRadioLocalIdBySeedAndType(remoteSeedId, seedType);
                            }
                            if (saveOrTransitionRadioStation == -1) {
                                return null;
                            }
                            return new Pair<>(Long.valueOf(saveOrTransitionRadioStation), list3);
                        }
                        Log.wtf("PlayQueueFeeder", "createRadioStation: Missing mutate stations response", new Throwable());
                        return null;
                    } catch (IOException e) {
                        e = e;
                        pair = null;
                        Log.e("PlayQueueFeeder", "Failed to create radio station: ", e);
                        return pair;
                    }
                }
                return null;
            } catch (InterruptedException e2) {
                Log.w("PlayQueueFeeder", "Interrupted while creating radio station");
                return null;
            }
        } catch (IOException e) {
            pair = pair2;
        }
        throw new AssertionError("Unreachable");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateRadioStation(long radioId) {
        if (ConfigUtils.getUpsyncRadioTimestamp()) {
            if (this.mMusicPreferences.getStreamingAccount() == null) {
                Log.e("PlayQueueFeeder", "Failed to get account");
            }
            DatabaseWrapper beginWriteTxn = this.mStore.beginWriteTxn();
            boolean z = false;
            try {
                if (RadioStation.read(beginWriteTxn, radioId) == null) {
                    Log.w("PlayQueueFeeder", "Requested radio is not found");
                } else {
                    ContentValues contentValues = new ContentValues(1);
                    contentValues.put("RecentTimestamp", Long.valueOf(System.currentTimeMillis() * 1000));
                    contentValues.put("_sync_dirty", (Integer) 1);
                    if (beginWriteTxn.update("RADIO_STATIONS", contentValues, "Id=?", new String[]{String.valueOf(radioId)}) == 1) {
                        z = true;
                    }
                }
                if (z) {
                    this.mContext.getContentResolver().notifyChange(MusicContent.RadioStations.CONTENT_URI, (ContentObserver) null, true);
                }
            } finally {
                this.mStore.endWriteTxn(beginWriteTxn, false);
            }
        }
    }

    private void addRadioToRecentAsync(final long radioId, final boolean isInitialRequest) {
        final Context context = this.mContext;
        AsyncWorkers.runAsync(AsyncWorkers.getBackendServiceWorker(), new Runnable() { // from class: com.google.android.music.mix.PlayQueueFeeder.1
            @Override // java.lang.Runnable
            public void run() {
                RecentItemsManager.addRecentlyPlayedRadio(context, radioId, System.currentTimeMillis());
                if (isInitialRequest) {
                    PlayQueueFeeder.this.updateRadioStation(radioId);
                }
            }
        });
    }

    private static synchronized boolean isRequestAllowed(MixDescriptor mix) {
        synchronized (PlayQueueFeeder.class) {
            if (mix == null) {
                Log.w("PlayQueueFeeder", "isRequestAllowed: mix descriptor is null");
                return false;
            }
            long currentTimeMillis = System.currentTimeMillis();
            if (sLastMixDescriptor != null && sLastMixDescriptor.equals(mix)) {
                if (currentTimeMillis - sStartOfMeasuredPeriod < 10000) {
                    int i = sRequestPerMeasuredPeriod + 1;
                    sRequestPerMeasuredPeriod = i;
                    if (i > 5) {
                        Log.w("PlayQueueFeeder", String.format("Too many requests per measured period num=%s period=%s ", Integer.valueOf(i), 10000));
                        return false;
                    }
                } else {
                    sStartOfMeasuredPeriod = currentTimeMillis;
                    sRequestPerMeasuredPeriod = 0;
                }
            } else {
                sLastMixDescriptor = mix;
                sRequestPerMeasuredPeriod = 0;
            }
            return true;
        }
    }

    static int getMaxMixSize(Context context, List<ContentIdentifier> recentlyPlayed, boolean useFastFirstTrack) {
        int maxMixSize;
        if (Feature.get().isFastFirstTrackEnabled(context) && useFastFirstTrack && (recentlyPlayed == null || recentlyPlayed.size() == 0)) {
            maxMixSize = 1;
        } else {
            maxMixSize = getMaxMixSize(context.getContentResolver());
        }
        if (LOGV) {
            StringBuilder sb = new StringBuilder(36);
            sb.append("Setting max mix size to: ");
            sb.append(maxMixSize);
            Log.d("PlayQueueFeeder", sb.toString());
        }
        return maxMixSize;
    }

    private static int getMaxMixSize(ContentResolver resolver) {
        return Gservices.getInt(resolver, "music_radio_feed_size", 25);
    }
}
