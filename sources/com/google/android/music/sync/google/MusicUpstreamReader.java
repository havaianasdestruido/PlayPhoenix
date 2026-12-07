package com.google.android.music.sync.google;

import android.content.Context;
import android.database.Cursor;
import android.support.v4.util.Pair;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.music.store.BlacklistItem;
import com.google.android.music.store.DatabaseWrapper;
import com.google.android.music.store.MusicFile;
import com.google.android.music.store.MusicFileTombstone;
import com.google.android.music.store.PlayListDatabaseRepository;
import com.google.android.music.store.PodcastSeries;
import com.google.android.music.store.RadioStation;
import com.google.android.music.store.Store;
import com.google.android.music.sync.common.AbstractSyncAdapter;
import com.google.android.music.sync.common.ClosableBlockingQueue;
import com.google.android.music.sync.common.SoftSyncException;
import com.google.android.music.sync.common.UpstreamReader;
import com.google.android.music.sync.google.model.MusicQueueableSyncEntity;
import com.google.android.music.sync.google.model.SyncableBlacklistItem;
import com.google.android.music.sync.google.model.SyncablePlaylistEntry;
import com.google.android.music.sync.google.model.SyncablePodcastSeries;
import com.google.android.music.sync.google.model.SyncableRadioStation;
import com.google.android.music.sync.google.model.Track;
import com.google.android.music.sync.google.model.TrackTombstone;
import com.google.android.music.utils.ColumnIndexableCursor;
import com.google.android.music.utils.DebugUtils;
import com.google.android.music.utils.IOUtils;
import java.io.FileNotFoundException;
import java.util.List;
import java.util.Map;

/* loaded from: classes2.dex */
public class MusicUpstreamReader extends UpstreamReader {
    private final int mAccountId;
    private final boolean mEnableTrackDeletes;
    private final PlayListDatabaseRepository mPlayListDatabaseRepository;
    private final Store mStore;
    private final String mTag;
    private final boolean mUseVerboseLogging;

    public MusicUpstreamReader(AbstractSyncAdapter.UpstreamQueue queue, Context context, Map<String, Object> protocolState, String logTag, boolean enableTrackDeletes) {
        super(queue, logTag);
        this.mTag = logTag;
        this.mStore = Store.getInstance(context);
        this.mUseVerboseLogging = DebugUtils.isLoggable(DebugUtils.MusicTag.SYNC);
        this.mAccountId = ((Integer) Integer.class.cast(protocolState.get("remote_account"))).intValue();
        this.mEnableTrackDeletes = enableTrackDeletes;
        this.mPlayListDatabaseRepository = new PlayListDatabaseRepository(context);
    }

