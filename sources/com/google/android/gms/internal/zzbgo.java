package com.google.android.gms.internal;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes.dex */
public class zzbgo extends com.google.android.gms.common.internal.safeparcel.zza {
    public static final Parcelable.Creator<zzbgo> CREATOR = new zzbgp();
    final int mVersionCode;
    final com.google.android.gms.common.internal.zzad zzcqJ;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzbgo(int i, com.google.android.gms.common.internal.zzad zzadVar) {
        this.mVersionCode = i;
        this.zzcqJ = zzadVar;
    }

    public zzbgo(com.google.android.gms.common.internal.zzad zzadVar) {
        this(1, zzadVar);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        zzbgp.zza(this, parcel, i);
    }

    public com.google.android.gms.common.internal.zzad zzWi() {
        return this.zzcqJ;
    }
}
