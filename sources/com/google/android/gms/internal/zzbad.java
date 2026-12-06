package com.google.android.gms.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.zzb;
import com.google.android.gms.internal.zzbai;
import java.util.HashSet;
import java.util.Set;

/* loaded from: classes.dex */
public class zzbad implements Parcelable.Creator<zzbai.zzo> {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static void zza(zzbai.zzo zzoVar, Parcel parcel, int i) {
        int zzdB = com.google.android.gms.common.internal.safeparcel.zzc.zzdB(parcel);
        Set<Integer> set = zzoVar.zzbZI;
        if (set.contains(1)) {
            com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 1, zzoVar.mVersionCode);
        }
        if (set.contains(2)) {
            com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 2, (Parcelable) zzoVar.zzcan, i, true);
        }
        if (set.contains(3)) {
            com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 3, zzoVar.zzaiV, true);
        }
        if (set.contains(4)) {
            com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 4, zzoVar.zzalB, true);
        }
        if (set.contains(5)) {
            com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 5, zzoVar.zzcaM, true);
        }
        if (set.contains(6)) {
            com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 6, zzoVar.zzalA, true);
        }
        if (set.contains(7)) {
            com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 7, zzoVar.zzcaN, true);
        }
        if (set.contains(8)) {
            com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 8, zzoVar.zzcaO, true);
        }
        if (set.contains(9)) {
            com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 9, zzoVar.zzcaP, true);
        }
        if (set.contains(10)) {
            com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 10, zzoVar.zzcaQ, true);
        }
        if (set.contains(11)) {
            com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 11, zzoVar.zzcaR, true);
        }
        if (set.contains(12)) {
            com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 12, zzoVar.zzcaS, true);
        }
        if (set.contains(13)) {
            com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 13, zzoVar.zzcaT, true);
        }
        com.google.android.gms.common.internal.safeparcel.zzc.zzK(parcel, zzdB);
    }

    @Override // android.os.Parcelable.Creator
    /* renamed from: zzmK */
    public zzbai.zzo createFromParcel(Parcel parcel) {
        int i;
        int zzdA = com.google.android.gms.common.internal.safeparcel.zzb.zzdA(parcel);
        HashSet hashSet = new HashSet();
        int i2 = 0;
        zzbai.zzn zznVar = null;
        String str = null;
        String str2 = null;
        String str3 = null;
        String str4 = null;
        String str5 = null;
        String str6 = null;
        String str7 = null;
        String str8 = null;
        String str9 = null;
        String str10 = null;
        String str11 = null;
        while (parcel.dataPosition() < zzdA) {
            int zzdz = com.google.android.gms.common.internal.safeparcel.zzb.zzdz(parcel);
            switch (com.google.android.gms.common.internal.safeparcel.zzb.zzgg(zzdz)) {
                case 1:
                    i2 = com.google.android.gms.common.internal.safeparcel.zzb.zzg(parcel, zzdz);
                    i = 1;
                    break;
                case 2:
                    zznVar = (zzbai.zzn) com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, zzdz, zzbai.zzn.CREATOR);
                    i = 2;
                    break;
                case 3:
                    str = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, zzdz);
                    i = 3;
                    break;
                case 4:
                    str2 = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, zzdz);
                    i = 4;
                    break;
                case 5:
                    str3 = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, zzdz);
                    i = 5;
                    break;
                case 6:
                    str4 = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, zzdz);
                    i = 6;
                    break;
                case 7:
                    str5 = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, zzdz);
                    i = 7;
                    break;
                case 8:
                    str6 = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, zzdz);
                    i = 8;
                    break;
                case 9:
                    str7 = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, zzdz);
                    i = 9;
                    break;
                case 10:
                    str8 = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, zzdz);
                    i = 10;
                    break;
                case 11:
                    str9 = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, zzdz);
                    i = 11;
                    break;
                case 12:
                    str10 = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, zzdz);
                    i = 12;
                    break;
                case 13:
                    str11 = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, zzdz);
                    i = 13;
                    break;
                default:
                    com.google.android.gms.common.internal.safeparcel.zzb.zzb(parcel, zzdz);
                    continue;
            }
            hashSet.add(Integer.valueOf(i));
        }
        if (parcel.dataPosition() == zzdA) {
            return new zzbai.zzo(hashSet, i2, zznVar, str, str2, str3, str4, str5, str6, str7, str8, str9, str10, str11);
        }
        StringBuilder sb = new StringBuilder(37);
        sb.append("Overread allowed size end=");
        sb.append(zzdA);
        throw new zzb.zza(sb.toString(), parcel);
    }

    @Override // android.os.Parcelable.Creator
    /* renamed from: zzrA */
    public zzbai.zzo[] newArray(int i) {
        return new zzbai.zzo[i];
    }
}
