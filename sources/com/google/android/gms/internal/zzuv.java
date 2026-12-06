package com.google.android.gms.internal;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes.dex */
public class zzuv extends com.google.android.gms.common.internal.safeparcel.zza {
    public static final Parcelable.Creator<zzuv> CREATOR = new zzuw();
    private final float zzaqA;
    private final float zzaqB;
    private final int zzaqC;
    private final int[] zzaqD;
    private final float zzaqz;

    public zzuv(float f, float f2, float f3, int i, int[] iArr) {
        this.zzaqz = f;
        this.zzaqA = f2;
        this.zzaqB = f3;
        this.zzaqC = i;
        this.zzaqD = iArr;
    }

    static float zza(int i, float f) {
        if (i != 1) {
            if (i == 2) {
                return zzc(f);
            }
            zzcf.zza("WeatherImpl", "Invalid temperature unit %s", Integer.valueOf(i));
            throw new IllegalArgumentException("Invalid temperature unit");
        }
        return f;
    }

    private static float zzc(float f) {
        return ((f - 32.0f) * 5.0f) / 9.0f;
    }

    public int[] getConditions() {
        return this.zzaqD;
    }

    public float getDewPoint(int i) {
        return zza(i, this.zzaqB);
    }

    public float getFeelsLikeTemperature(int i) {
        return zza(i, this.zzaqA);
    }

    public int getHumidity() {
        return this.zzaqC;
    }

    public float getTemperature(int i) {
        return zza(i, this.zzaqz);
    }

    public String toString() {
        String str;
        StringBuilder sb = new StringBuilder();
        sb.append("Temp=");
        sb.append(getTemperature(1));
        sb.append("F/");
        sb.append(getTemperature(2));
        sb.append("C, Feels=");
        sb.append(getFeelsLikeTemperature(1));
        sb.append("F/");
        sb.append(getFeelsLikeTemperature(2));
        sb.append("C, Dew=");
        sb.append(getDewPoint(1));
        sb.append("F/");
        sb.append(getDewPoint(2));
        sb.append("C, Humidity=");
        sb.append(getHumidity());
        sb.append(", Condition=");
        if (getConditions() == null) {
            str = "unknown";
        } else {
            sb.append("[");
            int[] conditions = getConditions();
            int length = conditions.length;
            int i = 0;
            boolean z = true;
            while (i < length) {
                int i2 = conditions[i];
                if (!z) {
                    sb.append(",");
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
        zzuw.zza(this, parcel, i);
    }

    public float zzrF() {
        return this.zzaqB;
    }

    public float zzrG() {
        return this.zzaqA;
    }

    public float zzrH() {
        return this.zzaqz;
    }
}
