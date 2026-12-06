package com.google.android.gms.internal;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.zzb;

/* loaded from: classes.dex */
public class zzazi implements Parcelable.Creator<zzazh> {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static void zza(zzazh zzazhVar, Parcel parcel, int i) {
        int zzdB = com.google.android.gms.common.internal.safeparcel.zzc.zzdB(parcel);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 1, zzazhVar.zzbZF);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 2, zzazhVar.zzbXL);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 3, zzazhVar.zzajo, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 4, zzazhVar.zzbZG);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 5, zzazhVar.zzbXH, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 1000, zzazhVar.getVersionCode());
        com.google.android.gms.common.internal.safeparcel.zzc.zzK(parcel, zzdB);
    }

    @Override // android.os.Parcelable.Creator
    /* renamed from: zzmt */
    public zzazh createFromParcel(Parcel parcel) {
        int zzdA = com.google.android.gms.common.internal.safeparcel.zzb.zzdA(parcel);
        String str = null;
        Bundle bundle = null;
        int i = 0;
        boolean z = false;
        boolean z2 = false;
        boolean z3 = false;
        while (parcel.dataPosition() < zzdA) {
            int zzdz = com.google.android.gms.common.internal.safeparcel.zzb.zzdz(parcel);
            int zzgg = com.google.android.gms.common.internal.safeparcel.zzb.zzgg(zzdz);
            if (zzgg == 1) {
                z = com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, zzdz);
            } else if (zzgg == 2) {
                z2 = com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, zzdz);
            } else if (zzgg == 3) {
                str = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, zzdz);
            } else if (zzgg == 4) {
                z3 = com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, zzdz);
            } else if (zzgg == 5) {
                bundle = com.google.android.gms.common.internal.safeparcel.zzb.zzs(parcel, zzdz);
            } else if (zzgg != 1000) {
                com.google.android.gms.common.internal.safeparcel.zzb.zzb(parcel, zzdz);
            } else {
                i = com.google.android.gms.common.internal.safeparcel.zzb.zzg(parcel, zzdz);
            }
        }
        if (parcel.dataPosition() == zzdA) {
            return new zzazh(i, z, z2, z3, str, bundle);
        }
        StringBuilder sb = new StringBuilder(37);
        sb.append("Overread allowed size end=");
        sb.append(zzdA);
        throw new zzb.zza(sb.toString(), parcel);
    }

    @Override // android.os.Parcelable.Creator
    /* renamed from: zzri */
    public zzazh[] newArray(int i) {
        return new zzazh[i];
    }
}
