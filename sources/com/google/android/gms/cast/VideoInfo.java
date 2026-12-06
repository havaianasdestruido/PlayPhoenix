package com.google.android.gms.cast;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.zzaa;

/* loaded from: classes.dex */
public final class VideoInfo extends com.google.android.gms.common.internal.safeparcel.zza {
    public static final Parcelable.Creator<VideoInfo> CREATOR = new zzn();
    private int zzazX;
    private int zzrN;
    private int zzrO;

    /* JADX INFO: Access modifiers changed from: package-private */
    public VideoInfo(int i, int i2, int i3) {
        this.zzrN = i;
        this.zzrO = i2;
        this.zzazX = i3;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0052, code lost:
        if (r5 == 1) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0054, code lost:
        if (r5 == 2) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0056, code lost:
        if (r5 == 3) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0058, code lost:
        android.util.Log.d("VideoInfo", java.lang.String.format(java.util.Locale.ROOT, "Unknown HDR type: %s", r4));
        r4 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0069, code lost:
        r4 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x006b, code lost:
        r4 = 4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x006d, code lost:
        r4 = 2;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static com.google.android.gms.cast.VideoInfo zzq(org.json.JSONObject r10) {
        /*
            java.lang.String r0 = "VideoInfo"
            r1 = 0
            if (r10 != 0) goto L6
            return r1
        L6:
            r2 = 0
            r3 = 1
            java.lang.String r4 = "hdrType"
            java.lang.String r4 = r10.getString(r4)     // Catch: org.json.JSONException -> L83
            r5 = -1
            int r6 = r4.hashCode()     // Catch: org.json.JSONException -> L83
            r7 = 3218(0xc92, float:4.51E-42)
            r8 = 3
            r9 = 2
            if (r6 == r7) goto L47
            r7 = 103158(0x192f6, float:1.44555E-40)
            if (r6 == r7) goto L3d
            r7 = 113729(0x1bc41, float:1.59368E-40)
            if (r6 == r7) goto L33
            r7 = 99136405(0x5e8b395, float:2.1883143E-35)
            if (r6 == r7) goto L29
            goto L50
        L29:
            java.lang.String r6 = "hdr10"
            boolean r6 = r4.equals(r6)     // Catch: org.json.JSONException -> L83
            if (r6 == 0) goto L50
            r5 = 1
            goto L50
        L33:
            java.lang.String r6 = "sdr"
            boolean r6 = r4.equals(r6)     // Catch: org.json.JSONException -> L83
            if (r6 == 0) goto L50
            r5 = 3
            goto L50
        L3d:
            java.lang.String r6 = "hdr"
            boolean r6 = r4.equals(r6)     // Catch: org.json.JSONException -> L83
            if (r6 == 0) goto L50
            r5 = 2
            goto L50
        L47:
            java.lang.String r6 = "dv"
            boolean r6 = r4.equals(r6)     // Catch: org.json.JSONException -> L83
            if (r6 == 0) goto L50
            r5 = 0
        L50:
            if (r5 == 0) goto L6f
            if (r5 == r3) goto L6d
            if (r5 == r9) goto L6b
            if (r5 == r8) goto L69
            java.util.Locale r5 = java.util.Locale.ROOT     // Catch: org.json.JSONException -> L83
            java.lang.String r6 = "Unknown HDR type: %s"
            java.lang.Object[] r7 = new java.lang.Object[r3]     // Catch: org.json.JSONException -> L83
            r7[r2] = r4     // Catch: org.json.JSONException -> L83
            java.lang.String r4 = java.lang.String.format(r5, r6, r7)     // Catch: org.json.JSONException -> L83
            android.util.Log.d(r0, r4)     // Catch: org.json.JSONException -> L83
            r4 = 0
            goto L70
        L69:
            r4 = 1
            goto L70
        L6b:
            r4 = 4
            goto L70
        L6d:
            r4 = 2
            goto L70
        L6f:
            r4 = 3
        L70:
            com.google.android.gms.cast.VideoInfo r5 = new com.google.android.gms.cast.VideoInfo     // Catch: org.json.JSONException -> L83
            java.lang.String r6 = "width"
            int r6 = r10.getInt(r6)     // Catch: org.json.JSONException -> L83
            java.lang.String r7 = "height"
            int r10 = r10.getInt(r7)     // Catch: org.json.JSONException -> L83
            r5.<init>(r6, r10, r4)     // Catch: org.json.JSONException -> L83
            return r5
        L83:
            r10 = move-exception
            java.util.Locale r4 = java.util.Locale.ROOT
            java.lang.Object[] r3 = new java.lang.Object[r3]
            java.lang.String r10 = r10.getMessage()
            r3[r2] = r10
            java.lang.String r10 = "Error while creating a VideoInfo instance from JSON: %s"
            java.lang.String r10 = java.lang.String.format(r4, r10, r3)
            android.util.Log.d(r0, r10)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.cast.VideoInfo.zzq(org.json.JSONObject):com.google.android.gms.cast.VideoInfo");
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof VideoInfo) {
            VideoInfo videoInfo = (VideoInfo) obj;
            return this.zzrO == videoInfo.getHeight() && this.zzrN == videoInfo.getWidth() && this.zzazX == videoInfo.getHdrType();
        }
        return false;
    }

    public int getHdrType() {
        return this.zzazX;
    }

    public int getHeight() {
        return this.zzrO;
    }

    public int getWidth() {
        return this.zzrN;
    }

    public int hashCode() {
        return zzaa.hashCode(Integer.valueOf(this.zzrO), Integer.valueOf(this.zzrN), Integer.valueOf(this.zzazX));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        zzn.zza(this, parcel, i);
    }
}
