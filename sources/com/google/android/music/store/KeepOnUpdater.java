package com.google.android.music.store;

import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.database.ContentObserver;
import android.util.Log;
import com.google.android.music.activitymanagement.KeepOnManager;
import com.google.android.music.cloudclient.TrackJson;
import com.google.android.music.keepon.database.KeepOnTableHelper;
import com.google.android.music.keepon.models.KeepOnItem;
import com.google.android.music.utils.ColumnIndexableCursor;
import com.google.android.music.utils.ConfigUtils;
import com.google.android.music.utils.DebugUtils;
import com.google.android.music.utils.IOUtils;
import com.google.android.music.utils.PodcastUtils;
import com.google.common.base.Optional;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.Lists;
import java.util.Collection;
import java.util.LinkedList;

/* loaded from: classes2.dex */
public class KeepOnUpdater {
    private static final boolean LOGV = DebugUtils.isLoggable(DebugUtils.MusicTag.STORE);

    private static void deleteItem(DatabaseWrapper databaseWrapper, KeepOnManager.Item item) {
        new KeepOnTableHelper().deleteItem(databaseWrapper, item);
        if (item.getType() == 3) {
            KeepOnRadioUtils.deleteRadioSongsFromUnpinnedStations(databaseWrapper);
        } else if (item.getType() == 4) {
            PodcastUtils.setEpisodeKeepOff(databaseWrapper, item.getId(), true);
        }
    }

    static Collection<Long> insertItem(DatabaseWrapper databaseWrapper, KeepOnManager.Item item) {
        Optional<Long> insertItem = new KeepOnTableHelper().insertItem(databaseWrapper, item);
        if (item.getType() == 4) {
            PodcastUtils.setEpisodeKeepOff(databaseWrapper, item.getId(), false);
        }
        if (insertItem.isPresent()) {
            return ImmutableList.of(insertItem.get());
        }
        return ImmutableList.of();
    }

    static boolean updateNeedToKeepOn(DatabaseWrapper db, Collection<Long> newKeepOnId) {
        if (LOGV) {
            int size = newKeepOnId.size();
            StringBuilder sb = new StringBuilder(48);
            sb.append("updateNeedToKeepOn: newKeepOnId.size=");
            sb.append(size);
            Log.d("KeepOnUpdater", sb.toString());
        }
        for (KeepOnItem keepOnItem : new KeepOnTableHelper().getById(db, newKeepOnId)) {
            KeepOnManager.Item item = keepOnItem.getItem();
            if (item.getType() == 0) {
                insertFromAlbums(db, keepOnItem.getId());
            } else if (item.getType() == 1) {
                insertFromPlaylists(db, keepOnItem.getId());
            } else if (item.getType() == 2) {
                insertFromAutoPlaylists(db, keepOnItem.getId(), item.getId());
            } else if (item.getType() == 3) {
                insertFromRadioStations(db, keepOnItem.getId(), item.getId());
            } else if (item.getType() == 4) {
                insertFromPodcastEpisodes(db, keepOnItem.getId());
            } else if (item.getType() == 5) {
                insertFromPodcastSeries(db, keepOnItem.getId());
            }
        }
        return deleteOrphanedShouldKeeponItems(db);
    }

    public static void updateKeeponTables(Context context, boolean userInitiated) {
        boolean z;
        if (LOGV) {
            Log.i("KeepOnUpdater", "Updating SHOULDKEEPON");
        }
        KeepOnRadioUtils.updateKeepOnRadio(context);
        Store store = Store.getInstance(context);
        DatabaseWrapper beginWriteTxn = store.beginWriteTxn();
        try {
            deleteInvalidKeeponEntries(beginWriteTxn);
            int delete = beginWriteTxn.delete("SHOULDKEEPON", TrackJson.MEDIA_TYPE_TRACK, null);
            insertFromAlbums(beginWriteTxn);
            insertFromPlaylists(beginWriteTxn);
            insertFromAutoPlaylists(beginWriteTxn);
            insertFromRadioStations(beginWriteTxn);
            insertFromPodcastEpisodes(beginWriteTxn);
            insertFromPodcastSeries(beginWriteTxn);
            store.updateKeeponCountsAndSizes(beginWriteTxn);
            if (delete <= 0) {
                z = false;
            } else {
                z = Store.resetLocalCopyForOrphanedShouldKeepOnMusic(beginWriteTxn) > 0;
            }
            deleteInvalidKeeponWearEntries(beginWriteTxn);
            store.endWriteTxn(beginWriteTxn, true);
            if (LOGV) {
                Log.i("KeepOnUpdater", "Update of SHOULDKEEPON complete");
            }
            sendShouldKeeponUpdatedBroadcast(context, z, userInitiated);
        } catch (Throwable th) {
            store.endWriteTxn(beginWriteTxn, false);
            throw th;
        }
    }

