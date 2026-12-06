package com.google.android.gms.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.zzb;
import com.google.android.gms.internal.zzadc;

/* loaded from: classes.dex */
public class zzadd implements Parcelable.Creator<zzadc> {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static void zza(zzadc zzadcVar, Parcel parcel, int i) {
        int zzdB = com.google.android.gms.common.internal.safeparcel.zzc.zzdB(parcel);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 2, (Parcelable) zzadcVar.zzaWF, i, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zzK(parcel, zzdB);
    }

    @Override // android.os.Parcelable.Creator
    /* renamed from: zzdW */
    public zzadc createFromParcel(Parcel parcel) {
        int zzdA = com.google.android.gms.common.internal.safeparcel.zzb.zzdA(parcel);
        zzadc.zza zzaVar = null;
        while (parcel.dataPosition() < zzdA) {
            int zzdz = com.google.android.gms.common.internal.safeparcel.zzb.zzdz(parcel);
            if (com.google.android.gms.common.internal.safeparcel.zzb.zzgg(zzdz) != 2) {
                com.google.android.gms.common.internal.safeparcel.zzb.zzb(parcel, zzdz);
            } else {
                zzaVar = (zzadc.zza) com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, zzdz, zzadc.zza.CREATOR);
            }
        }
        if (parcel.dataPosition() == zzdA) {
            return new zzadc(zzaVar);
        }
        StringBuilder sb = new StringBuilder(37);
        sb.append("Overread allowed size end=");
        sb.append(zzdA);
        throw new zzb.zza(sb.toString(), parcel);
    }

    @Override // android.os.Parcelable.Creator
    /* renamed from: zzgO */
    public zzadc[] newArray(int i) {
        return new zzadc[i];
    }
}
