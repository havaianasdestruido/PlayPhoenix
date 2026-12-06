package com.google.android.music.store;

import android.text.TextUtils;
import com.google.android.music.utils.ColumnIndexableCursor;
import com.google.android.music.utils.IOUtils;

/* loaded from: classes2.dex */
public class SearchManagerHandler {
    private static final String[] FINDO_COLUMNS = {"_id", "suggest_icon_1", "suggest_icon_2", "suggest_text_1", "suggest_text_2", "suggest_intent_data", "suggest_target_type", "suggest_intent_extra_data", "suggest_group"};
    private static final String[] QUERY_COLUMNS = {"_id", "suggest_icon_1", "suggest_icon_large", "suggest_text_1", "suggest_text_2", "suggest_intent_data"};

    /* JADX WARN: Removed duplicated region for block: B:26:0x01c9 A[LOOP:0: B:23:0x015a->B:26:0x01c9, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x01c5 A[EDGE_INSN: B:68:0x01c5->B:25:0x01c5 ?: BREAK  , SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static android.database.Cursor getMixedResultsCursor(android.content.Context r22, final java.lang.String r23, final java.lang.String r24) {
        /*
            Method dump skipped, instructions count: 746
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.music.store.SearchManagerHandler.getMixedResultsCursor(android.content.Context, java.lang.String, java.lang.String):android.database.Cursor");
    }

    private static int getArtistTracksCount(DatabaseWrapper db, String artistName) {
        ColumnIndexableCursor columnIndexableCursor = null;
        try {
            columnIndexableCursor = db.rawQuery("SELECT COUNT(*) FROM MUSIC WHERE MUSIC.AlbumArtist=?", new String[]{artistName}, null);
            columnIndexableCursor.moveToFirst();
            return columnIndexableCursor.getInt(0);
        } finally {
            IOUtils.safeClose(columnIndexableCursor);
        }
    }

    private static int getAlbumTracksCount(DatabaseWrapper db, String albumName) {
        ColumnIndexableCursor columnIndexableCursor = null;
        try {
            columnIndexableCursor = db.rawQuery("SELECT COUNT(*) FROM MUSIC WHERE Album=?", new String[]{albumName}, null);
            columnIndexableCursor.moveToFirst();
            return columnIndexableCursor.getInt(0);
        } finally {
            IOUtils.safeClose(columnIndexableCursor);
        }
    }

    private static int getPlaylistTracksCount(DatabaseWrapper db, String listName) {
        ColumnIndexableCursor rawQuery;
        ColumnIndexableCursor columnIndexableCursor = null;
        try {
            rawQuery = db.rawQuery("SELECT Id FROM LISTS WHERE Name=?", new String[]{listName}, null);
        } catch (Throwable th) {
            th = th;
        }
        try {
            rawQuery.moveToFirst();
            int i = rawQuery.getInt(0);
            IOUtils.safeClose(rawQuery);
            columnIndexableCursor = db.rawQuery("SELECT COUNT(*) FROM LISTITEMS WHERE ListId=?", new String[]{Integer.toString(i)}, null);
            columnIndexableCursor.moveToFirst();
            int i2 = columnIndexableCursor.getInt(0);
            IOUtils.safeClose(columnIndexableCursor);
            return i2;
        } catch (Throwable th2) {
            th = th2;
            columnIndexableCursor = rawQuery;
            IOUtils.safeClose(columnIndexableCursor);
            throw th;
        }
    }

    private static String getArtistForSong(DatabaseWrapper db, String songTitle) {
        ColumnIndexableCursor columnIndexableCursor = null;
        try {
            columnIndexableCursor = db.rawQuery("SELECT Artist FROM MUSIC WHERE Title=?", new String[]{songTitle}, null);
            columnIndexableCursor.moveToFirst();
            return columnIndexableCursor.getString(0);
        } finally {
            IOUtils.safeClose(columnIndexableCursor);
        }
    }

    public static String processSFinderQuery(String query) {
        if (TextUtils.isEmpty(query)) {
            return "";
        }
        StringBuilder sb = new StringBuilder(query.length());
        int i = -1;
        for (int i2 = 0; i2 < query.length(); i2++) {
            char charAt = query.charAt(i2);
            if (charAt == '\n') {
                i = i2;
            } else if (charAt == '&') {
                if (i > -1 && i + 1 == i2) {
                    sb.append(' ');
                } else {
                    sb.append(charAt);
                }
            } else {
                sb.append(charAt);
            }
        }
        return sb.toString();
    }
}
