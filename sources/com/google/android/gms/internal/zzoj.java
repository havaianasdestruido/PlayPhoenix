package com.google.android.gms.internal;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.google.android.gms.ads.reward.RewardItem;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

@zzlz
/* loaded from: classes.dex */
public final class zzoj extends com.google.android.gms.common.internal.safeparcel.zza {
    public static final Parcelable.Creator<zzoj> CREATOR = new zzok();
    public final String type;
    public final int zzVx;

    public zzoj(RewardItem rewardItem) {
        this(rewardItem.getType(), rewardItem.getAmount());
    }

    public zzoj(String str, int i) {
        this.type = str;
        this.zzVx = i;
    }

    public static zzoj zza(JSONArray jSONArray) throws JSONException {
        if (jSONArray == null || jSONArray.length() == 0) {
            return null;
        }
        return new zzoj(jSONArray.getJSONObject(0).optString("rb_type"), jSONArray.getJSONObject(0).optInt("rb_amount"));
    }

    public static zzoj zzaQ(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            return zza(new JSONArray(str));
        } catch (JSONException e) {
            return null;
        }
    }

    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof zzoj)) {
            return false;
        }
        zzoj zzojVar = (zzoj) obj;
        return com.google.android.gms.common.internal.zzaa.equal(this.type, zzojVar.type) && com.google.android.gms.common.internal.zzaa.equal(Integer.valueOf(this.zzVx), Integer.valueOf(zzojVar.zzVx));
    }

    public int hashCode() {
        return com.google.android.gms.common.internal.zzaa.hashCode(this.type, Integer.valueOf(this.zzVx));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        zzok.zza(this, parcel, i);
    }

    public JSONArray zzjV() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("rb_type", this.type);
        jSONObject.put("rb_amount", this.zzVx);
        JSONArray jSONArray = new JSONArray();
        jSONArray.put(jSONObject);
        return jSONArray;
    }
}
