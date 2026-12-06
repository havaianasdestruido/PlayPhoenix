package com.google.android.gms.internal;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

@zzlz
/* loaded from: classes.dex */
public final class zzjm {
    public final long zzKA;
    public final String zzKB;
    public final int zzKC;
    public final int zzKD;
    public final long zzKE;
    public final boolean zzKF;
    public final boolean zzKG;
    public int zzKH;
    public int zzKI;
    public final List<zzjl> zzKs;
    public final long zzKt;
    public final List<String> zzKu;
    public final List<String> zzKv;
    public final List<String> zzKw;
    public final List<String> zzKx;
    public final boolean zzKy;
    public final String zzKz;

    public zzjm(String str) throws JSONException {
        this(new JSONObject(str));
    }

    public zzjm(List<zzjl> list, long j, List<String> list2, List<String> list3, List<String> list4, List<String> list5, boolean z, String str, long j2, int i, int i2, String str2, int i3, int i4, long j3, boolean z2) {
        this.zzKs = list;
        this.zzKt = j;
        this.zzKu = list2;
        this.zzKv = list3;
        this.zzKw = list4;
        this.zzKx = list5;
        this.zzKy = z;
        this.zzKz = str;
        this.zzKA = j2;
        this.zzKH = i;
        this.zzKI = i2;
        this.zzKB = str2;
        this.zzKC = i3;
        this.zzKD = i4;
        this.zzKE = j3;
        this.zzKF = z2;
        this.zzKG = false;
    }

    public zzjm(JSONObject jSONObject) throws JSONException {
        if (zzpf.zzao(2)) {
            String valueOf = String.valueOf(jSONObject.toString(2));
            zzpf.v(valueOf.length() != 0 ? "Mediation Response JSON: ".concat(valueOf) : new String("Mediation Response JSON: "));
        }
        JSONArray jSONArray = jSONObject.getJSONArray("ad_networks");
        ArrayList arrayList = new ArrayList(jSONArray.length());
        int i = -1;
        for (int i2 = 0; i2 < jSONArray.length(); i2++) {
            zzjl zzjlVar = new zzjl(jSONArray.getJSONObject(i2));
            arrayList.add(zzjlVar);
            if (i < 0 && zza(zzjlVar)) {
                i = i2;
            }
        }
        this.zzKH = i;
        this.zzKI = jSONArray.length();
        this.zzKs = Collections.unmodifiableList(arrayList);
        this.zzKz = jSONObject.optString("qdata");
        this.zzKD = jSONObject.optInt("fs_model_type", -1);
        this.zzKE = jSONObject.optLong("timeout_ms", -1L);
        JSONObject optJSONObject = jSONObject.optJSONObject("settings");
        if (optJSONObject == null) {
            this.zzKt = -1L;
            this.zzKu = null;
            this.zzKv = null;
            this.zzKw = null;
            this.zzKx = null;
            this.zzKA = -1L;
            this.zzKB = null;
            this.zzKC = 0;
            this.zzKF = false;
            this.zzKy = false;
            this.zzKG = false;
            return;
        }
        this.zzKt = optJSONObject.optLong("ad_network_timeout_millis", -1L);
        this.zzKu = com.google.android.gms.ads.internal.zzw.zzdq().zza(optJSONObject, "click_urls");
        this.zzKv = com.google.android.gms.ads.internal.zzw.zzdq().zza(optJSONObject, "imp_urls");
        this.zzKw = com.google.android.gms.ads.internal.zzw.zzdq().zza(optJSONObject, "nofill_urls");
        this.zzKx = com.google.android.gms.ads.internal.zzw.zzdq().zza(optJSONObject, "remote_ping_urls");
        this.zzKy = optJSONObject.optBoolean("render_in_browser", false);
        long optLong = optJSONObject.optLong("refresh", -1L);
        this.zzKA = optLong > 0 ? 1000 * optLong : -1L;
        zzoj zza = zzoj.zza(optJSONObject.optJSONArray("rewards"));
        if (zza == null) {
            this.zzKB = null;
            this.zzKC = 0;
        } else {
            this.zzKB = zza.type;
            this.zzKC = zza.zzVx;
        }
        this.zzKF = optJSONObject.optBoolean("use_displayed_impression", false);
        this.zzKG = optJSONObject.optBoolean("allow_pub_rendered_attribution", false);
    }

    private boolean zza(zzjl zzjlVar) {
        for (String str : zzjlVar.zzKe) {
            if (str.equals("com.google.ads.mediation.admob.AdMobAdapter")) {
                return true;
            }
        }
        return false;
    }
}
