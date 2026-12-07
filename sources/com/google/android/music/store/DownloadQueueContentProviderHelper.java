package com.google.android.music.store;

import android.content.Context;
import android.database.Cursor;
import android.database.MatrixCursor;
import android.database.sqlite.SQLiteQueryBuilder;
import android.os.CancellationSignal;
import android.text.TextUtils;
import com.google.android.music.utils.ColumnIndexableCursor;
import com.google.android.music.utils.IOUtils;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes2.dex */
public class DownloadQueueContentProviderHelper {
    private static final String[] AUTOPLAYLIST_PROJECTION = {"playlist_id", "playlist_name", "playlist_type", "DateAdded", "ContainerSizeBytes"};
    private static HashMap<String, String> sAlbumDownloadQueueProjectionMap;
    private static HashMap<String, Integer> sAutoplaylistProjectionMap;
    private static HashMap<String, String> sPlaylistDownloadQueueProjectionMap;
    private static HashMap<String, String> sPodcastEpisodeDownloadQueueProjectionMap;
    private static HashMap<String, String> sRadioDownloadQueueProjectionMap;

    static {
        HashMap<String, String> hashMap = new HashMap<>();
        sAlbumDownloadQueueProjectionMap = hashMap;
        MusicContentProvider.addMapping(hashMap, "container_type", String.valueOf(1));
        MusicContentProvider.addMapping(sAlbumDownloadQueueProjectionMap, "_id", "MUSIC.AlbumId");
        MusicContentProvider.addMapping(sAlbumDownloadQueueProjectionMap, "title", "Album");
        MusicContentProvider.addMapping(sAlbumDownloadQueueProjectionMap, "subtitle", "AlbumArtist");
        MusicContentProvider.addNullMapping(sAlbumDownloadQueueProjectionMap, "subtype");
        MusicContentProvider.addNullMapping(sAlbumDownloadQueueProjectionMap, "artUrls");
        MusicContentProvider.addMapping(sAlbumDownloadQueueProjectionMap, "DateAdded", "DateAdded");
        MusicContentProvider.addMapping(sAlbumDownloadQueueProjectionMap, "remoteId", "StoreAlbumId");
        MusicContentProvider.addMapping(sAlbumDownloadQueueProjectionMap, "containerSizeBytes", "ContainerSizeBytes");
        MusicContentProvider.addNullMapping(sAlbumDownloadQueueProjectionMap, "seedSourceId");
        HashMap<String, String> hashMap2 = new HashMap<>();
        sPlaylistDownloadQueueProjectionMap = hashMap2;
        MusicContentProvider.addMapping(hashMap2, "container_type", String.valueOf(2));
        MusicContentProvider.addMapping(sPlaylistDownloadQueueProjectionMap, "_id", "LISTS.Id");
        MusicContentProvider.addMapping(sPlaylistDownloadQueueProjectionMap, "title", "LISTS.Name");
        MusicContentProvider.addMapping(sPlaylistDownloadQueueProjectionMap, "subtitle", "LISTS.OwnerName");
        MusicContentProvider.addMapping(sPlaylistDownloadQueueProjectionMap, "subtype", "ListType");
        MusicContentProvider.addNullMapping(sPlaylistDownloadQueueProjectionMap, "artUrls");
        MusicContentProvider.addMapping(sPlaylistDownloadQueueProjectionMap, "DateAdded", "DateAdded");
        MusicContentProvider.addMapping(sPlaylistDownloadQueueProjectionMap, "remoteId", "ShareToken");
        MusicContentProvider.addMapping(sPlaylistDownloadQueueProjectionMap, "containerSizeBytes", "ContainerSizeBytes");
        MusicContentProvider.addNullMapping(sPlaylistDownloadQueueProjectionMap, "seedSourceId");
        HashMap<String, String> hashMap3 = new HashMap<>();
        sRadioDownloadQueueProjectionMap = hashMap3;
        MusicContentProvider.addMapping(hashMap3, "container_type", String.valueOf(4));
        MusicContentProvider.addMapping(sRadioDownloadQueueProjectionMap, "_id", "RADIO_STATIONS.Id");
        MusicContentProvider.addMapping(sRadioDownloadQueueProjectionMap, "title", "RADIO_STATIONS.Name");
        MusicContentProvider.addNullMapping(sRadioDownloadQueueProjectionMap, "subtitle");
        MusicContentProvider.addMapping(sRadioDownloadQueueProjectionMap, "subtype", "SeedSourceType");
        MusicContentProvider.addMapping(sRadioDownloadQueueProjectionMap, "artUrls", "RADIO_STATIONS.ArtworkLocation");
        MusicContentProvider.addMapping(sRadioDownloadQueueProjectionMap, "DateAdded", "DateAdded");
        MusicContentProvider.addMapping(sRadioDownloadQueueProjectionMap, "remoteId", "RADIO_STATIONS.SourceId");
        MusicContentProvider.addMapping(sRadioDownloadQueueProjectionMap, "containerSizeBytes", "ContainerSizeBytes");
        MusicContentProvider.addMapping(sRadioDownloadQueueProjectionMap, "seedSourceId", "SeedSourceId");
        HashMap<String, String> hashMap4 = new HashMap<>();
        sPodcastEpisodeDownloadQueueProjectionMap = hashMap4;
        MusicContentProvider.addMapping(hashMap4, "container_type", String.valueOf(5));
        MusicContentProvider.addMapping(sPodcastEpisodeDownloadQueueProjectionMap, "_id", "PODCAST_EPISODE.Id");
        MusicContentProvider.addMapping(sPodcastEpisodeDownloadQueueProjectionMap, "title", "PODCAST_EPISODE.Title");
        MusicContentProvider.addMapping(sPodcastEpisodeDownloadQueueProjectionMap, "subtitle", "PODCAST_SERIES.Title");
        MusicContentProvider.addNullMapping(sPodcastEpisodeDownloadQueueProjectionMap, "subtype");
        MusicContentProvider.addMapping(sPodcastEpisodeDownloadQueueProjectionMap, "artUrls", "PODCAST_EPISODE.EpisodeArt");
        MusicContentProvider.addMapping(sPodcastEpisodeDownloadQueueProjectionMap, "DateAdded", "DateAdded");
        MusicContentProvider.addMapping(sPodcastEpisodeDownloadQueueProjectionMap, "remoteId", "PODCAST_EPISODE.SourceId");
        MusicContentProvider.addMapping(sPodcastEpisodeDownloadQueueProjectionMap, "containerSizeBytes", "MUSIC.Size");
        MusicContentProvider.addNullMapping(sPodcastEpisodeDownloadQueueProjectionMap, "seedSourceId");
        HashMap<String, Integer> hashMap5 = new HashMap<>();
        sAutoplaylistProjectionMap = hashMap5;
        hashMap5.put("_id", 0);
        sAutoplaylistProjectionMap.put("title", 1);
        sAutoplaylistProjectionMap.put("subtype", 2);
        sAutoplaylistProjectionMap.put("DateAdded", 3);
        sAutoplaylistProjectionMap.put("containerSizeBytes", 4);
    }

