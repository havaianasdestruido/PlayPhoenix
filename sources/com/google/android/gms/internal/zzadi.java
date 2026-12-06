package com.google.android.gms.internal;

import android.os.Parcel;
import android.os.Parcelable;

@Deprecated
/* loaded from: classes.dex */
public class zzadi extends com.google.android.gms.common.internal.safeparcel.zza {
    public static final Parcelable.Creator<zzadi> CREATOR = new zzadj();
    public final String zzaA;
    public final boolean zzaWM;

    public zzadi(boolean z, String str) {
        this.zzaWM = z;
        this.zzaA = com.google.android.gms.common.internal.zzac.zzdc(str);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        zzadj.zza(this, parcel, i);
    }
}