    @Override // com.google.android.music.sync.common.UpstreamReader
    public void fillQueue() throws SoftSyncException {
        int fillQueueWithEntryTombstones = fillQueueWithEntryTombstones();
        if (this.mUseVerboseLogging) {
            String str = this.mTag;
            StringBuilder sb = new StringBuilder(63);
            sb.append("Upstream reader: ");
            sb.append(fillQueueWithEntryTombstones);
            sb.append(" playlist entry tombstone(s) found.");
            Log.v(str, sb.toString());
        }
        int fillQueueWithPlaylistTombstones = fillQueueWithPlaylistTombstones();
        if (this.mUseVerboseLogging) {
            String str2 = this.mTag;
            StringBuilder sb2 = new StringBuilder(57);
            sb2.append("Upstream reader: ");
            sb2.append(fillQueueWithPlaylistTombstones);
            sb2.append(" playlist tombstone(s) found.");
            Log.v(str2, sb2.toString());
        }
        int fillQueueWithTrackChanges = fillQueueWithTrackChanges();
        if (this.mUseVerboseLogging) {
            String str3 = this.mTag;
            StringBuilder sb3 = new StringBuilder(51);
            sb3.append("Upstream reader: ");
            sb3.append(fillQueueWithTrackChanges);
            sb3.append(" track change(s) found.");
            Log.v(str3, sb3.toString());
        }
        int fillQueueWithPlaylistChanges = fillQueueWithPlaylistChanges();
        if (this.mUseVerboseLogging) {
            String str4 = this.mTag;
            StringBuilder sb4 = new StringBuilder(54);
            sb4.append("Upstream reader: ");
            sb4.append(fillQueueWithPlaylistChanges);
            sb4.append(" playlist change(s) found.");
            Log.v(str4, sb4.toString());
        }
        int fillQueueWithEntryChanges = fillQueueWithEntryChanges();
        if (this.mUseVerboseLogging) {
            String str5 = this.mTag;
            StringBuilder sb5 = new StringBuilder(60);
            sb5.append("Upstream reader: ");
            sb5.append(fillQueueWithEntryChanges);
            sb5.append(" playlist entry change(s) found.");
            Log.v(str5, sb5.toString());
        }
        int fillQueueWithRadioStationTombstones = fillQueueWithRadioStationTombstones();
        if (this.mUseVerboseLogging) {
            String str6 = this.mTag;
            StringBuilder sb6 = new StringBuilder(62);
            sb6.append("Upstream reader: ");
            sb6.append(fillQueueWithRadioStationTombstones);
            sb6.append(" radio station tombstone(s) found.");
            Log.v(str6, sb6.toString());
        }
        int fillQueueWithRadioStationChanges = fillQueueWithRadioStationChanges();
        if (this.mUseVerboseLogging) {
            String str7 = this.mTag;
            StringBuilder sb7 = new StringBuilder(49);
            sb7.append("Upstream reader: ");
            sb7.append(fillQueueWithRadioStationChanges);
            sb7.append(" radio station found.");
            Log.v(str7, sb7.toString());
        }
        if (this.mEnableTrackDeletes) {
            int fillQueueWithTrackTombstones = fillQueueWithTrackTombstones();
            if (this.mUseVerboseLogging) {
                String str8 = this.mTag;
                StringBuilder sb8 = new StringBuilder(54);
                sb8.append("Upstream reader: ");
                sb8.append(fillQueueWithTrackTombstones);
                sb8.append(" track tombstone(s) found.");
                Log.v(str8, sb8.toString());
            }
        }
        int fillQueueWithBlacklistItemChanges = fillQueueWithBlacklistItemChanges();
        if (this.mUseVerboseLogging) {
            String str9 = this.mTag;
            StringBuilder sb9 = new StringBuilder(50);
            sb9.append("Upstream reader: ");
            sb9.append(fillQueueWithBlacklistItemChanges);
            sb9.append(" blacklist item found.");
            Log.v(str9, sb9.toString());
        }
        int fillQueueWithPodcastSeriesChanges = fillQueueWithPodcastSeriesChanges();
        if (this.mUseVerboseLogging) {
            String str10 = this.mTag;
            StringBuilder sb10 = new StringBuilder(50);
            sb10.append("Upstream reader: ");
            sb10.append(fillQueueWithPodcastSeriesChanges);
            sb10.append(" podcast series found.");
            Log.v(str10, sb10.toString());
        }
    }

    private int fillQueueWithTrackChanges() throws SoftSyncException {
        DatabaseWrapper beginRead = this.mStore.beginRead();
        int i = 0;
        Cursor cursor = null;
        try {
            cursor = MusicFile.getMusicFilesToSync(beginRead, this.mAccountId);
            if (cursor != null) {
                while (cursor.moveToNext()) {
                    MusicFile musicFile = new MusicFile();
                    musicFile.populateFromFullProjectionCursor(cursor);
                    putItemInQueue(Track.parse(musicFile));
                    i++;
                }
            }
            return i;
        } finally {
            IOUtils.safeClose(cursor);
            this.mStore.endRead(beginRead);
        }
    }