    private static Cursor getAlbumsCursor(DatabaseWrapper db, String[] inColumns, String condition, String order) {
        String str;
        SQLiteQueryBuilder sQLiteQueryBuilder = new SQLiteQueryBuilder();
        sQLiteQueryBuilder.setTables("MUSIC JOIN SHOULDKEEPON JOIN KEEPON ON (MUSIC.Id = SHOULDKEEPON.MusicId AND SHOULDKEEPON.KeepOnId = KEEPON.KeepOnId)");
        sQLiteQueryBuilder.setProjectionMap(sAlbumDownloadQueueProjectionMap);
        if (TextUtils.isEmpty(condition)) {
            str = "KEEPON.AlbumId IS NOT NULL";
        } else {
            String valueOf = String.valueOf("KEEPON.AlbumId IS NOT NULL");
            StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 5 + String.valueOf(condition).length());
            sb.append(valueOf);
            sb.append(" AND ");
            sb.append(condition);
            str = sb.toString();
        }
        return db.query(sQLiteQueryBuilder, inColumns, str, (String[]) null, "MUSIC.AlbumId", (String) null, order);
    }

    private static Cursor getPlaylistsCursor(DatabaseWrapper db, String[] inColumns, String condition, String order) {
        String str;
        SQLiteQueryBuilder sQLiteQueryBuilder = new SQLiteQueryBuilder();
        sQLiteQueryBuilder.setTables("MUSIC JOIN SHOULDKEEPON JOIN KEEPON JOIN LISTS ON (MUSIC.Id = SHOULDKEEPON.MusicId AND SHOULDKEEPON.KeepOnId = KEEPON.KeepOnId AND LISTS.Id = KEEPON.ListId)");
        sQLiteQueryBuilder.setProjectionMap(sPlaylistDownloadQueueProjectionMap);
        if (TextUtils.isEmpty(condition)) {
            str = "KEEPON.ListId IS NOT NULL";
        } else {
            String valueOf = String.valueOf("KEEPON.ListId IS NOT NULL");
            StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 5 + String.valueOf(condition).length());
            sb.append(valueOf);
            sb.append(" AND ");
            sb.append(condition);
            str = sb.toString();
        }
        return db.query(sQLiteQueryBuilder, inColumns, str, (String[]) null, "LISTS.Id", (String) null, order);
    }

    private static Cursor getRadiosCursor(DatabaseWrapper db, String[] inColumns, String condition, String order) {
        String str;
        SQLiteQueryBuilder sQLiteQueryBuilder = new SQLiteQueryBuilder();
        sQLiteQueryBuilder.setTables("MUSIC JOIN SHOULDKEEPON JOIN KEEPON JOIN RADIO_STATIONS ON (MUSIC.Id = SHOULDKEEPON.MusicId AND SHOULDKEEPON.KeepOnId = KEEPON.KeepOnId AND RADIO_STATIONS.Id = KEEPON.RadioStationId)");
        sQLiteQueryBuilder.setProjectionMap(sRadioDownloadQueueProjectionMap);
        if (TextUtils.isEmpty(condition)) {
            str = "KEEPON.RadioStationId IS NOT NULL";
        } else {
            String valueOf = String.valueOf("KEEPON.RadioStationId IS NOT NULL");
            StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 5 + String.valueOf(condition).length());
            sb.append(valueOf);
            sb.append(" AND ");
            sb.append(condition);
            str = sb.toString();
        }
        return db.query(sQLiteQueryBuilder, inColumns, str, (String[]) null, "RADIO_STATIONS.Id", (String) null, order);
    }

    private static Cursor getPodcastEpisodesCursor(DatabaseWrapper db, String[] inColumns, String condition, String order) {
        String str;
        SQLiteQueryBuilder sQLiteQueryBuilder = new SQLiteQueryBuilder();
        sQLiteQueryBuilder.setTables("KEEPON JOIN SHOULDKEEPON ON KEEPON.KeepOnId=SHOULDKEEPON.KeepOnId JOIN PODCAST_EPISODE ON (SHOULDKEEPON.MusicId = PODCAST_EPISODE.MusicId)  JOIN MUSIC ON (PODCAST_EPISODE.MusicId=MUSIC.Id)  JOIN PODCAST_SERIES ON PODCAST_SERIES.SourceId=PODCAST_EPISODE.SeriesSourceId");
        sQLiteQueryBuilder.setProjectionMap(sPodcastEpisodeDownloadQueueProjectionMap);
        if (TextUtils.isEmpty(condition)) {
            str = "KEEPON.PodcastEpisodeId IS NOT NULL OR KEEPON.PodcastSeriesId IS NOT NULL";
        } else {
            String valueOf = String.valueOf("KEEPON.PodcastEpisodeId IS NOT NULL OR KEEPON.PodcastSeriesId IS NOT NULL");
            StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 5 + String.valueOf(condition).length());
            sb.append(valueOf);
            sb.append(" AND ");
            sb.append(condition);
            str = sb.toString();
        }
        return db.query(sQLiteQueryBuilder, inColumns, str, (String[]) null, (String) null, (String) null, order);
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Unreachable block: B:40:0x00ae
        	at jadx.core.dex.visitors.blocks.BlockProcessor.checkForUnreachableBlocks(BlockProcessor.java:81)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:47)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:39)
        */
    public static android.database.Cursor getDownloadQueueMusicContent(android.content.Context r17, com.google.android.music.store.Store r18, java.lang.String[] r19, android.os.CancellationSignal r20) {
        /*
            Method dump skipped, instructions count: 255
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.music.store.DownloadQueueContentProviderHelper.getDownloadQueueMusicContent(android.content.Context, com.google.android.music.store.Store, java.lang.String[], android.os.CancellationSignal):android.database.Cursor");
    }

    public static Cursor getDownloadQueuePodcastContent(Context context, Store store, String[] inColumns, CancellationSignal cancellationSignal) {
        DatabaseWrapper beginRead = store.beginRead();
        try {
            Cursor podcastEpisodesCursor = getPodcastEpisodesCursor(beginRead, inColumns, null, "PODCAST_SERIES.Title DESC, PODCAST_EPISODE.EpisodeOrder>0 DESC, MAX(0, PODCAST_EPISODE.EpisodeOrder) ASC, PODCAST_EPISODE.PublicationTimestampMillis DESC ");
            podcastEpisodesCursor.setNotificationUri(context.getContentResolver(), MusicContent.DOWNLOAD_QUEUE_URI);
            return podcastEpisodesCursor;
        } finally {
            store.endRead(beginRead);
        }
    }

    private static Cursor getAutoPlaylistsCursor(Context context, DatabaseWrapper db, String[] inColumns, CancellationSignal cancellationSignal, String condition, String order) {
        int count;
        Throwable th;
        MatrixCursor matrixCursor;
        MatrixCursor matrixCursor2;
        String str = " WHERE KEEPON.AutoListId IS NOT NULL";
        if (!TextUtils.isEmpty(condition)) {
            String valueOf = String.valueOf(" WHERE KEEPON.AutoListId IS NOT NULL");
            StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 5 + String.valueOf(condition).length());
            sb.append(valueOf);
            sb.append(" AND ");
            sb.append(condition);
            str = sb.toString();
        }
        StringBuilder sb2 = new StringBuilder(String.valueOf(" FROM MUSIC JOIN SHOULDKEEPON JOIN KEEPON").length() + 49 + String.valueOf(" ON MUSIC.Id = SHOULDKEEPON.MusicId AND SHOULDKEEPON.KeepOnId = KEEPON.KeepOnId").length() + String.valueOf(str).length() + String.valueOf(order).length());
        sb2.append(" SELECT DISTINCT AutoListId , DateAdded");
        sb2.append(" FROM MUSIC JOIN SHOULDKEEPON JOIN KEEPON");
        sb2.append(" ON MUSIC.Id = SHOULDKEEPON.MusicId AND SHOULDKEEPON.KeepOnId = KEEPON.KeepOnId");
        sb2.append(str);
        sb2.append(" ORDER BY ");
        sb2.append(order);
        ColumnIndexableCursor rawQuery = db.rawQuery(sb2.toString(), null, cancellationSignal);
        if (rawQuery == null) {
            count = 0;
        } else {
            try {
                count = rawQuery.getCount();
            } catch (Throwable th2) {
                th = th2;
                matrixCursor = null;
                matrixCursor2 = null;
                IOUtils.safeClose(rawQuery);
                IOUtils.safeClose(matrixCursor);
                IOUtils.safeClose(matrixCursor2);
                if (th instanceof RuntimeException) { throw (RuntimeException) th; } if (th instanceof Error) { throw (Error) th; } throw new RuntimeException(th);
            }
        }
        long[] jArr = new long[count];
        int i = 0;
        while (rawQuery != null && rawQuery.moveToNext()) {
            jArr[i] = rawQuery.getLong(0);
            i++;
        }
        matrixCursor = new AutoPlaylistCursorFactory(context, jArr).buildCursor(AUTOPLAYLIST_PROJECTION);
        try {
            matrixCursor2 = new MatrixCursor(inColumns);
            if (matrixCursor != null) {
                while (matrixCursor.moveToNext()) {
                    try {
                        ArrayList arrayList = new ArrayList(inColumns.length);
                        for (String str2 : inColumns) {
                            Integer num = sAutoplaylistProjectionMap.get(str2);
                            if (num == null) {
                                if (str2.equals("container_type")) {
                                    arrayList.add(3);
                                } else {
                                    arrayList.add(null);
                                }
                            } else if (matrixCursor.isNull(num.intValue())) {
                                arrayList.add(null);
                            } else {
                                arrayList.add(matrixCursor.getString(num.intValue()));
                            }
                        }
                        matrixCursor2.addRow(arrayList);
                    } catch (Throwable th3) {
                        th = th3;
                        IOUtils.safeClose(rawQuery);
                        IOUtils.safeClose(matrixCursor);
                        IOUtils.safeClose(matrixCursor2);
                        throw th;
                    }
                }
            }
            IOUtils.safeClose(rawQuery);
            IOUtils.safeClose(matrixCursor);
            return matrixCursor2;
        } catch (Throwable th4) {
            th = th4;
            matrixCursor2 = null;
        }
        throw new AssertionError("Unreachable");
    }
}
