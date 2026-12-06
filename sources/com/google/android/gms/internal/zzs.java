package com.google.android.gms.internal;

/* loaded from: classes.dex */
public class zzs extends Exception {
    private long zzA;
    public final zzj zzah;

    public zzs() {
        this.zzah = null;
    }

    public zzs(zzj zzjVar) {
        this.zzah = zzjVar;
    }

    public zzs(Throwable th) {
        super(th);
        this.zzah = null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void zza(long j) {
        this.zzA = j;
    }
}