    private static void insertFromAlbums(DatabaseWrapper db) {
        db.execSQL("INSERT INTO SHOULDKEEPON(MusicId,KeepOnId)\nSELECT DISTINCT MUSIC.Id,KEEPON.KeepOnId\nFROM KEEPON\n JOIN MUSIC ON (KEEPON.AlbumId = MUSIC.AlbumId)  WHERE MUSIC.SourceAccount <> 0 AND Domain = 0");
    }

    private static void insertFromAlbums(DatabaseWrapper db, long keepOnId) {
        StringBuilder sb = new StringBuilder(231);
        sb.append("INSERT INTO SHOULDKEEPON(MusicId,KeepOnId)\nSELECT DISTINCT MUSIC.Id,KEEPON.KeepOnId\nFROM KEEPON\n JOIN MUSIC ON (KEEPON.AlbumId = MUSIC.AlbumId)  WHERE MUSIC.SourceAccount <> 0 AND Domain = 0 AND KEEPON.KeepOnId=");
        sb.append(keepOnId);
        db.execSQL(sb.toString());
    }

    private static void insertFromThumbsUpPlaylist(DatabaseWrapper db, long keepOnId) {
        if (LOGV) {
            StringBuilder sb = new StringBuilder(58);
            sb.append("insertFromThumbsUpPlaylists: keepOnId=");
            sb.append(keepOnId);
            Log.d("KeepOnUpdater", sb.toString());
        }
        StringBuilder sb2 = new StringBuilder(148);
        sb2.append("INSERT INTO SHOULDKEEPON(MusicId,KeepOnId)\nSELECT DISTINCT MUSIC.Id,");
        sb2.append(keepOnId);
        sb2.append("\nFROM ");
        sb2.append("MUSIC");
        sb2.append("\n WHERE ");
        sb2.append("MUSIC.SourceAccount");
        sb2.append(" <> ");
        sb2.append(0);
        sb2.append(" AND ");
        sb2.append("(Rating > 3)");
        String sb3 = sb2.toString();
        if (ConfigUtils.isWoodstockUser()) {
            StringBuilder sb4 = new StringBuilder(String.valueOf(sb3).length() + 14);
            sb4.append(sb3);
            sb4.append(" AND ");
            sb4.append("+Domain=0");
            sb3 = sb4.toString();
        }
        db.execSQL(sb3);
    }

    private static void insertFromStoreSongsPlaylist(DatabaseWrapper db, long keepOnId) {
        if (LOGV) {
            StringBuilder sb = new StringBuilder(60);
            sb.append("insertFromStoreSongsPlaylists: keepOnId=");
            sb.append(keepOnId);
            Log.d("KeepOnUpdater", sb.toString());
        }
        StringBuilder sb2 = new StringBuilder(172);
        sb2.append("INSERT INTO SHOULDKEEPON(MusicId,KeepOnId)\nSELECT DISTINCT MUSIC.Id,");
        sb2.append(keepOnId);
        sb2.append("\nFROM ");
        sb2.append("MUSIC");
        sb2.append("\n WHERE ");
        sb2.append("MUSIC.SourceAccount");
        sb2.append(" <> ");
        sb2.append(0);
        sb2.append(" AND ");
        sb2.append("(TrackType IN (2,3,1) AND +Domain=0)");
        db.execSQL(sb2.toString());
    }

    private static void insertFromAllSongsPlaylist(DatabaseWrapper db, long keepOnId) {
        if (LOGV) {
            StringBuilder sb = new StringBuilder(57);
            sb.append("insertFromAllSongsPlaylist: keepOnId=");
            sb.append(keepOnId);
            Log.d("KeepOnUpdater", sb.toString());
        }
        StringBuilder sb2 = new StringBuilder(145);
        sb2.append("INSERT INTO SHOULDKEEPON(MusicId,KeepOnId)\nSELECT DISTINCT MUSIC.Id,");
        sb2.append(keepOnId);
        sb2.append("\nFROM ");
        sb2.append("MUSIC");
        sb2.append("\n WHERE ");
        sb2.append("MUSIC.SourceAccount");
        sb2.append(" <> ");
        sb2.append(0);
        sb2.append(" AND ");
        sb2.append("+Domain=0");
        db.execSQL(sb2.toString());
    }

