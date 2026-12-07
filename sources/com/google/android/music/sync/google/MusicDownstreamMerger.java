package com.google.android.music.sync.google;

import java.io.IOException;
import android.accounts.Account;
import android.content.Context;
import android.database.ContentObserver;
import android.database.sqlite.SQLiteStatement;
import android.util.Log;
import com.google.android.music.Factory;
import com.google.android.music.api.PublicContentProviderConstants;
import com.google.android.music.download.ContentIdentifier;
import com.google.android.music.firebase.appindex.AppIndex;
import com.google.android.music.store.BlacklistItem;
import com.google.android.music.store.DataNotFoundException;
import com.google.android.music.store.DatabaseWrapper;
import com.google.android.music.store.InvalidDataException;
import com.google.android.music.store.MusicContent;
import com.google.android.music.store.MusicFile;
import com.google.android.music.store.PlayList;
import com.google.android.music.store.PlayListDatabaseRepository;
import com.google.android.music.store.PodcastEpisode;
import com.google.android.music.store.PodcastSeries;
import com.google.android.music.store.RadioStation;
import com.google.android.music.store.RecentItemsManager;
import com.google.android.music.store.Store;
import com.google.android.music.store.utils.DatabaseWrapperProvider;
import com.google.android.music.sync.common.AbstractSyncAdapter;
import com.google.android.music.sync.common.DownstreamMerger;
import com.google.android.music.sync.common.ProviderException;
import com.google.android.music.sync.common.QueueableSyncEntity;
import com.google.android.music.sync.common.SoftSyncException;
import com.google.android.music.sync.google.model.SyncableBlacklistItem;
import com.google.android.music.sync.google.model.SyncablePlaylist;
import com.google.android.music.sync.google.model.SyncablePlaylistEntry;
import com.google.android.music.sync.google.model.SyncablePodcastEpisode;
import com.google.android.music.sync.google.model.SyncablePodcastSeries;
import com.google.android.music.sync.google.model.SyncableRadioStation;
import com.google.android.music.sync.google.model.Track;
import com.google.android.music.utils.DebugUtils;
import com.google.android.music.utils.IOUtils;
import com.google.android.music.utils.async.AsyncWorkers;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes2.dex */
class MusicDownstreamMerger extends DownstreamMerger {
    private final Account mAccount;
    private MusicBlockMerger mBlockMerger;
    private final Context mContext;
    private DatabaseWrapper mDb;
    private long mLastNotificationTimeNs;
    private long mNotificationPeriodNs;
    private final Map<String, Object> mProtocolState;
    private final int mRemoteAccount;
    private final Store mStore;
    private boolean mUpdateRecentItemsIncrementally;
    private final boolean mUseVerboseLogging;

    public MusicDownstreamMerger(AbstractSyncAdapter.DownstreamMergeQueue mergeQueue, int maxBlockSize, Context context, Map<String, Object> protocolState, String logTag) {
        super(mergeQueue, maxBlockSize, logTag);
        this.mUpdateRecentItemsIncrementally = true;
        this.mNotificationPeriodNs = 1000000000L;
        this.mRemoteAccount = ((Integer) Integer.class.cast(protocolState.get("remote_account"))).intValue();
        this.mStore = Store.getInstance(context);
        this.mProtocolState = protocolState;
        this.mAccount = (Account) Account.class.cast(protocolState.get(PublicContentProviderConstants.Account.PATH));
        this.mContext = context;
        this.mUseVerboseLogging = DebugUtils.isLoggable(DebugUtils.MusicTag.SYNC);
    }

    @Override // com.google.android.music.sync.common.DownstreamMerger
    public void onStartMergeBlock() {
        this.mDb = this.mStore.beginWriteTxn();
        this.mBlockMerger = new MusicBlockMerger(this.mContext, this.mDb, this.mProtocolState, this.mUseVerboseLogging, this.mTag, this.mRemoteAccount, this.mStore.newDatabaseWrapperProvider());
    }

    private void saveLastModifiedTimeIfLatest(QueueableSyncEntity serverEntity) {
        if (serverEntity instanceof Track) {
            long j = ((Track) Track.class.cast(serverEntity)).mLastModifiedTimestamp;
            if (((Long) Long.class.cast(this.mProtocolState.get("merger_track_version"))).longValue() < j) {
                this.mProtocolState.put("merger_track_version", Long.valueOf(j));
            }
        } else if (serverEntity instanceof SyncablePlaylist) {
            long j2 = ((SyncablePlaylist) SyncablePlaylist.class.cast(serverEntity)).mLastModifiedTimestamp;
            if (((Long) Long.class.cast(this.mProtocolState.get("merger_playlist_version"))).longValue() < j2) {
                this.mProtocolState.put("merger_playlist_version", Long.valueOf(j2));
            }
        } else if (serverEntity instanceof SyncablePlaylistEntry) {
            long j3 = ((SyncablePlaylistEntry) SyncablePlaylistEntry.class.cast(serverEntity)).mLastModifiedTimestamp;
            if (((Long) Long.class.cast(this.mProtocolState.get("merger_plentry_version"))).longValue() < j3) {
                this.mProtocolState.put("merger_plentry_version", Long.valueOf(j3));
            }
        } else if (serverEntity instanceof SyncableRadioStation) {
            long j4 = ((SyncableRadioStation) SyncableRadioStation.class.cast(serverEntity)).mLastModifiedTimestamp;
            if (((Long) Long.class.cast(this.mProtocolState.get("merger_radio_station_version"))).longValue() < j4) {
                this.mProtocolState.put("merger_radio_station_version", Long.valueOf(j4));
            }
        } else if (serverEntity instanceof SyncableBlacklistItem) {
            long j5 = ((SyncableBlacklistItem) SyncableBlacklistItem.class.cast(serverEntity)).mDismissalTimestampMillsec;
            if (((Long) Long.class.cast(this.mProtocolState.get("merger_blacklist_item_version"))).longValue() < j5) {
                this.mProtocolState.put("merger_blacklist_item_version", Long.valueOf(j5));
            }
        }
    }

    @Override // com.google.android.music.sync.common.DownstreamMerger
    public void processMergeItem(QueueableSyncEntity serverEntity, QueueableSyncEntity clientEntity) {
        if (this.mBlockMerger.processMergeItem(serverEntity, clientEntity)) {
            saveLastModifiedTimeIfLatest(serverEntity);
        }
    }

