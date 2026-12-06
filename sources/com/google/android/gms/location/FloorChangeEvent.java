package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.zzac;

/* loaded from: classes.dex */
public class FloorChangeEvent extends com.google.android.gms.common.internal.safeparcel.zza {
    public static final Parcelable.Creator<FloorChangeEvent> CREATOR = new zzi();
    private final long zzaeN;
    private final int zzahZ;
    private final int zzbDg;
    private final long zzbDh;
    private final long zzbDi;
    private final float zzbDj;
    private final long zzbjk;

    public FloorChangeEvent(int i, int i2, long j, long j2, long j3, long j4, float f) {
        zzac.zzb(i2 >= 0, "confidence must be equal to or greater than 0");
        zzac.zzb(i2 <= 100, "confidence must be equal to or less than 100");
        zzac.zzb(0 < j, "startTimeMillis must be greater than 0");
        zzac.zzb(j <= j2, "endTimeMillis must be equal to or greater than startTimeMillis");
        zzac.zzb(0 <= j3, "startElapsedRealtimeMillis must be equal to or greater than 0");
        zzac.zzb(j3 <= j4, "endElapsedRealtimeMillis must be equal to or greater than startElapsedRealtimeMillis");
        zzac.zzb(j3 < j, "startTimeMillis must be greater than startElapsedRealtimeMillis");
        zzac.zzb(j4 < j2, "endTimeMillis must be greater than endElapsedRealtimeMillis");
        this.zzahZ = i;
        this.zzbDg = i2;
        this.zzaeN = j;
        this.zzbjk = j2;
        this.zzbDh = j3;
        this.zzbDi = j4;
        this.zzbDj = f;
    }

    public int getConfidence() {
        return this.zzbDg;
    }

    public float getElevationChange() {
        return this.zzbDj;
    }

    public long getEndElapsedRealtimeMillis() {
        return this.zzbDi;
    }

    public long getEndTimeMillis() {
        return this.zzbjk;
    }

    public long getStartElapsedRealtimeMillis() {
        return this.zzbDh;
    }

    public long getStartTimeMillis() {
        return this.zzaeN;
    }

    public int getType() {
        return this.zzahZ;
    }

    public String toString() {
        return String.format("FloorChangeEvent [type=%d, confidence=%d, elevationChange=%f, startTimeMillis=%d, endTimeMillis=%d, startElapsedRealtimeMillis=%d, endElapsedRealtimeMillis=%d]", Integer.valueOf(this.zzahZ), Integer.valueOf(this.zzbDg), Float.valueOf(this.zzbDj), Long.valueOf(this.zzaeN), Long.valueOf(this.zzbjk), Long.valueOf(this.zzbDh), Long.valueOf(this.zzbDi));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        zzi.zza(this, parcel, i);
    }
}
