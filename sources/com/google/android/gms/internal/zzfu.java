package com.google.android.gms.internal;

import android.os.Parcel;

@zzlz
/* loaded from: classes.dex */
public class zzfu extends zzej {
    public zzfu(zzej zzejVar) {
        super(zzejVar.zzzR, zzejVar.height, zzejVar.heightPixels, zzejVar.zzzS, zzejVar.width, zzejVar.widthPixels, zzejVar.zzzT, zzejVar.zzzU, zzejVar.zzzV, zzejVar.zzzW);
    }

    @Override // com.google.android.gms.internal.zzej, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        int zzdB = com.google.android.gms.common.internal.safeparcel.zzc.zzdB(parcel);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 2, this.zzzR, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 3, this.height);
        com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 6, this.width);
        com.google.android.gms.common.internal.safeparcel.zzc.zzK(parcel, zzdB);
    }
}