    @Override // com.google.android.music.sync.common.DownstreamMerger
    public void onEndMergeBlock(boolean isBlockMergeSuccessful) throws SoftSyncException {
        try {
            if (isBlockMergeSuccessful) {
                try {
                    ClientSyncStateHelpers.set(this.mDb, this.mAccount, ClientSyncStateHelpers.newBuilder().setRemoteAccount(((Integer) Integer.class.cast(this.mProtocolState.get("remote_account"))).intValue()).setRemoteTrackVersion(((Long) Long.class.cast(this.mProtocolState.get("merger_track_version"))).longValue()).setRemotePlaylistVersion(((Long) Long.class.cast(this.mProtocolState.get("merger_playlist_version"))).longValue()).setRemotePlentryVersion(((Long) Long.class.cast(this.mProtocolState.get("merger_plentry_version"))).longValue()).setRemoteRadioStationVersion(((Long) Long.class.cast(this.mProtocolState.get("merger_radio_station_version"))).longValue()).setRemoteBlacklistItemVersion(((Long) Long.class.cast(this.mProtocolState.get("merger_blacklist_item_version"))).longValue()).setRemotePodcastSeriesToken((String) String.class.cast(this.mProtocolState.get("podcast_series_token"))).setRemotePodcastEpisodeToken((String) String.class.cast(this.mProtocolState.get("podcast_episode_token"))).setEtagTrack((String) String.class.cast(this.mProtocolState.get("etag_track"))).setEtagPlaylist((String) String.class.cast(this.mProtocolState.get("etag_playlist"))).setEtagPlaylistEntry((String) String.class.cast(this.mProtocolState.get("etag_playlist_entry"))).build());
                } catch (ProviderException e) {
                    throw new SoftSyncException("Unable to set the sync state: ", e);
                }
            }
            if (Log.isLoggable("MusicSyncAdapter", 2)) {
                Log.v("MusicSyncAdapter", "Merger: End of block.");
            }
            if (isBlockMergeSuccessful) {
                if (this.mUpdateRecentItemsIncrementally) {
                    if (RecentItemsManager.countRecentItems(this.mContext) >= 50) {
                        this.mUpdateRecentItemsIncrementally = false;
                    } else {
                        RecentItemsManager.updateRecentItemsAsync(this.mContext);
                    }
                }
                long nanoTime = System.nanoTime();
                if (nanoTime - this.mLastNotificationTimeNs >= this.mNotificationPeriodNs) {
                    this.mContext.getContentResolver().notifyChange(MusicContent.CONTENT_URI, (ContentObserver) null, false);
                    this.mLastNotificationTimeNs = nanoTime;
                    this.mNotificationPeriodNs = Math.min(10000000000L, this.mNotificationPeriodNs + 1000000000);
                }
            }
        } finally {
            this.mBlockMerger.safelyCloseStatements();
            this.mStore.endWriteTxn(this.mDb, isBlockMergeSuccessful);
            this.mDb = null;
            if (isBlockMergeSuccessful) {
                this.mBlockMerger.cleanupLocallyCachedFiles();
            }
        }
    }

    /* loaded from: classes2.dex */
    public static class MusicBlockMerger {
        private final AppIndex mAppIndex;
        private List<String> mCacheFilepaths;
        private final Context mContext;
        private final DatabaseWrapper mDb;
        private SQLiteStatement mDeletePlaylistStatement;
        private SQLiteStatement mDeletePlentryStatement;
        private SQLiteStatement mDeletePodcastEpisodeDependentMusicStatement;
        private SQLiteStatement mDeletePodcastEpisodeOwningSeriesStatement;
        private SQLiteStatement mDeletePodcastEpisodeStatement;
        private SQLiteStatement mDeletePodcastSeriesDependentEpisodesStatement;
        private SQLiteStatement mDeletePodcastSeriesDependentMusicStatement;
        private SQLiteStatement mDeletePodcastSeriesStatement;
        private SQLiteStatement mInsertBlacklistItemStatement;
        private SQLiteStatement mInsertPlaylistStatement;
        private SQLiteStatement mInsertPlentryStatement;
        private SQLiteStatement mInsertPodcastEpisodeStatement;
        private SQLiteStatement mInsertPodcastSeriesStatement;
        private SQLiteStatement mInsertRadioStationStatement;
        private SQLiteStatement mInsertTrackStatement;
        private PlayListDatabaseRepository mPlayListDatabaseRepository;
        private final Map<String, Object> mProtocolState;
        private final int mRemoteAccount;
        private final String mTag;
        private SQLiteStatement mUpdatePlaylistStatement;
        private SQLiteStatement mUpdatePlentryStatement;
        private SQLiteStatement mUpdatePodcastEpisodeStatement;
        private SQLiteStatement mUpdatePodcastSeriesStatement;
        private SQLiteStatement mUpdateRadioStationStatement;
        private SQLiteStatement mUpdateTrackStatement;
        private final boolean mUseVerboseLogging;
        private final MusicFile mMusicFile = new MusicFile();
        private final PlayList mPlayList = new PlayList();
        private final PlayListDatabaseRepository.Item mPlaylistItem = new PlayListDatabaseRepository.Item();
        private final PodcastSeries mPodcastSeries = new PodcastSeries();
        private final PodcastEpisode mPodcastEpisode = new PodcastEpisode();
        private final RadioStation mRadioStation = new RadioStation();
        private final BlacklistItem mBlacklistItem = new BlacklistItem();

        public MusicBlockMerger(Context context, DatabaseWrapper db, Map<String, Object> protcolState, boolean useVerboseLogging, String logTag, int remoteAccount, DatabaseWrapperProvider dbProvider) {
            this.mContext = context;
            this.mDb = db;
            this.mProtocolState = protcolState;
            this.mUseVerboseLogging = useVerboseLogging;
            this.mTag = logTag;
            this.mRemoteAccount = remoteAccount;
            this.mPlayListDatabaseRepository = new PlayListDatabaseRepository(this.mContext);
            this.mAppIndex = Factory.getAppIndex(context);
        }

