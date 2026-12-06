package com.google.android.gms.wearable.internal;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes.dex */
public class zzch extends com.google.android.gms.common.internal.safeparcel.zza {
    public static final Parcelable.Creator<zzch> CREATOR = new zzci();
    public final zzao eg;
    public final int statusCode;

    public zzch(int i, zzao zzaoVar) {
        this.statusCode = i;
        this.eg = zzaoVar;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        zzci.zza(this, parcel, i);
    }
}
