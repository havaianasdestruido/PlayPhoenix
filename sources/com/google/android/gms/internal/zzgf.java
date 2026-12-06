package com.google.android.gms.internal;

import java.util.HashMap;
import java.util.Map;

@zzlz
/* loaded from: classes.dex */
public class zzgf {
    private final Map<String, zzge> zzFC = new HashMap();
    private final zzgg zzsG;

    public zzgf(zzgg zzggVar) {
        this.zzsG = zzggVar;
    }

    public void zza(String str, zzge zzgeVar) {
        this.zzFC.put(str, zzgeVar);
    }

    public void zza(String str, String str2, long j) {
        zzgc.zza(this.zzsG, this.zzFC.get(str2), j, str);
        this.zzFC.put(str, zzgc.zza(this.zzsG, j));
    }

    public zzgg zzfJ() {
        return this.zzsG;
    }
}
