package com.google.android.gms.internal;

import android.os.Parcel;
import android.os.Parcelable;

@zzlz
/* loaded from: classes.dex */
public class zzmt extends com.google.android.gms.common.internal.safeparcel.zza {
    public static final Parcelable.Creator<zzmt> CREATOR = new zzmu();
    String zzFK;

    public zzmt(String str) {
        this.zzFK = str;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        zzmu.zza(this, parcel, i);
    }

    public String zzjz() {
        return this.zzFK;
    }
}
