package com.google.android.gms.internal;

import android.support.v4.app.NotificationCompat;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

@zzlz
/* loaded from: classes.dex */
public class zzoy {
    private String mAppId;
    private final long zzWg;
    private String zzWj;
    private final List<String> zzWh = new ArrayList();
    private final Map<String, zzjm> zzWi = new HashMap();
    private boolean zzWk = false;

    public zzoy(String str, long j) {
        this.zzWj = str;
        this.zzWg = j;
        zzaS(str);
    }

    private void zzaS(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (jSONObject.optInt(NotificationCompat.CATEGORY_STATUS, -1) != 1) {
                this.zzWk = false;
                zzpf.w("App settings could not be fetched successfully.");
                return;
            }
            this.zzWk = true;
            this.mAppId = jSONObject.optString("app_id");
            JSONArray optJSONArray = jSONObject.optJSONArray("ad_unit_id_settings");
            if (optJSONArray == null) {
                return;
            }
            for (int i = 0; i < optJSONArray.length(); i++) {
                zzi(optJSONArray.getJSONObject(i));
            }
        } catch (JSONException e) {
            zzpf.w("Exception occurred while processing app setting json", e);
            com.google.android.gms.ads.internal.zzw.zzdb().zza(e, "AppSettings.parseAppSettingsJson");
        }
    }

    private void zzi(JSONObject jSONObject) throws JSONException {
        JSONObject optJSONObject;
        String optString = jSONObject.optString("format");
        String optString2 = jSONObject.optString("ad_unit_id");
        if (TextUtils.isEmpty(optString) || TextUtils.isEmpty(optString2)) {
            return;
        }
        if ("interstitial".equalsIgnoreCase(optString)) {
            this.zzWh.add(optString2);
        } else if (!"rewarded".equalsIgnoreCase(optString) || (optJSONObject = jSONObject.optJSONObject("mediation_config")) == null) {
        } else {
            this.zzWi.put(optString2, new zzjm(optJSONObject));
        }
    }

    public String getAppId() {
        return this.mAppId;
    }

    public long zzkh() {
        return this.zzWg;
    }

    public boolean zzki() {
        return this.zzWk;
    }

    public String zzkj() {
        return this.zzWj;
    }

    public Map<String, zzjm> zzkk() {
        return this.zzWi;
    }
}
