package com.google.android.gms.wearable.internal;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes.dex */
public class zzcn extends com.google.android.gms.common.internal.safeparcel.zza {
    public static final Parcelable.Creator<zzcn> CREATOR = new zzco();
    public final int statusCode;
    public final int zzbAQ;

    public zzcn(int i, int i2) {
        this.statusCode = i;
        this.zzbAQ = i2;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        zzco.zza(this, parcel, i);
    }
}