    private static void insertFromRecentlyAddedPlaylist(DatabaseWrapper db, long keepOnId) {
        if (LOGV) {
            StringBuilder sb = new StringBuilder(63);
            sb.append("insertFromRecentlyAddedPlaylists: keepOnId=");
            sb.append(keepOnId);
            Log.d("KeepOnUpdater", sb.toString());
        }
        StringBuilder sb2 = new StringBuilder(185);
        sb2.append("INSERT INTO SHOULDKEEPON(MusicId,KeepOnId)\nSELECT DISTINCT MUSIC.Id,");
        sb2.append(keepOnId);
        sb2.append("\nFROM ");
        sb2.append("MUSIC");
        sb2.append("\n WHERE ");
        sb2.append("MUSIC.SourceAccount");
        sb2.append(" <> ");
        sb2.append(0);
        sb2.append(" AND ");
        sb2.append("+Domain=0");
        sb2.append(" ORDER BY ");
        sb2.append("MUSIC.FileDate DESC ");
        sb2.append(" LIMIT ");
        sb2.append(500);
        db.execSQL(sb2.toString());
    }

    private static void insertFromAutoPlaylists(DatabaseWrapper db) {
        if (LOGV) {
            Log.d("KeepOnUpdater", "insertFromAutoPlaylists");
        }
        ColumnIndexableCursor query = db.query("KEEPON", new String[]{"KeepOnId", "AutoListId"}, "AutoListId NOT NULL", (String[]) null, (String) null, (String) null, (String) null);
        if (query != null) {
            while (query.moveToNext()) {
                try {
                    long j = query.getLong(0);
                    long j2 = query.getLong(1);
                    if (j2 == -4) {
                        insertFromThumbsUpPlaylist(db, j);
                    } else if (j2 == -1) {
                        insertFromRecentlyAddedPlaylist(db, j);
                    } else if (j2 == -3) {
                        insertFromStoreSongsPlaylist(db, j);
                    } else if (j2 == -2) {
                        insertFromAllSongsPlaylist(db, j);
                    }
                } finally {
                    IOUtils.safeClose(query);
                }
            }
        }
    }

    private static void insertFromAutoPlaylists(DatabaseWrapper db, long keepOnId, long autoListId) {
        if (LOGV) {
            StringBuilder sb = new StringBuilder(86);
            sb.append("insertFromAutoPlaylists: keepOnId=");
            sb.append(keepOnId);
            sb.append(" autoListId=");
            sb.append(autoListId);
            Log.d("KeepOnUpdater", sb.toString());
        }
        if (autoListId == -4) {
            insertFromThumbsUpPlaylist(db, keepOnId);
        } else if (autoListId == -1) {
            insertFromRecentlyAddedPlaylist(db, keepOnId);
        } else if (autoListId == -3) {
            insertFromStoreSongsPlaylist(db, keepOnId);
        } else if (autoListId == -2) {
            insertFromAllSongsPlaylist(db, keepOnId);
        } else {
            StringBuilder sb2 = new StringBuilder(60);
            sb2.append("Failed to insert auto playlist with id: ");
            sb2.append(autoListId);
            Log.wtf("KeepOnUpdater", sb2.toString());
        }
    }

    private static void insertFromPlaylists(DatabaseWrapper db) {
        db.execSQL("INSERT INTO SHOULDKEEPON(MusicId,KeepOnId)\nSELECT DISTINCT MUSIC.Id,KEEPON.KeepOnId\nFROM KEEPON\n JOIN LISTITEMS ON (KEEPON.ListId = LISTITEMS.ListId) \n JOIN MUSIC ON (LISTITEMS.MusicId=MUSIC.Id)  WHERE MUSIC.SourceAccount<> 0");
    }

    private static void insertFromPlaylists(DatabaseWrapper db, long keepOnId) {
        StringBuilder sb = new StringBuilder(266);
        sb.append("INSERT INTO SHOULDKEEPON(MusicId,KeepOnId)\nSELECT DISTINCT MUSIC.Id,KEEPON.KeepOnId\nFROM KEEPON\n JOIN LISTITEMS ON (KEEPON.ListId = LISTITEMS.ListId) \n JOIN MUSIC ON (LISTITEMS.MusicId=MUSIC.Id)  WHERE MUSIC.SourceAccount<> 0 AND KEEPON.KeepOnId=");
        sb.append(keepOnId);
        db.execSQL(sb.toString());
    }

