package com.google.android.music.store;

import android.accounts.Account;
import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.database.ContentObserver;
import android.database.Cursor;
import android.os.Message;
import android.support.v4.util.Pair;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.music.MusicUserContentNotifier;
import com.google.android.music.cloudclient.ImageRefJson;
import com.google.android.music.cloudclient.ListenNowItemJson;
import com.google.android.music.cloudclient.ListenNowRecommendationsJson;
import com.google.android.music.cloudclient.TrackJson;
import com.google.android.music.medialist.AlbumSongList;
import com.google.android.music.medialist.ArtistSongList;
import com.google.android.music.medialist.NautilusAlbumSongList;
import com.google.android.music.medialist.PlaylistSongList;
import com.google.android.music.medialist.PodcastPodlistEpisodeList;
import com.google.android.music.medialist.PodcastSeriesEpisodeList;
import com.google.android.music.medialist.SharedWithMeSongList;
import com.google.android.music.medialist.SinglePodcastEpisodeList;
import com.google.android.music.medialist.SongList;
import com.google.android.music.preferences.MusicPreferences;
import com.google.android.music.provider.contracts.AdaptiveHomeContract;
import com.google.android.music.provider.contracts.MainstageContract;
import com.google.android.music.provider.contracts.PodcastPodlistContract;
import com.google.android.music.store.MusicContent;
import com.google.android.music.utils.ColumnIndexableCursor;
import com.google.android.music.utils.DebugUtils;
import com.google.android.music.utils.IOUtils;
import com.google.android.music.utils.LoggableHandler;
import com.google.android.music.utils.MusicUtils;
import com.google.android.music.utils.PodcastUtils;
import com.google.android.music.utils.async.AsyncWorkers;
import java.util.Date;

/* loaded from: classes2.dex */
public class RecentItemsManager {
    private static final boolean LOGV = DebugUtils.isLoggable(DebugUtils.MusicTag.STORE);
    private static final int UPDATE_RECENT_ITEMS_MESSAGE_TYPE = AsyncWorkers.getUniqueMessageType(AsyncWorkers.getBackendServiceWorker());

    public static void updateRecentItemsAsync(final Context context) {
        LoggableHandler backendServiceWorker = AsyncWorkers.getBackendServiceWorker();
        backendServiceWorker.removeMessages(UPDATE_RECENT_ITEMS_MESSAGE_TYPE);
        Message obtain = Message.obtain(backendServiceWorker, new Runnable() { // from class: com.google.android.music.store.RecentItemsManager.1
            @Override // java.lang.Runnable
            public void run() {
                RecentItemsManager.updateRecentItems(context);
            }
        });
        obtain.what = UPDATE_RECENT_ITEMS_MESSAGE_TYPE;
        backendServiceWorker.sendMessage(obtain);
    }

    public static void updateRecentItems(Context context) {
        Store store = Store.getInstance(context);
        DatabaseWrapper beginWriteTxn = store.beginWriteTxn();
        try {
            update(context, beginWriteTxn);
            store.endWriteTxn(beginWriteTxn, true);
            notifyContentChange(context);
        } catch (Throwable th) {
            store.endWriteTxn(beginWriteTxn, false);
            throw th;
        }
    }

    private static void notifyContentChange(Context context) {
        ContentResolver contentResolver = context.getContentResolver();
        contentResolver.notifyChange(MusicContent.Recent.CONTENT_URI, (ContentObserver) null, false);
        contentResolver.notifyChange(MainstageContract.CONTENT_URI, (ContentObserver) null, false);
        contentResolver.notifyChange(MusicContent.Playlists.RECENTS_URI, (ContentObserver) null, false);
        contentResolver.notifyChange(MusicContent.RadioStations.RECENTS_URI, (ContentObserver) null, false);
        contentResolver.notifyChange(AdaptiveHomeContract.getBaseUri(), (ContentObserver) null, false);
        MusicUserContentNotifier.notifyRecentChanged(context);
    }

    public static int countRecentItems(Context context) {
        Store store = Store.getInstance(context);
        DatabaseWrapper beginRead = store.beginRead();
        try {
            return countItems(beginRead);
        } finally {
            store.endRead(beginRead);
        }
    }

    public static void addCreatedPlaylist(Context context, long playlistId) {
        addPlaylist(context, playlistId, 6, (String) null);
    }

    public static void addModifiedPlaylist(Context context, long playlistId) {
        addPlaylist(context, playlistId, 5, (String) null);
    }

    public static void addFollowedPlaylist(Context context, long playlistId) {
        addPlaylist(context, playlistId, 3, (String) null);
    }

