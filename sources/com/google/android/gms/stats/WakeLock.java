package com.google.android.gms.stats;

import android.content.Context;
import android.os.PowerManager;
import android.os.WorkSource;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.common.internal.zzac;
import com.google.android.gms.common.util.zzaa;
import com.google.android.gms.common.util.zzt;
import com.google.android.gms.common.util.zzw;

/* loaded from: classes.dex */
public class WakeLock {
    private final Context mContext;
    private final String zzaUr;
    private final String zzaUt;
    private WorkSource zzbCP;
    private int zzbDB;
    private final PowerManager.WakeLock zzcsF;
    private final int zzcsG;
    private final String zzcsH;
    private boolean zzcsI;
    private int zzcsJ;
    private static String TAG = "WakeLock";
    private static String zzcsE = "*gcore*:";
    private static boolean DEBUG = false;

    public WakeLock(Context context, int i, String str) {
        this(context, i, str, null, context == null ? null : context.getPackageName());
    }

    public WakeLock(Context context, int i, String str, String str2, String str3) {
        this(context, i, str, str2, str3, null);
    }

    public WakeLock(Context context, int i, String str, String str2, String str3, String str4) {
        this.zzcsI = true;
        zzac.zzi(str, "Wake lock name can NOT be empty");
        this.zzcsG = i;
        this.zzcsH = str2;
        this.zzaUt = str4;
        this.mContext = context.getApplicationContext();
        if ("com.google.android.gms".equals(context.getPackageName())) {
            this.zzaUr = str;
        } else {
            String valueOf = String.valueOf(zzcsE);
            String valueOf2 = String.valueOf(str);
            this.zzaUr = valueOf2.length() != 0 ? valueOf.concat(valueOf2) : new String(valueOf);
        }
        this.zzcsF = ((PowerManager) context.getSystemService("power")).newWakeLock(i, str);
        if (zzaa.zzbm(this.mContext)) {
            WorkSource zzH = zzaa.zzH(context, zzw.zzdj(str3) ? context.getPackageName() : str3);
            this.zzbCP = zzH;
            addWorkSource(zzH);
        }
    }

