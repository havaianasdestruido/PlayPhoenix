package com.google.android.gms.plus.service.v2whitelisted.models;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.zzb;
import com.google.android.gms.plus.service.v2whitelisted.models.Person;
import java.util.HashSet;
import java.util.Set;

/* loaded from: classes.dex */
public class zzan implements Parcelable.Creator<Person.zzu> {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static void zza(Person.zzu zzuVar, Parcel parcel, int i) {
        int zzdB = com.google.android.gms.common.internal.safeparcel.zzc.zzdB(parcel);
        Set<Integer> set = zzuVar.zzbZI;
        if (set.contains(1)) {
            com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 1, zzuVar.mVersionCode);
        }
        if (set.contains(2)) {
            com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 2, zzuVar.zzaiV, true);
        }
        if (set.contains(3)) {
            com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 3, zzuVar.zzalB, true);
        }
        if (set.contains(4)) {
            com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 4, zzuVar.zzcaM, true);
        }
        if (set.contains(5)) {
            com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 5, zzuVar.zzalA, true);
        }
        if (set.contains(6)) {
            com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 6, zzuVar.zzcaN, true);
        }
        if (set.contains(7)) {
            com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 7, zzuVar.zzcaO, true);
        }
        if (set.contains(8)) {
            com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 8, (Parcelable) zzuVar.zzcjp, i, true);
        }
        if (set.contains(9)) {
            com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 9, zzuVar.zzcaP, true);
        }
        if (set.contains(10)) {
            com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 10, zzuVar.zzcaQ, true);
        }
        if (set.contains(11)) {
            com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 11, zzuVar.zzcaR, true);
        }
        if (set.contains(12)) {
            com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 12, zzuVar.zzcaS, true);
        }
        if (set.contains(13)) {
            com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 13, zzuVar.zzcaT, true);
        }
        if (set.contains(14)) {
            com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 14, zzuVar.zzcjM, true);
        }
        com.google.android.gms.common.internal.safeparcel.zzc.zzK(parcel, zzdB);
    }

    @Override // android.os.Parcelable.Creator
    /* renamed from: zzoy */
    public Person.zzu createFromParcel(Parcel parcel) {
        int i;
        int zzdA = com.google.android.gms.common.internal.safeparcel.zzb.zzdA(parcel);
        HashSet hashSet = new HashSet();
        int i2 = 0;
        String str = null;
        String str2 = null;
        String str3 = null;
        String str4 = null;
        String str5 = null;
        String str6 = null;
        zzj zzjVar = null;
        String str7 = null;
        String str8 = null;
        String str9 = null;
        String str10 = null;
        String str11 = null;
        String str12 = null;
        while (parcel.dataPosition() < zzdA) {
            int zzdz = com.google.android.gms.common.internal.safeparcel.zzb.zzdz(parcel);
            switch (com.google.android.gms.common.internal.safeparcel.zzb.zzgg(zzdz)) {
                case 1:
                    i2 = com.google.android.gms.common.internal.safeparcel.zzb.zzg(parcel, zzdz);
                    i = 1;
                    break;
                case 2:
                    str = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, zzdz);
                    i = 2;
                    break;
                case 3:
                    str2 = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, zzdz);
                    i = 3;
                    break;
                case 4:
                    str3 = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, zzdz);
                    i = 4;
                    break;
                case 5:
                    str4 = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, zzdz);
                    i = 5;
                    break;
                case 6:
                    str5 = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, zzdz);
                    i = 6;
                    break;
                case 7:
                    str6 = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, zzdz);
                    i = 7;
                    break;
                case 8:
                    zzjVar = (zzj) com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, zzdz, zzj.CREATOR);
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
                case 14:
                    str12 = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, zzdz);
                    i = 14;
                    break;
                default:
                    com.google.android.gms.common.internal.safeparcel.zzb.zzb(parcel, zzdz);
                    continue;
            }
            hashSet.add(Integer.valueOf(i));
        }
        if (parcel.dataPosition() == zzdA) {
            return new Person.zzu(hashSet, i2, str, str2, str3, str4, str5, str6, zzjVar, str7, str8, str9, str10, str11, str12);
        }
        StringBuilder sb = new StringBuilder(37);
        sb.append("Overread allowed size end=");
        sb.append(zzdA);
        throw new zzb.zza(sb.toString(), parcel);
    }

    @Override // android.os.Parcelable.Creator
    /* renamed from: zztD */
    public Person.zzu[] newArray(int i) {
        return new Person.zzu[i];
    }
}
