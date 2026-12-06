package com.google.android.gms.cast;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.common.internal.zzaa;
import com.google.android.gms.internal.zzwy;
import java.util.Locale;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class AdBreakClipInfo extends com.google.android.gms.common.internal.safeparcel.zza {
    public static final Parcelable.Creator<AdBreakClipInfo> CREATOR = new zza();
    private final String mMimeType;
    private final String zzGK;
    private final String zzawO;
    private final long zzawP;
    private final String zzawQ;
    private String zzawR;
    private JSONObject zzawS;
    private final String zzzJ;

    /* JADX INFO: Access modifiers changed from: package-private */
    public AdBreakClipInfo(String str, String str2, long j, String str3, String str4, String str5, String str6) {
        JSONObject jSONObject;
        this.zzGK = str;
        this.zzawO = str2;
        this.zzawP = j;
        this.zzzJ = str3;
        this.mMimeType = str4;
        this.zzawQ = str5;
        this.zzawR = str6;
        if (TextUtils.isEmpty(str6)) {
            jSONObject = new JSONObject();
        } else {
            try {
                this.zzawS = new JSONObject(str6);
                return;
            } catch (JSONException e) {
                Log.w("AdBreakClipInfo", String.format(Locale.ROOT, "Error creating AdBreakClipInfo: %s", e.getMessage()));
                this.zzawR = null;
                jSONObject = new JSONObject();
            }
        }
        this.zzawS = jSONObject;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static AdBreakClipInfo zzj(JSONObject jSONObject) {
        if (jSONObject != null && jSONObject.has("id")) {
            try {
                String string = jSONObject.getString("id");
                long zzf = zzwy.zzf(jSONObject.optLong("duration"));
                String optString = jSONObject.optString("clickThroughUrl", null);
                String optString2 = jSONObject.optString("contentUrl", null);
                String optString3 = jSONObject.optString("mimeType", null);
                String optString4 = jSONObject.optString("title", null);
                JSONObject optJSONObject = jSONObject.optJSONObject("customData");
                return new AdBreakClipInfo(string, optString4, zzf, optString2, optString3, optString, optJSONObject == null ? null : optJSONObject.toString());
            } catch (JSONException e) {
                Log.d("AdBreakClipInfo", String.format(Locale.ROOT, "Error while creating an AdBreakClipInfo from JSON: %s", e.getMessage()));
                return null;
            }
        }
        return null;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof AdBreakClipInfo) {
            AdBreakClipInfo adBreakClipInfo = (AdBreakClipInfo) obj;
            return zzwy.zza(this.zzGK, adBreakClipInfo.zzGK) && zzwy.zza(this.zzawO, adBreakClipInfo.zzawO) && this.zzawP == adBreakClipInfo.zzawP && zzwy.zza(this.zzzJ, adBreakClipInfo.zzzJ) && zzwy.zza(this.mMimeType, adBreakClipInfo.mMimeType) && zzwy.zza(this.zzawQ, adBreakClipInfo.zzawQ) && zzwy.zza(this.zzawR, adBreakClipInfo.zzawR);
        }
        return false;
    }

    public String getClickThroughUrl() {
        return this.zzawQ;
    }

    public String getContentUrl() {
        return this.zzzJ;
    }

    public long getDurationInMs() {
        return this.zzawP;
    }

    public String getId() {
        return this.zzGK;
    }

    public String getMimeType() {
        return this.mMimeType;
    }

    public String getTitle() {
        return this.zzawO;
    }

    public int hashCode() {
        return zzaa.hashCode(this.zzGK, this.zzawO, Long.valueOf(this.zzawP), this.zzzJ, this.mMimeType, this.zzawQ, this.zzawR);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        zza.zza(this, parcel, i);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public String zztO() {
        return this.zzawR;
    }
}