    private static void insertFromRadioStations(DatabaseWrapper db) {
        db.execSQL("INSERT INTO SHOULDKEEPON(MusicId,KeepOnId)\nSELECT DISTINCT MUSIC.Id,KEEPON.KeepOnId\nFROM KEEPON\n JOIN RADIO_SONGS ON (KEEPON.RadioStationId = RADIO_SONGS.RadioStationId) \n JOIN MUSIC ON (RADIO_SONGS.MusicId=MUSIC.Id) ");
    }

    private static void insertFromRadioStations(DatabaseWrapper db, long keepOnId, long radioStationId) {
        StringBuilder sb = new StringBuilder(260);
        sb.append("INSERT INTO SHOULDKEEPON(MusicId,KeepOnId)\nSELECT DISTINCT MUSIC.Id,KEEPON.KeepOnId\nFROM KEEPON\n JOIN RADIO_SONGS ON (KEEPON.RadioStationId = RADIO_SONGS.RadioStationId) \n JOIN MUSIC ON (RADIO_SONGS.MusicId=MUSIC.Id)  WHERE KEEPON.KeepOnId=");
        sb.append(keepOnId);
        db.execSQL(sb.toString());
    }

    private static void insertFromPodcastEpisodes(DatabaseWrapper db) {
        db.execSQL("INSERT INTO SHOULDKEEPON(MusicId,KeepOnId)\nSELECT DISTINCT MUSIC.Id,KEEPON.KeepOnId\nFROM KEEPON\n JOIN PODCAST_EPISODE ON (KEEPON.PodcastEpisodeId = PODCAST_EPISODE.Id) \n JOIN MUSIC ON (PODCAST_EPISODE.MusicId=MUSIC.Id) \nWHERE PODCAST_EPISODE.KeepOff<>1");
    }

    private static void insertFromPodcastEpisodes(DatabaseWrapper db, long keepOnId) {
        StringBuilder sb = new StringBuilder(293);
        sb.append("INSERT INTO SHOULDKEEPON(MusicId,KeepOnId)\nSELECT DISTINCT MUSIC.Id,KEEPON.KeepOnId\nFROM KEEPON\n JOIN PODCAST_EPISODE ON (KEEPON.PodcastEpisodeId = PODCAST_EPISODE.Id) \n JOIN MUSIC ON (PODCAST_EPISODE.MusicId=MUSIC.Id) \nWHERE PODCAST_EPISODE.KeepOff<>1 AND KEEPON.KeepOnId=");
        sb.append(keepOnId);
        db.execSQL(sb.toString());
    }

    private static void insertFromPodcastSeries(DatabaseWrapper db) {
        ColumnIndexableCursor query = db.query("KEEPON", new String[]{"KeepOnId"}, "PodcastSeriesId IS NOT NULL", (String[]) null, (String) null, (String) null, (String) null);
        if (query.moveToFirst()) {
            while (!query.isAfterLast()) {
                insertFromPodcastSeries(db, query.getLong(0));
                query.moveToNext();
            }
        }
    }

    private static void insertFromPodcastSeries(DatabaseWrapper db, long keepOnId) {
        StringBuilder sb = new StringBuilder(559);
        sb.append("INSERT INTO SHOULDKEEPON(MusicId,KeepOnId)\nSELECT Id,KeepOnId\nFROM (SELECT DISTINCT MUSIC.Id,KEEPON.KeepOnId,PODCAST_EPISODE.KeepOff\n FROM KEEPON\n JOIN PODCAST_SERIES ON (KEEPON.PodcastSeriesId = PODCAST_SERIES.Id) \n JOIN PODCAST_EPISODE ON (PODCAST_SERIES.SourceId = PODCAST_EPISODE.SeriesSourceId) \n JOIN MUSIC ON (PODCAST_EPISODE.MusicId=MUSIC.Id) \n WHERE KEEPON.KeepOnId=");
        sb.append(keepOnId);
        sb.append(" ORDER BY ");
        sb.append("PODCAST_EPISODE.EpisodeOrder>0 DESC, MAX(0, PODCAST_EPISODE.EpisodeOrder) ASC, PODCAST_EPISODE.PublicationTimestampMillis DESC ");
        sb.append(" LIMIT ");
        sb.append(3);
        sb.append(")\n WHERE ");
        sb.append("KeepOff");
        sb.append("<>");
        sb.append(1);
        db.execSQL(sb.toString());
    }

