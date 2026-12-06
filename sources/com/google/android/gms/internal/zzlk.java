package com.google.android.gms.internal;

import android.content.Context;
import com.google.android.gms.internal.zzll;
import com.google.android.gms.internal.zzow;

@zzlz
/* loaded from: classes.dex */
public abstract class zzlk extends zzpe {
    protected final Context mContext;
    protected final zzll.zza zzPD;
    protected final zzow.zza zzPE;
    protected zzmi zzPF;
    protected final Object zzPH;
    protected final Object zzrU;

    /* JADX INFO: Access modifiers changed from: protected */
    /* loaded from: classes.dex */
    public static final class zza extends Exception {
        private final int zzPL;

        public zza(String str, int i) {
            super(str);
            this.zzPL = i;
        }

        public int getErrorCode() {
            return this.zzPL;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public zzlk(Context context, zzow.zza zzaVar, zzll.zza zzaVar2) {
        super(true);
        this.zzrU = new Object();
        this.zzPH = new Object();
        this.mContext = context;
        this.zzPE = zzaVar;
        this.zzPF = zzaVar.zzVU;
        this.zzPD = zzaVar2;
    }

    @Override // com.google.android.gms.internal.zzpe
    public void onStop() {
    }

    protected abstract zzow zzV(int i);

    /* JADX WARN: Removed duplicated region for block: B:17:0x0033 A[Catch: all -> 0x0060, TryCatch #0 {, blocks: (B:4:0x0003, B:5:0x000c, B:21:0x0050, B:22:0x005e, B:8:0x0015, B:13:0x0020, B:15:0x002f, B:17:0x0033, B:18:0x0038, B:20:0x0045, B:19:0x003b, B:14:0x0028), top: B:29:0x0003, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x003b A[Catch: all -> 0x0060, TryCatch #0 {, blocks: (B:4:0x0003, B:5:0x000c, B:21:0x0050, B:22:0x005e, B:8:0x0015, B:13:0x0020, B:15:0x002f, B:17:0x0033, B:18:0x0038, B:20:0x0045, B:19:0x003b, B:14:0x0028), top: B:29:0x0003, inners: #1 }] */
    @Override // com.google.android.gms.internal.zzpe
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void zzcz() {
        /*
            r5 = this;
            java.lang.Object r0 = r5.zzrU
            monitor-enter(r0)
            java.lang.String r1 = "AdRendererBackgroundTask started."
            com.google.android.gms.internal.zzpf.d(r1)     // Catch: java.lang.Throwable -> L60
            com.google.android.gms.internal.zzow$zza r1 = r5.zzPE     // Catch: java.lang.Throwable -> L60
            int r1 = r1.errorCode     // Catch: java.lang.Throwable -> L60
            long r2 = android.os.SystemClock.elapsedRealtime()     // Catch: com.google.android.gms.internal.zzlk.zza -> L14 java.lang.Throwable -> L60
            r5.zzm(r2)     // Catch: com.google.android.gms.internal.zzlk.zza -> L14 java.lang.Throwable -> L60
            goto L50
        L14:
            r1 = move-exception
            int r2 = r1.getErrorCode()     // Catch: java.lang.Throwable -> L60
            r3 = 3
            if (r2 == r3) goto L28
            r3 = -1
            if (r2 != r3) goto L20
            goto L28
        L20:
            java.lang.String r1 = r1.getMessage()     // Catch: java.lang.Throwable -> L60
            com.google.android.gms.internal.zzpf.w(r1)     // Catch: java.lang.Throwable -> L60
            goto L2f
        L28:
            java.lang.String r1 = r1.getMessage()     // Catch: java.lang.Throwable -> L60
            com.google.android.gms.internal.zzpf.i(r1)     // Catch: java.lang.Throwable -> L60
        L2f:
            com.google.android.gms.internal.zzmi r1 = r5.zzPF     // Catch: java.lang.Throwable -> L60
            if (r1 != 0) goto L3b
            com.google.android.gms.internal.zzmi r1 = new com.google.android.gms.internal.zzmi     // Catch: java.lang.Throwable -> L60
            r1.<init>(r2)     // Catch: java.lang.Throwable -> L60
        L38:
            r5.zzPF = r1     // Catch: java.lang.Throwable -> L60
            goto L45
        L3b:
            com.google.android.gms.internal.zzmi r1 = new com.google.android.gms.internal.zzmi     // Catch: java.lang.Throwable -> L60
            com.google.android.gms.internal.zzmi r3 = r5.zzPF     // Catch: java.lang.Throwable -> L60
            long r3 = r3.zzKA     // Catch: java.lang.Throwable -> L60
            r1.<init>(r2, r3)     // Catch: java.lang.Throwable -> L60
            goto L38
        L45:
            android.os.Handler r1 = com.google.android.gms.internal.zzpj.zzXk     // Catch: java.lang.Throwable -> L60
            com.google.android.gms.internal.zzlk$1 r3 = new com.google.android.gms.internal.zzlk$1     // Catch: java.lang.Throwable -> L60
            r3.<init>()     // Catch: java.lang.Throwable -> L60
            r1.post(r3)     // Catch: java.lang.Throwable -> L60
            r1 = r2
        L50:
            com.google.android.gms.internal.zzow r1 = r5.zzV(r1)     // Catch: java.lang.Throwable -> L60
            android.os.Handler r2 = com.google.android.gms.internal.zzpj.zzXk     // Catch: java.lang.Throwable -> L60
            com.google.android.gms.internal.zzlk$2 r3 = new com.google.android.gms.internal.zzlk$2     // Catch: java.lang.Throwable -> L60
            r3.<init>()     // Catch: java.lang.Throwable -> L60
            r2.post(r3)     // Catch: java.lang.Throwable -> L60
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L60
            return
        L60:
            r1 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L60
            goto L64
        L63:
            throw r1
        L64:
            goto L63
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.zzlk.zzcz():void");
    }

    protected abstract void zzm(long j) throws zza;

    protected void zzn(zzow zzowVar) {
        this.zzPD.zzb(zzowVar);
    }
}