    private void zzc(WorkSource workSource) {
        try {
            this.zzcsF.setWorkSource(workSource);
        } catch (IllegalArgumentException e) {
            Log.wtf(TAG, e.toString());
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x001d, code lost:
        if (r11.zzcsJ == 1) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0015, code lost:
        if (r0 == false) goto L14;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void zzju(java.lang.String r12) {
        /*
            r11 = this;
            boolean r0 = r11.zzjv(r12)
            java.lang.String r6 = r11.zzp(r12, r0)
            monitor-enter(r11)
            boolean r12 = r11.zzcsI     // Catch: java.lang.Throwable -> L43
            r10 = 1
            if (r12 == 0) goto L17
            int r12 = r11.zzbDB     // Catch: java.lang.Throwable -> L43
            int r12 = r12 - r10
            r11.zzbDB = r12     // Catch: java.lang.Throwable -> L43
            if (r12 == 0) goto L1f
            if (r0 != 0) goto L1f
        L17:
            boolean r12 = r11.zzcsI     // Catch: java.lang.Throwable -> L43
            if (r12 != 0) goto L41
            int r12 = r11.zzcsJ     // Catch: java.lang.Throwable -> L43
            if (r12 != r10) goto L41
        L1f:
            com.google.android.gms.common.stats.zze r1 = com.google.android.gms.common.stats.zze.zzAH()     // Catch: java.lang.Throwable -> L43
            android.content.Context r2 = r11.mContext     // Catch: java.lang.Throwable -> L43
            android.os.PowerManager$WakeLock r12 = r11.zzcsF     // Catch: java.lang.Throwable -> L43
            java.lang.String r3 = com.google.android.gms.common.stats.zzc.zza(r12, r6)     // Catch: java.lang.Throwable -> L43
            r4 = 8
            java.lang.String r5 = r11.zzaUr     // Catch: java.lang.Throwable -> L43
            java.lang.String r7 = r11.zzaUt     // Catch: java.lang.Throwable -> L43
            int r8 = r11.zzcsG     // Catch: java.lang.Throwable -> L43
            android.os.WorkSource r12 = r11.zzbCP     // Catch: java.lang.Throwable -> L43
            java.util.List r9 = com.google.android.gms.common.util.zzaa.zzb(r12)     // Catch: java.lang.Throwable -> L43
            r1.zza(r2, r3, r4, r5, r6, r7, r8, r9)     // Catch: java.lang.Throwable -> L43
            int r12 = r11.zzcsJ     // Catch: java.lang.Throwable -> L43
            int r12 = r12 - r10
            r11.zzcsJ = r12     // Catch: java.lang.Throwable -> L43
        L41:
            monitor-exit(r11)     // Catch: java.lang.Throwable -> L43
            return
        L43:
            r12 = move-exception
            monitor-exit(r11)     // Catch: java.lang.Throwable -> L43
            throw r12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.stats.WakeLock.zzju(java.lang.String):void");
    }

    private boolean zzjv(String str) {
        return (TextUtils.isEmpty(str) || str.equals(this.zzcsH)) ? false : true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x001d, code lost:
        if (r12.zzcsJ == 0) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0015, code lost:
        if (r0 == false) goto L14;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void zzo(java.lang.String r13, long r14) {
        /*
            r12 = this;
            boolean r0 = r12.zzjv(r13)
            java.lang.String r6 = r12.zzp(r13, r0)
            monitor-enter(r12)
            boolean r13 = r12.zzcsI     // Catch: java.lang.Throwable -> L44
            if (r13 == 0) goto L17
            int r13 = r12.zzbDB     // Catch: java.lang.Throwable -> L44
            int r1 = r13 + 1
            r12.zzbDB = r1     // Catch: java.lang.Throwable -> L44
            if (r13 == 0) goto L1f
            if (r0 != 0) goto L1f
        L17:
            boolean r13 = r12.zzcsI     // Catch: java.lang.Throwable -> L44
            if (r13 != 0) goto L42
            int r13 = r12.zzcsJ     // Catch: java.lang.Throwable -> L44
            if (r13 != 0) goto L42
        L1f:
            com.google.android.gms.common.stats.zze r1 = com.google.android.gms.common.stats.zze.zzAH()     // Catch: java.lang.Throwable -> L44
            android.content.Context r2 = r12.mContext     // Catch: java.lang.Throwable -> L44
            android.os.PowerManager$WakeLock r13 = r12.zzcsF     // Catch: java.lang.Throwable -> L44
            java.lang.String r3 = com.google.android.gms.common.stats.zzc.zza(r13, r6)     // Catch: java.lang.Throwable -> L44
            r4 = 7
            java.lang.String r5 = r12.zzaUr     // Catch: java.lang.Throwable -> L44
            java.lang.String r7 = r12.zzaUt     // Catch: java.lang.Throwable -> L44
            int r8 = r12.zzcsG     // Catch: java.lang.Throwable -> L44
            android.os.WorkSource r13 = r12.zzbCP     // Catch: java.lang.Throwable -> L44
            java.util.List r9 = com.google.android.gms.common.util.zzaa.zzb(r13)     // Catch: java.lang.Throwable -> L44
            r10 = r14
            r1.zza(r2, r3, r4, r5, r6, r7, r8, r9, r10)     // Catch: java.lang.Throwable -> L44
            int r13 = r12.zzcsJ     // Catch: java.lang.Throwable -> L44
            int r13 = r13 + 1
            r12.zzcsJ = r13     // Catch: java.lang.Throwable -> L44
        L42:
            monitor-exit(r12)     // Catch: java.lang.Throwable -> L44
            return
        L44:
            r13 = move-exception
            monitor-exit(r12)     // Catch: java.lang.Throwable -> L44
            throw r13
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.stats.WakeLock.zzo(java.lang.String, long):void");
    }

    private String zzp(String str, boolean z) {
        return (this.zzcsI && z) ? str : this.zzcsH;
    }

    public void acquire(long j) {
        zzt.zzAR();
        zzo(null, j);
        this.zzcsF.acquire(j);
    }

    public void addWorkSource(WorkSource workSource) {
        if (workSource == null || !zzaa.zzbm(this.mContext)) {
            return;
        }
        WorkSource workSource2 = this.zzbCP;
        if (workSource2 != null) {
            workSource2.add(workSource);
        } else {
            this.zzbCP = workSource;
        }
        zzc(this.zzbCP);
    }

    public boolean isHeld() {
        return this.zzcsF.isHeld();
    }

    public void release() {
        zzju(null);
        this.zzcsF.release();
    }

    public void setReferenceCounted(boolean z) {
        this.zzcsF.setReferenceCounted(z);
        this.zzcsI = z;
    }
}
