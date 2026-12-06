package com.google.android.gms.internal;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes.dex */
public class zzus extends com.google.android.gms.common.internal.safeparcel.zza {
    public static final Parcelable.Creator<zzus> CREATOR = new zzut();
    private final int[] zzaqy;

    public zzus(int[] iArr) {
        this.zzaqy = iArr;
    }

    public int[] getTimeIntervals() {
        return this.zzaqy;
    }

    public String toString() {
        String str;
        StringBuilder sb = new StringBuilder();
        sb.append("TimeIntervals=");
        if (this.zzaqy == null) {
            str = "unknown";
        } else {
            sb.append("[");
            int[] iArr = this.zzaqy;
            int length = iArr.length;
            int i = 0;
            boolean z = true;
            while (i < length) {
                int i2 = iArr[i];
                if (!z) {
                    sb.append(", ");
                }
                sb.append(i2);
                i++;
                z = false;
            }
            str = "]";
        }
        sb.append(str);
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        zzut.zza(this, parcel, i);
    }
}
