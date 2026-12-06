package com.google.android.music.store;

import android.database.Cursor;
import android.database.sqlite.SQLiteQueryBuilder;
import android.util.Log;
import com.google.android.gsf.Gservices;
import com.google.android.music.download.ContentIdentifier;
import com.google.android.music.utils.DbUtils;
import com.google.android.music.utils.IOUtils;
import java.util.Collection;

/* loaded from: classes2.dex */
public class AutoCacheManager {
    private Store mStore;

    public AutoCacheManager(Store store) {
        this.mStore = store;
    }

    public ContentIdentifier[] getNextAutoCacheDownloads(int limit, Collection<Long> blacklistIds) {
        Cursor doAutoCacheQuery = doAutoCacheQuery(new String[]{"MUSIC.Id", "Domain"}, limit, blacklistIds);
        if (doAutoCacheQuery != null) {
            try {
                ContentIdentifier[] contentIdentifierArr = new ContentIdentifier[doAutoCacheQuery.getCount()];
                int i = 0;
                while (doAutoCacheQuery.moveToNext()) {
                    int i2 = i + 1;
                    contentIdentifierArr[i] = new ContentIdentifier(doAutoCacheQuery.getLong(0), ContentIdentifier.Domain.fromDBValue(doAutoCacheQuery.getInt(1)));
                    i = i2;
                }
                return contentIdentifierArr;
            } finally {
                IOUtils.safeClose(doAutoCacheQuery);
            }
        }
        return null;
    }

    public long getRemainingSizeToAutoCache() {
        Cursor doAutoCacheQuery = doAutoCacheQuery(new String[]{"SUM(Size)"}, -1, null);
        if (doAutoCacheQuery != null) {
            try {
                if (doAutoCacheQuery.moveToFirst()) {
                    return doAutoCacheQuery.getLong(0);
                }
                return 0L;
            } finally {
                IOUtils.safeClose(doAutoCacheQuery);
            }
        }
        return 0L;
    }

    private Cursor doAutoCacheQuery(String[] projection, int limit, Collection<Long> blacklistIds) {
        String str;
        int i = Gservices.getInt(this.mStore.getContext().getApplicationContext().getContentResolver(), "music_autocache_num_suggested_mixes", 4);
        int i2 = Gservices.getInt(this.mStore.getContext().getApplicationContext().getContentResolver(), "music_autocache_suggested_mix_size", 10);
        if (i <= 0 || i > 100 || i2 <= 0 || i2 > 1000) {
            Log.w("AutoCacheManager", String.format("Invalid limit(s): numSuggestedMixes=%d, numTracksPerMix=%d", Integer.valueOf(i), Integer.valueOf(i2)));
            return null;
        }
        SQLiteQueryBuilder sQLiteQueryBuilder = new SQLiteQueryBuilder();
        StringBuilder sb = new StringBuilder(177);
        sb.append("(SELECT SeedListId,SeedOrder FROM SUGGESTED_SEEDS ORDER BY SeedOrder LIMIT ");
        sb.append(i);
        sb.append(")");
        sb.append(" JOIN LISTITEMS ON SeedListId=LISTITEMS.ListId");
        sb.append(" JOIN MUSIC ON (LISTITEMS.MusicId=MUSIC.Id) ");
        sQLiteQueryBuilder.setTables(sb.toString());
        DatabaseWrapper beginRead = this.mStore.beginRead();
        try {
            StringBuilder sb2 = new StringBuilder(58);
            sb2.append("LocalCopyType IN (0, 300) AND ClientPosition < ");
            sb2.append(i2);
            String sb3 = sb2.toString();
            if (blacklistIds != null && !blacklistIds.isEmpty()) {
                String valueOf = String.valueOf(sb3);
                String notInClause = DbUtils.getNotInClause("MUSIC.Id", blacklistIds);
                StringBuilder sb4 = new StringBuilder(String.valueOf(valueOf).length() + 5 + String.valueOf(notInClause).length());
                sb4.append(valueOf);
                sb4.append(" AND ");
                sb4.append(notInClause);
                str = sb4.toString();
            } else {
                str = sb3;
            }
            return beginRead.query(sQLiteQueryBuilder, projection, str, (String[]) null, (String) null, (String) null, "SeedOrder,ClientPosition", limit != -1 ? Integer.toString(limit) : null);
        } finally {
            this.mStore.endRead(beginRead);
        }
    }
}