        public boolean processMergeItem(QueueableSyncEntity serverEntity, QueueableSyncEntity clientEntity) {
            if (serverEntity instanceof Track) {
                return processMergeTrackImpl((Track) Track.class.cast(serverEntity), (Track) Track.class.cast(clientEntity));
            }
            if (serverEntity instanceof SyncablePlaylist) {
                return processMergePlaylistImpl((SyncablePlaylist) SyncablePlaylist.class.cast(serverEntity), (SyncablePlaylist) SyncablePlaylist.class.cast(clientEntity));
            }
            if (serverEntity instanceof SyncablePlaylistEntry) {
                return processMergeEntryImpl((SyncablePlaylistEntry) SyncablePlaylistEntry.class.cast(serverEntity), (SyncablePlaylistEntry) SyncablePlaylistEntry.class.cast(clientEntity));
            }
            if (serverEntity instanceof SyncableRadioStation) {
                return processMergeRadioStationImpl((SyncableRadioStation) SyncableRadioStation.class.cast(serverEntity), (SyncableRadioStation) SyncableRadioStation.class.cast(clientEntity));
            }
            if (serverEntity instanceof SyncableBlacklistItem) {
                return processMergeBlacklistItemImpl((SyncableBlacklistItem) SyncableBlacklistItem.class.cast(serverEntity), (SyncableBlacklistItem) SyncableBlacklistItem.class.cast(clientEntity));
            }
            if (serverEntity instanceof SyncablePodcastSeries) {
                return processMergePodcastSeriesItemImpl((SyncablePodcastSeries) SyncablePodcastSeries.class.cast(serverEntity), (SyncablePodcastSeries) SyncablePodcastSeries.class.cast(clientEntity));
            }
            if (serverEntity instanceof SyncablePodcastEpisode) {
                return processMergePodcastEpisodeItemImpl((SyncablePodcastEpisode) SyncablePodcastEpisode.class.cast(serverEntity), (SyncablePodcastEpisode) SyncablePodcastEpisode.class.cast(clientEntity));
            }
            return false;
        }

        private boolean processMergeEntryImpl(SyncablePlaylistEntry serverEntry, SyncablePlaylistEntry clientEntry) {
            IOException e = null;
            try {
            } catch (InvalidDataException e_caught) {
                Log.e(this.mTag, "Unable to merge a playlist entry.  Skipping entry.", e_caught);
                return false;
            }
            if (serverEntry.mIsDeleted) {
                if (this.mUseVerboseLogging) {
                    String str = this.mTag;
                    String str2 = serverEntry.mRemoteId;
                    String str3 = serverEntry.mRemotePlaylistId;
                    long j = serverEntry.mLastModifiedTimestamp;
                    StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 62 + String.valueOf(str3).length());
                    sb.append("Deleting plentry ");
                    sb.append(str2);
                    sb.append(" in playlist ");
                    sb.append(str3);
                    sb.append(" at version ");
                    sb.append(j);
                    Log.v(str, sb.toString());
                }
                if (this.mDeletePlentryStatement == null) {
                    this.mDeletePlentryStatement = PlayListDatabaseRepository.Item.compileItemDeleteStatement(this.mDb);
                }
                PlayListDatabaseRepository.Item.deleteBySourceInfo(this.mDeletePlentryStatement, this.mRemoteAccount, serverEntry.mRemoteId);
                return true;
            }
            if (clientEntry == null) {
                this.mPlaylistItem.reset();
                serverEntry.formatAsPlayListItem(this.mPlaylistItem);
                this.mPlaylistItem.setSourceAccount(this.mRemoteAccount);
                try {
                    this.mPlaylistItem.setMusicId(Store.getMusicIdForSourceId(this.mDb, this.mRemoteAccount, serverEntry.mTrackId));
                    if (this.mPlayList == null) {
                        String sourceId = this.mPlaylistItem.getSourceId();
                        String str4 = serverEntry.mRemotePlaylistId;
                        StringBuilder sb2 = new StringBuilder(String.valueOf(sourceId).length() + 80 + String.valueOf(str4).length());
                        sb2.append("Trying into insert a playlist entry ");
                        sb2.append(sourceId);
                        sb2.append(" into a playlist ");
                        sb2.append(str4);
                        sb2.append(" that doesn't exist locally");
                        Log.w("MusicSyncAdapter", sb2.toString());
                        return false;
                    }
                    this.mPlayList.reset();
                    this.mPlayListDatabaseRepository.readPlayList(this.mDb, Integer.toString(this.mRemoteAccount), serverEntry.mRemotePlaylistId, this.mPlayList);
                    this.mPlaylistItem.setListId(this.mPlayList.getId());
                    if (this.mUseVerboseLogging) {
                        String str5 = this.mTag;
                        String str6 = serverEntry.mRemoteId;
                        String str7 = serverEntry.mRemotePlaylistId;
                        long j2 = serverEntry.mLastModifiedTimestamp;
                        StringBuilder sb3 = new StringBuilder(String.valueOf(str6).length() + 63 + String.valueOf(str7).length());
                        sb3.append("Inserting plentry ");
                        sb3.append(str6);
                        sb3.append(" in playlist ");
                        sb3.append(str7);
                        sb3.append(" at version ");
                        sb3.append(j2);
                        Log.v(str5, sb3.toString());
                    }
                    if (this.mInsertPlentryStatement == null) {
                        this.mInsertPlentryStatement = PlayListDatabaseRepository.Item.compileItemInsertStatement(this.mDb);
                    }
                    this.mPlaylistItem.insertItem(this.mInsertPlentryStatement);
                    return true;
                } catch (FileNotFoundException e2) {
                    String valueOf = String.valueOf(serverEntry.mTrackId);
                    Log.w("MusicSyncAdapter", valueOf.length() != 0 ? "Failed to process a playlist entry insert for item id: ".concat(valueOf) : new String("Failed to process a playlist entry insert for item id: "));
                    return false;
                }
            }
            PlayListDatabaseRepository.Item encapsulatedItem = clientEntry.getEncapsulatedItem();
            serverEntry.formatAsPlayListItem(encapsulatedItem);
            try {
                encapsulatedItem.setMusicId(Store.getMusicIdForSourceId(this.mDb, this.mRemoteAccount, serverEntry.mTrackId));
                if (this.mUseVerboseLogging) {
                    String str8 = this.mTag;
                    String str9 = serverEntry.mRemoteId;
                    String str10 = serverEntry.mRemotePlaylistId;
                    long j3 = serverEntry.mLastModifiedTimestamp;
                    StringBuilder sb4 = new StringBuilder(String.valueOf(str9).length() + 62 + String.valueOf(str10).length());
                    sb4.append("Updating plentry ");
                    sb4.append(str9);
                    sb4.append(" in playlist ");
                    sb4.append(str10);
                    sb4.append(" at version ");
                    sb4.append(j3);
                    Log.v(str8, sb4.toString());
                }
                if (this.mUpdatePlentryStatement == null) {
                    this.mUpdatePlentryStatement = PlayListDatabaseRepository.Item.compileItemUpdateStatement(this.mDb);
                }
                encapsulatedItem.setNeedsSync(false);
                encapsulatedItem.update(this.mUpdatePlentryStatement);
                return true;
            } catch (FileNotFoundException e3) {
                String valueOf2 = String.valueOf(serverEntry.mTrackId);
                Log.w("MusicSyncAdapter", valueOf2.length() != 0 ? "Failed to process a playlist entry update for item id: ".concat(valueOf2) : new String("Failed to process a playlist entry update for item id: "));
                return false;
            }
            Log.e(this.mTag, "Unable to merge a playlist entry.  Skipping entry.", e);
            return false;
        }

