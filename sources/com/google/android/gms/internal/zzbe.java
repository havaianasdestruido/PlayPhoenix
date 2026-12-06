package com.google.android.gms.internal;

import java.util.HashMap;

/* loaded from: classes.dex */
public class zzbe extends zzal<Integer, Long> {
    public Long zzcc;
    public Long zzce;
    public Long zzci;
    public Long zzcj;
    public Long zzqH;
    public Long zzqI;
    public Long zzqJ;
    public Long zzqK;
    public Long zzqL;
    public Long zzqM;
    public Long zzqN;

    public zzbe() {
    }

    public zzbe(String str) {
        zzk(str);
    }

    @Override // com.google.android.gms.internal.zzal
    protected HashMap<Integer, Long> zzM() {
        HashMap<Integer, Long> hashMap = new HashMap<>();
        hashMap.put(0, this.zzqH);
        hashMap.put(1, this.zzqI);
        hashMap.put(2, this.zzqJ);
        hashMap.put(3, this.zzce);
        hashMap.put(4, this.zzcc);
        hashMap.put(5, this.zzqK);
        hashMap.put(6, this.zzqL);
        hashMap.put(7, this.zzqM);
        hashMap.put(8, this.zzcj);
        hashMap.put(9, this.zzci);
        hashMap.put(10, this.zzqN);
        return hashMap;
    }

    @Override // com.google.android.gms.internal.zzal
    protected void zzk(String str) {
        HashMap zzl = zzl(str);
        if (zzl != null) {
            this.zzqH = (Long) zzl.get(0);
            this.zzqI = (Long) zzl.get(1);
            this.zzqJ = (Long) zzl.get(2);
            this.zzce = (Long) zzl.get(3);
            this.zzcc = (Long) zzl.get(4);
            this.zzqK = (Long) zzl.get(5);
            this.zzqL = (Long) zzl.get(6);
            this.zzqM = (Long) zzl.get(7);
            this.zzcj = (Long) zzl.get(8);
            this.zzci = (Long) zzl.get(9);
            this.zzqN = (Long) zzl.get(10);
        }
    }
}