    private static boolean deleteOrphanedShouldKeeponItems(DatabaseWrapper db) {
        if (db.delete("SHOULDKEEPON", "KeepOnId NOT IN (SELECT KeepOnId FROM KEEPON)", null) + db.delete("SHOULDKEEPON", "MusicId IN  (SELECT MusicId FROM PODCAST_EPISODE WHERE KeepOff==1)", null) > 0 && Store.resetLocalCopyForOrphanedShouldKeepOnMusic(db) > 0) {
            return true;
        }
        return false;
    }

    private static int deleteInvalidKeeponEntries(DatabaseWrapper db) {
        int delete = db.delete("KEEPON", "(ListId NOT NULL AND NOT EXISTS (select 1 from LISTS where LISTS.Id=KEEPON.ListId)) OR (AlbumId NOT NULL AND NOT EXISTS (select 1 from MUSIC where MUSIC.AlbumId=KEEPON.AlbumId LIMIT 1)) OR (RadioStationId NOT NULL AND NOT EXISTS (select 1 from RADIO_STATIONS where RADIO_STATIONS.Id=KEEPON.RadioStationId LIMIT 1)) OR (PodcastEpisodeId NOT NULL AND NOT EXISTS (select 1 from PODCAST_EPISODE where PODCAST_EPISODE.Id=KEEPON.PodcastEpisodeId AND PODCAST_EPISODE.KeepOff<>1 LIMIT 1)) OR (PodcastSeriesId NOT NULL AND NOT EXISTS (select 1 from PODCAST_SERIES where PODCAST_SERIES.Id=KEEPON.PodcastSeriesId LIMIT 1))", null);
        if (delete > 0) {
            KeepOnRadioUtils.deleteRadioSongsFromUnpinnedStations(db);
        }
        return delete;
    }

    private static int deleteInvalidKeeponWearEntries(DatabaseWrapper db) {
        return db.delete("KEEP_ON_WEAR_OPT_OUTS", "KeepOnId NOT IN (select KeepOnId from KEEPON)", null);
    }

    public static void sendShouldKeeponUpdatedBroadcast(Context context, boolean requestFileCleanup, boolean userInitiated) {
        Intent intent = new Intent("com.google.android.music.NEW_SHOULDKEEPON");
        if (requestFileCleanup) {
            intent.putExtra("deleteCachedFiles", requestFileCleanup);
        }
        intent.putExtra("userInitiated", userInitiated);
        context.sendBroadcast(intent);
    }

    public static void selectItem(Context context, KeepOnManager.Item item, boolean userInitiated) {
        startUpdateKeepon(context, item, true, userInitiated);
    }

    public static void deselectItem(Context context, KeepOnManager.Item item, boolean userInitiated) {
        startUpdateKeepon(context, item, false, userInitiated);
    }

    private static void startUpdateKeepon(Context context, KeepOnManager.Item item, boolean select, boolean userInitiated) {
        boolean z;
        boolean z2;
        if (item.getType() == 3) {
            KeepOnRadioUtils.refreshRadioIfNeeded(context, item.getId());
        }
        LinkedList newLinkedList = Lists.newLinkedList();
        Store store = Store.getInstance(context);
        DatabaseWrapper beginWriteTxn = store.beginWriteTxn();
        try {
            if (select) {
                newLinkedList.addAll(insertItem(beginWriteTxn, item));
                z = false;
            } else {
                deleteItem(beginWriteTxn, item);
                z = true;
            }
        } catch (Throwable th) {
            th = th;
            z = false;
        }
        try {
            if (!newLinkedList.isEmpty()) {
                z = true;
            }
            if (!z) {
                z2 = false;
            } else {
                z2 = updateNeedToKeepOn(beginWriteTxn, newLinkedList);
                store.updateKeeponCountsAndSizes(beginWriteTxn);
            }
            store.endWriteTxn(beginWriteTxn, z);
            if (z) {
                sendShouldKeeponUpdatedBroadcast(context, z2, userInitiated);
                ContentResolver contentResolver = context.getContentResolver();
                contentResolver.notifyChange(MusicContent.KEEP_ON_URI, (ContentObserver) null, false);
                contentResolver.notifyChange(MusicContent.DOWNLOAD_QUEUE_URI, (ContentObserver) null, false);
                contentResolver.notifyChange(MusicContent.CONTENT_URI, null);
            }
        } catch (Throwable th2) {
            th = th2;
            store.endWriteTxn(beginWriteTxn, z);
            throw th;
        }
    }
}
