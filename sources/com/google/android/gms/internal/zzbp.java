package com.google.android.gms.internal;

import com.google.android.gms.internal.zzag;
import java.util.concurrent.Callable;

/* loaded from: classes.dex */
public class zzbp implements Callable {
    private final zzbd zzpy;
    private final zzag.zza zzqU;

    public zzbp(zzbd zzbdVar, zzag.zza zzaVar) {
        this.zzpy = zzbdVar;
        this.zzqU = zzaVar;
    }

    @Override // java.util.concurrent.Callable
    /* renamed from: zzbj */
    public Void call() throws Exception {
        if (this.zzpy.zzaR() != null) {
            this.zzpy.zzaR().get();
        }
        zzag.zza zzaQ = this.zzpy.zzaQ();
        if (zzaQ != null) {
            try {
                synchronized (this.zzqU) {
                    zzcgg.zza(this.zzqU, zzcgg.zzf(zzaQ));
                }
                return null;
            } catch (zzcgf e) {
                return null;
            }
        }
        return null;
    }
}
