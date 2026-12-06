package com.google.android.gms.cast;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.Log;
import com.google.android.gms.internal.zzwy;
import java.util.Arrays;
import java.util.Locale;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class AdBreakInfo extends com.google.android.gms.common.internal.safeparcel.zza {
    public static final Parcelable.Creator<AdBreakInfo> CREATOR = new zzb();
    private final String zzGK;
    private final long zzawP;
    private final long zzawT;
    private final boolean zzawU;
    private String[] zzawV;

    public AdBreakInfo(long j, String str, long j2, boolean z, String[] strArr) {
        this.zzawT = j;
        this.zzGK = str;
        this.zzawP = j2;
        this.zzawU = z;
        this.zzawV = strArr;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static AdBreakInfo zzk(JSONObject jSONObject) {
        String[] strArr;
        if (jSONObject != null && jSONObject.has("id") && jSONObject.has("position")) {
            try {
                String string = jSONObject.getString("id");
                long zzf = zzwy.zzf(jSONObject.getLong("position"));
                boolean optBoolean = jSONObject.optBoolean("isWatched");
                long zzf2 = zzwy.zzf(jSONObject.optLong("duration"));
                JSONArray optJSONArray = jSONObject.optJSONArray("breakClipIds");
                if (optJSONArray != null) {
                    String[] strArr2 = new String[optJSONArray.length()];
                    for (int i = 0; i < optJSONArray.length(); i++) {
                        strArr2[i] = optJSONArray.getString(i);
                    }
                    strArr = strArr2;
                } else {
                    strArr = null;
                }
                return new AdBreakInfo(zzf, string, zzf2, optBoolean, strArr);
            } catch (JSONException e) {
                Log.d("AdBreakInfo", String.format(Locale.ROOT, "Error while creating an AdBreakInfo from JSON: %s", e.getMessage()));
            }
        }
        return null;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof AdBreakInfo) {
            AdBreakInfo adBreakInfo = (AdBreakInfo) obj;
            return zzwy.zza(this.zzGK, adBreakInfo.zzGK) && this.zzawT == adBreakInfo.zzawT && this.zzawP == adBreakInfo.zzawP && this.zzawU == adBreakInfo.zzawU && Arrays.equals(this.zzawV, adBreakInfo.zzawV);
        }
        return false;
    }

    public String[] getBreakClipIds() {
        return this.zzawV;
    }

    public long getDurationInMs() {
        return this.zzawP;
    }

    public String getId() {
        return this.zzGK;
    }

    public long getPlaybackPositionInMs() {
        return this.zzawT;
    }

    public int hashCode() {
        return this.zzGK.hashCode();
    }

    public boolean isWatched() {
        return this.zzawU;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        zzb.zza(this, parcel, i);
    }
}
