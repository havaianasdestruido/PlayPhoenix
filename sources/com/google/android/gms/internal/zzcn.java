package com.google.android.gms.internal;

import android.os.IInterface;
import android.os.Looper;
import java.util.HashMap;

/* loaded from: classes.dex */
public class zzcn<L, W extends IInterface> {
    private final Looper zzrD;
    private final zza<L, W> zzrE;
    private final HashMap<L, W> zzrF = new HashMap<>();

    /* loaded from: classes.dex */
    public interface zza<L, W extends IInterface> {
        W zza(L l, Looper looper);
    }

    public zzcn(Looper looper, zza<L, W> zzaVar) {
        this.zzrD = looper;
        this.zzrE = zzaVar;
    }

    public W zzc(L l) {
        W w = this.zzrF.get(l);
        if (w == null) {
            W zza2 = this.zzrE.zza(l, this.zzrD);
            this.zzrF.put(l, zza2);
            return zza2;
        }
        return w;
    }
}
