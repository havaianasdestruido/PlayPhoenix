package com.google.android.gms.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.zzb;
import java.util.HashSet;
import java.util.Set;

/* loaded from: classes.dex */
public class zzazx implements Parcelable.Creator<zzazw> {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static void zza(zzazw zzazwVar, Parcel parcel, int i) {
        int zzdB = com.google.android.gms.common.internal.safeparcel.zzc.zzdB(parcel);
        Set<Integer> set = zzazwVar.zzbZI;
        if (set.contains(1)) {
            com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 1, zzazwVar.mVersionCode);
        }
        if (set.contains(2)) {
            com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 2, zzazwVar.zzahZ);
        }
        if (set.contains(3)) {
            com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 3, zzazwVar.zzbZK, true);
        }
        if (set.contains(4)) {
            com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 4, zzazwVar.zzbvA, true);
        }
        com.google.android.gms.common.internal.safeparcel.zzc.zzK(parcel, zzdB);
    }

    @Override // android.os.Parcelable.Creator
    /* renamed from: zzmE */
    public zzazw createFromParcel(Parcel parcel) {
        int zzdA = com.google.android.gms.common.internal.safeparcel.zzb.zzdA(parcel);
        HashSet hashSet = new HashSet();
        int i = 0;
        String str = null;
        byte[] bArr = null;
        int i2 = 0;
        while (parcel.dataPosition() < zzdA) {
            int zzdz = com.google.android.gms.common.internal.safeparcel.zzb.zzdz(parcel);
            int zzgg = com.google.android.gms.common.internal.safeparcel.zzb.zzgg(zzdz);
            int i3 = 1;
            if (zzgg != 1) {
                i3 = 2;
                if (zzgg != 2) {
                    i3 = 3;
                    if (zzgg != 3) {
                        i3 = 4;
                        if (zzgg != 4) {
                            com.google.android.gms.common.internal.safeparcel.zzb.zzb(parcel, zzdz);
                        } else {
                            bArr = com.google.android.gms.common.internal.safeparcel.zzb.zzt(parcel, zzdz);
                        }
                    } else {
                        str = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, zzdz);
                    }
                } else {
                    i2 = com.google.android.gms.common.internal.safeparcel.zzb.zzg(parcel, zzdz);
                }
            } else {
                i = com.google.android.gms.common.internal.safeparcel.zzb.zzg(parcel, zzdz);
            }
            hashSet.add(Integer.valueOf(i3));
        }
        if (parcel.dataPosition() == zzdA) {
            return new zzazw(hashSet, i, i2, str, bArr);
        }
        StringBuilder sb = new StringBuilder(37);
        sb.append("Overread allowed size end=");
        sb.append(zzdA);
        throw new zzb.zza(sb.toString(), parcel);
    }

    @Override // android.os.Parcelable.Creator
    /* renamed from: zzru */
    public zzazw[] newArray(int i) {
        return new zzazw[i];
    }
}
