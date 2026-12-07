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
import com.google.android.gms.tagmanager.DataLayer;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class zzu implements DataLayer.zzc {
    private static final String zzctV = String.format("CREATE TABLE IF NOT EXISTS %s ( '%s' INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, '%s' STRING NOT NULL, '%s' BLOB NOT NULL, '%s' INTEGER NOT NULL);", "datalayer", "ID", "key", "value", "expires");
    private final Context mContext;
    private final Executor zzajg;
    private zza zzctW;
    private int zzctX;
    private Clock zzvi;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class zza extends SQLiteOpenHelper {
        zza(Context context, String str) {
            super(context, str, (SQLiteDatabase.CursorFactory) null, 1);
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
            Cursor rawQuery = sQLiteDatabase.rawQuery("SELECT * FROM datalayer WHERE 0", null);
            HashSet hashSet = new HashSet();
            try {
                for (String str : rawQuery.getColumnNames()) {
                    hashSet.add(str);
                }
                rawQuery.close();
                if (!hashSet.remove("key") || !hashSet.remove("value") || !hashSet.remove("ID") || !hashSet.remove("expires")) {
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
            SQLiteDatabase sQLiteDatabase;
            try {
                sQLiteDatabase = super.getWritableDatabase();
            } catch (SQLiteException e) {
                zzu.this.mContext.getDatabasePath("google_tagmanager.db").delete();
                sQLiteDatabase = null;
            }
            return sQLiteDatabase == null ? super.getWritableDatabase() : sQLiteDatabase;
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
            if (zza("datalayer", sQLiteDatabase)) {
                zzm(sQLiteDatabase);
            } else {
                sQLiteDatabase.execSQL(zzu.zzctV);
            }
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class zzb {
        final String zzBp;
        final byte[] zzcud;

        zzb(String str, byte[] bArr) {
            this.zzBp = str;
            this.zzcud = bArr;
        }

        public String toString() {
            String str = this.zzBp;
            int hashCode = Arrays.hashCode(this.zzcud);
            StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 54);
            sb.append("KeyAndSerialized: key = ");
            sb.append(str);
            sb.append(" serialized hash = ");
            sb.append(hashCode);
            return sb.toString();
        }
    }

    public zzu(Context context) {
        this(context, com.google.android.gms.common.util.zzh.zzAM(), "google_tagmanager.db", 2000, Executors.newSingleThreadExecutor());
    }

    zzu(Context context, Clock clock, String str, int i, Executor executor) {
        this.mContext = context;
        this.zzvi = clock;
        this.zzctX = i;
        this.zzajg = executor;
        this.zzctW = new zza(this.mContext, str);
    }

    private byte[] zzT(Object obj) {
        ObjectOutputStream objectOutputStream;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        ObjectOutputStream objectOutputStream2 = null;
        try {
            objectOutputStream = new ObjectOutputStream(byteArrayOutputStream);
            try {
                objectOutputStream.writeObject(obj);
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                try {
                    objectOutputStream.close();
                    byteArrayOutputStream.close();
                } catch (IOException e) {
                }
                return byteArray;
            } catch (IOException e2) {
                if (objectOutputStream != null) {
                    try {
                        objectOutputStream.close();
                    } catch (IOException e3) {
                        return null;
                    }
                }
                byteArrayOutputStream.close();
                return null;
            } catch (Throwable th) {
                th = th;
                objectOutputStream2 = objectOutputStream;
                if (objectOutputStream2 != null) {
                    try {
                        objectOutputStream2.close();
                    } catch (IOException e4) {
                        throw th;
                    }
                }
                byteArrayOutputStream.close();
                throw th;
            }
        } catch (IOException e5) {
            objectOutputStream = null;
        } catch (Throwable th) {
        }
        throw new AssertionError();
    }

    private Object zzW(byte[] bArr) {
        ObjectInputStream objectInputStream = null;
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
        ObjectInputStream objectInputStream2 = null;
        try {
            objectInputStream = new ObjectInputStream(byteArrayInputStream);
        } catch (IOException e) {
            objectInputStream = null;
        } catch (Throwable th) {
            objectInputStream = null;
        }
        try {
            Object readObject = objectInputStream.readObject();
            try {
                objectInputStream.close();
                try { byteArrayInputStream.close(); } catch (IOException ignored) {}
            } catch (IOException e3) {
            }
            return readObject;
        } catch (IOException e4) {
            if (objectInputStream != null) {
                try {
                    objectInputStream.close();
                } catch (IOException e5) {
                    return null;
                }
            }
            try { byteArrayInputStream.close(); } catch (IOException ignored) {}
            return null;
        } catch (ClassNotFoundException e6) {
            if (objectInputStream != null) {
                try {
                    objectInputStream.close();
                } catch (IOException e7) {
                    return null;
                }
            }
            try { byteArrayInputStream.close(); } catch (IOException ignored) {}
            return null;
        } catch (Throwable th) {
            objectInputStream2 = objectInputStream;
            if (objectInputStream2 != null) {
                try {
                    objectInputStream2.close();
                } catch (IOException e8) {
                    throw th;
                }
            }
            try { byteArrayInputStream.close(); } catch (IOException ignored) {}
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public List<DataLayer.zza> zzXw() {
        try {
            zzaQ(this.zzvi.currentTimeMillis());
            return zzaf(zzXx());
        } finally {
            zzXz();
        }
    }

    private List<zzb> zzXx() {
        SQLiteDatabase zzjL = zzjL("Error opening database for loadSerialized.");
        ArrayList arrayList = new ArrayList();
        if (zzjL == null) {
            return arrayList;
        }
        Cursor query = zzjL.query("datalayer", new String[]{"key", "value"}, null, null, null, null, "ID", null);
        while (query.moveToNext()) {
            try {
                arrayList.add(new zzb(query.getString(0), query.getBlob(1)));
            } finally {
                query.close();
            }
        }
        return arrayList;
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
    private int zzXy() {
        /*
            r4 = this;
            java.lang.String r0 = "Error opening database for getNumStoredEntries."
            android.database.sqlite.SQLiteDatabase r0 = r4.zzjL(r0)
            r1 = 0
            if (r0 != 0) goto La
            return r1
        La:
            r2 = 0
            java.lang.String r3 = "SELECT COUNT(*) from datalayer"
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
            java.lang.String r0 = "Error getting numStoredEntries"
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
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.tagmanager.zzu.zzXy():int");
    }

    private void zzXz() {
        try {
            this.zzctW.close();
        } catch (SQLiteException e) {
        }
    }

    private void zzaQ(long j) {
        SQLiteDatabase zzjL = zzjL("Error opening database for deleteOlderThan.");
        if (zzjL == null) {
            return;
        }
        try {
            int delete = zzjL.delete("datalayer", "expires <= ?", new String[]{Long.toString(j)});
            StringBuilder sb = new StringBuilder(33);
            sb.append("Deleted ");
            sb.append(delete);
            sb.append(" expired items");
            Log.v(sb.toString());
        } catch (SQLiteException e) {
            Log.w("Error deleting old entries.");
        }
    }

    private List<DataLayer.zza> zzaf(List<zzb> list) {
        ArrayList arrayList = new ArrayList();
        for (zzb zzbVar : list) {
            arrayList.add(new DataLayer.zza(zzbVar.zzBp, zzW(zzbVar.zzcud)));
        }
        return arrayList;
    }

    private List<zzb> zzag(List<DataLayer.zza> list) {
        ArrayList arrayList = new ArrayList();
        for (DataLayer.zza zzaVar : list) {
            arrayList.add(new zzb(zzaVar.zzBp, zzT(zzaVar.mValue)));
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void zzb(List<zzb> list, long j) {
        long currentTimeMillis = this.zzvi.currentTimeMillis();
        zzaQ(currentTimeMillis);
        zzwm(list.size());
        zzc(list, currentTimeMillis + j);
        zzXz();
    }

    private void zzc(List<zzb> list, long j) {
        SQLiteDatabase zzjL = zzjL("Error opening database for writeEntryToDatabase.");
        if (zzjL == null) {
            return;
        }
        for (zzb zzbVar : list) {
            ContentValues contentValues = new ContentValues();
            contentValues.put("expires", Long.valueOf(j));
            contentValues.put("key", zzbVar.zzBp);
            contentValues.put("value", zzbVar.zzcud);
            zzjL.insert("datalayer", null, contentValues);
        }
    }

    private void zzi(String[] strArr) {
        SQLiteDatabase zzjL;
        if (strArr == null || strArr.length == 0 || (zzjL = zzjL("Error opening database for deleteEntries.")) == null) {
            return;
        }
        try {
            zzjL.delete("datalayer", String.format("%s in (%s)", "ID", TextUtils.join(",", Collections.nCopies(strArr.length, "?"))), strArr);
        } catch (SQLiteException e) {
            String valueOf = String.valueOf(Arrays.toString(strArr));
            Log.w(valueOf.length() != 0 ? "Error deleting entries ".concat(valueOf) : new String("Error deleting entries "));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzjK(String str) {
        SQLiteDatabase zzjL = zzjL("Error opening database for clearKeysWithPrefix.");
        try {
            if (zzjL == null) {
                return;
            }
            try {
                int delete = zzjL.delete("datalayer", "key = ? OR key LIKE ?", new String[]{str, String.valueOf(str).concat(".%")});
                StringBuilder sb = new StringBuilder(25);
                sb.append("Cleared ");
                sb.append(delete);
                sb.append(" items");
                Log.v(sb.toString());
            } catch (SQLiteException e) {
                String valueOf = String.valueOf(e);
                StringBuilder sb2 = new StringBuilder(String.valueOf(str).length() + 44 + String.valueOf(valueOf).length());
                sb2.append("Error deleting entries with key prefix: ");
                sb2.append(str);
                sb2.append(" (");
                sb2.append(valueOf);
                sb2.append(").");
                Log.w(sb2.toString());
            }
        } finally {
            zzXz();
        }
    }

    private SQLiteDatabase zzjL(String str) {
        try {
            return this.zzctW.getWritableDatabase();
        } catch (SQLiteException e) {
            Log.w(str);
            return null;
        }
    }

    private void zzwm(int i) {
        int zzXy = (zzXy() - this.zzctX) + i;
        if (zzXy > 0) {
            List<String> zzwn = zzwn(zzXy);
            int size = zzwn.size();
            StringBuilder sb = new StringBuilder(64);
            sb.append("DataLayer store full, deleting ");
            sb.append(size);
            sb.append(" entries to make room.");
            Log.i(sb.toString());
            zzi((String[]) zzwn.toArray(new String[0]));
        }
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
    private java.util.List<java.lang.String> zzwn(int r14) {
        /*
            r13 = this;
            java.lang.String r0 = "ID"
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            if (r14 > 0) goto Lf
            java.lang.String r14 = "Invalid maxEntries specified. Skipping."
            com.google.android.gms.tagmanager.Log.w(r14)
            return r1
        Lf:
            java.lang.String r2 = "Error opening database for peekEntryIds."
            android.database.sqlite.SQLiteDatabase r3 = r13.zzjL(r2)
            if (r3 != 0) goto L18
            return r1
        L18:
            r2 = 0
            java.lang.String r4 = "datalayer"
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
            java.lang.String r0 = "Error in peekEntries fetching entryIds: "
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
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.tagmanager.zzu.zzwn(int):java.util.List");
    }

    @Override // com.google.android.gms.tagmanager.DataLayer.zzc
    public void zza(final DataLayer.zzc.zza zzaVar) {
        this.zzajg.execute(new Runnable() { // from class: com.google.android.gms.tagmanager.zzu.2
            @Override // java.lang.Runnable
            public void run() {
                zzaVar.zzae(zzu.this.zzXw());
            }
        });
    }

    @Override // com.google.android.gms.tagmanager.DataLayer.zzc
    public void zza(List<DataLayer.zza> list, final long j) {
        final List<zzb> zzag = zzag(list);
        this.zzajg.execute(new Runnable() { // from class: com.google.android.gms.tagmanager.zzu.1
            @Override // java.lang.Runnable
            public void run() {
                zzu.this.zzb(zzag, j);
            }
        });
    }

    @Override // com.google.android.gms.tagmanager.DataLayer.zzc
    public void zzjJ(final String str) {
        this.zzajg.execute(new Runnable() { // from class: com.google.android.gms.tagmanager.zzu.3
            @Override // java.lang.Runnable
            public void run() {
                zzu.this.zzjK(str);
            }
        });
    }
}
