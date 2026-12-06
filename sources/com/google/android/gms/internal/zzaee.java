package com.google.android.gms.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.zzb;
import com.google.android.gms.internal.zzaed;

/* loaded from: classes.dex */
public class zzaee implements Parcelable.Creator<zzaed.zza> {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static void zza(zzaed.zza zzaVar, Parcel parcel, int i) {
        int zzdB = com.google.android.gms.common.internal.safeparcel.zzc.zzdB(parcel);
        com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 2, zzaVar.zzaXq);
        com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 3, zzaVar.name);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 4, (Parcelable) zzaVar.zzaXr, i, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 5, (Parcelable) zzaVar.zzaXs, i, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zzK(parcel, zzdB);
    }

    @Override // android.os.Parcelable.Creator
    /* renamed from: zzee */
    public zzaed.zza createFromParcel(Parcel parcel) {
        int zzdA = com.google.android.gms.common.internal.safeparcel.zzb.zzdA(parcel);
        int i = 0;
        zzaez zzaezVar = null;
        zzaer zzaerVar = null;
        int i2 = 0;
        while (parcel.dataPosition() < zzdA) {
            int zzdz = com.google.android.gms.common.internal.safeparcel.zzb.zzdz(parcel);
            int zzgg = com.google.android.gms.common.internal.safeparcel.zzb.zzgg(zzdz);
            if (zzgg == 2) {
                i = com.google.android.gms.common.internal.safeparcel.zzb.zzg(parcel, zzdz);
            } else if (zzgg == 3) {
                i2 = com.google.android.gms.common.internal.safeparcel.zzb.zzg(parcel, zzdz);
            } else if (zzgg == 4) {
                zzaezVar = (zzaez) com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, zzdz, zzaez.CREATOR);
            } else if (zzgg != 5) {
                com.google.android.gms.common.internal.safeparcel.zzb.zzb(parcel, zzdz);
            } else {
                zzaerVar = (zzaer) com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, zzdz, zzaer.CREATOR);
            }
        }
        if (parcel.dataPosition() == zzdA) {
            return new zzaed.zza(i, i2, zzaezVar, zzaerVar);
        }
        StringBuilder sb = new StringBuilder(37);
        sb.append("Overread allowed size end=");
        sb.append(zzdA);
        throw new zzb.zza(sb.toString(), parcel);
    }

    @Override // android.os.Parcelable.Creator
    /* renamed from: zzgY */
    public zzaed.zza[] newArray(int i) {
        return new zzaed.zza[i];
    }
}
