package com.google.android.gms.internal;

import android.os.Parcel;
import android.os.Parcelable;

@zzlz
/* loaded from: classes.dex */
public class zzff extends com.google.android.gms.common.internal.safeparcel.zza {
    public static final Parcelable.Creator<zzff> CREATOR = new zzfg();
    public final int zzAs;

    public zzff(int i) {
        this.zzAs = i;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        zzfg.zza(this, parcel, i);
    }
}