    public static boolean addRecentlyPlayedItem(Context context, SongList songList) {
        boolean z = false;
        if (songList instanceof PlaylistSongList) {
            PlaylistSongList playlistSongList = (PlaylistSongList) songList;
            if (includePlaylistOfType(playlistSongList.getPlaylistType())) {
                z = addPlaylist(context, playlistSongList.getId(), 1, (String) null);
            }
        } else if (songList instanceof SharedWithMeSongList) {
            z = addPlaylist(context, ((SharedWithMeSongList) songList).getPlaylistId(context), 1, (String) null);
        } else if (songList instanceof AlbumSongList) {
            z = addPlayedAlbum(context, ((AlbumSongList) songList).getAlbumId(context));
        } else if (songList instanceof ArtistSongList) {
            z = addPlayedArtist(context, ((ArtistSongList) songList).getArtistId(context));
        } else if (songList instanceof NautilusAlbumSongList) {
            z = addPlayedNautilusAlbum(context, (NautilusAlbumSongList) songList);
        } else if (songList instanceof PodcastSeriesEpisodeList) {
            z = addPlayedSeries(context, ((PodcastSeriesEpisodeList) songList).getNautilusId());
        } else if (songList instanceof PodcastPodlistEpisodeList) {
            z = addPlayedPodlist(context, ((PodcastPodlistEpisodeList) songList).getNautilusId());
        } else if (songList instanceof SinglePodcastEpisodeList) {
            z = addPlayedSeries(context, PodcastUtils.getSeriesIdForEpisode(context, ((SinglePodcastEpisodeList) songList).getNautilusId()));
        }
        if (z) {
            MusicUserContentNotifier.notifyRecentChanged(context);
        }
        return z;
    }

    public static boolean addRecentlyPlayedRadio(Context context, long radioStationId, long recentTimestampMilliSec) {
        if (addPlayedRadio(context, radioStationId, recentTimestampMilliSec)) {
            MusicUserContentNotifier.notifyRecentChanged(context);
            return true;
        }
        return false;
    }

    public static boolean deleteNautilusAlbum(Context context, String albumMetajamId) {
        if (TextUtils.isEmpty(albumMetajamId)) {
            String valueOf = String.valueOf(albumMetajamId);
            Log.e("RecentItemsManager", valueOf.length() != 0 ? "The metajamId is invalid:".concat(valueOf) : new String("The metajamId is invalid:"));
            return false;
        }
        Store store = Store.getInstance(context);
        DatabaseWrapper beginWriteTxn = store.beginWriteTxn();
        try {
            boolean z = beginWriteTxn.delete("RECENT", "RecentNautilusAlbumId=?", new String[]{albumMetajamId}) > 0;
            if (z) {
                notifyContentChange(context);
            }
            return z;
        } finally {
            store.endWriteTxn(beginWriteTxn, false);
        }
    }

    private static boolean includePlaylistOfType(int type) {
        if (type == 0 || type == 1 || type == 71) {
            return true;
        }
        return false;
    }

    private static boolean addPlayedSeries(Context context, String seriesId) {
        if (TextUtils.isEmpty(seriesId)) {
            Log.e("RecentItemsManager", "Series id not supplied.");
            return false;
        }
        Store store = Store.getInstance(context);
        DatabaseWrapper beginWriteTxn = Store.getInstance(context).beginWriteTxn();
        try {
            ContentValues contentValues = new ContentValues();
            contentValues.put("RecentSeriesMetajamId", seriesId);
            contentValues.put("ItemDate", Long.valueOf(new Date().getTime()));
            contentValues.put("RecentReason", (Integer) 1);
            beginWriteTxn.insertWithOnConflict("RECENT", null, contentValues, 5);
            enforceMaxItemsLimit(beginWriteTxn);
            store.endWriteTxn(beginWriteTxn, true);
            notifyContentChange(context);
            return true;
        } catch (Throwable th) {
            store.endWriteTxn(beginWriteTxn, false);
            throw th;
        }
    }

    private static boolean addPlayedPodlist(Context context, String podlistId) {
        String str;
        String str2;
        if (TextUtils.isEmpty(podlistId)) {
            Log.e("RecentItemsManager", "Podlist id not supplied.");
            return false;
        }
        ColumnIndexableCursor query = MusicUtils.query(context, PodcastPodlistContract.getPodlistUri(podlistId), new String[]{"podlist_title", "podlist_composite_art_square"}, null, null, null);
        if (query != null && query.moveToFirst()) {
            str = query.isNull(0) ? null : query.getString(0);
            str2 = query.isNull(1) ? null : query.getString(1);
        } else {
            str = null;
            str2 = null;
        }
        IOUtils.safeClose(query);
        Store store = Store.getInstance(context);
        DatabaseWrapper beginWriteTxn = Store.getInstance(context).beginWriteTxn();
        try {
            ContentValues contentValues = new ContentValues();
            contentValues.put("RecentPodlistMetajamId", podlistId);
            contentValues.put("RecentPodlistTitle", str);
            contentValues.put("RecentPodlistArt", str2);
            contentValues.put("ItemDate", Long.valueOf(new Date().getTime()));
            contentValues.put("RecentReason", (Integer) 1);
            beginWriteTxn.insertWithOnConflict("RECENT", null, contentValues, 5);
            enforceMaxItemsLimit(beginWriteTxn);
            store.endWriteTxn(beginWriteTxn, true);
            notifyContentChange(context);
            return true;
        } catch (Throwable th) {
            store.endWriteTxn(beginWriteTxn, false);
            throw th;
        }
    }

