package com.google.android.gms.internal;

import android.os.Looper;
import java.util.Collections;
import java.util.Set;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public class zzzx {
    private final Set<zzzw<?>> zzawc = Collections.newSetFromMap(new WeakHashMap());

    public static <L> zzzw<L> zzb(L l, Looper looper, String str) {
        com.google.android.gms.common.internal.zzac.zzb(l, "Listener must not be null");
        com.google.android.gms.common.internal.zzac.zzb(looper, "Looper must not be null");
        com.google.android.gms.common.internal.zzac.zzb(str, "Listener type must not be null");
        return new zzzw<>(looper, l, str);
    }

    public void release() {
        for (zzzw<?> zzzwVar : this.zzawc) {
            zzzwVar.clear();
        }
        this.zzawc.clear();
    }

    public <L> zzzw<L> zza(L l, Looper looper, String str) {
        zzzw<L> zzb = zzb(l, looper, str);
        this.zzawc.add(zzb);
        return zzb;
    }

    public <L> zzzw<L> zzb(L l, Looper looper) {
        return zza(l, looper, "NO_TYPE");
    }
}
