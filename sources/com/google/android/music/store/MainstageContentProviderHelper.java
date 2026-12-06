package com.google.android.music.store;

import android.accounts.Account;
import android.content.Context;
import android.database.Cursor;
import android.database.MatrixCursor;
import android.database.sqlite.SQLiteQueryBuilder;
import android.net.Uri;
import android.os.CancellationSignal;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.music.cloudclient.TrackJson;
import com.google.android.music.provider.contracts.MainstageContract;
import com.google.android.music.store.MusicContent;
import com.google.android.music.store.Schema;
import com.google.android.music.utils.ColumnIndexableCursor;
import com.google.android.music.utils.ConfigUtils;
import com.google.android.music.utils.DbUtils;
import com.google.android.music.utils.DebugUtils;
import com.google.android.music.utils.IOUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes2.dex */
public class MainstageContentProviderHelper {
    private static List<ItemCategory> sCategoryMapping;
    private static HashMap<String, String> sRecentProjectionMap;
    private static HashMap<String, String> sRecommendationsProjectionMap;
    private static HashMap<String, String> sSuggestedMixesProjectionMap;
    private static final boolean LOGV = DebugUtils.isLoggable(DebugUtils.MusicTag.CONTENT_PROVIDER);
    private static final Object sCategoryMappingLock = new Object();

