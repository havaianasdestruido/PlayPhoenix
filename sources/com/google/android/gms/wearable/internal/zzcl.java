package com.google.android.gms.wearable.internal;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes.dex */
public class zzcl extends com.google.android.gms.common.internal.safeparcel.zza {
    public static final Parcelable.Creator<zzcl> CREATOR = new zzcm();
    public final int statusCode;

    public zzcl(int i) {
        this.statusCode = i;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        zzcm.zza(this, parcel, i);
    }
}