    private static boolean addPlayedAlbum(Context context, long albumId) {
        if (albumId < 0) {
            StringBuilder sb = new StringBuilder(60);
            sb.append("Cannot add album to recent. Invalid id: ");
            sb.append(albumId);
            Log.e("RecentItemsManager", sb.toString());
            return false;
        } else if (albumId == 0) {
            return false;
        } else {
            Store store = Store.getInstance(context);
            DatabaseWrapper beginWriteTxn = Store.getInstance(context).beginWriteTxn();
            try {
                addPlayedAlbum(beginWriteTxn, albumId);
                store.endWriteTxn(beginWriteTxn, true);
                notifyContentChange(context);
                return true;
            } catch (Throwable th) {
                store.endWriteTxn(beginWriteTxn, false);
                throw th;
            }
        }
    }

    private static boolean addPlayedNautilusAlbum(Context context, NautilusAlbumSongList songlist) {
        return addNautilusAlbum(context, songlist.getNautilusId(), songlist.getName(context), songlist.getAlbumArtUrl(context), songlist.getAlbumArtist(context), songlist.getArtistMetajamId(context), (String) null, songlist.getDescription(context), songlist.getExplicitType(), 1, (String) null);
    }

    static boolean addNautilusAlbum(Context context, String nautilusAlbumId, String nautilusAlbumName, String nautilusAlbumArt, String nautilusAlbumArtist, String nautilusAlbumArtistId, String nautilusAlbumArtistProfileImage, String nautilusAlbumDescription, ExplicitType nautilusAlbumExplicitType, int reason, String reasonText) {
        if (TextUtils.isEmpty(nautilusAlbumId) || TextUtils.isEmpty(nautilusAlbumName) || TextUtils.isEmpty(nautilusAlbumArt) || TextUtils.isEmpty(nautilusAlbumArtist)) {
            String valueOf = String.valueOf(nautilusAlbumId);
            Log.e("RecentItemsManager", valueOf.length() != 0 ? "Missing fields. Cannot add nautilus item to recent:".concat(valueOf) : new String("Missing fields. Cannot add nautilus item to recent:"));
            return false;
        }
        Store store = Store.getInstance(context);
        DatabaseWrapper beginWriteTxn = Store.getInstance(context).beginWriteTxn();
        try {
            addNautilusAlbum(beginWriteTxn, nautilusAlbumId, nautilusAlbumName, nautilusAlbumArt, nautilusAlbumArtist, nautilusAlbumArtistId, nautilusAlbumArtistProfileImage, nautilusAlbumDescription, nautilusAlbumExplicitType, reason, reasonText);
            store.endWriteTxn(beginWriteTxn, true);
            notifyContentChange(context);
            return true;
        } catch (Throwable th) {
            store.endWriteTxn(beginWriteTxn, false);
            throw th;
        }
    }

    private static boolean addPlaylist(Context context, long playlistId, int reason, String reasonText) {
        if (playlistId <= 0) {
            StringBuilder sb = new StringBuilder(63);
            sb.append("Cannot add playlist to recent. Invalid id: ");
            sb.append(playlistId);
            Log.e("RecentItemsManager", sb.toString());
            return false;
        }
        Store store = Store.getInstance(context);
        DatabaseWrapper beginWriteTxn = Store.getInstance(context).beginWriteTxn();
        try {
            addPlaylist(beginWriteTxn, playlistId, reason, reasonText);
            store.endWriteTxn(beginWriteTxn, true);
            notifyContentChange(context);
            return true;
        } catch (Throwable th) {
            store.endWriteTxn(beginWriteTxn, false);
            throw th;
        }
    }

    private static boolean addPlayedRadio(Context context, long radioStationId, long recentTimestampMilliSec) {
        if (radioStationId <= 0) {
            StringBuilder sb = new StringBuilder(60);
            sb.append("Cannot add radio to recent. Invalid id: ");
            sb.append(radioStationId);
            Log.e("RecentItemsManager", sb.toString());
            return false;
        }
        Store store = Store.getInstance(context);
        DatabaseWrapper beginWriteTxn = store.beginWriteTxn();
        try {
            addPlayedRadio(beginWriteTxn, radioStationId, recentTimestampMilliSec);
            enforceMaxItemsLimit(beginWriteTxn);
            store.endWriteTxn(beginWriteTxn, true);
            notifyContentChange(context);
            return true;
        } catch (Throwable th) {
            store.endWriteTxn(beginWriteTxn, false);
            throw th;
        }
    }

