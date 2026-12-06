package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.zzaa;
import java.util.Comparator;

/* loaded from: classes.dex */
public class DetectedActivity extends com.google.android.gms.common.internal.safeparcel.zza {
    int zzbDe;
    int zzbDf;
    public static final Comparator<DetectedActivity> zzbDb = new Comparator<DetectedActivity>() { // from class: com.google.android.gms.location.DetectedActivity.1
        @Override // java.util.Comparator
        /* renamed from: zza */
        public int compare(DetectedActivity detectedActivity, DetectedActivity detectedActivity2) {
            int compareTo = Integer.valueOf(detectedActivity2.getConfidence()).compareTo(Integer.valueOf(detectedActivity.getConfidence()));
            return compareTo == 0 ? Integer.valueOf(detectedActivity.getType()).compareTo(Integer.valueOf(detectedActivity2.getType())) : compareTo;
        }
    };
    public static final int[] zzbDc = {9, 10};
    public static final int[] zzbDd = {0, 1, 2, 4, 5, 6, 7, 8, 10, 11, 12, 13, 14};
    public static final Parcelable.Creator<DetectedActivity> CREATOR = new zzh();

    public DetectedActivity(int i, int i2) {
        this.zzbDe = i;
        this.zzbDf = i2;
    }

    private int zznM(int i) {
        if (i > 15) {
            return 4;
        }
        return i;
    }

    public static String zznN(int i) {
        switch (i) {
            case 0:
                return "IN_VEHICLE";
            case 1:
                return "ON_BICYCLE";
            case 2:
                return "ON_FOOT";
            case 3:
                return "STILL";
            case 4:
                return "UNKNOWN";
            case 5:
                return "TILTING";
            case 6:
            default:
                return Integer.toString(i);
            case 7:
                return "WALKING";
            case 8:
                return "RUNNING";
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        DetectedActivity detectedActivity = (DetectedActivity) obj;
        return this.zzbDe == detectedActivity.zzbDe && this.zzbDf == detectedActivity.zzbDf;
    }

    public int getConfidence() {
        return this.zzbDf;
    }

    public int getType() {
        return zznM(this.zzbDe);
    }

    public int hashCode() {
        return zzaa.hashCode(Integer.valueOf(this.zzbDe), Integer.valueOf(this.zzbDf));
    }

    public String toString() {
        String valueOf = String.valueOf(zznN(getType()));
        int i = this.zzbDf;
        StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 48);
        sb.append("DetectedActivity [type=");
        sb.append(valueOf);
        sb.append(", confidence=");
        sb.append(i);
        sb.append("]");
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        zzh.zza(this, parcel, i);
    }
}