    private boolean putItemInQueue(MusicQueueableSyncEntity item) throws SoftSyncException {
        if (this.mUseVerboseLogging) {
            String str = this.mTag;
            String valueOf = String.valueOf(item.toString());
            Log.v(str, valueOf.length() != 0 ? "Found item: ".concat(valueOf) : new String("Found item: "));
        }
        try {
            this.mQueue.put(item);
            return true;
        } catch (ClosableBlockingQueue.QueueClosedException e) {
            if (this.mUseVerboseLogging) {
                Log.v(this.mTag, "The upstream sender has killed the upstream queue, so there's no point in having the reader continue.");
            }
            throw new SoftSyncException("The upstream sender has killed the upstream queue, so there's no point in having the reader continue.", e);
        } catch (InterruptedException e2) {
            throw new SoftSyncException("Interrupted while putting item into upload queue: ", e2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0035  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private int fillQueueWithPlaylistTombstones() throws com.google.android.music.sync.common.SoftSyncException {
        /*
            r5 = this;
            r0 = 0
            com.google.android.music.store.Store r1 = r5.mStore     // Catch: java.lang.Throwable -> L3d
            com.google.android.music.store.DatabaseWrapper r1 = r1.beginRead()     // Catch: java.lang.Throwable -> L3d
            com.google.android.music.store.PlayListDatabaseRepository r2 = r5.mPlayListDatabaseRepository     // Catch: java.lang.Throwable -> L3b
            android.database.Cursor r0 = r2.getPlaylistTombstones(r1)     // Catch: java.lang.Throwable -> L3b
            r2 = 0
            boolean r3 = r0.moveToFirst()     // Catch: java.lang.Throwable -> L3b
            if (r3 == 0) goto L2d
        L16:
            r3 = 1
            int r2 = r2 + r3
            com.google.android.music.store.PlayListDatabaseRepository r4 = r5.mPlayListDatabaseRepository     // Catch: java.lang.Throwable -> L3b
            com.google.android.music.store.PlayList r4 = r4.populateFromTombstoneProjectionCursor(r0)     // Catch: java.lang.Throwable -> L3b
            com.google.android.music.sync.google.model.SyncablePlaylist r4 = com.google.android.music.sync.google.model.SyncablePlaylist.parse(r4)     // Catch: java.lang.Throwable -> L3b
            r4.mIsDeleted = r3     // Catch: java.lang.Throwable -> L3b
            r5.putItemInQueue(r4)     // Catch: java.lang.Throwable -> L3b
            boolean r3 = r0.moveToNext()     // Catch: java.lang.Throwable -> L3b
            if (r3 != 0) goto L16
        L2d:
        L2e:
            if (r0 == 0) goto L33
            r0.close()
        L33:
            if (r1 == 0) goto L3a
            com.google.android.music.store.Store r0 = r5.mStore
            r0.endRead(r1)
        L3a:
            return r2
        L3b:
            r2 = move-exception
            goto L3f
        L3d:
            r2 = move-exception
            r1 = r0
        L3f:
            if (r0 == 0) goto L44
            r0.close()
        L44:
            if (r1 == 0) goto L4b
            com.google.android.music.store.Store r0 = r5.mStore
            r0.endRead(r1)
        L4b:
            goto L4d
        L4c:
            throw r2
        L4d:
            goto L4c
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.music.sync.google.MusicUpstreamReader.fillQueueWithPlaylistTombstones():int");
    }

    private int fillQueueWithTrackTombstones() throws SoftSyncException {
        List<MusicFileTombstone> musicTombstones = MusicFileTombstone.getMusicTombstones(this.mStore);
        for (MusicFileTombstone musicFileTombstone : musicTombstones) {
            putItemInQueue(TrackTombstone.parse(musicFileTombstone));
        }
        return musicTombstones.size();
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0035  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private int fillQueueWithEntryTombstones() throws com.google.android.music.sync.common.SoftSyncException {
        /*
            r5 = this;
            r0 = 0
            com.google.android.music.store.Store r1 = r5.mStore     // Catch: java.lang.Throwable -> L3d
            com.google.android.music.store.DatabaseWrapper r1 = r1.beginRead()     // Catch: java.lang.Throwable -> L3d
            android.database.Cursor r0 = com.google.android.music.store.PlayListDatabaseRepository.Item.getItemTombstones(r1)     // Catch: java.lang.Throwable -> L3b
            r2 = 0
            boolean r3 = r0.moveToFirst()     // Catch: java.lang.Throwable -> L3b
            if (r3 == 0) goto L2d
        L14:
            r3 = 1
            int r2 = r2 + r3
            com.google.android.music.store.PlayListDatabaseRepository$Item r4 = new com.google.android.music.store.PlayListDatabaseRepository$Item     // Catch: java.lang.Throwable -> L3b
            r4.<init>()     // Catch: java.lang.Throwable -> L3b
            r4.populateFromTombstoneProjectionCursor(r0)     // Catch: java.lang.Throwable -> L3b
            com.google.android.music.sync.google.model.SyncablePlaylistEntry r4 = com.google.android.music.sync.google.model.SyncablePlaylistEntry.parse(r4)     // Catch: java.lang.Throwable -> L3b
            r4.mIsDeleted = r3     // Catch: java.lang.Throwable -> L3b
            r5.putItemInQueue(r4)     // Catch: java.lang.Throwable -> L3b
            boolean r3 = r0.moveToNext()     // Catch: java.lang.Throwable -> L3b
            if (r3 != 0) goto L14
        L2d:
        L2e:
            if (r0 == 0) goto L33
            r0.close()
        L33:
            if (r1 == 0) goto L3a
            com.google.android.music.store.Store r0 = r5.mStore
            r0.endRead(r1)
        L3a:
            return r2
        L3b:
            r2 = move-exception
            goto L3f
        L3d:
            r2 = move-exception
            r1 = r0
        L3f:
            if (r0 == 0) goto L44
            r0.close()
        L44:
            if (r1 == 0) goto L4b
            com.google.android.music.store.Store r0 = r5.mStore
            r0.endRead(r1)
        L4b:
            goto L4d
        L4c:
            throw r2
        L4d:
            goto L4c
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.music.sync.google.MusicUpstreamReader.fillQueueWithEntryTombstones():int");
    }

    private int fillQueueWithRadioStationChanges() throws SoftSyncException {
        DatabaseWrapper databaseWrapper;
        Cursor cursor = null;
        try {
            databaseWrapper = this.mStore.beginRead();
        } catch (Throwable th) {
            th = th;
            databaseWrapper = null;
        }
        try {
            cursor = RadioStation.getRadioStationsToSync(databaseWrapper);
            int i = 0;
            if (cursor != null) {
                while (cursor.moveToNext()) {
                    i++;
                    RadioStation radioStation = new RadioStation();
                    radioStation.populateFromFullProjectionCursor(cursor);
                    SyncableRadioStation parse = SyncableRadioStation.parse(radioStation);
                    if (parse.mName == null) {
                        Log.w(this.mTag, "Found a radio station with no name. Not syncing this change upstream.");
                    } else {
                        putItemInQueue(parse);
                    }
                }
            }
            IOUtils.safeClose(cursor);
            if (databaseWrapper != null) {
                this.mStore.endRead(databaseWrapper);
            }
            return i;
        } catch (Throwable th2) {
            IOUtils.safeClose(cursor);
            if (databaseWrapper != null) {
                this.mStore.endRead(databaseWrapper);
            }
            throw th2;
        }
    }

    private int fillQueueWithRadioStationTombstones() throws SoftSyncException {
        DatabaseWrapper databaseWrapper;
        Cursor cursor = null;
        try {
            databaseWrapper = this.mStore.beginRead();
        } catch (Throwable th) {
            th = th;
            databaseWrapper = null;
        }
        try {
            cursor = RadioStation.getRadioStationTombstones(databaseWrapper);
            int i = 0;
            if (cursor != null) {
                while (cursor.moveToNext()) {
                    i++;
                    RadioStation radioStation = new RadioStation();
                    radioStation.populateFromTombstoneProjectionCursor(cursor);
                    putItemInQueue(SyncableRadioStation.parseForTombstone(radioStation));
                }
            }
            IOUtils.safeClose(cursor);
            if (databaseWrapper != null) {
                this.mStore.endRead(databaseWrapper);
            }
            return i;
        } catch (Throwable th2) {
            IOUtils.safeClose(cursor);
            if (databaseWrapper != null) {
                this.mStore.endRead(databaseWrapper);
            }
            throw th2;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x003f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private int fillQueueWithPlaylistChanges() throws com.google.android.music.sync.common.SoftSyncException {
        /*
            r7 = this;
            r0 = 0
            com.google.android.music.store.Store r1 = r7.mStore     // Catch: java.lang.Throwable -> L4c
            com.google.android.music.store.DatabaseWrapper r1 = r1.beginRead()     // Catch: java.lang.Throwable -> L4c
            com.google.android.music.store.PlayListDatabaseRepository r2 = r7.mPlayListDatabaseRepository     // Catch: java.lang.Throwable -> L47
            android.database.Cursor r2 = r2.getPlaylistsToSync(r1)     // Catch: java.lang.Throwable -> L47
            r3 = 0
            boolean r4 = r2.moveToFirst()     // Catch: java.lang.Throwable -> L45
            if (r4 == 0) goto L37
        L16:
            int r3 = r3 + 1
            com.google.android.music.store.PlayListDatabaseRepository r4 = r7.mPlayListDatabaseRepository     // Catch: java.lang.Throwable -> L45
            com.google.android.music.store.PlayList r4 = r4.populateFromFullProjectionCursor(r2, r0)     // Catch: java.lang.Throwable -> L45
            com.google.android.music.sync.google.model.SyncablePlaylist r4 = com.google.android.music.sync.google.model.SyncablePlaylist.parse(r4)     // Catch: java.lang.Throwable -> L45
            java.lang.String r5 = r4.mName     // Catch: java.lang.Throwable -> L45
            if (r5 != 0) goto L2e
            java.lang.String r4 = r7.mTag     // Catch: java.lang.Throwable -> L45
            java.lang.String r5 = "Found a playlist with no name. Not syncing this change upstream."
            android.util.Log.w(r4, r5)     // Catch: java.lang.Throwable -> L45
            goto L31
        L2e:
            r7.putItemInQueue(r4)     // Catch: java.lang.Throwable -> L45
        L31:
            boolean r4 = r2.moveToNext()     // Catch: java.lang.Throwable -> L45
            if (r4 != 0) goto L16
        L37:
        L38:
            if (r2 == 0) goto L3d
            r2.close()
        L3d:
            if (r1 == 0) goto L44
            com.google.android.music.store.Store r0 = r7.mStore
            r0.endRead(r1)
        L44:
            return r3
        L45:
            r0 = move-exception
            goto L50
        L47:
            r2 = move-exception
            r6 = r2
            r2 = r0
            r0 = r6
            goto L50
        L4c:
            r1 = move-exception
            r2 = r0
            r0 = r1
            r1 = r2
        L50:
            if (r2 == 0) goto L55
            r2.close()
        L55:
            if (r1 == 0) goto L5c
            com.google.android.music.store.Store r2 = r7.mStore
            r2.endRead(r1)
        L5c:
            goto L5e
        L5d:
            throw r0
        L5e:
            goto L5d
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.music.sync.google.MusicUpstreamReader.fillQueueWithPlaylistChanges():int");
    }

    private int fillQueueWithEntryChanges() throws SoftSyncException {
        DatabaseWrapper databaseWrapper;
        Cursor cursor = null;
        try {
            databaseWrapper = this.mStore.beginRead();
        } catch (Throwable th) {
            th = th;
            databaseWrapper = null;
        }
        try {
            cursor = PlayListDatabaseRepository.Item.getItemsToSync(databaseWrapper);
            int i = 0;
            if (cursor.moveToFirst()) {
                do {
                    i++;
                    PlayListDatabaseRepository.Item item = new PlayListDatabaseRepository.Item();
                    PlayListDatabaseRepository.Item item2 = new PlayListDatabaseRepository.Item();
                    PlayListDatabaseRepository.Item item3 = new PlayListDatabaseRepository.Item();
                    item.populateFromFullProjectionCursor(cursor);
                    try {
                        Pair<String, Integer> sourceIdAndTypeForMusicId = Store.getSourceIdAndTypeForMusicId(databaseWrapper, item.getMusicId());
                        SyncablePlaylistEntry parse = SyncablePlaylistEntry.parse(sourceIdAndTypeForMusicId.first, sourceIdAndTypeForMusicId.second.intValue(), item);
                        if (item.findPrecedingItem(databaseWrapper, item2, this.mAccountId) != null) {
                            String sourceId = item2.getSourceId();
                            if (TextUtils.isEmpty(sourceId)) {
                                sourceId = item2.getClientId();
                            }
                            parse.mPrecedingEntryId = sourceId;
                        }
                        if (item.findFollowingItem(databaseWrapper, item3, this.mAccountId) != null) {
                            String sourceId2 = item3.getSourceId();
                            if (TextUtils.isEmpty(sourceId2)) {
                                sourceId2 = item3.getClientId();
                            }
                            parse.mFollowingEntryId = sourceId2;
                        }
                        putItemInQueue(parse);
                    } catch (FileNotFoundException e) {
                        throw new SoftSyncException(e);
                    }
                } while (cursor.moveToNext());
            }
            if (cursor != null) {
                cursor.close();
            }
            if (databaseWrapper != null) {
                this.mStore.endRead(databaseWrapper);
            }
            return i;
        } catch (Throwable th2) {
            if (cursor != null) {
                cursor.close();
            }
            if (databaseWrapper != null) {
                this.mStore.endRead(databaseWrapper);
            }
            throw th2;
        }
    }

    private int fillQueueWithBlacklistItemChanges() throws SoftSyncException {
        Cursor cursor;
        DatabaseWrapper beginRead = this.mStore.beginRead();
        try {
            cursor = BlacklistItem.getBlacklistItemsToSync(beginRead);
            int i = 0;
            if (cursor != null) {
                while (cursor.moveToNext()) {
                    try {
                        i++;
                        BlacklistItem blacklistItem = new BlacklistItem();
                        blacklistItem.populateFromFullProjectionCursor(cursor);
                        putItemInQueue(SyncableBlacklistItem.parse(blacklistItem));
                    } catch (Throwable th) {
                        th = th;
                        IOUtils.safeClose(cursor);
                        this.mStore.endRead(beginRead);
                        throw th;
                    }
                }
            }
            IOUtils.safeClose(cursor);
            this.mStore.endRead(beginRead);
            return i;
        } catch (Throwable th2) {
            /* JADX unused: th = th2; */
            cursor = null;
        }
        return 0;
    }

    private int fillQueueWithPodcastSeriesChanges() throws SoftSyncException {
        ColumnIndexableCursor columnIndexableCursor;
        DatabaseWrapper beginRead = this.mStore.beginRead();
        try {
            columnIndexableCursor = PodcastSeries.getPodcastSeriesToSync(beginRead);
            int i = 0;
            if (columnIndexableCursor != null) {
                while (columnIndexableCursor.moveToNext()) {
                    try {
                        i++;
                        PodcastSeries podcastSeries = new PodcastSeries();
                        podcastSeries.populateFromFullProjectionCursor(columnIndexableCursor);
                        putItemInQueue(SyncablePodcastSeries.parse(podcastSeries));
                    } catch (Throwable th) {
                        th = th;
                        IOUtils.safeClose(columnIndexableCursor);
                        this.mStore.endRead(beginRead);
                        throw th;
                    }
                }
            }
            IOUtils.safeClose(columnIndexableCursor);
            this.mStore.endRead(beginRead);
            return i;
        } catch (Throwable th2) {
            /* JADX unused: th = th2; */
            columnIndexableCursor = null;
        }
        return 0;
    }
}
