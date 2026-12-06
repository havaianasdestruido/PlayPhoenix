package com.google.android.music.store;

import android.content.ContentValues;
import android.support.v4.util.Pair;
import com.google.android.music.utils.ColumnIndexableCursor;
import com.google.android.music.utils.DbUtils;
import com.google.android.music.utils.IOUtils;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

/* loaded from: classes2.dex */
class PlaylistItemRelinkerDatabaseRepository {
    public List<Pair<String, String>> getOrphanedFileLocationsAndUuids(DatabaseWrapper db, Set<String> uuidStrings) {
        String makePlaceHolders = DbUtils.makePlaceHolders(uuidStrings.size());
        StringBuilder sb = new StringBuilder(String.valueOf(makePlaceHolders).length() + 166);
        sb.append("SELECT DISTINCT SideloadedFileLocation, SideloadedVolumeUuid FROM LISTITEMS WHERE SideloadedVolumeUuid IN (");
        sb.append(makePlaceHolders);
        sb.append(") AND ");
        sb.append("LISTITEMS");
        sb.append(".");
        sb.append("MusicId");
        sb.append(" NOT IN (SELECT ");
        sb.append("MUSIC.Id");
        sb.append(" FROM ");
        sb.append("MUSIC");
        sb.append(")");
        ColumnIndexableCursor rawQuery = db.rawQuery(sb.toString(), (String[]) uuidStrings.toArray(new String[uuidStrings.size()]));
        if (rawQuery == null) {
            return new ArrayList();
        }
        try {
            ArrayList arrayList = new ArrayList();
            while (rawQuery.moveToNext()) {
                arrayList.add(new Pair(rawQuery.getString("SideloadedFileLocation"), rawQuery.getString("SideloadedVolumeUuid")));
            }
            return arrayList;
        } finally {
            IOUtils.safeClose(rawQuery);
        }
    }

    public boolean relinkFilePathToMusicId(DatabaseWrapper db, String relativePath, String uuidString, long musicId) {
        ContentValues contentValues = new ContentValues(1);
        contentValues.put("MusicId", Long.valueOf(musicId));
        return db.update("LISTITEMS", contentValues, "SideloadedFileLocation=? AND SideloadedVolumeUuid=?", new String[]{relativePath, uuidString}) > 0;
    }
}
