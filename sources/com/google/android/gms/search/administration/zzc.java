package com.google.android.gms.search.administration;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;

/* loaded from: classes.dex */
public class zzc implements Parcelable.Creator<zzb> {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static void zza(zzb zzbVar, Parcel parcel, int i) {
        int zzdB = com.google.android.gms.common.internal.safeparcel.zzc.zzdB(parcel);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 1, (Parcelable) zzbVar.status, i, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 2, zzbVar.zzbMv, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zzK(parcel, zzdB);
    }

    @Override // android.os.Parcelable.Creator
    /* renamed from: zzpt */
    public zzb createFromParcel(Parcel parcel) {
        int zzdA = com.google.android.gms.common.internal.safeparcel.com.google.android.gms.common.internal.safeparcel.zzb.zzdA(parcel);
        Status status = null;
        Bundle bundle = null;
        while (parcel.dataPosition() < zzdA) {
            int zzdz = com.google.android.gms.common.internal.safeparcel.com.google.android.gms.common.internal.safeparcel.zzb.zzdz(parcel);
            int zzgg = com.google.android.gms.common.internal.safeparcel.com.google.android.gms.common.internal.safeparcel.zzb.zzgg(zzdz);
            if (zzgg == 1) {
                status = (Status) com.google.android.gms.common.internal.safeparcel.com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, zzdz, Status.CREATOR);
            } else if (zzgg != 2) {
                com.google.android.gms.common.internal.safeparcel.com.google.android.gms.common.internal.safeparcel.zzb.zzb(parcel, zzdz);
            } else {
                bundle = com.google.android.gms.common.internal.safeparcel.com.google.android.gms.common.internal.safeparcel.zzb.zzs(parcel, zzdz);
            }
        }
        if (parcel.dataPosition() == zzdA) {
            return new zzb(status, bundle);
        }
        StringBuilder sb = new StringBuilder(37);
        sb.append("Overread allowed size end=");
        sb.append(zzdA);
        throw new com.google.android.gms.common.internal.safeparcel.zzb.zza(sb.toString(), parcel);
    }

    @Override // android.os.Parcelable.Creator
    /* renamed from: zzuA */
    public zzb[] newArray(int i) {
        return new zzb[i];
    }
}
