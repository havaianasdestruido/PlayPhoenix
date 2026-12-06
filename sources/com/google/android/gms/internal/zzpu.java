package com.google.android.gms.internal;

@zzlz
/* loaded from: classes.dex */
public class zzpu {
    private long zzYm;
    private long zzYn = Long.MIN_VALUE;
    private Object zzrU = new Object();

    public zzpu(long j) {
        this.zzYm = j;
    }

    public boolean tryAcquire() {
        synchronized (this.zzrU) {
            long elapsedRealtime = com.google.android.gms.ads.internal.zzw.zzdd().elapsedRealtime();
            if (this.zzYn + this.zzYm > elapsedRealtime) {
                return false;
            }
            this.zzYn = elapsedRealtime;
            return true;
        }
    }
}
