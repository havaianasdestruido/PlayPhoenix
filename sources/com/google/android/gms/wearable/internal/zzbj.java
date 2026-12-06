package com.google.android.gms.wearable.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.wearable.ConnectionConfiguration;

/* loaded from: classes.dex */
public class zzbj extends com.google.android.gms.common.internal.safeparcel.zza {
    public static final Parcelable.Creator<zzbj> CREATOR = new zzbk();
    public final ConnectionConfiguration[] ee;
    public final int statusCode;

    public zzbj(int i, ConnectionConfiguration[] connectionConfigurationArr) {
        this.statusCode = i;
        this.ee = connectionConfigurationArr;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        zzbk.zza(this, parcel, i);
    }
}
