package com.google.android.gms.wearable.internal;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes.dex */
public class zzce extends com.google.android.gms.common.internal.safeparcel.zza {
    public static final Parcelable.Creator<zzce> CREATOR = new zzcf();
    public final zzu du;
    public final int statusCode;

    public zzce(int i, zzu zzuVar) {
        this.statusCode = i;
        this.du = zzuVar;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        zzcf.zza(this, parcel, i);
    }
}
