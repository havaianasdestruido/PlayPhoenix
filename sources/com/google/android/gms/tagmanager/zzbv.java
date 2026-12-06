package com.google.android.gms.tagmanager;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.database.sqlite.SQLiteOpenHelper;
import android.os.Build;
import android.text.TextUtils;
import com.google.android.gms.common.util.Clock;
import com.google.android.gms.tagmanager.zzcs;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class zzbv implements zzap {
    private static final String zzaed = String.format("CREATE TABLE IF NOT EXISTS %s ( '%s' INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, '%s' INTEGER NOT NULL, '%s' TEXT NOT NULL,'%s' INTEGER NOT NULL);", "gtm_hits", "hit_id", "hit_time", "hit_url", "hit_first_send_time");
    private final Context mContext;
    private final zzb zzcve;
    private volatile zzz zzcvf;
    private final zzaq zzcvg;
    private final String zzcvh;
    private long zzcvi;
    private final int zzcvj;
    private Clock zzvi;

    /* loaded from: classes.dex */
    class zza implements zzcs.zza {
        zza() {
        }

        @Override // com.google.android.gms.tagmanager.zzcs.zza
        public void zza(zzam zzamVar) {
            zzbv.this.zzz(zzamVar.zzXI());
        }

        @Override // com.google.android.gms.tagmanager.zzcs.zza
        public void zzb(zzam zzamVar) {
            zzbv.this.zzz(zzamVar.zzXI());
            long zzXI = zzamVar.zzXI();
            StringBuilder sb = new StringBuilder(57);
            sb.append("Permanent failure dispatching hitId: ");
            sb.append(zzXI);
            Log.v(sb.toString());
        }

        @Override // com.google.android.gms.tagmanager.zzcs.zza
        public void zzc(zzam zzamVar) {
            long zzXJ = zzamVar.zzXJ();
            if (zzXJ == 0) {
                zzbv.this.zzn(zzamVar.zzXI(), zzbv.this.zzvi.currentTimeMillis());
            } else if (zzXJ + 14400000 < zzbv.this.zzvi.currentTimeMillis()) {
                zzbv.this.zzz(zzamVar.zzXI());
                long zzXI = zzamVar.zzXI();
                StringBuilder sb = new StringBuilder(47);
                sb.append("Giving up on failed hitId: ");
                sb.append(zzXI);
                Log.v(sb.toString());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class zzb extends SQLiteOpenHelper {
        private boolean zzcvl;
        private long zzcvm;

        zzb(Context context, String str) {
            super(context, str, (SQLiteDatabase.CursorFactory) null, 1);
            this.zzcvm = 0L;
        }

        private boolean zza(String str, SQLiteDatabase sQLiteDatabase) {
            Cursor cursor = null;
            try {
                try {
                    cursor = sQLiteDatabase.query("SQLITE_MASTER", new String[]{"name"}, "name=?", new String[]{str}, null, null, null);
                    boolean moveToFirst = cursor.moveToFirst();
                    if (cursor != null) {
                        cursor.close();
                    }
                    return moveToFirst;
                } catch (SQLiteException e) {
                    String valueOf = String.valueOf(str);
                    Log.w(valueOf.length() != 0 ? "Error querying for table ".concat(valueOf) : new String("Error querying for table "));
                    if (cursor != null) {
                        cursor.close();
                    }
                    return false;
                }
            } catch (Throwable th) {
                if (cursor != null) {
                    cursor.close();
                }
                throw th;
            }
        }

        private void zzm(SQLiteDatabase sQLiteDatabase) {
            Cursor rawQuery = sQLiteDatabase.rawQuery("SELECT * FROM gtm_hits WHERE 0", null);
            HashSet hashSet = new HashSet();
            try {
                for (String str : rawQuery.getColumnNames()) {
                    hashSet.add(str);
                }
                rawQuery.close();
                if (!hashSet.remove("hit_id") || !hashSet.remove("hit_url") || !hashSet.remove("hit_time") || !hashSet.remove("hit_first_send_time")) {
                    throw new SQLiteException("Database column missing");
                }
                if (!hashSet.isEmpty()) {
                    throw new SQLiteException("Database has extra columns");
                }
            } catch (Throwable th) {
                rawQuery.close();
                throw th;
            }
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public SQLiteDatabase getWritableDatabase() {
            if (!this.zzcvl || this.zzcvm + 3600000 <= zzbv.this.zzvi.currentTimeMillis()) {
                SQLiteDatabase sQLiteDatabase = null;
                this.zzcvl = true;
                this.zzcvm = zzbv.this.zzvi.currentTimeMillis();
                try {
                    sQLiteDatabase = super.getWritableDatabase();
                } catch (SQLiteException e) {
                    zzbv.this.mContext.getDatabasePath(zzbv.this.zzcvh).delete();
                }
                if (sQLiteDatabase == null) {
                    sQLiteDatabase = super.getWritableDatabase();
                }
                this.zzcvl = false;
                return sQLiteDatabase;
            }
            throw new SQLiteException("Database creation failed");
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onCreate(SQLiteDatabase sQLiteDatabase) {
            zzah.zzbC(sQLiteDatabase.getPath());
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onOpen(SQLiteDatabase sQLiteDatabase) {
            if (Build.VERSION.SDK_INT < 15) {
                Cursor rawQuery = sQLiteDatabase.rawQuery("PRAGMA journal_mode=memory", null);
                try {
                    rawQuery.moveToFirst();
                } finally {
                    rawQuery.close();
                }
            }
            if (zza("gtm_hits", sQLiteDatabase)) {
                zzm(sQLiteDatabase);
            } else {
                sQLiteDatabase.execSQL(zzbv.zzaed);
            }
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzbv(zzaq zzaqVar, Context context) {
        this(zzaqVar, context, "gtm_urls.db", 2000);
    }

    zzbv(zzaq zzaqVar, Context context, String str, int i) {
        this.mContext = context.getApplicationContext();
        this.zzcvh = str;
        this.zzcvg = zzaqVar;
        this.zzvi = com.google.android.gms.common.util.zzh.zzAM();
        this.zzcve = new zzb(this.mContext, this.zzcvh);
        this.zzcvf = new zzcs(this.mContext, new zza());
        this.zzcvi = 0L;
        this.zzcvj = i;
    }

    private void zzXV() {
        int zzXW = (zzXW() - this.zzcvj) + 1;
        if (zzXW > 0) {
            List<String> zzws = zzws(zzXW);
            int size = zzws.size();
            StringBuilder sb = new StringBuilder(51);
            sb.append("Store full, deleting ");
            sb.append(size);
            sb.append(" hits to make room.");
            Log.v(sb.toString());
            zzj((String[]) zzws.toArray(new String[0]));
        }
    }

    private void zzh(long j, String str) {
        SQLiteDatabase zzjL = zzjL("Error opening database for putHit");
        if (zzjL == null) {
            return;
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("hit_time", Long.valueOf(j));
        contentValues.put("hit_url", str);
        contentValues.put("hit_first_send_time", (Integer) 0);
        try {
            zzjL.insert("gtm_hits", null, contentValues);
            this.zzcvg.zzby(false);
        } catch (SQLiteException e) {
            Log.w("Error storing hit");
        }
    }

    private SQLiteDatabase zzjL(String str) {
        try {
            return this.zzcve.getWritableDatabase();
        } catch (SQLiteException e) {
            Log.w(str);
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzn(long j, long j2) {
        SQLiteDatabase zzjL = zzjL("Error opening database for getNumStoredHits.");
        if (zzjL == null) {
            return;
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("hit_first_send_time", Long.valueOf(j2));
        try {
            zzjL.update("gtm_hits", contentValues, "hit_id=?", new String[]{String.valueOf(j)});
        } catch (SQLiteException e) {
            StringBuilder sb = new StringBuilder(69);
            sb.append("Error setting HIT_FIRST_DISPATCH_TIME for hitId: ");
            sb.append(j);
            Log.w(sb.toString());
            zzz(j);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzz(long j) {
        zzj(new String[]{String.valueOf(j)});
    }

    @Override // com.google.android.gms.tagmanager.zzap
    public void dispatch() {
        Log.v("GTM Dispatch running...");
        if (this.zzcvf.zzXB()) {
            List<zzam> zzwt = zzwt(40);
            if (zzwt.isEmpty()) {
                Log.v("...nothing to dispatch");
                this.zzcvg.zzby(true);
                return;
            }
            this.zzcvf.zzah(zzwt);
            if (zzXX() > 0) {
                zzcq.zzYt().dispatch();
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x002b, code lost:
        if (r2 == null) goto L14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x002e, code lost:
        return r1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    int zzXW() {
        /*
            r4 = this;
            java.lang.String r0 = "Error opening database for getNumStoredHits."
            android.database.sqlite.SQLiteDatabase r0 = r4.zzjL(r0)
            r1 = 0
            if (r0 != 0) goto La
            return r1
        La:
            r2 = 0
            java.lang.String r3 = "SELECT COUNT(*) from gtm_hits"
            android.database.Cursor r2 = r0.rawQuery(r3, r2)     // Catch: android.database.sqlite.SQLiteException -> L22 java.lang.Throwable -> L24
            boolean r0 = r2.moveToFirst()     // Catch: android.database.sqlite.SQLiteException -> L22 java.lang.Throwable -> L24
            if (r0 == 0) goto L1c
            long r0 = r2.getLong(r1)     // Catch: android.database.sqlite.SQLiteException -> L22 java.lang.Throwable -> L24
            int r1 = (int) r0
        L1c:
            if (r2 == 0) goto L2e
        L1e:
            r2.close()
            goto L2e
        L22:
            r0 = move-exception
            goto L26
        L24:
            r0 = move-exception
            goto L2f
        L26:
            java.lang.String r0 = "Error getting numStoredHits"
            com.google.android.gms.tagmanager.Log.w(r0)     // Catch: java.lang.Throwable -> L24
            if (r2 == 0) goto L2e
            goto L1e
        L2e:
            return r1
        L2f:
            if (r2 == 0) goto L34
            r2.close()
        L34:
            goto L36
        L35:
            throw r0
        L36:
            goto L35
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.tagmanager.zzbv.zzXW():int");
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0036, code lost:
        if (r9 == null) goto L10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0039, code lost:
        return r0;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    int zzXX() {
        /*
            r10 = this;
            java.lang.String r0 = "Error opening database for getNumStoredHits."
            android.database.sqlite.SQLiteDatabase r1 = r10.zzjL(r0)
            r0 = 0
            if (r1 != 0) goto La
            return r0
        La:
            r9 = 0
            java.lang.String r2 = "gtm_hits"
            r3 = 2
            java.lang.String[] r3 = new java.lang.String[r3]     // Catch: android.database.sqlite.SQLiteException -> L2d java.lang.Throwable -> L2f
            java.lang.String r4 = "hit_id"
            r3[r0] = r4     // Catch: android.database.sqlite.SQLiteException -> L2d java.lang.Throwable -> L2f
            r4 = 1
            java.lang.String r5 = "hit_first_send_time"
            r3[r4] = r5     // Catch: android.database.sqlite.SQLiteException -> L2d java.lang.Throwable -> L2f
            java.lang.String r4 = "hit_first_send_time=0"
            r5 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            android.database.Cursor r9 = r1.query(r2, r3, r4, r5, r6, r7, r8)     // Catch: android.database.sqlite.SQLiteException -> L2d java.lang.Throwable -> L2f
            int r0 = r9.getCount()     // Catch: android.database.sqlite.SQLiteException -> L2d java.lang.Throwable -> L2f
            if (r9 == 0) goto L39
        L29:
            r9.close()
            goto L39
        L2d:
            r1 = move-exception
            goto L31
        L2f:
            r0 = move-exception
            goto L3a
        L31:
            java.lang.String r1 = "Error getting num untried hits"
            com.google.android.gms.tagmanager.Log.w(r1)     // Catch: java.lang.Throwable -> L2f
            if (r9 == 0) goto L39
            goto L29
        L39:
            return r0
        L3a:
            if (r9 == 0) goto L3f
            r9.close()
        L3f:
            goto L41
        L40:
            throw r0
        L41:
            goto L40
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.tagmanager.zzbv.zzXX():int");
    }

    @Override // com.google.android.gms.tagmanager.zzap
    public void zzg(long j, String str) {
        zznS();
        zzXV();
        zzh(j, str);
    }

    void zzj(String[] strArr) {
        SQLiteDatabase zzjL;
        if (strArr == null || strArr.length == 0 || (zzjL = zzjL("Error opening database for deleteHits.")) == null) {
            return;
        }
        boolean z = true;
        try {
            zzjL.delete("gtm_hits", String.format("HIT_ID in (%s)", TextUtils.join(",", Collections.nCopies(strArr.length, "?"))), strArr);
            zzaq zzaqVar = this.zzcvg;
            if (zzXW() != 0) {
                z = false;
            }
            zzaqVar.zzby(z);
        } catch (SQLiteException e) {
            Log.w("Error deleting hits");
        }
    }

    int zznS() {
        long currentTimeMillis = this.zzvi.currentTimeMillis();
        if (currentTimeMillis <= this.zzcvi + 86400000) {
            return 0;
        }
        this.zzcvi = currentTimeMillis;
        SQLiteDatabase zzjL = zzjL("Error opening database for deleteStaleHits.");
        if (zzjL == null) {
            return 0;
        }
        int delete = zzjL.delete("gtm_hits", "HIT_TIME < ?", new String[]{Long.toString(this.zzvi.currentTimeMillis() - 2592000000L)});
        this.zzcvg.zzby(zzXW() == 0);
        return delete;
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0054, code lost:
        if (r2 == null) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0077, code lost:
        if (r2 == null) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0079, code lost:
        r2.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x007c, code lost:
        return r1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    java.util.List<java.lang.String> zzws(int r14) {
        /*
            r13 = this;
            java.lang.String r0 = "hit_id"
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            if (r14 > 0) goto Lf
            java.lang.String r14 = "Invalid maxHits specified. Skipping"
            com.google.android.gms.tagmanager.Log.w(r14)
            return r1
        Lf:
            java.lang.String r2 = "Error opening database for peekHitIds."
            android.database.sqlite.SQLiteDatabase r3 = r13.zzjL(r2)
            if (r3 != 0) goto L18
            return r1
        L18:
            r2 = 0
            java.lang.String r4 = "gtm_hits"
            r5 = 1
            java.lang.String[] r6 = new java.lang.String[r5]     // Catch: java.lang.Throwable -> L57 android.database.sqlite.SQLiteException -> L59
            r12 = 0
            r6[r12] = r0     // Catch: java.lang.Throwable -> L57 android.database.sqlite.SQLiteException -> L59
            r7 = 0
            r8 = 0
            r9 = 0
            r10 = 0
            java.lang.String r11 = "%s ASC"
            java.lang.Object[] r5 = new java.lang.Object[r5]     // Catch: java.lang.Throwable -> L57 android.database.sqlite.SQLiteException -> L59
            r5[r12] = r0     // Catch: java.lang.Throwable -> L57 android.database.sqlite.SQLiteException -> L59
            java.lang.String r0 = java.lang.String.format(r11, r5)     // Catch: java.lang.Throwable -> L57 android.database.sqlite.SQLiteException -> L59
            java.lang.String r11 = java.lang.Integer.toString(r14)     // Catch: java.lang.Throwable -> L57 android.database.sqlite.SQLiteException -> L59
            r5 = r6
            r6 = r7
            r7 = r8
            r8 = r9
            r9 = r10
            r10 = r0
            android.database.Cursor r2 = r3.query(r4, r5, r6, r7, r8, r9, r10, r11)     // Catch: java.lang.Throwable -> L57 android.database.sqlite.SQLiteException -> L59
            boolean r14 = r2.moveToFirst()     // Catch: java.lang.Throwable -> L57 android.database.sqlite.SQLiteException -> L59
            if (r14 == 0) goto L54
        L43:
            long r3 = r2.getLong(r12)     // Catch: java.lang.Throwable -> L57 android.database.sqlite.SQLiteException -> L59
            java.lang.String r14 = java.lang.String.valueOf(r3)     // Catch: java.lang.Throwable -> L57 android.database.sqlite.SQLiteException -> L59
            r1.add(r14)     // Catch: java.lang.Throwable -> L57 android.database.sqlite.SQLiteException -> L59
            boolean r14 = r2.moveToNext()     // Catch: java.lang.Throwable -> L57 android.database.sqlite.SQLiteException -> L59
            if (r14 != 0) goto L43
        L54:
            if (r2 == 0) goto L7c
            goto L79
        L57:
            r14 = move-exception
            goto L7d
        L59:
            r14 = move-exception
            java.lang.String r0 = "Error in peekHits fetching hitIds: "
            java.lang.String r14 = r14.getMessage()     // Catch: java.lang.Throwable -> L57
            java.lang.String r14 = java.lang.String.valueOf(r14)     // Catch: java.lang.Throwable -> L57
            int r3 = r14.length()     // Catch: java.lang.Throwable -> L57
            if (r3 == 0) goto L6f
            java.lang.String r14 = r0.concat(r14)     // Catch: java.lang.Throwable -> L57
            goto L74
        L6f:
            java.lang.String r14 = new java.lang.String     // Catch: java.lang.Throwable -> L57
            r14.<init>(r0)     // Catch: java.lang.Throwable -> L57
        L74:
            com.google.android.gms.tagmanager.Log.w(r14)     // Catch: java.lang.Throwable -> L57
            if (r2 == 0) goto L7c
        L79:
            r2.close()
        L7c:
            return r1
        L7d:
            if (r2 == 0) goto L82
            r2.close()
        L82:
            goto L84
        L83:
            throw r14
        L84:
            goto L83
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.tagmanager.zzbv.zzws(int):java.util.List");
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0142  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0168 A[Catch: all -> 0x017b, TryCatch #9 {all -> 0x017b, blocks: (B:74:0x0158, B:76:0x0168, B:78:0x0172, B:77:0x016d), top: B:94:0x0158 }] */
    /* JADX WARN: Removed duplicated region for block: B:77:0x016d A[Catch: all -> 0x017b, TryCatch #9 {all -> 0x017b, blocks: (B:74:0x0158, B:76:0x0168, B:78:0x0172, B:77:0x016d), top: B:94:0x0158 }] */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0177  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0180  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.util.List<com.google.android.gms.tagmanager.zzam> zzwt(int r20) {
        /*
            Method dump skipped, instructions count: 390
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.tagmanager.zzbv.zzwt(int):java.util.List");
    }
}
