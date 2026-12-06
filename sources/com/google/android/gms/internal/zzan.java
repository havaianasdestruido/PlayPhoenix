package com.google.android.gms.internal;

import java.util.HashMap;

/* loaded from: classes.dex */
public class zzan extends zzal<Integer, Object> {
    public String zzaM;
    public String zzaO;
    public String zzaP;
    public String zzaQ;
    public long zzlD;

    public zzan() {
        this.zzaM = "E";
        this.zzlD = -1L;
        this.zzaO = "E";
        this.zzaP = "E";
        this.zzaQ = "E";
    }

    public zzan(String str) {
        this();
        zzk(str);
    }

    @Override // com.google.android.gms.internal.zzal
    protected HashMap<Integer, Object> zzM() {
        HashMap<Integer, Object> hashMap = new HashMap<>();
        hashMap.put(0, this.zzaM);
        hashMap.put(4, this.zzaQ);
        hashMap.put(3, this.zzaP);
        hashMap.put(2, this.zzaO);
        hashMap.put(1, Long.valueOf(this.zzlD));
        return hashMap;
    }

    @Override // com.google.android.gms.internal.zzal
    protected void zzk(String str) {
        HashMap zzl = zzl(str);
        if (zzl != null) {
            this.zzaM = zzl.get(0) == null ? "E" : (String) zzl.get(0);
            this.zzlD = zzl.get(1) == null ? -1L : ((Long) zzl.get(1)).longValue();
            this.zzaO = zzl.get(2) == null ? "E" : (String) zzl.get(2);
            this.zzaP = zzl.get(3) == null ? "E" : (String) zzl.get(3);
            this.zzaQ = zzl.get(4) != null ? (String) zzl.get(4) : "E";
        }
    }
}
