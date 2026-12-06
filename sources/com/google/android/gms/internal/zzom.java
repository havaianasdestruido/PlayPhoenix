package com.google.android.gms.internal;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

@zzlz
/* loaded from: classes.dex */
public class zzom extends com.google.android.gms.common.internal.safeparcel.zza {
    public static final Parcelable.Creator<zzom> CREATOR = new zzon();
    public final boolean zzVA;
    public final boolean zzVB;
    public final List<String> zzVC;
    public final String zzVy;
    public final String zzVz;

    public zzom(String str, String str2, boolean z, boolean z2, List<String> list) {
        this.zzVy = str;
        this.zzVz = str2;
        this.zzVA = z;
        this.zzVB = z2;
        this.zzVC = list;
    }

    public static zzom zzh(JSONObject jSONObject) throws JSONException {
        if (jSONObject == null) {
            return null;
        }
        String optString = jSONObject.optString("click_string", "");
        String optString2 = jSONObject.optString("report_url", "");
        boolean optBoolean = jSONObject.optBoolean("rendered_ad_enabled", false);
        boolean optBoolean2 = jSONObject.optBoolean("non_malicious_reporting_enabled", false);
        JSONArray optJSONArray = jSONObject.optJSONArray("allowed_headers");
        if (optJSONArray == null) {
            optJSONArray = new JSONArray();
        }
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < optJSONArray.length(); i++) {
            String optString3 = optJSONArray.optString(i);
            if (!TextUtils.isEmpty(optString3)) {
                arrayList.add(optString3.toLowerCase(Locale.ENGLISH));
            }
        }
        return new zzom(optString, optString2, optBoolean, optBoolean2, arrayList);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        zzon.zza(this, parcel, i);
    }
}
