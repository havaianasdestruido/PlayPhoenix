package com.google.android.gms.ads.internal.purchase;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.database.sqlite.SQLiteOpenHelper;
import android.os.SystemClock;
import com.google.android.gms.internal.zzlz;
import com.google.android.gms.internal.zzpf;
import java.util.Locale;

@zzlz
/* loaded from: classes.dex */
public class zzh {
    private static zzh zzPA;
    private static final String zzPy = String.format(Locale.US, "CREATE TABLE IF NOT EXISTS %s ( %s INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, %s TEXT NOT NULL, %s TEXT NOT NULL, %s INTEGER)", "InAppPurchase", "purchase_id", "product_id", "developer_payload", "record_time");
    private static final Object zzrU = new Object();
    private final zza zzPz;

    /* loaded from: classes.dex */
    public class zza extends SQLiteOpenHelper {
        public zza(zzh zzhVar, Context context, String str) {
            super(context, str, (SQLiteDatabase.CursorFactory) null, 4);
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onCreate(SQLiteDatabase sQLiteDatabase) {
            sQLiteDatabase.execSQL(zzh.zzPy);
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
            StringBuilder sb = new StringBuilder(64);
            sb.append("Database updated from version ");
            sb.append(i);
            sb.append(" to version ");
            sb.append(i2);
            zzpf.i(sb.toString());
            sQLiteDatabase.execSQL("DROP TABLE IF EXISTS InAppPurchase");
            onCreate(sQLiteDatabase);
        }
    }

    zzh(Context context) {
        this.zzPz = new zza(this, context, "google_inapp_purchase.db");
    }

