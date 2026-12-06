package com.google.android.gms.plus.service.v2whitelisted.models;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.zzb;
import com.google.android.gms.plus.service.v2whitelisted.models.zzc;
import java.util.HashSet;
import java.util.Set;

/* loaded from: classes.dex */
public class zzg implements Parcelable.Creator<zzc.zza.C0152zza.C0153zza> {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static void zza(zzc.zza.C0152zza.C0153zza c0153zza, Parcel parcel, int i) {
        int zzdB = com.google.android.gms.common.internal.safeparcel.zzc.zzdB(parcel);
        Set<Integer> set = c0153zza.zzbZI;
        if (set.contains(1)) {
            com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 1, c0153zza.mVersionCode);
        }
        if (set.contains(2)) {
            com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 2, (Parcelable) c0153zza.zzciX, i, true);
        }
        com.google.android.gms.common.internal.safeparcel.zzc.zzK(parcel, zzdB);
    }

    @Override // android.os.Parcelable.Creator
    /* renamed from: zznS */
    public zzc.zza.C0152zza.C0153zza createFromParcel(Parcel parcel) {
        int zzdA = com.google.android.gms.common.internal.safeparcel.zzb.zzdA(parcel);
        HashSet hashSet = new HashSet();
        int i = 0;
        zzc.zza.C0152zza.C0153zza.C0154zza c0154zza = null;
        while (parcel.dataPosition() < zzdA) {
            int zzdz = com.google.android.gms.common.internal.safeparcel.zzb.zzdz(parcel);
            int zzgg = com.google.android.gms.common.internal.safeparcel.zzb.zzgg(zzdz);
            int i2 = 1;
            if (zzgg != 1) {
                i2 = 2;
                if (zzgg != 2) {
                    com.google.android.gms.common.internal.safeparcel.zzb.zzb(parcel, zzdz);
                } else {
                    c0154zza = (zzc.zza.C0152zza.C0153zza.C0154zza) com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, zzdz, zzc.zza.C0152zza.C0153zza.C0154zza.CREATOR);
                }
            } else {
                i = com.google.android.gms.common.internal.safeparcel.zzb.zzg(parcel, zzdz);
            }
            hashSet.add(Integer.valueOf(i2));
        }
        if (parcel.dataPosition() == zzdA) {
            return new zzc.zza.C0152zza.C0153zza(hashSet, i, c0154zza);
        }
        StringBuilder sb = new StringBuilder(37);
        sb.append("Overread allowed size end=");
        sb.append(zzdA);
        throw new zzb.zza(sb.toString(), parcel);
    }

    @Override // android.os.Parcelable.Creator
    /* renamed from: zzsX */
    public zzc.zza.C0152zza.C0153zza[] newArray(int i) {
        return new zzc.zza.C0152zza.C0153zza[i];
    }
}