    private static boolean addPlayedArtist(Context context, long artistId) {
        if (artistId < 0) {
            StringBuilder sb = new StringBuilder(61);
            sb.append("Cannot add artist to recent. Invalid id: ");
            sb.append(artistId);
            Log.e("RecentItemsManager", sb.toString());
            return false;
        } else if (artistId == 0) {
            return false;
        } else {
            Store store = Store.getInstance(context);
            DatabaseWrapper beginWriteTxn = Store.getInstance(context).beginWriteTxn();
            ColumnIndexableCursor columnIndexableCursor = null;
            try {
                String l = Long.toString(artistId);
                boolean z = true;
                columnIndexableCursor = beginWriteTxn.query("MUSIC", new String[]{"AlbumId"}, "AlbumArtistId=? OR ArtistId=?", new String[]{l, l}, (String) null, (String) null, "CanonicalName", TrackJson.MEDIA_TYPE_TRACK);
                if (columnIndexableCursor != null && columnIndexableCursor.moveToFirst()) {
                    addPlayedAlbum(beginWriteTxn, columnIndexableCursor.getLong(0));
                } else {
                    z = false;
                }
                IOUtils.safeClose(columnIndexableCursor);
                store.endWriteTxn(beginWriteTxn, z);
                if (z) {
                    notifyContentChange(context);
                }
                return z;
            } catch (Throwable th) {
                IOUtils.safeClose(columnIndexableCursor);
                store.endWriteTxn(beginWriteTxn, false);
                throw th;
            }
        }
    }

