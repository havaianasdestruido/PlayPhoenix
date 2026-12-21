package com.google.android.music.store;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.MatrixCursor;
import com.google.android.music.Provider;
import com.google.android.music.download.ContentIdentifier;
import com.google.android.music.download.cp.CpUtils;
import com.google.android.music.log.Log;
import com.google.android.music.utils.ColumnIndexableCursor;
import com.google.android.music.utils.DbUtils;
import com.google.android.music.utils.IOUtils;
import com.google.android.music.utils.MatrixCursorBuilder;
import com.google.common.base.Preconditions;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes2.dex */
public class MusicFileDatabaseRepository {
    private Store mStore;

    public MusicFileDatabaseRepository(Store store) {
        this.mStore = store;
    }

    public List<Long> getMusicIdsForSourceIds(DatabaseWrapper db, List<Long> sourceIds, int account) {
        Preconditions.checkNotNull(sourceIds);
        ArrayList arrayList = new ArrayList();
        arrayList.add("SourceId");
        MatrixCursorBuilder matrixCursorBuilder = new MatrixCursorBuilder(arrayList, sourceIds.size());
        MatrixCursorBuilder.RowBuilder newRowBuilder = matrixCursorBuilder.newRowBuilder();
        for (Long l : sourceIds) {
            newRowBuilder.setIfPresent("SourceId", l);
            newRowBuilder.addRowAndReset();
        }
        Cursor musicIdsForSourceIds = getMusicIdsForSourceIds(db, matrixCursorBuilder.build(), account);
        ArrayList arrayList2 = new ArrayList(sourceIds.size());
        if (musicIdsForSourceIds == null) {
            return arrayList2;
        }
        while (musicIdsForSourceIds.moveToNext()) {
            try {
                arrayList2.add(Long.valueOf(musicIdsForSourceIds.getLong(0)));
            } finally {
                IOUtils.safeClose(musicIdsForSourceIds);
            }
        }
        return arrayList2;
    }

    public Cursor getMusicIdsForSourceIds(DatabaseWrapper db, Cursor sourceIds, int account) {
        return querySourceIds(db, new String[]{"Id"}, sourceIds, account);
    }

    public Cursor querySourceIds(DatabaseWrapper db, String[] projection, Cursor sourceIds, int account) {
        return querySourceIds(db, projection, sourceIds, account, 200);
    }

    Cursor querySourceIds(DatabaseWrapper db, String[] projection, Cursor sourceIds, int account, int chunkSize) {
        Preconditions.checkArgument(chunkSize > 0);
        String valueOf = String.valueOf(account);
        MatrixCursor matrixCursor = new MatrixCursor(projection, sourceIds.getCount());
        int i = 0;
        while (!sourceIds.isLast() && !sourceIds.isAfterLast()) {
            StringBuilder sb = new StringBuilder();
            sb.append("(");
            while (sourceIds.moveToNext()) {
                String string = sourceIds.getString(0);
                sb.append("select ");
                sb.append("'");
                sb.append(string);
                sb.append("' as sel_id, ");
                i++;
                sb.append(i);
                sb.append(" as sel_pos, ");
                sb.append("'");
                sb.append(valueOf);
                sb.append("' as sel_account");
                if (i % chunkSize == 0) {
                    break;
                } else if (!sourceIds.isLast()) {
                    sb.append(" UNION ALL ");
                }
            }
            sb.append(") as selected JOIN MUSIC ON (SourceId= selected.sel_id AND selected.sel_account = MUSIC.SourceAccount) ");
            ColumnIndexableCursor query = db.query(sb.toString(), projection, (String) null, (String[]) null, (String) null, (String) null, "selected.sel_pos");
            if (query != null) {
                while (query.moveToNext()) {
                    try {
                        DbUtils.addRowToMatrixCursor(matrixCursor, query);
                    } finally {
                        IOUtils.safeClose(query);
                    }
                }
            }
        }
        if (matrixCursor.getCount() == 0) {
            return null;
        }
        return matrixCursor;
    }

    public MusicFile getSummaryMusicFile(long musicId) throws DataNotFoundException {
        return MusicFile.getSummaryMusicFile(this.mStore, musicId);
    }