    public static zzh zzu(Context context) {
        zzh zzhVar;
        synchronized (zzrU) {
            if (zzPA == null) {
                zzPA = new zzh(context);
            }
            zzhVar = zzPA;
        }
        return zzhVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0024, code lost:
        if (r3 != null) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0026, code lost:
        r3.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x004a, code lost:
        if (r3 == null) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x004e, code lost:
        return 0;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int getRecordCount() {
        /*
            r6 = this;
            java.lang.Object r0 = com.google.android.gms.ads.internal.purchase.zzh.zzrU
            monitor-enter(r0)
            android.database.sqlite.SQLiteDatabase r1 = r6.getWritableDatabase()     // Catch: java.lang.Throwable -> L55
            r2 = 0
            if (r1 != 0) goto Lc
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L55
            return r2
        Lc:
            r3 = 0
            java.lang.String r4 = "select count(*) from InAppPurchase"
            android.database.Cursor r3 = r1.rawQuery(r4, r3)     // Catch: java.lang.Throwable -> L2a android.database.sqlite.SQLiteException -> L2c
            boolean r1 = r3.moveToFirst()     // Catch: java.lang.Throwable -> L2a android.database.sqlite.SQLiteException -> L2c
            if (r1 == 0) goto L24
            int r1 = r3.getInt(r2)     // Catch: java.lang.Throwable -> L2a android.database.sqlite.SQLiteException -> L2c
            if (r3 == 0) goto L22
            r3.close()     // Catch: java.lang.Throwable -> L55
        L22:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L55
            return r1
        L24:
            if (r3 == 0) goto L4d
        L26:
            r3.close()     // Catch: java.lang.Throwable -> L55
            goto L4d
        L2a:
            r1 = move-exception
            goto L4f
        L2c:
            r1 = move-exception
            java.lang.String r4 = "Error getting record count"
            java.lang.String r1 = r1.getMessage()     // Catch: java.lang.Throwable -> L2a
            java.lang.String r1 = java.lang.String.valueOf(r1)     // Catch: java.lang.Throwable -> L2a
            int r5 = r1.length()     // Catch: java.lang.Throwable -> L2a
            if (r5 == 0) goto L42
            java.lang.String r1 = r4.concat(r1)     // Catch: java.lang.Throwable -> L2a
            goto L47
        L42:
            java.lang.String r1 = new java.lang.String     // Catch: java.lang.Throwable -> L2a
            r1.<init>(r4)     // Catch: java.lang.Throwable -> L2a
        L47:
            com.google.android.gms.internal.zzpf.w(r1)     // Catch: java.lang.Throwable -> L2a
            if (r3 == 0) goto L4d
            goto L26
        L4d:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L55
            return r2
        L4f:
            if (r3 == 0) goto L54
            r3.close()     // Catch: java.lang.Throwable -> L55
        L54:
            throw r1     // Catch: java.lang.Throwable -> L55
        L55:
            r1 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L55
            goto L59
        L58:
            throw r1
        L59:
            goto L58
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.ads.internal.purchase.zzh.getRecordCount():int");
    }

    public SQLiteDatabase getWritableDatabase() {
        try {
            return this.zzPz.getWritableDatabase();
        } catch (SQLiteException e) {
            zzpf.w("Error opening writable conversion tracking database");
            return null;
        }
    }

    public zzf zza(Cursor cursor) {
        if (cursor == null) {
            return null;
        }
        return new zzf(cursor.getLong(0), cursor.getString(1), cursor.getString(2));
    }

    public void zza(zzf zzfVar) {
        if (zzfVar == null) {
            return;
        }
        synchronized (zzrU) {
            SQLiteDatabase writableDatabase = getWritableDatabase();
            if (writableDatabase == null) {
                return;
            }
            writableDatabase.delete("InAppPurchase", String.format(Locale.US, "%s = %d", "purchase_id", Long.valueOf(zzfVar.zzPt)), null);
        }
    }

    public void zzb(zzf zzfVar) {
        if (zzfVar == null) {
            return;
        }
        synchronized (zzrU) {
            SQLiteDatabase writableDatabase = getWritableDatabase();
            if (writableDatabase == null) {
                return;
            }
            ContentValues contentValues = new ContentValues();
            contentValues.put("product_id", zzfVar.zzPv);
            contentValues.put("developer_payload", zzfVar.zzPu);
            contentValues.put("record_time", Long.valueOf(SystemClock.elapsedRealtime()));
            zzfVar.zzPt = writableDatabase.insert("InAppPurchase", null, contentValues);
            if (getRecordCount() > 20000) {
                zziR();
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x002a, code lost:
        if (r10 != null) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x002c, code lost:
        r10.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0050, code lost:
        if (r10 == null) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0054, code lost:
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void zziR() {
        /*
            r11 = this;
            java.lang.Object r0 = com.google.android.gms.ads.internal.purchase.zzh.zzrU
            monitor-enter(r0)
            android.database.sqlite.SQLiteDatabase r1 = r11.getWritableDatabase()     // Catch: java.lang.Throwable -> L5b
            if (r1 != 0) goto Lb
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L5b
            return
        Lb:
            r10 = 0
            java.lang.String r8 = "record_time ASC"
            java.lang.String r2 = "InAppPurchase"
            r3 = 0
            r4 = 0
            r5 = 0
            r6 = 0
            r7 = 0
            java.lang.String r9 = "1"
            android.database.Cursor r10 = r1.query(r2, r3, r4, r5, r6, r7, r8, r9)     // Catch: java.lang.Throwable -> L30 android.database.sqlite.SQLiteException -> L32
            if (r10 == 0) goto L2a
            boolean r1 = r10.moveToFirst()     // Catch: java.lang.Throwable -> L30 android.database.sqlite.SQLiteException -> L32
            if (r1 == 0) goto L2a
            com.google.android.gms.ads.internal.purchase.zzf r1 = r11.zza(r10)     // Catch: java.lang.Throwable -> L30 android.database.sqlite.SQLiteException -> L32
            r11.zza(r1)     // Catch: java.lang.Throwable -> L30 android.database.sqlite.SQLiteException -> L32
        L2a:
            if (r10 == 0) goto L53
        L2c:
            r10.close()     // Catch: java.lang.Throwable -> L5b
            goto L53
        L30:
            r1 = move-exception
            goto L55
        L32:
            r1 = move-exception
            java.lang.String r2 = "Error remove oldest record"
            java.lang.String r1 = r1.getMessage()     // Catch: java.lang.Throwable -> L30
            java.lang.String r1 = java.lang.String.valueOf(r1)     // Catch: java.lang.Throwable -> L30
            int r3 = r1.length()     // Catch: java.lang.Throwable -> L30
            if (r3 == 0) goto L48
            java.lang.String r1 = r2.concat(r1)     // Catch: java.lang.Throwable -> L30
            goto L4d
        L48:
            java.lang.String r1 = new java.lang.String     // Catch: java.lang.Throwable -> L30
            r1.<init>(r2)     // Catch: java.lang.Throwable -> L30
        L4d:
            com.google.android.gms.internal.zzpf.w(r1)     // Catch: java.lang.Throwable -> L30
            if (r10 == 0) goto L53
            goto L2c
        L53:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L5b
            return
        L55:
            if (r10 == 0) goto L5a
            r10.close()     // Catch: java.lang.Throwable -> L5b
        L5a:
            throw r1     // Catch: java.lang.Throwable -> L5b
        L5b:
            r1 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L5b
            goto L5f
        L5e:
            throw r1
        L5f:
            goto L5e
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.ads.internal.purchase.zzh.zziR():void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x003d, code lost:
        if (r11 == null) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x003f, code lost:
        r11.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0063, code lost:
        if (r11 == null) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0067, code lost:
        return r1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.util.List<com.google.android.gms.ads.internal.purchase.zzf> zzl(long r13) {
        /*
            r12 = this;
            java.lang.Object r0 = com.google.android.gms.ads.internal.purchase.zzh.zzrU
            monitor-enter(r0)
            java.util.LinkedList r1 = new java.util.LinkedList     // Catch: java.lang.Throwable -> L6e
            r1.<init>()     // Catch: java.lang.Throwable -> L6e
            r2 = 0
            int r4 = (r13 > r2 ? 1 : (r13 == r2 ? 0 : -1))
            if (r4 > 0) goto L10
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L6e
            return r1
        L10:
            android.database.sqlite.SQLiteDatabase r2 = r12.getWritableDatabase()     // Catch: java.lang.Throwable -> L6e
            if (r2 != 0) goto L18
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L6e
            return r1
        L18:
            r11 = 0
            java.lang.String r9 = "record_time ASC"
            java.lang.String r3 = "InAppPurchase"
            r4 = 0
            r5 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            java.lang.String r10 = java.lang.String.valueOf(r13)     // Catch: java.lang.Throwable -> L43 android.database.sqlite.SQLiteException -> L45
            android.database.Cursor r11 = r2.query(r3, r4, r5, r6, r7, r8, r9, r10)     // Catch: java.lang.Throwable -> L43 android.database.sqlite.SQLiteException -> L45
            boolean r13 = r11.moveToFirst()     // Catch: java.lang.Throwable -> L43 android.database.sqlite.SQLiteException -> L45
            if (r13 == 0) goto L3d
        L30:
            com.google.android.gms.ads.internal.purchase.zzf r13 = r12.zza(r11)     // Catch: java.lang.Throwable -> L43 android.database.sqlite.SQLiteException -> L45
            r1.add(r13)     // Catch: java.lang.Throwable -> L43 android.database.sqlite.SQLiteException -> L45
            boolean r13 = r11.moveToNext()     // Catch: java.lang.Throwable -> L43 android.database.sqlite.SQLiteException -> L45
            if (r13 != 0) goto L30
        L3d:
            if (r11 == 0) goto L66
        L3f:
            r11.close()     // Catch: java.lang.Throwable -> L6e
            goto L66
        L43:
            r13 = move-exception
            goto L68
        L45:
            r13 = move-exception
            java.lang.String r14 = "Error extracing purchase info: "
            java.lang.String r13 = r13.getMessage()     // Catch: java.lang.Throwable -> L43
            java.lang.String r13 = java.lang.String.valueOf(r13)     // Catch: java.lang.Throwable -> L43
            int r2 = r13.length()     // Catch: java.lang.Throwable -> L43
            if (r2 == 0) goto L5b
            java.lang.String r13 = r14.concat(r13)     // Catch: java.lang.Throwable -> L43
            goto L60
        L5b:
            java.lang.String r13 = new java.lang.String     // Catch: java.lang.Throwable -> L43
            r13.<init>(r14)     // Catch: java.lang.Throwable -> L43
        L60:
            com.google.android.gms.internal.zzpf.w(r13)     // Catch: java.lang.Throwable -> L43
            if (r11 == 0) goto L66
            goto L3f
        L66:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L6e
            return r1
        L68:
            if (r11 == 0) goto L6d
            r11.close()     // Catch: java.lang.Throwable -> L6e
        L6d:
            throw r13     // Catch: java.lang.Throwable -> L6e
        L6e:
            r13 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L6e
            goto L72
        L71:
            throw r13
        L72:
            goto L71
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.ads.internal.purchase.zzh.zzl(long):java.util.List");
    }
}