    private static void addPlayedAlbum(DatabaseWrapper db, long albumId) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("RecentAlbumId", Long.valueOf(albumId));
        contentValues.put("ItemDate", Long.valueOf(new Date().getTime()));
        contentValues.put("RecentReason", (Integer) 1);
        db.insert("RECENT", contentValues);
        enforceMaxItemsLimit(db);
    }

    private static void addNautilusAlbum(DatabaseWrapper db, String nautilusAlbumId, String nautilusAlbumName, String nautilusAlbumArt, String nautilusAlbumArtist, String nautilusAlbumArtistId, String nautilusAlbumArtistProfileImage, String nautilusAlbumDescription, ExplicitType nautilusAlbumExplicitType, int reason, String reasonText) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("RecentNautilusAlbumId", nautilusAlbumId);
        contentValues.put("RecentNautilusAlbum", nautilusAlbumName);
        contentValues.put("RecentNautilusAlbumArt", nautilusAlbumArt);
        contentValues.put("RecentNautilusAlbumArtist", nautilusAlbumArtist);
        contentValues.put("RecentNautilusAlbumArtistId", nautilusAlbumArtistId);
        contentValues.put("RecentNautilusAlbumArtistProfileImage", nautilusAlbumArtistProfileImage);
        contentValues.put("RecentNautilusAlbumDescription", nautilusAlbumDescription);
        contentValues.put("ItemDate", Long.valueOf(new Date().getTime()));
        contentValues.put("RecentReason", Integer.valueOf(reason));
        contentValues.put("RecentReasonText", reasonText);
        contentValues.put("RecentNautilusAlbumExplicitType", Integer.valueOf(nautilusAlbumExplicitType.getSchemaType()));
        if (db.insertWithOnConflict("RECENT", null, contentValues, 5) < 1) {
            Log.wtf("RecentItemsManager", "Failed to insert album into recent");
        }
        enforceMaxItemsLimit(db);
    }

    private static void addPlaylist(DatabaseWrapper db, long playlistId, int reason, String reasonText) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("RecentListId", Long.valueOf(playlistId));
        contentValues.put("ItemDate", Long.valueOf(new Date().getTime()));
        contentValues.put("RecentReason", Integer.valueOf(reason));
        contentValues.put("RecentReasonText", reasonText);
        db.insert("RECENT", contentValues);
        enforceMaxItemsLimit(db);
    }

    private static void addPlayedRadio(DatabaseWrapper db, long radioStationId, long recentPlayedTimestamp) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("RecentRadioId", Long.valueOf(radioStationId));
        contentValues.put("ItemDate", Long.valueOf(recentPlayedTimestamp));
        contentValues.put("RecentReason", (Integer) 1);
        if (db.insertWithOnConflict("RECENT", null, contentValues, 5) < 1) {
            Log.wtf("RecentItemsManager", "Failed to insert radio into recent");
        }
    }

    static void addRecommendedRadio(DatabaseWrapper db, Account account, String seedId, int seedType, String name, String urls, String artCompositeSquare, String artCompositeWide, String description, String highlightColor, String profileImage, int reason, String reasonText) {
        long addRadioBySeedIdAndType = RadioStation.addRadioBySeedIdAndType(db, account, seedId, seedType, name, urls, artCompositeSquare, artCompositeWide, description, highlightColor, profileImage, null, null);
        if (addRadioBySeedIdAndType < 0) {
            StringBuilder sb = new StringBuilder(String.valueOf(name).length() + 129 + String.valueOf(seedId).length());
            sb.append("Couldn't insert radio recommendation into RADIO_STATIONS table (might already exist as a real radio station). Name:");
            sb.append(name);
            sb.append(" SourceSeedId:");
            sb.append(seedId);
            Log.d("RecentItemsManager", sb.toString());
            return;
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("RecentRadioId", Long.valueOf(addRadioBySeedIdAndType));
        contentValues.put("RecentReason", Integer.valueOf(reason));
        contentValues.put("ItemDate", Long.valueOf(new Date().getTime()));
        contentValues.put("RecentReasonText", reasonText);
        if (db.insertWithOnConflict("RECENT", null, contentValues, 5) < 1) {
            Log.wtf("RecentItemsManager", "Failed to insert radio into recent");
        }
    }

    private static void addRecommendedPlaylist(Context context, DatabaseWrapper db, Account account, String name, String owner, String ownerProfileImage, String shareToken, String urls, String description, String editorArtwork, int recentReason, String reasonText) {
        PlayList createPlayList = new PlayListDatabaseRepository(context).createPlayList(db, Store.computeAccountHash(account), name, description, owner, 51, shareToken, urls, ownerProfileImage, editorArtwork);
        if (createPlayList.getId() <= 0) {
            Log.d("RecentItemsManager", "Couldn't insert playlist recommendation (might already exist as a followed playlist)");
        } else {
            addPlaylist(db, createPlayList.getId(), recentReason, reasonText);
        }
    }

    private static int countItems(DatabaseWrapper db) {
        int i = 0;
        ColumnIndexableCursor query = db.query("RECENT LEFT JOIN MUSIC ON (RecentAlbumId=MUSIC.AlbumId)  LEFT JOIN LISTS ON (RecentListId=LISTS.Id)  LEFT JOIN RADIO_STATIONS ON (RecentRadioId=RADIO_STATIONS.Id) ", new String[]{"count(1)"}, "LISTS.Id NOT NULL OR MUSIC.AlbumId NOT NULL OR RECENT.RecentNautilusAlbumId NOT NULL OR RECENT.RecentPodlistMetajamId NOT NULL OR RECENT.RecentSeriesMetajamId NOT NULL OR RADIO_STATIONS.Id NOT NULL", (String[]) null, (String) null, (String) null, (String) null);
        if (query != null) {
            try {
                if (query.moveToFirst()) {
                    i = query.getInt(0);
                }
            } finally {
                IOUtils.safeClose(query);
            }
        }
        return i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void update(Context context, DatabaseWrapper db) {
        removeInvalidItems(db);
        addRecentlyAddedAlbums(db);
        addRecentlyPlayedRadio(db);
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x008c A[Catch: all -> 0x00d5, TryCatch #0 {all -> 0x00d5, blocks: (B:18:0x0085, B:20:0x008c, B:24:0x0096, B:25:0x009b, B:27:0x00a1, B:29:0x00b5, B:33:0x00c1, B:37:0x00cd), top: B:44:0x0085 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void addRecentlyPlayedRadio(com.google.android.music.store.DatabaseWrapper r21) {
        /*
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            r1 = 2
            java.lang.String[] r4 = new java.lang.String[r1]
            java.lang.String r2 = "ItemDate"
            r10 = 0
            r4[r10] = r2
            java.lang.String r2 = "RecentRadioId"
            r11 = 1
            r4[r11] = r2
            java.lang.String r3 = "RECENT"
            r5 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            java.lang.String r9 = "ItemDate ASC"
            r2 = r21
            com.google.android.music.utils.ColumnIndexableCursor r2 = r2.query(r3, r4, r5, r6, r7, r8, r9)
            r3 = 1000(0x3e8, double:4.94E-321)
            if (r2 == 0) goto L5d
            boolean r5 = r2.moveToFirst()     // Catch: java.lang.Throwable -> L58
            if (r5 == 0) goto L5d
            int r5 = r2.getCount()     // Catch: java.lang.Throwable -> L58
            long r6 = r2.getLong(r10)     // Catch: java.lang.Throwable -> L58
            long r6 = r6 * r3
        L36:
            boolean r8 = r2.isNull(r11)     // Catch: java.lang.Throwable -> L58
            if (r8 != 0) goto L51
            long r8 = r2.getLong(r10)     // Catch: java.lang.Throwable -> L58
            long r8 = r8 * r3
            long r12 = r2.getLong(r11)     // Catch: java.lang.Throwable -> L58
            java.lang.Long r12 = java.lang.Long.valueOf(r12)     // Catch: java.lang.Throwable -> L58
            java.lang.Long r8 = java.lang.Long.valueOf(r8)     // Catch: java.lang.Throwable -> L58
            r0.put(r12, r8)     // Catch: java.lang.Throwable -> L58
        L51:
            boolean r8 = r2.moveToNext()     // Catch: java.lang.Throwable -> L58
            if (r8 != 0) goto L36
            goto L60
        L58:
            r0 = move-exception
            com.google.android.music.utils.IOUtils.safeClose(r2)
            throw r0
        L5d:
            r6 = 0
            r5 = 0
        L60:
            com.google.android.music.utils.IOUtils.safeClose(r2)
            java.lang.String[] r14 = new java.lang.String[r1]
            java.lang.String r1 = "Id"
            r14[r10] = r1
            java.lang.String r1 = "RecentTimestamp"
            r14[r11] = r1
            r15 = 0
            r16 = 0
            r17 = 0
            r18 = 0
            r1 = 200(0xc8, float:2.8E-43)
            java.lang.String r20 = java.lang.String.valueOf(r1)
            java.lang.String r13 = "RADIO_STATIONS"
            java.lang.String r19 = "RecentTimestamp DESC"
            r12 = r21
            com.google.android.music.utils.ColumnIndexableCursor r2 = r12.query(r13, r14, r15, r16, r17, r18, r19, r20)
            boolean r8 = r2.moveToFirst()     // Catch: java.lang.Throwable -> Ld5
            if (r8 == 0) goto Ld0
        L8c:
            long r8 = r2.getLong(r11)     // Catch: java.lang.Throwable -> Ld5
            if (r5 < r1) goto L96
            int r1 = (r8 > r6 ? 1 : (r8 == r6 ? 0 : -1))
            if (r1 <= 0) goto Ld0
        L96:
            r1 = -1
            r2.moveToPosition(r1)     // Catch: java.lang.Throwable -> Ld5
            r1 = 0
        L9b:
            boolean r5 = r2.moveToNext()     // Catch: java.lang.Throwable -> Ld5
            if (r5 == 0) goto Lc9
            long r5 = r2.getLong(r10)     // Catch: java.lang.Throwable -> Ld5
            long r7 = r2.getLong(r11)     // Catch: java.lang.Throwable -> Ld5
            java.lang.Long r9 = java.lang.Long.valueOf(r5)     // Catch: java.lang.Throwable -> Ld5
            java.lang.Object r9 = r0.get(r9)     // Catch: java.lang.Throwable -> Ld5
            java.lang.Long r9 = (java.lang.Long) r9     // Catch: java.lang.Throwable -> Ld5
            if (r9 == 0) goto Lc1
            long r12 = r9.longValue()     // Catch: java.lang.Throwable -> Ld5
            int r9 = (r7 > r12 ? 1 : (r7 == r12 ? 0 : -1))
            if (r9 <= 0) goto Lbe
            goto Lc1
        Lbe:
            r9 = r21
            goto Lc8
        Lc1:
            long r7 = r7 / r3
            r9 = r21
            addPlayedRadio(r9, r5, r7)     // Catch: java.lang.Throwable -> Ld5
            r1 = 1
        Lc8:
            goto L9b
        Lc9:
            r9 = r21
            if (r1 == 0) goto Ld0
            enforceMaxItemsLimit(r21)     // Catch: java.lang.Throwable -> Ld5
        Ld0:
            com.google.android.music.utils.IOUtils.safeClose(r2)
            return
        Ld5:
            r0 = move-exception
            com.google.android.music.utils.IOUtils.safeClose(r2)
            goto Ldb
        Lda:
            throw r0
        Ldb:
            goto Lda
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.music.store.RecentItemsManager.addRecentlyPlayedRadio(com.google.android.music.store.DatabaseWrapper):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0099 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x009a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void addRecentlyAddedAlbums(com.google.android.music.store.DatabaseWrapper r21) {
        /*
            Method dump skipped, instructions count: 309
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.music.store.RecentItemsManager.addRecentlyAddedAlbums(com.google.android.music.store.DatabaseWrapper):void");
    }

    private static void deleteIdenticalNautilusAlbum(DatabaseWrapper db, String metajamId) {
        if (!TextUtils.isEmpty(metajamId)) {
            db.delete("RECENT", "RECENT.RecentNautilusAlbumId=?", new String[]{metajamId});
        }
    }

    private static void populateAlbumAddedReason(DatabaseWrapper db) {
        db.execSQL("UPDATE RECENT SET RecentReason = CASE (SELECT TrackType FROM MUSIC WHERE AlbumId=RecentAlbumId AND FileDate=ItemDate LIMIT 1) WHEN 1 THEN 2 ELSE 3 END  WHERE RecentAlbumId NOT NULL AND RecentReason=0");
    }

    private static void enforceMaxItemsLimit(DatabaseWrapper db) {
        removeInvalidItems(db);
        deleteItemsAndCloseCursor(db, db.query("RECENT", new String[]{"RecentId"}, "NOT RecentReason IN (7,8,4,9)", (String[]) null, (String) null, (String) null, "Priority DESC, ItemDate DESC", String.valueOf(String.valueOf(201)).concat(",10000")));
    }

    private static int deleteDuplicateNautilusAlbums(DatabaseWrapper db) {
        int delete = db.delete("RECENT", "EXISTS (SELECT 1 FROM RECENT JOIN MUSIC ON RECENT.RecentAlbumId = MUSIC.AlbumId AND StoreAlbumId=RECENT.RecentNautilusAlbumId AND TrackType =?  AND ItemDate > RECENT.ItemDate LIMIT 1)", new String[]{Integer.toString(5)});
        if (LOGV && delete > 0) {
            StringBuilder sb = new StringBuilder(46);
            sb.append("Deleted ");
            sb.append(delete);
            sb.append(" duplicated nautilus albums");
            Log.v("RecentItemsManager", sb.toString());
        }
        return delete;
    }

    private static void removeInvalidItems(DatabaseWrapper db) {
        int delete = db.delete("RECENT", "(RecentListId NOT NULL AND NOT EXISTS(SELECT LISTS.Id FROM LISTS WHERE LISTS.Id=RecentListId)) OR (RecentAlbumId NOT NULL AND NOT EXISTS(SELECT MUSIC.AlbumId FROM MUSIC WHERE MUSIC.AlbumId=RecentAlbumId AND +Domain=0)) OR (RecentRadioId NOT NULL AND NOT EXISTS(SELECT Id FROM RADIO_STATIONS WHERE Id=RecentRadioId)) OR (RecentSeriesMetajamId NOT NULL AND NOT EXISTS(SELECT SourceId FROM PODCAST_SERIES WHERE SourceId=RecentSeriesMetajamId)) OR (RecentListId NOT NULL AND RecentReason IN (7,8,4,9) AND NOT EXISTS(SELECT LISTS.Id FROM LISTS WHERE LISTS.Id=RecentListId AND LISTS.ListType=51)) OR (RecentRadioId NOT NULL AND RecentReason IN (7,8,4,9) AND NOT EXISTS(SELECT Id FROM RADIO_STATIONS WHERE Id=RecentRadioId AND SourceId IS NULL))", null);
        if (delete > 0) {
            StringBuilder sb = new StringBuilder(41);
            sb.append("Deleted ");
            sb.append(delete);
            sb.append(" invalid recent items.");
            Log.i("RecentItemsManager", sb.toString());
        }
    }

    private static int deleteItemsAndCloseCursor(DatabaseWrapper db, Cursor cursor) {
        if (cursor == null) {
            return 0;
        }
        try {
            if (cursor.getCount() <= 0) {
                return 0;
            }
            StringBuffer stringBuffer = new StringBuffer(cursor.getCount() * 2);
            while (cursor.moveToNext()) {
                stringBuffer.append(cursor.getLong(0));
                stringBuffer.append(',');
            }
            stringBuffer.deleteCharAt(stringBuffer.length() - 1);
            String valueOf = String.valueOf(stringBuffer);
            StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 14);
            sb.append("RecentId IN (");
            sb.append(valueOf);
            sb.append(")");
            return db.delete("RECENT", sb.toString(), null);
        } finally {
            IOUtils.safeClose(cursor);
        }
    }

    public static void insertLockerRecommendations(Context context, ListenNowRecommendationsJson response) {
        if (response == null || response.mListenNowItems == null || response.mListenNowItems.isEmpty()) {
            Log.w("MusicSyncAdapter", "No listen now recommendations");
            return;
        }
        Store store = Store.getInstance(context);
        DatabaseWrapper beginWriteTxn = store.beginWriteTxn();
        Object obj = new Object();
        MusicPreferences musicPreferences = MusicPreferences.getMusicPreferences(context, obj);
        try {
            cleanUpRecommendations(beginWriteTxn);
            int i = 0;
            for (ListenNowItemJson listenNowItemJson : response.mListenNowItems) {
                if (i == 100) {
                    break;
                } else if (listenNowItemJson.mType == ListenNowItemJson.ListenNowItemIdJson.IdType.ALBUM.getRemoteValue()) {
                    insertAlbumRecommendation(beginWriteTxn, listenNowItemJson);
                    i++;
                } else if (listenNowItemJson.mType == ListenNowItemJson.ListenNowItemIdJson.IdType.PLAYLIST.getRemoteValue()) {
                    insertPlaylistRecommendation(context, beginWriteTxn, listenNowItemJson, musicPreferences.getStreamingAccount());
                } else if (listenNowItemJson.mType == ListenNowItemJson.ListenNowItemIdJson.IdType.RADIO_STATION.getRemoteValue()) {
                    insertRadioRecommendation(beginWriteTxn, listenNowItemJson, musicPreferences.getStreamingAccount());
                    i++;
                } else {
                    String valueOf = String.valueOf(listenNowItemJson);
                    StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 41);
                    sb.append("Unknown Locker Recommendation, dropping: ");
                    sb.append(valueOf);
                    Log.w("RecentItemsManager", sb.toString());
                }
            }
            store.endWriteTxn(beginWriteTxn, true);
            MusicPreferences.releaseMusicPreferences(obj);
            notifyContentChange(context);
        } catch (Throwable th) {
            store.endWriteTxn(beginWriteTxn, false);
            MusicPreferences.releaseMusicPreferences(obj);
            throw th;
        }
    }

    private static void cleanUpRecommendations(DatabaseWrapper db) {
        db.delete("RECENT", "RecentReason IN (7,8,4,9)", null);
        db.delete("RADIO_STATIONS", "SourceId IS NULL", null);
        db.delete("LISTS", "ListType=?", new String[]{String.valueOf(51)});
    }

    private static void insertAlbumRecommendation(DatabaseWrapper db, ListenNowItemJson item) {
        addNautilusAlbum(db, item.mAlbum.mId.mMetajamId, item.mAlbum.mId.mTitle, getCombinedImageUrls(item), item.mAlbum.mId.mArtist, item.mAlbum.mArtistMetajamId, item.mAlbum.mArtistProfileImage != null ? item.mAlbum.mArtistProfileImage.mUrl : null, item.mAlbum.mDescription, ExplicitType.fromCloudType(item.mAlbum.mExplicitType), MainstageContract.translateLockerRecommendationReason(item.mSuggestionReason), item.mSuggestionText);
    }

    private static void insertRadioRecommendation(DatabaseWrapper db, ListenNowItemJson item, Account account) {
        if (item.mRadioStation.mId.mSeeds == null || item.mRadioStation.mId.mSeeds.isEmpty()) {
            Log.w("RecentItemsManager", "Empty seed for radio recommendation, skipping");
            return;
        }
        Pair<String, Integer> sourceIdAndType = item.mRadioStation.mId.mSeeds.get(0).getSourceIdAndType();
        ImageRefJson findImage = ImageRefJson.findImage(item.compositeArtImageRefs, 1);
        ImageRefJson findImage2 = ImageRefJson.findImage(item.compositeArtImageRefs, 2);
        if (findImage2 == null) {
            findImage2 = ImageRefJson.findImage(item.compositeArtImageRefs, 4);
        }
        String str = null;
        String str2 = findImage == null ? null : findImage.mUrl;
        String str3 = findImage2 == null ? null : findImage2.mUrl;
        String str4 = sourceIdAndType.first;
        int intValue = sourceIdAndType.second.intValue();
        String str5 = item.mRadioStation.mName;
        String combinedImageUrls = getCombinedImageUrls(item);
        String str6 = item.mRadioStation.mDescription;
        String str7 = item.mRadioStation.mHighlightColor;
        if (item.mRadioStation.mProfileImage != null) {
            str = item.mRadioStation.mProfileImage.mUrl;
        }
        addRecommendedRadio(db, account, str4, intValue, str5, combinedImageUrls, str2, str3, str6, str7, str, MainstageContract.translateLockerRecommendationReason(item.mSuggestionReason), item.mSuggestionText);
    }

    private static void insertPlaylistRecommendation(Context context, DatabaseWrapper db, ListenNowItemJson item, Account account) {
        String str;
        String str2 = item.mPlaylist.mName;
        String str3 = item.mPlaylist.mOwner;
        if (item.mPlaylist.mOwnerProfileImage != null) {
            str = item.mPlaylist.mOwnerProfileImage.mUrl;
        } else {
            str = null;
        }
        addRecommendedPlaylist(context, db, account, str2, str3, str, item.mPlaylist.mId.mShareToken, getCombinedImageUrls(item), item.mPlaylist.mDescription, item.mPlaylist.mEditorArtwork != null ? item.mPlaylist.mEditorArtwork.mUrl : null, MainstageContract.translateLockerRecommendationReason(item.mSuggestionReason), item.mSuggestionText);
    }

    private static String getCombinedImageUrls(ListenNowItemJson item) {
        if (item.imageRefs != null && !item.imageRefs.isEmpty()) {
            int size = item.imageRefs.size();
            String[] strArr = new String[size];
            for (int i = 0; i < size; i++) {
                strArr[i] = item.imageRefs.get(i).mUrl;
            }
            return MusicUtils.encodeStringArray(strArr);
        }
        return null;
    }
}