    public int countLocalMusic() {
        DatabaseWrapper beginRead = this.mStore.beginRead();
        try {
            ColumnIndexableCursor query = beginRead.query("MUSIC", new String[]{"count(1)"}, "MUSIC.SourceAccount=0", (String[]) null, (String) null, (String) null, (String) null);
            if (query != null && query.moveToFirst()) {
                int i = query.getInt(0);
                IOUtils.safeClose(query);
                this.mStore.endRead(beginRead);
                return i;
            }
            throw new RuntimeException("Failed to count local media");
        } catch (Throwable th) {
            IOUtils.safeClose(null);
            this.mStore.endRead(beginRead);
            throw th;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:5:0x0018, code lost:
        if (r5.moveToFirst() != false) goto L4;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean hasRemoteSongs(int r5) {
        /*
            r4 = this;
            com.google.android.music.store.Store r0 = r4.mStore
            r1 = 1
            java.lang.String[] r2 = new java.lang.String[r1]
            java.lang.String r5 = java.lang.Integer.toString(r5)
            r3 = 0
            r2[r3] = r5
            java.lang.String r5 = "SELECT 1 FROM MUSIC WHERE MUSIC.SourceAccount!=0 LIMIT ?,1"
            android.database.Cursor r5 = r0.executeRawQuery(r5, r2)
            if (r5 == 0) goto L20
            boolean r0 = r5.moveToFirst()     // Catch: java.lang.Throwable -> L1b
            if (r0 == 0) goto L20
            goto L21
        L1b:
            r0 = move-exception
            com.google.android.music.utils.IOUtils.safeClose(r5)
            throw r0
        L20:
            r1 = 0
        L21:
            com.google.android.music.utils.IOUtils.safeClose(r5)
            return r1
        */
        Cursor cursor = this.mStore.executeRawQuery(
                "SELECT 1 FROM MUSIC WHERE MUSIC.SourceAccount!=0 LIMIT ?,1",
                new String[]{Integer.toString(r5)});
        try {
            return cursor != null && cursor.moveToFirst();
        } finally {
            IOUtils.safeClose(cursor);
        }
    }

    public byte[] getCpData(long localMusicId, boolean initIfNeeded) throws FileNotFoundException {
        ColumnIndexableCursor columnIndexableCursor;
        String[] strArr = {"CpData", "TrackType", "Domain"};
        DatabaseWrapper beginWriteTxn = this.mStore.beginWriteTxn();
        try {
            String[] strArr2 = {Long.toString(localMusicId)};
            columnIndexableCursor = beginWriteTxn.query("MUSIC", strArr, "Id=?", strArr2, (String) null, (String) null, (String) null);
            if (columnIndexableCursor != null) {
                try {
                    if (columnIndexableCursor.moveToFirst()) {
                        if (!columnIndexableCursor.isNull(0)) {
                            byte[] blob = columnIndexableCursor.getBlob(0);
                            IOUtils.safeClose(columnIndexableCursor);
                            this.mStore.endWriteTxn(beginWriteTxn, false);
                            return blob;
                        }
                        if (initIfNeeded) {
                            int i = columnIndexableCursor.getInt(1);
                            if (!ContentIdentifier.Domain.NAUTILUS.equals(ContentIdentifier.Domain.fromDBValue(columnIndexableCursor.getInt(2))) && i != 4 && i != 5) {
                            }
                            byte[] newCpData = CpUtils.newCpData();
                            ContentValues contentValues = new ContentValues();
                            contentValues.put("CpData", newCpData);
                            int update = beginWriteTxn.update("MUSIC", contentValues, "Id=?", strArr2);
                            if (update == 1) {
                                IOUtils.safeClose(columnIndexableCursor);
                                this.mStore.endWriteTxn(beginWriteTxn, true);
                                return newCpData;
                            }
                            StringBuilder sb = new StringBuilder(41);
                            sb.append("Unexpected number of updates: ");
                            sb.append(update);
                            throw new IllegalStateException(sb.toString());
                        }
                        IOUtils.safeClose(columnIndexableCursor);
                        this.mStore.endWriteTxn(beginWriteTxn, false);
                        return null;
                    }
                } catch (Throwable th) {
                    th = th;
                    IOUtils.safeClose(columnIndexableCursor);
                    this.mStore.endWriteTxn(beginWriteTxn, false);
                    throw th;
                }
            }
            StringBuilder sb2 = new StringBuilder(59);
            sb2.append("Requested music file is not found. Id: ");
            sb2.append(localMusicId);
            throw new FileNotFoundException(sb2.toString());
        } catch (Throwable th) {
            columnIndexableCursor = null;
        }
        throw new AssertionError("Unreachable");
    }

    public int updateRatingBySongId(long songId, int rating, long timestampMicrosec) {
        MusicFile.throwIfInvalidRating(rating);
        ContentValues contentValues = new ContentValues(3);
        contentValues.put("Rating", Integer.valueOf(rating));
        contentValues.put("RatingTimestampMicrosec", Long.valueOf(timestampMicrosec));
        DatabaseWrapper beginWriteTxn = this.mStore.beginWriteTxn();
        try {
            int update = beginWriteTxn.update("MUSIC", contentValues, "SongId=? AND RatingTimestampMicrosec<=?", new String[]{Long.toString(songId), Long.toString(timestampMicrosec)});
            this.mStore.endWriteTxn(beginWriteTxn, true);
            return update;
        } catch (Throwable th) {
            this.mStore.endWriteTxn(beginWriteTxn, false);
            throw th;
        }
    }

    public int updateRating(long musicId, int rating, long timestampMicrosec) {
        try {
            return updateRatingBySongId(this.mStore.getSongId(musicId), rating, timestampMicrosec);
        } catch (FileNotFoundException e) {
            Log.w("MusicFileDbRepo", "update Rating: File not found", e);
            return 0;
        }
    }

    public boolean isLocalCopyCp(long localMusicId) {
        boolean z = false;
        Cursor executeRawQuery = this.mStore.executeRawQuery("SELECT 1 FROM MUSIC WHERE Id=?AND CpData NOT NULL AND LocalCopyType IN (100,200)", new String[]{Long.toString(localMusicId)});
        if (executeRawQuery != null) {
            try {
                if (executeRawQuery.moveToFirst()) {
                    z = true;
                }
            } finally {
                IOUtils.safeClose(executeRawQuery);
            }
        }
        return z;
    }

    public static Provider<MusicFileDatabaseRepository> newProvider(final Context context) {
        return new Provider<MusicFileDatabaseRepository>() { // from class: com.google.android.music.store.MusicFileDatabaseRepository.1
            private MusicFileDatabaseRepository mMusicFileDatabaseRepository;

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.google.android.music.Provider
            public synchronized MusicFileDatabaseRepository get() {
                if (this.mMusicFileDatabaseRepository == null) {
                    this.mMusicFileDatabaseRepository = new MusicFileDatabaseRepository(Store.getInstance(context));
                }
                return this.mMusicFileDatabaseRepository;
            }
        };
    }
}
