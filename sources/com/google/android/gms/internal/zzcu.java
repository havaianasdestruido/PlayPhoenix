package com.google.android.gms.internal;

import org.json.JSONObject;

@zzlz
/* loaded from: classes.dex */
public final class zzcu {
    private final String zzwt;
    private final JSONObject zzwu;
    private final String zzwv;
    private final String zzww;
    private final boolean zzwx;
    private final boolean zzwy;

    public zzcu(String str, zzqc zzqcVar, String str2, JSONObject jSONObject, boolean z, boolean z2) {
        this.zzww = zzqcVar.zzaZ;
        this.zzwu = jSONObject;
        this.zzwv = str;
        this.zzwt = str2;
        this.zzwx = z;
        this.zzwy = z2;
    }

    public String zzdK() {
        return this.zzwt;
    }

    public String zzdL() {
        return this.zzww;
    }

    public JSONObject zzdM() {
        return this.zzwu;
    }

    public String zzdN() {
        return this.zzwv;
    }

    public boolean zzdO() {
        return this.zzwx;
    }

    public boolean zzdP() {
        return this.zzwy;
    }
}
