package com.google.android.music.store;

import android.accounts.Account;
import android.content.ContentResolver;
import android.content.ContentUris;
import android.content.ContentValues;
import android.content.Context;
import android.database.ContentObserver;
import android.database.Cursor;
import android.database.MatrixCursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.database.sqlite.SQLiteQueryBuilder;
import android.database.sqlite.SQLiteStatement;
import android.os.Bundle;
import android.os.Environment;
import android.os.SystemClock;
import android.provider.MediaStore;
import android.support.v4.app.NotificationCompat;
import android.support.v4.util.Pair;
import android.text.TextUtils;
import com.android.common.content.SyncStateContentProviderHelper;
import com.google.android.gsf.Gservices;
import com.google.android.music.Factory;
import com.google.android.music.StrictShuffler;
import com.google.android.music.activitymanagement.KeepOnManager;
import com.google.android.music.api.PublicContentProviderConstants;
import com.google.android.music.cloudclient.CloudQueueAlbumReferenceJson;
import com.google.android.music.cloudclient.CloudQueueArtistReferenceJson;
import com.google.android.music.cloudclient.CloudQueueContainerJson;
import com.google.android.music.cloudclient.CloudQueueContainerReferenceJson;
import com.google.android.music.cloudclient.CloudQueueFlatQueueJson;
import com.google.android.music.cloudclient.CloudQueueGenreReferenceJson;
import com.google.android.music.cloudclient.CloudQueueItemJson;
import com.google.android.music.cloudclient.CloudQueueItemOrderingJson;
import com.google.android.music.cloudclient.CloudQueuePlaySettingsJson;
import com.google.android.music.cloudclient.CloudQueuePodcastReferenceJson;
import com.google.android.music.cloudclient.CloudQueueRadioReferenceJson;
import com.google.android.music.cloudclient.CloudQueueRadioSeedJson;
import com.google.android.music.cloudclient.CloudQueueTrackReferenceJson;
import com.google.android.music.cloudclient.ImageRefJson;
import com.google.android.music.cloudclient.RemoteTrackId;
import com.google.android.music.cloudclient.TrackJson;
import com.google.android.music.download.ContentIdentifier;
import com.google.android.music.download.DownloadUtils;
import com.google.android.music.download.cache.CacheLocation;
import com.google.android.music.download.cache.CacheLocationManager;
import com.google.android.music.download.cache.CacheUtils;
import com.google.android.music.firebase.appindex.AppIndex;
import com.google.android.music.keepon.database.KeepOnTableHelper;
import com.google.android.music.keepon.database.ShouldKeepOnItemDatabaseRepository;
import com.google.android.music.keepon.models.KeepOnItem;
import com.google.android.music.log.Log;
import com.google.android.music.log.LogFile;
import com.google.android.music.medialist.ExternalSongList;
import com.google.android.music.medialist.TracksSongList;
import com.google.android.music.nano.MusicMetadataSyncState;
import com.google.android.music.preferences.MusicPreferences;
import com.google.android.music.provider.contracts.MainstageContract;
import com.google.android.music.search.UsageReportingUtil;
import com.google.android.music.store.BaseStore;
import com.google.android.music.store.ContainerDescriptor;
import com.google.android.music.store.MusicContent;
import com.google.android.music.store.PlayListDatabaseRepository;
import com.google.android.music.store.Schema;
import com.google.android.music.store.upgrades.MusicDatabaseUpgradeV137;
import com.google.android.music.store.upgrades.MusicDatabaseUpgradeV138;
import com.google.android.music.store.upgrades.MusicDatabaseUpgradeV139;
import com.google.android.music.store.upgrades.MusicDatabaseUpgradeV140;
import com.google.android.music.store.upgrades.MusicDatabaseUpgradeV141;
import com.google.android.music.store.upgrades.MusicDatabaseUpgradeV142;
import com.google.android.music.store.upgrades.MusicDatabaseUpgradeV143;
import com.google.android.music.store.upgrades.MusicDatabaseUpgradeV144;
import com.google.android.music.store.upgrades.MusicDatabaseUpgradeV145;
import com.google.android.music.store.upgrades.MusicDatabaseUpgradeV146;
import com.google.android.music.store.utils.DatabaseWrapperProvider;
import com.google.android.music.sync.common.ProviderException;
import com.google.android.music.sync.google.ClientSyncStateHelpers;
import com.google.android.music.sync.google.MusicPeriodicUpdater;
import com.google.android.music.sync.google.model.RadioSeed;
import com.google.android.music.sync.google.model.SyncablePlaylistEntry;
import com.google.android.music.sync.google.model.Track;
import com.google.android.music.utils.BobJenkinsLookup3;
import com.google.android.music.utils.ColumnIndexableCursor;
import com.google.android.music.utils.ConfigUtils;
import com.google.android.music.utils.DbUtils;
import com.google.android.music.utils.DebugUtils;
import com.google.android.music.utils.DistilledContextTokenProvider;
import com.google.android.music.utils.FifeImageUrlUtil;
import com.google.android.music.utils.IOUtils;
import com.google.android.music.utils.MusicUtils;
import com.google.android.music.utils.async.AsyncWorkers;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import com.google.common.collect.Sets;
import com.google.common.io.Files;
import com.google.protobuf.nano.InvalidProtocolBufferNanoException;
import com.google.protobuf.nano.MessageNano;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;

/* loaded from: classes2.dex */
public class Store extends BaseStore {
    private static Store sInstance;
    private final AppIndex mAppIndex;
    private AutoCacheManager mAutoCacheManager;
    private KeepOnTableHelper mKeepOnTableHelper;
    private MediaStoreImporter mMediaStoreImporter;
    private MusicFileDatabaseRepository mMusicFileDatabaseRepository;
    private final PlayListDatabaseRepository mPlayListDatabaseRepository;
    private final PodcastEpisodeDatabaseRepository mPodcastEpisodeDatabaseRepository;
    private final PodcastSeriesDatabaseRepository mPodcastSeriesDatabaseRepository;
    private ShouldKeepOnItemDatabaseRepository mShouldKeepOnItemRepository;
    private SyncStateContentProviderHelper mSyncHelper;
    static final String OPERATIONS_PER_TXN_AS_STRING = String.valueOf((int) NotificationCompat.FLAG_GROUP_SUMMARY);
    static final boolean LOGV = DebugUtils.isLoggable(DebugUtils.MusicTag.STORE);

    /* loaded from: classes2.dex */
    public enum ItemType {
        LOCAL,
        REMOTE
    }

    @Override // com.google.android.music.store.BaseStore
    public /* bridge */ /* synthetic */ DatabaseWrapper beginRead() {
        return super.beginRead();
    }

    @Override // com.google.android.music.store.BaseStore
    public /* bridge */ /* synthetic */ DatabaseWrapper beginWriteTxn() {
        return super.beginWriteTxn();
    }

    @Override // com.google.android.music.store.BaseStore
    public /* bridge */ /* synthetic */ void endRead(DatabaseWrapper db) {
        super.endRead(db);
    }

    @Override // com.google.android.music.store.BaseStore
    public /* bridge */ /* synthetic */ void endWriteTxn(DatabaseWrapper db, boolean success) {
        super.endWriteTxn(db, success);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public static abstract class SeedSourceInfo {
        public abstract String getSeedSourceId();

        public abstract int getSeedSourceType();

        public static SeedSourceInfo create(String seedSourceId, int seedSourceType) {
            return new AutoValue_Store_SeedSourceInfo(seedSourceId, seedSourceType);
        }
    }

    public Store(Context context) {
        super(context);
        this.mSyncHelper = new SyncStateContentProviderHelper();
        this.mMediaStoreImporter = new MediaStoreImporter();
        this.mAutoCacheManager = new AutoCacheManager(this);
        this.mKeepOnTableHelper = new KeepOnTableHelper();
        this.mAppIndex = Factory.getAppIndex(context);
        this.mMusicFileDatabaseRepository = new MusicFileDatabaseRepository(this);
        this.mShouldKeepOnItemRepository = new ShouldKeepOnItemDatabaseRepository(newDatabaseWrapperProvider());
        this.mPodcastEpisodeDatabaseRepository = new PodcastEpisodeDatabaseRepository(newDatabaseWrapperProvider());
        this.mPodcastSeriesDatabaseRepository = new PodcastSeriesDatabaseRepository(newDatabaseWrapperProvider(), this.mPodcastEpisodeDatabaseRepository);
        this.mPlayListDatabaseRepository = new PlayListDatabaseRepository(context, newDatabaseWrapperProvider(), new MediaStoreContentProviderRepository(context), CacheLocationManager.getInstance(context), this.mAppIndex);
    }

    public MusicFileDatabaseRepository getMusicFileDatabaseRepository() {
        return this.mMusicFileDatabaseRepository;
    }

    public static synchronized Store getInstance(Context context) {
        Store store;
        synchronized (Store.class) {
            if (sInstance == null) {
                sInstance = new Store(context);
            }
            store = sInstance;
        }
        return store;
    }

    public DatabaseWrapperProvider newDatabaseWrapperProvider() {
        return new DatabaseWrapperProvider() { // from class: com.google.android.music.store.Store.1
            @Override // com.google.android.music.store.utils.DatabaseWrapperProvider
            public DatabaseWrapper getDatabaseWrapper() {
                return Store.this.getDatabase();
            }
        };
    }

    @Override // com.google.android.music.store.BaseStore
    protected BaseStore.DbHelper createDatabaseHelper(Context context) {
        return new DatabaseHelper(context);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void createDatabase() {
        endRead(beginRead());
    }

    public AutoCacheManager getAutoCacheManager() {
        return this.mAutoCacheManager;
    }

    @Override // com.google.android.music.store.BaseStore
    public DatabaseWrapper downgrade(String path) {
        this.mMediaStoreImporter.invalidateMediaStoreImport(getContext());
        return super.downgrade(path);
    }

    int getPersistentNautilusTracksCount(DatabaseWrapper db) {
        ColumnIndexableCursor query = db.query("MUSIC", new String[]{"count(1)"}, "TrackType=5", (String[]) null, (String) null, (String) null, (String) null);
        if (query != null) {
            try {
                if (query.moveToFirst()) {
                    return query.getInt(0);
                }
            } finally {
                IOUtils.safeClose(query);
            }
        }
        throw new IllegalStateException("Failed to count nautilus tracks");
    }

    public boolean deleteRemoteMusicAndPlaylists(boolean sync) {
        DatabaseWrapper beginWriteTxn = beginWriteTxn();
        try {
            boolean deleteRemoteMusicAndPlaylists = deleteRemoteMusicAndPlaylists(beginWriteTxn);
            endWriteTxn(beginWriteTxn, true);
            if (LOGV) {
                StringBuilder sb = new StringBuilder(53);
                sb.append("deleteRemoteMusicAndPlaylists somethingChanged: ");
                sb.append(deleteRemoteMusicAndPlaylists);
                Log.d("MusicStore", sb.toString());
            }
            if (deleteRemoteMusicAndPlaylists || sync) {
                getContext().getContentResolver().notifyChange(MusicContent.CONTENT_URI, (ContentObserver) null, sync);
            }
            return deleteRemoteMusicAndPlaylists;
        } catch (Throwable th) {
            endWriteTxn(beginWriteTxn, false);
            throw th;
        }
    }

    public boolean deleteAllMusicTierContent() {
        DatabaseWrapper beginWriteTxn = beginWriteTxn();
        try {
            StringBuilder sb = new StringBuilder(String.valueOf("MUSIC.SourceAccount!=0 AND TrackType IN (4, 5)").length() + 135);
            sb.append("CLOUD_QUEUE_ITEMS.Id IN (SELECT CLOUD_QUEUE_ITEMS.Id FROM CLOUD_QUEUE_ITEMS JOIN MUSIC ON (CLOUD_QUEUE_ITEMS.MusicId=MUSIC.Id)  WHERE ");
            sb.append("MUSIC.SourceAccount!=0 AND TrackType IN (4, 5)");
            sb.append(")");
            caqDeleteOrphanedContainers(beginWriteTxn, true);
            StringBuilder sb2 = new StringBuilder(String.valueOf("MUSIC.SourceAccount!=0 AND TrackType IN (4, 5)").length() + 111);
            sb2.append("QUEUE_ITEMS.Id IN (SELECT QUEUE_ITEMS.Id FROM QUEUE_ITEMS JOIN MUSIC ON (QUEUE_ITEMS.MusicId=MUSIC.Id)  WHERE ");
            sb2.append("MUSIC.SourceAccount!=0 AND TrackType IN (4, 5)");
            sb2.append(")");
            caqDeleteOrphanedContainers(beginWriteTxn, false);
            if (beginWriteTxn.delete("MUSIC", "MUSIC.SourceAccount!=0 AND TrackType IN (4, 5)", null) + 0 + this.mPlayListDatabaseRepository.removeOrphanedItems(beginWriteTxn) + beginWriteTxn.delete("LISTS", "ListType IN (71, 50, 51)", null) + beginWriteTxn.delete("CLOUD_QUEUE_ITEMS", sb.toString(), null) + beginWriteTxn.delete("QUEUE_ITEMS", sb2.toString(), null) + beginWriteTxn.delete("RADIO_STATIONS", null, null) + beginWriteTxn.delete("SUGGESTED_SEEDS", null, null) + beginWriteTxn.delete("RECENT", "RecentNautilusAlbumId IS NOT NULL", null) > 0) {
                RecentItemsManager.update(getContext(), beginWriteTxn);
            }
            endWriteTxn(beginWriteTxn, true);
            return true;
        } catch (Throwable th) {
            endWriteTxn(beginWriteTxn, false);
            throw th;
        }
    }

    public boolean purgeNautilusTrackByLocalId(Context context, long localId) {
        DatabaseWrapper beginWriteTxn = beginWriteTxn();
        try {
            int delete = beginWriteTxn.delete("MUSIC", "SourceAccount != 0 AND MUSIC.Id =?  AND TrackType IN (?, ?)", new String[]{String.valueOf(localId), Integer.toString(4), Integer.toString(5)}) + 0;
            if (delete > 0) {
                delete += this.mPlayListDatabaseRepository.removeOrphanedItems(beginWriteTxn);
            }
            if (delete > 0) {
                RecentItemsManager.update(getContext(), beginWriteTxn);
            }
            boolean z = delete > 0;
            endWriteTxn(beginWriteTxn, z);
            if (z) {
                getContext().getContentResolver().notifyChange(MusicContent.CONTENT_URI, (ContentObserver) null, false);
            }
            return z;
        } catch (Throwable th) {
            endWriteTxn(beginWriteTxn, false);
            throw th;
        }
    }

    public boolean resetSyncState() {
        DatabaseWrapper beginWriteTxn = beginWriteTxn();
        try {
            beginWriteTxn.delete("_sync_state", null, null);
            endWriteTxn(beginWriteTxn, true);
            return true;
        } catch (Throwable th) {
            endWriteTxn(beginWriteTxn, false);
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean deleteRemoteMusicAndPlaylists(DatabaseWrapper db) {
        caqDeleteOrphanedContainers(db, true);
        caqDeleteOrphanedContainers(db, false);
        int delete = db.delete("MUSIC", "MUSIC.SourceAccount!=0", null) + 0 + this.mPlayListDatabaseRepository.deleteSyncedPlaylists(db) + db.delete("LISTITEMS", "LISTITEMS.Id IN (SELECT LISTITEMS.Id FROM LISTITEMS JOIN MUSIC ON (LISTITEMS.MusicId=MUSIC.Id)  WHERE MUSIC.SourceAccount!=0)", null) + db.delete("CLOUD_QUEUE_ITEMS", "CLOUD_QUEUE_ITEMS.Id IN (SELECT CLOUD_QUEUE_ITEMS.Id FROM CLOUD_QUEUE_ITEMS JOIN MUSIC ON (CLOUD_QUEUE_ITEMS.MusicId=MUSIC.Id)  WHERE MUSIC.SourceAccount!=0)", null) + db.delete("QUEUE_ITEMS", "QUEUE_ITEMS.Id IN (SELECT QUEUE_ITEMS.Id FROM QUEUE_ITEMS JOIN MUSIC ON (QUEUE_ITEMS.MusicId=MUSIC.Id)  WHERE MUSIC.SourceAccount!=0)", null) + db.delete("RADIO_STATIONS", null, null) + db.delete("RADIO_SONGS", null, null) + db.delete("PODCAST_EPISODE", null, null) + db.delete("PODCAST_SERIES", null, null) + db.delete("MUSIC", "Domain = 6", null) + db.delete("LIST_TOMBSTONES", null, null) + db.delete("LISTITEM_TOMBSTONES", null, null) + db.delete("RADIO_STATION_TOMBSTONES", null, null) + db.delete("_sync_state", null, null) + db.delete("KEEPON", null, null) + db.delete("SHOULDKEEPON", null, null) + db.delete("SUGGESTED_SEEDS", null, null) + removeOrphanedSuggestedMixes(db) + db.delete("MAINSTAGE_BLACKLIST", null, null) + db.delete("INNERJAM_DISMISSALS", null, null);
        if (delete > 0) {
            RecentItemsManager.update(getContext(), db);
        }
        return delete > 0;
    }

    int deleteOrphanedExternalMusic(DatabaseWrapper db) {
        String[] strArr = {Long.toString(System.currentTimeMillis() - Gservices.getLong(getContext().getContentResolver(), "music_ephemeral_track_grace_millisec", 172800000L))};
        int delete = db.delete("MUSIC", getOrphanedExternalMusicWhereClause(false), strArr);
        if (LOGV && delete > 0) {
            StringBuilder sb = new StringBuilder(63);
            sb.append("Deleted ");
            sb.append(delete);
            sb.append(" external music records from the local queue");
            Log.i("MusicStore", sb.toString());
        }
        int delete2 = db.delete("MUSIC", getOrphanedExternalMusicWhereClause(true), strArr);
        if (LOGV && delete2 > 0) {
            StringBuilder sb2 = new StringBuilder(63);
            sb2.append("Deleted ");
            sb2.append(delete2);
            sb2.append(" external music records from the cloud queue");
            Log.i("MusicStore", sb2.toString());
        }
        return delete + delete2 + deleteOrphanedPodcastContent(db);
    }

    private String getOrphanedExternalMusicWhereClause(boolean isInCloudQueueMode) {
        String queueTableName = getQueueTableName(isInCloudQueueMode);
        String queueItemsMusicCondition = getQueueItemsMusicCondition(isInCloudQueueMode);
        StringBuilder sb = new StringBuilder(String.valueOf(queueTableName).length() + 332 + String.valueOf(queueItemsMusicCondition).length());
        sb.append("Domain > 0 AND NOT EXISTS( SELECT 1 FROM LISTITEMS WHERE LISTITEMS.MusicId=MUSIC.Id) AND NOT EXISTS( SELECT 1 FROM ");
        sb.append(queueTableName);
        sb.append(" WHERE ");
        sb.append(queueItemsMusicCondition);
        sb.append(") AND NOT EXISTS( SELECT 1 FROM ");
        sb.append("RADIO_SONGS");
        sb.append(" WHERE ");
        sb.append("RADIO_SONGS.MusicId=MUSIC.Id");
        sb.append(") AND NOT EXISTS( SELECT 1 FROM ");
        sb.append("SHOULDKEEPON");
        sb.append(" WHERE ");
        sb.append("SHOULDKEEPON.MusicId");
        sb.append("=");
        sb.append("MUSIC.Id");
        sb.append(") AND ");
        sb.append("FileDate");
        sb.append(" < ? AND ");
        sb.append("PlayCount");
        sb.append(" = 0 AND +");
        sb.append("Rating");
        sb.append(" < ");
        sb.append(4);
        return sb.toString();
    }

    public int deleteOrphanedExternalMusic() {
        DatabaseWrapper beginWriteTxn = beginWriteTxn();
        try {
            int deleteOrphanedExternalMusic = deleteOrphanedExternalMusic(beginWriteTxn);
            endWriteTxn(beginWriteTxn, true);
            return deleteOrphanedExternalMusic;
        } catch (Throwable th) {
            endWriteTxn(beginWriteTxn, false);
            throw th;
        }
    }

    private int deleteOrphanedPodcastContent(DatabaseWrapper db) {
        db.execSQL("UPDATE PODCAST_EPISODE SET MusicId = NULL WHERE NOT EXISTS(SELECT 1 FROM MUSIC WHERE MUSIC.Id=PODCAST_EPISODE.MusicId)");
        return db.delete("PODCAST_EPISODE", "MusicId IS NULL AND NOT ResumePositionMillis>0 AND NOT EXISTS(SELECT 1 FROM PODCAST_SERIES WHERE PODCAST_SERIES.SourceId=SeriesSourceId AND Subscribed=1)", null) + db.delete("PODCAST_SERIES", " NOT _sync_dirty=1 AND NOT EXISTS(SELECT 1 FROM PODCAST_EPISODE WHERE SeriesSourceId=PODCAST_SERIES.SourceId) AND Subscribed=0", null);
    }

    private int resetRatingForTracks(DatabaseWrapper db, Set<Long> ids) {
        if (ids == null || ids.isEmpty()) {
            return 0;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("MUSIC.Id");
        DbUtils.appendIN(sb, ids);
        ContentValues contentValues = new ContentValues();
        contentValues.put("Rating", (Integer) 0);
        int update = db.update("MUSIC", contentValues, sb.toString(), null);
        if (LOGV && update > 0) {
            StringBuilder sb2 = new StringBuilder(45);
            sb2.append("Reset thumbs up for ");
            sb2.append(update);
            sb2.append(" music records");
            Log.i("MusicStore", sb2.toString());
        }
        return update;
    }

    private Set<Long> getEphemeralThumbsUpTracks(DatabaseWrapper db) {
        HashSet hashSet = new HashSet();
        ColumnIndexableCursor columnIndexableCursor = null;
        try {
            columnIndexableCursor = db.query("MUSIC", new String[]{"MUSIC.Id"}, "TrackType = 4 AND (Rating > 3)", (String[]) null, (String) null, (String) null, (String) null);
            if (columnIndexableCursor != null) {
                while (columnIndexableCursor.moveToNext()) {
                    hashSet.add(Long.valueOf(columnIndexableCursor.getLong(0)));
                }
            }
            return hashSet;
        } finally {
            IOUtils.safeClose(columnIndexableCursor);
        }
    }

    public void populateEphemeralTop(Account account, List<Track> tracks) {
        if (tracks.isEmpty()) {
            return;
        }
        DatabaseWrapper beginWriteTxn = beginWriteTxn();
        try {
            Set<Long> ephemeralThumbsUpTracks = getEphemeralThumbsUpTracks(beginWriteTxn);
            ephemeralThumbsUpTracks.removeAll(tryToInsertOrUpdateExternalSongs(beginWriteTxn, computeAccountHash(account), tracks, false));
            resetRatingForTracks(beginWriteTxn, ephemeralThumbsUpTracks);
            endWriteTxn(beginWriteTxn, true);
        } catch (Throwable th) {
            endWriteTxn(beginWriteTxn, false);
            throw th;
        }
    }

    public Pair<String, String> getPlaylistRemoteIdAndVersion(long playlistId) {
        ColumnIndexableCursor columnIndexableCursor;
        Throwable th;
        DatabaseWrapper beginRead = beginRead();
        try {
            columnIndexableCursor = beginRead.query("LISTS", new String[]{"SourceId", "_sync_version"}, "Id=? AND SourceAccount != 0", new String[]{Long.toString(playlistId)}, (String) null, (String) null, (String) null);
            if (columnIndexableCursor != null) {
                try {
                    if (columnIndexableCursor.moveToFirst()) {
                        Pair<String, String> pair = new Pair<>(!columnIndexableCursor.isNull(0) ? columnIndexableCursor.getString(0) : null, columnIndexableCursor.isNull(1) ? null : columnIndexableCursor.getString(1));
                        IOUtils.safeClose(columnIndexableCursor);
                        endRead(beginRead);
                        return pair;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    IOUtils.safeClose(columnIndexableCursor);
                    endRead(beginRead);
                    throw th;
                }
            }
            IOUtils.safeClose(columnIndexableCursor);
            endRead(beginRead);
            return null;
        } catch (Throwable th3) {
            columnIndexableCursor = null;
            th = th3;
        }
        throw new AssertionError("Unreachable");
    }

    public ContentIdentifier getPreferredMusicId(ContentIdentifier id, int preference) throws FileNotFoundException {
        DatabaseWrapper beginRead = beginRead();
        try {
            ContentIdentifier preferredMusicIdForSongId = getPreferredMusicIdForSongId(beginRead, getSongId(beginRead, id.getId()), id.isDefaultDomain() ? new int[]{0} : new int[]{0, id.getDomain().getDBValue()}, preference);
            if (LOGV && !id.equals(preferredMusicIdForSongId)) {
                String valueOf = String.valueOf(preferredMusicIdForSongId);
                String valueOf2 = String.valueOf(id);
                StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 37 + String.valueOf(valueOf2).length());
                sb.append("Using preferred file id ");
                sb.append(valueOf);
                sb.append(" for file id ");
                sb.append(valueOf2);
                Log.i("MusicStore", sb.toString());
            }
            return preferredMusicIdForSongId;
        } finally {
            endRead(beginRead);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public long getSongId(long musicId) throws FileNotFoundException {
        DatabaseWrapper beginRead = beginRead();
        try {
            return getSongId(beginRead, musicId);
        } finally {
            endRead(beginRead);
        }
    }

    public static long getSongId(DatabaseWrapper db, long musicId) throws FileNotFoundException {
        try {
            ColumnIndexableCursor query = db.query("MUSIC", new String[]{"SongId"}, "Id=?", new String[]{String.valueOf(musicId)}, (String) null, (String) null, (String) null);
            if (query == null || query.getCount() < 1) {
                StringBuilder sb = new StringBuilder(46);
                sb.append("File with id ");
                sb.append(musicId);
                sb.append(" is not found");
                throw new FileNotFoundException(sb.toString());
            }
            query.moveToFirst();
            long j = query.getLong(0);
            IOUtils.safeClose(query);
            return j;
        } catch (Throwable th) {
            IOUtils.safeClose(null);
            throw th;
        }
    }

    public static long getMusicIdForSourceId(DatabaseWrapper db, int sourceAccount, String sourceId) throws FileNotFoundException {
        try {
            ColumnIndexableCursor query = db.query("MUSIC", new String[]{"Id"}, "SourceAccount=? AND SourceId=? ", new String[]{String.valueOf(sourceAccount), sourceId}, (String) null, (String) null, (String) null);
            if (query == null || !query.moveToFirst()) {
                StringBuilder sb = new StringBuilder(String.valueOf(sourceId).length() + 32);
                sb.append("File with sourceId ");
                sb.append(sourceId);
                sb.append(" is not found");
                throw new FileNotFoundException(sb.toString());
            }
            long j = query.getLong(0);
            IOUtils.safeClose(query);
            return j;
        } catch (Throwable th) {
            IOUtils.safeClose(null);
            throw th;
        }
    }

    public static Pair<String, Integer> getSourceIdAndTypeForMusicId(DatabaseWrapper db, long musicId) throws FileNotFoundException {
        try {
            ColumnIndexableCursor query = db.query("MUSIC", new String[]{"SourceId", "SourceType"}, "Id=? ", new String[]{String.valueOf(musicId)}, (String) null, (String) null, (String) null);
            if (query == null || query.getCount() < 1) {
                StringBuilder sb = new StringBuilder(51);
                sb.append("File with musicId ");
                sb.append(musicId);
                sb.append(" is not found");
                throw new FileNotFoundException(sb.toString());
            }
            query.moveToFirst();
            String string = query.getString(0);
            int i = query.getInt(1);
            IOUtils.safeClose(query);
            if (string == null || i == 0) {
                throw new IllegalStateException(String.format("Invalid value for sourceId=%s or sourceType=%s ", string, Integer.valueOf(i)));
            }
            return new Pair<>(string, Integer.valueOf(i));
        } catch (Throwable th) {
            IOUtils.safeClose(null);
            throw th;
        }
    }

    private static ContentIdentifier getPreferredMusicIdForSongId(DatabaseWrapper db, long songId, int[] acceptableDomains, int preference) throws FileNotFoundException {
        StringBuilder sb = new StringBuilder();
        sb.append("SongId");
        sb.append("=?");
        sb.append(" AND ");
        sb.append("+Domain");
        DbUtils.appendIN(sb, acceptableDomains);
        String str = preference == 0 ? " DESC, " : " ASC, ";
        ColumnIndexableCursor columnIndexableCursor = null;
        ContentIdentifier contentIdentifier = null;
        try {
            String sb2 = sb.toString();
            String[] strArr = {Long.toString(songId)};
            StringBuilder sb3 = new StringBuilder(String.valueOf(str).length() + 38);
            sb3.append("LocalCopyType");
            sb3.append(str);
            sb3.append("Domain");
            sb3.append(" ASC, ");
            sb3.append("MUSIC.Id");
            sb3.append(" DESC");
            ColumnIndexableCursor query = db.query("MUSIC", new String[]{"MUSIC.Id", "Domain"}, sb2, strArr, (String) null, (String) null, sb3.toString(), TrackJson.MEDIA_TYPE_TRACK);
            if (query != null) {
                try {
                    if (query.moveToFirst()) {
                        contentIdentifier = new ContentIdentifier(query.getLong(0), ContentIdentifier.Domain.fromDBValue(query.getInt(1)));
                    }
                } catch (Throwable th) {
                    th = th;
                    columnIndexableCursor = query;
                    IOUtils.safeClose(columnIndexableCursor);
                    throw th;
                }
            }
            IOUtils.safeClose(query);
            if (contentIdentifier == null) {
                StringBuilder sb4 = new StringBuilder(52);
                sb4.append("Could not find file for song id:");
                sb4.append(songId);
                throw new FileNotFoundException(sb4.toString());
            }
            return contentIdentifier;
        } catch (Throwable th) {
        }
        throw new AssertionError("Unreachable");
    }

    public void updateStreamAuthId(long id, String streamAuthId) {
        DatabaseWrapper beginWriteTxn = beginWriteTxn();
        ContentValues contentValues = new ContentValues();
        boolean r2 = false;
        try {
            contentValues.put("LocalCopyStreamAuthId", streamAuthId);
            contentValues.put("LocalCopyStreamAuthTimestampMillisec", Long.valueOf(System.currentTimeMillis()));
            r2 = beginWriteTxn.update("MUSIC", contentValues, "Id=?", new String[]{Long.toString(id)}) == 1;
            if (!r2) {
                StringBuilder sb = new StringBuilder(55);
                sb.append("Failed to save streamAuthId for id ");
                sb.append(id);
                Log.w("MusicStore", sb.toString());
            }
        } finally {
            endWriteTxn(beginWriteTxn, r2);
        }
    }

    public int expireWoodstockTracks(ContentIdentifier currentTrackId, boolean useTTL) {
        String[] strArr;
        if (LOGV) {
            Log.d("MusicStore", String.format("expireWoodstockTracks: currentTrackId=%s useTTL=%s", currentTrackId, Boolean.valueOf(useTTL)));
        }
        long currentTimeMillis = System.currentTimeMillis() - (ConfigUtils.getWoodstockTTLSec() * 1000);
        String str = "Domain = 5  AND LocalCopyStreamAuthId IS NOT NULL";
        if (useTTL) {
            String valueOf = String.valueOf("Domain = 5  AND LocalCopyStreamAuthId IS NOT NULL");
            String valueOf2 = String.valueOf(" AND LocalCopyStreamAuthTimestampMillisec < ?");
            str = valueOf2.length() != 0 ? valueOf.concat(valueOf2) : new String(valueOf);
        }
        if (currentTrackId != null) {
            String valueOf3 = String.valueOf(str);
            String valueOf4 = String.valueOf(" AND Id <> ?");
            str = valueOf4.length() != 0 ? valueOf3.concat(valueOf4) : new String(valueOf3);
        }
        String[] strArr2 = {"Id"};
        ArrayList<Long> arrayList = new ArrayList();
        if (currentTrackId != null) {
            strArr = useTTL ? new String[]{Long.toString(currentTimeMillis), Long.toString(currentTrackId.getId())} : new String[]{Long.toString(currentTrackId.getId())};
        } else {
            strArr = useTTL ? new String[]{Long.toString(currentTimeMillis)} : null;
        }
        DatabaseWrapper beginWriteTxn = beginWriteTxn();
        boolean r5 = false;
        try {
            ColumnIndexableCursor query = beginWriteTxn.query("MUSIC", strArr2, str, strArr, (String) null, (String) null, (String) null);
            while (query != null && query.moveToNext()) {
                arrayList.add(Long.valueOf(query.getLong(0)));
            }
            IOUtils.safeClose(query);
            if (arrayList.isEmpty()) {
                return 0;
            }
            for (Long l : arrayList) {
                ActivityEventsUtils.storeCancellationActivityEvent(getContext(), l.longValue(), new DistilledContextTokenProvider(getContext()).getDistilledContext());
            }
            ContentValues contentValues = new ContentValues();
            MusicFile.configureResetCacheEntry(contentValues);
            r5 = beginWriteTxn.update("MUSIC", contentValues, str, strArr) > 0;
            if (!r5) {
                Log.w("MusicStore", "Failed to expire woodstock tracks ");
            }
            endWriteTxn(beginWriteTxn, r5);
            if (LOGV) {
                int size = arrayList.size();
                StringBuilder sb = new StringBuilder(39);
                sb.append("expireWoodstockTracks: size=");
                sb.append(size);
                Log.d("MusicStore", sb.toString());
            }
            return arrayList.size();
        } finally {
            endWriteTxn(beginWriteTxn, r5);
        }
    }

    public Pair<Integer, Long> getRemainingNeedToKeepOn() {
        Cursor needToKeepOn = getNeedToKeepOn(null, new String[]{"Size"}, null);
        if (needToKeepOn == null) {
            return null;
        }
        long j = 0;
        while (needToKeepOn.moveToNext()) {
            try {
                j += needToKeepOn.getLong(0);
            } finally {
                needToKeepOn.close();
            }
        }
        return Pair.create(Integer.valueOf(needToKeepOn.getCount()), Long.valueOf(j));
    }

    public int upgradeTempCacheForKeepon(int minQuality, final Collection<Long> doNotIncludeIds) {
        StringBuilder sb = new StringBuilder();
        sb.append("LocalCopyType=100");
        int requestedAudioQualityToLocalCopyQuality = DownloadUtils.requestedAudioQualityToLocalCopyQuality(minQuality);
        StringBuilder sb2 = new StringBuilder(64);
        sb2.append("(LocalCopyStreamFidelity=1) OR (LocalCopyQuality >= ");
        sb2.append(requestedAudioQualityToLocalCopyQuality);
        sb2.append(")");
        DbUtils.addAndCondition(sb, sb2.toString());
        if (doNotIncludeIds != null && !doNotIncludeIds.isEmpty()) {
            StringBuilder sb3 = new StringBuilder();
            sb3.append("MusicId");
            sb3.append(" NOT ");
            DbUtils.appendIN(sb3, doNotIncludeIds);
            DbUtils.addAndCondition(sb, sb3.toString());
        }
        String buildQueryString = SQLiteQueryBuilder.buildQueryString(true, "SHOULDKEEPON JOIN MUSIC ON (SHOULDKEEPON.MusicId = MUSIC.Id) ", new String[]{"MusicId"}, sb.toString(), "MusicId", null, null, null);
        StringBuilder sb4 = new StringBuilder(String.valueOf(buildQueryString).length() + 8);
        sb4.append("Id IN (");
        sb4.append(buildQueryString);
        sb4.append(")");
        String sb5 = sb4.toString();
        ContentValues contentValues = new ContentValues();
        contentValues.put("LocalCopyType", (Integer) 200);
        DatabaseWrapper beginWriteTxn = beginWriteTxn();
        try {
            int update = beginWriteTxn.update("MUSIC", contentValues, sb5, null);
            if (LOGV) {
                StringBuilder sb6 = new StringBuilder(66);
                sb6.append("Upgraded LocalCopyType of ");
                sb6.append(update);
                sb6.append(" rows from TEMP to LONG_TERM.");
                Log.v("MusicStore", sb6.toString());
            }
            endWriteTxn(beginWriteTxn, update > 0);
            return update;
        } catch (Throwable th) {
            endWriteTxn(beginWriteTxn, false);
            throw th;
        }
    }

    public ContentIdentifier[] getNextKeeponToDownload(int limit, Collection<Long> blacklistIds) {
        Cursor needToKeepOn = getNeedToKeepOn(Integer.toString(limit), new String[]{"Id", "Domain"}, blacklistIds);
        if (needToKeepOn == null) {
            return null;
        }
        try {
            if (!needToKeepOn.moveToFirst()) {
                return null;
            }
            ContentIdentifier[] contentIdentifierArr = new ContentIdentifier[1];
            contentIdentifierArr[0] = new ContentIdentifier(needToKeepOn.getLong(0), ContentIdentifier.Domain.fromDBValue(needToKeepOn.getInt(1)) == ContentIdentifier.Domain.PODCASTS ? ContentIdentifier.Domain.PODCASTS : ContentIdentifier.Domain.DEFAULT);
            return contentIdentifierArr;
        } finally {
            needToKeepOn.close();
        }
    }

    public Cursor getNeedToKeepOn(String limit, String[] inColumns, Collection<Long> doNotIncludeIds) {
        return getKeepOn(limit, inColumns, doNotIncludeIds, false, null, true);
    }

    public KeeponNotificationInfo populateKeeponNotificationInformation(Collection<Long> doNotIncludeIds, KeeponNotificationInfo info) {
        if (info == null) {
            info = new KeeponNotificationInfo();
        }
        info.setError();
        DatabaseWrapper beginRead = beginRead();
        ColumnIndexableCursor columnIndexableCursor = null;
        try {
            ArrayList arrayList = new ArrayList();
            columnIndexableCursor = beginRead.rawQuery(getKeepOnIdsToDownloadSql(doNotIncludeIds), null);
            while (columnIndexableCursor.moveToNext()) {
                arrayList.add(Long.valueOf(columnIndexableCursor.getLong("KeepOnId")));
                if (arrayList.size() >= 2) {
                    break;
                }
            }
            List<KeepOnItem> byId = this.mKeepOnTableHelper.getById(beginRead, arrayList);
            IOUtils.safeClose(columnIndexableCursor);
            endRead(beginRead);
            if (byId.size() == 1) {
                populateSingleContainerInfoWithQuery(byId.get(0), info);
            } else if (byId.size() > 1) {
                info.setMultipleContainerInfo();
            } else {
                Log.wtf("MusicStore", "No containers scheduled for download. Not populating notification info", new Throwable());
            }
            return info;
        } catch (Throwable th) {
            IOUtils.safeClose(columnIndexableCursor);
            endRead(beginRead);
            throw th;
        }
    }

    private void populateSingleContainerInfoWithQuery(final KeepOnItem keepOnItem, final KeeponNotificationInfo info) {
        String[] strArr;
        String str;
        ColumnIndexableCursor columnIndexableCursor;
        KeepOnManager.Item item = keepOnItem.getItem();
        String str2 = null;
        if (item.getType() == 2) {
            info.setSingleContainerInfo(item, AutoPlaylistCursorFactory.getAutoPlaylistName(getContext(), item.getId()), null);
        }
        int type = item.getType();
        String str3 = "Id";
        if (type == 0) {
            strArr = new String[]{"Album", "AlbumArtist"};
            str = "MUSIC";
            str3 = "AlbumId";
        } else if (type == 1) {
            strArr = new String[]{PublicContentProviderConstants.Account.NAME_COLUMN};
            str = "LISTS";
        } else if (type == 3) {
            strArr = new String[]{PublicContentProviderConstants.Account.NAME_COLUMN};
            str = "RADIO_STATIONS";
        } else if (type == 4) {
            strArr = new String[]{"Title"};
            str = "PODCAST_EPISODE";
        } else if (type == 5) {
            strArr = new String[]{"Title"};
            str = "PODCAST_SERIES";
        } else {
            Log.e("MusicStore", "Unhandled container type.");
            return;
        }
        DatabaseWrapper beginRead = beginRead();
        try {
            columnIndexableCursor = beginRead.query(str, strArr, String.format("%s = ?", str3), new String[]{String.valueOf(item.getId())});
            if (columnIndexableCursor != null) {
                try {
                    String str4 = "";
                    if (columnIndexableCursor.moveToFirst()) {
                        if (!columnIndexableCursor.isNull(0)) {
                            str4 = columnIndexableCursor.getString(0);
                        }
                        if (item.getType() == 0 && !columnIndexableCursor.isNull(1)) {
                            str2 = columnIndexableCursor.getString(1);
                        }
                    } else {
                        Log.w("MusicStore", String.format("Could not lookup on metadata for %s for keepOnId: %s", item, Long.valueOf(keepOnItem.getId())));
                    }
                    info.setSingleContainerInfo(item, str4, str2);
                    IOUtils.safeClose(columnIndexableCursor);
                    endRead(beginRead);
                    return;
                } catch (Throwable th) {
                    th = th;
                    IOUtils.safeClose(columnIndexableCursor);
                    endRead(beginRead);
                    throw th;
                }
            }
            IOUtils.safeClose(columnIndexableCursor);
            endRead(beginRead);
        } catch (Throwable th) {
            columnIndexableCursor = null;
        }
    }

    public boolean shouldKeepOn(long musicId) {
        return this.mShouldKeepOnItemRepository.hasEntryForMusicId(musicId);
    }

    private Cursor getKeepOn(String limit, String[] inColumns, Collection<Long> doNotIncludeIds, boolean needsKeeponJoin, String condition, boolean sorted) {
        String str;
        SQLiteQueryBuilder sQLiteQueryBuilder = new SQLiteQueryBuilder();
        StringBuilder sb = new StringBuilder();
        sb.append("SHOULDKEEPON JOIN MUSIC ON (SHOULDKEEPON.MusicId = MUSIC.Id) ");
        if (needsKeeponJoin) {
            sb.append(" JOIN KEEPON ON (SHOULDKEEPON.KeepOnId = KEEPON.KeepOnId) ");
        }
        sQLiteQueryBuilder.setTables(sb.toString());
        String shouldKeeponConditionStatement = getShouldKeeponConditionStatement(condition, doNotIncludeIds);
        if (!sorted) {
            str = null;
        } else {
            str = "SHOULDKEEPON.KeepOnId ASC ";
        }
        DatabaseWrapper beginRead = beginRead();
        try {
            ColumnIndexableCursor query = beginRead.query(sQLiteQueryBuilder, inColumns, shouldKeeponConditionStatement, (String[]) null, "MusicId", (String) null, str, limit);
            if (query != null) {
                query.getCount();
            }
            return query;
        } finally {
            endRead(beginRead);
        }
    }

    private String getShouldKeeponConditionStatement(String additionalCondition, Collection<Long> doNotIncludeIds) {
        StringBuilder sb = new StringBuilder();
        sb.append("(LocalCopyType <> 200)");
        if (additionalCondition != null) {
            StringBuilder sb2 = new StringBuilder(String.valueOf(additionalCondition).length() + 2);
            sb2.append("(");
            sb2.append(additionalCondition);
            sb2.append(")");
            DbUtils.addAndCondition(sb, sb2.toString());
        }
        if (doNotIncludeIds != null && !doNotIncludeIds.isEmpty()) {
            StringBuilder sb3 = new StringBuilder();
            sb3.append("MusicId");
            sb3.append(" NOT ");
            DbUtils.appendIN(sb3, doNotIncludeIds);
            DbUtils.addAndCondition(sb, sb3.toString());
        }
        return sb.toString();
    }

    public void addKeepOnWearOptOut(String nodeId, long keepOnId) {
        DatabaseWrapper beginWriteTxn = beginWriteTxn();
        try {
            ContentValues contentValues = new ContentValues(2);
            contentValues.put("KeepOnId", Long.valueOf(keepOnId));
            contentValues.put("WearNodeId", nodeId);
            beginWriteTxn.insert("KEEP_ON_WEAR_OPT_OUTS", contentValues);
            endWriteTxn(beginWriteTxn, true);
        } catch (Throwable th) {
            endWriteTxn(beginWriteTxn, false);
            throw th;
        }
    }

    public int removeKeepOnWearOptOut(String nodeId, long keepOnId) {
        DatabaseWrapper beginWriteTxn = beginWriteTxn();
        try {
            int delete = beginWriteTxn.delete("KEEP_ON_WEAR_OPT_OUTS", "KeepOnId=? AND WearNodeId=?", new String[]{String.valueOf(keepOnId), nodeId});
            endWriteTxn(beginWriteTxn, true);
            return delete;
        } catch (Throwable th) {
            endWriteTxn(beginWriteTxn, false);
            throw th;
        }
    }

    public void addSideloadedWearOptInForAlbum(String nodeId, long albumId) {
        DatabaseWrapper beginWriteTxn = beginWriteTxn();
        try {
            ContentValues contentValues = new ContentValues(2);
            contentValues.put("WearNodeId", nodeId);
            contentValues.put("AlbumId", Long.valueOf(albumId));
            beginWriteTxn.insert("SIDELOADED_WEAR_OPT_INS", contentValues);
            endWriteTxn(beginWriteTxn, true);
        } catch (Throwable th) {
            endWriteTxn(beginWriteTxn, false);
            throw th;
        }
    }

    public void addSideloadedWearOptInForList(String nodeId, long listId) {
        DatabaseWrapper beginWriteTxn = beginWriteTxn();
        try {
            ContentValues contentValues = new ContentValues(2);
            contentValues.put("WearNodeId", nodeId);
            contentValues.put("ListId", Long.valueOf(listId));
            beginWriteTxn.insert("SIDELOADED_WEAR_OPT_INS", contentValues);
            endWriteTxn(beginWriteTxn, true);
        } catch (Throwable th) {
            endWriteTxn(beginWriteTxn, false);
            throw th;
        }
    }

    public int removeSideloadedWearOptInForAlbum(String nodeId, long albumId) {
        DatabaseWrapper beginWriteTxn = beginWriteTxn();
        try {
            int delete = beginWriteTxn.delete("SIDELOADED_WEAR_OPT_INS", "AlbumId=? AND WearNodeId=?", new String[]{String.valueOf(albumId), nodeId});
            endWriteTxn(beginWriteTxn, true);
            return delete;
        } catch (Throwable th) {
            endWriteTxn(beginWriteTxn, false);
            throw th;
        }
    }

    public int removeSideloadedWearOptInForList(String nodeId, long listId) {
        DatabaseWrapper beginWriteTxn = beginWriteTxn();
        try {
            int delete = beginWriteTxn.delete("SIDELOADED_WEAR_OPT_INS", "ListId=? AND WearNodeId=?", new String[]{String.valueOf(listId), nodeId});
            endWriteTxn(beginWriteTxn, true);
            return delete;
        } catch (Throwable th) {
            endWriteTxn(beginWriteTxn, false);
            throw th;
        }
    }

    private boolean isKeepOnManagerItemSelectedAsKeepOn(KeepOnManager.Item item) {
        DatabaseWrapper beginRead = beginRead();
        try {
            return this.mKeepOnTableHelper.exists(beginRead, item);
        } finally {
            endRead(beginRead);
        }
    }

    public boolean isPodcastEpisodeAutoPinned(long podcastEpisodeId) {
        if (isPodcastEpisodeManuallyKept(podcastEpisodeId)) {
            return false;
        }
        DatabaseWrapper beginRead = beginRead();
        ColumnIndexableCursor columnIndexableCursor = null;
        try {
            columnIndexableCursor = beginRead.query("PODCAST_EPISODE", new String[]{"MusicId"}, String.format("%s = ?", "Id"), new String[]{Long.toString(podcastEpisodeId)});
            if (columnIndexableCursor != null && columnIndexableCursor.moveToNext()) {
                long j = columnIndexableCursor.getLong("MusicId");
                IOUtils.safeClose(columnIndexableCursor);
                endRead(beginRead);
                return this.mShouldKeepOnItemRepository.hasEntryForMusicId(j);
            }
            return false;
        } finally {
            IOUtils.safeClose(columnIndexableCursor);
            endRead(beginRead);
        }
    }

    public boolean isPodcastEpisodeDownloaded(long podcastEpisodeId) {
        DatabaseWrapper beginRead = beginRead();
        ColumnIndexableCursor columnIndexableCursor = null;
        try {
            boolean z = false;
            columnIndexableCursor = beginRead.rawQuery(String.format("select %s from %s where %s = ?", "EXISTS ( SELECT 1 FROM MUSIC WHERE MUSIC.Id=MusicId AND LocalCopyType=200 LIMIT 1)", "PODCAST_EPISODE", "Id"), new String[]{Long.toString(podcastEpisodeId)});
            if (columnIndexableCursor != null && columnIndexableCursor.moveToNext()) {
                if (columnIndexableCursor.getInt(0) == 1) {
                    z = true;
                }
            }
            return z;
        } finally {
            IOUtils.safeClose(columnIndexableCursor);
            endRead(beginRead);
        }
    }

    public boolean isPodcastEpisodeManuallyKept(long podcastEpisodeId) {
        return isKeepOnManagerItemSelectedAsKeepOn(KeepOnManager.Item.newBuilder().setType(4).setId(podcastEpisodeId).build());
    }

    @Deprecated
    public void updateKeeponDownloadSongCounts_Old(DatabaseWrapper db) {
        ColumnIndexableCursor query = db.query("KEEPON", new String[]{"KeepOnId"}, (String) null, (String[]) null, (String) null, (String) null, (String) null);
        if (query != null) {
            while (query.moveToNext()) {
                try {
                    long j = query.getLong(0);
                    long longValue = shouldKeeponSongCountWithCondition_Old(db, j, null).first.longValue();
                    long longValue2 = shouldKeeponSongCountWithCondition_Old(db, j, "LocalCopyType=200").first.longValue();
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("SongCount", Long.valueOf(longValue));
                    contentValues.put("DownloadedSongCount", Long.valueOf(longValue2));
                    if (db.update("KEEPON", contentValues, "KEEPON.KeepOnId=?", new String[]{Long.toString(j)}) != 1) {
                        StringBuilder sb = new StringBuilder(70);
                        sb.append("Failed to update the download counts for keeponId=");
                        sb.append(j);
                        Log.w("MusicStore", sb.toString());
                    }
                } finally {
                    IOUtils.safeClose(query);
                }
            }
        }
    }

    public List<KeepOnItem> getPendingKeepOnItems() {
        DatabaseWrapper beginRead = beginRead();
        ColumnIndexableCursor columnIndexableCursor = null;
        try {
            ArrayList arrayList = new ArrayList();
            columnIndexableCursor = beginRead.rawQuery(getKeepOnIdsToDownloadSql(new ArrayList()), null);
            while (columnIndexableCursor.moveToNext()) {
                arrayList.add(Long.valueOf(columnIndexableCursor.getLong("KeepOnId")));
            }
            return this.mKeepOnTableHelper.getById(beginRead, arrayList);
        } finally {
            IOUtils.safeClose(columnIndexableCursor);
            endRead(beginRead);
        }
    }

    private String getKeepOnIdsToDownloadSql(Collection<Long> doNotIncludeIds) {
        return SQLiteQueryBuilder.buildQueryString(true, "SHOULDKEEPON JOIN MUSIC ON (SHOULDKEEPON.MusicId = MUSIC.Id) ", new String[]{"KeepOnId"}, getShouldKeeponConditionStatement(null, doNotIncludeIds), null, null, null, null);
    }

    @Deprecated
    private Pair<Long, Long> shouldKeeponSongCountWithCondition_Old(DatabaseWrapper db, long keeponId, String condition) {
        String concat;
        ColumnIndexableCursor columnIndexableCursor = null;
        try {
            String[] strArr = {"count(1), sum(MUSIC.Size)"};
            String valueOf = String.valueOf("SHOULDKEEPON.KeepOnId=?");
            if (condition == null) {
                concat = "";
            } else {
                String valueOf2 = String.valueOf(condition);
                concat = valueOf2.length() != 0 ? " AND ".concat(valueOf2) : new String(" AND ");
            }
            String valueOf3 = String.valueOf(concat);
            columnIndexableCursor = db.query(true, "SHOULDKEEPON  JOIN MUSIC ON (SHOULDKEEPON.MusicId = MUSIC.Id) ", strArr, valueOf3.length() != 0 ? valueOf.concat(valueOf3) : new String(valueOf), new String[]{Long.toString(keeponId)}, (String) null, (String) null, (String) null, (String) null);
            if (columnIndexableCursor != null && columnIndexableCursor.moveToNext()) {
                return new Pair<>(Long.valueOf(columnIndexableCursor.getLong(0)), Long.valueOf(columnIndexableCursor.getLong(1)));
            }
            IOUtils.safeClose(columnIndexableCursor);
            return new Pair<>(0L, 0L);
        } finally {
            IOUtils.safeClose(columnIndexableCursor);
        }
    }

    public void updateKeeponCountsAndSizes(DatabaseWrapper db) {
        for (KeepOnItem keepOnItem : this.mKeepOnTableHelper.getAll(db)) {
            long id = keepOnItem.getId();
            Pair<Long, Long> shouldKeeponSongCountAndSize = getShouldKeeponSongCountAndSize(db, id);
            long longValue = shouldKeeponSongCountAndSize.first.longValue();
            if (!this.mKeepOnTableHelper.update(db, keepOnItem.toBuilder().setSongCount(longValue).setDownloadedSongCount(getShouldKeeponDownloadedSongCountAndSize(db, id)).setContainerSizeInBytes(shouldKeeponSongCountAndSize.second.longValue()).build())) {
                StringBuilder sb = new StringBuilder(70);
                sb.append("Failed to update the download counts for keeponId=");
                sb.append(id);
                Log.w("MusicStore", sb.toString());
            }
        }
    }

    public void updateKeeponDownloadSongCounts() {
        DatabaseWrapper beginWriteTxn = beginWriteTxn();
        try {
            updateKeeponCountsAndSizes(beginWriteTxn);
            endWriteTxn(beginWriteTxn, true);
        } catch (Throwable th) {
            endWriteTxn(beginWriteTxn, false);
            throw th;
        }
    }

    private Pair<Long, Long> getShouldKeeponSongCountAndSize(DatabaseWrapper db, long keeponId) {
        return shouldKeeponSongCountAndSizeWithCondition(db, keeponId, null);
    }

    private long getShouldKeeponDownloadedSongCountAndSize(DatabaseWrapper db, long keeponId) {
        return shouldKeeponSongCountAndSizeWithCondition(db, keeponId, "LocalCopyType=200").first.longValue();
    }

    private Pair<Long, Long> shouldKeeponSongCountAndSizeWithCondition(DatabaseWrapper db, long keeponId, String condition) {
        String concat;
        ColumnIndexableCursor columnIndexableCursor = null;
        try {
            String[] strArr = {"count(1), sum(MUSIC.Size)"};
            String valueOf = String.valueOf("SHOULDKEEPON.KeepOnId=?");
            if (condition == null) {
                concat = "";
            } else {
                String valueOf2 = String.valueOf(condition);
                concat = valueOf2.length() != 0 ? " AND ".concat(valueOf2) : new String(" AND ");
            }
            String valueOf3 = String.valueOf(concat);
            columnIndexableCursor = db.query(true, "SHOULDKEEPON  JOIN MUSIC ON (SHOULDKEEPON.MusicId = MUSIC.Id) ", strArr, valueOf3.length() != 0 ? valueOf.concat(valueOf3) : new String(valueOf), new String[]{Long.toString(keeponId)}, (String) null, (String) null, (String) null, (String) null);
            if (columnIndexableCursor != null && columnIndexableCursor.moveToNext()) {
                return new Pair<>(Long.valueOf(columnIndexableCursor.getLong(0)), Long.valueOf(columnIndexableCursor.getLong(1)));
            }
            IOUtils.safeClose(columnIndexableCursor);
            return new Pair<>(0L, 0L);
        } finally {
            IOUtils.safeClose(columnIndexableCursor);
        }
    }

    public KeepOnItem getKeeponAutoListInfo(long autoPlaylistId) throws DataNotFoundException {
        DatabaseWrapper beginRead = beginRead();
        try {
            return this.mKeepOnTableHelper.getByItem(beginRead, KeepOnManager.Item.newBuilder().setType(2).setId(autoPlaylistId).build());
        } finally {
            endRead(beginRead);
        }
    }

    public long getTotalCachedSize(int type) {
        ColumnIndexableCursor columnIndexableCursor;
        ColumnIndexableCursor query = null;
        if (type == 0 || type == 300) {
            return 0L;
        }
        DatabaseWrapper beginRead = beginRead();
        try {
            query = beginRead.query(true, "MUSIC", new String[]{"sum(LocalCopySize)"}, "LocalCopyType=?", new String[]{Integer.toString(type)}, (String) null, (String) null, (String) null, (String) null);
        } catch (Throwable th) {
            th = th;
            columnIndexableCursor = null;
        }
        try {
            if (query.moveToNext()) {
                long j = query.getLong(0);
                IOUtils.safeClose(query);
                endRead(beginRead);
                return j;
            }
            IOUtils.safeClose(query);
            endRead(beginRead);
            return 0L;
        } catch (Throwable th) {
            columnIndexableCursor = query;
            IOUtils.safeClose(columnIndexableCursor);
            endRead(beginRead);
            throw th;
        }
    }

    public Cursor executeRawQuery(final String query, final String[] selectionArgs) {
        ColumnIndexableCursor columnIndexableCursor;
        DatabaseWrapper beginRead = beginRead();
        try {
            columnIndexableCursor = beginRead.rawQuery(query, selectionArgs);
        } catch (Throwable th) {
            th = th;
            columnIndexableCursor = null;
        }
        try {
            columnIndexableCursor.getCount();
            endRead(beginRead);
            return columnIndexableCursor;
        } catch (Throwable th) {
            IOUtils.safeClose(columnIndexableCursor);
            endRead(beginRead);
            throw th;
        }
    }

    public Cursor executeRawQuery(final String query) {
        return executeRawQuery(query, null);
    }

    public Cursor executeQuery(boolean distinct, String table, String[] columns, String selection, String[] selectionArgs, String groupBy, String having, String orderBy, String limit) {
        ColumnIndexableCursor columnIndexableCursor;
        DatabaseWrapper beginRead = beginRead();
        try {
            columnIndexableCursor = beginRead.query(distinct, table, columns, selection, selectionArgs, groupBy, having, orderBy, limit);
        } catch (Throwable th) {
            th = th;
            columnIndexableCursor = null;
        }
        try {
            columnIndexableCursor.getCount();
            endRead(beginRead);
            return columnIndexableCursor;
        } catch (Throwable th) {
            IOUtils.safeClose(columnIndexableCursor);
            endRead(beginRead);
            throw th;
        }
    }

    public Cursor getDeletableMusicFiles(int storageType) throws IllegalArgumentException {
        if (storageType != 1 && storageType != 2 && storageType != 3) {
            StringBuilder sb = new StringBuilder(33);
            sb.append("Invalid storage type: ");
            sb.append(storageType);
            throw new IllegalArgumentException(sb.toString());
        }
        DatabaseWrapper beginRead = beginRead();
        try {
            return beginRead.query("MUSIC", new String[]{"Id", "LocalCopyPath", "LocalCopyStorageType", "LocalCopyStorageVolumeId"}, "LocalCopyType IN (100,200) AND LocalCopyStorageType =? AND Id NOT IN (SELECT MusicId FROM SHOULDKEEPON)", new String[]{Integer.toString(storageType)}, (String) null, (String) null, (String) null);
        } finally {
            endRead(beginRead);
        }
    }

    public long getSizeOfUndownloadedKeepOnFiles() {
        Cursor needToKeepOn = getNeedToKeepOn(null, new String[]{"Size"}, null);
        long j = 0;
        while (needToKeepOn.moveToNext()) {
            try {
                j += needToKeepOn.getLong(0);
            } finally {
                IOUtils.safeClose(needToKeepOn);
            }
        }
        return j;
    }

    public long getStoredMusicSize() {
        DatabaseWrapper beginRead = beginRead();
        ColumnIndexableCursor columnIndexableCursor = null;
        try {
            columnIndexableCursor = beginRead.query("MUSIC", new String[]{"sum(MUSIC.Size)"}, "MUSIC.LocalCopyType != 0", (String[]) null, (String) null, (String) null, (String) null);
            if (columnIndexableCursor != null && columnIndexableCursor.moveToFirst()) {
                return columnIndexableCursor.getLong(0);
            }
            IOUtils.safeClose(columnIndexableCursor);
            endRead(beginRead);
            return 0L;
        } finally {
            IOUtils.safeClose(columnIndexableCursor);
            endRead(beginRead);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean getAutoPlaylistContains(long autoPlaylistId, ItemType itemType) {
        String str;
        String concat;
        boolean z = false;
        if (LOGV) {
            Log.d("MusicStore", String.format("getAutoPlaylistContains: autoPlaylistId=%d itemType=%s", Long.valueOf(autoPlaylistId), itemType));
        }
        int i = AnonymousClass3.$SwitchMap$com$google$android$music$store$Store$ItemType[itemType.ordinal()];
        if (i == 1) {
            str = "LocalCopyType IN (100,200,300)";
        } else if (i == 2) {
            str = "LocalCopyType != 300";
        } else {
            String valueOf = String.valueOf(itemType);
            StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 19);
            sb.append("Unknown item type: ");
            sb.append(valueOf);
            throw new IllegalStateException(sb.toString());
        }
        if (autoPlaylistId != -4) {
            if (autoPlaylistId != -1) {
                if (autoPlaylistId != -3) {
                    if (autoPlaylistId != -2) {
                        if (autoPlaylistId != -5) {
                            StringBuilder sb2 = new StringBuilder(61);
                            sb2.append("Failed to create query for auto list id: ");
                            sb2.append(autoPlaylistId);
                            throw new IllegalStateException(sb2.toString());
                        }
                        String valueOf2 = String.valueOf("LocalCopyType=100 AND ");
                        String valueOf3 = String.valueOf(str);
                        concat = valueOf3.length() != 0 ? valueOf2.concat(valueOf3) : new String(valueOf2);
                    } else {
                        String valueOf4 = String.valueOf("+Domain=0 AND ");
                        String valueOf5 = String.valueOf(str);
                        concat = valueOf5.length() != 0 ? valueOf4.concat(valueOf5) : new String(valueOf4);
                    }
                } else {
                    String valueOf6 = String.valueOf("(TrackType IN (2,3,1) AND +Domain=0) AND ");
                    String valueOf7 = String.valueOf(str);
                    concat = valueOf7.length() != 0 ? valueOf6.concat(valueOf7) : new String(valueOf6);
                }
            } else {
                String valueOf8 = String.valueOf("SongId IN (SELECT SongId FROM MUSIC WHERE +Domain=0 ORDER BY MUSIC.FileDate DESC  LIMIT 500) AND ");
                String valueOf9 = String.valueOf(str);
                concat = valueOf9.length() != 0 ? valueOf8.concat(valueOf9) : new String(valueOf8);
            }
        } else {
            String valueOf10 = String.valueOf("(Rating > 3) AND ");
            String valueOf11 = String.valueOf(str);
            concat = valueOf11.length() != 0 ? valueOf10.concat(valueOf11) : new String(valueOf10);
        }
        Cursor executeQuery = executeQuery(false, "MUSIC", new String[]{"Id"}, concat, null, null, null, null, TrackJson.MEDIA_TYPE_TRACK);
        if (executeQuery != null) {
            try {
                if (executeQuery.moveToFirst()) {
                    z = true;
                }
            } finally {
                IOUtils.safeClose(executeQuery);
            }
        }
        return z;
    }

    /* renamed from: com.google.android.music.store.Store$3  reason: invalid class name */
    /* loaded from: classes2.dex */
    static /* synthetic */ class AnonymousClass3 {
        static final /* synthetic */ int[] $SwitchMap$com$google$android$music$store$Store$ItemType;

        static {
            int[] iArr = new int[ItemType.values().length];
            $SwitchMap$com$google$android$music$store$Store$ItemType = iArr;
            try {
                iArr[ItemType.LOCAL.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                $SwitchMap$com$google$android$music$store$Store$ItemType[ItemType.REMOTE.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x006b A[Catch: all -> 0x0064, TRY_LEAVE, TryCatch #0 {all -> 0x0064, blocks: (B:19:0x005d, B:25:0x0067, B:27:0x006b), top: B:34:0x005d }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean getAutoPlayIsAllLocal(long r17) {
        /*
            r16 = this;
            r0 = r17
            boolean r2 = com.google.android.music.store.Store.LOGV
            java.lang.String r3 = "MusicStore"
            r4 = 0
            r5 = 1
            if (r2 == 0) goto L1b
            java.lang.Object[] r2 = new java.lang.Object[r5]
            java.lang.Long r6 = java.lang.Long.valueOf(r17)
            r2[r4] = r6
            java.lang.String r6 = "getAutoPlayIsAllLocal: autoPlaylistId=%d "
            java.lang.String r2 = java.lang.String.format(r6, r2)
            com.google.android.music.log.Log.d(r3, r2)
        L1b:
            r6 = -4
            int r2 = (r0 > r6 ? 1 : (r0 == r6 ? 0 : -1))
            if (r2 != 0) goto L27
            java.lang.String r0 = "(Rating > 3)"
            r10 = r0
            goto L44
        L27:
            r6 = -1
            int r2 = (r0 > r6 ? 1 : (r0 == r6 ? 0 : -1))
            if (r2 != 0) goto L31
            java.lang.String r0 = "SongId IN (SELECT SongId FROM MUSIC WHERE +Domain=0 ORDER BY MUSIC.FileDate DESC  LIMIT 500)"
            r10 = r0
            goto L44
        L31:
            r6 = -3
            int r2 = (r0 > r6 ? 1 : (r0 == r6 ? 0 : -1))
            if (r2 != 0) goto L3b
            java.lang.String r0 = "(TrackType IN (2,3,1) AND +Domain=0)"
            r10 = r0
            goto L44
        L3b:
            r6 = -2
            int r2 = (r0 > r6 ? 1 : (r0 == r6 ? 0 : -1))
            if (r2 != 0) goto L8a
            java.lang.String r0 = "+Domain=0"
            r10 = r0
        L44:
            r7 = 0
            java.lang.String[] r9 = new java.lang.String[r5]
            java.lang.String r0 = "Id"
            r9[r4] = r0
            r11 = 0
            r14 = 0
            java.lang.String r13 = "MAX(LocalCopyType) = 0"
            java.lang.String r8 = "MUSIC"
            java.lang.String r12 = "SongId"
            java.lang.String r15 = "1"
            r6 = r16
            android.database.Cursor r1 = r6.executeQuery(r7, r8, r9, r10, r11, r12, r13, r14, r15)
            if (r1 == 0) goto L66
            boolean r0 = r1.moveToFirst()     // Catch: java.lang.Throwable -> L64
            if (r0 != 0) goto L67
            goto L66
        L64:
            r0 = move-exception
            goto L86
        L66:
            r4 = 1
        L67:
            boolean r0 = com.google.android.music.store.Store.LOGV     // Catch: java.lang.Throwable -> L64
            if (r0 == 0) goto L81
            r0 = 32
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L64
            r2.<init>(r0)     // Catch: java.lang.Throwable -> L64
            java.lang.String r0 = "getAutoPlayIsAllLocal: res="
            r2.append(r0)     // Catch: java.lang.Throwable -> L64
            r2.append(r4)     // Catch: java.lang.Throwable -> L64
            java.lang.String r0 = r2.toString()     // Catch: java.lang.Throwable -> L64
            com.google.android.music.log.Log.d(r3, r0)     // Catch: java.lang.Throwable -> L64
        L81:
            com.google.android.music.utils.IOUtils.safeClose(r1)
            return r4
        L86:
            com.google.android.music.utils.IOUtils.safeClose(r1)
            throw r0
        L8a:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            r3 = 61
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>(r3)
            java.lang.String r3 = "Failed to create query for auto list id: "
            r4.append(r3)
            r4.append(r0)
            java.lang.String r0 = r4.toString()
            r2.<init>(r0)
            throw r2
        */
        String selection;
        if (r17 == -4) {
            selection = "(Rating > 3)";
        } else if (r17 == -1) {
            selection = "SongId IN (SELECT SongId FROM MUSIC WHERE +Domain=0 ORDER BY MUSIC.FileDate DESC LIMIT 500)";
        } else if (r17 == -3) {
            selection = "(TrackType IN (2,3,1) AND +Domain=0)";
        } else if (r17 == -2) {
            selection = "+Domain=0";
        } else {
            throw new IllegalStateException("Failed to create query for auto list id: " + r17);
        }
        android.database.Cursor cursor = executeQuery(false, "MUSIC", new String[]{"Id"}, selection,
                null, "SongId", "MAX(LocalCopyType) = 0", null, "1");
        try {
            return cursor == null || !cursor.moveToFirst();
        } finally {
            com.google.android.music.utils.IOUtils.safeClose(cursor);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:72:0x022a A[Catch: all -> 0x0281, TRY_LEAVE, TryCatch #3 {all -> 0x0281, blocks: (B:70:0x020f, B:72:0x022a, B:30:0x0147, B:32:0x014d, B:36:0x0161, B:40:0x0170, B:42:0x0187, B:44:0x0190, B:57:0x01b8, B:63:0x01c9, B:39:0x016c, B:35:0x015b), top: B:90:0x0147 }] */
    /* JADX WARN: Removed duplicated region for block: B:75:0x024a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean updateCachedFileLocation(com.google.android.music.download.ContentIdentifier r32, java.lang.String r33, int r34, long r35, int r37, java.util.UUID r38, int r39, int r40) {
        /*
            Method dump skipped, instructions count: 651
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.music.store.Store.updateCachedFileLocation(com.google.android.music.download.ContentIdentifier, java.lang.String, int, long, int, java.util.UUID, int, int):boolean");
    }

    public void restoreTrumpedMusicFiles(UUID idToRestore) {
        CacheLocation cacheLocation;
        String str;
        String str2;
        if (LOGV) {
            String valueOf = String.valueOf(idToRestore);
            StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 38);
            sb.append("restoreTrumpedMusicFiles: idToRestore=");
            sb.append(valueOf);
            Log.v("MusicStore", sb.toString());
        }
        int i = 0;
        int i2 = 1;
        int i3 = 2;
        String[] strArr = {idToRestore.toString()};
        CacheLocation knownLocationByID = CacheLocationManager.getInstance(getContext()).getKnownLocationByID(idToRestore);
        String str3 = "id=?";
        String str4 = "Id=?";
        String str5 = "LocalCopyStreamFidelity";
        Cursor executeQuery = executeQuery(false, "MUSIC_RESTORE", new String[]{"id", "MusicId", "LocalCopyType", "LocalCopyPath", "LocalCopyStreamFidelity"}, "LocalCopyStorageVolumeId=?", strArr, null, null, null, null);
        while (executeQuery != null) {
            try {
                if (!executeQuery.moveToNext()) {
                    break;
                }
                long j = executeQuery.getLong(i);
                long j2 = executeQuery.getLong(i2);
                int i4 = executeQuery.getInt(i3);
                String string = executeQuery.getString(3);
                int i5 = executeQuery.getInt(4);
                DatabaseWrapper beginWriteTxn = beginWriteTxn();
                if (!checkTrumpedMusicDbEntry(j2)) {
                    cacheLocation = knownLocationByID;
                    str = str4;
                    str2 = str5;
                } else {
                    cacheLocation = knownLocationByID;
                    if (!checkOriginalTrumpedFile(cacheLocation, string)) {
                        str = str4;
                        str2 = str5;
                    } else {
                        ContentValues contentValues = new ContentValues();
                        contentValues.put("LocalCopyStorageVolumeId", idToRestore.toString());
                        contentValues.put("LocalCopyType", Integer.valueOf(i4));
                        contentValues.put("LocalCopyPath", string);
                        str2 = str5;
                        contentValues.put(str2, Integer.valueOf(i5));
                        if (cacheLocation != null) {
                            contentValues.put("LocalCopyStorageType", Integer.valueOf(CacheUtils.getSchemaValueForStorageType(cacheLocation.getStorageType())));
                        }
                        String[] strArr2 = {Long.toString(j2)};
                        str = str4;
                        beginWriteTxn.update("MUSIC", contentValues, str, strArr2);
                    }
                }
                String[] strArr3 = {Long.toString(j)};
                String str6 = str3;
                beginWriteTxn.delete("MUSIC_RESTORE", str6, strArr3);
                endWriteTxn(beginWriteTxn, true);
                str3 = str6;
                str4 = str;
                str5 = str2;
                knownLocationByID = cacheLocation;
                i = 0;
                i2 = 1;
                i3 = 2;
            } finally {
                IOUtils.safeClose(executeQuery);
            }
        }
    }

    private boolean checkOriginalTrumpedFile(CacheLocation location, String path) {
        CacheLocation asMusicCacheLocation = CacheLocationManager.getInstance(getContext()).asMusicCacheLocation(location);
        if (asMusicCacheLocation != null) {
            location = asMusicCacheLocation;
        }
        File cacheFile = location.getCacheFile(path);
        return cacheFile.exists() && cacheFile.isFile();
    }

    private boolean checkTrumpedMusicDbEntry(long id) {
        Cursor executeQuery = executeQuery(false, "MUSIC", new String[]{"LocalCopyType"}, "Id=?", new String[]{Long.toString(id)}, null, null, null, null);
        if (executeQuery != null) {
            try {
                if (executeQuery.moveToFirst()) {
                    if (executeQuery.getInt(0) != 0) {
                        return true;
                    }
                }
            } finally {
                IOUtils.safeClose(executeQuery);
            }
        }
        return false;
    }

    public void markSongPlayed(long xId) {
        markSongPlayed(xId, System.currentTimeMillis());
    }

    public void markSongPlayed(long xId, long eventTimeMs) {
        Pair<Boolean, Long> markSongPlayedInternal = markSongPlayedInternal(xId, eventTimeMs);
        if (markSongPlayedInternal.first.booleanValue()) {
            UsageReportingUtil.blockingReportSongUsage(getContext(), markSongPlayedInternal.second.longValue());
        }
    }

    Pair<Boolean, Long> markSongPlayedInternal(long xId, long eventTimeMs) {
        ColumnIndexableCursor columnIndexableCursor;
        long j;
        DatabaseWrapper beginWriteTxn = beginWriteTxn();
        boolean z = false;
        try {
            String[] strArr = {Long.toString(xId)};
            columnIndexableCursor = beginWriteTxn.query("MUSIC", new String[]{"PlayCount", "LastPlayDate", "SongId"}, "Id=?", strArr, (String) null, (String) null, (String) null);
            if (columnIndexableCursor != null) {
                try {
                    if (columnIndexableCursor.moveToNext()) {
                        long j2 = columnIndexableCursor.getLong(0);
                        long max = Math.max(eventTimeMs, columnIndexableCursor.getLong(1));
                        j = columnIndexableCursor.getLong(2);
                        ContentValues contentValues = new ContentValues();
                        contentValues.put("PlayCount", Long.valueOf(j2 + 1));
                        contentValues.put("LastPlayDate", Long.valueOf(max));
                        if (beginWriteTxn.update("MUSIC", contentValues, "Id=?", strArr) == 1) {
                            z = true;
                        }
                        IOUtils.safeClose(columnIndexableCursor);
                        endWriteTxn(beginWriteTxn, z);
                        return new Pair<>(Boolean.valueOf(z), Long.valueOf(j));
                    }
                } catch (Throwable th) {
                    th = th;
                    IOUtils.safeClose(columnIndexableCursor);
                    endWriteTxn(beginWriteTxn, false);
                    throw th;
                }
            }
            j = 0;
            IOUtils.safeClose(columnIndexableCursor);
            endWriteTxn(beginWriteTxn, z);
            return new Pair<>(Boolean.valueOf(z), Long.valueOf(j));
        } catch (Throwable th) {
            columnIndexableCursor = null;
        }
        throw new AssertionError("Unreachable");
    }

    public long getMostRecentPlayDate() {
        Cursor executeQuery = executeQuery(false, "MUSIC", new String[]{"LastPlayDate"}, null, null, null, null, "LastPlayDate DESC", TrackJson.MEDIA_TYPE_TRACK);
        if (executeQuery != null) {
            try {
                if (executeQuery.moveToFirst()) {
                    return executeQuery.getLong(0);
                }
            } finally {
                IOUtils.safeClose(executeQuery);
            }
        }
        return 0L;
    }

    public Cursor getLeastRecentlyUsedMusicCacheFiles(int storageType, Set<Long> blacklistedIds) {
        String str;
        String[] strArr;
        if (storageType != 0 && storageType != 1 && storageType != 2 && storageType != 3) {
            StringBuilder sb = new StringBuilder(41);
            sb.append("Got unsupported storage type: ");
            sb.append(storageType);
            throw new IllegalArgumentException(sb.toString());
        }
        String str2 = "";
        if (Environment.isExternalStorageEmulated()) {
            strArr = new String[]{Integer.toString(100)};
            str = "";
        } else {
            str = " AND LocalCopyStorageType=?";
            strArr = new String[]{Integer.toString(100), Integer.toString(storageType)};
        }
        if (blacklistedIds != null && blacklistedIds.size() > 0) {
            String valueOf = String.valueOf(DbUtils.getNotInClause("Id", blacklistedIds));
            str2 = valueOf.length() != 0 ? " AND ".concat(valueOf) : new String(" AND ");
        }
        DatabaseWrapper beginRead = beginRead();
        try {
            StringBuilder sb2 = new StringBuilder(String.valueOf(str).length() + 15 + String.valueOf(str2).length());
            sb2.append("LocalCopyType=?");
            sb2.append(str);
            sb2.append(str2);
            ColumnIndexableCursor query = beginRead.query("MUSIC", new String[]{"Id", "LocalCopyPath", "LocalCopyStorageType", "LocalCopyStorageVolumeId"}, sb2.toString(), strArr, (String) null, (String) null, "max(CacheDate,LastPlayDate)", "10");
            if (query != null) {
                query.getCount();
                return query;
            }
            endRead(beginRead);
            return null;
        } finally {
            endRead(beginRead);
        }
    }

    public Cursor getLeastRecentlyUsedArtCacheFiles(int limit, Set<String> blacklistedIds) {
        String str;
        if (blacklistedIds != null && blacklistedIds.size() > 0) {
            str = DbUtils.getStringNotInClause("RemoteLocation", blacklistedIds);
        } else {
            str = null;
        }
        DatabaseWrapper beginRead = beginRead();
        try {
            ColumnIndexableCursor query = beginRead.query("ARTWORK_CACHE", new String[]{"RemoteLocation", "LocalLocation", "LocalLocationStorageType", "VolumeUUID"}, str, (String[]) null, (String) null, (String) null, "Timestamp", limit > 0 ? String.valueOf(limit) : null);
            if (query != null) {
                query.getCount();
                return query;
            }
            return null;
        } finally {
            endRead(beginRead);
        }
    }

    public int deleteAllDefaultDomainMatchingMusicFiles(long musicId) {
        int deleteAllMatchingLocalMusicFiles = deleteAllMatchingLocalMusicFiles(musicId);
        Log.i("MusicStore", String.format("%d local files deleted for musicId %d", Integer.valueOf(deleteAllMatchingLocalMusicFiles), Long.valueOf(musicId)));
        try {
            long songId = getSongId(musicId);
            String str = MusicFile.MEDIA_STORE_SOURCE_ACCOUNT_AS_STRING;
            StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 41);
            sb.append("SongId=? AND SourceAccount<>");
            sb.append(str);
            sb.append(" AND ");
            sb.append("Domain");
            sb.append("=");
            sb.append(0);
            int deleteLockerTracks = deleteLockerTracks(sb.toString(), new String[]{String.valueOf(songId)});
            Log.i("MusicStore", String.format("%d remote files deleted for musicId %d", Integer.valueOf(deleteLockerTracks), Long.valueOf(musicId)));
            return deleteAllMatchingLocalMusicFiles + deleteLockerTracks;
        } catch (FileNotFoundException e) {
            StringBuilder sb2 = new StringBuilder(46);
            sb2.append("Music file not found. Id: ");
            sb2.append(musicId);
            Log.w("MusicStore", sb2.toString());
            return 0;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int deletePersistentNautilusTracksFromAlbum(long albumId) {
        int deleteLockerTracks = deleteLockerTracks("AlbumId=? AND TrackType=5", new String[]{String.valueOf(albumId)});
        Log.i("MusicStore", String.format("%d nautilus files deleted for album %d.", Integer.valueOf(deleteLockerTracks), Long.valueOf(albumId)));
        return deleteLockerTracks;
    }

    private int deleteLockerTracks(String selection, String[] selectionArgs) {
        return deleteLockerTracks(getLockerTracksAccountAndSourceId(selection, selectionArgs));
    }

    private List<Pair<Integer, String>> getLockerTracksAccountAndSourceId(String selection, String[] selectionArgs) {
        ArrayList newArrayList = Lists.newArrayList();
        DatabaseWrapper beginRead = beginRead();
        ColumnIndexableCursor columnIndexableCursor = null;
        try {
            columnIndexableCursor = beginRead.query("MUSIC", new String[]{"SourceAccount", "SourceId", "Domain"}, selection, selectionArgs, (String) null, (String) null, (String) null);
            if (columnIndexableCursor != null) {
                while (columnIndexableCursor.moveToNext()) {
                    int i = columnIndexableCursor.getInt(0);
                    String string = columnIndexableCursor.getString(1);
                    int i2 = columnIndexableCursor.getInt(2);
                    if (i == 0) {
                        Log.wtf("MusicStore", "Sideloaded song encountered when expecting locker songs only", new Exception());
                    } else if (i2 != 0) {
                        StringBuilder sb = new StringBuilder(79);
                        sb.append("Non-default domain is encountered when expecting locker songs only. ");
                        sb.append(i2);
                        Log.wtf("MusicStore", sb.toString(), new Exception());
                    } else {
                        newArrayList.add(new Pair(Integer.valueOf(i), string));
                    }
                }
            }
            return newArrayList;
        } finally {
            IOUtils.safeClose(columnIndexableCursor);
            endRead(beginRead);
        }
    }

    private int deleteLockerTracks(List<Pair<Integer, String>> sourceAccountAndSourceIdPairs) {
        DatabaseWrapper beginWriteTxn = beginWriteTxn();
        final HashSet<String> newHashSet = Sets.newHashSet();
        try {
            int i = 0;
            for (Pair<Integer, String> pair : sourceAccountAndSourceIdPairs) {
                int intValue = pair.first.intValue();
                String str = pair.second;
                String deleteAndGetLocalCacheFilepath = MusicFile.deleteAndGetLocalCacheFilepath(getContext(), beginWriteTxn, intValue, str);
                i = (int) (i + MusicFileTombstone.insertMusicTombstone(beginWriteTxn, str, intValue));
                if (deleteAndGetLocalCacheFilepath != null) {
                    newHashSet.add(deleteAndGetLocalCacheFilepath);
                }
            }
            endWriteTxn(beginWriteTxn, true);
            AsyncWorkers.runAsync(AsyncWorkers.getBackendServiceWorker(), new Runnable() { // from class: com.google.android.music.store.Store.2
                @Override // java.lang.Runnable
                public void run() {
                    for (String str2 : newHashSet) {
                        try {
                            if (!new File(str2).delete()) {
                                StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 30);
                                sb.append("Could not delete cache file <");
                                sb.append(str2);
                                sb.append(">");
                                Log.w("MusicStore", sb.toString());
                            }
                        } catch (Exception e) {
                            StringBuilder sb2 = new StringBuilder(String.valueOf(str2).length() + 38);
                            sb2.append("Exception while deleting cache file <");
                            sb2.append(str2);
                            sb2.append(">");
                            Log.e("MusicStore", sb2.toString(), e);
                        }
                    }
                }
            });
            return i;
        } catch (Throwable th) {
            endWriteTxn(beginWriteTxn, false);
            throw th;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0085  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int deleteAllMatchingLocalMusicFiles(long r17) {
        /*
            r16 = this;
            r1 = r16
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            com.google.android.music.store.DatabaseWrapper r11 = r16.beginRead()
            r12 = 0
            r13 = 0
            r3 = r17
            long r3 = getSongId(r11, r3)     // Catch: java.lang.Throwable -> L67 java.io.FileNotFoundException -> L69
            java.lang.String r0 = "MUSIC"
            r14 = 2
            java.lang.String[] r5 = new java.lang.String[r14]     // Catch: java.lang.Throwable -> L67 java.io.FileNotFoundException -> L69
            java.lang.String r6 = "Id"
            r5[r12] = r6     // Catch: java.lang.Throwable -> L67 java.io.FileNotFoundException -> L69
            java.lang.String r6 = "LocalCopyStorageType"
            r15 = 1
            r5[r15] = r6     // Catch: java.lang.Throwable -> L67 java.io.FileNotFoundException -> L69
            java.lang.String r6 = "SongId=? AND LocalCopyType=?"
            java.lang.String[] r7 = new java.lang.String[r14]     // Catch: java.lang.Throwable -> L67 java.io.FileNotFoundException -> L69
            java.lang.String r3 = java.lang.String.valueOf(r3)     // Catch: java.lang.Throwable -> L67 java.io.FileNotFoundException -> L69
            r7[r12] = r3     // Catch: java.lang.Throwable -> L67 java.io.FileNotFoundException -> L69
            r3 = 300(0x12c, float:4.2E-43)
            java.lang.String r3 = java.lang.String.valueOf(r3)     // Catch: java.lang.Throwable -> L67 java.io.FileNotFoundException -> L69
            r7[r15] = r3     // Catch: java.lang.Throwable -> L67 java.io.FileNotFoundException -> L69
            r8 = 0
            r9 = 0
            r10 = 0
            r3 = r11
            r4 = r0
            com.google.android.music.utils.ColumnIndexableCursor r13 = r3.query(r4, r5, r6, r7, r8, r9, r10)     // Catch: java.lang.Throwable -> L67 java.io.FileNotFoundException -> L69
            r3 = 0
            if (r13 == 0) goto L72
        L41:
            boolean r0 = r13.moveToNext()     // Catch: java.io.FileNotFoundException -> L65 java.lang.Throwable -> L67
            if (r0 == 0) goto L72
            long r4 = r13.getLong(r12)     // Catch: java.io.FileNotFoundException -> L65 java.lang.Throwable -> L67
            java.lang.Long r0 = java.lang.Long.valueOf(r4)     // Catch: java.io.FileNotFoundException -> L65 java.lang.Throwable -> L67
            r2.add(r0)     // Catch: java.io.FileNotFoundException -> L65 java.lang.Throwable -> L67
            if (r3 != 0) goto L41
            int r0 = r13.getInt(r15)     // Catch: java.io.FileNotFoundException -> L65 java.lang.Throwable -> L67
            r4 = 3
            if (r0 == r4) goto L63
            if (r0 != r14) goto L64
            boolean r0 = android.os.Environment.isExternalStorageEmulated()     // Catch: java.io.FileNotFoundException -> L65 java.lang.Throwable -> L67
            if (r0 != 0) goto L64
        L63:
            r3 = 1
        L64:
            goto L41
        L65:
            r0 = move-exception
            goto L6b
        L67:
            r0 = move-exception
            goto Laa
        L69:
            r0 = move-exception
            r3 = 0
        L6b:
            java.lang.String r4 = "MusicStore"
            java.lang.String r5 = "File not found"
            com.google.android.music.log.Log.w(r4, r5, r0)     // Catch: java.lang.Throwable -> L67
        L72:
            com.google.android.music.utils.IOUtils.safeClose(r13)
            r1.endRead(r11)
            java.util.Iterator r0 = r2.iterator()
            r2 = 0
        L7f:
            boolean r4 = r0.hasNext()
            if (r4 == 0) goto L98
            java.lang.Object r4 = r0.next()
            java.lang.Long r4 = (java.lang.Long) r4
            long r4 = r4.longValue()
            boolean r4 = r1.deleteLocalMusicFile(r4)
            if (r4 == 0) goto L97
            int r2 = r2 + 1
        L97:
            goto L7f
        L98:
            if (r2 != 0) goto La9
            if (r3 == 0) goto La9
            android.content.Context r0 = r16.getContext()
            int r3 = com.google.android.music.R.string.sd_card_delete_failed
            android.widget.Toast r0 = android.widget.Toast.makeText(r0, r3, r12)
            r0.show()
        La9:
            return r2
        Laa:
            com.google.android.music.utils.IOUtils.safeClose(r13)
            r1.endRead(r11)
            goto Lb2
        Lb1:
            throw r0
        Lb2:
            goto Lb1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.music.store.Store.deleteAllMatchingLocalMusicFiles(long):int");
    }

    public boolean deleteLocalMusicFile(long musicId) {
        try {
            MusicFile summaryMusicFile = MusicFile.getSummaryMusicFile(this, musicId);
            if (summaryMusicFile.getLocalCopyType() == 300) {
                long parseLong = Long.parseLong(summaryMusicFile.getSourceId());
                if (parseLong != 0 && deleteFromMediaStore(getContext(), parseLong)) {
                    DatabaseWrapper beginWriteTxn = beginWriteTxn();
                    SQLiteStatement compileDeleteByLocalIdStatement = MusicFile.compileDeleteByLocalIdStatement(beginWriteTxn);
                    MusicFile.delete(compileDeleteByLocalIdStatement, musicId);
                    this.mPlayListDatabaseRepository.deleteLocalMusic(beginWriteTxn, musicId);
                    IOUtils.safeClose(compileDeleteByLocalIdStatement);
                    endWriteTxn(beginWriteTxn, true);
                    return true;
                }
            }
            return false;
        } catch (DataNotFoundException e) {
            return true;
        }
    }

    public void fixLocalPathSize(Map<Long, Long> localPathSizeToFix) {
        if (!localPathSizeToFix.isEmpty()) {
            int size = localPathSizeToFix.size();
            StringBuilder sb = new StringBuilder(47);
            sb.append("Fixing cached file sizes for ");
            sb.append(size);
            sb.append(" files.");
            Log.w("MusicStore", sb.toString());
            DatabaseWrapper beginWriteTxn = beginWriteTxn();
            try {
                long j = 0;
                for (Map.Entry<Long, Long> entry : localPathSizeToFix.entrySet()) {
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("LocalCopySize", entry.getValue());
                    beginWriteTxn.update("MUSIC", contentValues, "Id=?", new String[]{Long.toString(entry.getKey().longValue())});
                    j++;
                    if (j >= 250) {
                        beginWriteTxn.yieldIfContendedSafely(200L);
                        j = 0;
                    }
                }
                endWriteTxn(beginWriteTxn, true);
                Log.i("MusicStore", "Successfully fixed the cached file sizes");
            } catch (Throwable th) {
                endWriteTxn(beginWriteTxn, false);
                Log.i("MusicStore", "Successfully fixed the cached file sizes");
                throw th;
            }
        }
    }

    public void clearReferencesInDatabase(Set<Long> nonExisting) {
        if (!nonExisting.isEmpty()) {
            StringBuilder sb = new StringBuilder();
            DbUtils.appendIN(sb, nonExisting);
            if (LOGV) {
                String valueOf = String.valueOf(nonExisting);
                StringBuilder sb2 = new StringBuilder(String.valueOf(valueOf).length() + 51);
                sb2.append("These don't have files on the file system anymore: ");
                sb2.append(valueOf);
                Log.i("MusicStore", sb2.toString());
            }
            DatabaseWrapper beginWriteTxn = beginWriteTxn();
            try {
                ContentValues contentValues = new ContentValues();
                MusicFile.configureResetCacheEntry(contentValues);
                String valueOf2 = String.valueOf(sb);
                StringBuilder sb3 = new StringBuilder(String.valueOf(valueOf2).length() + 3);
                sb3.append("Id ");
                sb3.append(valueOf2);
                beginWriteTxn.update("MUSIC", contentValues, sb3.toString(), null);
                endWriteTxn(beginWriteTxn, true);
            } catch (Throwable th) {
                endWriteTxn(beginWriteTxn, false);
                throw th;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0069  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static boolean deleteFromMediaStore(android.content.Context r9, long r10) {
        /*
            android.net.Uri r0 = android.provider.MediaStore.Audio.Media.EXTERNAL_CONTENT_URI
            android.net.Uri r0 = android.content.ContentUris.withAppendedId(r0, r10)
            r7 = 1
            java.lang.String[] r3 = new java.lang.String[r7]
            java.lang.String r1 = "_data"
            r8 = 0
            r3[r8] = r1
            r4 = 0
            r5 = 0
            r6 = 0
            r1 = r9
            r2 = r0
            com.google.android.music.utils.ColumnIndexableCursor r1 = com.google.android.music.utils.MusicUtils.query(r1, r2, r3, r4, r5, r6)
            java.lang.String r2 = "MusicStore"
            if (r1 == 0) goto L45
            boolean r3 = r1.moveToFirst()     // Catch: java.lang.Throwable -> L41 java.lang.SecurityException -> L43
            if (r3 == 0) goto L45
            boolean r3 = r1.isNull(r8)     // Catch: java.lang.Throwable -> L41 java.lang.SecurityException -> L43
            if (r3 != 0) goto L45
            java.io.File r3 = new java.io.File     // Catch: java.lang.Throwable -> L41 java.lang.SecurityException -> L43
            java.lang.String r4 = r1.getString(r8)     // Catch: java.lang.Throwable -> L41 java.lang.SecurityException -> L43
            r3.<init>(r4)     // Catch: java.lang.Throwable -> L41 java.lang.SecurityException -> L43
            boolean r4 = r3.delete()     // Catch: java.lang.Throwable -> L41 java.lang.SecurityException -> L43
            if (r4 == 0) goto L3a
            r8 = 1
            goto L63
        L3a:
            boolean r3 = r3.exists()     // Catch: java.lang.Throwable -> L41 java.lang.SecurityException -> L43
            r3 = r3 ^ r7
            r8 = r3
            goto L63
        L41:
            r9 = move-exception
            goto Lb1
        L43:
            r3 = move-exception
            goto L5d
        L45:
            r3 = 67
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L41 java.lang.SecurityException -> L43
            r4.<init>(r3)     // Catch: java.lang.Throwable -> L41 java.lang.SecurityException -> L43
            java.lang.String r3 = "Failed to locate audio file in media store. Id="
            r4.append(r3)     // Catch: java.lang.Throwable -> L41 java.lang.SecurityException -> L43
            r4.append(r10)     // Catch: java.lang.Throwable -> L41 java.lang.SecurityException -> L43
            java.lang.String r3 = r4.toString()     // Catch: java.lang.Throwable -> L41 java.lang.SecurityException -> L43
            com.google.android.music.log.Log.w(r2, r3)     // Catch: java.lang.Throwable -> L41 java.lang.SecurityException -> L43
            r8 = 1
            goto L63
        L5d:
            java.lang.String r4 = "Failed to delete music file due to security exception"
            com.google.android.music.log.Log.w(r2, r4, r3)     // Catch: java.lang.Throwable -> L41
        L63:
            com.google.android.music.utils.IOUtils.safeClose(r1)
            if (r8 == 0) goto Lb0
            android.content.ContentResolver r9 = r9.getContentResolver()
            r1 = 0
            int r9 = r9.delete(r0, r1, r1)
            if (r9 != 0) goto L90
            r9 = 71
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>(r9)
            java.lang.String r9 = "Audio file with id "
            r0.append(r9)
            r0.append(r10)
            java.lang.String r9 = " is not found in the media store"
            r0.append(r9)
            java.lang.String r9 = r0.toString()
            com.google.android.music.log.Log.w(r2, r9)
            goto Lb0
        L90:
            if (r9 == r7) goto Lb0
            r0 = 98
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>(r0)
            java.lang.String r0 = "Unexpected return value of "
            r1.append(r0)
            r1.append(r9)
            java.lang.String r9 = " when deleting media store audio file + "
            r1.append(r9)
            r1.append(r10)
            java.lang.String r9 = r1.toString()
            com.google.android.music.log.Log.w(r2, r9)
        Lb0:
            return r8
        Lb1:
            com.google.android.music.utils.IOUtils.safeClose(r1)
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.music.store.Store.deleteFromMediaStore(android.content.Context, long):boolean");
    }

    public void removeFileLocation(long xid) {
        ContentValues contentValues = new ContentValues(2);
        MusicFile.configureResetCacheEntry(contentValues);
        LogFile logFile = Log.getLogFile("com.google.android.music.pin");
        if (logFile != null) {
            logFile.d("MusicStore", String.format("removeFileLocation: %d", Long.valueOf(xid)));
        }
        DatabaseWrapper beginWriteTxn = beginWriteTxn();
        try {
            if (beginWriteTxn.update("MUSIC", contentValues, "Id=?", new String[]{Long.toString(xid)}) != 1) {
                StringBuilder sb = new StringBuilder(38);
                sb.append("Unknown Music.Id: ");
                sb.append(xid);
                Log.wtf("MusicStore", sb.toString());
            }
            endWriteTxn(beginWriteTxn, true);
        } catch (Throwable th) {
            endWriteTxn(beginWriteTxn, false);
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int resetLocalCopyForOrphanedShouldKeepOnMusic(DatabaseWrapper db) {
        ContentValues contentValues = new ContentValues(2);
        MusicFile.configureResetCacheEntry(contentValues);
        LogFile logFile = Log.getLogFile("com.google.android.music.pin");
        if (logFile != null) {
            logFile.d("MusicStore", "resetLocalCopyForOrphanedShouldKeepOnMusic()");
        }
        return db.update("MUSIC", contentValues, "LocalCopyType=200 AND Id NOT IN (SELECT DISTINCT MusicId FROM SHOULDKEEPON)", null);
    }

    public boolean deleteArtwork(String remoteUrl) {
        if (!TextUtils.isEmpty(remoteUrl)) {
            return getDatabase().delete("ARTWORK_CACHE", "RemoteLocation=?", new String[]{remoteUrl}) == 1;
        }
        String valueOf = String.valueOf(remoteUrl);
        Log.wtf("MusicStore", valueOf.length() != 0 ? "got empty remote url: ".concat(valueOf) : new String("got empty remote url: "));
        return false;
    }

    public long getTotalCachedArtSizeBytes() {
        ColumnIndexableCursor rawQuery = getDatabase().rawQuery("SELECT SUM(FileSize) FROM ARTWORK_CACHE", null);
        if (rawQuery != null) {
            try {
                if (rawQuery.moveToNext()) {
                    return rawQuery.getLong(0);
                }
            } finally {
                IOUtils.safeClose(rawQuery);
            }
        }
        IOUtils.safeClose(rawQuery);
        return 0L;
    }

    public ArtFileInfo getArtFileInfo(String remoteUrl) {
        ColumnIndexableCursor columnIndexableCursor;
        int i;
        int i2;
        UUID uUIDFromString;
        String str = null;
        if (TextUtils.isEmpty(remoteUrl)) {
            return null;
        }
        DatabaseWrapper beginWriteTxn = beginWriteTxn();
        boolean r10 = false;
        try {
            columnIndexableCursor = beginWriteTxn.query("ARTWORK_CACHE", new String[]{"LocalLocation", "LocalLocationStorageType", "BucketedSize", "VolumeUUID"}, "RemoteLocation=?", new String[]{remoteUrl}, (String) null, (String) null, (String) null);
            if (columnIndexableCursor != null) {
                try {
                    if (columnIndexableCursor.moveToFirst()) {
                        str = columnIndexableCursor.getString(0);
                        i = columnIndexableCursor.getInt(1);
                        i2 = columnIndexableCursor.getInt(2);
                        uUIDFromString = MusicUtils.getUUIDFromString(columnIndexableCursor.getString(3));
                        ContentValues contentValues = new ContentValues(1);
                        long currentTimeMillis = System.currentTimeMillis();
                        contentValues.put("Timestamp", Long.valueOf(currentTimeMillis));
                        int update = beginWriteTxn.update("ARTWORK_CACHE", contentValues, "RemoteLocation=?", new String[]{remoteUrl});
                        r10 = update == 1;
                        if (!r10) {
                            StringBuilder sb = new StringBuilder(88);
                            sb.append("getArtFileInfo failed to update timestamp. Count: ");
                            sb.append(update);
                            sb.append(" time: ");
                            sb.append(currentTimeMillis);
                            Log.e("MusicStore", sb.toString());
                        }
                        IOUtils.safeClose(columnIndexableCursor);
                        endWriteTxn(beginWriteTxn, r10);
                        return new ArtFileInfo(str, i, i2, uUIDFromString);
                    }
                } catch (Throwable th) {
                    th = th;
                    IOUtils.safeClose(columnIndexableCursor);
                    endWriteTxn(beginWriteTxn, r10);
                    throw th;
                }
            }
            i2 = -1;
            uUIDFromString = null;
            i = 0;
            IOUtils.safeClose(columnIndexableCursor);
            endWriteTxn(beginWriteTxn, r10);
            return new ArtFileInfo(str, i, i2, uUIDFromString);
        } catch (Throwable th) {
            columnIndexableCursor = null;
        }
        throw new AssertionError("Unreachable");
    }

    public RemoteTrackId getServerTrackId(long musicId) throws FileNotFoundException {
        DatabaseWrapper beginRead = beginRead();
        try {
            ColumnIndexableCursor query = beginRead.query("MUSIC", new String[]{"SourceId", "SourceType"}, "(SongId = (SELECT SongId     FROM MUSIC     WHERE MUSIC.Id = ?)) AND (MUSIC.SourceAccount != 0)", new String[]{Long.toString(musicId)}, (String) null, (String) null, (String) null);
            if (query == null || !query.moveToFirst()) {
                StringBuilder sb = new StringBuilder(60);
                sb.append("Could not find source id  for music id: ");
                sb.append(musicId);
                throw new FileNotFoundException(sb.toString());
            }
            int i = query.getInt(1);
            RemoteTrackId createTrackId = RemoteTrackId.createTrackId(query.getString(0), i);
            if (createTrackId == null) {
                throw new FileNotFoundException(String.format("Could not create server track id for musicId=%s sourceType=%s", Long.valueOf(musicId), Integer.valueOf(i)));
            }
            IOUtils.safeClose(query);
            endRead(beginRead);
            return createTrackId;
        } catch (Throwable th) {
            IOUtils.safeClose(null);
            endRead(beginRead);
            throw th;
        }
    }

    public List<RemoteTrackId> getServerTrackIds(List<ContentIdentifier> ids) {
        ArrayList arrayList = new ArrayList();
        if (ids == null || ids.size() == 0) {
            return arrayList;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(ids.get(0).getId());
        for (int i = 1; i < ids.size(); i++) {
            sb.append(",");
            sb.append(ids.get(i).getId());
        }
        DatabaseWrapper beginRead = beginRead();
        ColumnIndexableCursor columnIndexableCursor = null;
        try {
            String sb2 = sb.toString();
            StringBuilder sb3 = new StringBuilder(String.valueOf(sb2).length() + 98);
            sb3.append("(SongId IN (SELECT SongId     FROM MUSIC     WHERE MUSIC.Id IN (");
            sb3.append(sb2);
            sb3.append("))) AND (");
            sb3.append("MUSIC.SourceAccount");
            sb3.append(" != 0)");
            columnIndexableCursor = beginRead.query("MUSIC", new String[]{"SourceId", "SourceType"}, sb3.toString(), (String[]) null, (String) null, (String) null, (String) null);
            while (columnIndexableCursor != null) {
                if (!columnIndexableCursor.moveToNext()) {
                    break;
                }
                int i2 = columnIndexableCursor.getInt(1);
                RemoteTrackId createTrackId = RemoteTrackId.createTrackId(columnIndexableCursor.getString(0), i2);
                if (createTrackId == null) {
                    Log.w("MusicStore", String.format("Could not create server track id for musicId=%s sourceType=%s", columnIndexableCursor.getString(0), Integer.valueOf(i2)));
                } else {
                    arrayList.add(createTrackId);
                }
            }
            return arrayList;
        } finally {
            IOUtils.safeClose(columnIndexableCursor);
            endRead(beginRead);
        }
    }

    public void getRemoteDuplicateTracks(long songId, long musicId, long timestamp, ArrayList<RemoteTrackId> trackIds) {
        DatabaseWrapper beginRead = beginRead();
        ColumnIndexableCursor columnIndexableCursor = null;
        try {
            columnIndexableCursor = beginRead.query("MUSIC", new String[]{"SourceId", "SourceType"}, "SongId=? AND RatingTimestampMicrosec=? AND MUSIC.Id !=? AND (MUSIC.SourceAccount != 0)", new String[]{Long.toString(songId), Long.toString(timestamp), Long.toString(musicId)}, (String) null, (String) null, (String) null);
            if (columnIndexableCursor != null) {
                while (columnIndexableCursor.moveToNext()) {
                    RemoteTrackId createTrackId = RemoteTrackId.createTrackId(columnIndexableCursor.getString(0), columnIndexableCursor.getInt(1));
                    if (createTrackId != null) {
                        trackIds.add(createTrackId);
                    }
                }
            }
        } finally {
            IOUtils.safeClose(columnIndexableCursor);
            endRead(beginRead);
        }
    }

    public String getRadioRemoteId(long radioId) throws FileNotFoundException {
        DatabaseWrapper beginRead = beginRead();
        try {
            return getRadioRemoteId(beginRead, radioId);
        } finally {
            endRead(beginRead);
        }
    }

    public static String getRadioRemoteId(DatabaseWrapper db, long radioId) throws FileNotFoundException {
        try {
            ColumnIndexableCursor query = db.query("RADIO_STATIONS", new String[]{"SourceId"}, "Id =? ", new String[]{Long.toString(radioId)}, (String) null, (String) null, (String) null);
            if (query == null || !query.moveToFirst()) {
                StringBuilder sb = new StringBuilder(59);
                sb.append("Could not find source id for radio id: ");
                sb.append(radioId);
                throw new FileNotFoundException(sb.toString());
            }
            String string = query.getString(0);
            IOUtils.safeClose(query);
            return string;
        } catch (Throwable th) {
            IOUtils.safeClose(null);
            throw th;
        }
    }

    public long getRadioLocalIdBySeedAndType(String seedSourceId, int seedSourceType) {
        DatabaseWrapper beginRead = beginRead();
        ColumnIndexableCursor columnIndexableCursor = null;
        try {
            columnIndexableCursor = beginRead.query("RADIO_STATIONS", new String[]{"Id"}, "SeedSourceId =? AND SeedSourceType =? ", new String[]{seedSourceId, String.valueOf(seedSourceType)}, (String) null, (String) null, (String) null);
            if (columnIndexableCursor != null && columnIndexableCursor.moveToFirst()) {
                return columnIndexableCursor.getLong(0);
            }
            return -1L;
        } finally {
            IOUtils.safeClose(columnIndexableCursor);
            endRead(beginRead);
        }
    }

    public Pair<Long, String> getRadioIdsBySeedAndType(String seedSourceId, int seedSourceType) {
        DatabaseWrapper beginRead = beginRead();
        ColumnIndexableCursor columnIndexableCursor = null;
        try {
            ColumnIndexableCursor query = beginRead.query("RADIO_STATIONS", new String[]{"Id", "SourceId"}, "SeedSourceId =? AND SeedSourceType =? ", new String[]{seedSourceId, String.valueOf(seedSourceType)}, (String) null, (String) null, (String) null);
            if (query != null) {
                try {
                    if (query.moveToFirst()) {
                        Pair<Long, String> pair = new Pair<>(Long.valueOf(query.getLong(0)), query.getString(1));
                        IOUtils.safeClose(query);
                        endRead(beginRead);
                        return pair;
                    }
                } catch (Throwable th) {
                    th = th;
                    columnIndexableCursor = query;
                    IOUtils.safeClose(columnIndexableCursor);
                    endRead(beginRead);
                    throw th;
                }
            }
            IOUtils.safeClose(query);
            endRead(beginRead);
            return null;
        } catch (Throwable th) {
        }
        throw new AssertionError("Unreachable");
    }

    public static int computeAccountHash(Account account) {
        if (account == null) {
            return 0;
        }
        return computeAccountHash(account.name, account.type);
    }

    public static int computeAccountHash(String accountName, String accountType) {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(accountName);
        stringBuffer.append(accountType);
        String stringBuffer2 = stringBuffer.toString();
        try {
            int hashbig = (int) new BobJenkinsLookup3().hashbig(stringBuffer2.getBytes("UTF-8"));
            if (hashbig == 0) {
                Log.w("MusicStore", "Hash collision with media store value");
                return 1;
            }
            return hashbig;
        } catch (UnsupportedEncodingException e) {
            Log.wtf("MusicStore", "UTF-8 is not supported?");
            throw new RuntimeException("Failed to convert to UTF-8", e);
        }
    }

    public Cursor getRemoteArtCursorForAlbum(long albumId) {
        return executeQuery(false, "MUSIC", new String[]{"AlbumArtLocation"}, "AlbumId=? AND MUSIC.SourceAccount!=0 AND AlbumArtLocation IS NOT NULL", new String[]{Long.toString(albumId)}, null, null, null, TrackJson.MEDIA_TYPE_TRACK);
    }

    public String getArtLocationForAlbum(long albumId) {
        Cursor executeQuery = executeQuery(false, "MUSIC", new String[]{"AlbumArtLocation"}, "AlbumId=? AND AlbumArtLocation IS NOT NULL", new String[]{Long.toString(albumId)}, null, null, "LocalCopyType DESC", TrackJson.MEDIA_TYPE_TRACK);
        if (executeQuery != null) {
            try {
                if (executeQuery.moveToNext() && !executeQuery.isNull(0)) {
                    return executeQuery.getString(0);
                }
            } finally {
                IOUtils.safeClose(executeQuery);
            }
        }
        IOUtils.safeClose(executeQuery);
        return null;
    }

    public Cursor getRecentsJoinedWithArtwork(String[] cols) {
        SQLiteQueryBuilder sQLiteQueryBuilder = new SQLiteQueryBuilder();
        sQLiteQueryBuilder.setTables("RECENT LEFT JOIN MUSIC ON (RecentAlbumId=MUSIC.AlbumId)  LEFT JOIN LISTS ON (RecentListId=LISTS.Id)  LEFT JOIN ARTWORK_CACHE ON (MUSIC.AlbumArtLocation = ARTWORK_CACHE.RemoteLocation)");
        DatabaseWrapper beginRead = beginRead();
        try {
            return beginRead.query(sQLiteQueryBuilder, cols, "(LISTS.Id NOT NULL OR MUSIC.AlbumId NOT NULL) AND NOT RecentReason IN (7,8,4,9)", (String[]) null, "RecentId", (String) null, "ItemDate DESC");
        } finally {
            endRead(beginRead);
        }
    }

    public static Pair<Long, String> canonicalizeAndGenerateId(TagNormalizer normalizer, String originalValue) {
        long j;
        String str;
        if (originalValue == null) {
            j = 0;
            str = null;
        } else {
            str = normalizer.normalize(originalValue);
            if (TextUtils.isEmpty(str)) {
                str = originalValue;
            }
            j = generateId(str);
        }
        return new Pair<>(Long.valueOf(j), str);
    }

    public static MatrixCursor createShuffledCursor(Cursor c, int startingPosition, int howMany) {
        int count = c.getCount() - startingPosition;
        Object[] objArr = new Object[1];
        MatrixCursor matrixCursor = new MatrixCursor(new String[]{c.getColumnName(0)}, howMany);
        StrictShuffler strictShuffler = new StrictShuffler(howMany);
        strictShuffler.setHistorySize(howMany + 1);
        for (int i = 0; i < howMany; i++) {
            int nextInt = strictShuffler.nextInt(count) + startingPosition;
            if (c.moveToPosition(nextInt)) {
                objArr[0] = Long.valueOf(c.getLong(0));
                matrixCursor.addRow(objArr);
            } else {
                StringBuilder sb = new StringBuilder(37);
                sb.append("Failed to set position at ");
                sb.append(nextInt);
                Log.e("MusicStore", sb.toString());
            }
        }
        matrixCursor.moveToPosition(-1);
        return matrixCursor;
    }

    private static void caqDeleteOrphanedContainers(DatabaseWrapper db, boolean isInCloudQueueMode) {
        String queueTableName = getQueueTableName(isInCloudQueueMode);
        StringBuilder sb = new StringBuilder(String.valueOf(queueTableName).length() + 50);
        sb.append("Id NOT IN (SELECT DISTINCT QueueContainerId FROM ");
        sb.append(queueTableName);
        sb.append(")");
        db.delete(getQueueContainerTableName(isInCloudQueueMode), sb.toString(), null);
    }

    public int caqAppendPlayQueueToPlaylist(long playlistId, boolean isInCloudQueueMode, int dupeAction) {
        DatabaseWrapper databaseWrapper;
        PlayQueue localPlayQueue;
        Cursor queueCursor = null;
        boolean z;
        Store store = this;
        DatabaseWrapper beginWriteTxn = beginWriteTxn();
        try {
            String[] strArr = {"audio_id", "localCopyType", "sourceAccount", "sourceId"};
            if (isInCloudQueueMode) {
                localPlayQueue = CloudQueuePlayQueue.getInstance(getContext(), store);
            } else {
                localPlayQueue = LocalPlayQueue.getInstance(getContext(), store);
            }
            queueCursor = localPlayQueue.getQueueCursor(strArr, 0, null, null, null, null, false);
            store.preparePlaylistForModification(beginWriteTxn, playlistId);
        } catch (Throwable th) {
            th = th;
            databaseWrapper = beginWriteTxn;
        }
        try {
            int appendItems = store.mPlayListDatabaseRepository.appendItems(beginWriteTxn, playlistId, queueCursor, Integer.MAX_VALUE, true, null, false, false, true, 0L, dupeAction);
            if (appendItems == Integer.MAX_VALUE) {
                z = false;
            } else {
                z = true;
            }
            endWriteTxn(beginWriteTxn, z);
            if (z) {
                RecentItemsManager.addModifiedPlaylist(getContext(), playlistId);
            }
            return appendItems;
        } catch (Throwable th) {
            databaseWrapper = beginWriteTxn;
            store = this;
            store.endWriteTxn(databaseWrapper, false);
            throw th;
        }
    }

    public boolean isAlbumArtistDerived(long albumLocalId) {
        if (albumLocalId < 0) {
            throw new IllegalArgumentException("negative album local id given");
        }
        DatabaseWrapper beginRead = beginRead();
        try {
            ColumnIndexableCursor query = beginRead.query("MUSIC", new String[]{"AlbumArtistOrigin"}, "AlbumId=?", new String[]{String.valueOf(albumLocalId)}, (String) null, (String) null, (String) null, TrackJson.MEDIA_TYPE_TRACK);
            if (query != null && query.moveToFirst()) {
                boolean z = Integer.parseInt(query.getString(0)) == 1;
                endRead(beginRead);
                IOUtils.safeClose(query);
                return z;
            }
            StringBuilder sb = new StringBuilder(63);
            sb.append("No album artist origin found for album id: ");
            sb.append(albumLocalId);
            Log.wtf("MusicStore", sb.toString());
            endRead(beginRead);
            IOUtils.safeClose(query);
            return false;
        } catch (Throwable th) {
            endRead(beginRead);
            IOUtils.safeClose(null);
            throw th;
        }
    }

    public String getSuggestedRadioSeedId(long listLocalId) {
        if (listLocalId < 0) {
            throw new IllegalArgumentException("negative list id given");
        }
        DatabaseWrapper beginRead = beginRead();
        ColumnIndexableCursor columnIndexableCursor = null;
        try {
            ColumnIndexableCursor query = beginRead.query("SUGGESTED_SEEDS", new String[]{"SeedTrackSourceId"}, "SUGGESTED_SEEDS.SeedListId=?", new String[]{String.valueOf(listLocalId)}, (String) null, (String) null, (String) null);
            if (query != null) {
                try {
                    if (query.moveToFirst()) {
                        String string = query.getString(0);
                        endRead(beginRead);
                        IOUtils.safeClose(query);
                        return string;
                    }
                } catch (Throwable th) {
                    th = th;
                    columnIndexableCursor = query;
                    endRead(beginRead);
                    IOUtils.safeClose(columnIndexableCursor);
                    throw th;
                }
            }
            endRead(beginRead);
            IOUtils.safeClose(query);
            return null;
        } catch (Throwable th) {
        }
        throw new AssertionError("Unreachable");
    }

    public static String getAlbumMetajamId(DatabaseWrapper db, long albumId) {
        Throwable th;
        ColumnIndexableCursor columnIndexableCursor;
        String[] strArr = {"max(StoreAlbumId)"};
        String[] strArr2 = {Long.toString(albumId)};
        String str = null;
        try {
            columnIndexableCursor = db.query("MUSIC", strArr, "AlbumId=?", strArr2, (String) null, (String) null, (String) null);
            if (columnIndexableCursor != null) {
                try {
                    if (columnIndexableCursor.moveToFirst() && !columnIndexableCursor.isNull(0)) {
                        str = columnIndexableCursor.getString(0);
                    }
                } catch (Throwable th2) {
                    th = th2;
                    IOUtils.safeClose(columnIndexableCursor);
                    throw th;
                }
            }
            IOUtils.safeClose(columnIndexableCursor);
            return str;
        } catch (Throwable th3) {
            th = th3;
            columnIndexableCursor = null;
        }
        throw new AssertionError("Unreachable");
    }

    /* loaded from: classes2.dex */
    private class DatabaseHelper extends SQLiteOpenHelper implements BaseStore.DbHelper {
        private String mDBPath;
        private boolean mFullResync;
        private int mPartialResyncFlags;
        private boolean mResetDerivedAudioData;
        private boolean mResetMediaStoreImport;
        private boolean mResetRemoteContent;

        private DatabaseHelper(Context context) {
            super(context, "music.db", (SQLiteDatabase.CursorFactory) null, 146);
            this.mResetMediaStoreImport = false;
            this.mResetRemoteContent = false;
            this.mResetDerivedAudioData = false;
            this.mFullResync = false;
            this.mPartialResyncFlags = 0;
            this.mDBPath = null;
        }

        @Override // com.google.android.music.store.BaseStore.DbHelper
        public String getDBPath() {
            return this.mDBPath;
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onOpen(SQLiteDatabase db) {
            MusicUtils.assertNotMainThreadIfDev();
            Store.this.configureDatabaseConnection(db);
            db.execSQL("CREATE TEMP VIEW USER_MUSIC AS SELECT * FROM MUSIC WHERE Domain=0");
            if (Store.LOGV) {
                Log.d("MusicStore", "Database opened");
            }
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onCreate(SQLiteDatabase db) {
            if (Store.LOGV) {
                Log.d("MusicStore", "Database created");
            }
            Store.this.getDatabaseWrapper(db);
            this.mDBPath = db.getPath();
            Store.this.mSyncHelper.createDatabase(db);
            onUpgrade(db, -1, 146);
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onDowngrade(SQLiteDatabase db, int oldVersion, int newVersion) {
            Store.this.mMediaStoreImporter.invalidateMediaStoreImport(Store.this.getContext());
            throw new DowngradeException(db.getPath());
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onUpgrade(SQLiteDatabase rawDb, int oldVersion, int newVersion) {
            DatabaseWrapper databaseWrapper = Store.this.getDatabaseWrapper(rawDb);
            this.mDBPath = databaseWrapper.getPath();
            long uptimeMillis = SystemClock.uptimeMillis();
            try {
                MusicUtils.assertNotMainThreadIfDev();
                int i = 25;
                if (oldVersion < 25) {
                    this.mResetMediaStoreImport = true;
                    databaseWrapper.execSQL("DROP TABLE IF EXISTS XFILESMUSIC");
                    databaseWrapper.execSQL("DROP TABLE IF EXISTS XFILES");
                    databaseWrapper.execSQL("DROP INDEX IF EXISTS XFILESMUSIC_SONGID_INDEX");
                    databaseWrapper.execSQL("DROP INDEX IF EXISTS XFILESMUSIC_ALBUMID_INDEX");
                    databaseWrapper.execSQL("DROP INDEX IF EXISTS XFILESMUSIC_ALBUMARTISTID_INDEX");
                    databaseWrapper.execSQL("DROP INDEX IF EXISTS XFILESMUSIC_GENREID_INDEX");
                    databaseWrapper.execSQL("DROP TABLE IF EXISTS LIBRARIES");
                    databaseWrapper.execSQL("DROP TABLE IF EXISTS MUSIC");
                    databaseWrapper.execSQL("CREATE TABLE MUSIC(Id INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, SourceAccount INTEGER NOT NULL, SourceId TEXT NOT NULL, SourcePath TEXT, Size INTEGER NOT NULL, FileType INTEGER NOT NULL, FileDate INTEGER NOT NULL, LocalCopyPath TEXT, LocalCopyType INTEGER NOT NULL, PlayCount INTEGER NOT NULL DEFAULT 0, LastPlayDate INTEGER NOT NULL DEFAULT 0, Title TEXT NOT NULL, Album TEXT, Artist TEXT, AlbumArtist TEXT, AlbumArtistOrigin INTEGER, Composer TEXT , Genre TEXT, Year INTEGER, Duration INTEGER, TrackCount INTEGER, TrackNumber INTEGER, DiscCount INTEGER, DiscNumber INTEGER, Compilation INTEGER, BitRate INTEGER, AlbumArtLocation TEXT, SongId INTEGER NOT NULL, AlbumId INTEGER NOT NULL DEFAULT 0, AlbumArtistId INTEGER NOT NULL DEFAULT 0, GenreId INTEGER NOT NULL DEFAULT 0, CanonicalName TEXT NOT NULL, CanonicalAlbum TEXT, CanonicalAlbumArtist TEXT, CanonicalGenre TEXT, _sync_dirty INTEGER NOT NULL DEFAULT 0, _sync_version TEXT, UNIQUE( SourceAccount,SourceId) ON CONFLICT REPLACE);");
                    databaseWrapper.execSQL("create index MUSIC_SONGID_INDEX on MUSIC(SongId)");
                    databaseWrapper.execSQL("create index MUSIC_ALBUMID_INDEX on MUSIC(AlbumId)");
                    databaseWrapper.execSQL("create index MUSIC_ALBUMARTISTID_INDEX on MUSIC(AlbumArtistId)");
                    databaseWrapper.execSQL("create index MUSIC_GENREID_INDEX on MUSIC(GenreId)");
                    databaseWrapper.execSQL("create index MUSIC_CANONICAL_NAME_INDEX on MUSIC(CanonicalName)");
                    databaseWrapper.execSQL("create index MUSIC_CANONICAL_ALBUM_CANONICAL_NAME_INDEX on MUSIC(CanonicalAlbum, CanonicalName)");
                    databaseWrapper.execSQL("create index MUSIC_CANONICAL_ARTIST_CANONICAL_NAME_INDEX on MUSIC(CanonicalAlbumArtist, CanonicalName)");
                    databaseWrapper.execSQL("DROP TABLE IF EXISTS LISTS");
                    databaseWrapper.execSQL("CREATE TABLE LISTS(Id INTEGER PRIMARY KEY AUTOINCREMENT, Name TEXT NOT NULL, SourceAccount INTEGER, SourceId TEXT, _sync_version TEXT, _sync_dirty INTEGER NOT NULL DEFAULT 0, MediaStoreId INTEGER);");
                    databaseWrapper.execSQL("DROP TABLE IF EXISTS LIST_TOMBSTONES");
                    databaseWrapper.execSQL("CREATE TABLE LIST_TOMBSTONES(Id INTEGER PRIMARY KEY AUTOINCREMENT, SourceAccount INTEGER, SourceId TEXT, _sync_version TEXT);");
                    databaseWrapper.execSQL("DROP TABLE IF EXISTS LISTITEMS");
                    databaseWrapper.execSQL("CREATE TABLE LISTITEMS(Id INTEGER PRIMARY KEY AUTOINCREMENT, ListId INTEGER NOT NULL REFERENCES LISTS, MusicSourceAccount INTEGER NOT NULL, MusicSourceId TEXT NOT NULL, ClientPosition INTEGER NOT NULL, ServerPosition INTEGER NOT NULL DEFAULT 0, SourceAccount INTEGER, SourceId TEXT, _sync_version TEXT, _sync_dirty INTEGER NOT NULL DEFAULT 0);");
                    databaseWrapper.execSQL("CREATE INDEX LISTITEMS_ORDER_INDEX ON LISTITEMS (ListId, ServerPosition, ClientPosition);");
                    databaseWrapper.execSQL("DROP TABLE IF EXISTS LISTITEM_TOMBSTONES");
                    databaseWrapper.execSQL("CREATE TABLE LISTITEM_TOMBSTONES(Id INTEGER PRIMARY KEY AUTOINCREMENT, SourceAccount INTEGER, SourceId TEXT, _sync_version TEXT);");
                    databaseWrapper.execSQL("DROP TABLE IF EXISTS KEEPON");
                    databaseWrapper.execSQL("CREATE TABLE KEEPON(KeepOnId INTEGER PRIMARY KEY AUTOINCREMENT, ListId INTEGER UNIQUE, AlbumId INTEGER UNIQUE, ArtistId INTEGER UNIQUE, DateAdded INTEGER );");
                    databaseWrapper.execSQL("DROP TABLE IF EXISTS ARTWORK");
                    databaseWrapper.execSQL("CREATE TABLE ARTWORK(AlbumId INTEGER PRIMARY KEY,LocalLocation STRING)");
                    databaseWrapper.execSQL("DROP TABLE IF EXISTS SHOULDKEEPON");
                    databaseWrapper.execSQL("CREATE TABLE SHOULDKEEPON(\nMusicId INTEGER,\nKeepOnId INTEGER,\nFOREIGN KEY (KeepOnId) REFERENCES KEEPON (KeepOnId) ON DELETE CASCADE,\nFOREIGN KEY (MusicId) REFERENCES MUSIC (Id) ON DELETE CASCADE,\nUNIQUE (MusicId, KeepOnId) ON CONFLICT IGNORE)");
                    databaseWrapper.execSQL("CREATE INDEX SHOULDKEEPON_MusicId ON SHOULDKEEPON (MusicId);");
                    databaseWrapper.execSQL("DROP TABLE IF EXISTS RECENT");
                    databaseWrapper.execSQL("CREATE TABLE RECENT(RecentId INTEGER PRIMARY KEY AUTOINCREMENT, ItemDate INTEGER, RecentListId INTEGER UNIQUE ON CONFLICT REPLACE, RecentAlbumId INTEGER UNIQUE ON CONFLICT REPLACE);");
                    databaseWrapper.execSQL("DROP TABLE IF EXISTS _sync_state");
                    Store.this.mSyncHelper.createDatabase(rawDb);
                } else {
                    i = oldVersion;
                }
                if (i < 26) {
                    upgradeFrom25(databaseWrapper);
                    i = 26;
                }
                if (i < 27) {
                    upgradeFrom26(databaseWrapper);
                    i = 27;
                }
                if (i < 28) {
                    upgradeFrom27(databaseWrapper);
                    i = 28;
                }
                if (i < 29) {
                    upgradeFrom28(databaseWrapper);
                    i = 29;
                }
                if (i < 30) {
                    upgradeFrom29(databaseWrapper);
                    i = 30;
                }
                if (i < 31) {
                    upgradeFrom30(databaseWrapper);
                    i = 31;
                }
                if (i < 32) {
                    upgradeFrom31(databaseWrapper);
                    i = 32;
                }
                if (i < 33) {
                    upgradeFrom32(databaseWrapper);
                    i = 33;
                }
                if (i < 34) {
                    upgradeFrom33(databaseWrapper);
                    i = 34;
                }
                if (i < 35) {
                    upgradeFrom34(databaseWrapper);
                    i = 35;
                }
                if (i < 36) {
                    upgradeFrom35(databaseWrapper);
                    i = 36;
                }
                if (i < 37) {
                    upgradeFrom36(databaseWrapper);
                    i = 37;
                }
                if (i < 38) {
                    upgradeFrom37(databaseWrapper);
                    i = 38;
                }
                if (i < 39) {
                    upgradeFrom38(databaseWrapper);
                    i = 39;
                }
                if (i < 40) {
                    upgradeFrom39(databaseWrapper);
                    i = 40;
                }
                if (i < 41) {
                    upgradeFrom40(databaseWrapper);
                    i = 41;
                }
                if (i < 42) {
                    upgradeFrom41(databaseWrapper);
                    i = 42;
                }
                if (i < 43) {
                    upgradeFrom42(databaseWrapper);
                    i = 43;
                }
                if (i < 44) {
                    upgradeFrom43(databaseWrapper);
                    i = 44;
                }
                if (i < 45) {
                    upgradeFrom44(databaseWrapper);
                    i = 45;
                }
                if (i < 46) {
                    upgradeFrom45(databaseWrapper);
                    i = 46;
                }
                if (i < 47) {
                    upgradeFrom46(databaseWrapper);
                    i = 47;
                }
                if (i < 48) {
                    upgradeFrom47(databaseWrapper);
                    i = 48;
                }
                if (i < 49) {
                    upgradeFrom48(databaseWrapper);
                    i = 49;
                }
                if (i < 50) {
                    upgradeFrom49(databaseWrapper, oldVersion);
                    i = 50;
                }
                if (i < 51) {
                    upgradeFrom50(databaseWrapper);
                    i = 51;
                }
                if (i < 52) {
                    upgradeFrom51(databaseWrapper);
                    i = 52;
                }
                if (i < 53) {
                    upgradeFrom52(databaseWrapper);
                    i = 53;
                }
                if (i < 54) {
                    upgradeFrom53(databaseWrapper);
                    i = 54;
                }
                if (i < 55) {
                    upgradeFrom54(databaseWrapper);
                    i = 55;
                }
                if (i < 56) {
                    upgradeFrom55(databaseWrapper);
                    i = 56;
                }
                if (i < 57) {
                    upgradeFrom56(databaseWrapper);
                    i = 57;
                }
                if (i < 58) {
                    upgradeFrom57(databaseWrapper);
                    i = 58;
                }
                if (i < 59) {
                    upgradeFrom58(databaseWrapper);
                    i = 59;
                }
                if (i < 60) {
                    upgradeFrom59(databaseWrapper);
                    i = 60;
                }
                if (i < 61) {
                    upgradeFrom60(databaseWrapper);
                    i = 61;
                }
                if (i < 62) {
                    upgradeFrom61(databaseWrapper);
                    i = 62;
                }
                if (i < 63) {
                    upgradeFrom62(databaseWrapper);
                    i = 63;
                }
                if (i < 64) {
                    upgradeFrom63(databaseWrapper);
                    i = 64;
                }
                if (i < 65) {
                    upgradeFrom64(databaseWrapper);
                    i = 65;
                }
                if (i < 66) {
                    upgradeFrom65(databaseWrapper);
                    i = 66;
                }
                if (i < 67) {
                    upgradeFrom66();
                    i = 67;
                }
                if (i < 68) {
                    upgradeFrom67(databaseWrapper);
                    i = 68;
                }
                if (i < 69) {
                    upgradeFrom68(databaseWrapper);
                    i = 69;
                }
                if (i < 70) {
                    upgradeFrom69(databaseWrapper);
                    i = 70;
                }
                if (i < 71) {
                    upgradeFrom70(databaseWrapper);
                    i = 71;
                }
                if (i < 72) {
                    upgradeFrom71(databaseWrapper);
                    i = 72;
                }
                if (i < 73) {
                    upgradeFrom72(databaseWrapper);
                    i = 73;
                }
                if (i < 74) {
                    upgradeFrom73(databaseWrapper, oldVersion);
                    i = 74;
                }
                if (i < 75) {
                    upgradeFrom74(databaseWrapper);
                    i = 75;
                }
                if (i < 76) {
                    upgradeFrom75(databaseWrapper);
                    i = 76;
                }
                if (i < 77) {
                    upgradeFrom76(databaseWrapper);
                    i = 77;
                }
                if (i < 78) {
                    upgradeFrom77(databaseWrapper);
                    i = 78;
                }
                if (i < 79) {
                    upgradeFrom78(databaseWrapper);
                    i = 79;
                }
                if (i < 80) {
                    upgradeFrom79(databaseWrapper);
                    i = 80;
                }
                if (i < 81) {
                    upgradeFrom80(databaseWrapper);
                    i = 81;
                }
                if (i < 82) {
                    upgradeFrom81(databaseWrapper);
                    i = 82;
                }
                if (i < 83) {
                    upgradeFrom82(databaseWrapper);
                    i = 83;
                }
                if (i < 84) {
                    upgradeFrom83(databaseWrapper);
                    i = 84;
                }
                if (i < 85) {
                    upgradeFrom84(databaseWrapper);
                    i = 85;
                }
                if (i < 86) {
                    upgradeFrom85(databaseWrapper);
                    i = 86;
                }
                if (i < 87) {
                    upgradeFrom86(databaseWrapper);
                    i = 87;
                }
                if (i < 88) {
                    upgradeFrom87(databaseWrapper);
                    i = 88;
                }
                if (i < 89) {
                    upgradeFrom88(databaseWrapper);
                    i = 89;
                }
                if (i < 90) {
                    upgradeFrom89(databaseWrapper);
                    i = 90;
                }
                if (i < 91) {
                    upgradeFrom90(databaseWrapper);
                    i = 91;
                }
                if (i < 92) {
                    upgradeFrom91(databaseWrapper);
                    i = 92;
                }
                if (i < 93) {
                    upgradeFrom92(databaseWrapper);
                    i = 93;
                }
                if (i < 94) {
                    upgradeFrom93(databaseWrapper);
                    i = 94;
                }
                if (i < 95) {
                    upgradeFrom94(databaseWrapper);
                    i = 95;
                }
                if (i < 96) {
                    upgradeFrom95(databaseWrapper);
                    i = 96;
                }
                if (i < 97) {
                    upgradeFrom96(databaseWrapper);
                    i = 97;
                }
                if (i < 98) {
                    upgradeFrom97(databaseWrapper);
                    i = 98;
                }
                if (i < 99) {
                    upgradeFrom98(databaseWrapper);
                    i = 99;
                }
                if (i < 100) {
                    upgradeFrom99(databaseWrapper);
                    i = 100;
                }
                if (i < 101) {
                    upgradeFrom100(databaseWrapper);
                    i = 101;
                }
                if (i < 102) {
                    upgradeFrom101(databaseWrapper);
                    i = 102;
                }
                if (i < 103) {
                    upgradeFrom102(databaseWrapper);
                    i = 103;
                }
                if (i < 104) {
                    upgradeFrom103(databaseWrapper);
                    i = 104;
                }
                if (i < 105) {
                    upgradeFrom104(databaseWrapper);
                    i = 105;
                }
                if (i < 106) {
                    upgradeFrom105(databaseWrapper);
                    i = 106;
                }
                if (i < 107) {
                    upgradeFrom106();
                    i = 107;
                }
                if (i < 108) {
                    upgradeFrom107(databaseWrapper);
                    i = 108;
                }
                if (i < 109) {
                    upgradeFrom108(databaseWrapper);
                    i = 109;
                }
                if (i < 110) {
                    upgradeFrom109(databaseWrapper);
                    i = 110;
                }
                if (i < 111) {
                    upgradeFrom110(databaseWrapper);
                    i = 111;
                }
                if (i < 112) {
                    upgradeFrom111(databaseWrapper);
                    i = 112;
                }
                if (i < 113) {
                    upgradeFrom112(databaseWrapper);
                    i = 113;
                }
                if (i < 115) {
                    upgradeFrom114(databaseWrapper);
                    i = 115;
                }
                if (i < 116) {
                    upgradeFrom115(databaseWrapper);
                    i = 116;
                }
                if (i < 117) {
                    upgradeFrom116(databaseWrapper);
                    i = 117;
                }
                if (i < 118) {
                    upgradeFrom117(databaseWrapper);
                    i = 118;
                }
                if (i < 119) {
                    upgradeFrom118(databaseWrapper);
                    i = 119;
                }
                if (i < 120) {
                    upgradeFrom119();
                    i = 120;
                }
                if (i < 121) {
                    upgradeFrom120(databaseWrapper);
                    i = 121;
                }
                if (i < 122) {
                    upgradeFrom121(databaseWrapper);
                    i = 122;
                }
                if (i < 123) {
                    upgradeFrom122();
                    i = 123;
                }
                if (i < 124) {
                    upgradeFrom123(databaseWrapper);
                    i = 124;
                }
                if (i < 125) {
                    upgradeFrom124(databaseWrapper);
                    i = 125;
                }
                if (i < 126) {
                    upgradeFrom125(databaseWrapper);
                    i = 126;
                }
                if (i < 127) {
                    upgradeFrom126(databaseWrapper);
                    i = 127;
                }
                if (i < 128) {
                    upgradeFrom127(databaseWrapper);
                    i = 128;
                }
                if (i < 129) {
                    upgradeFrom128(databaseWrapper);
                    i = 129;
                }
                if (i < 130) {
                    upgradeFrom129();
                    i = 130;
                }
                if (i < 131) {
                    upgradeFrom130(databaseWrapper);
                    i = 131;
                }
                if (i < 132) {
                    upgradeFrom131(databaseWrapper);
                    i = 132;
                }
                if (i < 133) {
                    upgradeFrom132(databaseWrapper);
                    i = 133;
                }
                if (i < 134) {
                    upgradeFrom133(databaseWrapper);
                    i = 134;
                }
                if (i < 135) {
                    upgradeFrom134(databaseWrapper);
                    i = 135;
                }
                if (i < 136) {
                    upgradeFrom135(databaseWrapper);
                    i = 136;
                }
                DatabaseUpgradeHelper.runUpgrade(databaseWrapper, i, newVersion, ImmutableList.of(new MusicDatabaseUpgradeV137(), new MusicDatabaseUpgradeV138(oldVersion), new MusicDatabaseUpgradeV139(), new MusicDatabaseUpgradeV140(), new MusicDatabaseUpgradeV141(), new MusicDatabaseUpgradeV142(), new MusicDatabaseUpgradeV143(), new MusicDatabaseUpgradeV144(), new MusicDatabaseUpgradeV145(Store.this.getContext(), CacheLocationManager.getInstance(Store.this.getContext())), new MusicDatabaseUpgradeV146()));
                postImportProcessing(databaseWrapper);
            } finally {
                long uptimeMillis2 = SystemClock.uptimeMillis() - uptimeMillis;
                StringBuilder sb = new StringBuilder(60);
                sb.append("Upgrade from ");
                sb.append(oldVersion);
                sb.append(" to ");
                sb.append(146);
                sb.append(" took ");
                sb.append(uptimeMillis2);
                sb.append(" ms");
                Log.i("MusicStore", sb.toString());
            }
        }

        private void postImportProcessing(DatabaseWrapper db) {
            if (this.mResetMediaStoreImport) {
                Store.this.mMediaStoreImporter.invalidateMediaStoreImport(Store.this.getContext());
            }
            if (this.mResetRemoteContent && Store.this.deleteRemoteMusicAndPlaylists(db)) {
                ContentResolver.requestSync(null, "com.google.android.music.MusicContent", new Bundle());
            }
            if (this.mFullResync) {
                db.delete("_sync_state", null, null);
                ContentResolver.requestSync(null, "com.google.android.music.MusicContent", new Bundle());
            } else {
                int i = this.mPartialResyncFlags;
                if (i != 0) {
                    forcePartialSync(db, i);
                    ContentResolver.requestSync(null, "com.google.android.music.MusicContent", new Bundle());
                }
            }
            if (this.mResetDerivedAudioData) {
                upgradeDerivedMusicData(db);
            }
        }

        @Deprecated
        private void resetTrackSyncState(DatabaseWrapper db) {
            MusicMetadataSyncState.ClientSyncState clientSyncState;
            ColumnIndexableCursor query = db.query("_sync_state", new String[]{"_id", "data"}, (String) null, (String[]) null, (String) null, (String) null, (String) null);
            if (query != null) {
                MusicMetadataSyncState.ClientSyncState clientSyncState2 = null;
                try {
                    if (false) { throw (ProviderException) null; }
                    try {
                    } finally {
                        IOUtils.safeClose(query);
                    }
                } catch (ProviderException e) {
                    clientSyncState = null;
                }
                if (query.moveToFirst()) {
                    String string = query.getString(0);
                    try {
                        clientSyncState = MusicMetadataSyncState.ClientSyncState.parseFrom(query.getBlob(1));
                        if (clientSyncState != null) {
                            try {
                                if (false) { throw (ProviderException) null; }
                                clientSyncState2 = ClientSyncStateHelpers.newBuilder(clientSyncState).setRemoteTrackVersion(1L).setEtagTrack(null).build();
                                ContentValues contentValues = new ContentValues(1);
                                contentValues.put("data", MessageNano.toByteArray(clientSyncState2));
                                if (db.update("_sync_state", contentValues, "_id=?", new String[]{string}) != 1) {
                                    String valueOf = String.valueOf(string);
                                    throw new IllegalArgumentException(valueOf.length() != 0 ? "Can't update record in _sync_state table for ID: ".concat(valueOf) : new String("Can't update record in _sync_state table for ID: "));
                                }
                            } catch (ProviderException e2) {
                                String valueOf2 = String.valueOf(clientSyncState);
                                String valueOf3 = String.valueOf(clientSyncState2);
                                StringBuilder sb = new StringBuilder(String.valueOf(valueOf2).length() + 52 + String.valueOf(valueOf3).length());
                                sb.append("Can't update client sync state. original: ");
                                sb.append(valueOf2);
                                sb.append(" updated: ");
                                sb.append(valueOf3);
                                Log.e("MusicStore", sb.toString());
                            }
                        }
                    } catch (InvalidProtocolBufferNanoException e3) {
                        Log.e("MusicStore", "Failed to parse client sync state", e3);
                    }
                }
            }
        }

        private void upgradeDerivedMusicData(DatabaseWrapper db) {
            ColumnIndexableCursor query = db.query("MUSIC", MusicFile.FULL_PROJECTION, (String) null, (String[]) null, (String) null, (String) null, (String) null);
            SQLiteStatement sQLiteStatement = null;
            if (query != null) {
                try {
                    MusicFile musicFile = new MusicFile();
                    sQLiteStatement = MusicFile.compileFullUpdateStatement(db);
                    while (query.moveToNext()) {
                        musicFile.populateFromFullProjectionCursor(query);
                        musicFile.resetDerivedFields();
                        musicFile.updateMusicFile(sQLiteStatement, db);
                    }
                } finally {
                    IOUtils.safeClose(query);
                    IOUtils.safeClose(sQLiteStatement);
                }
            }
        }

        private void upgradeFrom25(DatabaseWrapper db) {
            db.execSQL("ALTER TABLE MUSIC ADD COLUMN LocalCopySize INTEGER DEFAULT 0");
            ColumnIndexableCursor query = db.query("MUSIC", new String[]{"Id", "LocalCopyPath"}, "LocalCopyType in (?,?) ", new String[]{Integer.toString(200), Integer.toString(100)}, (String) null, (String) null, (String) null);
            try {
                query.getCount();
                while (query.moveToNext()) {
                    File file = new File(query.getString(1));
                    ContentValues contentValues = new ContentValues();
                    if (file.exists() && file.isFile()) {
                        contentValues.put("LocalCopySize", Long.valueOf(file.length()));
                        contentValues.remove("LocalCopyType");
                    } else {
                        contentValues.put("LocalCopyType", (Integer) 0);
                        contentValues.put("LocalCopySize", (Integer) 0);
                    }
                    db.update("MUSIC", contentValues, "Id=?", new String[]{Long.toString(query.getLong(0))});
                }
            } finally {
                IOUtils.safeClose(query);
            }
        }

        private void upgradeFrom26(DatabaseWrapper db) {
            this.mResetRemoteContent = true;
            db.execSQL("DROP INDEX LISTITEMS_ORDER_INDEX");
            db.execSQL("ALTER TABLE LISTITEMS ADD COLUMN ServerOrder TEXT DEFAULT ''");
            db.execSQL("CREATE INDEX LISTITEMS_ORDER_INDEX ON LISTITEMS (ListId, ServerOrder, ClientPosition);");
        }

        private void upgradeFrom27(DatabaseWrapper db) {
            db.execSQL("ALTER TABLE LISTITEMS ADD COLUMN ClientId TEXT");
        }

        private void upgradeFrom28(DatabaseWrapper db) {
            this.mResetDerivedAudioData = true;
            db.execSQL("ALTER TABLE MUSIC ADD COLUMN TrackType INTEGER NOT NULL DEFAULT 0");
            db.execSQL("ALTER TABLE MUSIC ADD COLUMN LocalCopyBitrate INTEGER NOT NULL DEFAULT 0");
            db.execSQL("ALTER TABLE MUSIC ADD COLUMN ArtistOrigin INTEGER NOT NULL DEFAULT 0");
            db.execSQL("ALTER TABLE MUSIC ADD COLUMN ArtistId INTEGER NOT NULL DEFAULT 0");
            db.execSQL("ALTER TABLE MUSIC ADD COLUMN CanonicalArtist TEXT");
            db.execSQL("create index MUSIC_ARTISTID_INDEX on MUSIC(ArtistId)");
            db.execSQL("ALTER TABLE LISTS ADD COLUMN ListType INTEGER NOT NULL DEFAULT 0");
            db.execSQL("ALTER TABLE LISTS ADD COLUMN ListArtworkLocation TEXT ");
        }

        private void upgradeFrom29(DatabaseWrapper db) {
            db.execSQL("DROP INDEX MUSIC_CANONICAL_NAME_INDEX");
            db.execSQL("DROP INDEX MUSIC_CANONICAL_ALBUM_CANONICAL_NAME_INDEX");
            db.execSQL("DROP INDEX MUSIC_CANONICAL_ARTIST_CANONICAL_NAME_INDEX");
            db.execSQL("create index LIST_SYNC_INDEX on LISTS(SourceAccount,SourceId)");
            db.execSQL("create index LISTITEMS_SYNC_INDEX on LISTS(SourceAccount,SourceId)");
        }

        private void upgradeFrom30(DatabaseWrapper db) {
            this.mResetMediaStoreImport = true;
            db.execSQL("DROP INDEX LISTITEMS_SYNC_INDEX");
            db.execSQL("create index LISTITEMS_SYNC_INDEX on LISTITEMS(SourceAccount,SourceId)");
        }

        private void upgradeFrom31(DatabaseWrapper db) {
            db.execSQL("ALTER TABLE MUSIC ADD COLUMN Rating INTEGER NOT NULL DEFAULT 0");
        }

        private void upgradeFrom32(DatabaseWrapper db) {
            db.execSQL("CREATE TABLE RINGTONES(Id INTEGER PRIMARY KEY AUTOINCREMENT, MusicId INTEGER UNIQUE ON CONFLICT REPLACE, RequestDate INTEGER NOT NULL);");
        }

        private void upgradeFrom33(DatabaseWrapper db) {
            resetTrackSyncState(db);
        }

        private void upgradeFrom34(DatabaseWrapper db) {
            db.execSQL("CREATE INDEX MUSIC_RATING ON MUSIC (Rating)");
            db.execSQL("CREATE INDEX MUSIC_FILE_DATE ON MUSIC (FileDate)");
            db.execSQL("CREATE INDEX MUSIC_TRACK_TYPE ON MUSIC (TrackType)");
        }

        private void upgradeFrom35(DatabaseWrapper db) {
            db.execSQL("ALTER TABLE MUSIC ADD COLUMN StoreId TEXT ");
        }

        private void upgradeFrom36(DatabaseWrapper db) {
            db.execSQL("ALTER TABLE MUSIC ADD COLUMN StoreAlbumId TEXT ");
        }

        private void upgradeFrom37(DatabaseWrapper db) {
            db.execSQL("ALTER TABLE RECENT ADD COLUMN RecentReason INTEGER NOT NULL DEFAULT 0");
            db.execSQL("UPDATE RECENT SET RecentReason = CASE (SELECT TrackType FROM MUSIC WHERE AlbumId=RecentAlbumId AND FileDate=ItemDate LIMIT 1) WHEN 0 THEN 3 WHEN 2 THEN 3 WHEN 1 THEN 2 ELSE 1 END");
        }

        private void upgradeFrom38(DatabaseWrapper db) {
            db.execSQL("CREATE TABLE SUGGESTED_SEEDS(Id INTEGER PRIMARY KEY AUTOINCREMENT, SeedSourceAccount INTEGER NOT NULL, SeedTrackSourceId TEXT NOT NULL, SeedListId INTEGER, UNIQUE( SeedSourceAccount,SeedTrackSourceId) ON CONFLICT IGNORE);");
        }

        private void updatefullPathToRelativePathAndStorageType(DatabaseWrapper db, String tableName, String fullPathColumnName, String storageTypeColumnName, int internalStorageTypeValue, int externalStorageTypeValue, File internalCache) {
            String quoteStringValue = DbUtils.quoteStringValue("0123456789abcdefghijkmnopqrstuvwxyzABCDEFGHIJKMNOPQRSTUVWXYZ.-~`@#$%^&*()_+=;,<>? ");
            String escapeForLikeOperator = DbUtils.escapeForLikeOperator(internalCache.getAbsolutePath(), '!');
            StringBuilder sb = new StringBuilder(String.valueOf(tableName).length() + 139 + String.valueOf(fullPathColumnName).length() + String.valueOf(fullPathColumnName).length() + String.valueOf(fullPathColumnName).length() + String.valueOf(quoteStringValue).length() + String.valueOf(storageTypeColumnName).length() + String.valueOf(fullPathColumnName).length() + String.valueOf(escapeForLikeOperator).length() + String.valueOf(fullPathColumnName).length());
            sb.append("UPDATE ");
            sb.append(tableName);
            sb.append(" SET ");
            sb.append(fullPathColumnName);
            sb.append(" = substr(");
            sb.append(fullPathColumnName);
            sb.append(", length(rtrim(");
            sb.append(fullPathColumnName);
            sb.append(", ");
            sb.append(quoteStringValue);
            sb.append(")) + 1), ");
            sb.append(storageTypeColumnName);
            sb.append(" =  CASE  WHEN ");
            sb.append(fullPathColumnName);
            sb.append(" LIKE '");
            sb.append(escapeForLikeOperator);
            sb.append("%' ESCAPE '!'  THEN ");
            sb.append(internalStorageTypeValue);
            sb.append(" ELSE ");
            sb.append(externalStorageTypeValue);
            sb.append(" END WHERE ");
            sb.append(fullPathColumnName);
            sb.append(" NOT NULL ");
            db.execSQL(sb.toString());
        }

        private void upgradeFrom39(DatabaseWrapper db) {
            File internalMusicCacheDirectory_Old = CacheUtils.getInternalMusicCacheDirectory_Old(Store.this.getContext());
            if (internalMusicCacheDirectory_Old == null) {
                throw new RuntimeException("Failed to find the internal cache location");
            }
            db.execSQL("ALTER TABLE MUSIC ADD COLUMN LocalCopyStorageType INTEGER NOT NULL DEFAULT 0");
            updatefullPathToRelativePathAndStorageType(db, "MUSIC", "LocalCopyPath", "LocalCopyStorageType", 1, 2, internalMusicCacheDirectory_Old);
        }

        private void upgradeFrom40(DatabaseWrapper db) {
            db.execSQL("CREATE TABLE PLAYQ_GROUPS(Id INTEGER PRIMARY KEY AUTOINCREMENT, Time INTEGER NOT NULL );");
        }

        private void upgradeFrom41(DatabaseWrapper db) {
            File internalArtworkCacheDirectory_Old = CacheUtils.getInternalArtworkCacheDirectory_Old(Store.this.getContext());
            if (internalArtworkCacheDirectory_Old == null) {
                throw new RuntimeException("Failed to find the internal cache location");
            }
            db.execSQL("ALTER TABLE ARTWORK ADD COLUMN LocalLocationStorageType INTEGER NOT NULL DEFAULT 0");
            updatefullPathToRelativePathAndStorageType(db, "ARTWORK", "LocalLocation", "LocalLocationStorageType", 1, 2, internalArtworkCacheDirectory_Old);
        }

        private void upgradeFrom42(DatabaseWrapper db) {
            db.execSQL("ALTER TABLE RECENT ADD COLUMN Priority INTEGER NOT NULL DEFAULT 0");
        }

        private void upgradeFrom43(DatabaseWrapper db) {
            db.execSQL("CREATE TABLE MUSIC_TOMBSTONES(Id INTEGER PRIMARY KEY AUTOINCREMENT, SourceAccount INTEGER, SourceId TEXT, _sync_version TEXT);");
        }

        private void upgradeFrom44(DatabaseWrapper db) {
            db.execSQL("ALTER TABLE SUGGESTED_SEEDS ADD COLUMN SeedOrder INTEGER NOT NULL DEFAULT 0");
        }

        private void upgradeFrom45(DatabaseWrapper db) {
            db.execSQL("ALTER TABLE KEEPON ADD COLUMN AutoListId INTEGER ");
        }

        private void upgradeFrom46(DatabaseWrapper db) {
            db.delete("KEEPON", "ArtistId IS NOT NULL", null);
        }

        private void upgradeFrom47(DatabaseWrapper db) {
            db.execSQL("ALTER TABLE MUSIC ADD COLUMN Domain INTEGER NOT NULL DEFAULT 0");
        }

        private void upgradeFrom48(DatabaseWrapper db) {
            db.execSQL("ALTER TABLE KEEPON ADD COLUMN SongCount INTEGER NOT NULL DEFAULT 0");
            db.execSQL("ALTER TABLE KEEPON ADD COLUMN DownloadedSongCount INTEGER NOT NULL DEFAULT 0");
            Store.this.updateKeeponDownloadSongCounts_Old(db);
        }

        private void upgradeFrom49(DatabaseWrapper db, final int startVersion) {
            boolean z;
            if (startVersion < 49) {
                return;
            }
            try {
                IOUtils.safeClose(db.rawQuery("SELECT SONG_COUNT, DOWNLOADED_SONG_COUNT FROM KEEPON LIMIT 1", null));
                z = true;
            } catch (Exception e) {
                Log.w("MusicStore", "Old column names not found", e);
                z = false;
            }
            if (z) {
                Log.w("MusicStore", "Renaming KeepOn columns");
                db.execSQL("ALTER TABLE KEEPON RENAME TO temp_49Upgrade_KEEPON");
                db.execSQL("CREATE TABLE KEEPON(KeepOnId INTEGER PRIMARY KEY AUTOINCREMENT, ListId INTEGER UNIQUE, AlbumId INTEGER UNIQUE, ArtistId INTEGER UNIQUE, DateAdded INTEGER ,AutoListId INTEGER ,SongCount INTEGER NOT NULL DEFAULT 0,DownloadedSongCount INTEGER NOT NULL DEFAULT 0);");
                db.execSQL("INSERT INTO KEEPON(KeepOnId, ListId, AlbumId, ArtistId, DateAdded, AutoListId, SongCount, DownloadedSongCount) SELECT KeepOnId, ListId, AlbumId, ArtistId, DateAdded, AutoListId, SONG_COUNT, DOWNLOADED_SONG_COUNT FROM temp_49Upgrade_KEEPON");
                db.execSQL("DROP TABLE temp_49Upgrade_KEEPON");
            }
        }

        private void upgradeFrom50(DatabaseWrapper db) {
            OldMusicFile50.fixUnknownAlbumsAndArtists50(db);
            db.delete("SHOULDKEEPON", "KeepOnId IN (SELECT KeepOnId FROM KEEPON WHERE AlbumId=? OR AlbumId=? )", new String[]{"0", "431126106"});
            db.delete("KEEPON", "AlbumId=? OR AlbumId=? ", new String[]{"0", "431126106"});
            db.delete("SHOULDKEEPON", "KeepOnId NOT IN (SELECT KeepOnId FROM KEEPON)", null);
        }

        private void upgradeFrom51(DatabaseWrapper db) {
            db.execSQL("ALTER TABLE MUSIC ADD COLUMN CacheDate INTEGER NOT NULL DEFAULT 0");
            db.execSQL("UPDATE MUSIC SET CacheDate=LastPlayDate WHERE LastPlayDate!=0 AND LocalCopyType IN (100,200)");
        }

        private void upgradeFrom52(DatabaseWrapper db) {
            db.execSQL("ALTER TABLE MUSIC ADD COLUMN ArtistArtLocation TEXT");
        }

        private void upgradeFrom53(DatabaseWrapper db) {
            db.execSQL("CREATE TABLE temp_52Upgrade_LISTITEMS(Id INTEGER PRIMARY KEY AUTOINCREMENT, ClientId TEXT, MusicId INTEGER NOT NULL REFERENCES MUSIC, ListId INTEGER NOT NULL REFERENCES LISTS, ClientPosition INTEGER NOT NULL, ServerOrder TEXT DEFAULT '', PlayGroupId INTEGER NOT NULL DEFAULT 0, SourceAccount INTEGER, SourceId TEXT, _sync_version TEXT, _sync_dirty INTEGER NOT NULL DEFAULT 0);");
            StringBuilder sb = new StringBuilder(String.valueOf("LISTITEMS.MusicSourceAccount=MUSIC.SourceAccount AND LISTITEMS.MusicSourceId=MUSIC.SourceId").length() + 18);
            sb.append(" JOIN MUSIC ON (");
            sb.append("LISTITEMS.MusicSourceAccount=MUSIC.SourceAccount AND LISTITEMS.MusicSourceId=MUSIC.SourceId");
            sb.append(") ");
            String sb2 = sb.toString();
            String valueOf = String.valueOf("INSERT INTO temp_52Upgrade_LISTITEMS(Id, ClientId, MusicId,ListId, ClientPosition, ServerOrder, PlayGroupId, SourceAccount, SourceId, _sync_version, _sync_dirty) SELECT LISTITEMS.Id, LISTITEMS.ClientId, MUSIC.Id, LISTITEMS.ListId, LISTITEMS.ClientPosition, LISTITEMS.ServerOrder, LISTITEMS.ServerPosition,LISTITEMS.SourceAccount,LISTITEMS.SourceId,LISTITEMS._sync_version,LISTITEMS._sync_dirty FROM LISTITEMS");
            String valueOf2 = String.valueOf(sb2);
            db.execSQL(valueOf2.length() != 0 ? valueOf.concat(valueOf2) : new String(valueOf));
            db.execSQL("DROP TABLE LISTITEMS");
            db.execSQL("ALTER TABLE temp_52Upgrade_LISTITEMS RENAME TO LISTITEMS");
            db.execSQL("CREATE INDEX LISTITEMS_ORDER_INDEX ON LISTITEMS (ListId, ServerOrder, ClientPosition);");
            db.execSQL("CREATE INDEX LISTITEMS_SYNC_INDEX on LISTITEMS(SourceAccount,SourceId)");
            db.execSQL("ALTER TABLE MUSIC ADD COLUMN SourceType INTEGER NOT NULL DEFAULT 0");
            db.execSQL("UPDATE MUSIC SET SourceType=1 WHERE MUSIC.SourceAccount=0");
            db.execSQL("UPDATE MUSIC SET SourceType=2 WHERE MUSIC.SourceAccount!=0 AND TrackType!=4 AND TrackType!=5");
            db.execSQL("ALTER TABLE MUSIC ADD COLUMN Nid TEXT");
            db.execSQL("ALTER TABLE MUSIC ADD COLUMN ClientId TEXT");
            String generateClientId = Store.generateClientId();
            String str = MusicFile.MEDIA_STORE_SOURCE_ACCOUNT_AS_STRING;
            StringBuilder sb3 = new StringBuilder(String.valueOf(generateClientId).length() + 109 + String.valueOf(str).length());
            sb3.append("UPDATE MUSIC SET SourceType=3, Nid=SourceId, ClientId='");
            sb3.append(generateClientId);
            sb3.append("' WHERE ");
            sb3.append("SourceAccount");
            sb3.append("!=");
            sb3.append(str);
            sb3.append(" AND ");
            sb3.append("TrackType");
            sb3.append("=");
            sb3.append(4);
            sb3.append(" or ");
            sb3.append("TrackType");
            sb3.append("=");
            sb3.append(5);
            db.execSQL(sb3.toString());
        }

        private void upgradeFrom54(DatabaseWrapper db) {
            db.execSQL("CREATE TABLE RADIO_STATIONS(Id INTEGER PRIMARY KEY AUTOINCREMENT, ClientId TEXT NOT NULL, Name TEXT NOT NULL, Description TEXT, RecentTimestamp INTEGER NOT NULL DEFAULT 0, ArtworkLocation TEXT, SeedSourceId TEXT NOT NULL, SeedSourceType INTEGER NOT NULL DEFAULT 0, SourceAccount INTEGER NOT NULL, SourceId TEXT , _sync_version TEXT, _sync_dirty INTEGER NOT NULL DEFAULT 0 );");
            db.execSQL("CREATE TABLE RADIO_STATION_TOMBSTONES(Id INTEGER PRIMARY KEY AUTOINCREMENT, SourceAccount INTEGER, SourceId TEXT, _sync_version TEXT);");
        }

        private void upgradeFrom55(DatabaseWrapper db) {
            db.execSQL("ALTER TABLE RADIO_STATIONS ADD COLUMN ArtworkType INTEGER NOT NULL DEFAULT 0");
        }

        private void upgradeFrom56(DatabaseWrapper db) {
            db.execSQL("ALTER TABLE RECENT ADD COLUMN RecentRadioId INTEGER");
            db.execSQL("CREATE UNIQUE INDEX RECENT_RADIO_ID_IDX ON RECENT (RecentRadioId)");
        }

        private void upgradeFrom57(DatabaseWrapper db) {
            db.execSQL("DROP TABLE RADIO_STATIONS");
            db.execSQL("CREATE TABLE RADIO_STATIONS(Id INTEGER PRIMARY KEY AUTOINCREMENT, ClientId TEXT NOT NULL, Name TEXT NOT NULL, Description TEXT, RecentTimestamp INTEGER NOT NULL DEFAULT 0, ArtworkLocation TEXT, ArtworkType INTEGER NOT NULL DEFAULT 0, SeedSourceId TEXT NOT NULL, SeedSourceType INTEGER NOT NULL DEFAULT 0, SourceAccount INTEGER NOT NULL, SourceId TEXT , _sync_version TEXT, _sync_dirty INTEGER NOT NULL DEFAULT 0, UNIQUE( SeedSourceId,SeedSourceType) ON CONFLICT IGNORE);");
        }

        private void upgradeFrom58(DatabaseWrapper db) {
            db.execSQL("ALTER TABLE MUSIC ADD COLUMN CpData BLOB");
        }

        private void upgradeFrom59(DatabaseWrapper db) {
            db.execSQL("CREATE TABLE CONFIG(id INTEGER PRIMARY KEY AUTOINCREMENT, Name TEXT NOT NULL, Value TEXT, UNIQUE(Name) ON CONFLICT REPLACE);");
        }

        private void upgradeFrom60(DatabaseWrapper db) {
            db.execSQL("ALTER TABLE RECENT ADD COLUMN RecentNautilusAlbum TEXT");
            db.execSQL("ALTER TABLE RECENT ADD COLUMN RecentNautilusAlbumId TEXT");
            db.execSQL("ALTER TABLE RECENT ADD COLUMN RecentNautilusAlbumArt TEXT");
            db.execSQL("ALTER TABLE RECENT ADD COLUMN RecentNautilusAlbumArtist TEXT");
            db.execSQL("CREATE UNIQUE INDEX RECENT_NAUTILUS_ALBUM_ID_IDX ON RECENT (RecentNautilusAlbumId)");
        }

        private void upgradeFrom61(DatabaseWrapper db) {
            db.execSQL("DROP TABLE CONFIG");
        }

        private void upgradeFrom62(DatabaseWrapper db) {
            db.execSQL("ALTER TABLE MUSIC ADD COLUMN ArtistMetajamId TEXT");
        }

        private void upgradeFrom63(DatabaseWrapper db) {
            db.execSQL("ALTER TABLE LISTS ADD COLUMN ShareToken TEXT");
            db.execSQL("ALTER TABLE LISTS ADD COLUMN OwnerName TEXT");
            db.execSQL("ALTER TABLE LISTS ADD COLUMN Description TEXT");
        }

        private void upgradeFrom64(DatabaseWrapper db) {
            db.execSQL("DROP TABLE IF EXISTS ARTWORK_CACHE");
            db.execSQL("CREATE TABLE ARTWORK_CACHE(RemoteLocation TEXT PRIMARY KEY,Timestamp INTEGER, FileSize INTEGER, LocalLocation STRING,LocalLocationStorageType INTEGER NOT NULL DEFAULT 0)");
            db.execSQL("create index ARTWORK_CACHE_TIMESTAMP_INDEX on ARTWORK_CACHE(Timestamp)");
        }

        private void upgradeFrom65(DatabaseWrapper db) {
            db.execSQL("ALTER TABLE LISTS ADD COLUMN OwnerProfilePhotoUrl TEXT");
        }

        private void upgradeFrom66() {
            this.mFullResync = true;
        }

        private void upgradeFrom67(DatabaseWrapper db) {
        }

        private void upgradeFrom68(DatabaseWrapper db) {
            db.execSQL("DROP INDEX IF EXISTS MUSIC_TRACK_TYPE_INDEX");
            db.execSQL("CREATE INDEX MUSIC_ALBUM_METAJAM_ID_INDEX on MUSIC(StoreAlbumId)");
        }

        private void upgradeFrom69(DatabaseWrapper db) {
            ContentValues contentValues = new ContentValues(2);
            contentValues.put("TrackType", (Integer) 5);
            contentValues.put("_sync_dirty", (Integer) 1);
            db.update("MUSIC", contentValues, "Domain=0 AND TrackType=4", null);
            db.delete("RECENT", "RecentAlbumId NOT NULL AND NOT EXISTS(SELECT MUSIC.AlbumId FROM MUSIC WHERE MUSIC.AlbumId=RecentAlbumId AND Domain=0)", null);
        }

        private void upgradeFrom70(DatabaseWrapper db) {
            db.execSQL("create index MUSIC_LOCAL_COPY_TYPE_INDEX on MUSIC(LocalCopyType)");
            db.execSQL("CREATE INDEX LISTITEMS_MUSICID_INDEX on LISTITEMS(MusicId)");
        }

        private void upgradeFrom71(DatabaseWrapper db) {
            db.execSQL("DROP INDEX IF EXISTS MUSIC_TRACKS_BY_ARTIST_SORT_INDEX");
            db.execSQL("DROP INDEX IF EXISTS MUSIC_TRACKS_BY_ALBUM_SORT_INDEX");
            db.execSQL("DROP INDEX IF EXISTS MUSIC_TRACKS_BY_NAME_SORT_INDEX");
            db.execSQL("CREATE INDEX MUSIC_DOMAIN_CANONICALNAME_SONGID_INDEX ON MUSIC(Domain, CanonicalName, SongId)");
            db.execSQL("CREATE INDEX MUSIC_DOMAIN_CANONICAL_ALBUM_ARTIST_INDEX ON MUSIC(Domain, CanonicalAlbumArtist)");
            db.execSQL("ALTER TABLE MUSIC ADD COLUMN AlbumIdSourceText TEXT");
            Store.updateAlbumIdSourceText(db);
            db.execSQL("CREATE INDEX MUSIC_DOMAIN_ALBUMID_SOURCE_TEXT_INDEX ON MUSIC(Domain, AlbumIdSourceText, FileDate)");
        }

        private void upgradeFrom72(DatabaseWrapper db) {
            db.execSQL("ALTER TABLE MUSIC ADD COLUMN LocalCopyStorageVolumeId TEXT");
        }

        private void upgradeFrom73(DatabaseWrapper db, int startVersion) {
            db.execSQL("CREATE TABLE DB_PARAMS(id INTEGER PRIMARY KEY AUTOINCREMENT, DatabaseId TEXT)");
            UUID randomUUID = UUID.randomUUID();
            ContentValues contentValues = new ContentValues();
            contentValues.put("DatabaseId", randomUUID.toString());
            db.insert("DB_PARAMS", contentValues);
            Store.migrateStorageVolumeIds(Store.this.getContext(), db, startVersion);
        }

        private void upgradeFrom74(DatabaseWrapper db) {
            db.execSQL("CREATE TABLE MUSIC_RESTORE(id INTEGER PRIMARY KEY AUTOINCREMENT, MusicId INTEGER UNIQUE NOT NULL, LocalCopyPath TEXT NOT NULL, LocalCopyStorageVolumeId TEXT NOT NULL, LocalCopyType INTEGER, Timestamp INTEGER NOT NULL, UNIQUE(LocalCopyStorageVolumeId,LocalCopyPath))");
        }

        private void upgradeFrom75(DatabaseWrapper db) {
            db.execSQL("ALTER TABLE LISTS ADD COLUMN NameSort TEXT");
            ColumnIndexableCursor query = db.query("LISTS", new String[]{"Id", PublicContentProviderConstants.Account.NAME_COLUMN}, (String) null, (String[]) null, (String) null, (String) null, (String) null);
            if (query == null) {
                return;
            }
            ArrayList<Pair> arrayList = new ArrayList();
            while (query.moveToNext()) {
                try {
                    String string = query.getString(0);
                    String string2 = query.getString(1);
                    if (!TextUtils.isEmpty(string2)) {
                        arrayList.add(new Pair(string, string2.toLowerCase()));
                    }
                } catch (Throwable th) {
                    IOUtils.safeClose(query);
                    throw th;
                }
            }
            IOUtils.safeClose(query);
            ContentValues contentValues = new ContentValues();
            for (Pair pair : arrayList) {
                contentValues.clear();
                contentValues.put("NameSort", (String) pair.second);
                db.update("LISTS", contentValues, "Id=?", new String[]{(String) pair.first});
            }
        }

        private void upgradeFrom76(DatabaseWrapper db) {
            db.execSQL("CREATE TABLE QUEUE_ITEMS(Id INTEGER PRIMARY KEY AUTOINCREMENT, MusicId INTEGER NOT NULL, QueueContainerId INTEGER NOT NULL, State INTEGER NOT NULL, ItemOrder INTEGER NOT NULL, ItemUnshuffledOrder INTEGER NOT NULL );");
            db.execSQL("CREATE INDEX QUEUE_ITEMS_STATE_INDEX ON QUEUE_ITEMS(State)");
            db.execSQL("CREATE INDEX QUEUE_ITEMS_ORDER_INDEX ON QUEUE_ITEMS(ItemOrder)");
            db.execSQL("CREATE TABLE QUEUE_CONTAINERS(Id INTEGER PRIMARY KEY AUTOINCREMENT, ContainerId INTEGER NOT NULL, Type INTEGER NOT NULL, Name TEXT, ExtId TEXT, ExtData TEXT, IS_SEVERED INTEGER);");
        }

        private void upgradeFrom77(DatabaseWrapper db) {
            db.execSQL("ALTER TABLE RECENT ADD COLUMN RecentNautilusAlbumArtistId String");
        }

        private void upgradeFrom78(DatabaseWrapper db) {
            db.execSQL("ALTER TABLE KEEPON ADD COLUMN RadioStationId INTEGER");
            db.execSQL("CREATE UNIQUE INDEX KEEPON_RADIO_ID_IDX ON KEEPON (RadioStationId)");
        }

        private void upgradeFrom79(DatabaseWrapper db) {
            db.execSQL("CREATE TABLE RADIO_SONGS(Id INTEGER PRIMARY KEY AUTOINCREMENT, MusicId INTEGER NOT NULL, RadioStationId INTEGER NOT NULL, State INTEGER NOT NULL DEFAULT 0)");
            db.execSQL("CREATE INDEX RADIO_SONGS_RADIO_STATION_ID_INDEX ON RADIO_SONGS (RadioStationId)");
        }

        private void upgradeFrom80(DatabaseWrapper db) {
            Object obj = new Object();
            Account syncAccount = MusicPreferences.getMusicPreferences(Store.this.getContext(), obj).getSyncAccount();
            MusicPreferences.releaseMusicPreferences(obj);
            if (syncAccount == null) {
                return;
            }
            try {
                MusicMetadataSyncState.ClientSyncState clientSyncState = ClientSyncStateHelpers.get(db, syncAccount);
                if (clientSyncState != null) {
                    ClientSyncStateHelpers.set(db, syncAccount, ClientSyncStateHelpers.newBuilder().setRemoteTrackVersion(clientSyncState.getRemoteTrackVersion()).setRemotePlaylistVersion(clientSyncState.getRemotePlaylistVersion()).setRemotePlentryVersion(clientSyncState.getRemotePlentryVersion()).setRemoteRadioStationVersion(0L).setRemoteAccount(Store.computeAccountHash(syncAccount)).build());
                }
            } catch (ProviderException e) {
                Log.e("MusicStore", "Unable to access sync state.");
            }
        }

        private void upgradeFrom81(DatabaseWrapper db) {
            db.execSQL("CREATE INDEX QUEUE_ITEMS_UNSHUFFLED_ORDER_INDEX ON QUEUE_ITEMS(ItemUnshuffledOrder)");
        }

        private void upgradeFrom82(DatabaseWrapper db) {
            String str = Schema.Music.EMPTY_CANONICAL_SORT_KEY;
            String str2 = Schema.Music.EMPTY_CANONICAL_SORT_KEY;
            String str3 = Schema.Music.EMPTY_CANONICAL_SORT_KEY;
            String str4 = Schema.Music.EMPTY_CANONICAL_SORT_KEY;
            StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 237 + String.valueOf(str2).length() + String.valueOf(str3).length() + String.valueOf(str4).length());
            sb.append("UPDATE MUSIC SET AlbumIdSourceText=CanonicalAlbum || (CASE WHEN AlbumArtistOrigin=? AND CanonicalAlbum!='");
            sb.append(str);
            sb.append("' THEN ");
            sb.append(" '\u001f' || ");
            sb.append("'");
            sb.append(str2);
            sb.append("' ELSE ");
            sb.append(" '\u001f' || ");
            sb.append("CanonicalAlbumArtist");
            sb.append(" END) WHERE (");
            sb.append("CanonicalAlbum");
            sb.append("='");
            sb.append(str3);
            sb.append("' OR ");
            sb.append("CanonicalAlbumArtist");
            sb.append("='");
            sb.append(str4);
            sb.append("' OR ");
            sb.append("AlbumArtistOrigin");
            sb.append("=?)");
            db.execSQL(sb.toString(), new String[]{String.valueOf(1), String.valueOf(1)});
        }

        private void upgradeFrom83(DatabaseWrapper db) {
            ColumnIndexableCursor query = db.query("LISTS", new String[]{"Id"}, "ListType=?", new String[]{Integer.toString(10)}, (String) null, (String) null, (String) null);
            if (query == null) {
                return;
            }
            try {
                if (!query.moveToFirst()) {
                    return;
                }
                long j = query.getLong(0);
                IOUtils.safeClose(query);
                if (j == -1) {
                    return;
                }
                db.delete("RECENT", "RecentListId=?", new String[]{Long.toString(j)});
                query = db.query("QUEUE_CONTAINERS", new String[]{"Id"}, "Type=? AND ContainerId=?", new String[]{Integer.toString(1), Long.toString(j)}, (String) null, (String) null, (String) null);
                if (query == null) {
                    return;
                }
                ArrayList<Long> arrayList = new ArrayList();
                while (query.moveToNext()) {
                    try {
                        arrayList.add(Long.valueOf(query.getLong(0)));
                    } finally {
                    }
                }
                IOUtils.safeClose(query);
                for (Long l : arrayList) {
                    long longValue = l.longValue();
                    db.delete("QUEUE_ITEMS", "QueueContainerId=?", new String[]{Long.toString(longValue)});
                    db.delete("QUEUE_CONTAINERS", "Id=?", new String[]{Long.toString(longValue)});
                }
            } finally {
            }
        }

        private void upgradeFrom84(DatabaseWrapper db) {
            forceSyncRadioStation(db);
        }

        private void upgradeFrom85(DatabaseWrapper db) {
            ColumnIndexableCursor query = db.query("LISTS", new String[]{"Id"}, "ListType=?", new String[]{Integer.toString(10)}, (String) null, (String) null, (String) null);
            if (query != null) {
                try {
                    if (query.moveToFirst()) {
                        String[] strArr = {Long.toString(query.getLong(0))};
                        db.delete("LISTITEMS", "ListId=?", strArr);
                        db.delete("LISTS", "Id=?", strArr);
                    }
                } finally {
                    IOUtils.safeClose(query);
                }
            }
        }

        private void forceSyncRadioStation(DatabaseWrapper db) {
            Object obj = new Object();
            Account syncAccount = MusicPreferences.getMusicPreferences(Store.this.getContext(), obj).getSyncAccount();
            MusicPreferences.releaseMusicPreferences(obj);
            if (syncAccount == null) {
                return;
            }
            try {
                MusicMetadataSyncState.ClientSyncState clientSyncState = ClientSyncStateHelpers.get(db, syncAccount);
                if (clientSyncState != null) {
                    ClientSyncStateHelpers.set(db, syncAccount, ClientSyncStateHelpers.newBuilder(clientSyncState).setRemoteRadioStationVersion(0L).build());
                }
            } catch (ProviderException e) {
                Log.e("MusicStore", "Unable to access sync state.");
            }
        }

        private void forcePartialSync(DatabaseWrapper db, int partialResyncFlags) {
            Object obj = new Object();
            Account syncAccount = MusicPreferences.getMusicPreferences(Store.this.getContext(), obj).getSyncAccount();
            MusicPreferences.releaseMusicPreferences(obj);
            if (syncAccount == null) {
                return;
            }
            if ((partialResyncFlags & 32) != 0) {
                MusicPeriodicUpdater.resetLastRunTime(Store.this.getContext());
            }
            try {
                MusicMetadataSyncState.ClientSyncState clientSyncState = ClientSyncStateHelpers.get(db, syncAccount);
                if (clientSyncState != null) {
                    ClientSyncStateHelpers.Builder newBuilder = ClientSyncStateHelpers.newBuilder(clientSyncState);
                    if ((partialResyncFlags & 1) != 0) {
                        newBuilder.setRemoteTrackVersion(0L);
                    }
                    if ((partialResyncFlags & 2) != 0) {
                        newBuilder.setRemotePlaylistVersion(0L);
                    }
                    if ((partialResyncFlags & 4) != 0) {
                        newBuilder.setRemotePlentryVersion(0L);
                    }
                    if ((partialResyncFlags & 8) != 0) {
                        newBuilder.setRemoteRadioStationVersion(0L);
                    }
                    if ((partialResyncFlags & 16) != 0) {
                        newBuilder.setRemoteBlacklistItemVersion(0L);
                    }
                    ClientSyncStateHelpers.set(db, syncAccount, newBuilder.build());
                }
            } catch (ProviderException e) {
                Log.e("MusicStore", "Unable to access sync state.");
            }
        }

        private void upgradeFrom86(DatabaseWrapper db) {
            db.execSQL("CREATE TABLE MAINSTAGE_BLACKLIST(Id INTEGER PRIMARY KEY AUTOINCREMENT, ReasonType INTEGER, DismissDate INTEGER, AlbumTitle TEXT, AlbumArtist TEXT, AlbumMetajamId TEXT, AlbumLocalId TEXT, ListLocalId INTEGER, ListShareToken TEXT, RadioRemoteId TEXT, RadioSeedId TEXT, RadioSeedType INTEGER, _sync_dirty INTEGER NOT NULL DEFAULT 0, SourceAccount INTEGER NOT NULL, SourceId TEXT, _sync_version TEXT );");
        }

        private void upgradeFrom87(DatabaseWrapper db) {
            db.execSQL("CREATE TABLE EVENTS (Id INTEGER PRIMARY KEY AUTOINCREMENT, SourceAccount INTEGER NOT NULL, TrackSourceId TEXT NOT NULL, EventType INTEGER NOT NULL, EventContextSourceId TEXT, EventContextType INTEGER NOT NULL, EventTimestampMillisec INTEGER NOT NULL);");
            db.execSQL("CREATE INDEX EVENTS_TRACK_SOURCE_ID_INDEX ON EVENTS(TrackSourceId)");
            db.execSQL("CREATE INDEX EVENTS_EVENT_TIMESTAMP_MS_INDEX ON EVENTS(EventTimestampMillisec)");
        }

        private void upgradeFrom88(DatabaseWrapper db) {
            db.execSQL("ALTER TABLE MUSIC ADD COLUMN RatingTimestampMicrosec INTEGER NOT NULL DEFAULT 0");
        }

        private void upgradeFrom89(DatabaseWrapper db) {
            StringBuilder sb = new StringBuilder(String.valueOf("L1").length() + 109 + String.valueOf("L2").length() + String.valueOf("L1").length() + String.valueOf("L2").length() + String.valueOf("L1").length() + String.valueOf("L2").length());
            sb.append("(SELECT Id FROM LISTS AS ");
            sb.append("L1");
            sb.append(" WHERE EXISTS (SELECT 1 FROM ");
            sb.append("LISTS");
            sb.append(" AS ");
            sb.append("L2");
            sb.append(" WHERE (");
            sb.append("L1");
            sb.append(".");
            sb.append("Id");
            sb.append("<");
            sb.append("L2");
            sb.append(".");
            sb.append("Id");
            sb.append(" AND ");
            sb.append("L1");
            sb.append(".");
            sb.append("ShareToken");
            sb.append("=");
            sb.append("L2");
            sb.append(".");
            sb.append("ShareToken");
            sb.append(")))");
            String sb2 = sb.toString();
            String valueOf = String.valueOf("Id IN ");
            String valueOf2 = String.valueOf(sb2);
            db.delete("LISTS", valueOf2.length() != 0 ? valueOf.concat(valueOf2) : new String(valueOf), null);
            db.execSQL("CREATE UNIQUE INDEX LISTS_SHARE_TOKEN_IDX ON LISTS (ShareToken)");
        }

        private void upgradeFrom90(DatabaseWrapper db) {
            db.execSQL("ALTER TABLE MUSIC ADD COLUMN Vid TEXT");
        }

        private void upgradeFrom91(DatabaseWrapper db) {
            db.execSQL("ALTER TABLE MUSIC ADD COLUMN LocalCopyStreamFidelity INTEGER NOT NULL DEFAULT 0");
        }

        private void upgradeFrom92(DatabaseWrapper db) {
            db.execSQL("ALTER TABLE MUSIC_RESTORE ADD COLUMN LocalCopyStreamFidelity INTEGER NOT NULL DEFAULT 0");
        }

        private void upgradeFrom93(DatabaseWrapper db) {
            db.execSQL("DROP TABLE IF EXISTS RINGTONES");
        }

        private void upgradeFrom94(DatabaseWrapper db) {
            db.execSQL("ALTER TABLE KEEPON ADD COLUMN ContainerSizeBytes INTEGER DEFAULT 0");
            ColumnIndexableCursor columnIndexableCursor = null;
            try {
                columnIndexableCursor = db.query("SHOULDKEEPON  JOIN MUSIC ON (SHOULDKEEPON.MusicId = MUSIC.Id) ", new String[]{"SHOULDKEEPON.KeepOnId", "sum(MUSIC.Size)"}, (String) null, (String[]) null, "SHOULDKEEPON.KeepOnId", (String) null, (String) null, (String) null);
                if (columnIndexableCursor != null) {
                    while (columnIndexableCursor.moveToNext()) {
                        long j = columnIndexableCursor.getLong(0);
                        long j2 = columnIndexableCursor.getLong(1);
                        ContentValues contentValues = new ContentValues();
                        contentValues.put("ContainerSizeBytes", Long.valueOf(j2));
                        if (db.update("KEEPON", contentValues, "KEEPON.KeepOnId=?", new String[]{Long.toString(j)}) != 1) {
                            StringBuilder sb = new StringBuilder(68);
                            sb.append("Failed to update the download size for keeponId=");
                            sb.append(j);
                            Log.w("MusicStore", sb.toString());
                        }
                    }
                }
            } finally {
                IOUtils.safeClose(columnIndexableCursor);
            }
        }

        private void upgradeFrom95(DatabaseWrapper db) {
            db.execSQL("ALTER TABLE MUSIC ADD COLUMN VThumbnailUrl TEXT");
        }

        private void upgradeFrom96(DatabaseWrapper db) {
            ColumnIndexableCursor columnIndexableCursor = null;
            ColumnIndexableCursor columnIndexableCursor2;
            String str = null;
            ContentValues contentValues = null;
            String str2 = null;
            String str3;
            ContentValues contentValues2;
            String str4 = null;
            File file = new File(Store.this.getContext().getFilesDir(), "artwork");
            File file2 = new File(new File(Store.this.getContext().getFilesDir(), "artwork2"), "folder");
            if (!file2.exists()) {
                file2.mkdirs();
            }
            String str5 = "LocalLocation";
            int i = 1;
            String str6 = "LocalLocationStorageType";
            ColumnIndexableCursor query = db.query("ARTWORK", new String[]{"AlbumId", "LocalLocation", "LocalLocationStorageType"}, (String) null, (String[]) null, (String) null, (String) null, (String) null);
            if (query != null) {
                try {
                    if (query.getCount() > 0) {
                        ContentValues contentValues3 = new ContentValues();
                        long currentTimeMillis = System.currentTimeMillis();
                        while (query.moveToNext()) {
                            if (!query.isNull(0)) {
                                String string = query.getString(0);
                                String[] strArr = new String[i];
                                strArr[0] = "AlbumArtLocation";
                                String[] strArr2 = new String[i];
                                strArr2[0] = string;
                                ContentValues contentValues4 = contentValues3;
                                ColumnIndexableCursor columnIndexableCursor3 = query;
                                String str7 = str5;
                                try {
                                    ColumnIndexableCursor query2 = db.query(false, "MUSIC", strArr, "AlbumId=? AND MUSIC.SourceAccount!=0 AND AlbumArtLocation IS NOT NULL", strArr2, (String) null, (String) null, (String) null, TrackJson.MEDIA_TYPE_TRACK);
                                    if (query2 != null) {
                                        try {
                                            if (query2.moveToFirst()) {
                                                String string2 = query2.getString(0);
                                                try {
                                                    String string3 = columnIndexableCursor3.getString(1);
                                                    int i2 = columnIndexableCursor3.getInt(2);
                                                    File file3 = new File(file, string3);
                                                    long length = file3.exists() ? file3.length() : -1L;
                                                    long generateId = Store.generateId(string2);
                                                    StringBuilder sb = new StringBuilder(24);
                                                    sb.append(generateId);
                                                    sb.append(".jpg");
                                                    String sb2 = sb.toString();
                                                    File file4 = new File(file2, sb2);
                                                    try {
                                                        Files.move(file3, file4);
                                                        contentValues2 = contentValues4;
                                                        try {
                                                            if (false) { throw (IOException) null; }
                                                            contentValues2.put("RemoteLocation", string2);
                                                            contentValues2.put("FileSize", Long.valueOf(length));
                                                            contentValues2.put("Timestamp", Long.valueOf(currentTimeMillis));
                                                            String valueOf = String.valueOf(sb2);
                                                            String concat = valueOf.length() != 0 ? "artwork2/folder/".concat(valueOf) : new String("artwork2/folder/");
                                                            str4 = str7;
                                                            try {
                                                                if (false) { throw (IOException) null; }
                                                                contentValues2.put(str4, concat);
                                                                str3 = str6;
                                                                try {
                                                                    if (false) { throw (IOException) null; }
                                                                    contentValues2.put(str3, Integer.valueOf(i2));
                                                                    db.insertWithOnConflict("ARTWORK_CACHE", null, contentValues2, 5);
                                                                } catch (IOException e) {
                                                                    String valueOf2 = String.valueOf(file3);
                                                                    String valueOf3 = String.valueOf(file4);
                                                                    StringBuilder sb3 = new StringBuilder(String.valueOf(valueOf2).length() + 33 + String.valueOf(valueOf3).length());
                                                                    sb3.append("IOException moving file from ");
                                                                    sb3.append(valueOf2);
                                                                    sb3.append(" to ");
                                                                    sb3.append(valueOf3);
                                                                    Log.e("MusicStore", sb3.toString());
                                                                    IOUtils.safeClose(query2);
                                                                    query = columnIndexableCursor3;
                                                                    str6 = str3;
                                                                    contentValues3 = contentValues2;
                                                                    i = 1;
                                                                    str5 = str4;
                                                                }
                                                            } catch (IOException e2) {
                                                                str3 = str6;
                                                            }
                                                        } catch (IOException e3) {
                                                            str3 = str6;
                                                            str4 = str7;
                                                            String valueOf22 = String.valueOf(file3);
                                                            String valueOf32 = String.valueOf(file4);
                                                            StringBuilder sb32 = new StringBuilder(String.valueOf(valueOf22).length() + 33 + String.valueOf(valueOf32).length());
                                                            sb32.append("IOException moving file from ");
                                                            sb32.append(valueOf22);
                                                            sb32.append(" to ");
                                                            sb32.append(valueOf32);
                                                            Log.e("MusicStore", sb32.toString());
                                                            IOUtils.safeClose(query2);
                                                            query = columnIndexableCursor3;
                                                            str6 = str3;
                                                            contentValues3 = contentValues2;
                                                            i = 1;
                                                            str5 = str4;
                                                        }
                                                    } catch (IOException e4) {
                                                        str3 = str6;
                                                        contentValues2 = contentValues4;
                                                    }
                                                    IOUtils.safeClose(query2);
                                                    query = columnIndexableCursor3;
                                                    str6 = str3;
                                                    contentValues3 = contentValues2;
                                                    i = 1;
                                                    str5 = str4;
                                                } catch (Throwable th) {
                                                    th = th;
                                                    IOUtils.safeClose(query2);
                                                    throw th;
                                                }
                                            } else {
                                                str = str6;
                                                contentValues = contentValues4;
                                                columnIndexableCursor = columnIndexableCursor3;
                                                str2 = str7;
                                            }
                                        } catch (Throwable th) {
                                        }
                                    } else {
                                        str = str6;
                                        contentValues = contentValues4;
                                        columnIndexableCursor = columnIndexableCursor3;
                                        str2 = str7;
                                    }
                                    try {
                                        IOUtils.safeClose(query2);
                                        query = columnIndexableCursor;
                                        str6 = str;
                                        contentValues3 = contentValues;
                                        i = 1;
                                        str5 = str2;
                                    } catch (Throwable th) {
                                        IOUtils.safeClose(columnIndexableCursor);
                                        throw th;
                                    }
                                } catch (Throwable th) {
                                    columnIndexableCursor = columnIndexableCursor3;
                                }
                            }
                        }
                        columnIndexableCursor2 = query;
                        db.execSQL("DROP TABLE IF EXISTS ARTWORK");
                        Store.deleteFilesRecursively(file);
                        IOUtils.safeClose(columnIndexableCursor2);
                    }
                } catch (Throwable th) {
                    columnIndexableCursor = query;
                }
            }
            columnIndexableCursor2 = query;
            db.execSQL("DROP TABLE IF EXISTS ARTWORK");
            Store.deleteFilesRecursively(file);
            IOUtils.safeClose(columnIndexableCursor2);
        }

        private void upgradeFrom97(DatabaseWrapper db) {
            db.execSQL("CREATE TABLE CLOUD_QUEUE(Id INTEGER PRIMARY KEY, Version INTEGER NOT NULL);");
            db.execSQL("CREATE TABLE CLOUD_QUEUE_ITEMS(Id INTEGER PRIMARY KEY AUTOINCREMENT, MusicId INTEGER NOT NULL, QueueContainerId INTEGER NOT NULL, State INTEGER NOT NULL, ItemOrder INTEGER NOT NULL, ItemUnshuffledOrder INTEGER NOT NULL, CloudQueueVersion INTEGER NOT NULL, CloudQueueId TEXT NOT NULL);");
            db.execSQL("CREATE INDEX CLOUD_QUEUE_ITEMS_STATE_INDEX ON CLOUD_QUEUE_ITEMS(State)");
            db.execSQL("CREATE INDEX CLOUD_QUEUE_ITEMS_ORDER_INDEX ON CLOUD_QUEUE_ITEMS(ItemOrder)");
            db.execSQL("CREATE INDEX CLOUD_QUEUE_ITEMS_UNSHUFFLED_ORDER_INDEX ON CLOUD_QUEUE_ITEMS(ItemUnshuffledOrder)");
            db.execSQL("CREATE TABLE CLOUD_QUEUE_CONTAINERS(Id INTEGER PRIMARY KEY AUTOINCREMENT, ContainerId INTEGER NOT NULL, Type INTEGER NOT NULL, Name TEXT, ExtId TEXT, ExtData TEXT, IS_SEVERED INTEGER);");
        }

        private void upgradeFrom98(DatabaseWrapper db) {
            db.execSQL("ALTER TABLE RECENT ADD COLUMN RecentReasonText TEXT");
            db.execSQL("ALTER TABLE RECENT ADD COLUMN RecentNautilusAlbumDescription TEXT");
            db.execSQL("ALTER TABLE RECENT ADD COLUMN RecentNautilusAlbumArtistProfileImage TEXT");
            db.execSQL("ALTER TABLE LISTS ADD COLUMN EditorArtworkUrl TEXT");
            db.execSQL("ALTER TABLE RADIO_STATIONS ADD COLUMN HighlightColor TEXT");
            db.execSQL("ALTER TABLE RADIO_STATIONS ADD COLUMN ProfileImage TEXT");
        }

        private void upgradeFrom99(DatabaseWrapper db) {
            if (ConfigUtils.isNautilusEnabled()) {
                this.mPartialResyncFlags = 37;
            }
        }

        private void upgradeFrom100(DatabaseWrapper db) {
            db.execSQL("DROP TABLE CLOUD_QUEUE_ITEMS");
            db.execSQL("CREATE TABLE CLOUD_QUEUE_ITEMS(Id INTEGER PRIMARY KEY AUTOINCREMENT, MusicId INTEGER NOT NULL, QueueContainerId INTEGER NOT NULL, State INTEGER NOT NULL, ItemOrder INTEGER NOT NULL, ItemUnshuffledOrder INTEGER NOT NULL, CloudQueueVersion INTEGER NOT NULL, CloudQueueId TEXT NOT NULL);");
            db.execSQL("CREATE INDEX CLOUD_QUEUE_ITEMS_STATE_INDEX ON CLOUD_QUEUE_ITEMS(State)");
            db.execSQL("CREATE INDEX CLOUD_QUEUE_ITEMS_ORDER_INDEX ON CLOUD_QUEUE_ITEMS(ItemOrder)");
            db.execSQL("CREATE INDEX CLOUD_QUEUE_ITEMS_UNSHUFFLED_ORDER_INDEX ON CLOUD_QUEUE_ITEMS(ItemUnshuffledOrder)");
            db.execSQL("CREATE INDEX CLOUD_QUEUE_ITEMS_VERSION_INDEX ON CLOUD_QUEUE_ITEMS(CloudQueueVersion)");
            db.execSQL("ALTER TABLE QUEUE_ITEMS ADD COLUMN CloudQueueVersion INTEGER NOT NULL DEFAULT 0");
            db.execSQL("ALTER TABLE QUEUE_ITEMS ADD COLUMN CloudQueueId TEXT NOT NULL DEFAULT ''");
            db.execSQL("CREATE INDEX QUEUE_ITEMS_VERSION_INDEX ON QUEUE_ITEMS(CloudQueueVersion)");
        }

        private void upgradeFrom101(DatabaseWrapper db) {
            db.execSQL("ALTER TABLE QUEUE_CONTAINERS ADD COLUMN CloudQueueId TEXT NOT NULL DEFAULT ''");
            db.execSQL("ALTER TABLE QUEUE_CONTAINERS ADD COLUMN CloudQueueVersion INTEGER NOT NULL DEFAULT 0");
            Store.backfillCloudQueueIdsIntoContainerTable(db, "QUEUE_CONTAINERS");
            db.execSQL("ALTER TABLE CLOUD_QUEUE_CONTAINERS ADD COLUMN CloudQueueId TEXT NOT NULL DEFAULT ''");
            db.execSQL("ALTER TABLE CLOUD_QUEUE_CONTAINERS ADD COLUMN CloudQueueVersion INTEGER NOT NULL DEFAULT 0");
            Store.backfillCloudQueueIdsIntoContainerTable(db, "CLOUD_QUEUE_CONTAINERS");
        }

        private void upgradeFrom102(DatabaseWrapper db) {
            if (ConfigUtils.isNautilusEnabled()) {
                this.mPartialResyncFlags = 37;
            }
        }

        private void upgradeFrom103(DatabaseWrapper db) {
            db.execSQL("ALTER TABLE CLOUD_QUEUE ADD COLUMN RepeatMode INTEGER NOT NULL DEFAULT 0");
            db.execSQL("ALTER TABLE CLOUD_QUEUE ADD COLUMN ShuffleMode INTEGER NOT NULL DEFAULT 0");
        }

        private void upgradeFrom104(DatabaseWrapper db) {
            ColumnIndexableCursor columnIndexableCursor = null;
            String str;
            ColumnIndexableCursor columnIndexableCursor2;
            String str2 = null;
            CacheUtils.ArtworkPathResolver artworkPathResolver = null;
            String str3 = null;
            CacheUtils.ArtworkPathResolver artworkPathResolver2 = null;
            ColumnIndexableCursor columnIndexableCursor3 = null;
            String str4 = "AlbumArtLocation";
            CacheUtils.ArtworkPathResolver artworkPathResolver3 = new CacheUtils.ArtworkPathResolver(Store.this.getContext());
            int i = 0;
            ColumnIndexableCursor query = db.query("ARTWORK_CACHE", new String[]{"RemoteLocation", "LocalLocation", "LocalLocationStorageType"}, (String) null, (String[]) null, (String) null, (String) null, (String) null);
            HashSet hashSet = new HashSet();
            HashMap hashMap = new HashMap();
            if (query == null) {
                str = "AlbumArtLocation";
                columnIndexableCursor2 = query;
            } else {
                while (query.moveToNext()) {
                    try {
                        String string = query.getString(i);
                        try {
                            if (query.isNull(1)) {
                                str2 = str4;
                                artworkPathResolver = artworkPathResolver3;
                                columnIndexableCursor = query;
                            } else if (query.isNull(2)) {
                                str2 = str4;
                                artworkPathResolver = artworkPathResolver3;
                                columnIndexableCursor = query;
                            } else {
                                String removeFifeUrlOptions = FifeImageUrlUtil.removeFifeUrlOptions(string);
                                if (string.equals(removeFifeUrlOptions)) {
                                    str3 = str4;
                                    artworkPathResolver2 = artworkPathResolver3;
                                    columnIndexableCursor3 = query;
                                } else {
                                    File resolveArtworkPath = artworkPathResolver3.resolveArtworkPath(query.getString(1), query.getInt(2));
                                    if (resolveArtworkPath == null) {
                                        hashSet.add(string);
                                    } else {
                                        long generateId = Store.generateId(removeFifeUrlOptions);
                                        StringBuilder sb = new StringBuilder(24);
                                        sb.append(generateId);
                                        sb.append(".jpg");
                                        String sb2 = sb.toString();
                                        File parentFile = resolveArtworkPath.getParentFile();
                                        if (parentFile == null) {
                                            String valueOf = String.valueOf(resolveArtworkPath);
                                            StringBuilder sb3 = new StringBuilder(String.valueOf(valueOf).length() + 35);
                                            sb3.append("Got null parent directory for file ");
                                            sb3.append(valueOf);
                                            Log.e("MusicStore", sb3.toString());
                                            hashSet.add(string);
                                            i = 0;
                                        } else {
                                            artworkPathResolver2 = artworkPathResolver3;
                                            File file = new File(parentFile, sb2);
                                            try {
                                                Files.move(resolveArtworkPath, file);
                                                if (!Store.LOGV) {
                                                    str3 = str4;
                                                    columnIndexableCursor3 = query;
                                                } else {
                                                    String valueOf2 = String.valueOf(resolveArtworkPath);
                                                    String valueOf3 = String.valueOf(file);
                                                    str3 = str4;
                                                    columnIndexableCursor3 = query;
                                                    try {
                                                        if (false) { throw (IOException) null; }
                                                        StringBuilder sb4 = new StringBuilder(String.valueOf(valueOf2).length() + 23 + String.valueOf(valueOf3).length());
                                                        sb4.append("Successfully moved ");
                                                        sb4.append(valueOf2);
                                                        sb4.append(" to ");
                                                        sb4.append(valueOf3);
                                                        Log.v("MusicStore", sb4.toString());
                                                    } catch (IOException e) {
                                                        String valueOf4 = String.valueOf(resolveArtworkPath);
                                                        String valueOf5 = String.valueOf(file);
                                                        StringBuilder sb5 = new StringBuilder(String.valueOf(valueOf4).length() + 90 + String.valueOf(valueOf5).length());
                                                        sb5.append("Got IOException moving ");
                                                        sb5.append(valueOf4);
                                                        sb5.append(" to ");
                                                        sb5.append(valueOf5);
                                                        sb5.append(" during upgrade.  File will be orphaned until cleanup job runs.");
                                                        Log.e("MusicStore", sb5.toString());
                                                        ContentValues contentValues = new ContentValues();
                                                        contentValues.put("RemoteLocation", removeFifeUrlOptions);
                                                        contentValues.put("LocalLocation", new File(parentFile, sb2).toString());
                                                        hashMap.put(string, contentValues);
                                                        artworkPathResolver3 = artworkPathResolver2;
                                                        query = columnIndexableCursor3;
                                                        str4 = str3;
                                                        i = 0;
                                                    }
                                                }
                                            } catch (IOException e2) {
                                                str3 = str4;
                                                columnIndexableCursor3 = query;
                                            }
                                            ContentValues contentValues2 = new ContentValues();
                                            contentValues2.put("RemoteLocation", removeFifeUrlOptions);
                                            contentValues2.put("LocalLocation", new File(parentFile, sb2).toString());
                                            hashMap.put(string, contentValues2);
                                        }
                                    }
                                }
                                artworkPathResolver3 = artworkPathResolver2;
                                query = columnIndexableCursor3;
                                str4 = str3;
                                i = 0;
                            }
                            hashSet.add(string);
                            artworkPathResolver3 = artworkPathResolver;
                            query = columnIndexableCursor;
                            str4 = str2;
                            i = 0;
                        } catch (Throwable th) {
                            th = th;
                            throw th;
                        }
                    } catch (Throwable th) {
                        columnIndexableCursor = query;
                    }
                }
                str = str4;
                columnIndexableCursor2 = query;
            }
            IOUtils.safeClose(columnIndexableCursor2);
            ColumnIndexableCursor columnIndexableCursor4 = null;
            Iterator it = hashSet.iterator();
            while (it.hasNext()) {
                db.delete("ARTWORK_CACHE", "RemoteLocation=?", new String[]{(String) it.next()});
            }
            for (Map.Entry<?, ?> entry : ((Map<?, ?>) hashMap).entrySet()) {
                db.updateWithOnConflict("ARTWORK_CACHE", (ContentValues) entry.getValue(), "RemoteLocation=?", new String[]{(String) entry.getKey()}, 5);
            }
            HashMap hashMap2 = new HashMap();
            try {
                columnIndexableCursor4 = db.query("MUSIC", new String[]{str, "Id"}, (String) null, (String[]) null, (String) null, (String) null, (String) null);
                if (columnIndexableCursor4 != null) {
                    while (columnIndexableCursor4.moveToNext()) {
                        if (!columnIndexableCursor4.isNull(0)) {
                            String string2 = columnIndexableCursor4.getString(0);
                            String removeFifeUrlOptions2 = FifeImageUrlUtil.removeFifeUrlOptions(string2);
                            int i2 = columnIndexableCursor4.getInt(1);
                            if (!string2.equals(removeFifeUrlOptions2)) {
                                hashMap2.put(Integer.valueOf(i2), removeFifeUrlOptions2);
                            }
                        }
                    }
                }
                IOUtils.safeClose(columnIndexableCursor4);
                ContentValues contentValues3 = new ContentValues();
                for (Map.Entry<?, ?> entry2 : ((Map<?, ?>) hashMap2).entrySet()) {
                    int intValue = ((Integer) entry2.getKey()).intValue();
                    contentValues3.put(str, (String) entry2.getValue());
                    db.updateWithOnConflict("MUSIC", contentValues3, "Id=?", new String[]{String.valueOf(intValue)}, 5);
                }
            } finally {
                IOUtils.safeClose(columnIndexableCursor4);
            }
        }

        private void upgradeFrom105(DatabaseWrapper db) {
            db.execSQL("ALTER TABLE ARTWORK_CACHE ADD COLUMN BucketedSize INTEGER NOT NULL DEFAULT -1");
            ContentValues contentValues = new ContentValues(1);
            contentValues.put("BucketedSize", Integer.valueOf(MusicPreferences.getMaxArtSize()));
            db.update("ARTWORK_CACHE", contentValues, "RemoteLocation IN  (SELECT AlbumArtLocation FROM MUSIC)", null);
            int bucketedArtSize = MusicPreferences.getBucketedArtSize(NotificationCompat.FLAG_GROUP_SUMMARY);
            String quoteStringValue = DbUtils.quoteStringValue("http%://lh_.%");
            StringBuilder sb = new StringBuilder(String.valueOf(quoteStringValue).length() + 100);
            sb.append("UPDATE ARTWORK_CACHE SET BucketedSize = ");
            sb.append(bucketedArtSize);
            sb.append(" WHERE ");
            sb.append("BucketedSize");
            sb.append(" = ");
            sb.append(-1);
            sb.append(" AND ");
            sb.append("RemoteLocation");
            sb.append(" LIKE ");
            sb.append(quoteStringValue);
            db.execSQL(sb.toString());
        }

        private void upgradeFrom106() {
            if (ConfigUtils.isNautilusEnabled()) {
                this.mPartialResyncFlags = 8;
            }
        }

        private void upgradeFrom107(DatabaseWrapper db) {
            UUID createVolumeIdIfMissing = CacheLocationManager.getInstance(Store.this.getContext()).getInternal(Store.this.getContext()).createVolumeIdIfMissing();
            String uuid = createVolumeIdIfMissing == null ? "" : createVolumeIdIfMissing.toString();
            String valueOf = String.valueOf("ALTER TABLE ARTWORK_CACHE ADD COLUMN VolumeUUID TEXT NOT NULL DEFAULT ");
            String valueOf2 = String.valueOf(DbUtils.quoteStringValue(uuid));
            db.execSQL(valueOf2.length() != 0 ? valueOf.concat(valueOf2) : new String(valueOf));
            String quoteStringValue = DbUtils.quoteStringValue("artwork2/folder/");
            String quoteStringValue2 = DbUtils.quoteStringValue("artwork2/folder/%");
            StringBuilder sb = new StringBuilder(String.valueOf(quoteStringValue).length() + 102 + String.valueOf(quoteStringValue2).length());
            sb.append("UPDATE ARTWORK_CACHE SET LocalLocation = substr(LocalLocation, length(");
            sb.append(quoteStringValue);
            sb.append(") + 1) WHERE ");
            sb.append("LocalLocation");
            sb.append(" LIKE ");
            sb.append(quoteStringValue2);
            db.execSQL(sb.toString());
        }

        private void upgradeFrom108(DatabaseWrapper db) {
            db.execSQL("ALTER TABLE MUSIC ADD COLUMN LocalCopyStreamAuthId TEXT");
            db.execSQL("ALTER TABLE QUEUE_ITEMS ADD COLUMN WentryId TEXT");
            db.execSQL("ALTER TABLE CLOUD_QUEUE_ITEMS ADD COLUMN WentryId TEXT");
        }

        private void upgradeFrom109(DatabaseWrapper db) {
            db.execSQL("ALTER TABLE MUSIC ADD COLUMN LocalCopyStreamAuthTimestampMillisec INTEGER NOT NULL DEFAULT 0");
        }

        private void upgradeFrom110(DatabaseWrapper db) {
            db.execSQL("CREATE TABLE ACTIVITY_EVENTS (Id INTEGER PRIMARY KEY AUTOINCREMENT, SourceAccount TEXT NOT NULL, EventId TEXT NOT NULL, TrackSourceId TEXT NOT NULL, TrackSourceIdType INTEGER NOT NULL DEFAULT 0, EventType INTEGER NOT NULL DEFAULT 0, CreatedTimestampMillis INTEGER NOT NULL DEFAULT 0, ContextId TEXT, ContextType INTEGER NOT NULL DEFAULT 0, SkipWentryId TEXT, Rating INTEGER NOT NULL DEFAULT 0, PlayTrackDurationMillis INTEGER NOT NULL DEFAULT 0, PlayTimeMillis INTEGER NOT NULL DEFAULT 0, PlayIsWoodstock INTEGER NOT NULL DEFAULT 0, StreamAuthId TEXT, MultiPlayIncrementalPlayCount INTEGER NOT NULL DEFAULT 0  )");
        }

        private void upgradeFrom111(DatabaseWrapper db) {
            db.execSQL("ALTER TABLE RADIO_STATIONS ADD COLUMN IsInLibrary INTEGER NOT NULL DEFAULT 0");
        }

        private void upgradeFrom112(DatabaseWrapper db) {
            db.execSQL("UPDATE RADIO_STATIONS SET IsInLibrary = 1, _sync_dirty = 1 WHERE Id IN ( SELECT RadioStationId FROM KEEPON WHERE RadioStationId NOT NULL )");
        }

        private void upgradeFrom114(DatabaseWrapper db) {
            db.execSQL("CREATE TABLE KEEP_ON_WEAR_OPT_OUTS (KeepOnId INTEGER NOT NULL, WearNodeId TEXT NOT NULL)");
        }

        private void upgradeFrom115(DatabaseWrapper db) {
            db.execSQL("ALTER TABLE RADIO_STATIONS ADD COLUMN ArtCompositeSquare TEXT");
            db.execSQL("ALTER TABLE RADIO_STATIONS ADD COLUMN ArtCompositeWide TEXT");
        }

        private void upgradeFrom116(DatabaseWrapper db) {
            db.execSQL("DROP TABLE IF EXISTS EVENTS");
        }

        private void upgradeFrom117(DatabaseWrapper db) {
            if (ConfigUtils.isNautilusEnabled()) {
                this.mPartialResyncFlags |= 8;
            } else if (ConfigUtils.isWoodstockUser()) {
                db.delete("RADIO_SONGS", null, null);
                db.delete("KEEPON", "RadioStationId NOT NULL", null);
                db.delete("LISTITEMS", "ListId IN (SELECT Id FROM LISTS WHERE ListType=50)", null);
                db.delete("LISTS", "ListType=50", null);
                db.delete("MUSIC", "MUSIC.SourceAccount!=0 AND TrackType IN (4, 5)", null);
                this.mPartialResyncFlags |= 8;
            }
        }

        private void upgradeFrom118(DatabaseWrapper db) {
            if (ConfigUtils.isWoodstockUser()) {
                db.delete("RADIO_SONGS", null, null);
                db.delete("KEEPON", "RadioStationId NOT NULL", null);
                db.delete("MUSIC", "MUSIC.SourceAccount!=0 AND TrackType=5", null);
                this.mPartialResyncFlags |= 8;
            }
        }

        private void upgradeFrom119() {
            this.mPartialResyncFlags |= 1;
        }

        private void upgradeFrom120(DatabaseWrapper db) {
            db.execSQL("CREATE TABLE SIDELOADED_WEAR_OPT_INS (AlbumId INTEGER, ListId INTEGER, WearNodeId TEXT NOT NULL)");
        }

        private void upgradeFrom121(DatabaseWrapper db) {
            File resolvePath;
            File path;
            CacheLocationManager cacheLocationManager = CacheLocationManager.getInstance(Store.this.getContext());
            for (CacheLocation cacheLocation : cacheLocationManager.getKnownUsableLocations()) {
                CacheLocation asCacheLocation = cacheLocationManager.asCacheLocation(cacheLocation, "artwork");
                if (asCacheLocation != null && (path = asCacheLocation.getPath()) != null && path.exists()) {
                    Store.deleteFilesRecursively(path);
                    path.mkdirs();
                }
            }
            ColumnIndexableCursor query = db.query("ARTWORK_CACHE", new String[]{"LocalLocation", "LocalLocationStorageType", "VolumeUUID"}, (String) null, (String[]) null, (String) null, (String) null, (String) null);
            if (query != null) {
                while (query.moveToNext()) {
                    try {
                        String string = query.getString(0);
                        int i = query.getInt(1);
                        UUID fromString = UUID.fromString(query.getString(2));
                        File resolvePath2 = CacheUtils.resolvePath(Store.this.getContext(), string, i, fromString, "artwork2/folder");
                        if (resolvePath2 != null && resolvePath2.exists() && (resolvePath = CacheUtils.resolvePath(Store.this.getContext(), string, i, fromString, "artwork")) != null) {
                            try {
                                Files.move(resolvePath2, resolvePath);
                            } catch (IOException e) {
                                String valueOf = String.valueOf(resolvePath2);
                                String valueOf2 = String.valueOf(resolvePath);
                                StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 33 + String.valueOf(valueOf2).length());
                                sb.append("Failed to move art file from ");
                                sb.append(valueOf);
                                sb.append(" to ");
                                sb.append(valueOf2);
                                Log.e("MusicStore", sb.toString());
                            }
                        }
                    } finally {
                        IOUtils.safeClose(query);
                    }
                }
            }
            for (CacheLocation cacheLocation2 : cacheLocationManager.getKnownUsableLocations()) {
                CacheLocation asCacheLocation2 = cacheLocationManager.asCacheLocation(cacheLocation2, "artwork2");
                if (asCacheLocation2 != null) {
                    Store.deleteFilesRecursively(asCacheLocation2.getPath());
                }
            }
        }

        private void upgradeFrom122() {
        }

        private void upgradeFrom123(DatabaseWrapper db) {
            db.execSQL("CREATE TABLE PODCAST_EPISODE (Id INTEGER PRIMARY KEY AUTOINCREMENT, Title TEXT, SeriesSourceId TEXT, Author TEXT, Description TEXT, EpisodeArt TEXT, PublicationTimestampMillis INTEGER, EpisodeOrder INTEGER, DurationMillis INTEGER, ExplicitType INTEGER, ResumePositionMillis INTEGER, KeepOff INTEGER, MusicId INTEGER REFERENCES MUSIC (Id), SourceAccount INTEGER, SourceId TEXT, _sync_version TEXT, _sync_dirty INTEGER NOT NULL DEFAULT 0  )");
            db.execSQL("CREATE TABLE PODCAST_SERIES (Id INTEGER PRIMARY KEY AUTOINCREMENT, Title TEXT, Author TEXT, Description TEXT, SeriesArt TEXT, Copyright TEXT, Link TEXT, TotalNumEpisodes INTEGER, ExplicitType INTEGER, Subscribed INTEGER, Notify INTEGER ,ContinuationToken TEXT , SourceAccount INTEGER, SourceId TEXT, _sync_version TEXT, _sync_dirty INTEGER NOT NULL DEFAULT 0  )");
            db.execSQL("ALTER TABLE KEEPON ADD COLUMN PodcastEpisodeId INTEGER REFERENCES PODCAST_EPISODE (Id)");
            db.execSQL("ALTER TABLE KEEPON ADD COLUMN PodcastSeriesId INTEGER REFERENCES PODCAST_SERIES (Id)");
        }

        private void upgradeFrom124(DatabaseWrapper db) {
            db.execSQL("ALTER TABLE RECENT ADD COLUMN RecentSeriesMetajamId TEXT");
            db.execSQL("CREATE UNIQUE INDEX RECENT_SERIES_ID_IDX ON RECENT (RecentSeriesMetajamId)");
            db.execSQL("ALTER TABLE MAINSTAGE_BLACKLIST ADD COLUMN SeriesMetajamId TEXT");
        }

        private void upgradeFrom125(DatabaseWrapper db) {
            db.execSQL("ALTER TABLE RECENT ADD COLUMN RecentPodlistMetajamId TEXT");
            db.execSQL("ALTER TABLE RECENT ADD COLUMN RecentPodlistTitle TEXT");
            db.execSQL("ALTER TABLE RECENT ADD COLUMN RecentPodlistArt TEXT");
            db.execSQL("CREATE UNIQUE INDEX RECENT_PODLIST_ID_IDX ON RECENT (RecentPodlistMetajamId)");
            db.execSQL("ALTER TABLE MAINSTAGE_BLACKLIST ADD COLUMN PodlistMetajamId TEXT");
        }

        private void upgradeFrom126(DatabaseWrapper db) {
            db.execSQL("ALTER TABLE PODCAST_EPISODE ADD COLUMN SeriesTitle TEXT");
        }

        private void upgradeFrom127(DatabaseWrapper db) {
            db.execSQL("ALTER TABLE PODCAST_EPISODE ADD COLUMN EpisodeFileSize INTEGER");
            db.execSQL("UPDATE PODCAST_EPISODE SET EpisodeFileSize=?*DurationMillis", new Object[]{40});
        }

        private void upgradeFrom128(DatabaseWrapper db) {
            db.execSQL("CREATE INDEX PODCAST_SERIES_SOURCE_ID on PODCAST_SERIES(SourceId)");
            db.execSQL("CREATE INDEX PODCAST_EPISODE_SOURCE_ID on PODCAST_EPISODE(SourceId)");
            db.execSQL("CREATE INDEX PODCAST_EPISODE_SERIES_SOURCE_ID on PODCAST_EPISODE(SeriesSourceId)");
        }

        private void upgradeFrom129() {
            this.mResetMediaStoreImport = true;
        }

        private void upgradeFrom130(DatabaseWrapper db) {
            db.execSQL("ALTER TABLE PODCAST_SERIES ADD COLUMN NewnessTimestampMillis INTEGER DEFAULT 0 ");
            long time = new Date().getTime();
            StringBuilder sb = new StringBuilder(71);
            sb.append("UPDATE PODCAST_SERIES SET NewnessTimestampMillis = ");
            sb.append(time);
            db.execSQL(sb.toString());
        }

        private void upgradeFrom131(DatabaseWrapper db) {
            db.execSQL("ALTER TABLE PODCAST_SERIES ADD COLUMN SortType INTEGER DEFAULT 1");
        }

        private void upgradeFrom132(DatabaseWrapper db) {
            HashSet hashSet = new HashSet();
            ColumnIndexableCursor columnIndexableCursor = null;
            try {
                columnIndexableCursor = db.rawQuery(String.format("pragma table_info('%s')", "MUSIC"), null);
                if (columnIndexableCursor != null) {
                    while (columnIndexableCursor.moveToNext()) {
                        hashSet.add(columnIndexableCursor.getString("name").toLowerCase());
                    }
                }
                IOUtils.safeClose(columnIndexableCursor);
                if (!hashSet.contains("TrackExplicitType".toLowerCase())) {
                    db.execSQL("ALTER TABLE MUSIC ADD COLUMN TrackExplicitType INTEGER NOT NULL DEFAULT 0");
                }
                if (!hashSet.contains("AlbumExplicitType".toLowerCase())) {
                    db.execSQL("ALTER TABLE MUSIC ADD COLUMN AlbumExplicitType INTEGER NOT NULL DEFAULT 0");
                }
            } catch (Throwable th) {
                IOUtils.safeClose(columnIndexableCursor);
                throw th;
            }
        }

        private void upgradeFrom133(DatabaseWrapper db) {
            db.execSQL("ALTER TABLE RECENT ADD COLUMN RecentNautilusAlbumExplicitType INTEGER NOT NULL DEFAULT 0");
        }

        private void upgradeFrom134(DatabaseWrapper db) {
            db.execSQL("CREATE TABLE INNERJAM_DISMISSALS (Id INTEGER PRIMARY KEY AUTOINCREMENT, DismissalTimestamp INTEGER NOT NULL, DismissalType INTEGER NOT NULL, DismissalId TEXT NOT NULL, LogToken TEXT NOT NULL, DismissalToken TEXT)");
        }

        private void upgradeFrom135(DatabaseWrapper db) {
            db.execSQL("ALTER TABLE RADIO_STATIONS ADD COLUMN BylineText TEXT");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void backfillCloudQueueIdsIntoContainerTable(DatabaseWrapper db, String tableName) {
        int i = 0;
        int i2 = 1;
        int i3 = 2;
        int i4 = 3;
        int i5 = 4;
        ColumnIndexableCursor query = db.query(tableName, new String[]{"Id", "ContainerId", PublicContentProviderConstants.Account.TYPE_COLUMN, PublicContentProviderConstants.Account.NAME_COLUMN, "IS_SEVERED", "CloudQueueVersion", "ExtId", "ExtData"}, "CloudQueueId = ''", (String[]) null, (String) null, (String) null, (String) null);
        SQLiteStatement compileUpdateStatement = QueueContainer.compileUpdateStatement(db, "CLOUD_QUEUE_CONTAINERS".equals(tableName));
        if (query != null) {
            while (query.moveToNext()) {
                try {
                    long j = query.getLong(i);
                    long j2 = query.getLong(i2);
                    int i6 = query.getInt(i3);
                    String string = query.isNull(i4) ? null : query.getString(i4);
                    int i7 = query.getInt(i5);
                    long j3 = query.getLong(5);
                    String string2 = query.isNull(6) ? null : query.getString(6);
                    String string3 = query.isNull(7) ? null : query.getString(7);
                    QueueContainer queueContainer = new QueueContainer();
                    queueContainer.generateNewCloudQueueId();
                    if (string != null) {
                        queueContainer.setName(string);
                    }
                    queueContainer.setType(i6);
                    queueContainer.setTracksContainerId(j2);
                    if (string2 != null) {
                        queueContainer.setExtId(string2);
                    }
                    if (string3 != null) {
                        queueContainer.setExtData(string3);
                    }
                    queueContainer.setIsSevered(i7);
                    queueContainer.setCloudQueueVersion(j3);
                    queueContainer.setId(j);
                    queueContainer.update(compileUpdateStatement);
                    i = 0;
                    i2 = 1;
                    i3 = 2;
                    i4 = 3;
                    i5 = 4;
                } finally {
                    IOUtils.safeClose(query);
                    IOUtils.safeClose(compileUpdateStatement);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void deleteFilesRecursively(File file) {
        File[] listFiles;
        if (file != null) {
            if (file.isDirectory() && (listFiles = file.listFiles()) != null) {
                for (File file2 : listFiles) {
                    deleteFilesRecursively(file2);
                }
            }
            file.delete();
        }
    }

    public static String generateClientId() {
        return UUID.randomUUID().toString();
    }

    public static long generateId(String string) {
        if (string == null || string.length() == 0) {
            return 0L;
        }
        try {
            return new BobJenkinsLookup3().hashbig(string.getBytes("UTF-8"));
        } catch (UnsupportedEncodingException e) {
            Log.wtf("MusicStore", "UTF-8 is not supported?");
            throw new RuntimeException("Failed to convert to UTF-8", e);
        }
    }

    public long createPlaylist(String name, String description, int type) {
        DatabaseWrapper beginWriteTxn = beginWriteTxn();
        boolean z = false;
        try {
            long id = this.mPlayListDatabaseRepository.createPlayList(beginWriteTxn, name, description, type).getId();
            if (id > 0) {
                z = true;
            }
            if (z && type == 0) {
                RecentItemsManager.addCreatedPlaylist(getContext(), id);
            }
            return id;
        } finally {
            endWriteTxn(beginWriteTxn, false);
        }
    }

    public boolean deletePlaylist(Context context, long playlistId) {
        DatabaseWrapper beginWriteTxn = beginWriteTxn();
        try {
            PlayList readPlayList = this.mPlayListDatabaseRepository.readPlayList(beginWriteTxn, playlistId, (PlayList) null);
            if (readPlayList == null) {
                Log.w("MusicStore", "Requested playlist is not found");
                return false;
            }
            boolean delete = this.mPlayListDatabaseRepository.delete(beginWriteTxn, true, true, readPlayList);
            endWriteTxn(beginWriteTxn, true);
            if (readPlayList.getMediaStoreId() != 0) {
                context.getContentResolver().delete(ContentUris.withAppendedId(MediaStore.Audio.Playlists.EXTERNAL_CONTENT_URI, readPlayList.getMediaStoreId()), null, null);
            }
            return delete;
        } finally {
            endWriteTxn(beginWriteTxn, false);
        }
    }

    public int modifyPlaylist(Context context, long playlistId, String newName, String newDescription) {
        DatabaseWrapper beginWriteTxn = beginWriteTxn();
        try {
            PlayList readPlayList = this.mPlayListDatabaseRepository.readPlayList(beginWriteTxn, playlistId, (PlayList) null);
            if (readPlayList == null) {
                Log.w("MusicStore", "Requested playlist is not found");
                return 0;
            }
            boolean modify = this.mPlayListDatabaseRepository.modify(beginWriteTxn, playlistId, newName, newDescription);
            endWriteTxn(beginWriteTxn, true);
            if (readPlayList.getMediaStoreId() != 0) {
                ContentValues contentValues = new ContentValues(1);
                contentValues.put("name", newName);
                context.getContentResolver().update(ContentUris.withAppendedId(MediaStore.Audio.Playlists.EXTERNAL_CONTENT_URI, readPlayList.getMediaStoreId()), contentValues, null, null);
            }
            return modify ? 1 : 0;
        } finally {
            endWriteTxn(beginWriteTxn, false);
        }
    }

    public long appendPlaylistItem(long playlistId, long musicId, int dupeAction) throws FileNotFoundException {
        DatabaseWrapper beginWriteTxn = beginWriteTxn();
        boolean z = false;
        try {
            preparePlaylistForModification(beginWriteTxn, playlistId);
            long appendItem = this.mPlayListDatabaseRepository.appendItem(beginWriteTxn, playlistId, musicId, true, dupeAction);
            if (appendItem > 0 && dupeAction != 0) {
                z = true;
            }
            if (z) {
                RecentItemsManager.addModifiedPlaylist(getContext(), playlistId);
            }
            return appendItem;
        } finally {
            endWriteTxn(beginWriteTxn, false);
        }
    }

    public int appendAlbumToPlaylist(long playlistId, long albumId, int dupeAction) {
        DatabaseWrapper beginWriteTxn = beginWriteTxn();
        boolean z = false;
        try {
            preparePlaylistForModification(beginWriteTxn, playlistId);
            int appendAlbum = this.mPlayListDatabaseRepository.appendAlbum(beginWriteTxn, playlistId, albumId, dupeAction);
            if (appendAlbum != Integer.MAX_VALUE) {
                z = true;
            }
            if (z) {
                RecentItemsManager.addModifiedPlaylist(getContext(), playlistId);
            }
            return appendAlbum;
        } finally {
            endWriteTxn(beginWriteTxn, false);
        }
    }

    public int appendArtistToPlaylist(long playlistId, long artistId, int dupeAction) {
        DatabaseWrapper beginWriteTxn = beginWriteTxn();
        boolean z = false;
        try {
            preparePlaylistForModification(beginWriteTxn, playlistId);
            int appendArtist = this.mPlayListDatabaseRepository.appendArtist(beginWriteTxn, playlistId, artistId, dupeAction);
            if (appendArtist != Integer.MAX_VALUE) {
                z = true;
            }
            if (z) {
                RecentItemsManager.addModifiedPlaylist(getContext(), playlistId);
            }
            return appendArtist;
        } finally {
            endWriteTxn(beginWriteTxn, false);
        }
    }

    public int appendGenreToPlaylist(long playlistId, long genreId, int dupeAction) {
        DatabaseWrapper beginWriteTxn = beginWriteTxn();
        boolean z = false;
        try {
            preparePlaylistForModification(beginWriteTxn, playlistId);
            int appendGenre = this.mPlayListDatabaseRepository.appendGenre(beginWriteTxn, playlistId, genreId, dupeAction);
            if (appendGenre != Integer.MAX_VALUE) {
                z = true;
            }
            if (z) {
                RecentItemsManager.addModifiedPlaylist(getContext(), playlistId);
            }
            return appendGenre;
        } finally {
            endWriteTxn(beginWriteTxn, false);
        }
    }

    public int appendGenreToPlaylist(long playlistId, long genreId, long albumId, int dupeAction) {
        DatabaseWrapper beginWriteTxn = beginWriteTxn();
        boolean z = false;
        try {
            preparePlaylistForModification(beginWriteTxn, playlistId);
            int appendGenre = this.mPlayListDatabaseRepository.appendGenre(beginWriteTxn, playlistId, genreId, albumId, dupeAction);
            if (appendGenre != Integer.MAX_VALUE) {
                z = true;
            }
            if (z) {
                RecentItemsManager.addModifiedPlaylist(getContext(), playlistId);
            }
            return appendGenre;
        } finally {
            endWriteTxn(beginWriteTxn, false);
        }
    }

    public int appendPlaylistToPlaylist(long playlistId, long sourcePlaylistId, int dupeAction) {
        DatabaseWrapper beginWriteTxn = beginWriteTxn();
        boolean z = false;
        try {
            preparePlaylistForModification(beginWriteTxn, playlistId);
            int appendPlaylist = this.mPlayListDatabaseRepository.appendPlaylist(beginWriteTxn, playlistId, sourcePlaylistId, dupeAction);
            if (appendPlaylist != Integer.MAX_VALUE) {
                z = true;
            }
            if (z) {
                RecentItemsManager.addModifiedPlaylist(getContext(), playlistId);
            }
            return appendPlaylist;
        } finally {
            endWriteTxn(beginWriteTxn, false);
        }
    }

    public boolean deletePlaylistItem(long playlistId, long itemId) {
        DatabaseWrapper beginWriteTxn = beginWriteTxn();
        boolean z = false;
        try {
            boolean preparePlaylistForModification = preparePlaylistForModification(beginWriteTxn, playlistId);
            PlayListDatabaseRepository.Item readItem = PlayListDatabaseRepository.Item.readItem(beginWriteTxn, itemId, null);
            if (readItem != null) {
                z = readItem.delete(beginWriteTxn, preparePlaylistForModification);
            }
            if (z) {
                RecentItemsManager.addModifiedPlaylist(getContext(), playlistId);
            }
            return z;
        } finally {
            endWriteTxn(beginWriteTxn, false);
        }
    }

    public void movePlaylistItem(long playlistId, long itemToMove, long desiredPreviousItem) {
        boolean moveItem;
        DatabaseWrapper beginWriteTxn = beginWriteTxn();
        try {
            boolean preparePlaylistForModification = preparePlaylistForModification(beginWriteTxn, playlistId);
            if (desiredPreviousItem == 0) {
                moveItem = this.mPlayListDatabaseRepository.moveItemToTop(beginWriteTxn, playlistId, itemToMove, true, preparePlaylistForModification);
            } else {
                moveItem = this.mPlayListDatabaseRepository.moveItem(beginWriteTxn, playlistId, itemToMove, desiredPreviousItem, true, preparePlaylistForModification);
            }
            endWriteTxn(beginWriteTxn, moveItem);
            if (moveItem) {
                RecentItemsManager.addModifiedPlaylist(getContext(), playlistId);
            }
        } catch (Throwable th) {
            endWriteTxn(beginWriteTxn, false);
            throw th;
        }
    }

    private boolean preparePlaylistForModification(DatabaseWrapper db, long playlistId) {
        this.mPlayListDatabaseRepository.disconnectFromMediaStore(db, playlistId);
        return true;
    }

    public long getMusicIdForSystemMediaStoreId(long mediaStoreId, boolean importIfMissing) throws FileNotFoundException {
        long j;
        DatabaseWrapper beginRead = beginRead();
        ColumnIndexableCursor columnIndexableCursor = null;
        try {
            columnIndexableCursor = beginRead.query("MUSIC", new String[]{"Id"}, "SourceAccount=? AND SourceId=?", new String[]{String.valueOf(0), String.valueOf(mediaStoreId)}, (String) null, (String) null, (String) null);
            if (columnIndexableCursor != null && columnIndexableCursor.moveToFirst()) {
                j = columnIndexableCursor.getLong(0);
            } else {
                j = 0;
            }
            IOUtils.safeClose(columnIndexableCursor);
            endRead(beginRead);
            if (j == 0) {
                if (importIfMissing) {
                    this.mMediaStoreImporter.doImport(getContext(), false);
                    return getMusicIdForSystemMediaStoreId(mediaStoreId, false);
                }
                StringBuilder sb = new StringBuilder(67);
                sb.append("File with id ");
                sb.append(mediaStoreId);
                sb.append(" was not found in the media store.");
                throw new FileNotFoundException(sb.toString());
            }
            return j;
        } catch (Throwable th) {
            IOUtils.safeClose(columnIndexableCursor);
            endRead(beginRead);
            throw th;
        }
    }

    public List<Long> insertSongs(ExternalSongList list, Account streamingAccount, boolean addToLibrary) {
        DatabaseWrapper beginWriteTxn;
        if (list.isDefaultDomain()) {
            throw new IllegalArgumentException("Default domains should not be added to the library");
        }
        if (streamingAccount == null) {
            throw new IllegalArgumentException("Streaming account must not be null");
        }
        int computeAccountHash = computeAccountHash(streamingAccount);
        if (list instanceof TracksSongList) {
            TracksSongList tracksSongList = (TracksSongList) list;
            beginWriteTxn = beginWriteTxn();
            try {
                List<Long> tryToInsertOrUpdateExternalSongs = tryToInsertOrUpdateExternalSongs(beginWriteTxn, computeAccountHash, tracksSongList.getTracks(), addToLibrary);
                endWriteTxn(beginWriteTxn, true);
                return tryToInsertOrUpdateExternalSongs;
            } finally {
                endWriteTxn(beginWriteTxn, false);
            }
        }
        LinkedList newLinkedList = Lists.newLinkedList();
        MusicFile musicFile = new MusicFile();
        SQLiteStatement sQLiteStatement = null;
        beginWriteTxn = beginWriteTxn();
        try {
            sQLiteStatement = MusicFile.compileMusicInsertStatement(beginWriteTxn);
            MusicFile musicFile2 = musicFile;
            for (int i = 0; i < list.getItemCount(); i++) {
                musicFile2.reset();
                musicFile2 = list.getMusicFile(i, musicFile2);
                musicFile2.setSourceAccount(computeAccountHash);
                long insertMusicFile = musicFile2.insertMusicFile(sQLiteStatement);
                newLinkedList.add(Long.valueOf(insertMusicFile));
                if (musicFile2.getDomain() == ContentIdentifier.Domain.DEFAULT) {
                    this.mAppIndex.indexTrack(insertMusicFile);
                }
            }
            IOUtils.safeClose(sQLiteStatement);
            endWriteTxn(beginWriteTxn, true);
            return newLinkedList;
        } catch (Throwable th) {
            IOUtils.safeClose(sQLiteStatement);
            throw th;
        }
    }

    public void updateSuggestedMixes(int sourceAccount, String[] seedTrackIds, String[] titles, List<Track>[] tracks, String[] artUrls) {
        DatabaseWrapper beginWriteTxn = beginWriteTxn();
        boolean z = true;
        try {
            try {
                replaceSuggestedSeeds(beginWriteTxn, sourceAccount, seedTrackIds);
                for (int i = 0; i < seedTrackIds.length; i++) {
                    createPlaylistForSuggestedSeed(beginWriteTxn, sourceAccount, seedTrackIds[i], titles[i], tracks[i], artUrls[i]);
                }
                deleteOrphanedExternalMusic(beginWriteTxn);
                endWriteTxn(beginWriteTxn, true);
            } catch (DataNotFoundException e) {
                Log.wtf("MusicStore", "Seed record not found");
                endWriteTxn(beginWriteTxn, false);
                z = false;
            }
            if (z) {
                notifySuggestedMixChange();
            }
        } catch (Throwable th) {
            endWriteTxn(beginWriteTxn, false);
            throw th;
        }
    }

    private void notifySuggestedMixChange() {
        getContext().getContentResolver().notifyChange(MusicContent.SuggestedSeeds.CONTENT_URI, (ContentObserver) null, false);
        getContext().getContentResolver().notifyChange(MusicContent.Playlists.CONTENT_URI, (ContentObserver) null, false);
        getContext().getContentResolver().notifyChange(MainstageContract.CONTENT_URI, (ContentObserver) null, false);
    }

    public List<Long> tryToInsertOrUpdateExternalSongs(int sourceAccount, List<Track> tracks, boolean addToLibrary) {
        DatabaseWrapper beginWriteTxn = beginWriteTxn();
        try {
            List<Long> tryToInsertOrUpdateExternalSongs = tryToInsertOrUpdateExternalSongs(beginWriteTxn, sourceAccount, tracks, addToLibrary);
            endWriteTxn(beginWriteTxn, true);
            return tryToInsertOrUpdateExternalSongs;
        } catch (Throwable th) {
            endWriteTxn(beginWriteTxn, false);
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0169 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.util.List<java.lang.Long> tryToInsertOrUpdateExternalSongs(com.google.android.music.store.DatabaseWrapper r24, int r25, java.util.List<com.google.android.music.sync.google.model.Track> r26, boolean r27) {
        /*
            Method dump skipped, instructions count: 542
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.music.store.Store.tryToInsertOrUpdateExternalSongs(com.google.android.music.store.DatabaseWrapper, int, java.util.List, boolean):java.util.List");
    }

    @Deprecated
    public List<Long> tryToInsertOrUpdatePodcastEpisodes(int sourceAccount, List<com.google.android.music.cloudclient.PodcastEpisode> episodes) {
        return this.mPodcastEpisodeDatabaseRepository.tryToInsertOrUpdatePodcastEpisodes(sourceAccount, episodes);
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0069 A[EXC_TOP_SPLITTER, LOOP:1: B:72:0x0069->B:32:0x0098, LOOP_START, PHI: r20 
      PHI: (r20v1 java.util.ArrayList) = (r20v0 java.util.ArrayList), (r20v2 java.util.ArrayList) binds: [B:19:0x0067, B:32:0x0098] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00ef A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void replaceSuggestedSeeds(com.google.android.music.store.DatabaseWrapper r22, int r23, java.lang.String[] r24) {
        /*
            Method dump skipped, instructions count: 313
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.music.store.Store.replaceSuggestedSeeds(com.google.android.music.store.DatabaseWrapper, int, java.lang.String[]):void");
    }

    /* JADX WARN: Not initialized variable reg: 17, insn: 0x00f8: MOVE  (r7 I:??[OBJECT, ARRAY]) = (r17 I:??[OBJECT, ARRAY]), block:B:39:0x00f8 */
    public long createFollowedSharedPlaylist(Account account, String playlistName, String playlistDescription, String playlistOwnerName, String shareToken, String artUrl, String ownerProfilePhotoUrl, String editorArtwork, List<SyncablePlaylistEntry> entries) {
        DatabaseWrapper databaseWrapper;
        boolean z;
        long listIdByShareToken = 0L;
        DatabaseWrapper databaseWrapper2 = null;
        if (entries == null || entries.isEmpty()) {
            Log.w("MusicStore", "Missing playlist entries");
            return 0L;
        }
        int computeAccountHash = computeAccountHash(account);
        DatabaseWrapper beginWriteTxn = beginWriteTxn();
        try {
            listIdByShareToken = getListIdByShareToken(beginWriteTxn, shareToken);
        } catch (Throwable th) {
            th = th;
            databaseWrapper = beginWriteTxn;
        }
        try {
            if (listIdByShareToken == -1) {
                listIdByShareToken = this.mPlayListDatabaseRepository.createPlayList(beginWriteTxn, computeAccountHash, playlistName, playlistDescription, playlistOwnerName, 71, shareToken, artUrl, ownerProfilePhotoUrl, editorArtwork).getId();
                if (listIdByShareToken <= 0) {
                    StringBuilder sb = new StringBuilder(String.valueOf(shareToken).length() + 71);
                    sb.append("Couldn't find ShareToken: ");
                    sb.append(shareToken);
                    sb.append(" in Lists table, but couldn't create new list");
                    throw new IllegalStateException(sb.toString());
                }
                databaseWrapper = beginWriteTxn;
                z = false;
            } else {
                String[] strArr = new String[1];
                z = false;
                try {
                    strArr[0] = Long.toString(listIdByShareToken);
                    databaseWrapper = beginWriteTxn;
                } catch (Throwable th) {
                    databaseWrapper = beginWriteTxn;
                    endWriteTxn(databaseWrapper, z);
                    throw th;
                }
                try {
                    databaseWrapper.delete("LISTITEMS", "ListId=?", strArr);
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("ListType", (Integer) 71);
                    databaseWrapper.update("LISTS", contentValues, "Id=?", strArr);
                } catch (Throwable th) {
                    endWriteTxn(databaseWrapper, z);
                    throw th;
                }
            }
            ArrayList arrayList = new ArrayList();
            for (SyncablePlaylistEntry syncablePlaylistEntry : entries) {
                if (!syncablePlaylistEntry.mIsDeleted) {
                    arrayList.add(syncablePlaylistEntry.mTrack);
                }
            }
            boolean appendItemsToSharedPlaylist = this.mPlayListDatabaseRepository.appendItemsToSharedPlaylist(databaseWrapper, listIdByShareToken, 0, computeAccountHash, tryToInsertOrUpdateExternalSongs(databaseWrapper, computeAccountHash, arrayList, z), entries);
            endWriteTxn(databaseWrapper, appendItemsToSharedPlaylist);
            if (appendItemsToSharedPlaylist) {
                getContext().getContentResolver().notifyChange(MusicContent.Playlists.CONTENT_URI, (ContentObserver) null, appendItemsToSharedPlaylist);
                RecentItemsManager.addFollowedPlaylist(getContext(), listIdByShareToken);
            }
            return listIdByShareToken;
        } catch (Throwable th) {
            databaseWrapper = databaseWrapper2;
            z = false;
            endWriteTxn(databaseWrapper, z);
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public long getSharedEntryLastUpdateTimeMs(long playlistId) {
        long j;
        DatabaseWrapper beginRead = beginRead();
        ColumnIndexableCursor columnIndexableCursor = null;
        try {
            columnIndexableCursor = beginRead.rawQuery("SELECT max(_sync_version) AS MAX_TIME FROM LISTITEMS  WHERE ListId=?", new String[]{String.valueOf(playlistId)});
            if (columnIndexableCursor != null && columnIndexableCursor.moveToFirst()) {
                j = columnIndexableCursor.getLong(0) / 1000;
            } else {
                j = 0;
            }
            return j;
        } finally {
            endRead(beginRead);
            IOUtils.safeClose(columnIndexableCursor);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void updateFollowedSharedPlaylistItems(Account account, String shareToken, List<SyncablePlaylistEntry> entries) {
        if (entries == null || entries.isEmpty()) {
            Log.w("MusicStore", "Missing playlist entries");
            return;
        }
        int computeAccountHash = computeAccountHash(account);
        DatabaseWrapper beginWriteTxn = beginWriteTxn();
        try {
            long listIdByShareToken = getListIdByShareToken(beginWriteTxn, shareToken);
            beginWriteTxn.delete("LISTITEMS", "ListId=?", new String[]{Long.toString(listIdByShareToken)});
            ArrayList arrayList = new ArrayList();
            for (SyncablePlaylistEntry syncablePlaylistEntry : entries) {
                if (!syncablePlaylistEntry.mIsDeleted) {
                    arrayList.add(syncablePlaylistEntry.mTrack);
                }
            }
            boolean appendItemsToSharedPlaylist = this.mPlayListDatabaseRepository.appendItemsToSharedPlaylist(beginWriteTxn, listIdByShareToken, 0, computeAccountHash, tryToInsertOrUpdateExternalSongs(beginWriteTxn, computeAccountHash, arrayList, false), entries);
            endWriteTxn(beginWriteTxn, appendItemsToSharedPlaylist);
            if (appendItemsToSharedPlaylist) {
                getContext().getContentResolver().notifyChange(MusicContent.Playlists.CONTENT_URI, (ContentObserver) null, false);
            }
        } catch (Throwable th) {
            endWriteTxn(beginWriteTxn, false);
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public String getShareTokenIfSharedPlaylist(long playlistId) {
        DatabaseWrapper beginRead = beginRead();
        String[] strArr = {String.valueOf(playlistId), String.valueOf(71)};
        ColumnIndexableCursor columnIndexableCursor = null;
        String string = null;
        try {
            ColumnIndexableCursor query = beginRead.query("LISTS", new String[]{"ShareToken"}, "Id=?  AND ListType=?", strArr, (String) null, (String) null, (String) null, (String) null);
            if (query != null) {
                try {
                    if (query.moveToFirst()) {
                        string = query.getString(0);
                    }
                } catch (Throwable th) {
                    th = th;
                    columnIndexableCursor = query;
                    endRead(beginRead);
                    IOUtils.safeClose(columnIndexableCursor);
                    throw th;
                }
            }
            endRead(beginRead);
            IOUtils.safeClose(query);
            return string;
        } catch (Throwable th) {
        }
        throw new AssertionError("Unreachable");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public long getListIdByShareToken(DatabaseWrapper db, String shareToken) {
        long j;
        String[] strArr = {shareToken};
        ColumnIndexableCursor columnIndexableCursor = null;
        try {
            columnIndexableCursor = db.query("LISTS", new String[]{"Id"}, "ShareToken=?", strArr, (String) null, (String) null, (String) null, (String) null);
            if (columnIndexableCursor != null && columnIndexableCursor.moveToFirst()) {
                j = columnIndexableCursor.getLong(0);
            } else {
                j = -1;
            }
            return j;
        } finally {
            IOUtils.safeClose(columnIndexableCursor);
        }
    }

    public long getSoundSearchPlaylistId() {
        DatabaseWrapper beginRead = beginRead();
        try {
            return getSoundSearchPlaylistId(beginRead);
        } finally {
            endRead(beginRead);
        }
    }

    private long getSoundSearchPlaylistId(DatabaseWrapper db) {
        long j;
        ColumnIndexableCursor columnIndexableCursor = null;
        try {
            columnIndexableCursor = db.query("LISTS", new String[]{"Id"}, "ListType=?", new String[]{String.valueOf(80)}, (String) null, (String) null, (String) null, (String) null);
            if (columnIndexableCursor != null && columnIndexableCursor.getCount() > 1) {
                Log.wtf("MusicStore", "SoundSearch playlist should have unique ID");
            }
            if (columnIndexableCursor != null && columnIndexableCursor.moveToFirst()) {
                j = columnIndexableCursor.getLong(0);
            } else {
                j = 0;
            }
            return j;
        } finally {
            IOUtils.safeClose(columnIndexableCursor);
        }
    }

    public Cursor getSoundSearchPlaylistCursor(String[] columns) {
        DatabaseWrapper beginRead = beginRead();
        try {
            return beginRead.query("LISTS LEFT  JOIN KEEPON ON (KEEPON.ListId = LISTS.Id) ", (String[]) null, "ListType=?", new String[]{String.valueOf(80)}, (String) null, (String) null, (String) null);
        } finally {
            endRead(beginRead);
        }
    }

    public void clearSoundSearchPlaylist() {
        DatabaseWrapper beginWriteTxn = beginWriteTxn();
        boolean z = false;
        try {
            long soundSearchPlaylistId = getSoundSearchPlaylistId(beginWriteTxn);
            if (soundSearchPlaylistId != 0) {
                beginWriteTxn.delete("LISTITEMS", "ListId=?", new String[]{Long.toString(soundSearchPlaylistId)});
                z = true;
            }
        } finally {
            endWriteTxn(beginWriteTxn, false);
        }
    }

    public void replacePlaylistItems(Account account, long playlistId, List<SyncablePlaylistEntry> entries) {
        if (playlistId == 0) {
            Log.wtf("MusicStore", "Invalid playlist ID. Playlist ID should not be 0.");
        } else if (entries == null) {
            Log.w("MusicStore", "Missing playlist entries for playlist.");
        } else {
            int computeAccountHash = computeAccountHash(account);
            DatabaseWrapper beginWriteTxn = beginWriteTxn();
            try {
                beginWriteTxn.delete("LISTITEMS", "ListId=?", new String[]{Long.toString(playlistId)});
                ArrayList<Track> arrayList = new ArrayList();
                for (SyncablePlaylistEntry syncablePlaylistEntry : entries) {
                    if (!syncablePlaylistEntry.mIsDeleted) {
                        arrayList.add(syncablePlaylistEntry.mTrack);
                    }
                }
                List<Long> tryToInsertOrUpdateExternalSongs = tryToInsertOrUpdateExternalSongs(beginWriteTxn, computeAccountHash, arrayList, false);
                ArrayList arrayList2 = new ArrayList(arrayList.size());
                for (Track track : arrayList) {
                    String effectiveRemoteId = track.getEffectiveRemoteId();
                    if (effectiveRemoteId != null && effectiveRemoteId.length() > 0) {
                        arrayList2.add(effectiveRemoteId);
                    }
                }
                this.mPlayListDatabaseRepository.appendItemsToTransientPlaylist(beginWriteTxn, playlistId, 0, computeAccountHash, tryToInsertOrUpdateExternalSongs);
                endWriteTxn(beginWriteTxn, true);
                getContext().getContentResolver().notifyChange(MusicContent.CONTENT_URI, (ContentObserver) null, true);
            } catch (Throwable th) {
                endWriteTxn(beginWriteTxn, false);
                throw th;
            }
        }
    }

    long createPlaylistForSuggestedSeed(DatabaseWrapper db, int sourceAccount, String sourceId, String playlistName, List<Track> tracks, String artUrl) throws DataNotFoundException {
        ColumnIndexableCursor columnIndexableCursor;
        String[] strArr = null;
        long j;
        try {
            clearInvalidPlaylistRefsFromSuggestedSeeds(db);
            strArr = new String[]{Integer.toString(sourceAccount), sourceId};
            columnIndexableCursor = db.query("SUGGESTED_SEEDS", new String[]{"SeedListId"}, "SeedSourceAccount=? AND SeedTrackSourceId=?", strArr, (String) null, (String) null, (String) null);
        } catch (Throwable th) {
            th = th;
            columnIndexableCursor = null;
        }
        try {
            if (columnIndexableCursor == null) {
                String valueOf = String.valueOf(sourceId);
                throw new DataNotFoundException(valueOf.length() != 0 ? "Null cursor when quering suggested seed with track id:".concat(valueOf) : new String("Null cursor when quering suggested seed with track id:"));
            } else if (!columnIndexableCursor.moveToFirst()) {
                String valueOf2 = String.valueOf(sourceId);
                throw new DataNotFoundException(valueOf2.length() != 0 ? "Suggested seed is not found. Track Id:".concat(valueOf2) : new String("Suggested seed is not found. Track Id:"));
            } else {
                long j2 = columnIndexableCursor.isNull(0) ? 0L : columnIndexableCursor.getLong(0);
                columnIndexableCursor.close();
                if (j2 != 0) {
                    db.delete("LISTITEMS", "ListId=?", new String[]{Long.toString(j2)});
                    j = j2;
                } else {
                    long id = this.mPlayListDatabaseRepository.createPlayList(db, 0, playlistName, null, null, 50, null, artUrl, null, null).getId();
                    ContentValues contentValues = new ContentValues(1);
                    contentValues.put("SeedListId", Long.valueOf(id));
                    int update = db.update("SUGGESTED_SEEDS", contentValues, "SeedSourceAccount=? AND SeedTrackSourceId=?", strArr);
                    if (update != 1) {
                        StringBuilder sb = new StringBuilder(String.valueOf(sourceId).length() + 53);
                        sb.append("Unexpected number of seeds updated: ");
                        sb.append(update);
                        sb.append(", id: ");
                        sb.append(sourceId);
                        Log.e("MusicStore", sb.toString());
                    }
                    j = id;
                }
                List<Long> tryToInsertOrUpdateExternalSongs = tryToInsertOrUpdateExternalSongs(db, sourceAccount, tracks, false);
                ArrayList arrayList = new ArrayList(tracks.size());
                for (Track track : tracks) {
                    String effectiveRemoteId = track.getEffectiveRemoteId();
                    if (effectiveRemoteId != null && effectiveRemoteId.length() > 0) {
                        arrayList.add(effectiveRemoteId);
                    }
                }
                this.mPlayListDatabaseRepository.appendItemsToTransientPlaylist(db, j, 0, sourceAccount, tryToInsertOrUpdateExternalSongs);
                IOUtils.safeClose(null);
                return j;
            }
        } catch (Throwable th) {
            IOUtils.safeClose(columnIndexableCursor);
            throw th;
        }
    }

    public void removeAllSuggestedMixes() {
        DatabaseWrapper beginWriteTxn = beginWriteTxn();
        try {
            int delete = beginWriteTxn.delete("SUGGESTED_SEEDS", null, null);
            int removeOrphanedSuggestedMixes = removeOrphanedSuggestedMixes(beginWriteTxn);
            if (removeOrphanedSuggestedMixes > 0) {
                deleteOrphanedExternalMusic(beginWriteTxn);
            }
            endWriteTxn(beginWriteTxn, true);
            if (delete > 0 || removeOrphanedSuggestedMixes > 0) {
                notifySuggestedMixChange();
            }
        } catch (Throwable th) {
            endWriteTxn(beginWriteTxn, false);
            throw th;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x009b A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static int removeOrphanedSuggestedMixes(com.google.android.music.store.DatabaseWrapper r11) {
        /*
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = "ListType=50"
            r0.append(r1)
            java.lang.String r1 = " AND "
            r0.append(r1)
            java.lang.String r1 = "Id NOT IN (SELECT SeedListId FROM SUGGESTED_SEEDS WHERE SeedListId NOT NULL)"
            r0.append(r1)
            r1 = 1
            java.lang.String[] r4 = new java.lang.String[r1]
            java.lang.String r2 = "Id"
            r10 = 0
            r4[r10] = r2
            java.lang.String r5 = r0.toString()
            r6 = 0
            java.lang.String r3 = "LISTS"
            r7 = 0
            r8 = 0
            r9 = 0
            r2 = r11
            com.google.android.music.utils.ColumnIndexableCursor r0 = r2.query(r3, r4, r5, r6, r7, r8, r9)
            if (r0 == 0) goto L51
            int r2 = r0.getCount()     // Catch: java.lang.Throwable -> L4c
            if (r2 <= 0) goto L51
            int r2 = r0.getCount()     // Catch: java.lang.Throwable -> L4c
            long[] r2 = new long[r2]     // Catch: java.lang.Throwable -> L4c
            r3 = 0
        L3c:
            boolean r4 = r0.moveToNext()     // Catch: java.lang.Throwable -> L4c
            if (r4 == 0) goto L52
            int r4 = r3 + 1
            long r5 = r0.getLong(r10)     // Catch: java.lang.Throwable -> L4c
            r2[r3] = r5     // Catch: java.lang.Throwable -> L4c
            r3 = r4
            goto L3c
        L4c:
            r11 = move-exception
            com.google.android.music.utils.IOUtils.safeClose(r0)
            throw r11
        L51:
            r2 = 0
        L52:
            com.google.android.music.utils.IOUtils.safeClose(r0)
            if (r2 == 0) goto L9b
            java.lang.String[] r0 = new java.lang.String[r1]
            int r1 = r2.length
            r3 = 0
        L5c:
            if (r3 >= r1) goto L77
            r4 = r2[r3]
            java.lang.String r4 = java.lang.Long.toString(r4)
            r0[r10] = r4
            java.lang.String r4 = "LISTITEMS"
            java.lang.String r5 = "ListId=?"
            r11.delete(r4, r5, r0)
            java.lang.String r4 = "LISTS"
            java.lang.String r5 = "Id=?"
            r11.delete(r4, r5, r0)
            int r3 = r3 + 1
            goto L5c
        L77:
            boolean r11 = com.google.android.music.store.Store.LOGV
            if (r11 == 0) goto L99
            int r11 = r2.length
            r0 = 44
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>(r0)
            java.lang.String r0 = "Removed "
            r1.append(r0)
            r1.append(r11)
            java.lang.String r11 = " orphaned suggested mixes"
            r1.append(r11)
            java.lang.String r11 = r1.toString()
            java.lang.String r0 = "MusicStore"
            com.google.android.music.log.Log.i(r0, r11)
        L99:
            int r11 = r2.length
            return r11
        L9b:
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.music.store.Store.removeOrphanedSuggestedMixes(com.google.android.music.store.DatabaseWrapper):int");
    }

    private static int clearInvalidPlaylistRefsFromSuggestedSeeds(DatabaseWrapper db) {
        ContentValues contentValues = new ContentValues(1);
        contentValues.putNull("SeedListId");
        int update = db.update("SUGGESTED_SEEDS", contentValues, "SeedListId NOT IN (SELECT Id FROM LISTS WHERE ListType=50)", null);
        if (update > 0) {
            StringBuilder sb = new StringBuilder(66);
            sb.append("Cleared ");
            sb.append(update);
            sb.append(" invalid playlist references in suggested seeds");
            Log.w("MusicStore", sb.toString());
        }
        return update;
    }

    public long saveOrTransitionRadioStation(RadioStation radioStation) {
        long j;
        SQLiteStatement compileInsertStatement;
        DatabaseWrapper beginWriteTxn = beginWriteTxn();
        SQLiteStatement sQLiteStatement = null;
        boolean z = true;
        try {
            try {
                RadioStation readEphemeralStation = RadioStation.readEphemeralStation(beginWriteTxn, radioStation.getSeedSourceId(), radioStation.getSeedSourceType());
                if (readEphemeralStation != null) {
                    long id = readEphemeralStation.getId();
                    ContentValues contentValues = new ContentValues(1);
                    contentValues.put("SourceId", radioStation.getSourceId());
                    if (beginWriteTxn.update("RADIO_STATIONS", contentValues, "Id=?", new String[]{String.valueOf(id)}) != 1) {
                        z = false;
                    }
                    j = id;
                    compileInsertStatement = null;
                } else {
                    compileInsertStatement = RadioStation.compileInsertStatement(beginWriteTxn);
                    try {
                        j = radioStation.insert(compileInsertStatement);
                        if (j == -1) {
                            z = false;
                        }
                    } catch (RuntimeException e) {
                        j = -1;
                        e = e;
                        sQLiteStatement = compileInsertStatement;
                        Log.w("MusicStore", String.format("Inserting radio station %s failed: ", radioStation), e);
                        endWriteTxn(beginWriteTxn, false);
                        IOUtils.safeClose(sQLiteStatement);
                        return j;
                    } catch (Throwable th) {
                        th = th;
                        sQLiteStatement = compileInsertStatement;
                        endWriteTxn(beginWriteTxn, false);
                        IOUtils.safeClose(sQLiteStatement);
                        throw th;
                    }
                }
                endWriteTxn(beginWriteTxn, z);
                IOUtils.safeClose(compileInsertStatement);
                if (z) {
                    getContext().getContentResolver().notifyChange(MusicContent.RadioStations.CONTENT_URI, (ContentObserver) null, false);
                    getContext().getContentResolver().notifyChange(MusicContent.Recent.CONTENT_URI, (ContentObserver) null, false);
                }
            } catch (RuntimeException e) {
                j = -1;
            }
            return j;
        } catch (Throwable th) {
        }
        throw new AssertionError("Unreachable");
    }

    public boolean setIsRadioStationInLibrary(long stationId, int addToLibrary) {
        boolean z;
        DatabaseWrapper beginWriteTxn = beginWriteTxn();
        try {
            if (RadioStation.read(beginWriteTxn, stationId) == null) {
                Log.w("MusicStore", "Requested radio is not found");
                return false;
            }
            ContentValues contentValues = new ContentValues(1);
            contentValues.put("IsInLibrary", Integer.valueOf(addToLibrary));
            contentValues.put("_sync_dirty", (Integer) 1);
            if (beginWriteTxn.update("RADIO_STATIONS", contentValues, "Id=?", new String[]{String.valueOf(stationId)}) != 1) {
                z = false;
            } else {
                z = true;
            }
            endWriteTxn(beginWriteTxn, z);
            if (z) {
                getContext().getContentResolver().notifyChange(MusicContent.RadioStations.CONTENT_URI, (ContentObserver) null, true);
                getContext().getContentResolver().notifyChange(MainstageContract.CONTENT_URI, (ContentObserver) null, false);
                getContext().getContentResolver().notifyChange(MusicContent.Recent.CONTENT_URI, (ContentObserver) null, false);
            }
            return z;
        } finally {
            endWriteTxn(beginWriteTxn, false);
        }
    }

    public long createRadioStation(Context context, String name, String seedId, int seedType, String urls, String byline, String contentCategory) {
        Object obj;
        boolean z;
        DatabaseWrapper beginWriteTxn = beginWriteTxn();
        Object obj2 = new Object();
        try {
            obj = obj2;
        } catch (Throwable th) {
            th = th;
            obj = obj2;
        }
        try {
            long addRadioBySeedIdAndType = RadioStation.addRadioBySeedIdAndType(beginWriteTxn, MusicPreferences.getMusicPreferences(context, obj2).getStreamingAccount(), seedId, seedType, name, urls, null, null, null, null, null, byline, contentCategory);
            if (addRadioBySeedIdAndType <= 0) {
                z = false;
            } else {
                z = true;
            }
            endWriteTxn(beginWriteTxn, z);
            MusicPreferences.releaseMusicPreferences(obj);
            return addRadioBySeedIdAndType;
        } catch (Throwable th) {
            endWriteTxn(beginWriteTxn, false);
            MusicPreferences.releaseMusicPreferences(obj);
            throw th;
        }
    }

    public Account getAccountByHash(int hash) throws ProviderException {
        DatabaseWrapper beginRead = beginRead();
        try {
            return ClientSyncStateHelpers.get(beginRead, hash);
        } finally {
            endRead(beginRead);
        }
    }

    public void importMediaStore(Context context, boolean performFullImport) {
        this.mMediaStoreImporter.doImport(context, performFullImport);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void updateAlbumIdSourceText(DatabaseWrapper db) {
        db.execSQL("UPDATE MUSIC SET AlbumIdSourceText=CanonicalAlbum || (CASE WHEN CanonicalAlbumArtist='' OR (AlbumArtistOrigin=? AND CanonicalAlbum!='') THEN '' ELSE  '\u001f' || CanonicalAlbumArtist END)", new String[]{String.valueOf(1)});
    }

    @Override // com.google.android.music.store.BaseStore
    protected int getDatabaseVersionInternal() {
        return getDatabaseVersion();
    }

    public static int getDatabaseVersion() {
        return 146;
    }

    public static void migrateStorageVolumeIds(Context context, DatabaseWrapper db, int startVersion) {
        int i;
        UUID volumeId;
        if (startVersion == -1) {
            return;
        }
        UUID volumeId2 = new CacheLocation(CacheUtils.getInternalMusicCacheDirectory(context), CacheUtils.StorageType.INTERNAL).getVolumeId();
        if (volumeId2 == null) {
            Log.e("MusicStore", "internal volume ID is not available, migration of storage IDs failed");
            return;
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("LocalCopyStorageVolumeId", volumeId2.toString());
        db.update("MUSIC", contentValues, "LocalCopyStorageType=1", null);
        File externalMusicCacheDirectory = CacheUtils.getExternalMusicCacheDirectory(context);
        if (externalMusicCacheDirectory != null && (volumeId = new CacheLocation(externalMusicCacheDirectory, CacheUtils.StorageType.EXTERNAL).getVolumeId()) != null) {
            ContentValues contentValues2 = new ContentValues();
            contentValues2.put("LocalCopyStorageVolumeId", volumeId.toString());
            db.update("MUSIC", contentValues2, "LocalCopyStorageType=2 AND LocalCopyStorageVolumeId IS NULL", null);
        }
        ColumnIndexableCursor query = db.query("MUSIC", new String[]{"count(1)"}, "LocalCopyType IN (200,100) AND LocalCopyStorageVolumeId IS NULL", (String[]) null, (String) null, (String) null, (String) null);
        if (query != null && query.moveToFirst() && (i = query.getInt(0)) > 0) {
            Log.w("MusicStore", String.format("Migrating local copies to volume IDs complete, however %d rows remain without volume IDs", Integer.valueOf(i)));
        }
        IOUtils.safeClose(query);
    }

    public void setCloudQueue(DatabaseWrapper db, CloudQueueFlatQueueJson queue, int sourceAccount) {
        db.delete("CLOUD_QUEUE_ITEMS", null, null);
        db.delete("CLOUD_QUEUE_CONTAINERS", null, null);
        addItemsFromCloudQueue(db, queue.mVersion.longValue(), queue.mItems, addTracksFromCloudQueue(db, sourceAccount, queue.mTracks), addContainersFromCloudQueue(db, sourceAccount, queue.mContainers), queue.mSettings, queue.mItemIdsInUnshuffledOrder, queue.mItemIdsInShuffledOrder);
    }

    private Map<String, Long> addTracksFromCloudQueue(DatabaseWrapper db, int sourceAccount, List<TrackJson> cloudQueueTracks) {
        List<Track> tracksFromCloudQueue = getTracksFromCloudQueue(cloudQueueTracks);
        List<Long> tryToInsertOrUpdateExternalSongs = tryToInsertOrUpdateExternalSongs(db, sourceAccount, tracksFromCloudQueue, false);
        HashMap newHashMap = Maps.newHashMap();
        if (tracksFromCloudQueue.size() != tryToInsertOrUpdateExternalSongs.size()) {
            int size = tracksFromCloudQueue.size();
            int size2 = tryToInsertOrUpdateExternalSongs.size();
            StringBuilder sb = new StringBuilder(110);
            sb.append("Expected track length to be the same as the track id length, but they were not: ");
            sb.append(size);
            sb.append(" versus ");
            sb.append(size2);
            Log.e("MusicStore", sb.toString());
        }
        for (int i = 0; i < tryToInsertOrUpdateExternalSongs.size(); i++) {
            newHashMap.put(tracksFromCloudQueue.get(i).getEffectiveRemoteId(), tryToInsertOrUpdateExternalSongs.get(i));
        }
        return newHashMap;
    }

    private Map<String, Long> addContainersFromCloudQueue(DatabaseWrapper db, int sourceAccount, List<CloudQueueContainerJson> containers) {
        HashMap newHashMap = Maps.newHashMap();
        ColumnIndexableCursor query = db.query("CLOUD_QUEUE_CONTAINERS", new String[]{"CloudQueueId", "Id"}, (String) null, (String[]) null, (String) null, (String) null, (String) null);
        if (query != null) {
            while (query.moveToNext()) {
                try {
                    newHashMap.put(query.getString(0), Long.valueOf(query.getLong(1)));
                } catch (Throwable th) {
                    IOUtils.safeClose(query);
                    throw th;
                }
            }
        }
        IOUtils.safeClose(query);
        SQLiteStatement compileUpdateStatement = QueueContainer.compileUpdateStatement(db, true);
        SQLiteStatement compileInsertStatement = QueueContainer.compileInsertStatement(db, true);
        try {
            for (CloudQueueContainerJson cloudQueueContainerJson : containers) {
                if (cloudQueueContainerJson == null) {
                    String valueOf = String.valueOf(containers);
                    StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 79);
                    sb.append("Got a null container in container list, so skipping it. Full container list is ");
                    sb.append(valueOf);
                    Log.w("MusicStore", sb.toString());
                } else {
                    ContainerDescriptor convertCloudQueueContainerJsonToContainerDescriptor = convertCloudQueueContainerJsonToContainerDescriptor(db, sourceAccount, cloudQueueContainerJson);
                    QueueContainer queueContainer = new QueueContainer();
                    queueContainer.setTracksContainerId(convertCloudQueueContainerJsonToContainerDescriptor.getLocalId());
                    queueContainer.setCloudQueueId(cloudQueueContainerJson.mKey);
                    queueContainer.setName(convertCloudQueueContainerJsonToContainerDescriptor.getName());
                    queueContainer.setType(convertCloudQueueContainerJsonToContainerDescriptor.getType().getDBValue());
                    queueContainer.setIsSevered(cloudQueueContainerJson.mSevered ? 1 : 0);
                    queueContainer.setCloudQueueVersion(cloudQueueContainerJson.mVersion);
                    queueContainer.setExtId(convertCloudQueueContainerJsonToContainerDescriptor.getExternalId());
                    queueContainer.setExtData(convertCloudQueueContainerJsonToContainerDescriptor.getExternalData());
                    if (newHashMap.containsKey(cloudQueueContainerJson.mKey)) {
                        queueContainer.setId(((Long) newHashMap.get(cloudQueueContainerJson.mKey)).longValue());
                        queueContainer.update(compileUpdateStatement);
                    } else {
                        newHashMap.put(cloudQueueContainerJson.mKey, Long.valueOf(queueContainer.insert(compileInsertStatement)));
                    }
                }
            }
            return newHashMap;
        } finally {
            IOUtils.safeClose(compileUpdateStatement);
            IOUtils.safeClose(compileInsertStatement);
        }
    }

    private ContainerDescriptor convertCloudQueueContainerJsonToContainerDescriptor(DatabaseWrapper db, int sourceAccount, CloudQueueContainerJson container) {
        switch (container.mType) {
            case 0:
                return ContainerDescriptor.newUnknownContainerDescriptor();
            case 1:
                if (container.mReference == null || TextUtils.isEmpty(container.mReference.mPlaylistShareToken)) {
                    return ContainerDescriptor.newUnvalidatedDescriptor(ContainerDescriptor.Type.PLAYLIST, 42L, container.mName, null, null);
                }
                return ContainerDescriptor.newPlaylistDescriptor(getListIdByShareToken(db, container.mReference.mPlaylistShareToken), container.mName);
            case 2:
                if (container.mReference == null || TextUtils.isEmpty(container.mReference.mPlaylistShareToken)) {
                    String valueOf = String.valueOf(container);
                    StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 51);
                    sb.append("Missing a playlist share token for shared playlist ");
                    sb.append(valueOf);
                    Log.e("MusicStore", sb.toString());
                    return ContainerDescriptor.newUnknownContainerDescriptor();
                }
                return ContainerDescriptor.newSharedWithMePlaylistDescriptor(container.mReference.mPlaylistShareToken, container.mName, null);
            case 3:
                return ContainerDescriptor.newAutoPlaylistDescriptor(ContainerDescriptor.Type.THUMBS_UP_PLAYLIST, container.mName);
            case 4:
                return ContainerDescriptor.newAutoPlaylistDescriptor(ContainerDescriptor.Type.RECENTLY_ADDED_PLAYLIST, container.mName);
            case 5:
                return ContainerDescriptor.newAutoPlaylistDescriptor(ContainerDescriptor.Type.STORE_PLAYLIST, container.mName);
            case 6:
            case 7:
            case 8:
                return ContainerDescriptor.newUnvalidatedDescriptor(ContainerDescriptor.Type.UNKNOWN, 42L, container.mName, null, null);
            case 9:
                if (container.mReference == null || container.mReference.mAlbumReference == null) {
                    String valueOf2 = String.valueOf(container);
                    StringBuilder sb2 = new StringBuilder(String.valueOf(valueOf2).length() + 47);
                    sb2.append("Missing an album reference for album container ");
                    sb2.append(valueOf2);
                    Log.e("MusicStore", sb2.toString());
                    return ContainerDescriptor.newUnknownContainerDescriptor();
                }
                long calculateAlbumId = MusicFile.calculateAlbumId(container.mReference.mAlbumReference.mTitle, container.mReference.mAlbumReference.mArtist, false);
                if (TextUtils.isEmpty(container.mReference.mAlbumReference.mMetajamCompactKey)) {
                    return ContainerDescriptor.newAlbumDescriptor(calculateAlbumId, container.mName);
                }
                return ContainerDescriptor.newNautilusAlbumDescriptor(calculateAlbumId, container.mReference.mAlbumReference.mMetajamCompactKey, container.mName);
            case 10:
                return ContainerDescriptor.newAutoPlaylistDescriptor(ContainerDescriptor.Type.ALL_SONGS_MY_LIBRARY, container.mName);
            case 11:
                if (container.mReference == null || container.mReference.mArtistReference == null) {
                    String valueOf3 = String.valueOf(container);
                    StringBuilder sb3 = new StringBuilder(String.valueOf(valueOf3).length() + 49);
                    sb3.append("Missing an artist reference for artist container ");
                    sb3.append(valueOf3);
                    Log.e("MusicStore", sb3.toString());
                    return ContainerDescriptor.newUnknownContainerDescriptor();
                } else if (TextUtils.isEmpty(container.mReference.mArtistReference.mMetajamCompactKey)) {
                    return ContainerDescriptor.newArtistDescriptor(getArtistIdFromArtistName(db, container.mReference.mArtistReference.mName), container.mReference.mArtistReference.mName);
                } else {
                    return ContainerDescriptor.newArtistShuffleDescriptor(container.mReference.mArtistReference.mMetajamCompactKey, container.mReference.mArtistReference.mName);
                }
            case 12:
                if (container.mReference == null || container.mReference.mArtistReference == null || TextUtils.isEmpty(container.mReference.mArtistReference.mMetajamCompactKey)) {
                    String valueOf4 = String.valueOf(container);
                    StringBuilder sb4 = new StringBuilder(String.valueOf(valueOf4).length() + 49);
                    sb4.append("Missing an artist reference for artist container ");
                    sb4.append(valueOf4);
                    Log.e("MusicStore", sb4.toString());
                    return ContainerDescriptor.newUnknownContainerDescriptor();
                }
                return ContainerDescriptor.newTopSongsArtistDescriptor(container.mReference.mArtistReference.mMetajamCompactKey, container.mReference.mArtistReference.mName);
            case 13:
                if (container.mReference == null || container.mReference.mArtistReference == null) {
                    String valueOf5 = String.valueOf(container);
                    StringBuilder sb5 = new StringBuilder(String.valueOf(valueOf5).length() + 49);
                    sb5.append("Missing an artist reference for artist container ");
                    sb5.append(valueOf5);
                    Log.e("MusicStore", sb5.toString());
                    return ContainerDescriptor.newUnknownContainerDescriptor();
                }
                return ContainerDescriptor.newArtistShuffleDescriptor(container.mReference.mArtistReference.mMetajamCompactKey, container.mReference.mArtistReference.mName);
            case 14:
                if (container.mReference == null || container.mReference.mRadioReference == null) {
                    String valueOf6 = String.valueOf(container);
                    StringBuilder sb6 = new StringBuilder(String.valueOf(valueOf6).length() + 46);
                    sb6.append("Missing a radio reference for radio container ");
                    sb6.append(valueOf6);
                    Log.e("MusicStore", sb6.toString());
                    return ContainerDescriptor.newUnknownContainerDescriptor();
                }
                List<CloudQueueRadioSeedJson> list = container.mReference.mRadioReference.mSeeds;
                if (list != null && !list.isEmpty() && list.get(0).mSeedType.equals(String.valueOf(6))) {
                    return ContainerDescriptor.newLuckyRadioDescriptor();
                }
                long localIdFromRadioReference = getLocalIdFromRadioReference(db, sourceAccount, container.mReference.mRadioReference);
                if (localIdFromRadioReference == -1) {
                    Log.e("MusicStore", "Couldn't find radio station in local tables, falling back to unknown");
                    return ContainerDescriptor.newUnknownContainerDescriptor();
                }
                SeedSourceInfo seedSourceInfoFromRadioReference = getSeedSourceInfoFromRadioReference(container.mReference.mRadioReference);
                return ContainerDescriptor.newRadioDescriptor(localIdFromRadioReference, seedSourceInfoFromRadioReference != null ? seedSourceInfoFromRadioReference.getSeedSourceId() : null, container.mName);
            case 15:
                if (container.mReference == null || container.mReference.mGenreReference == null) {
                    String valueOf7 = String.valueOf(container);
                    StringBuilder sb7 = new StringBuilder(String.valueOf(valueOf7).length() + 46);
                    sb7.append("Missing a genre reference for genre container ");
                    sb7.append(valueOf7);
                    Log.e("MusicStore", sb7.toString());
                    return ContainerDescriptor.newUnknownContainerDescriptor();
                }
                try {
                    return ContainerDescriptor.newAllSongsInGenreDescriptor(Long.parseLong(container.mReference.mGenreReference.mId), container.mReference.mGenreReference.mName);
                } catch (NumberFormatException e) {
                    String str = container.mReference.mGenreReference.mId;
                    StringBuilder sb8 = new StringBuilder(String.valueOf(str).length() + 72);
                    sb8.append("Couldn't parse genre ID ");
                    sb8.append(str);
                    sb8.append(" to a long, falling back to an unknown container");
                    Log.e("MusicStore", sb8.toString());
                    return ContainerDescriptor.newUnknownContainerDescriptor();
                }
            case 16:
                if (container.mReference == null || container.mReference.mGenreReference == null) {
                    String valueOf8 = String.valueOf(container);
                    StringBuilder sb9 = new StringBuilder(String.valueOf(valueOf8).length() + 46);
                    sb9.append("Missing a genre reference for genre container ");
                    sb9.append(valueOf8);
                    Log.e("MusicStore", sb9.toString());
                    return ContainerDescriptor.newUnknownContainerDescriptor();
                }
                return ContainerDescriptor.newTopSongsGenreDescriptor(container.mReference.mGenreReference.mId, container.mReference.mGenreReference.mName);
            case 17:
                return ContainerDescriptor.newTopSongsInAllAccessDescriptor();
            case 18:
                if (container.mReference == null) {
                    String valueOf9 = String.valueOf(container);
                    StringBuilder sb10 = new StringBuilder(String.valueOf(valueOf9).length() + 98);
                    sb10.append("No container reference present for search results container ");
                    sb10.append(valueOf9);
                    sb10.append(", falling back to an unknown container");
                    Log.w("MusicStore", sb10.toString());
                    return ContainerDescriptor.newUnknownContainerDescriptor();
                } else if (container.mReference.mTrackReference == null || TextUtils.isEmpty(container.mReference.mTrackReference.mMetajamCompactKey)) {
                    String valueOf10 = String.valueOf(container);
                    StringBuilder sb11 = new StringBuilder(String.valueOf(valueOf10).length() + 100);
                    sb11.append("No track metajam key present for search results container ");
                    sb11.append(valueOf10);
                    sb11.append(", falling back to an unvalidated container");
                    Log.w("MusicStore", sb11.toString());
                    return ContainerDescriptor.newUnvalidatedDescriptor(ContainerDescriptor.Type.SEARCH_RESULTS, 42L, container.mName, null, null);
                } else {
                    return ContainerDescriptor.newSearchResultsDescriptor(container.mReference.mTrackReference.mMetajamCompactKey, container.mName);
                }
            case 19:
                if (container.mReference == null || container.mReference.mTrackReference == null) {
                    String valueOf11 = String.valueOf(container);
                    StringBuilder sb12 = new StringBuilder(String.valueOf(valueOf11).length() + 52);
                    sb12.append("Missing a track reference for single song container ");
                    sb12.append(valueOf11);
                    Log.e("MusicStore", sb12.toString());
                    return ContainerDescriptor.newUnknownContainerDescriptor();
                } else if (TextUtils.isEmpty(container.mReference.mTrackReference.mMetajamCompactKey)) {
                    return ContainerDescriptor.newSingleSongDescriptor(getTrackIdFromLockerId(db, container.mReference.mTrackReference.mId), container.mReference.mTrackReference.mMetajamCompactKey);
                } else {
                    return ContainerDescriptor.newNautilusSingleSongDescriptor(container.mReference.mTrackReference.mMetajamCompactKey, container.mName);
                }
            case 20:
                if (container.mReference == null || container.mReference.mPodcastReference == null || TextUtils.isEmpty(container.mReference.mPodcastReference.mEpisodeId)) {
                    String valueOf12 = String.valueOf(container);
                    StringBuilder sb13 = new StringBuilder(String.valueOf(valueOf12).length() + 108);
                    sb13.append("No complete container reference present for podcast episode container ");
                    sb13.append(valueOf12);
                    sb13.append(", falling back to an unknown container");
                    Log.w("MusicStore", sb13.toString());
                    return ContainerDescriptor.newUnknownContainerDescriptor();
                }
                return ContainerDescriptor.newSingleEpisodeDescriptor(container.mReference.mPodcastReference.mEpisodeId, container.mName);
            case 21:
                if (container.mReference == null || container.mReference.mPodcastReference == null || TextUtils.isEmpty(container.mReference.mPodcastReference.mSeriesId)) {
                    String valueOf13 = String.valueOf(container);
                    StringBuilder sb14 = new StringBuilder(String.valueOf(valueOf13).length() + 107);
                    sb14.append("No complete container reference present for podcast series container ");
                    sb14.append(valueOf13);
                    sb14.append(", falling back to an unknown container");
                    Log.w("MusicStore", sb14.toString());
                    return ContainerDescriptor.newUnknownContainerDescriptor();
                }
                return ContainerDescriptor.newSeriesDescriptor(container.mReference.mPodcastReference.mSeriesId, container.mName);
            case 22:
                if (container.mReference == null || container.mReference.mPodcastReference == null || TextUtils.isEmpty(container.mReference.mPodcastReference.mPodlistId)) {
                    String valueOf14 = String.valueOf(container);
                    StringBuilder sb15 = new StringBuilder(String.valueOf(valueOf14).length() + 100);
                    sb15.append("No complete container reference present for podlist container ");
                    sb15.append(valueOf14);
                    sb15.append(", falling back to an unknown container");
                    Log.w("MusicStore", sb15.toString());
                    return ContainerDescriptor.newUnknownContainerDescriptor();
                }
                return ContainerDescriptor.newPodlistDescriptor(container.mReference.mPodcastReference.mPodlistId, container.mName);
            default:
                String valueOf15 = String.valueOf(container);
                StringBuilder sb16 = new StringBuilder(String.valueOf(valueOf15).length() + 20);
                sb16.append("Unhandled container ");
                sb16.append(valueOf15);
                Log.e("MusicStore", sb16.toString());
                return ContainerDescriptor.newUnknownContainerDescriptor();
        }
    }

    private long getArtistIdFromArtistName(DatabaseWrapper db, String artistName) {
        return getValueForMusicColumn(db, "ArtistId", "Artist", artistName);
    }

    private long getTrackIdFromLockerId(DatabaseWrapper db, String lockerId) {
        return getValueForMusicColumn(db, "Id", "SourceId", lockerId);
    }

    private long getValueForMusicColumn(DatabaseWrapper db, String columnName, String key, String value) {
        String concat = String.valueOf(key).concat("=?");
        ColumnIndexableCursor query = db.query("MUSIC", new String[]{columnName}, concat, new String[]{value}, (String) null, (String) null, (String) null, TrackJson.MEDIA_TYPE_TRACK);
        if (query != null) {
            try {
                if (query.moveToNext()) {
                    return query.getLong(0);
                }
            } finally {
                IOUtils.safeClose(query);
            }
        }
        IOUtils.safeClose(query);
        StringBuilder sb = new StringBuilder(String.valueOf(columnName).length() + 24 + String.valueOf(concat).length() + String.valueOf(value).length());
        sb.append("Couldn't find ");
        sb.append(columnName);
        sb.append(" where ");
        sb.append(concat);
        sb.append(" = ");
        sb.append(value);
        Log.e("MusicStore", sb.toString());
        return 0L;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public long getLocalIdFromRadioReference(DatabaseWrapper db, int sourceAccount, CloudQueueRadioReferenceJson radioReference) {
        String str = radioReference.mId;
        if (TextUtils.isEmpty(str)) {
            SeedSourceInfo seedSourceInfoFromRadioReference = getSeedSourceInfoFromRadioReference(radioReference);
            if (seedSourceInfoFromRadioReference == null) {
                return -1L;
            }
            return getRadioLocalIdBySeedAndType(seedSourceInfoFromRadioReference.getSeedSourceId(), seedSourceInfoFromRadioReference.getSeedSourceType());
        }
        RadioStation read = RadioStation.read(db, String.valueOf(sourceAccount), str);
        if (read == null) {
            String valueOf = String.valueOf(radioReference);
            StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 120);
            sb.append("Cannot convert radio container to local container because id does not have an entry in the database. Radio reference is ");
            sb.append(valueOf);
            Log.e("MusicStore", sb.toString());
            return -1L;
        }
        return read.getId();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public SeedSourceInfo getSeedSourceInfoFromRadioReference(CloudQueueRadioReferenceJson radioReference) {
        String str = null;
        if (radioReference.mSeeds == null || radioReference.mSeeds.isEmpty()) {
            String valueOf = String.valueOf(radioReference);
            StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 107);
            sb.append("Cannot convert radio container to local container because id and seeds are not present. Radio reference is ");
            sb.append(valueOf);
            Log.e("MusicStore", sb.toString());
            return null;
        }
        CloudQueueRadioSeedJson cloudQueueRadioSeedJson = radioReference.mSeeds.get(0);
        try {
            int parseInt = Integer.parseInt(cloudQueueRadioSeedJson.mSeedType);
            int remoteSeedTypeToSchemaValue = RadioSeed.remoteSeedTypeToSchemaValue(parseInt);
            switch (parseInt) {
                case 0:
                case 6:
                case 7:
                    break;
                case 1:
                    str = cloudQueueRadioSeedJson.mTrackLockerId;
                    break;
                case 2:
                    str = cloudQueueRadioSeedJson.mTrackId;
                    break;
                case 3:
                    str = cloudQueueRadioSeedJson.mArtistId;
                    break;
                case 4:
                    str = cloudQueueRadioSeedJson.mAlbumId;
                    break;
                case 5:
                    str = cloudQueueRadioSeedJson.mGenreId;
                    break;
                case 8:
                    str = cloudQueueRadioSeedJson.mPlaylistShareToken;
                    break;
                case 9:
                    str = cloudQueueRadioSeedJson.mCuratedStationId;
                    break;
                default:
                    String valueOf2 = String.valueOf(cloudQueueRadioSeedJson);
                    StringBuilder sb2 = new StringBuilder(String.valueOf(valueOf2).length() + 88);
                    sb2.append("Cannot convert radio container to local container because seed is missing type. Seed is ");
                    sb2.append(valueOf2);
                    Log.e("MusicStore", sb2.toString());
                    return null;
            }
            return SeedSourceInfo.create(str, remoteSeedTypeToSchemaValue);
        } catch (NumberFormatException e) {
            String valueOf3 = String.valueOf(cloudQueueRadioSeedJson.mSeedType);
            Log.e("MusicStore", valueOf3.length() != 0 ? "Cannot convert radio container to local container because seed type is not an integer. Seed type is ".concat(valueOf3) : new String("Cannot convert radio container to local container because seed type is not an integer. Seed type is "));
            return null;
        }
    }

    private void addItemsFromCloudQueue(DatabaseWrapper db, long version, List<CloudQueueItemJson> items, Map<String, Long> trackMap, Map<String, Long> containerMap, CloudQueuePlaySettingsJson playSettings, List<String> itemIdsInUnshuffledOrder, List<String> itemIdsInShuffledOrder) {
        boolean z;
        Iterator<CloudQueueItemJson> it;
        Map<String, Long> mapCloudQueueItemIdsToInternalIds = mapCloudQueueItemIdsToInternalIds(db);
        SQLiteStatement compileUpdateStatement = QueueItem.compileUpdateStatement(db, true);
        SQLiteStatement compileInsertStatement = QueueItem.compileInsertStatement(db, true);
        boolean z2 = playSettings != null && playSettings.mShuffled;
        try {
            Iterator<CloudQueueItemJson> it2 = items.iterator();
            while (it2.hasNext()) {
                CloudQueueItemJson next = it2.next();
                String str = next.mId;
                String str2 = next.mTrackId == null ? next.mTrackNid : next.mTrackId;
                String str3 = next.mWentryId;
                Long l = trackMap.get(str2);
                if (l == null) {
                    String valueOf = String.valueOf(next);
                    StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 79);
                    sb.append("No local data found for cloud queue item ");
                    sb.append(valueOf);
                    sb.append(", so not adding it to the local queue.");
                    Log.e("MusicStore", sb.toString());
                } else {
                    QueueItem queueItem = new QueueItem();
                    queueItem.reset();
                    queueItem.setQueueContainerId(containerMap.get(next.mContainerKey).longValue());
                    int indexOf = itemIdsInUnshuffledOrder.indexOf(str);
                    if (z2) {
                        z = z2;
                        it = it2;
                        queueItem.setItemOrder(itemIdsInShuffledOrder.indexOf(str));
                    } else {
                        z = z2;
                        it = it2;
                        queueItem.setItemOrder(indexOf);
                    }
                    queueItem.setItemUnshuffledOrder(indexOf);
                    queueItem.setMusicId(l.longValue());
                    queueItem.setState(1);
                    queueItem.setVersion(version);
                    queueItem.setCloudQueueId(str);
                    queueItem.setWentryId(str3);
                    if (mapCloudQueueItemIdsToInternalIds.containsKey(next.mId)) {
                        queueItem.setId(mapCloudQueueItemIdsToInternalIds.get(next.mId).longValue());
                        queueItem.update(compileUpdateStatement);
                    } else {
                        mapCloudQueueItemIdsToInternalIds.put(next.mId, Long.valueOf(queueItem.insert(compileInsertStatement)));
                    }
                    z2 = z;
                    it2 = it;
                }
            }
        } finally {
            IOUtils.safeClose(compileUpdateStatement);
            IOUtils.safeClose(compileInsertStatement);
        }
    }

    private Map<String, Long> mapCloudQueueItemIdsToInternalIds(DatabaseWrapper db) {
        HashMap newHashMap = Maps.newHashMap();
        ColumnIndexableCursor query = db.query("CLOUD_QUEUE_ITEMS", new String[]{"CloudQueueId", "Id"}, (String) null, (String[]) null, (String) null, (String) null, (String) null);
        if (query != null) {
            while (query.moveToNext()) {
                try {
                    newHashMap.put(query.getString(0), Long.valueOf(query.getLong(1)));
                } finally {
                    IOUtils.safeClose(query);
                }
            }
        }
        return newHashMap;
    }

    private List<Track> getTracksFromCloudQueue(List<TrackJson> tracks) {
        ArrayList newArrayList = Lists.newArrayList();
        if (tracks == null) {
            return newArrayList;
        }
        for (TrackJson trackJson : tracks) {
            if (trackJson == null) {
                String valueOf = String.valueOf(tracks);
                StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 73);
                sb.append("Couldn't add track from Cloud Queue because it was null. All tracks are: ");
                sb.append(valueOf);
                Log.e("MusicStore", sb.toString());
            } else {
                newArrayList.add(Track.createTrackFromTrackJson(trackJson));
            }
        }
        return newArrayList;
    }

    public void updateCloudQueue(DatabaseWrapper db, int sourceAccount, long version, boolean shuffleModeChanged, boolean shuffleModeOn, List<String> itemsToDelete, List<CloudQueueItemJson> itemsToUpdate, List<TrackJson> tracksToUpdate, List<CloudQueueContainerJson> containersToUpdate, List<CloudQueueItemOrderingJson> unshuffledItemOrderings, List<CloudQueueItemOrderingJson> shuffledItemOrderings) throws IllegalStateException {
        char c;
        if (LOGV) {
            Log.v("MusicStore", "Updating cloud queue.");
        }
        if (itemsToDelete != null) {
            for (String str : itemsToDelete) {
                if (LOGV) {
                    Log.v("MusicStore", String.format("Deleting item %s from Cloud Queue", str));
                }
                db.delete("CLOUD_QUEUE_ITEMS", "CloudQueueId=?", new String[]{str});
            }
        }
        if (itemsToUpdate == null) {
            c = 1;
        } else if (!itemsToUpdate.isEmpty()) {
            Map<String, Long> addTracksFromCloudQueue = addTracksFromCloudQueue(db, sourceAccount, tracksToUpdate);
            Map<String, Long> addContainersFromCloudQueue = addContainersFromCloudQueue(db, sourceAccount, containersToUpdate);
            HashMap newHashMap = Maps.newHashMap();
            if (shuffleModeOn) {
                if (LOGV) {
                    Log.v("MusicStore", "Shuffle is on, so applying shuffled diffs");
                }
                c = 1;
                applyDiffsFromCloudQueue(db, version, itemsToUpdate, addTracksFromCloudQueue, addContainersFromCloudQueue, shuffledItemOrderings, "ItemOrder", true, false, newHashMap);
                if (LOGV) {
                    Log.v("MusicStore", "Done applying shuffled diffs, now applying unshuffled diffs");
                }
                applyDiffsFromCloudQueue(db, version, itemsToUpdate, addTracksFromCloudQueue, addContainersFromCloudQueue, unshuffledItemOrderings, "ItemUnshuffledOrder", false, true, newHashMap);
            } else {
                c = 1;
                if (LOGV) {
                    Log.v("MusicStore", "Shuffle is off, so applying unshuffled diffs");
                }
                applyDiffsFromCloudQueue(db, version, itemsToUpdate, addTracksFromCloudQueue, addContainersFromCloudQueue, unshuffledItemOrderings, "ItemOrder", true, true, newHashMap);
            }
            if (LOGV) {
                Log.v("MusicStore", "Done applying diffs to local version of Cloud Queue.");
            }
            if (!shuffleModeChanged && !shuffleModeOn) {
                if (LOGV) {
                    Log.v("MusicStore", "Shuffle mode changed back to unshuffled.");
                }
                Object[] objArr = new Object[3];
                objArr[0] = "CLOUD_QUEUE_ITEMS";
                objArr[c] = "ItemOrder";
                objArr[2] = "ItemUnshuffledOrder";
                db.execSQL(String.format("UPDATE %s SET %s=%s", objArr));
                return;
            }
        } else {
            c = 1;
        }
        if (LOGV) {
            Log.v("MusicStore", "No items to update, so done applying diffs.");
        }
        if (!shuffleModeChanged) {
        }
    }

    private void applyDiffsFromCloudQueue(DatabaseWrapper db, long version, List<CloudQueueItemJson> itemsToUpdate, Map<String, Long> trackMap, Map<String, Long> containerMap, List<CloudQueueItemOrderingJson> diffsToApply, String sortColumn, boolean fillInOrder, boolean fillInUnshuffledOrder, Map<String, Long> itemOrderMap) throws IllegalStateException {
        ColumnIndexableCursor columnIndexableCursor;
        String str;
        String str2;
        List<CloudQueueItemOrderingJson> list = diffsToApply;
        int i = 5;
        String str3 = "MusicStore";
        int i2 = 2;
        char c = 0;
        if (LOGV) {
            Log.v("MusicStore", String.format("applyDiffsFromCloudQueue: version %d, sortColumn %s, fillInOrder %b, fillInUnshuffledOrder %b, diffsToApply %s", Long.valueOf(version), sortColumn, Boolean.valueOf(fillInOrder), Boolean.valueOf(fillInUnshuffledOrder), list));
        }
        HashMap newHashMap = Maps.newHashMap();
        ArrayList newArrayList = Lists.newArrayList();
        for (CloudQueueItemJson cloudQueueItemJson : itemsToUpdate) {
            newHashMap.put(cloudQueueItemJson.mId, cloudQueueItemJson);
            newArrayList.add(cloudQueueItemJson.mId);
            if (LOGV) {
                Log.v("MusicStore", String.format("IncomingItemIdsToItemMap added item %s to map to item %s", cloudQueueItemJson.mId, cloudQueueItemJson));
            }
        }
        long j = 0;
        Map<String, Long> mapCloudQueueItemIdsToInternalIds = mapCloudQueueItemIdsToInternalIds(db);
        int i3 = 6;
        char c2 = 1;
        ColumnIndexableCursor query = db.query("CLOUD_QUEUE_ITEMS", new String[]{"Id", "MusicId", "QueueContainerId", "State", "CloudQueueVersion", "CloudQueueId", "ItemOrder", "ItemUnshuffledOrder", "WentryId"}, (String) null, (String[]) null, (String) null, (String) null, sortColumn);
        SQLiteStatement compileUpdateStatement = QueueItem.compileUpdateStatement(db, true);
        SQLiteStatement compileInsertStatement = QueueItem.compileInsertStatement(db, true);
        if (query != null && list != null) {
            try {
                if (!diffsToApply.isEmpty()) {
                    CloudQueueItemOrderingJson cloudQueueItemOrderingJson = list.get(0);
                    String str4 = "";
                    int i4 = 0;
                    while (str4 != null && cloudQueueItemOrderingJson != null) {
                        String str5 = cloudQueueItemOrderingJson.mPrecedingItemId;
                        String str6 = str5 == null ? "" : str5;
                        if (LOGV) {
                            Object[] objArr = new Object[i2];
                            objArr[c] = str4;
                            objArr[c2] = str6;
                            Log.v(str3, String.format("Current item id is %s, looking for item id %s", objArr));
                        }
                        String str7 = str6;
                        ColumnIndexableCursor columnIndexableCursor2 = query;
                        CloudQueueItemOrderingJson cloudQueueItemOrderingJson2 = cloudQueueItemOrderingJson;
                        String str8 = str3;
                        try {
                            long shiftItemsUntilDiffPrecedingItemIsFound = shiftItemsUntilDiffPrecedingItemIsFound(db, str4, str6, fillInOrder, fillInUnshuffledOrder, j, columnIndexableCursor2, newArrayList, compileUpdateStatement);
                            if (columnIndexableCursor2.isBeforeFirst() || columnIndexableCursor2.isAfterLast()) {
                                columnIndexableCursor = columnIndexableCursor2;
                            } else {
                                try {
                                    String string = columnIndexableCursor2.getString(i);
                                    if (LOGV) {
                                        StringBuilder sb = new StringBuilder(String.valueOf(string).length() + 36 + String.valueOf(str7).length());
                                        sb.append("Cloud queue id is ");
                                        sb.append(string);
                                        sb.append(", itemIdToFind is ");
                                        str2 = str7;
                                        sb.append(str2);
                                        Log.v(str8, sb.toString());
                                    } else {
                                        str2 = str7;
                                    }
                                    if (string.equals(str2)) {
                                        columnIndexableCursor = columnIndexableCursor2;
                                        try {
                                            insertOrUpdateCloudQueueItem(db, Long.valueOf(columnIndexableCursor2.getLong(0)), Long.valueOf(columnIndexableCursor2.getLong(1)), Long.valueOf(columnIndexableCursor2.getLong(2)), columnIndexableCursor2.getInt(3), Long.valueOf(fillInOrder ? shiftItemsUntilDiffPrecedingItemIsFound : columnIndexableCursor2.getLong(i3)), Long.valueOf(fillInUnshuffledOrder ? shiftItemsUntilDiffPrecedingItemIsFound : columnIndexableCursor2.getLong(7)), Long.valueOf(columnIndexableCursor2.getLong(4)), columnIndexableCursor2.getString(i), columnIndexableCursor2.isNull(8) ? null : columnIndexableCursor2.getString(8), compileUpdateStatement);
                                            shiftItemsUntilDiffPrecedingItemIsFound++;
                                        } catch (Throwable th) {
                                            th = th;
                                            IOUtils.safeClose(compileUpdateStatement);
                                            IOUtils.safeClose(compileInsertStatement);
                                            IOUtils.safeClose(columnIndexableCursor);
                                            throw th;
                                        }
                                    } else {
                                        columnIndexableCursor = columnIndexableCursor2;
                                    }
                                } catch (Throwable th) {
                                    columnIndexableCursor = columnIndexableCursor2;
                                    IOUtils.safeClose(compileUpdateStatement);
                                    IOUtils.safeClose(compileInsertStatement);
                                    IOUtils.safeClose(columnIndexableCursor);
                                    throw th;
                                }
                            }
                            List<CloudQueueItemOrderingJson> list2 = list;
                            str4 = applySingleDiff(db, compileInsertStatement, compileUpdateStatement, newHashMap, cloudQueueItemOrderingJson2, fillInOrder, fillInUnshuffledOrder, shiftItemsUntilDiffPrecedingItemIsFound, itemOrderMap, trackMap, containerMap, version, mapCloudQueueItemIdsToInternalIds);
                            long j2 = shiftItemsUntilDiffPrecedingItemIsFound + 1;
                            int i5 = i4 + 1;
                            cloudQueueItemOrderingJson = i5 < diffsToApply.size() ? list2.get(i5) : null;
                            if (LOGV) {
                                str = str8;
                                Log.v(str, String.format("Current item id is now %s, new diff to apply is %s", str4, cloudQueueItemOrderingJson));
                            } else {
                                str = str8;
                            }
                            list = list2;
                            j = j2;
                            i4 = i5;
                            str3 = str;
                            query = columnIndexableCursor;
                            c = 0;
                            i2 = 2;
                            i = 5;
                            i3 = 6;
                            c2 = 1;
                        } catch (Throwable th) {
                            columnIndexableCursor = columnIndexableCursor2;
                        }
                    }
                    columnIndexableCursor = query;
                    shiftItems(db, compileUpdateStatement, columnIndexableCursor, fillInOrder, fillInUnshuffledOrder, j, newArrayList);
                    IOUtils.safeClose(compileUpdateStatement);
                    IOUtils.safeClose(compileInsertStatement);
                    IOUtils.safeClose(columnIndexableCursor);
                }
            } catch (Throwable th) {
                columnIndexableCursor = query;
            }
        }
        columnIndexableCursor = query;
        IOUtils.safeClose(compileUpdateStatement);
        IOUtils.safeClose(compileInsertStatement);
        IOUtils.safeClose(columnIndexableCursor);
    }

    private long shiftItemsUntilDiffPrecedingItemIsFound(DatabaseWrapper db, String currentItemId, String itemIdToFind, boolean fillInOrder, boolean fillInUnshuffledOrder, long currentItemOrder, Cursor cursor, List<String> diffItemIds, SQLiteStatement statement) {
        String str = currentItemId;
        long j = currentItemOrder;
        while (!str.equals(itemIdToFind)) {
            if (LOGV) {
                Log.v("MusicStore", "No match, advancing cursor.");
            }
            if (!str.equals("") && !diffItemIds.contains(str)) {
                if (LOGV) {
                    Log.v("MusicStore", "Shifting current item down");
                }
                insertOrUpdateCloudQueueItem(db, Long.valueOf(cursor.getLong(0)), Long.valueOf(cursor.getLong(1)), Long.valueOf(cursor.getLong(2)), cursor.getInt(3), Long.valueOf(fillInOrder ? j : cursor.getLong(6)), Long.valueOf(fillInUnshuffledOrder ? j : cursor.getLong(7)), Long.valueOf(cursor.getLong(4)), cursor.getString(5), cursor.isNull(8) ? null : cursor.getString(8), statement);
            }
            if (!cursor.moveToNext()) {
                StringBuilder sb = new StringBuilder(String.valueOf(itemIdToFind).length() + 60);
                sb.append("Can't apply diff because preceding item ");
                sb.append(itemIdToFind);
                sb.append(" isn't in the queue.");
                Log.e("MusicStore", sb.toString());
                throw new IllegalStateException();
            }
            if (!diffItemIds.contains(str)) {
                j++;
            }
            str = cursor.getString(5);
            if (LOGV) {
                Log.v("MusicStore", String.format("Advanced cursor, currentItemId is now %s, looking for item id %s", str, itemIdToFind));
            }
        }
        return j;
    }

    private String applySingleDiff(DatabaseWrapper db, SQLiteStatement insertStatement, SQLiteStatement updateStatement, Map<String, CloudQueueItemJson> incomingItemIdsToItemMap, CloudQueueItemOrderingJson diff, boolean fillInOrder, boolean fillInUnshuffledOrder, long currentItemOrder, Map<String, Long> itemOrderMap, Map<String, Long> trackMap, Map<String, Long> containerMap, long version, Map<String, Long> existingItemIdsToInternalIdMap) {
        Long valueOf;
        CloudQueueItemJson cloudQueueItemJson = incomingItemIdsToItemMap.get(diff.mItemId);
        if (LOGV) {
            String valueOf2 = String.valueOf(cloudQueueItemJson);
            StringBuilder sb = new StringBuilder(String.valueOf(valueOf2).length() + 19);
            sb.append("Applying diff item ");
            sb.append(valueOf2);
            Log.v("MusicStore", sb.toString());
        }
        String str = cloudQueueItemJson.mTrackId == null ? cloudQueueItemJson.mTrackNid : cloudQueueItemJson.mTrackId;
        if (fillInOrder) {
            valueOf = Long.valueOf(currentItemOrder);
            itemOrderMap.put(cloudQueueItemJson.mId, Long.valueOf(currentItemOrder));
            if (LOGV) {
                Log.v("MusicStore", String.format("Put item into itemOrderMap with item id %s and item order %s", cloudQueueItemJson.mId, valueOf));
            }
        } else {
            valueOf = Long.valueOf(itemOrderMap.containsKey(cloudQueueItemJson.mId) ? itemOrderMap.get(cloudQueueItemJson.mId).longValue() : 0L);
            if (LOGV) {
                Log.v("MusicStore", String.format("Got item from itemOrderMap with item id %s and item order %s", cloudQueueItemJson.mId, valueOf));
            }
        }
        Long valueOf3 = Long.valueOf(fillInUnshuffledOrder ? currentItemOrder : 1000L);
        Long l = existingItemIdsToInternalIdMap.get(cloudQueueItemJson.mId);
        long insertOrUpdateCloudQueueItem = insertOrUpdateCloudQueueItem(db, l, trackMap.get(str), containerMap.get(cloudQueueItemJson.mContainerKey), 1, valueOf, valueOf3, Long.valueOf(version), cloudQueueItemJson.mId, cloudQueueItemJson.mWentryId, l == null ? insertStatement : updateStatement);
        if (existingItemIdsToInternalIdMap.get(cloudQueueItemJson.mId) == null) {
            if (LOGV) {
                Log.v("MusicStore", String.format("Updating existing item ids map with new cq id %s, internal id %s", cloudQueueItemJson.mId, Long.valueOf(insertOrUpdateCloudQueueItem)));
            }
            existingItemIdsToInternalIdMap.put(cloudQueueItemJson.mId, Long.valueOf(insertOrUpdateCloudQueueItem));
        }
        return cloudQueueItemJson.mId;
    }

    private long insertOrUpdateCloudQueueItem(DatabaseWrapper db, Long internalId, Long musicId, Long containerId, int state, Long itemOrder, Long itemUnshuffledOrder, Long cloudQueueVersion, String cloudQueueItemId, String wentryId, SQLiteStatement statement) {
        QueueItem queueItem = new QueueItem();
        queueItem.reset();
        queueItem.setQueueContainerId(containerId.longValue());
        queueItem.setItemOrder(itemOrder.longValue());
        queueItem.setItemUnshuffledOrder(itemUnshuffledOrder.longValue());
        queueItem.setMusicId(musicId.longValue());
        queueItem.setState(state);
        queueItem.setVersion(cloudQueueVersion.longValue());
        queueItem.setCloudQueueId(cloudQueueItemId);
        queueItem.setWentryId(wentryId);
        if (internalId == null) {
            long insert = queueItem.insert(statement);
            if (LOGV) {
                Log.v("MusicStore", String.format("Inserting new item with item order %s, itemUnshuffledOrder %s, internal id %d, cloud queue id %s", itemOrder, itemUnshuffledOrder, Long.valueOf(insert), cloudQueueItemId));
            }
            return insert;
        }
        queueItem.setId(internalId.longValue());
        queueItem.update(statement);
        if (LOGV) {
            Log.v("MusicStore", String.format("Updating item with item order %s, itemUnshuffledOrder %s, internal id %d, cloud queue id %s", itemOrder, itemUnshuffledOrder, internalId, cloudQueueItemId));
        }
        return internalId.longValue();
    }

    private void shiftItems(DatabaseWrapper db, SQLiteStatement statement, Cursor cursor, boolean fillInOrder, boolean fillInUnshuffledOrder, long currentItemOrder, List<String> diffItemIds) {
        long j = currentItemOrder;
        while (cursor.moveToNext()) {
            String string = cursor.getString(5);
            if (!string.equals("") && !diffItemIds.contains(string)) {
                if (LOGV) {
                    String valueOf = String.valueOf(string);
                    Log.v("MusicStore", valueOf.length() != 0 ? "Shifting current item down: ".concat(valueOf) : new String("Shifting current item down: "));
                }
                insertOrUpdateCloudQueueItem(db, Long.valueOf(cursor.getLong(0)), Long.valueOf(cursor.getLong(1)), Long.valueOf(cursor.getLong(2)), cursor.getInt(3), Long.valueOf(fillInOrder ? j : cursor.getLong(6)), Long.valueOf(fillInUnshuffledOrder ? j : cursor.getLong(7)), Long.valueOf(cursor.getLong(4)), cursor.getString(5), cursor.isNull(8) ? null : cursor.getString(8), statement);
                j++;
            }
        }
    }

    public long getCurrentCloudQueueVersion() {
        DatabaseWrapper beginRead = beginRead();
        try {
            return getCurrentCloudQueueVersion(beginRead);
        } finally {
            endRead(beginRead);
        }
    }

    public long getCurrentCloudQueueVersion(DatabaseWrapper db) {
        ColumnIndexableCursor query = db.query("CLOUD_QUEUE", new String[]{"Version"}, (String) null, (String[]) null, (String) null, (String) null, (String) null);
        if (query != null) {
            try {
                if (query.moveToNext()) {
                    long j = query.getLong(0);
                    if (LOGV) {
                        StringBuilder sb = new StringBuilder(56);
                        sb.append("Cloud Queue is currently at version ");
                        sb.append(j);
                        Log.d("MusicStore", sb.toString());
                    }
                    return j;
                }
            } finally {
                IOUtils.safeClose(query);
            }
        }
        IOUtils.safeClose(query);
        Log.i("MusicStore", "Couldn't find a version set for the Cloud Queue");
        return 0L;
    }

    public void setLatestCloudQueueVersion(DatabaseWrapper db, long version) {
        if (LOGV) {
            StringBuilder sb = new StringBuilder(61);
            sb.append("Updating Cloud Queue metadata to version ");
            sb.append(version);
            Log.d("MusicStore", sb.toString());
        }
        ColumnIndexableCursor query = db.query("CLOUD_QUEUE", new String[]{"RepeatMode", "ShuffleMode"}, (String) null, (String[]) null, (String) null, (String) null, (String) null);
        int i = 0;
        int i2 = 0;
        if (query != null) {
            while (query.moveToNext()) {
                try {
                    i = query.getInt(0);
                    i2 = query.getInt(1);
                } catch (Throwable th) {
                    IOUtils.safeClose(query);
                    throw th;
                }
            }
        }
        IOUtils.safeClose(query);
        CloudQueue.update(db, version, i, i2);
    }

    public List<CloudQueueItemJson> getCloudQueueItems(DatabaseWrapper db, long minimumVersion, long minimumPosition, Long numberOfItems) {
        String str;
        String str2;
        HashMap newHashMap = Maps.newHashMap();
        String[] strArr = {"CLOUD_QUEUE_ITEMS.CloudQueueId", "CLOUD_QUEUE_CONTAINERS.CloudQueueId", "SourceId", "Nid", "CLOUD_QUEUE_ITEMS.WentryId"};
        StringBuilder sb = new StringBuilder(59);
        sb.append("CLOUD_QUEUE_ITEMS.CloudQueueVersion >= ");
        sb.append(minimumVersion);
        ColumnIndexableCursor query = db.query("CLOUD_QUEUE_ITEMS JOIN MUSIC ON CLOUD_QUEUE_ITEMS.MusicId = MUSIC.Id JOIN CLOUD_QUEUE_CONTAINERS ON CLOUD_QUEUE_ITEMS.QueueContainerId = CLOUD_QUEUE_CONTAINERS.Id", strArr, sb.toString(), (String[]) null, (String) null, (String) null, (String) null, numberOfItems == null ? null : numberOfItems.toString());
        long j = 0;
        if (query != null) {
            while (query.moveToNext()) {
                try {
                    CloudQueueItemJson cloudQueueItemJson = new CloudQueueItemJson();
                    String string = query.getString(0);
                    String string2 = query.getString(1);
                    String string3 = query.getString(2);
                    if (query.isNull(3)) {
                        str = null;
                    } else {
                        str = query.getString(3);
                    }
                    if (query.isNull(4)) {
                        str2 = null;
                    } else {
                        str2 = query.getString(4);
                    }
                    cloudQueueItemJson.mId = string;
                    cloudQueueItemJson.mContainerKey = string2;
                    if (!string3.equals(str)) {
                        cloudQueueItemJson.mTrackId = string3;
                    }
                    if (TextUtils.isEmpty(cloudQueueItemJson.mTrackId)) {
                        cloudQueueItemJson.mTrackNid = str;
                    }
                    if (!TextUtils.isEmpty(str2)) {
                        cloudQueueItemJson.mWentryId = str2;
                    }
                    if (TextUtils.isEmpty(cloudQueueItemJson.mTrackId) && TextUtils.isEmpty(cloudQueueItemJson.mTrackNid)) {
                        String valueOf = String.valueOf(cloudQueueItemJson);
                        StringBuilder sb2 = new StringBuilder(String.valueOf(valueOf).length() + 74);
                        sb2.append("Item is missing both trackId and trackNid, so not sending it up. Item is: ");
                        sb2.append(valueOf);
                        Log.e("MusicStore", sb2.toString());
                        j++;
                    } else {
                        long j2 = 1 + j;
                        if (j >= minimumPosition) {
                            newHashMap.put(string, cloudQueueItemJson);
                        }
                        j = j2;
                    }
                } catch (Throwable th) {
                    IOUtils.safeClose(query);
                    throw th;
                }
            }
        }
        IOUtils.safeClose(query);
        return Lists.newArrayList(newHashMap.values());
    }

    public List<String> getCloudQueueItemIdsInOrder(DatabaseWrapper db, String columnToSortBy) {
        ArrayList newArrayList = Lists.newArrayList();
        ColumnIndexableCursor query = db.query("CLOUD_QUEUE_ITEMS", new String[]{"CloudQueueId"}, (String) null, (String[]) null, (String) null, (String) null, columnToSortBy);
        if (query != null) {
            while (query.moveToNext()) {
                try {
                    newArrayList.add(query.getString(0));
                } finally {
                    IOUtils.safeClose(query);
                }
            }
        }
        return newArrayList;
    }

    public boolean isCloudQueueInShuffleMode(DatabaseWrapper db) {
        return getCloudQueueShuffleMode(db) != 0;
    }

    public List<CloudQueueContainerJson> getCloudQueueContainers(DatabaseWrapper db, long minimumVersion, Long numberOfItems) {
        HashMap newHashMap = Maps.newHashMap();
        String[] strArr = {"CLOUD_QUEUE_CONTAINERS.CloudQueueId", "ContainerId", PublicContentProviderConstants.Account.TYPE_COLUMN, PublicContentProviderConstants.Account.NAME_COLUMN, "IS_SEVERED", "CLOUD_QUEUE_CONTAINERS.CloudQueueVersion", "ExtId"};
        StringBuilder sb = new StringBuilder(59);
        sb.append("CLOUD_QUEUE_ITEMS.CloudQueueVersion >= ");
        sb.append(minimumVersion);
        ColumnIndexableCursor query = db.query("CLOUD_QUEUE_CONTAINERS JOIN CLOUD_QUEUE_ITEMS ON CLOUD_QUEUE_ITEMS.QueueContainerId = CLOUD_QUEUE_CONTAINERS.Id", strArr, sb.toString(), (String[]) null, (String) null, (String) null, (String) null, numberOfItems == null ? null : numberOfItems.toString());
        if (query != null) {
            while (query.moveToNext()) {
                try {
                    String string = query.getString(0);
                    newHashMap.put(string, getContainerFromLocalData(db, string, query.getInt(2), query.isNull(3) ? null : query.getString(3), query.getLong(1), query.getLong(4), query.getLong(5), query.getString(6)));
                } catch (Throwable th) {
                    IOUtils.safeClose(query);
                    throw th;
                }
            }
        }
        IOUtils.safeClose(query);
        return Lists.newArrayList(newHashMap.values());
    }

    public List<TrackJson> getCloudQueueTracks(DatabaseWrapper db, long minimumVersion, Long numberOfItems) {
        String string;
        String string2;
        String string3;
        String string4;
        String string5;
        String str;
        HashMap newHashMap = Maps.newHashMap();
        int i = 1;
        int i2 = 2;
        int i3 = 3;
        String[] strArr = {"SourceId", "Title", "Album", "AlbumArtist", "Artist", "AlbumArtLocation", "Duration", "Nid", "_sync_version", "StoreAlbumId", "ArtistArtLocation", "TrackType", "TrackNumber", "Domain", "TrackExplicitType"};
        StringBuilder sb = new StringBuilder(41);
        sb.append("CloudQueueVersion >= ");
        sb.append(minimumVersion);
        int i4 = 5;
        ColumnIndexableCursor query = db.query("MUSIC JOIN CLOUD_QUEUE_ITEMS ON CLOUD_QUEUE_ITEMS.MusicId = MUSIC.Id", strArr, sb.toString(), (String[]) null, (String) null, (String) null, (String) null, numberOfItems == null ? null : numberOfItems.toString());
        if (query != null) {
            while (query.moveToNext()) {
                try {
                    String string6 = query.getString(0);
                    String string7 = query.isNull(i) ? null : query.getString(i);
                    String string8 = query.isNull(i2) ? null : query.getString(i2);
                    String string9 = query.isNull(i3) ? null : query.getString(i3);
                    if (query.isNull(4)) {
                        string = null;
                    } else {
                        string = query.getString(4);
                    }
                    String string10 = query.isNull(i4) ? null : query.getString(i4);
                    long j = query.getLong(6);
                    if (query.isNull(7)) {
                        string2 = null;
                    } else {
                        string2 = query.getString(7);
                    }
                    if (query.isNull(8)) {
                        string3 = null;
                    } else {
                        string3 = query.getString(8);
                    }
                    if (query.isNull(9)) {
                        string4 = null;
                    } else {
                        string4 = query.getString(9);
                    }
                    if (query.isNull(10)) {
                        string5 = null;
                    } else {
                        string5 = query.getString(10);
                    }
                    int i5 = query.getInt(11);
                    int i6 = query.getInt(12);
                    int i7 = query.getInt(13);
                    ExplicitType fromSchemaType = ExplicitType.fromSchemaType(query.getInt(14));
                    TrackJson trackJson = new TrackJson();
                    if (!TextUtils.isEmpty(string7)) {
                        trackJson.mTitle = string7;
                    }
                    if (!TextUtils.isEmpty(string8)) {
                        trackJson.mAlbum = string8;
                    }
                    if (!TextUtils.isEmpty(string9)) {
                        trackJson.mAlbumArtist = string9;
                    }
                    if (!TextUtils.isEmpty(string)) {
                        trackJson.mArtist = string;
                    }
                    if (!TextUtils.isEmpty(string10)) {
                        trackJson.mAlbumArtRef = Lists.newArrayList();
                        ImageRefJson imageRefJson = new ImageRefJson();
                        imageRefJson.mUrl = string10;
                        trackJson.mAlbumArtRef.add(imageRefJson);
                    }
                    trackJson.mIsDeleted = false;
                    trackJson.mDurationMillis = j;
                    if (TextUtils.isEmpty(string2)) {
                        str = string2;
                    } else {
                        str = string2;
                        trackJson.mNautilusId = str;
                    }
                    if (!TextUtils.isEmpty(string3)) {
                        try {
                            trackJson.mLastModifiedTimestamp = Long.parseLong(string3);
                        } catch (NumberFormatException e) {
                            if (LOGV) {
                                StringBuilder sb2 = new StringBuilder(String.valueOf(string3).length() + 86 + String.valueOf(string6).length());
                                sb2.append("Unable to parse last modified timestamp for source version ");
                                sb2.append(string3);
                                sb2.append(", for track with source id ");
                                sb2.append(string6);
                                Log.w("MusicStore", sb2.toString());
                            }
                        }
                    }
                    if (!TextUtils.isEmpty(string4)) {
                        trackJson.mAlbumId = string4;
                    }
                    if (!TextUtils.isEmpty(string5)) {
                        trackJson.mArtistArtRef = Lists.newArrayList();
                        ImageRefJson imageRefJson2 = new ImageRefJson();
                        imageRefJson2.mUrl = string5;
                        trackJson.mArtistArtRef.add(imageRefJson2);
                    }
                    trackJson.mTrackExplicitType = fromSchemaType == ExplicitType.UNKNOWN ? ExplicitType.EXPLICIT.getCloudType() : fromSchemaType.getCloudType();
                    trackJson.mTrackType = i5;
                    trackJson.mTrackNumber = i6;
                    if (!string6.equals(str)) {
                        trackJson.mRemoteId = string6;
                    }
                    trackJson.mMediaType = i7 == 6 ? TrackJson.MEDIA_TYPE_PODCAST_EPISODE : TrackJson.MEDIA_TYPE_TRACK;
                    newHashMap.put(string6, trackJson);
                    i = 1;
                    i2 = 2;
                    i3 = 3;
                    i4 = 5;
                } catch (Throwable th) {
                    IOUtils.safeClose(query);
                    throw th;
                }
            }
        }
        IOUtils.safeClose(query);
        return Lists.newArrayList(newHashMap.values());
    }

    private boolean tryToFillInCommuterMixCloudQueueContainer(PlayList playList, CloudQueueContainerJson container) {
        String suggestedRadioSeedId = getSuggestedRadioSeedId(playList.getId());
        if (TextUtils.isEmpty(suggestedRadioSeedId)) {
            return false;
        }
        int suggestedRadioSeedType = RadioStation.getSuggestedRadioSeedType(suggestedRadioSeedId);
        container.mType = 14;
        container.mReference.mRadioReference = new CloudQueueRadioReferenceJson();
        CloudQueueRadioSeedJson cloudQueueRadioSeedJson = new CloudQueueRadioSeedJson();
        int i = 2;
        boolean z = suggestedRadioSeedType == 2;
        if (!z) {
            i = 1;
        }
        cloudQueueRadioSeedJson.mSeedType = String.valueOf(i);
        if (z) {
            cloudQueueRadioSeedJson.mTrackId = suggestedRadioSeedId;
        } else {
            cloudQueueRadioSeedJson.mTrackLockerId = suggestedRadioSeedId;
        }
        container.mReference.mRadioReference.mSeeds = Lists.newArrayList(cloudQueueRadioSeedJson);
        return true;
    }

    private CloudQueueContainerJson getContainerFromLocalData(DatabaseWrapper db, String containerKey, long containerType, String containerName, long containerId, long severed, long version, String extId) {
        CloudQueueContainerJson cloudQueueContainerJson = new CloudQueueContainerJson();
        cloudQueueContainerJson.mType = 0;
        cloudQueueContainerJson.mKey = containerKey;
        if (!TextUtils.isEmpty(containerName)) {
            cloudQueueContainerJson.mName = containerName;
        }
        boolean z = true;
        cloudQueueContainerJson.mSevered = severed != 0;
        cloudQueueContainerJson.mVersion = version;
        cloudQueueContainerJson.mReference = new CloudQueueContainerReferenceJson();
        switch ((int) containerType) {
            case 0:
                cloudQueueContainerJson.mType = 0;
                break;
            case 1:
                PlayList readPlayList = this.mPlayListDatabaseRepository.readPlayList(getContext(), containerId, (PlayList) null);
                if (readPlayList != null) {
                    if (readPlayList.getType() == 50) {
                        if (!tryToFillInCommuterMixCloudQueueContainer(readPlayList, cloudQueueContainerJson)) {
                        }
                    } else if (!TextUtils.isEmpty(readPlayList.getShareToken())) {
                        cloudQueueContainerJson.mType = 1;
                        cloudQueueContainerJson.mReference.mPlaylistShareToken = readPlayList.getShareToken();
                        break;
                    }
                }
                break;
            case 2:
                cloudQueueContainerJson.mType = 3;
                break;
            case 3:
                cloudQueueContainerJson.mType = 4;
                break;
            case 4:
                cloudQueueContainerJson.mType = 5;
                break;
            case 5:
            case 20:
            case 23:
            case 25:
            default:
                StringBuilder sb = new StringBuilder(String.valueOf(containerName).length() + 95 + String.valueOf(extId).length());
                sb.append("Container with type ");
                sb.append(containerType);
                sb.append(", name ");
                sb.append(containerName);
                sb.append(", and extId ");
                sb.append(extId);
                sb.append(" is not a recognized container type.");
                Log.e("MusicStore", sb.toString());
                break;
            case 6:
                if (!TextUtils.isEmpty(extId)) {
                    cloudQueueContainerJson.mType = 2;
                    cloudQueueContainerJson.mReference.mPlaylistShareToken = extId;
                    break;
                }
                break;
            case 7:
                CloudQueueAlbumReferenceJson albumReferenceFromLocalData = getAlbumReferenceFromLocalData(db, containerId, false);
                if (albumReferenceFromLocalData != null) {
                    cloudQueueContainerJson.mType = 9;
                    cloudQueueContainerJson.mReference.mAlbumReference = albumReferenceFromLocalData;
                    break;
                }
                break;
            case 8:
                CloudQueueAlbumReferenceJson albumReferenceFromLocalData2 = getAlbumReferenceFromLocalData(db, containerId, true);
                if (albumReferenceFromLocalData2 != null) {
                    cloudQueueContainerJson.mType = 9;
                    cloudQueueContainerJson.mReference.mAlbumReference = albumReferenceFromLocalData2;
                    break;
                }
                break;
            case 9:
                cloudQueueContainerJson.mType = 11;
                cloudQueueContainerJson.mReference.mArtistReference = new CloudQueueArtistReferenceJson();
                cloudQueueContainerJson.mReference.mArtistReference.mName = containerName;
                break;
            case 10:
                Log.e("MusicStore", "Cannot create Cloud Queue container for Nautilus Artist container");
                break;
            case 11:
                RadioStation read = RadioStation.read(getContext(), containerId);
                if (read != null && !TextUtils.isEmpty(read.getSourceId())) {
                    cloudQueueContainerJson.mType = 14;
                    cloudQueueContainerJson.mReference.mRadioReference = new CloudQueueRadioReferenceJson();
                    cloudQueueContainerJson.mReference.mRadioReference.mId = read.getSourceId();
                    if (TextUtils.isEmpty(cloudQueueContainerJson.mName) && !TextUtils.isEmpty(read.getName())) {
                        cloudQueueContainerJson.mName = read.getName();
                        break;
                    }
                }
                break;
            case 12:
                cloudQueueContainerJson.mType = 14;
                cloudQueueContainerJson.mReference.mRadioReference = new CloudQueueRadioReferenceJson();
                CloudQueueRadioSeedJson cloudQueueRadioSeedJson = new CloudQueueRadioSeedJson();
                cloudQueueRadioSeedJson.mSeedType = String.valueOf(6);
                cloudQueueContainerJson.mReference.mRadioReference.mSeeds = Lists.newArrayList(cloudQueueRadioSeedJson);
                break;
            case 13:
                cloudQueueContainerJson.mType = 10;
                break;
            case 14:
                cloudQueueContainerJson.mType = 15;
                cloudQueueContainerJson.mReference.mGenreReference = new CloudQueueGenreReferenceJson();
                if (!TextUtils.isEmpty(extId)) {
                    cloudQueueContainerJson.mReference.mGenreReference.mId = extId;
                }
                cloudQueueContainerJson.mReference.mGenreReference.mName = containerName;
                break;
            case 15:
                cloudQueueContainerJson.mType = 11;
                cloudQueueContainerJson.mReference.mArtistReference = new CloudQueueArtistReferenceJson();
                if (!TextUtils.isEmpty(extId)) {
                    cloudQueueContainerJson.mReference.mArtistReference.mMetajamCompactKey = extId;
                }
                cloudQueueContainerJson.mReference.mArtistReference.mName = containerName;
                break;
            case 16:
                cloudQueueContainerJson.mType = 12;
                cloudQueueContainerJson.mReference.mArtistReference = new CloudQueueArtistReferenceJson();
                if (!TextUtils.isEmpty(extId)) {
                    cloudQueueContainerJson.mReference.mArtistReference.mMetajamCompactKey = extId;
                }
                cloudQueueContainerJson.mReference.mArtistReference.mName = containerName;
                break;
            case 17:
                cloudQueueContainerJson.mType = 16;
                cloudQueueContainerJson.mReference.mGenreReference = new CloudQueueGenreReferenceJson();
                if (!TextUtils.isEmpty(extId)) {
                    cloudQueueContainerJson.mReference.mGenreReference.mId = extId;
                }
                cloudQueueContainerJson.mReference.mGenreReference.mName = containerName;
                break;
            case 18:
                cloudQueueContainerJson.mType = 17;
                break;
            case 19:
                cloudQueueContainerJson.mType = 18;
                cloudQueueContainerJson.mReference.mTrackReference = new CloudQueueTrackReferenceJson();
                cloudQueueContainerJson.mReference.mTrackReference.mMetajamCompactKey = extId;
                break;
            case 21:
            case 22:
                CloudQueueTrackReferenceJson cloudQueueTrackReferenceJson = new CloudQueueTrackReferenceJson();
                Pair<String, Integer> idAndTypeFromTrackId = getIdAndTypeFromTrackId(db, containerId);
                int intValue = idAndTypeFromTrackId.second.intValue();
                if (intValue == 0 || intValue == 1) {
                    StringBuilder sb2 = new StringBuilder(89);
                    sb2.append("Cannot upload a single unknown or side loaded song, for container id ");
                    sb2.append(containerId);
                    Log.e("MusicStore", sb2.toString());
                    z = false;
                } else if (intValue == 2) {
                    cloudQueueTrackReferenceJson.mId = idAndTypeFromTrackId.first;
                } else if (intValue == 3) {
                    cloudQueueTrackReferenceJson.mMetajamCompactKey = idAndTypeFromTrackId.first;
                } else {
                    StringBuilder sb3 = new StringBuilder(83);
                    sb3.append("Could not find the source type for single song in container id ");
                    sb3.append(containerId);
                    Log.e("MusicStore", sb3.toString());
                    z = false;
                }
                if (z) {
                    cloudQueueContainerJson.mType = 19;
                    cloudQueueContainerJson.mReference.mTrackReference = cloudQueueTrackReferenceJson;
                    break;
                }
                break;
            case 24:
                cloudQueueContainerJson.mType = 21;
                cloudQueueContainerJson.mReference.mPodcastReference = new CloudQueuePodcastReferenceJson();
                cloudQueueContainerJson.mReference.mPodcastReference.mSeriesId = extId;
                break;
            case 26:
                cloudQueueContainerJson.mType = 20;
                cloudQueueContainerJson.mReference.mPodcastReference = new CloudQueuePodcastReferenceJson();
                cloudQueueContainerJson.mReference.mPodcastReference.mEpisodeId = extId;
                break;
            case 27:
                cloudQueueContainerJson.mType = 22;
                cloudQueueContainerJson.mReference.mPodcastReference = new CloudQueuePodcastReferenceJson();
                cloudQueueContainerJson.mReference.mPodcastReference.mPodlistId = extId;
                break;
        }
        return cloudQueueContainerJson;
    }

    private CloudQueueAlbumReferenceJson getAlbumReferenceFromLocalData(DatabaseWrapper db, long containerId, boolean isNautilusAlbum) {
        ColumnIndexableCursor query = db.query("MUSIC", new String[]{"Album", "AlbumArtist", "AlbumArtistOrigin", "StoreAlbumId"}, "AlbumId=?", new String[]{Long.toString(containerId)}, (String) null, (String) null, (String) null);
        CloudQueueAlbumReferenceJson cloudQueueAlbumReferenceJson = null;
        String string = null;
        cloudQueueAlbumReferenceJson = null;
        if (query != null) {
            try {
                if (query.moveToFirst()) {
                    String string2 = query.getString(0);
                    String string3 = query.getString(1);
                    int i = query.getInt(2);
                    if (!query.isNull(3)) {
                        string = query.getString(3);
                    }
                    CloudQueueAlbumReferenceJson cloudQueueAlbumReferenceJson2 = new CloudQueueAlbumReferenceJson();
                    cloudQueueAlbumReferenceJson2.mTitle = string2;
                    if (i != 1) {
                        cloudQueueAlbumReferenceJson2.mArtist = string3;
                    }
                    if (isNautilusAlbum && !TextUtils.isEmpty(string)) {
                        cloudQueueAlbumReferenceJson2.mMetajamCompactKey = string;
                    }
                    cloudQueueAlbumReferenceJson = cloudQueueAlbumReferenceJson2;
                }
            } finally {
                IOUtils.safeClose(query);
            }
        }
        return cloudQueueAlbumReferenceJson;
    }

    private Pair<String, Integer> getIdAndTypeFromTrackId(DatabaseWrapper db, long trackId) {
        int i = 0;
        ColumnIndexableCursor query = db.query("MUSIC", new String[]{"SourceId", "SourceType"}, "Id=? AND SourceAccount!=0", new String[]{String.valueOf(trackId)}, (String) null, (String) null, (String) null, TrackJson.MEDIA_TYPE_TRACK);
        if (query != null) {
            try {
                if (query.moveToNext()) {
                    String string = query.getString(0);
                    if (!query.isNull(1)) {
                        i = query.getInt(1);
                    }
                    return new Pair<>(string, Integer.valueOf(i));
                }
            } finally {
                IOUtils.safeClose(query);
            }
        }
        IOUtils.safeClose(query);
        StringBuilder sb = new StringBuilder(59);
        sb.append("Couldn't find id and type for track id ");
        sb.append(trackId);
        Log.e("MusicStore", sb.toString());
        return new Pair<>(null, 0);
    }

    public List<CloudQueueItemOrderingJson> getCloudQueueItemOrderings(DatabaseWrapper db, long itemVersion, String columnToSortBy) {
        ArrayList newArrayList = Lists.newArrayList();
        ColumnIndexableCursor query = db.query("CLOUD_QUEUE_ITEMS", new String[]{"CloudQueueId", "CloudQueueVersion"}, (String) null, (String[]) null, (String) null, (String) null, columnToSortBy);
        if (query != null) {
            String str = "";
            while (query.moveToNext()) {
                try {
                    String string = query.getString(0);
                    if (itemVersion == query.getLong(1)) {
                        CloudQueueItemOrderingJson cloudQueueItemOrderingJson = new CloudQueueItemOrderingJson();
                        cloudQueueItemOrderingJson.mItemId = string;
                        cloudQueueItemOrderingJson.mPrecedingItemId = str;
                        newArrayList.add(cloudQueueItemOrderingJson);
                    }
                    str = string;
                } finally {
                    IOUtils.safeClose(query);
                }
            }
        }
        return newArrayList;
    }

    public void copyLocalQueueToCloudQueue(DatabaseWrapper db) {
        db.delete("CLOUD_QUEUE_ITEMS", null, null);
        db.delete("CLOUD_QUEUE_CONTAINERS", null, null);
        db.execSQL(String.format("INSERT INTO %s SELECT * FROM %s;", "CLOUD_QUEUE_ITEMS", "QUEUE_ITEMS"));
        db.execSQL(String.format("INSERT INTO %s SELECT * FROM %s;", "CLOUD_QUEUE_CONTAINERS", "QUEUE_CONTAINERS"));
        assignRandomCloudQueueItemIds(db);
    }

    public void copyLocalQueueToCloudQueue() {
        DatabaseWrapper beginWriteTxn = beginWriteTxn();
        try {
            copyLocalQueueToCloudQueue(beginWriteTxn);
            endWriteTxn(beginWriteTxn, true);
        } catch (Throwable th) {
            endWriteTxn(beginWriteTxn, false);
            throw th;
        }
    }

    private void assignRandomCloudQueueItemIds(DatabaseWrapper db) {
        ColumnIndexableCursor query = db.query("CLOUD_QUEUE_ITEMS", new String[]{"Id", "CloudQueueId"}, (String) null, (String[]) null, (String) null, (String) null, (String) null);
        if (query != null) {
            while (query.moveToNext()) {
                try {
                    try {
                        if (query.isNull(0)) {
                            Log.e("MusicStore", "Null queue item id when generating cq item ids");
                        } else if (TextUtils.isEmpty(query.getString(1))) {
                            long j = query.getLong(0);
                            SQLiteStatement compileStatement = db.compileStatement("update CLOUD_QUEUE_ITEMS set CloudQueueId=? where Id=?");
                            compileStatement.bindString(1, UUID.randomUUID().toString());
                            compileStatement.bindLong(2, j);
                            compileStatement.execute();
                        }
                    } catch (SQLException e) {
                        Log.e("MusicStore", "Error generating cq item ids: ", e);
                    }
                } finally {
                    IOUtils.safeClose(query);
                }
            }
        }
    }

    public void copyCloudQueueToLocalQueue() {
        DatabaseWrapper beginWriteTxn = beginWriteTxn();
        try {
            beginWriteTxn.delete("QUEUE_ITEMS", null, null);
            beginWriteTxn.delete("QUEUE_CONTAINERS", null, null);
            beginWriteTxn.execSQL(String.format("INSERT INTO %s SELECT * FROM %s;", "QUEUE_ITEMS", "CLOUD_QUEUE_ITEMS"));
            beginWriteTxn.execSQL(String.format("INSERT INTO %s SELECT * FROM %s;", "QUEUE_CONTAINERS", "CLOUD_QUEUE_CONTAINERS"));
            endWriteTxn(beginWriteTxn, true);
        } catch (Throwable th) {
            endWriteTxn(beginWriteTxn, false);
            throw th;
        }
    }

    public int getCloudQueueShuffleMode(DatabaseWrapper db) {
        return getColumnValueFromCloudQueueTable(db, "ShuffleMode");
    }

    public void setCloudQueueShuffleMode(int shuffleMode) {
        setColumnValueForCloudQueueTable("ShuffleMode", shuffleMode);
    }

    public void setCloudQueueShuffleMode(DatabaseWrapper db, int shuffleMode) {
        setColumnValueForCloudQueueTable(db, "ShuffleMode", shuffleMode);
    }

    public int getCloudQueueRepeatMode(DatabaseWrapper db) {
        return getColumnValueFromCloudQueueTable(db, "RepeatMode");
    }

    public void setCloudQueueRepeatMode(DatabaseWrapper db, int repeatMode) {
        setColumnValueForCloudQueueTable(db, "RepeatMode", repeatMode);
    }

    private int getColumnValueFromCloudQueueTable(DatabaseWrapper db, String columnName) {
        ColumnIndexableCursor query = db.query("CLOUD_QUEUE", new String[]{columnName}, (String) null, (String[]) null, (String) null, (String) null, (String) null, TrackJson.MEDIA_TYPE_TRACK);
        if (query != null) {
            try {
                if (query.moveToNext()) {
                    return query.getInt(0);
                }
            } finally {
                IOUtils.safeClose(query);
            }
        }
        IOUtils.safeClose(query);
        String valueOf = String.valueOf(columnName);
        Log.e("MusicStore", valueOf.length() != 0 ? "Couldn't find value for column ".concat(valueOf) : new String("Couldn't find value for column "));
        return 0;
    }

    private void setColumnValueForCloudQueueTable(DatabaseWrapper db, String columnName, int value) {
        int i;
        int i2;
        long j;
        if (!LOGV) {
            i = value;
        } else {
            StringBuilder sb = new StringBuilder(String.valueOf(columnName).length() + 49);
            sb.append("Updating Cloud Queue column ");
            sb.append(columnName);
            sb.append(" to value ");
            i = value;
            sb.append(i);
            Log.d("MusicStore", sb.toString());
        }
        int i3 = 0;
        ColumnIndexableCursor query = db.query("CLOUD_QUEUE", new String[]{"Version", "RepeatMode", "ShuffleMode"}, (String) null, (String[]) null, (String) null, (String) null, (String) null);
        if (query == null) {
            i2 = 0;
            j = 0;
        } else {
            int i4 = 0;
            int i5 = 0;
            long j2 = 0;
            while (query.moveToNext()) {
                try {
                    j2 = query.getLong(0);
                    i4 = query.getInt(1);
                    i5 = query.getInt(2);
                } catch (Throwable th) {
                    IOUtils.safeClose(query);
                    throw th;
                }
            }
            i3 = i4;
            i2 = i5;
            j = j2;
        }
        if (columnName.equals("RepeatMode")) {
            i3 = i;
        } else if (columnName.equals("ShuffleMode")) {
            i2 = i;
        } else {
            StringBuilder sb2 = new StringBuilder(String.valueOf(columnName).length() + 74);
            sb2.append("Column to update wasn't repeat or shuffle mode, but was ");
            sb2.append(columnName);
            sb2.append(", so not updating.");
            Log.e("MusicStore", sb2.toString());
        }
        if (LOGV) {
            StringBuilder sb3 = new StringBuilder(103);
            sb3.append("Updating cloud queue to version ");
            sb3.append(j);
            sb3.append(", repeat mode ");
            sb3.append(i3);
            sb3.append(", shuffle mode ");
            sb3.append(i2);
            Log.d("MusicStore", sb3.toString());
        }
        CloudQueue.update(db, j, i3, i2);
        IOUtils.safeClose(query);
    }

    private void setColumnValueForCloudQueueTable(String columnName, int value) {
        DatabaseWrapper beginWriteTxn = beginWriteTxn();
        try {
            setColumnValueForCloudQueueTable(beginWriteTxn, columnName, value);
            endWriteTxn(beginWriteTxn, true);
        } catch (Throwable th) {
            endWriteTxn(beginWriteTxn, false);
            throw th;
        }
    }

    public static String getQueueTableName(boolean isInCloudQueueMode) {
        return isInCloudQueueMode ? "CLOUD_QUEUE_ITEMS" : "QUEUE_ITEMS";
    }

    public static String getQueueItemsMusicCondition(boolean isInCloudQueueMode) {
        return isInCloudQueueMode ? "CLOUD_QUEUE_ITEMS.MusicId=MUSIC.Id" : "QUEUE_ITEMS.MusicId=MUSIC.Id";
    }

    public static String getQueueContainerTableName(boolean isInCloudQueueMode) {
        return isInCloudQueueMode ? "CLOUD_QUEUE_CONTAINERS" : "QUEUE_CONTAINERS";
    }

    @Deprecated
    public boolean insertSeries(int sourceAccount, com.google.android.music.cloudclient.PodcastSeries series) {
        return this.mPodcastSeriesDatabaseRepository.insertSeries(sourceAccount, series);
    }

    @Deprecated
    public boolean updateSeries(int sourceAccount, com.google.android.music.cloudclient.PodcastSeries series) {
        return this.mPodcastSeriesDatabaseRepository.updateSeries(sourceAccount, series);
    }

    @Deprecated
    public List<com.google.android.music.cloudclient.PodcastSeries> getSubscribedAndPinnedSeries() {
        return this.mPodcastSeriesDatabaseRepository.getSubscribedAndPinnedSeries();
    }

    @Deprecated
    public com.google.android.music.cloudclient.PodcastSeries getSeries(String metajamId, boolean retrieveEpisodes, boolean downloadedOnly) {
        return this.mPodcastSeriesDatabaseRepository.getSeries(metajamId, retrieveEpisodes, downloadedOnly);
    }

    @Deprecated
    public com.google.android.music.cloudclient.PodcastEpisode getEpisode(String metajamId) {
        return this.mPodcastEpisodeDatabaseRepository.getByMetajamId(metajamId);
    }

    @Deprecated
    public com.google.android.music.cloudclient.PodcastEpisode getEpisodeByMusicId(Long musicId) {
        return this.mPodcastEpisodeDatabaseRepository.getByMusicId(musicId);
    }

    @Deprecated
    public void updatePlayPosition(Long id, long positionMs) {
        this.mPodcastEpisodeDatabaseRepository.updatePlayPosition(getContext(), id, positionMs);
    }

    @Deprecated
    public boolean updateSeriesNewnessTimestamp(String seriesId) {
        return this.mPodcastSeriesDatabaseRepository.updateSeriesNewnessTimestamp(seriesId);
    }

    @Deprecated
    public boolean updateAllSeriesNewnessTimestamp() {
        return this.mPodcastSeriesDatabaseRepository.updateAllSeriesNewnessTimestamp();
    }
}