        private boolean processMergePlaylistImpl(SyncablePlaylist serverPlaylist, SyncablePlaylist clientPlaylist) {
            try {
                if (serverPlaylist.mIsDeleted) {
                    if (this.mUseVerboseLogging) {
                        String str = this.mTag;
                        String str2 = serverPlaylist.mRemoteId;
                        long j = serverPlaylist.mLastModifiedTimestamp;
                        StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 50);
                        sb.append("Deleting playlist ");
                        sb.append(str2);
                        sb.append(" at version ");
                        sb.append(j);
                        Log.v(str, sb.toString());
                    }
                    if (this.mDeletePlaylistStatement == null) {
                        this.mDeletePlaylistStatement = this.mPlayListDatabaseRepository.compilePlaylistDeleteStatement(this.mDb);
                    }
                    this.mPlayListDatabaseRepository.deleteBySourceInfo(this.mDeletePlaylistStatement, this.mRemoteAccount, serverPlaylist.mRemoteId, clientPlaylist != null ? clientPlaylist.getLocalId() : -1L);
                    return true;
                } else if (clientPlaylist == null) {
                    this.mPlayList.reset();
                    serverPlaylist.formatAsPlayList(this.mPlayList);
                    this.mPlayList.setSourceAccount(this.mRemoteAccount);
                    this.mPlayList.setNeedsSync(false);
                    if (this.mUseVerboseLogging) {
                        String str3 = this.mTag;
                        String str4 = serverPlaylist.mRemoteId;
                        long j2 = serverPlaylist.mLastModifiedTimestamp;
                        StringBuilder sb2 = new StringBuilder(String.valueOf(str4).length() + 51);
                        sb2.append("Inserting playlist ");
                        sb2.append(str4);
                        sb2.append(" at version ");
                        sb2.append(j2);
                        Log.v(str3, sb2.toString());
                    }
                    if (this.mInsertPlaylistStatement == null) {
                        this.mInsertPlaylistStatement = this.mPlayListDatabaseRepository.compilePlayListInsertStatement(this.mDb);
                    }
                    if (this.mPlayListDatabaseRepository.insertList(this.mInsertPlaylistStatement, this.mPlayList) <= 0) {
                        return false;
                    }
                    return true;
                } else {
                    PlayList encapsulatedPlayList = clientPlaylist.getEncapsulatedPlayList();
                    serverPlaylist.formatAsPlayList(encapsulatedPlayList);
                    encapsulatedPlayList.setSourceAccount(this.mRemoteAccount);
                    encapsulatedPlayList.setNeedsSync(false);
                    if (this.mUseVerboseLogging) {
                        String str5 = this.mTag;
                        String str6 = serverPlaylist.mRemoteId;
                        long j3 = serverPlaylist.mLastModifiedTimestamp;
                        long id = encapsulatedPlayList.getId();
                        StringBuilder sb3 = new StringBuilder(String.valueOf(str6).length() + 85);
                        sb3.append("Updating playlist ");
                        sb3.append(str6);
                        sb3.append(" at version ");
                        sb3.append(j3);
                        sb3.append(" with local id ");
                        sb3.append(id);
                        Log.v(str5, sb3.toString());
                    }
                    if (this.mUpdatePlaylistStatement == null) {
                        this.mUpdatePlaylistStatement = this.mPlayListDatabaseRepository.compilePlayListUpdateStatement(this.mDb);
                    }
                    encapsulatedPlayList.setNeedsSync(false);
                    this.mPlayListDatabaseRepository.update(this.mUpdatePlaylistStatement, encapsulatedPlayList);
                    return true;
                }
            } catch (InvalidDataException e) {
                Log.e(this.mTag, "Unable to merge a playlist.  Skipping entry.", e);
                return false;
            }
        }

        private boolean processMergeTrackImpl(Track serverTrack, Track clientTrack) {
            MusicFile readMusicFile;
            try {
                if (serverTrack.mIsDeleted) {
                    if (this.mUseVerboseLogging) {
                        String str = this.mTag;
                        String str2 = serverTrack.mRemoteId;
                        long j = serverTrack.mLastModifiedTimestamp;
                        StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 47);
                        sb.append("Deleting track ");
                        sb.append(str2);
                        sb.append(" at version ");
                        sb.append(j);
                        Log.v(str, sb.toString());
                    }
                    if (clientTrack != null && clientTrack.getLocalId() != -1) {
                        this.mAppIndex.deleteTrack(clientTrack.getLocalId());
                    }
                    String deleteAndGetLocalCacheFilepath = MusicFile.deleteAndGetLocalCacheFilepath(this.mContext, this.mDb, this.mRemoteAccount, serverTrack.mRemoteId);
                    if (deleteAndGetLocalCacheFilepath != null) {
                        if (this.mCacheFilepaths == null) {
                            this.mCacheFilepaths = new ArrayList();
                        }
                        this.mCacheFilepaths.add(deleteAndGetLocalCacheFilepath);
                    }
                } else {
                    if (serverTrack.getTrackType() == 7 && (readMusicFile = MusicFile.readMusicFile(this.mDb, String.valueOf(this.mRemoteAccount), serverTrack.getNormalizedNautilusId(), null)) != null) {
                        clientTrack = Track.parse(readMusicFile);
                    }
                    if (clientTrack == null) {
                        this.mMusicFile.reset();
                        serverTrack.formatAsMusicFile(this.mMusicFile);
                        this.mMusicFile.setSourceAccount(this.mRemoteAccount);
                        if (this.mUseVerboseLogging) {
                            String str3 = this.mTag;
                            String effectiveRemoteId = serverTrack.getEffectiveRemoteId();
                            long j2 = serverTrack.mLastModifiedTimestamp;
                            StringBuilder sb2 = new StringBuilder(String.valueOf(effectiveRemoteId).length() + 48);
                            sb2.append("Inserting track ");
                            sb2.append(effectiveRemoteId);
                            sb2.append(" at version ");
                            sb2.append(j2);
                            Log.v(str3, sb2.toString());
                        }
                        if (this.mInsertTrackStatement == null) {
                            this.mInsertTrackStatement = MusicFile.compileMusicInsertStatement(this.mDb);
                        }
                        long insertMusicFile = this.mMusicFile.insertMusicFile(this.mInsertTrackStatement);
                        if (insertMusicFile > 0) {
                            if (this.mMusicFile.getDomain() == ContentIdentifier.Domain.DEFAULT) {
                                this.mAppIndex.indexTrack(insertMusicFile);
                            }
                        } else {
                            String valueOf = String.valueOf(serverTrack);
                            StringBuilder sb3 = new StringBuilder(String.valueOf(valueOf).length() + 45);
                            sb3.append("Not indexing track without local id srvTrack:");
                            sb3.append(valueOf);
                            Log.w("MusicDownstreamMerger", sb3.toString());
                        }
                        if (this.mMusicFile.isPurchasedTrack() && System.currentTimeMillis() - this.mMusicFile.getAddedTime() < MusicSyncAdapter.NEW_PURCHASED_NOTIFICATION_TIME_MS) {
                            if (((AtomicInteger) this.mProtocolState.get("new_purchased_count")).incrementAndGet() == 1) {
                                this.mProtocolState.put("new_purchased_album_name", this.mMusicFile.getAlbumName());
                                this.mProtocolState.put("new_purchased_artist_name", this.mMusicFile.getAlbumArtist());
                                this.mProtocolState.put("new_purchased_albumId", Long.valueOf(this.mMusicFile.getAlbumId()));
                                this.mProtocolState.put("new_purchased_song_title", this.mMusicFile.getTitle());
                            } else if (((Long) this.mProtocolState.get("new_purchased_albumId")).longValue() != this.mMusicFile.getAlbumId()) {
                                this.mProtocolState.put("new_purchased_same_album", false);
                            }
                        }
                    } else {
                        MusicFile encapsulatedMusicFile = clientTrack.getEncapsulatedMusicFile();
                        serverTrack.formatAsMusicFile(encapsulatedMusicFile);
                        encapsulatedMusicFile.setSourceAccount(this.mRemoteAccount);
                        if (this.mUseVerboseLogging) {
                            String str4 = this.mTag;
                            String effectiveRemoteId2 = serverTrack.getEffectiveRemoteId();
                            long j3 = serverTrack.mLastModifiedTimestamp;
                            long localId = encapsulatedMusicFile.getLocalId();
                            StringBuilder sb4 = new StringBuilder(String.valueOf(effectiveRemoteId2).length() + 82);
                            sb4.append("Updating track ");
                            sb4.append(effectiveRemoteId2);
                            sb4.append(" at version ");
                            sb4.append(j3);
                            sb4.append(" with local id ");
                            sb4.append(localId);
                            Log.v(str4, sb4.toString());
                        }
                        if (this.mUpdateTrackStatement == null) {
                            this.mUpdateTrackStatement = MusicFile.compileFullUpdateStatement(this.mDb);
                        }
                        encapsulatedMusicFile.updateMusicFile(this.mUpdateTrackStatement, this.mDb);
                    }
                    if (this.mMusicFile.getLocalId() > 0 && this.mMusicFile.getDomain() == ContentIdentifier.Domain.DEFAULT) {
                        this.mAppIndex.indexTrack(this.mMusicFile.getLocalId());
                    } else if (clientTrack != null && clientTrack.getLocalId() > 0 && clientTrack.getDomain() == ContentIdentifier.Domain.DEFAULT) {
                        this.mAppIndex.indexTrack(clientTrack.getLocalId());
                    }
                }
                return true;
            } catch (InvalidDataException e) {
                Log.e(this.mTag, "Unable to merge a track.  Skipping entry.", e);
                return false;
            }
        }

        private boolean processMergeRadioStationImpl(SyncableRadioStation serverRadioStation, SyncableRadioStation clientRadioStation) {
            IOException e = null;
            try {
            } catch (InvalidDataException e2) {
                Log.e(this.mTag, "Unable to merge a radio station.  Skipping.", e);
                return false;
            }
            if (serverRadioStation.mIsDeleted) {
                if (this.mUseVerboseLogging) {
                    String str = this.mTag;
                    String str2 = serverRadioStation.mRemoteId;
                    long j = serverRadioStation.mLastModifiedTimestamp;
                    StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 55);
                    sb.append("Deleting radio station ");
                    sb.append(str2);
                    sb.append(" at version ");
                    sb.append(j);
                    Log.v(str, sb.toString());
                }
                RadioStation.deleteBySourceInfo(this.mDb, this.mRemoteAccount, serverRadioStation.mRemoteId);
                return true;
            }
            if (clientRadioStation == null) {
                this.mRadioStation.reset();
                try {
                    serverRadioStation.formatAsRadioStation(this.mRadioStation);
                    this.mRadioStation.setSourceAccount(this.mRemoteAccount);
                    this.mRadioStation.setNeedsSync(false);
                    if (this.mUseVerboseLogging) {
                        String str3 = this.mTag;
                        String str4 = serverRadioStation.mRemoteId;
                        long j2 = serverRadioStation.mLastModifiedTimestamp;
                        StringBuilder sb2 = new StringBuilder(String.valueOf(str4).length() + 56);
                        sb2.append("Inserting radio station ");
                        sb2.append(str4);
                        sb2.append(" at version ");
                        sb2.append(j2);
                        Log.v(str3, sb2.toString());
                    }
                    if (this.mInsertRadioStationStatement == null) {
                        this.mInsertRadioStationStatement = RadioStation.compileInsertStatement(this.mDb);
                    }
                    try {
                        this.mRadioStation.insert(this.mInsertRadioStationStatement);
                        return true;
                    } catch (RuntimeException e2) {
                        String str5 = this.mTag;
                        String valueOf = String.valueOf(serverRadioStation);
                        StringBuilder sb3 = new StringBuilder(String.valueOf(valueOf).length() + 24);
                        sb3.append("Ignoring radio station: ");
                        sb3.append(valueOf);
                        Log.w(str5, sb3.toString());
                        return true;
                    }
                } catch (IllegalArgumentException e3) {
                    String valueOf2 = String.valueOf(serverRadioStation);
                    StringBuilder sb4 = new StringBuilder(String.valueOf(valueOf2).length() + 17);
                    sb4.append("failed to parse: ");
                    sb4.append(valueOf2);
                    throw new InvalidDataException(sb4.toString());
                }
            }
            RadioStation encapsulatedRadioStation = clientRadioStation.getEncapsulatedRadioStation();
            try {
                serverRadioStation.formatAsRadioStation(encapsulatedRadioStation);
                encapsulatedRadioStation.setSourceAccount(this.mRemoteAccount);
                encapsulatedRadioStation.setNeedsSync(false);
                if (this.mUseVerboseLogging) {
                    String str6 = this.mTag;
                    String str7 = serverRadioStation.mRemoteId;
                    long j3 = serverRadioStation.mLastModifiedTimestamp;
                    long id = encapsulatedRadioStation.getId();
                    StringBuilder sb5 = new StringBuilder(String.valueOf(str7).length() + 90);
                    sb5.append("Updating radio station ");
                    sb5.append(str7);
                    sb5.append(" at version ");
                    sb5.append(j3);
                    sb5.append(" with local id ");
                    sb5.append(id);
                    Log.v(str6, sb5.toString());
                }
                if (this.mUpdateRadioStationStatement == null) {
                    this.mUpdateRadioStationStatement = RadioStation.compileUpdateStatement(this.mDb);
                }
                encapsulatedRadioStation.setNeedsSync(false);
                encapsulatedRadioStation.update(this.mUpdateRadioStationStatement);
                return true;
            } catch (IllegalArgumentException e4) {
                String valueOf3 = String.valueOf(serverRadioStation);
                StringBuilder sb6 = new StringBuilder(String.valueOf(valueOf3).length() + 17);
                sb6.append("failed to parse: ");
                sb6.append(valueOf3);
                throw new InvalidDataException(sb6.toString());
            }
            Log.e(this.mTag, "Unable to merge a radio station.  Skipping.", e);
            return false;
        }

        private boolean processMergeBlacklistItemImpl(SyncableBlacklistItem serverBlacklistItem, SyncableBlacklistItem clientBlacklistItem) {
            this.mBlacklistItem.reset();
            serverBlacklistItem.formatAsBlacklistItem(this.mBlacklistItem);
            this.mBlacklistItem.setSourceAccount(this.mRemoteAccount);
            this.mBlacklistItem.setNeedsSync(false);
            if (this.mUseVerboseLogging) {
                String str = this.mTag;
                String str2 = serverBlacklistItem.mRemoteId;
                long j = serverBlacklistItem.mDismissalTimestampMillsec;
                StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 57);
                sb.append("Inserting blacklist item ");
                sb.append(str2);
                sb.append(" at version ");
                sb.append(j);
                Log.v(str, sb.toString());
            }
            if (this.mInsertBlacklistItemStatement == null) {
                this.mInsertBlacklistItemStatement = BlacklistItem.compileInsertStatement(this.mDb);
            }
            try {
                this.mBlacklistItem.insert(this.mInsertBlacklistItemStatement);
                return true;
            } catch (RuntimeException e) {
                String str3 = this.mTag;
                String valueOf = String.valueOf(serverBlacklistItem);
                StringBuilder sb2 = new StringBuilder(String.valueOf(valueOf).length() + 25);
                sb2.append("Ignoring blacklist item: ");
                sb2.append(valueOf);
                Log.w(str3, sb2.toString());
                return false;
            }
        }

        private boolean processMergePodcastSeriesItemImpl(SyncablePodcastSeries serverItem, SyncablePodcastSeries clientItem) {
            if (clientItem == null) {
                if (!serverItem.isDeleted() && serverItem.isSubscribed()) {
                    return processPodcastSeriesInsert(serverItem);
                }
                return true;
            } else if (serverItem.isDeleted()) {
                return processPodcastSeriesDeleteIncludingPinned(serverItem.getRemoteId());
            } else {
                return processPodcastSeriesUpdate(serverItem, clientItem);
            }
        }

        private boolean processPodcastSeriesInsert(SyncablePodcastSeries serverItem) {
            this.mPodcastSeries.reset();
            serverItem.formatAsPodcastSeriesForInsert(this.mPodcastSeries);
            this.mPodcastSeries.setSourceAccount(this.mRemoteAccount);
            this.mPodcastSeries.setNeedsSync(false);
            if (this.mUseVerboseLogging) {
                String str = this.mTag;
                String valueOf = String.valueOf(serverItem.getRemoteId());
                Log.v(str, valueOf.length() != 0 ? "Inserting podcast series item ".concat(valueOf) : new String("Inserting podcast series item "));
            }
            if (this.mInsertPodcastSeriesStatement == null) {
                this.mInsertPodcastSeriesStatement = PodcastSeries.compileInsertStatement(this.mDb);
            }
            try {
                this.mPodcastSeries.insert(this.mInsertPodcastSeriesStatement);
                return true;
            } catch (RuntimeException e) {
                String str2 = this.mTag;
                String valueOf2 = String.valueOf(serverItem);
                StringBuilder sb = new StringBuilder(String.valueOf(valueOf2).length() + 30);
                sb.append("Ignoring podcast series item: ");
                sb.append(valueOf2);
                Log.w(str2, sb.toString(), e);
                return false;
            }
        }

        private boolean processPodcastSeriesDeleteIncludingPinned(String remoteId) {
            if (this.mUseVerboseLogging) {
                String str = this.mTag;
                String valueOf = String.valueOf(remoteId);
                Log.v(str, valueOf.length() != 0 ? "Deleting podcast series item ".concat(valueOf) : new String("Deleting podcast series item "));
            }
            if (this.mDeletePodcastSeriesStatement == null) {
                this.mDeletePodcastSeriesStatement = PodcastSeries.compileDeleteStatement(this.mDb);
            }
            if (this.mDeletePodcastSeriesDependentEpisodesStatement == null) {
                this.mDeletePodcastSeriesDependentEpisodesStatement = PodcastSeries.compileDeleteDependentEpisodesStatement(this.mDb);
            }
            if (this.mDeletePodcastSeriesDependentMusicStatement == null) {
                this.mDeletePodcastSeriesDependentMusicStatement = PodcastSeries.compileDeleteDependentMusicStatement(this.mDb);
            }
            try {
                PodcastSeries.delete(this.mDb, this.mDeletePodcastSeriesStatement, this.mDeletePodcastSeriesDependentEpisodesStatement, this.mDeletePodcastSeriesDependentMusicStatement, remoteId);
                return true;
            } catch (RuntimeException e) {
                String str2 = this.mTag;
                String valueOf2 = String.valueOf(remoteId);
                Log.w(str2, valueOf2.length() != 0 ? "Ignoring podcast series item: ".concat(valueOf2) : new String("Ignoring podcast series item: "), e);
                return false;
            }
        }

        private boolean processPodcastSeriesUpdate(SyncablePodcastSeries serverItem, SyncablePodcastSeries clientItem) {
            PodcastSeries encapsulatedPodcastSeries = clientItem.getEncapsulatedPodcastSeries();
            try {
                serverItem.formatAsPodcastSeriesForUpdate(encapsulatedPodcastSeries);
                encapsulatedPodcastSeries.setSourceAccount(this.mRemoteAccount);
                encapsulatedPodcastSeries.setNeedsSync(false);
                if (this.mUseVerboseLogging) {
                    String str = this.mTag;
                    String remoteId = serverItem.getRemoteId();
                    long id = encapsulatedPodcastSeries.getId();
                    StringBuilder sb = new StringBuilder(String.valueOf(remoteId).length() + 59);
                    sb.append("Updating podcast series ");
                    sb.append(remoteId);
                    sb.append(" with local id ");
                    sb.append(id);
                    Log.v(str, sb.toString());
                }
                if (this.mUpdatePodcastSeriesStatement == null) {
                    this.mUpdatePodcastSeriesStatement = PodcastSeries.compileUpdateStatement(this.mDb);
                }
                try {
                    encapsulatedPodcastSeries.update(this.mUpdatePodcastSeriesStatement);
                    return true;
                } catch (RuntimeException e) {
                    String str2 = this.mTag;
                    String valueOf = String.valueOf(clientItem);
                    StringBuilder sb2 = new StringBuilder(String.valueOf(valueOf).length() + 31);
                    sb2.append("Ignoring podcast episode item: ");
                    sb2.append(valueOf);
                    Log.w(str2, sb2.toString(), e);
                    return false;
                }
            } catch (IllegalArgumentException e2) {
                String valueOf2 = String.valueOf(serverItem);
                StringBuilder sb3 = new StringBuilder(String.valueOf(valueOf2).length() + 17);
                sb3.append("failed to parse: ");
                sb3.append(valueOf2);
                throw new InvalidDataException(sb3.toString());
            }
        }

        private boolean processMergePodcastEpisodeItemImpl(SyncablePodcastEpisode serverItem, SyncablePodcastEpisode clientItem) {
            if (clientItem == null) {
                if (serverItem.isDeleted()) {
                    return true;
                }
                return processPodcastEpisodeInsert(serverItem);
            } else if (serverItem.isDeleted()) {
                return processPodcastEpisodeDelete(serverItem.getRemoteId(), clientItem.getEncapsulatedPodcastEpisode().getSeriesSourceId());
            } else {
                return processPodcastEpisodeUpdate(serverItem, clientItem);
            }
        }

        private boolean processPodcastEpisodeInsert(SyncablePodcastEpisode serverItem) {
            this.mPodcastEpisode.reset();
            this.mMusicFile.reset();
            serverItem.formatAsPodcastEpisode(this.mPodcastEpisode);
            this.mPodcastEpisode.setSourceAccount(this.mRemoteAccount);
            this.mPodcastEpisode.setNeedsSync(false);
            this.mPodcastEpisode.formatAsMusicFile(this.mMusicFile);
            if (this.mUseVerboseLogging) {
                String str = this.mTag;
                String valueOf = String.valueOf(serverItem.getRemoteId());
                Log.v(str, valueOf.length() != 0 ? "Inserting podcast episode item ".concat(valueOf) : new String("Inserting podcast episode item "));
            }
            if (this.mInsertPodcastEpisodeStatement == null) {
                this.mInsertPodcastEpisodeStatement = PodcastEpisode.compileInsertStatement(this.mDb);
            }
            if (this.mInsertTrackStatement == null) {
                this.mInsertTrackStatement = MusicFile.compileMusicInsertStatement(this.mDb);
            }
            try {
                this.mPodcastEpisode.setMusicId(this.mMusicFile.insertMusicFile(this.mInsertTrackStatement));
                this.mPodcastEpisode.insert(this.mInsertPodcastEpisodeStatement);
                return true;
            } catch (RuntimeException e) {
                String str2 = this.mTag;
                String valueOf2 = String.valueOf(serverItem);
                StringBuilder sb = new StringBuilder(String.valueOf(valueOf2).length() + 31);
                sb.append("Ignoring podcast episode item: ");
                sb.append(valueOf2);
                Log.w(str2, sb.toString(), e);
                return false;
            }
        }

        private boolean processPodcastEpisodeDelete(String episodeId, String seriesId) {
            if (this.mUseVerboseLogging) {
                String str = this.mTag;
                String valueOf = String.valueOf(episodeId);
                Log.v(str, valueOf.length() != 0 ? "Deleting podcast episode item ".concat(valueOf) : new String("Deleting podcast episode item "));
            }
            if (this.mDeletePodcastEpisodeStatement == null) {
                this.mDeletePodcastEpisodeStatement = PodcastEpisode.compileDeleteStatement(this.mDb);
            }
            if (this.mDeletePodcastEpisodeDependentMusicStatement == null) {
                this.mDeletePodcastEpisodeDependentMusicStatement = PodcastEpisode.compileDeleteDependentMusicStatement(this.mDb);
            }
            if (this.mDeletePodcastEpisodeOwningSeriesStatement == null) {
                this.mDeletePodcastEpisodeOwningSeriesStatement = PodcastEpisode.compileDeleteOwningSeriesStatement(this.mDb);
            }
            try {
                PodcastEpisode.delete(this.mDb, this.mDeletePodcastEpisodeStatement, this.mDeletePodcastEpisodeDependentMusicStatement, this.mDeletePodcastEpisodeOwningSeriesStatement, seriesId, episodeId);
                return true;
            } catch (RuntimeException e) {
                String str2 = this.mTag;
                String valueOf2 = String.valueOf(episodeId);
                Log.w(str2, valueOf2.length() != 0 ? "Ignoring podcast episode item: ".concat(valueOf2) : new String("Ignoring podcast episode item: "), e);
                return false;
            }
        }

        private boolean processPodcastEpisodeUpdate(SyncablePodcastEpisode serverItem, SyncablePodcastEpisode clientItem) {
            PodcastEpisode encapsulatedPodcastEpisode = clientItem.getEncapsulatedPodcastEpisode();
            try {
                serverItem.formatAsPodcastEpisode(encapsulatedPodcastEpisode);
                encapsulatedPodcastEpisode.setSourceAccount(this.mRemoteAccount);
                encapsulatedPodcastEpisode.setNeedsSync(false);
                if (this.mUseVerboseLogging) {
                    String str = this.mTag;
                    String remoteId = serverItem.getRemoteId();
                    long id = encapsulatedPodcastEpisode.getId();
                    StringBuilder sb = new StringBuilder(String.valueOf(remoteId).length() + 60);
                    sb.append("Updating podcast episode ");
                    sb.append(remoteId);
                    sb.append(" with local id ");
                    sb.append(id);
                    Log.v(str, sb.toString());
                }
                if (this.mUpdatePodcastEpisodeStatement == null) {
                    this.mUpdatePodcastEpisodeStatement = PodcastEpisode.compileUpdateStatement(this.mDb);
                }
                if (this.mUpdateTrackStatement == null) {
                    this.mUpdateTrackStatement = MusicFile.compileFullUpdateStatement(this.mDb);
                }
                try {
                    if (encapsulatedPodcastEpisode.getMusicId() > 0) {
                        try {
                            this.mMusicFile.reset();
                            this.mMusicFile.load(this.mDb, encapsulatedPodcastEpisode.getMusicId());
                            encapsulatedPodcastEpisode.formatAsMusicFile(this.mMusicFile);
                            this.mMusicFile.updateMusicFile(this.mUpdateTrackStatement, this.mDb);
                        } catch (DataNotFoundException e) {
                            String str2 = this.mTag;
                            String sourceId = encapsulatedPodcastEpisode.getSourceId();
                            StringBuilder sb2 = new StringBuilder(String.valueOf(sourceId).length() + 129);
                            sb2.append("Podcast episode ");
                            sb2.append(sourceId);
                            sb2.append(" had a local id referring to an invalid track.  This should've been caught in Store.deleteOrphanedPodcastContent.");
                            Log.wtf(str2, sb2.toString());
                            encapsulatedPodcastEpisode.setMusicId(0L);
                        }
                    }
                    encapsulatedPodcastEpisode.update(this.mUpdatePodcastEpisodeStatement);
                    return true;
                } catch (RuntimeException e2) {
                    String str3 = this.mTag;
                    String valueOf = String.valueOf(clientItem);
                    StringBuilder sb3 = new StringBuilder(String.valueOf(valueOf).length() + 31);
                    sb3.append("Ignoring podcast episode item: ");
                    sb3.append(valueOf);
                    Log.w(str3, sb3.toString(), e2);
                    return false;
                }
            } catch (IllegalArgumentException e3) {
                String valueOf2 = String.valueOf(serverItem);
                StringBuilder sb4 = new StringBuilder(String.valueOf(valueOf2).length() + 17);
                sb4.append("failed to parse: ");
                sb4.append(valueOf2);
                throw new InvalidDataException(sb4.toString());
            }
        }

        public void safelyCloseStatements() {
            IOUtils.safeClose(this.mDeletePlaylistStatement);
            IOUtils.safeClose(this.mDeletePlentryStatement);
            IOUtils.safeClose(this.mDeletePodcastEpisodeStatement);
            IOUtils.safeClose(this.mDeletePodcastEpisodeOwningSeriesStatement);
            IOUtils.safeClose(this.mDeletePodcastEpisodeDependentMusicStatement);
            IOUtils.safeClose(this.mInsertBlacklistItemStatement);
            IOUtils.safeClose(this.mInsertPlaylistStatement);
            IOUtils.safeClose(this.mInsertPlentryStatement);
            IOUtils.safeClose(this.mInsertPodcastEpisodeStatement);
            IOUtils.safeClose(this.mInsertPodcastEpisodeStatement);
            IOUtils.safeClose(this.mInsertRadioStationStatement);
            IOUtils.safeClose(this.mInsertTrackStatement);
            IOUtils.safeClose(this.mUpdatePlaylistStatement);
            IOUtils.safeClose(this.mUpdatePlentryStatement);
            IOUtils.safeClose(this.mUpdatePodcastEpisodeStatement);
            IOUtils.safeClose(this.mUpdatePodcastEpisodeStatement);
            IOUtils.safeClose(this.mUpdateRadioStationStatement);
            IOUtils.safeClose(this.mUpdateTrackStatement);
        }

        public void cleanupLocallyCachedFiles() {
            List<String> list = this.mCacheFilepaths;
            if (list != null && !list.isEmpty()) {
                final String[] strArr = (String[]) this.mCacheFilepaths.toArray(new String[0]);
                this.mCacheFilepaths.clear();
                AsyncWorkers.runAsync(AsyncWorkers.getBackendServiceWorker(), new Runnable() { // from class: com.google.android.music.sync.google.MusicDownstreamMerger.MusicBlockMerger.1
                    @Override // java.lang.Runnable
                    public void run() {
                        String[] strArr2;
                        for (String str : strArr) {
                            try {
                                if (!new File(str).delete()) {
                                    String str2 = MusicBlockMerger.this.mTag;
                                    StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 23);
                                    sb.append("Could not cache file <");
                                    sb.append(str);
                                    sb.append(">");
                                    Log.w(str2, sb.toString());
                                }
                            } catch (Exception e) {
                                String str3 = MusicBlockMerger.this.mTag;
                                StringBuilder sb2 = new StringBuilder(String.valueOf(str).length() + 38);
                                sb2.append("Exception while deleting cache file <");
                                sb2.append(str);
                                sb2.append(">");
                                Log.e(str3, sb2.toString(), e);
                            }
                        }
                    }
                });
            }
        }
    }
}
