package com.google.android.gms.internal;

import java.util.HashMap;

/* loaded from: classes.dex */
public class zzbc extends zzal<Integer, Long> {
    public Long zzqk;
    public Long zzql;

    public zzbc() {
    }

    public zzbc(String str) {
        zzk(str);
    }

    @Override // com.google.android.gms.internal.zzal
    protected HashMap<Integer, Long> zzM() {
        HashMap<Integer, Long> hashMap = new HashMap<>();
        hashMap.put(0, this.zzqk);
        hashMap.put(1, this.zzql);
        return hashMap;
    }

    @Override // com.google.android.gms.internal.zzal
    protected void zzk(String str) {
        HashMap zzl = zzl(str);
        if (zzl != null) {
            this.zzqk = (Long) zzl.get(0);
            this.zzql = (Long) zzl.get(1);
        }
    }
}
