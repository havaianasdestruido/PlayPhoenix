package com.google.android.gms.analytics.internal;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.database.sqlite.SQLiteOpenHelper;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import java.io.Closeable;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class zzj extends zzd implements Closeable {
    private static final String zzaed = String.format("CREATE TABLE IF NOT EXISTS %s ( '%s' INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, '%s' INTEGER NOT NULL, '%s' TEXT NOT NULL, '%s' TEXT NOT NULL, '%s' INTEGER);", "hits2", "hit_id", "hit_time", "hit_url", "hit_string", "hit_app_id");
    private static final String zzaee = String.format("SELECT MAX(%s) FROM %s WHERE 1;", "hit_time", "hits2");
    private final zza zzaef;
    private final zzal zzaeg;
    private final zzal zzaeh;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class zza extends SQLiteOpenHelper {
        zza(Context context, String str) {
            super(context, str, (SQLiteDatabase.CursorFactory) null, 1);
        }

        private void zza(SQLiteDatabase sQLiteDatabase) {
            Set<String> zzb = zzb(sQLiteDatabase, "hits2");
            String[] strArr = {"hit_id", "hit_string", "hit_time", "hit_url"};
            for (int i = 0; i < 4; i++) {
                String str = strArr[i];
                if (!zzb.remove(str)) {
                    String valueOf = String.valueOf(str);
                    throw new SQLiteException(valueOf.length() != 0 ? "Database hits2 is missing required column: ".concat(valueOf) : new String("Database hits2 is missing required column: "));
                }
            }
            boolean z = !zzb.remove("hit_app_id");
            if (!zzb.isEmpty()) {
                throw new SQLiteException("Database hits2 has extra columns");
            }
            if (z) {
                sQLiteDatabase.execSQL("ALTER TABLE hits2 ADD COLUMN hit_app_id INTEGER");
            }
        }

        private boolean zza(SQLiteDatabase sQLiteDatabase, String str) {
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
                    zzj.this.zzc("Error querying for table", str, e);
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

        private Set<String> zzb(SQLiteDatabase sQLiteDatabase, String str) {
            HashSet hashSet = new HashSet();
            StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 22);
            sb.append("SELECT * FROM ");
            sb.append(str);
            sb.append(" LIMIT 0");
            Cursor rawQuery = sQLiteDatabase.rawQuery(sb.toString(), null);
            try {
                for (String str2 : rawQuery.getColumnNames()) {
                    hashSet.add(str2);
                }
                return hashSet;
            } finally {
                rawQuery.close();
            }
        }

        private void zzb(SQLiteDatabase sQLiteDatabase) {
            Set<String> zzb = zzb(sQLiteDatabase, "properties");
            String[] strArr = {"app_uid", "cid", "tid", "params", "adid", "hits_count"};
            for (int i = 0; i < 6; i++) {
                String str = strArr[i];
                if (!zzb.remove(str)) {
                    String valueOf = String.valueOf(str);
                    throw new SQLiteException(valueOf.length() != 0 ? "Database properties is missing required column: ".concat(valueOf) : new String("Database properties is missing required column: "));
                }
            }
            if (!zzb.isEmpty()) {
                throw new SQLiteException("Database properties table has extra columns");
            }
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public SQLiteDatabase getWritableDatabase() {
            if (zzj.this.zzaeh.zzE(3600000L)) {
                try {
                    return super.getWritableDatabase();
                } catch (SQLiteException e) {
                    zzj.this.zzaeh.start();
                    zzj.this.zzbv("Opening the database failed, dropping the table and recreating it");
                    zzj.this.getContext().getDatabasePath(zzj.this.zznV()).delete();
                    try {
                        SQLiteDatabase writableDatabase = super.getWritableDatabase();
                        zzj.this.zzaeh.clear();
                        return writableDatabase;
                    } catch (SQLiteException e2) {
                        zzj.this.zze("Failed to open freshly created database", e2);
                        throw e2;
                    }
                }
            }
            throw new SQLiteException("Database open failed");
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onCreate(SQLiteDatabase sQLiteDatabase) {
            zzy.zzbC(sQLiteDatabase.getPath());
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
            if (zza(sQLiteDatabase, "hits2")) {
                zza(sQLiteDatabase);
            } else {
                sQLiteDatabase.execSQL(zzj.zzaed);
            }
            if (zza(sQLiteDatabase, "properties")) {
                zzb(sQLiteDatabase);
            } else {
                sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS properties ( app_uid INTEGER NOT NULL, cid TEXT NOT NULL, tid TEXT NOT NULL, params TEXT NOT NULL, adid INTEGER NOT NULL, hits_count INTEGER NOT NULL, PRIMARY KEY (app_uid, cid, tid)) ;");
            }
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzj(zzf zzfVar) {
        super(zzfVar);
        this.zzaeg = new zzal(zznq());
        this.zzaeh = new zzal(zznq());
        this.zzaef = new zza(zzfVar.getContext(), zznV());
    }

    private static String zzT(Map<String, String> map) {
        com.google.android.gms.common.internal.zzac.zzC(map);
        Uri.Builder builder = new Uri.Builder();
        for (Map.Entry<String, String> entry : map.entrySet()) {
            builder.appendQueryParameter(entry.getKey(), entry.getValue());
        }
        String encodedQuery = builder.build().getEncodedQuery();
        return encodedQuery == null ? "" : encodedQuery;
    }

    private long zza(String str, String[] strArr, long j) {
        Cursor cursor = null;
        try {
            try {
                cursor = getWritableDatabase().rawQuery(str, strArr);
                if (cursor.moveToFirst()) {
                    return cursor.getLong(0);
                }
                if (cursor != null) {
                    cursor.close();
                }
                return j;
            } catch (SQLiteException e) {
                zzd("Database error", str, e);
                throw e;
            }
        } finally {
            if (cursor != null) {
                cursor.close();
            }
        }
    }

    private long zzb(String str, String[] strArr) {
        Cursor cursor = null;
        try {
            try {
                Cursor rawQuery = getWritableDatabase().rawQuery(str, strArr);
                if (rawQuery.moveToFirst()) {
                    long j = rawQuery.getLong(0);
                    if (rawQuery != null) {
                        rawQuery.close();
                    }
                    return j;
                }
                throw new SQLiteException("Database returned empty set");
            } catch (SQLiteException e) {
                zzd("Database error", str, e);
                throw e;
            }
        } catch (Throwable th) {
            if (0 != 0) {
                cursor.close();
            }
            throw th;
        }
    }

    private String zzd(zzab zzabVar) {
        return zzabVar.zzpr() ? zzns().zzoI() : zzns().zzoJ();
    }

    private static String zze(zzab zzabVar) {
        com.google.android.gms.common.internal.zzac.zzC(zzabVar);
        Uri.Builder builder = new Uri.Builder();
        for (Map.Entry<String, String> entry : zzabVar.zzfN().entrySet()) {
            String key = entry.getKey();
            if (!"ht".equals(key) && !"qt".equals(key) && !"AppUID".equals(key)) {
                builder.appendQueryParameter(key, entry.getValue());
            }
        }
        String encodedQuery = builder.build().getEncodedQuery();
        return encodedQuery == null ? "" : encodedQuery;
    }

    private void zznU() {
        int zzoS = zzns().zzoS();
        long zznL = zznL();
        if (zznL > zzoS - 1) {
            List<Long> zzx = zzx((zznL - zzoS) + 1);
            zzd("Store full, deleting hits to make room, count", Integer.valueOf(zzx.size()));
            zzr(zzx);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String zznV() {
        return zzns().zzoU();
    }

    public void beginTransaction() {
        zznA();
        getWritableDatabase().beginTransaction();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        String str;
        try {
            this.zzaef.close();
        } catch (SQLiteException e) {
            e = e;
            str = "Sql error closing database";
            zze(str, e);
        } catch (IllegalStateException e2) {
            str = "Error closing database";
            zze(str, e2);
        }
    }

    public void endTransaction() {
        zznA();
        getWritableDatabase().endTransaction();
    }

    SQLiteDatabase getWritableDatabase() {
        try {
            return this.zzaef.getWritableDatabase();
        } catch (SQLiteException e) {
            zzd("Error opening database", e);
            throw e;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean isEmpty() {
        return zznL() == 0;
    }

    @Override // com.google.android.gms.analytics.internal.zzd
    protected void onInitialize() {
    }

    public void setTransactionSuccessful() {
        zznA();
        getWritableDatabase().setTransactionSuccessful();
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x00a6 A[Catch: all -> 0x00b1, SQLiteException -> 0x00b5, TRY_LEAVE, TryCatch #5 {SQLiteException -> 0x00b5, all -> 0x00b1, blocks: (B:4:0x004a, B:6:0x0055, B:10:0x0068, B:12:0x007b, B:15:0x0082, B:17:0x009a, B:16:0x0095, B:19:0x00a0, B:21:0x00a6), top: B:44:0x004a }] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00c9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.util.List<com.google.android.gms.analytics.internal.zzh> zzA(long r26) {
        /*
            r25 = this;
            r1 = r25
            r25.zznA()
            r25.zzmW()
            android.database.sqlite.SQLiteDatabase r2 = r25.getWritableDatabase()
            r0 = 5
            java.lang.String[] r4 = new java.lang.String[r0]     // Catch: java.lang.Throwable -> Lb8 android.database.sqlite.SQLiteException -> Lbc
            java.lang.String r0 = "cid"
            r12 = 0
            r4[r12] = r0     // Catch: java.lang.Throwable -> Lb8 android.database.sqlite.SQLiteException -> Lbc
            java.lang.String r0 = "tid"
            r13 = 1
            r4[r13] = r0     // Catch: java.lang.Throwable -> Lb8 android.database.sqlite.SQLiteException -> Lbc
            java.lang.String r0 = "adid"
            r14 = 2
            r4[r14] = r0     // Catch: java.lang.Throwable -> Lb8 android.database.sqlite.SQLiteException -> Lbc
            java.lang.String r0 = "hits_count"
            r15 = 3
            r4[r15] = r0     // Catch: java.lang.Throwable -> Lb8 android.database.sqlite.SQLiteException -> Lbc
            java.lang.String r0 = "params"
            r10 = 4
            r4[r10] = r0     // Catch: java.lang.Throwable -> Lb8 android.database.sqlite.SQLiteException -> Lbc
            com.google.android.gms.analytics.internal.zzs r0 = r25.zzns()     // Catch: java.lang.Throwable -> Lb8 android.database.sqlite.SQLiteException -> Lbc
            int r0 = r0.zzoT()     // Catch: java.lang.Throwable -> Lb8 android.database.sqlite.SQLiteException -> Lbc
            java.lang.String r16 = java.lang.String.valueOf(r0)     // Catch: java.lang.Throwable -> Lb8 android.database.sqlite.SQLiteException -> Lbc
            java.lang.String r5 = "app_uid=?"
            java.lang.String[] r6 = new java.lang.String[r13]     // Catch: java.lang.Throwable -> Lb8 android.database.sqlite.SQLiteException -> Lbc
            java.lang.String r3 = java.lang.String.valueOf(r26)     // Catch: java.lang.Throwable -> Lb8 android.database.sqlite.SQLiteException -> Lbc
            r6[r12] = r3     // Catch: java.lang.Throwable -> Lb8 android.database.sqlite.SQLiteException -> Lbc
            java.lang.String r3 = "properties"
            r7 = 0
            r8 = 0
            r9 = 0
            r11 = 4
            r10 = r16
            android.database.Cursor r2 = r2.query(r3, r4, r5, r6, r7, r8, r9, r10)     // Catch: java.lang.Throwable -> Lb8 android.database.sqlite.SQLiteException -> Lbc
            java.util.ArrayList r3 = new java.util.ArrayList     // Catch: java.lang.Throwable -> Lb1 android.database.sqlite.SQLiteException -> Lb5
            r3.<init>()     // Catch: java.lang.Throwable -> Lb1 android.database.sqlite.SQLiteException -> Lb5
            boolean r4 = r2.moveToFirst()     // Catch: java.lang.Throwable -> Lb1 android.database.sqlite.SQLiteException -> Lb5
            if (r4 == 0) goto La0
        L55:
            java.lang.String r4 = r2.getString(r12)     // Catch: java.lang.Throwable -> Lb1 android.database.sqlite.SQLiteException -> Lb5
            java.lang.String r5 = r2.getString(r13)     // Catch: java.lang.Throwable -> Lb1 android.database.sqlite.SQLiteException -> Lb5
            int r6 = r2.getInt(r14)     // Catch: java.lang.Throwable -> Lb1 android.database.sqlite.SQLiteException -> Lb5
            if (r6 == 0) goto L66
            r21 = 1
            goto L68
        L66:
            r21 = 0
        L68:
            int r6 = r2.getInt(r15)     // Catch: java.lang.Throwable -> Lb1 android.database.sqlite.SQLiteException -> Lb5
            long r6 = (long) r6     // Catch: java.lang.Throwable -> Lb1 android.database.sqlite.SQLiteException -> Lb5
            java.lang.String r8 = r2.getString(r11)     // Catch: java.lang.Throwable -> Lb1 android.database.sqlite.SQLiteException -> Lb5
            java.util.Map r24 = r1.zzbx(r8)     // Catch: java.lang.Throwable -> Lb1 android.database.sqlite.SQLiteException -> Lb5
            boolean r8 = android.text.TextUtils.isEmpty(r4)     // Catch: java.lang.Throwable -> Lb1 android.database.sqlite.SQLiteException -> Lb5
            if (r8 != 0) goto L95
            boolean r8 = android.text.TextUtils.isEmpty(r5)     // Catch: java.lang.Throwable -> Lb1 android.database.sqlite.SQLiteException -> Lb5
            if (r8 == 0) goto L82
            goto L95
        L82:
            com.google.android.gms.analytics.internal.zzh r8 = new com.google.android.gms.analytics.internal.zzh     // Catch: java.lang.Throwable -> Lb1 android.database.sqlite.SQLiteException -> Lb5
            r16 = r8
            r17 = r26
            r19 = r4
            r20 = r5
            r22 = r6
            r16.<init>(r17, r19, r20, r21, r22, r24)     // Catch: java.lang.Throwable -> Lb1 android.database.sqlite.SQLiteException -> Lb5
            r3.add(r8)     // Catch: java.lang.Throwable -> Lb1 android.database.sqlite.SQLiteException -> Lb5
            goto L9a
        L95:
            java.lang.String r6 = "Read property with empty client id or tracker id"
            r1.zzc(r6, r4, r5)     // Catch: java.lang.Throwable -> Lb1 android.database.sqlite.SQLiteException -> Lb5
        L9a:
            boolean r4 = r2.moveToNext()     // Catch: java.lang.Throwable -> Lb1 android.database.sqlite.SQLiteException -> Lb5
            if (r4 != 0) goto L55
        La0:
            int r4 = r3.size()     // Catch: java.lang.Throwable -> Lb1 android.database.sqlite.SQLiteException -> Lb5
            if (r4 < r0) goto Lab
            java.lang.String r0 = "Sending hits to too many properties. Campaign report might be incorrect"
            r1.zzbu(r0)     // Catch: java.lang.Throwable -> Lb1 android.database.sqlite.SQLiteException -> Lb5
        Lab:
            if (r2 == 0) goto Lb0
            r2.close()
        Lb0:
            return r3
        Lb1:
            r0 = move-exception
            r17 = r2
            goto Lc7
        Lb5:
            r0 = move-exception
            r11 = r2
            goto Lbe
        Lb8:
            r0 = move-exception
            r17 = 0
            goto Lc7
        Lbc:
            r0 = move-exception
            r11 = 0
        Lbe:
            java.lang.String r2 = "Error loading hits from the database"
            r1.zze(r2, r0)     // Catch: java.lang.Throwable -> Lc4
            throw r0     // Catch: java.lang.Throwable -> Lc4
        Lc4:
            r0 = move-exception
            r17 = r11
        Lc7:
            if (r17 == 0) goto Lcc
            r17.close()
        Lcc:
            goto Lce
        Lcd:
            throw r0
        Lce:
            goto Lcd
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.analytics.internal.zzj.zzA(long):java.util.List");
    }

    public long zza(long j, String str, String str2) {
        com.google.android.gms.common.internal.zzac.zzdc(str);
        com.google.android.gms.common.internal.zzac.zzdc(str2);
        zznA();
        zzmW();
        return zza("SELECT hits_count FROM properties WHERE app_uid=? AND cid=? AND tid=?", new String[]{String.valueOf(j), str, str2}, 0L);
    }

    public void zza(long j, String str) {
        com.google.android.gms.common.internal.zzac.zzdc(str);
        zznA();
        zzmW();
        int delete = getWritableDatabase().delete("properties", "app_uid=? AND cid<>?", new String[]{String.valueOf(j), str});
        if (delete > 0) {
            zza("Deleted property records", Integer.valueOf(delete));
        }
    }

    public void zzb(zzh zzhVar) {
        com.google.android.gms.common.internal.zzac.zzC(zzhVar);
        zznA();
        zzmW();
        SQLiteDatabase writableDatabase = getWritableDatabase();
        String zzT = zzT(zzhVar.zzfN());
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_uid", Long.valueOf(zzhVar.zznI()));
        contentValues.put("cid", zzhVar.getClientId());
        contentValues.put("tid", zzhVar.zznJ());
        contentValues.put("adid", Integer.valueOf(zzhVar.zznK() ? 1 : 0));
        contentValues.put("hits_count", Long.valueOf(zzhVar.zznL()));
        contentValues.put("params", zzT);
        try {
            if (writableDatabase.insertWithOnConflict("properties", null, contentValues, 5) == -1) {
                zzbv("Failed to insert/update a property (got -1)");
            }
        } catch (SQLiteException e) {
            zze("Error storing a property", e);
        }
    }

    Map<String, String> zzbw(String str) {
        if (TextUtils.isEmpty(str)) {
            return new HashMap(0);
        }
        try {
            if (!str.startsWith("?")) {
                String valueOf = String.valueOf(str);
                str = valueOf.length() != 0 ? "?".concat(valueOf) : new String("?");
            }
            return com.google.android.gms.common.util.zzo.zza(new URI(str), "UTF-8");
        } catch (URISyntaxException e) {
            zze("Error parsing hit parameters", e);
            return new HashMap(0);
        }
    }

    Map<String, String> zzbx(String str) {
        if (TextUtils.isEmpty(str)) {
            return new HashMap(0);
        }
        try {
            String valueOf = String.valueOf(str);
            return com.google.android.gms.common.util.zzo.zza(new URI(valueOf.length() != 0 ? "?".concat(valueOf) : new String("?")), "UTF-8");
        } catch (URISyntaxException e) {
            zze("Error parsing property parameters", e);
            return new HashMap(0);
        }
    }

    public void zzc(zzab zzabVar) {
        com.google.android.gms.common.internal.zzac.zzC(zzabVar);
        zzmW();
        zznA();
        String zze = zze(zzabVar);
        if (zze.length() > 8192) {
            zznr().zza(zzabVar, "Hit length exceeds the maximum allowed size");
            return;
        }
        zznU();
        SQLiteDatabase writableDatabase = getWritableDatabase();
        ContentValues contentValues = new ContentValues();
        contentValues.put("hit_string", zze);
        contentValues.put("hit_time", Long.valueOf(zzabVar.zzpp()));
        contentValues.put("hit_app_id", Integer.valueOf(zzabVar.zzpn()));
        contentValues.put("hit_url", zzd(zzabVar));
        try {
            long insert = writableDatabase.insert("hits2", null, contentValues);
            if (insert == -1) {
                zzbv("Failed to insert a hit (got -1)");
            } else {
                zzb("Hit saved to database. db-id, hit", Long.valueOf(insert), zzabVar);
            }
        } catch (SQLiteException e) {
            zze("Error storing a hit", e);
        }
    }

    public long zznL() {
        zzmW();
        zznA();
        return zzb("SELECT COUNT(*) FROM hits2", (String[]) null);
    }

    public int zznS() {
        zzmW();
        zznA();
        if (this.zzaeg.zzE(86400000L)) {
            this.zzaeg.start();
            zzbr("Deleting stale hits (if any)");
            int delete = getWritableDatabase().delete("hits2", "hit_time < ?", new String[]{Long.toString(zznq().currentTimeMillis() - 2592000000L)});
            zza("Deleted stale hits, count", Integer.valueOf(delete));
            return delete;
        }
        return 0;
    }

    public long zznT() {
        zzmW();
        zznA();
        return zza(zzaee, (String[]) null, 0L);
    }

    public void zzr(List<Long> list) {
        com.google.android.gms.common.internal.zzac.zzC(list);
        zzmW();
        zznA();
        if (list.isEmpty()) {
            return;
        }
        StringBuilder sb = new StringBuilder("hit_id");
        sb.append(" in (");
        for (int i = 0; i < list.size(); i++) {
            Long l = list.get(i);
            if (l == null || l.longValue() == 0) {
                throw new SQLiteException("Invalid hit id");
            }
            if (i > 0) {
                sb.append(",");
            }
            sb.append(l);
        }
        sb.append(")");
        String sb2 = sb.toString();
        try {
            SQLiteDatabase writableDatabase = getWritableDatabase();
            zza("Deleting dispatched hits. count", Integer.valueOf(list.size()));
            int delete = writableDatabase.delete("hits2", sb2, null);
            if (delete != list.size()) {
                zzb("Deleted fewer hits then expected", Integer.valueOf(list.size()), Integer.valueOf(delete), sb2);
            }
        } catch (SQLiteException e) {
            zze("Error deleting hits", e);
            throw e;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x005b, code lost:
        if (r10 == null) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0066, code lost:
        if (r10 == null) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0068, code lost:
        r10.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x006b, code lost:
        return r9;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.util.List<java.lang.Long> zzx(long r14) {
        /*
            r13 = this;
            java.lang.String r0 = "hit_id"
            r13.zzmW()
            r13.zznA()
            r1 = 0
            int r3 = (r14 > r1 ? 1 : (r14 == r1 ? 0 : -1))
            if (r3 > 0) goto L13
            java.util.List r14 = java.util.Collections.emptyList()
            return r14
        L13:
            android.database.sqlite.SQLiteDatabase r1 = r13.getWritableDatabase()
            java.util.ArrayList r9 = new java.util.ArrayList
            r9.<init>()
            r10 = 0
            java.lang.String r2 = "hits2"
            r3 = 1
            java.lang.String[] r4 = new java.lang.String[r3]     // Catch: java.lang.Throwable -> L5e android.database.sqlite.SQLiteException -> L60
            r11 = 0
            r4[r11] = r0     // Catch: java.lang.Throwable -> L5e android.database.sqlite.SQLiteException -> L60
            r5 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            java.lang.String r12 = "%s ASC"
            java.lang.Object[] r3 = new java.lang.Object[r3]     // Catch: java.lang.Throwable -> L5e android.database.sqlite.SQLiteException -> L60
            r3[r11] = r0     // Catch: java.lang.Throwable -> L5e android.database.sqlite.SQLiteException -> L60
            java.lang.String r12 = java.lang.String.format(r12, r3)     // Catch: java.lang.Throwable -> L5e android.database.sqlite.SQLiteException -> L60
            java.lang.String r14 = java.lang.Long.toString(r14)     // Catch: java.lang.Throwable -> L5e android.database.sqlite.SQLiteException -> L60
            r0 = r1
            r1 = r2
            r2 = r4
            r3 = r5
            r4 = r6
            r5 = r7
            r6 = r8
            r7 = r12
            r8 = r14
            android.database.Cursor r10 = r0.query(r1, r2, r3, r4, r5, r6, r7, r8)     // Catch: java.lang.Throwable -> L5e android.database.sqlite.SQLiteException -> L60
            boolean r14 = r10.moveToFirst()     // Catch: java.lang.Throwable -> L5e android.database.sqlite.SQLiteException -> L60
            if (r14 == 0) goto L5b
        L4a:
            long r14 = r10.getLong(r11)     // Catch: java.lang.Throwable -> L5e android.database.sqlite.SQLiteException -> L60
            java.lang.Long r14 = java.lang.Long.valueOf(r14)     // Catch: java.lang.Throwable -> L5e android.database.sqlite.SQLiteException -> L60
            r9.add(r14)     // Catch: java.lang.Throwable -> L5e android.database.sqlite.SQLiteException -> L60
            boolean r14 = r10.moveToNext()     // Catch: java.lang.Throwable -> L5e android.database.sqlite.SQLiteException -> L60
            if (r14 != 0) goto L4a
        L5b:
            if (r10 == 0) goto L6b
            goto L68
        L5e:
            r14 = move-exception
            goto L6c
        L60:
            r14 = move-exception
            java.lang.String r15 = "Error selecting hit ids"
            r13.zzd(r15, r14)     // Catch: java.lang.Throwable -> L5e
            if (r10 == 0) goto L6b
        L68:
            r10.close()
        L6b:
            return r9
        L6c:
            if (r10 == 0) goto L71
            r10.close()
        L71:
            goto L73
        L72:
            throw r14
        L73:
            goto L72
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.analytics.internal.zzj.zzx(long):java.util.List");
    }

    public List<zzab> zzy(long j) {
        int i = 1;
        com.google.android.gms.common.internal.zzac.zzaw(j >= 0);
        zzmW();
        zznA();
        Cursor cursor = null;
        try {
            try {
                int i2 = 2;
                int i3 = 3;
                int i4 = 4;
                Cursor query = getWritableDatabase().query("hits2", new String[]{"hit_id", "hit_time", "hit_string", "hit_url", "hit_app_id"}, null, null, null, null, String.format("%s ASC", "hit_id"), Long.toString(j));
                try {
                    ArrayList arrayList = new ArrayList();
                    if (query.moveToFirst()) {
                        while (true) {
                            arrayList.add(new zzab(this, zzbw(query.getString(i2)), query.getLong(i), zzao.zzbL(query.getString(i3)), query.getLong(0), query.getInt(i4)));
                            if (!query.moveToNext()) {
                                break;
                            }
                            i3 = 3;
                            i4 = 4;
                            i2 = 2;
                            i = 1;
                        }
                    }
                    if (query != null) {
                        query.close();
                    }
                    return arrayList;
                } catch (SQLiteException e) {
                    e = e;
                    zze("Error loading hits from the database", e);
                    throw e;
                } catch (Throwable th) {
                    th = th;
                    cursor = query;
                    if (cursor != null) {
                        cursor.close();
                    }
                    throw th;
                }
            } catch (SQLiteException e2) {
                /* JADX unused: e = e2; */
            }
        } catch (Throwable th2) {
            /* JADX unused: th = th2; */
        }
        return null;
    }

    public void zzz(long j) {
        zzmW();
        zznA();
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(Long.valueOf(j));
        zza("Deleting hit, id", Long.valueOf(j));
        zzr(arrayList);
    }
}
