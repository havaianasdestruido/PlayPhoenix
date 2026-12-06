package com.google.android.gms.internal;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

@zzlz
/* loaded from: classes.dex */
public final class zzjl {
    public final String zzKc;
    public final String zzKd;
    public final List<String> zzKe;
    public final String zzKf;
    public final String zzKg;
    public final List<String> zzKh;
    public final List<String> zzKi;
    public final List<String> zzKj;
    public final String zzKk;
    public final List<String> zzKl;
    public final List<String> zzKm;
    public final String zzKn;
    public final String zzKo;
    public final String zzKp;
    public final List<String> zzKq;
    public final String zzKr;

    public zzjl(String str, String str2, List<String> list, String str3, String str4, List<String> list2, List<String> list3, String str5, String str6, List<String> list4, List<String> list5, String str7, String str8, String str9, List<String> list6, String str10, List<String> list7) {
        this.zzKc = str;
        this.zzKd = str2;
        this.zzKe = list;
        this.zzKf = str3;
        this.zzKg = str4;
        this.zzKh = list2;
        this.zzKi = list3;
        this.zzKk = str5;
        this.zzKl = list4;
        this.zzKm = list5;
        this.zzKn = str7;
        this.zzKo = str8;
        this.zzKp = str9;
        this.zzKq = list6;
        this.zzKr = str10;
        this.zzKj = list7;
    }

    public zzjl(JSONObject jSONObject) throws JSONException {
        this.zzKd = jSONObject.optString("id");
        JSONArray jSONArray = jSONObject.getJSONArray("adapters");
        ArrayList arrayList = new ArrayList(jSONArray.length());
        for (int i = 0; i < jSONArray.length(); i++) {
            arrayList.add(jSONArray.getString(i));
        }
        this.zzKe = Collections.unmodifiableList(arrayList);
        this.zzKf = jSONObject.optString("allocation_id", null);
        this.zzKh = com.google.android.gms.ads.internal.zzw.zzdq().zza(jSONObject, "clickurl");
        this.zzKi = com.google.android.gms.ads.internal.zzw.zzdq().zza(jSONObject, "imp_urls");
        this.zzKj = com.google.android.gms.ads.internal.zzw.zzdq().zza(jSONObject, "fill_urls");
        this.zzKl = com.google.android.gms.ads.internal.zzw.zzdq().zza(jSONObject, "video_start_urls");
        this.zzKm = com.google.android.gms.ads.internal.zzw.zzdq().zza(jSONObject, "video_complete_urls");
        JSONObject optJSONObject = jSONObject.optJSONObject("ad");
        this.zzKc = optJSONObject != null ? optJSONObject.toString() : null;
        JSONObject optJSONObject2 = jSONObject.optJSONObject("data");
        this.zzKk = optJSONObject2 != null ? optJSONObject2.toString() : null;
        this.zzKg = optJSONObject2 != null ? optJSONObject2.optString("class_name") : null;
        this.zzKn = jSONObject.optString("html_template", null);
        this.zzKo = jSONObject.optString("ad_base_url", null);
        JSONObject optJSONObject3 = jSONObject.optJSONObject("assets");
        this.zzKp = optJSONObject3 != null ? optJSONObject3.toString() : null;
        this.zzKq = com.google.android.gms.ads.internal.zzw.zzdq().zza(jSONObject, "template_ids");
        JSONObject optJSONObject4 = jSONObject.optJSONObject("ad_loader_options");
        this.zzKr = optJSONObject4 != null ? optJSONObject4.toString() : null;
    }
}