    static {
        Uri build = MusicContent.CONTENT_URI.buildUpon().appendPath("albumorfauxart").build();
        Uri build2 = MusicContent.CONTENT_URI.buildUpon().appendPath("playlistfauxart").build();
        HashMap<String, String> hashMap = new HashMap<>();
        sRecentProjectionMap = hashMap;
        MusicContentProvider.addNullAlbumMappings(hashMap);
        MusicContentProvider.addDefaultPlaylistMappings(sRecentProjectionMap);
        MusicContentProvider.addExistsAndCountMapping(sRecentProjectionMap, "count(*)");
        MusicContentProvider.addDefaultSeriesMappings(sRecentProjectionMap);
        addMapping(sRecentProjectionMap, "playlist_id", "RecentListId");
        addMapping(sRecentProjectionMap, "RecentReason", "RecentReason");
        addMapping(sRecentProjectionMap, "_id", "RecentId");
        addMapping(sRecentProjectionMap, "album_id", "RecentAlbumId");
        addMapping(sRecentProjectionMap, "album_artist_id", "AlbumArtistId");
        addMapping(sRecentProjectionMap, "artist_metajam_id", "ArtistMetajamId");
        addMapping(sRecentProjectionMap, "StoreAlbumId", "RecentNautilusAlbumId");
        addMapping(sRecentProjectionMap, "ArtistMetajamId", "RecentNautilusAlbumArtistId");
        addMapping(sRecentProjectionMap, "artworkUrl", "RecentNautilusAlbumArt");
        addLocalAndNautilusAlbumMapping("album_name", "Album", "RecentNautilusAlbum");
        addLocalAndNautilusAlbumMapping("album_artist", "MUSIC.AlbumArtist", "RecentNautilusAlbumArtist");
        addLocalAndNautilusAlbumMapping("album_artist_sort", "CanonicalAlbumArtist", "RecentNautilusAlbumArtist");
        addLocalAndNautilusAlbumMapping("hasPersistNautilus", "EXISTS(select 1 from MUSIC WHERE AlbumId=RecentAlbumId AND TrackType=5 LIMIT 1)", "0");
        addLocalAndNautilusAlbumMapping("StoreAlbumId", "max(StoreAlbumId)", "RecentNautilusAlbumId");
        addMapping(sRecentProjectionMap, "podlist_metajam_id", "RecentPodlistMetajamId");
        addMapping(sRecentProjectionMap, "podlist_title", "RecentPodlistTitle");
        addMapping(sRecentProjectionMap, "podlist_composite_art_square", "RecentPodlistArt");
        addOfflineMapping("hasLocal", "0", "EXISTS(select 1 from MUSIC WHERE AlbumId=RecentAlbumId AND LocalCopyType IN (100,200,300) LIMIT 1)", "EXISTS(select 1 from LISTITEMS JOIN MUSIC ON (LISTITEMS.MusicId=MUSIC.Id)  WHERE ListId=RecentListId AND LocalCopyType IN (100,200,300) LIMIT 1)", "EXISTS(select 1 from RADIO_SONGS JOIN MUSIC ON (RADIO_SONGS.MusicId=MUSIC.Id)  WHERE RadioStationId=RecentRadioId AND LocalCopyType IN (100,200,300) LIMIT 1)", "EXISTS(select 1 from PODCAST_SERIES JOIN PODCAST_EPISODE ON (PODCAST_SERIES.SourceId = PODCAST_EPISODE.SeriesSourceId)  WHERE EXISTS ( SELECT 1 FROM MUSIC WHERE MUSIC.Id=MusicId AND LocalCopyType IN (100,200,300) LIMIT 1) LIMIT 1)", "0");
        addOfflineMapping("hasRemote", TrackJson.MEDIA_TYPE_TRACK, "EXISTS(select 1 from MUSIC WHERE AlbumId=RecentAlbumId AND LocalCopyType != 300 LIMIT 1)", "EXISTS(select 1 from LISTITEMS JOIN MUSIC ON (LISTITEMS.MusicId=MUSIC.Id)  WHERE ListId=RecentListId AND LocalCopyType != 300 LIMIT 1)", TrackJson.MEDIA_TYPE_TRACK, TrackJson.MEDIA_TYPE_TRACK, TrackJson.MEDIA_TYPE_TRACK);
        addOfflineMapping("KeepOnId", "null", "(select KeepOnId from KEEPON WHERE AlbumId=RecentAlbumId LIMIT 1)", "(select KeepOnId from KEEPON WHERE ListId=RecentListId LIMIT 1)", "(select KeepOnId from KEEPON WHERE RadioStationId=RecentRadioId LIMIT 1)", "null", "null");
        addOfflineMapping("isAllLocal", "0", "NOT EXISTS(select 1 from MUSIC AS m  WHERE MUSIC.AlbumId=m.AlbumId GROUP BY m.SongId HAVING MAX(m.LocalCopyType = 0) LIMIT 1)", "NOT EXISTS(select 1 from MUSIC AS m, LISTITEMS as i WHERE i.ListId=LISTS.Id AND m.Id=i.MusicId GROUP BY m.SongId HAVING MAX(m.LocalCopyType = 0) LIMIT 1)", "0", "0", "0");
        MusicContentProvider.addDefaultRadioMappings(sRecentProjectionMap);
        addMapping(sRecentProjectionMap, "radio_id", "RADIO_STATIONS.Id");
        addMapping(sRecentProjectionMap, "ItemDate", "ItemDate");
        addMapping(sRecentProjectionMap, "RecentReason", "RecentReason");
        addRecentAlbumOrPlaylistMapping(sRecentProjectionMap, "suggest_text_1", "Album", "LISTS.Name");
        addMapping(sRecentProjectionMap, "suggest_text_2", "AlbumArtist");
        HashMap<String, String> hashMap2 = sRecentProjectionMap;
        String valueOf = String.valueOf(build);
        StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 20);
        sb.append("'");
        sb.append(valueOf);
        sb.append("/' || ");
        sb.append("RecentAlbumId");
        String sb2 = sb.toString();
        String valueOf2 = String.valueOf(build2);
        StringBuilder sb3 = new StringBuilder(String.valueOf(valueOf2).length() + 19);
        sb3.append("'");
        sb3.append(valueOf2);
        sb3.append("/' || ");
        sb3.append("RecentListId");
        addRecentAlbumOrPlaylistMapping(hashMap2, "suggest_icon_1", sb2, sb3.toString());
        addMapping(sRecentProjectionMap, "suggest_icon_large", "null");
        HashMap<String, String> hashMap3 = sRecentProjectionMap;
        String uri = MusicContent.Search.SUGGEST_DATA_ALBUM.toString();
        StringBuilder sb4 = new StringBuilder(String.valueOf(uri).length() + 2);
        sb4.append("'");
        sb4.append(uri);
        sb4.append("'");
        String sb5 = sb4.toString();
        String uri2 = MusicContent.Search.SUGGEST_DATA_PLAYLIST.toString();
        StringBuilder sb6 = new StringBuilder(String.valueOf(uri2).length() + 2);
        sb6.append("'");
        sb6.append(uri2);
        sb6.append("'");
        addRecentAlbumOrPlaylistMapping(hashMap3, "suggest_intent_data", sb5, sb6.toString());
        addRecentAlbumOrPlaylistMapping(sRecentProjectionMap, "suggest_intent_data_id", "RecentAlbumId", "RecentListId");
        addMapping(sRecentProjectionMap, "suggest_last_access_hint", "ItemDate");
        addMapping(sRecentProjectionMap, "suggest_shortcut_id", "'_-1'");
        MusicContentProvider.addExistsAndCountMapping(sRecentProjectionMap, "MIN(count(distinct RecentId),50)");
        addMapping(sRecentProjectionMap, "Nid", "null");
        addMapping(sRecentProjectionMap, "episode_id", "null");
        MusicContentProvider.addNullInnerjamMappings(sRecentProjectionMap);
        addMapping(sRecentProjectionMap, "innerjam_title", getColumnByRecentType("Album", "RecentNautilusAlbum", "LISTS.Name", "RADIO_STATIONS.Name", "PODCAST_SERIES.Title", "RecentPodlistTitle"));
        addMapping(sRecentProjectionMap, "innerjam_subtitle", getColumnByRecentType("AlbumArtist", "RecentNautilusAlbumArtist", "OwnerName", "null", "Author", "null"));
        addMapping(sRecentProjectionMap, "innerjam_imageUrl", getColumnByRecentType("AlbumArtLocation", "RecentNautilusAlbumArt", "ListArtworkLocation", "ArtworkLocation", "SeriesArt", "RecentPodlistArt"));
        addMapping(sRecentProjectionMap, "innerjam_recent_reason", "RecentReason");
        HashMap<String, String> hashMap4 = new HashMap<>();
        sRecommendationsProjectionMap = hashMap4;
        MusicContentProvider.addNullAlbumMappings(hashMap4);
        MusicContentProvider.addDefaultPlaylistMappings(sRecommendationsProjectionMap);
        MusicContentProvider.addDefaultRadioMappings(sRecommendationsProjectionMap);
        addMapping(sRecommendationsProjectionMap, "StoreAlbumId", "RecentNautilusAlbumId");
        addMapping(sRecommendationsProjectionMap, "artworkUrl", "RecentNautilusAlbumArt");
        addMapping(sRecommendationsProjectionMap, "album_name", "RecentNautilusAlbum");
        addMapping(sRecommendationsProjectionMap, "album_artist", "RecentNautilusAlbumArtist");
        addMapping(sRecommendationsProjectionMap, "AlbumExplicitType", "RecentNautilusAlbumExplicitType");
        addMapping(sRecommendationsProjectionMap, "album_artist_sort", "RecentNautilusAlbumArtist");
        addMapping(sRecommendationsProjectionMap, "ArtistMetajamId", "RecentNautilusAlbumArtistId");
        addMapping(sRecommendationsProjectionMap, "_id", "RecentId");
        addMapping(sRecommendationsProjectionMap, "reason", "RecentReason");
        addMapping(sRecommendationsProjectionMap, "reason_text", "RecentReasonText");
        addMapping(sRecommendationsProjectionMap, "hasLocal", "0");
        addMapping(sRecommendationsProjectionMap, "isAllLocal", "0");
        addMapping(sRecommendationsProjectionMap, "hasRemote", TrackJson.MEDIA_TYPE_TRACK);
        addMapping(sRecommendationsProjectionMap, "playlist_id", "RecentListId");
        addMapping(sRecommendationsProjectionMap, "album_artist_profile_image", "RecentNautilusAlbumArtistProfileImage");
        MusicContentProvider.addNotNullCaseMapping(sRecommendationsProjectionMap, "mainstage_description", "RecentNautilusAlbumId", "RecentNautilusAlbumDescription", "RecentListId", "LISTS.Description", "RecentRadioId", "RADIO_STATIONS.Description");
        HashMap<String, String> hashMap5 = new HashMap<>();
        sSuggestedMixesProjectionMap = hashMap5;
        MusicContentProvider.addNullAlbumMappings(hashMap5);
        MusicContentProvider.addNullRadioMappings(sSuggestedMixesProjectionMap);
        MusicContentProvider.addDefaultPlaylistMappings(sSuggestedMixesProjectionMap);
        addMapping(sSuggestedMixesProjectionMap, "item_id", "SUGGESTED_SEEDS.SeedListId");
        addMapping(sSuggestedMixesProjectionMap, "item_type", "'4'");
        addMapping(sSuggestedMixesProjectionMap, "item_name", "LISTS.Name");
        addMapping(sSuggestedMixesProjectionMap, "reason", "'100'");
        addMapping(sSuggestedMixesProjectionMap, "reason_text", "null");
        addMapping(sSuggestedMixesProjectionMap, "mainstage_description", "null");
        addMapping(sSuggestedMixesProjectionMap, "album_artist_profile_image", "null");
        addMapping(sSuggestedMixesProjectionMap, "radio_highlight_color", "null");
        addMapping(sSuggestedMixesProjectionMap, "radio_profile_image", "null");
        addMapping(sSuggestedMixesProjectionMap, "radio_is_in_library", "0");
        addMapping(sSuggestedMixesProjectionMap, "_id", "SUGGESTED_SEEDS.SeedListId");
        MusicContentProvider.addNullMapping(sSuggestedMixesProjectionMap, "KeepOnId");
        addMapping(sSuggestedMixesProjectionMap, "isAllLocal", "NOT EXISTS(select 1 from MUSIC AS m, LISTITEMS as i WHERE i.ListId=LISTS.Id AND m.Id=i.MusicId GROUP BY m.SongId HAVING MAX(m.LocalCopyType = 0) LIMIT 1)");
        addMapping(sSuggestedMixesProjectionMap, "hasLocal", "EXISTS (SELECT 1 FROM LISTITEMS JOIN MUSIC ON (LISTITEMS.MusicId=MUSIC.Id)  WHERE (ListId=LISTS.Id) AND LocalCopyType IN (100,200,300) LIMIT 1)");
        addMapping(sSuggestedMixesProjectionMap, "hasRemote", "EXISTS (SELECT 1 FROM LISTITEMS JOIN MUSIC ON (LISTITEMS.MusicId=MUSIC.Id)  WHERE (ListId=LISTS.Id) AND LocalCopyType != 300 LIMIT 1)");
        MusicContentProvider.addNullMapping(sSuggestedMixesProjectionMap, "ArtistMetajamId");
        addMapping(sSuggestedMixesProjectionMap, "radio_seed_source_id", "SUGGESTED_SEEDS.SeedTrackSourceId");
    }

    private static String getColumnByRecentType(String libraryAlbumCol, String subscriptionAlbumCol, String playlistCol, String radioCol, String seriesCol, String podlistCol) {
        StringBuilder sb = new StringBuilder(String.valueOf(libraryAlbumCol).length() + 283 + String.valueOf(subscriptionAlbumCol).length() + String.valueOf(playlistCol).length() + String.valueOf(radioCol).length() + String.valueOf(seriesCol).length() + String.valueOf(podlistCol).length());
        sb.append("(CASE WHEN RECENT.RecentAlbumId NOT NULL THEN ");
        sb.append(libraryAlbumCol);
        sb.append(" WHEN ");
        sb.append("RECENT.RecentNautilusAlbumId");
        sb.append(" NOT NULL THEN ");
        sb.append(subscriptionAlbumCol);
        sb.append(" WHEN ");
        sb.append("RECENT.RecentListId");
        sb.append(" NOT NULL THEN ");
        sb.append(playlistCol);
        sb.append(" WHEN ");
        sb.append("RecentRadioId");
        sb.append(" NOT NULL THEN ");
        sb.append(radioCol);
        sb.append(" WHEN ");
        sb.append("RECENT.RecentSeriesMetajamId");
        sb.append(" NOT NULL THEN ");
        sb.append(seriesCol);
        sb.append(" WHEN ");
        sb.append("RECENT.RecentPodlistMetajamId");
        sb.append(" NOT NULL THEN ");
        sb.append(podlistCol);
        sb.append(" ELSE NULL END)");
        return sb.toString();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Cursor getRecommendedContent(Context context, Uri queryUri, String[] projection, Store store) {
        return queryRecommendations(context, queryUri, projection, store, MusicContentProvider.getMusicFilterIndex(queryUri));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Cursor getRecentContent(Context context, Uri queryUri, String[] projection, Store store) {
        return queryRecent(context, queryUri, projection, store, MusicContentProvider.getMusicFilterIndex(queryUri));
    }

    private static void addMapping(HashMap<String, String> map, String from, String to) {
        MusicContentProvider.addMapping(map, from, to);
    }

    private static void addLocalAndNautilusAlbumMapping(String columnToMap, String localExpression, String nautilusExpression) {
        MusicContentProvider.addNotNullCaseMapping(sRecentProjectionMap, columnToMap, "RecentAlbumId", localExpression, "RecentNautilusAlbumId", nautilusExpression);
    }

    private static void addOfflineMapping(String columnToMap, String onlineExpression, String albumExpression, String playlistExpression, String radioExpression, String seriesExpression, String podlistExpression) {
        MusicContentProvider.addNotNullCaseMappingWithDefault(sRecentProjectionMap, columnToMap, onlineExpression, "RecentAlbumId", albumExpression, "RecentListId", playlistExpression, "RecentRadioId", radioExpression, "RecentSeriesMetajamId", seriesExpression, "RecentPodlistMetajamId", podlistExpression);
    }

    private static void addRecentAlbumOrPlaylistMapping(HashMap<String, String> map, String name, String albumExpression, String playlistExpression) {
        MusicContentProvider.addNotNullCaseMapping(map, name, "RecentAlbumId", albumExpression, "RecentListId", playlistExpression);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0150  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x016d A[Catch: all -> 0x017c, TRY_LEAVE, TryCatch #0 {all -> 0x017c, blocks: (B:37:0x0167, B:39:0x016d), top: B:45:0x0167 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static android.database.Cursor queryRecent(android.content.Context r11, android.net.Uri r12, java.lang.String[] r13, com.google.android.music.store.Store r14, int r15) {
        /*
            Method dump skipped, instructions count: 385
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.music.store.MainstageContentProviderHelper.queryRecent(android.content.Context, android.net.Uri, java.lang.String[], com.google.android.music.store.Store, int):android.database.Cursor");
    }

    private static Cursor queryRecommendations(Context context, Uri contentUri, String[] projection, Store store, int filterIndex) {
        ArrayList<ItemCategory> arrayList;
        MatrixCursor matrixCursor = new MatrixCursor(projection);
        Map<ItemCategory, Cursor> cursorsMap = getCursorsMap(context, contentUri, projection, store);
        synchronized (sCategoryMappingLock) {
            if (sCategoryMapping == null) {
                sCategoryMapping = generateCategoryMapping();
            }
            arrayList = new ArrayList(sCategoryMapping);
        }
        for (ItemCategory itemCategory : arrayList) {
            if (cursorsMap.isEmpty()) {
                break;
            }
            Cursor cursor = cursorsMap.get(itemCategory);
            if (cursor != null && cursor.moveToNext()) {
                DbUtils.addRowToMatrixCursor(matrixCursor, cursor);
            } else {
                if (LOGV) {
                    String valueOf = String.valueOf(itemCategory);
                    StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 33);
                    sb.append("No data found for ");
                    sb.append(valueOf);
                    sb.append(". Falling back.");
                    Log.d("MainstageHelper", sb.toString());
                }
                cursorsMap.remove(itemCategory);
                IOUtils.safeClose(cursor);
                Iterator<Cursor> it = cursorsMap.values().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    Cursor next = it.next();
                    if (next != null && next.moveToNext()) {
                        DbUtils.addRowToMatrixCursor(matrixCursor, next);
                        break;
                    }
                    it.remove();
                    IOUtils.safeClose(next);
                }
            }
        }
        for (Cursor cursor2 : cursorsMap.values()) {
            IOUtils.safeClose(cursor2);
        }
        matrixCursor.setNotificationUri(context.getContentResolver(), contentUri);
        return matrixCursor;
    }

    private static Map<ItemCategory, Cursor> getCursorsMap(Context context, Uri queryUri, String[] projection, Store store) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        int musicFilterIndex = MusicContentProvider.getMusicFilterIndex(queryUri);
        linkedHashMap.put(ItemCategory.SUGGESTED_MIX, querySuggestedMixes(queryUri, projection, store, musicFilterIndex));
        linkedHashMap.put(ItemCategory.RECOMMENDATIONS, queryLockerRecs(context, queryUri, projection, store, musicFilterIndex));
        return linkedHashMap;
    }

    private static Cursor queryLockerRecs(Context context, Uri queryUri, String[] projection, Store store, int filterIndex) {
        if (Filters.doesExcludeOnlineMusic(filterIndex)) {
            MatrixCursor matrixCursor = new MatrixCursor(projection);
            matrixCursor.setNotificationUri(context.getContentResolver(), MainstageContract.CONTENT_URI);
            return matrixCursor;
        }
        SQLiteQueryBuilder sQLiteQueryBuilder = new SQLiteQueryBuilder();
        sQLiteQueryBuilder.setTables("RECENT LEFT  JOIN LISTS ON (RecentListId=LISTS.Id)  LEFT  JOIN RADIO_STATIONS ON (RecentRadioId=RADIO_STATIONS.Id) ");
        sQLiteQueryBuilder.setProjectionMap(sRecommendationsProjectionMap);
        StringBuilder sb = new StringBuilder();
        sb.append("RecentReason IN (7,8,4,9)");
        MusicContentProvider.appendAndCondition(sb, "((RECENT.RecentNautilusAlbumId NOT NULL AND RECENT.RecentNautilusAlbumId NOT IN (SELECT AlbumMetajamId FROM MAINSTAGE_BLACKLIST WHERE AlbumMetajamId NOT NULL)) OR (RADIO_STATIONS.SeedSourceId NOT NULL AND RADIO_STATIONS.SeedSourceType NOT NULL AND  NOT EXISTS (SELECT 1 FROM MAINSTAGE_BLACKLIST WHERE RadioSeedId=RADIO_STATIONS.SeedSourceId AND RadioSeedType=RADIO_STATIONS.SeedSourceType)) OR (LISTS.ShareToken NOT NULL AND LISTS.ShareToken NOT IN (SELECT ListShareToken FROM MAINSTAGE_BLACKLIST WHERE ListShareToken NOT NULL)))");
        sQLiteQueryBuilder.appendWhere(sb.toString());
        DatabaseWrapper beginRead = store.beginRead();
        try {
            ColumnIndexableCursor query = beginRead.query(sQLiteQueryBuilder, projection, (String) null, (String[]) null, "RecentId", (String) null, "RecentId", "30", (CancellationSignal) null);
            if (query != null) {
                query.getCount();
                query.setNotificationUri(context.getContentResolver(), MainstageContract.CONTENT_URI);
            }
            return query;
        } finally {
            store.endRead(beginRead);
        }
    }

    private static Cursor querySuggestedMixes(Uri queryUri, String[] projection, Store store, int filterIndex) {
        SQLiteQueryBuilder sQLiteQueryBuilder = new SQLiteQueryBuilder();
        String valueOf = String.valueOf(10);
        sQLiteQueryBuilder.setTables("LISTS JOIN SUGGESTED_SEEDS ON (LISTS.Id=SUGGESTED_SEEDS.SeedListId)  LEFT  JOIN KEEPON ON (KEEPON.ListId = LISTS.Id) ");
        sQLiteQueryBuilder.setProjectionMap(sSuggestedMixesProjectionMap);
        int externalFiltering = Filters.setExternalFiltering(filterIndex, true);
        StringBuilder sb = new StringBuilder();
        MusicContentProvider.appendAndCondition(sb, "(SUGGESTED_SEEDS.SeedTrackSourceId NOT NULL AND  NOT EXISTS (SELECT 1 FROM MAINSTAGE_BLACKLIST WHERE RadioSeedId=SUGGESTED_SEEDS.SeedTrackSourceId AND RadioSeedType IN (2,1)))");
        MusicContentProvider.appendPlaylistFilteringCondition(sb, externalFiltering);
        MusicContentProvider.appendIgnoreRecommendedPlaylistCondition(sb);
        if (sb.length() > 0) {
            sQLiteQueryBuilder.appendWhere(sb.toString());
        }
        DatabaseWrapper beginRead = store.beginRead();
        try {
            ColumnIndexableCursor query = beginRead.query(sQLiteQueryBuilder, projection, (String) null, (String[]) null, (String) null, (String) null, "SeedOrder", valueOf, (CancellationSignal) null);
            if (query != null) {
                query.getCount();
            }
            return query;
        } finally {
            store.endRead(beginRead);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public enum ItemCategory {
        SUGGESTED_MIX(ConfigUtils.isWoodstockUser() ? 0.0f : 0.25f, 4),
        RECOMMENDATIONS(ConfigUtils.isWoodstockUser() ? 1.0f : 0.75f, Integer.MAX_VALUE);
        
        private static TreeMap<Float, ItemCategory> sRangeMap;
        private static final Object sRangeMapLock;
        private int mMaxNumItems;
        private float mProbability;

        static /* synthetic */ ItemCategory access$000() {
            return getRandomCategory();
        }

        static {
            sRangeMapLock = new Object();
        }

        ItemCategory(float probability, int max) {
            this.mProbability = probability;
            this.mMaxNumItems = max;
        }

        private static ItemCategory getRandomCategory() {
            synchronized (sRangeMapLock) {
                if (sRangeMap == null) {
                    sRangeMap = generateRangeMap();
                }
                float random = (float) Math.random();
                Map.Entry<Float, ItemCategory> floorEntry = sRangeMap.floorEntry(Float.valueOf(random));
                if (floorEntry == null) {
                    if (sRangeMap.isEmpty()) {
                        throw new IllegalStateException("Range map is empty?");
                    }
                    StringBuilder sb = new StringBuilder(46);
                    sb.append("Failed to find floor entry for ");
                    sb.append(random);
                    Log.wtf("MainstageHelper", sb.toString(), new Exception());
                    return sRangeMap.firstEntry().getValue();
                }
                return floorEntry.getValue();
            }
        }

        private static TreeMap<Float, ItemCategory> generateRangeMap() {
            ItemCategory[] values;
            TreeMap<Float, ItemCategory> treeMap = new TreeMap<>();
            float f = 0.0f;
            for (ItemCategory itemCategory : values()) {
                treeMap.put(Float.valueOf(f), itemCategory);
                f += itemCategory.mProbability;
            }
            if (Math.abs(f - 1.0f) > 0.001f) {
                StringBuilder sb = new StringBuilder(53);
                sb.append("The probabilities do not add up to 1: ");
                sb.append(f);
                throw new RuntimeException(sb.toString());
            }
            return treeMap;
        }
    }

    private static List<ItemCategory> generateCategoryMapping() {
        ArrayList arrayList = new ArrayList();
        ItemCategory[] values = ItemCategory.values();
        HashMap hashMap = new HashMap(values.length);
        for (ItemCategory itemCategory : values) {
            hashMap.put(itemCategory, 0);
        }
        for (int i = 0; i < 30; i++) {
            ItemCategory access$000 = ItemCategory.access$000();
            if (access$000 == null) {
                Log.wtf("MainstageHelper", "Null category", new Exception("Null category"));
                access$000 = values[0];
            }
            int intValue = ((Integer) hashMap.get(access$000)).intValue();
            if (intValue < access$000.mMaxNumItems) {
                arrayList.add(access$000);
                hashMap.put(access$000, Integer.valueOf(intValue + 1));
            } else {
                ItemCategory fallbackCategory = getFallbackCategory(access$000, hashMap);
                if (fallbackCategory != null) {
                    int intValue2 = ((Integer) hashMap.get(fallbackCategory)).intValue();
                    arrayList.add(fallbackCategory);
                    hashMap.put(fallbackCategory, Integer.valueOf(intValue2 + 1));
                }
            }
        }
        if (LOGV) {
            String valueOf = String.valueOf(arrayList);
            StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 29);
            sb.append("Generated category mappings: ");
            sb.append(valueOf);
            Log.d("MainstageHelper", sb.toString());
            String valueOf2 = String.valueOf(hashMap);
            StringBuilder sb2 = new StringBuilder(String.valueOf(valueOf2).length() + 17);
            sb2.append("Category counts: ");
            sb2.append(valueOf2);
            Log.d("MainstageHelper", sb2.toString());
        }
        return arrayList;
    }

    private static ItemCategory getFallbackCategory(ItemCategory current, Map<ItemCategory, Integer> itemCountTracker) {
        ItemCategory[] values = ItemCategory.values();
        int ordinal = current.ordinal() + 1;
        for (int i = 0; i < values.length; i++) {
            ItemCategory itemCategory = values[ordinal % values.length];
            if (itemCountTracker.get(itemCategory).intValue() < itemCategory.mMaxNumItems) {
                if (LOGV) {
                    String valueOf = String.valueOf(itemCategory);
                    String valueOf2 = String.valueOf(current);
                    StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 22 + String.valueOf(valueOf2).length());
                    sb.append("Falling back to ");
                    sb.append(valueOf);
                    sb.append(" from ");
                    sb.append(valueOf2);
                    Log.d("MainstageHelper", sb.toString());
                }
                return itemCategory;
            }
            ordinal++;
        }
        if (LOGV) {
            String valueOf3 = String.valueOf(current);
            StringBuilder sb2 = new StringBuilder(String.valueOf(valueOf3).length() + 25);
            sb2.append("Could not fall back from ");
            sb2.append(valueOf3);
            Log.wtf("MainstageHelper", sb2.toString());
            return null;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void dismissItem(Context context, Store store, Uri uri, Account account) {
        boolean z;
        String queryParameter = uri.getQueryParameter("dismissPos");
        String queryParameter2 = uri.getQueryParameter("reasonType");
        if (TextUtils.isEmpty(queryParameter) || TextUtils.isEmpty(queryParameter2)) {
            return;
        }
        int parseInt = Integer.parseInt(queryParameter);
        int parseInt2 = Integer.parseInt(queryParameter2);
        String queryParameter3 = uri.getQueryParameter("albumTitle");
        String queryParameter4 = uri.getQueryParameter("albumArtist");
        String queryParameter5 = uri.getQueryParameter("albumLocalId");
        String queryParameter6 = uri.getQueryParameter("albumMetajamId");
        Long valueOf = Long.valueOf(TextUtils.isEmpty(queryParameter5) ? -1L : Long.parseLong(queryParameter5));
        String queryParameter7 = uri.getQueryParameter("listLocalId");
        String queryParameter8 = uri.getQueryParameter("listShareToken");
        String queryParameter9 = uri.getQueryParameter("radioRemoteId");
        String queryParameter10 = uri.getQueryParameter("radioSeedId");
        String queryParameter11 = uri.getQueryParameter("radioSeedType");
        String queryParameter12 = uri.getQueryParameter("seriesMetajamId");
        String queryParameter13 = uri.getQueryParameter("podlistMetajamId");
        boolean z2 = (TextUtils.isEmpty(queryParameter5) && TextUtils.isEmpty(queryParameter6)) ? false : true;
        boolean z3 = (TextUtils.isEmpty(queryParameter7) && TextUtils.isEmpty(queryParameter8)) ? false : true;
        boolean z4 = (TextUtils.isEmpty(queryParameter10) || TextUtils.isEmpty(queryParameter11)) ? false : true;
        boolean z5 = !TextUtils.isEmpty(queryParameter12);
        boolean z6 = !TextUtils.isEmpty(queryParameter13);
        BlacklistItemDatabaseRepository blacklistItemDatabaseRepository = new BlacklistItemDatabaseRepository(store);
        if (z2) {
            z = blacklistItemDatabaseRepository.blacklistAlbum(account, queryParameter3, queryParameter4, valueOf.longValue(), queryParameter6, parseInt2);
        } else if (z3) {
            if (parseInt2 == Schema.MainstageBlacklist.REASON_TYPE_VALUE_RECOMMENDED_FOR_YOU_RADIO) {
                z = blacklistItemDatabaseRepository.blacklistSuggestedSeed(account, Long.parseLong(queryParameter7), parseInt2);
            } else {
                z = blacklistItemDatabaseRepository.blacklistList(account, Long.parseLong(queryParameter7), queryParameter8, parseInt2);
            }
        } else if (z4) {
            z = blacklistItemDatabaseRepository.blacklistRadio(account, queryParameter9, queryParameter10, Integer.parseInt(queryParameter11), parseInt2);
        } else if (z5) {
            z = blacklistItemDatabaseRepository.blacklistSeries(account, queryParameter12, parseInt2);
        } else if (z6) {
            z = blacklistItemDatabaseRepository.blacklistPodlist(account, queryParameter13, parseInt2);
        } else {
            Log.wtf("MainstageHelper", "No item was specified for dismissal");
            z = false;
        }
        if (z) {
            synchronized (sCategoryMappingLock) {
                if (sCategoryMapping != null) {
                    sCategoryMapping.add(sCategoryMapping.remove(parseInt));
                }
            }
        }
    }
}
