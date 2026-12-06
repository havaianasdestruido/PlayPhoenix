package com.google.android.gms.location.places.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.zzb;
import com.google.android.gms.common.internal.safeparcel.zzc;
import com.google.android.gms.location.places.internal.zzz;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class zze implements Parcelable.Creator<zzz.zzb> {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static void zza(zzz.zzb zzbVar, Parcel parcel, int i) {
        int zzdB = zzc.zzdB(parcel);
        zzc.zzc(parcel, 1, zzbVar.zzbGS);
        zzc.zzc(parcel, 2, zzbVar.zzbGT);
        zzc.zzc(parcel, 3, zzbVar.zzbGU);
        zzc.zzc(parcel, 4, zzbVar.zzbGV);
        zzc.zzc(parcel, 5, zzbVar.zzbGW);
        zzc.zzc(parcel, 6, zzbVar.zzbGX);
        zzc.zzc(parcel, 7, zzbVar.zzbGY, false);
        zzc.zzc(parcel, 1000, zzbVar.mVersionCode);
        zzc.zzK(parcel, zzdB);
    }

    @Override // android.os.Parcelable.Creator
    /* renamed from: zzkq */
    public zzz.zzb createFromParcel(Parcel parcel) {
        int zzdA = com.google.android.gms.common.internal.safeparcel.zzb.zzdA(parcel);
        ArrayList arrayList = null;
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        int i6 = 0;
        int i7 = 0;
        while (parcel.dataPosition() < zzdA) {
            int zzdz = com.google.android.gms.common.internal.safeparcel.zzb.zzdz(parcel);
            int zzgg = com.google.android.gms.common.internal.safeparcel.zzb.zzgg(zzdz);
            if (zzgg != 1000) {
                switch (zzgg) {
                    case 1:
                        i2 = com.google.android.gms.common.internal.safeparcel.zzb.zzg(parcel, zzdz);
                        continue;
                    case 2:
                        i3 = com.google.android.gms.common.internal.safeparcel.zzb.zzg(parcel, zzdz);
                        continue;
                    case 3:
                        i4 = com.google.android.gms.common.internal.safeparcel.zzb.zzg(parcel, zzdz);
                        continue;
                    case 4:
                        i5 = com.google.android.gms.common.internal.safeparcel.zzb.zzg(parcel, zzdz);
                        continue;
                    case 5:
                        i6 = com.google.android.gms.common.internal.safeparcel.zzb.zzg(parcel, zzdz);
                        continue;
                    case 6:
                        i7 = com.google.android.gms.common.internal.safeparcel.zzb.zzg(parcel, zzdz);
                        continue;
                    case 7:
                        arrayList = com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, zzdz, zzz.zza.CREATOR);
                        continue;
                    default:
                        com.google.android.gms.common.internal.safeparcel.zzb.zzb(parcel, zzdz);
                        continue;
                }
            } else {
                i = com.google.android.gms.common.internal.safeparcel.zzb.zzg(parcel, zzdz);
            }
        }
        if (parcel.dataPosition() == zzdA) {
            return new zzz.zzb(i, i2, i3, i4, i5, i6, i7, arrayList);
        }
        StringBuilder sb = new StringBuilder(37);
        sb.append("Overread allowed size end=");
        sb.append(zzdA);
        throw new zzb.zza(sb.toString(), parcel);
    }

    @Override // android.os.Parcelable.Creator
    /* renamed from: zzoG */
    public zzz.zzb[] newArray(int i) {
        return new zzz.zzb[i];
    }
}
