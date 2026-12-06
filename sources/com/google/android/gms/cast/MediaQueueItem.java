package com.google.android.gms.cast;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.zzaa;
import com.google.android.gms.common.util.zzp;
import com.google.android.gms.internal.zzwy;
import java.util.Arrays;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class MediaQueueItem extends com.google.android.gms.common.internal.safeparcel.zza {
    public static final Parcelable.Creator<MediaQueueItem> CREATOR = new zzj();
    String zzawR;
    private JSONObject zzawS;
    private MediaInfo zzayC;
    private int zzayD;
    private boolean zzayE;
    private double zzayF;
    private double zzayG;
    private double zzayH;
    private long[] zzayI;

    /* loaded from: classes.dex */
    public static class Builder {
        private final MediaQueueItem zzayJ;

        public Builder(MediaInfo mediaInfo) throws IllegalArgumentException {
            this.zzayJ = new MediaQueueItem(mediaInfo);
        }

        public MediaQueueItem build() {
            this.zzayJ.zzue();
            return this.zzayJ;
        }
    }

    private MediaQueueItem(MediaInfo mediaInfo) throws IllegalArgumentException {
        this(mediaInfo, 0, true, 0.0d, Double.POSITIVE_INFINITY, 0.0d, null, null);
        if (mediaInfo == null) {
            throw new IllegalArgumentException("media cannot be null.");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public MediaQueueItem(MediaInfo mediaInfo, int i, boolean z, double d, double d2, double d3, long[] jArr, String str) {
        this.zzayC = mediaInfo;
        this.zzayD = i;
        this.zzayE = z;
        this.zzayF = d;
        this.zzayG = d2;
        this.zzayH = d3;
        this.zzayI = jArr;
        this.zzawR = str;
        if (str == null) {
            this.zzawS = null;
            return;
        }
        try {
            this.zzawS = new JSONObject(this.zzawR);
        } catch (JSONException e) {
            this.zzawS = null;
            this.zzawR = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public MediaQueueItem(JSONObject jSONObject) throws JSONException {
        this(null, 0, true, 0.0d, Double.POSITIVE_INFINITY, 0.0d, null, null);
        zzo(jSONObject);
    }

    public boolean equals(Object obj) {
        JSONObject jSONObject;
        if (this == obj) {
            return true;
        }
        if (obj instanceof MediaQueueItem) {
            MediaQueueItem mediaQueueItem = (MediaQueueItem) obj;
            if ((this.zzawS == null) != (mediaQueueItem.zzawS == null)) {
                return false;
            }
            JSONObject jSONObject2 = this.zzawS;
            return (jSONObject2 == null || (jSONObject = mediaQueueItem.zzawS) == null || zzp.zze(jSONObject2, jSONObject)) && zzwy.zza(this.zzayC, mediaQueueItem.zzayC) && this.zzayD == mediaQueueItem.zzayD && this.zzayE == mediaQueueItem.zzayE && this.zzayF == mediaQueueItem.zzayF && this.zzayG == mediaQueueItem.zzayG && this.zzayH == mediaQueueItem.zzayH && Arrays.equals(this.zzayI, mediaQueueItem.zzayI);
        }
        return false;
    }

    public long[] getActiveTrackIds() {
        return this.zzayI;
    }

    public boolean getAutoplay() {
        return this.zzayE;
    }

    public int getItemId() {
        return this.zzayD;
    }

    public MediaInfo getMedia() {
        return this.zzayC;
    }

    public double getPlaybackDuration() {
        return this.zzayG;
    }

    public double getPreloadTime() {
        return this.zzayH;
    }

    public double getStartTime() {
        return this.zzayF;
    }

    public int hashCode() {
        return zzaa.hashCode(this.zzayC, Integer.valueOf(this.zzayD), Boolean.valueOf(this.zzayE), Double.valueOf(this.zzayF), Double.valueOf(this.zzayG), Double.valueOf(this.zzayH), Integer.valueOf(Arrays.hashCode(this.zzayI)), String.valueOf(this.zzawS));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        JSONObject jSONObject = this.zzawS;
        this.zzawR = jSONObject == null ? null : jSONObject.toString();
        zzj.zza(this, parcel, i);
    }

    public boolean zzo(JSONObject jSONObject) throws JSONException {
        boolean z;
        long[] jArr;
        boolean z2;
        int i;
        boolean z3 = false;
        if (jSONObject.has("media")) {
            this.zzayC = new MediaInfo(jSONObject.getJSONObject("media"));
            z = true;
        } else {
            z = false;
        }
        if (jSONObject.has("itemId") && this.zzayD != (i = jSONObject.getInt("itemId"))) {
            this.zzayD = i;
            z = true;
        }
        if (jSONObject.has("autoplay") && this.zzayE != (z2 = jSONObject.getBoolean("autoplay"))) {
            this.zzayE = z2;
            z = true;
        }
        if (jSONObject.has("startTime")) {
            double d = jSONObject.getDouble("startTime");
            if (Math.abs(d - this.zzayF) > 1.0E-7d) {
                this.zzayF = d;
                z = true;
            }
        }
        if (jSONObject.has("playbackDuration")) {
            double d2 = jSONObject.getDouble("playbackDuration");
            if (Math.abs(d2 - this.zzayG) > 1.0E-7d) {
                this.zzayG = d2;
                z = true;
            }
        }
        if (jSONObject.has("preloadTime")) {
            double d3 = jSONObject.getDouble("preloadTime");
            if (Math.abs(d3 - this.zzayH) > 1.0E-7d) {
                this.zzayH = d3;
                z = true;
            }
        }
        if (jSONObject.has("activeTrackIds")) {
            JSONArray jSONArray = jSONObject.getJSONArray("activeTrackIds");
            int length = jSONArray.length();
            jArr = new long[length];
            for (int i2 = 0; i2 < length; i2++) {
                jArr[i2] = jSONArray.getLong(i2);
            }
            long[] jArr2 = this.zzayI;
            if (jArr2 != null && jArr2.length == length) {
                for (int i3 = 0; i3 < length; i3++) {
                    if (this.zzayI[i3] == jArr[i3]) {
                    }
                }
            }
            z3 = true;
            break;
        } else {
            jArr = null;
        }
        if (z3) {
            this.zzayI = jArr;
            z = true;
        }
        if (jSONObject.has("customData")) {
            this.zzawS = jSONObject.getJSONObject("customData");
            return true;
        }
        return z;
    }

    void zzue() throws IllegalArgumentException {
        if (this.zzayC == null) {
            throw new IllegalArgumentException("media cannot be null.");
        }
        if (Double.isNaN(this.zzayF) || this.zzayF < 0.0d) {
            throw new IllegalArgumentException("startTime cannot be negative or NaN.");
        }
        if (Double.isNaN(this.zzayG)) {
            throw new IllegalArgumentException("playbackDuration cannot be NaN.");
        }
        if (Double.isNaN(this.zzayH) || this.zzayH < 0.0d) {
            throw new IllegalArgumentException("preloadTime cannot be negative or Nan.");
        }
    }
}
