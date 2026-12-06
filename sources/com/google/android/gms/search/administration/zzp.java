package com.google.android.gms.search.administration;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.zzb;
import com.google.android.gms.search.administration.zzo;

/* loaded from: classes.dex */
public class zzp implements Parcelable.Creator<zzo.zza> {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static void zza(zzo.zza zzaVar, Parcel parcel, int i) {
        int zzdB = com.google.android.gms.common.internal.safeparcel.zzc.zzdB(parcel);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 1, zzaVar.packageName, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 2, zzaVar.zzcpz);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 3, zzaVar.blocked);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 4, zzaVar.zzcpA);
        com.google.android.gms.common.internal.safeparcel.zzc.zzK(parcel, zzdB);
    }

    @Override // android.os.Parcelable.Creator
    /* renamed from: zzpB */
    public zzo.zza createFromParcel(Parcel parcel) {
        int zzdA = com.google.android.gms.common.internal.safeparcel.zzb.zzdA(parcel);
        long j = 0;
        long j2 = 0;
        String str = null;
        boolean z = false;
        while (parcel.dataPosition() < zzdA) {
            int zzdz = com.google.android.gms.common.internal.safeparcel.zzb.zzdz(parcel);
            int zzgg = com.google.android.gms.common.internal.safeparcel.zzb.zzgg(zzdz);
            if (zzgg == 1) {
                str = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, zzdz);
            } else if (zzgg == 2) {
                j = com.google.android.gms.common.internal.safeparcel.zzb.zzi(parcel, zzdz);
            } else if (zzgg == 3) {
                z = com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, zzdz);
            } else if (zzgg != 4) {
                com.google.android.gms.common.internal.safeparcel.zzb.zzb(parcel, zzdz);
            } else {
                j2 = com.google.android.gms.common.internal.safeparcel.zzb.zzi(parcel, zzdz);
            }
        }
        if (parcel.dataPosition() == zzdA) {
            return new zzo.zza(str, j, z, j2);
        }
        StringBuilder sb = new StringBuilder(37);
        sb.append("Overread allowed size end=");
        sb.append(zzdA);
        throw new zzb.zza(sb.toString(), parcel);
    }

    @Override // android.os.Parcelable.Creator
    /* renamed from: zzuI */
    public zzo.zza[] newArray(int i) {
        return new zzo.zza[i];
    }
}
