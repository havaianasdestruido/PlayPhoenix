package com.google.android.gms.internal;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

@zzlz
/* loaded from: classes.dex */
public final class zzmk extends com.google.android.gms.common.internal.safeparcel.zza {
    public static final Parcelable.Creator<zzmk> CREATOR = new zzml();
    public final boolean zzSx;
    public final List<String> zzSy;

    public zzmk() {
        this(false, Collections.emptyList());
    }

    public zzmk(boolean z) {
        this(z, Collections.emptyList());
    }

    public zzmk(boolean z, List<String> list) {
        this.zzSx = z;
        this.zzSy = list;
    }

    public static zzmk zzf(JSONObject jSONObject) {
        if (jSONObject == null) {
            return new zzmk();
        }
        JSONArray optJSONArray = jSONObject.optJSONArray("reporting_urls");
        ArrayList arrayList = new ArrayList();
        if (optJSONArray != null) {
            for (int i = 0; i < optJSONArray.length(); i++) {
                try {
                    arrayList.add(optJSONArray.getString(i));
                } catch (JSONException e) {
                    zzpf.w("Error grabbing url from json.", e);
                }
            }
        }
        return new zzmk(jSONObject.optBoolean("enable_protection"), arrayList);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        zzml.zza(this, parcel, i);
    }
}
