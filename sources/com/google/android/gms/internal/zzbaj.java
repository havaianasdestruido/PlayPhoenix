package com.google.android.gms.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.zzb;
import com.google.android.gms.internal.zzbai;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;

/* loaded from: classes.dex */
public class zzbaj implements Parcelable.Creator<zzbai> {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static void zza(zzbai zzbaiVar, Parcel parcel, int i) {
        int zzdB = com.google.android.gms.common.internal.safeparcel.zzc.zzdB(parcel);
        Set<Integer> set = zzbaiVar.zzbZI;
        if (set.contains(1)) {
            com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 1, zzbaiVar.mVersionCode);
        }
        if (set.contains(2)) {
            com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 2, zzbaiVar.zzbZL, true);
        }
        if (set.contains(3)) {
            com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 3, zzbaiVar.zzbXP, true);
        }
        if (set.contains(4)) {
            com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 4, zzbaiVar.zzbZM, true);
        }
        if (set.contains(5)) {
            com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 5, zzbaiVar.zzbZN, true);
        }
        if (set.contains(6)) {
            com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 6, zzbaiVar.zzbZO, true);
        }
        if (set.contains(7)) {
            com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 7, zzbaiVar.zzbZP, true);
        }
        if (set.contains(8)) {
            com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 8, zzbaiVar.zzbZQ, true);
        }
        if (set.contains(9)) {
            com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 9, zzbaiVar.zzbXQ, true);
        }
        if (set.contains(10)) {
            com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 10, zzbaiVar.zzbZR, true);
        }
        if (set.contains(11)) {
            com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 11, zzbaiVar.zztA, true);
        }
        if (set.contains(12)) {
            com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 12, zzbaiVar.zzbZS, true);
        }
        if (set.contains(13)) {
            com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 13, zzbaiVar.zzGK, true);
        }
        if (set.contains(14)) {
            com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 14, zzbaiVar.zzGf, true);
        }
        if (set.contains(15)) {
            com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 15, zzbaiVar.zzbZT, true);
        }
        if (set.contains(16)) {
            com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 16, zzbaiVar.zzacN, true);
        }
        if (set.contains(17)) {
            com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 17, (Parcelable) zzbaiVar.zzbZU, i, true);
        }
        if (set.contains(18)) {
            com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 18, zzbaiVar.zzbZV, true);
        }
        if (set.contains(19)) {
            com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 19, zzbaiVar.zzbZW, true);
        }
        if (set.contains(20)) {
            com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 20, (Parcelable) zzbaiVar.zzbZX, i, true);
        }
        if (set.contains(21)) {
            com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 21, zzbaiVar.zzbZY, true);
        }
        if (set.contains(22)) {
            com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 22, zzbaiVar.zzbZZ, true);
        }
        if (set.contains(23)) {
            com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 23, zzbaiVar.zzcaa, true);
        }
        if (set.contains(24)) {
            com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 24, zzbaiVar.zzcab, true);
        }
        if (set.contains(25)) {
            com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 25, zzbaiVar.zzcac, true);
        }
        if (set.contains(26)) {
            com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 26, zzbaiVar.zzcad, true);
        }
        if (set.contains(27)) {
            com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 27, zzbaiVar.zzcae, true);
        }
        if (set.contains(28)) {
            com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 28, zzbaiVar.zzcaf, true);
        }
        if (set.contains(29)) {
            com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 29, zzbaiVar.zzcag, true);
        }
        if (set.contains(30)) {
            com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 30, zzbaiVar.zzcah, true);
        }
        if (set.contains(31)) {
            com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 31, zzbaiVar.zzcai, true);
        }
        if (set.contains(32)) {
            com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 32, (Parcelable) zzbaiVar.zzcaj, i, true);
        }
        if (set.contains(33)) {
            com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 33, zzbaiVar.zzcak, true);
        }
        if (set.contains(34)) {
            com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 34, zzbaiVar.zzcal, true);
        }
        if (set.contains(35)) {
            com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 35, zzbaiVar.zzcam, true);
        }
        com.google.android.gms.common.internal.safeparcel.zzc.zzK(parcel, zzdB);
    }

    @Override // android.os.Parcelable.Creator
    /* renamed from: zzmP */
    public zzbai createFromParcel(Parcel parcel) {
        int i;
        ArrayList arrayList;
        int i2;
        int zzdA = com.google.android.gms.common.internal.safeparcel.zzb.zzdA(parcel);
        HashSet hashSet = new HashSet();
        int i3 = 0;
        ArrayList arrayList2 = null;
        ArrayList arrayList3 = null;
        String str = null;
        ArrayList arrayList4 = null;
        ArrayList arrayList5 = null;
        ArrayList arrayList6 = null;
        ArrayList arrayList7 = null;
        ArrayList arrayList8 = null;
        String str2 = null;
        ArrayList arrayList9 = null;
        ArrayList arrayList10 = null;
        String str3 = null;
        ArrayList arrayList11 = null;
        ArrayList arrayList12 = null;
        String str4 = null;
        zzbai.zzl zzlVar = null;
        ArrayList arrayList13 = null;
        ArrayList arrayList14 = null;
        zzbai.zzt zztVar = null;
        ArrayList arrayList15 = null;
        ArrayList arrayList16 = null;
        ArrayList arrayList17 = null;
        ArrayList arrayList18 = null;
        ArrayList arrayList19 = null;
        ArrayList arrayList20 = null;
        String str5 = null;
        ArrayList arrayList21 = null;
        ArrayList arrayList22 = null;
        ArrayList arrayList23 = null;
        ArrayList arrayList24 = null;
        zzbai.zzab zzabVar = null;
        ArrayList arrayList25 = null;
        ArrayList arrayList26 = null;
        ArrayList arrayList27 = null;
        while (parcel.dataPosition() < zzdA) {
            int zzdz = com.google.android.gms.common.internal.safeparcel.zzb.zzdz(parcel);
            switch (com.google.android.gms.common.internal.safeparcel.zzb.zzgg(zzdz)) {
                case 1:
                    i3 = com.google.android.gms.common.internal.safeparcel.zzb.zzg(parcel, zzdz);
                    i = 1;
                    hashSet.add(Integer.valueOf(i));
                    break;
                case 2:
                    arrayList2 = com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, zzdz, zzbai.zza.CREATOR);
                    i = 2;
                    hashSet.add(Integer.valueOf(i));
                    break;
                case 3:
                    arrayList3 = com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, zzdz, zzbai.zzb.CREATOR);
                    i = 3;
                    hashSet.add(Integer.valueOf(i));
                    break;
                case 4:
                    str = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, zzdz);
                    i = 4;
                    hashSet.add(Integer.valueOf(i));
                    break;
                case 5:
                    arrayList4 = com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, zzdz, zzbai.zzc.CREATOR);
                    i = 5;
                    hashSet.add(Integer.valueOf(i));
                    break;
                case 6:
                    arrayList5 = com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, zzdz, zzbai.zzd.CREATOR);
                    i = 6;
                    hashSet.add(Integer.valueOf(i));
                    break;
                case 7:
                    arrayList6 = com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, zzdz, zzbai.zze.CREATOR);
                    i = 7;
                    hashSet.add(Integer.valueOf(i));
                    break;
                case 8:
                    arrayList7 = com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, zzdz, zzbai.zzf.CREATOR);
                    i = 8;
                    hashSet.add(Integer.valueOf(i));
                    break;
                case 9:
                    arrayList8 = com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, zzdz, zzbai.zzg.CREATOR);
                    i = 9;
                    hashSet.add(Integer.valueOf(i));
                    break;
                case 10:
                    str2 = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, zzdz);
                    i = 10;
                    hashSet.add(Integer.valueOf(i));
                    break;
                case 11:
                    arrayList9 = com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, zzdz, zzbai.zzh.CREATOR);
                    i = 11;
                    hashSet.add(Integer.valueOf(i));
                    break;
                case 12:
                    arrayList10 = com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, zzdz, zzbai.zzi.CREATOR);
                    i = 12;
                    hashSet.add(Integer.valueOf(i));
                    break;
                case 13:
                    str3 = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, zzdz);
                    i = 13;
                    hashSet.add(Integer.valueOf(i));
                    break;
                case 14:
                    arrayList = arrayList10;
                    arrayList11 = com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, zzdz, zzbai.zzj.CREATOR);
                    i2 = 14;
                    hashSet.add(Integer.valueOf(i2));
                    arrayList10 = arrayList;
                    break;
                case 15:
                    arrayList = arrayList10;
                    arrayList12 = com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, zzdz, zzbai.zzk.CREATOR);
                    i2 = 15;
                    hashSet.add(Integer.valueOf(i2));
                    arrayList10 = arrayList;
                    break;
                case 16:
                    str4 = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, zzdz);
                    i = 16;
                    hashSet.add(Integer.valueOf(i));
                    break;
                case 17:
                    arrayList = arrayList10;
                    zzlVar = (zzbai.zzl) com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, zzdz, zzbai.zzl.CREATOR);
                    i2 = 17;
                    hashSet.add(Integer.valueOf(i2));
                    arrayList10 = arrayList;
                    break;
                case 18:
                    arrayList = arrayList10;
                    arrayList13 = com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, zzdz, zzbai.CREATOR);
                    i2 = 18;
                    hashSet.add(Integer.valueOf(i2));
                    arrayList10 = arrayList;
                    break;
                case 19:
                    arrayList = arrayList10;
                    arrayList14 = com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, zzdz, zzbai.zzm.CREATOR);
                    i2 = 19;
                    hashSet.add(Integer.valueOf(i2));
                    arrayList10 = arrayList;
                    break;
                case 20:
                    arrayList = arrayList10;
                    zztVar = (zzbai.zzt) com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, zzdz, zzbai.zzt.CREATOR);
                    i2 = 20;
                    hashSet.add(Integer.valueOf(i2));
                    arrayList10 = arrayList;
                    break;
                case 21:
                    arrayList = arrayList10;
                    arrayList15 = com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, zzdz, zzbai.zzo.CREATOR);
                    i2 = 21;
                    hashSet.add(Integer.valueOf(i2));
                    arrayList10 = arrayList;
                    break;
                case 22:
                    arrayList = arrayList10;
                    arrayList16 = com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, zzdz, zzbai.zzp.CREATOR);
                    i2 = 22;
                    hashSet.add(Integer.valueOf(i2));
                    arrayList10 = arrayList;
                    break;
                case 23:
                    arrayList = arrayList10;
                    arrayList17 = com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, zzdz, zzbai.zzr.CREATOR);
                    i2 = 23;
                    hashSet.add(Integer.valueOf(i2));
                    arrayList10 = arrayList;
                    break;
                case 24:
                    arrayList = arrayList10;
                    arrayList18 = com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, zzdz, zzbai.zzs.CREATOR);
                    i2 = 24;
                    hashSet.add(Integer.valueOf(i2));
                    arrayList10 = arrayList;
                    break;
                case 25:
                    arrayList = arrayList10;
                    arrayList19 = com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, zzdz, zzbai.zzu.CREATOR);
                    i2 = 25;
                    hashSet.add(Integer.valueOf(i2));
                    arrayList10 = arrayList;
                    break;
                case 26:
                    arrayList = arrayList10;
                    arrayList20 = com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, zzdz, zzbai.zzv.CREATOR);
                    i2 = 26;
                    hashSet.add(Integer.valueOf(i2));
                    arrayList10 = arrayList;
                    break;
                case 27:
                    str5 = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, zzdz);
                    i = 27;
                    hashSet.add(Integer.valueOf(i));
                    break;
                case 28:
                    arrayList = arrayList10;
                    arrayList21 = com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, zzdz, zzbai.zzx.CREATOR);
                    i2 = 28;
                    hashSet.add(Integer.valueOf(i2));
                    arrayList10 = arrayList;
                    break;
                case 29:
                    arrayList = arrayList10;
                    arrayList22 = com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, zzdz, zzbai.zzy.CREATOR);
                    i2 = 29;
                    hashSet.add(Integer.valueOf(i2));
                    arrayList10 = arrayList;
                    break;
                case 30:
                    arrayList = arrayList10;
                    arrayList23 = com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, zzdz, zzbai.zzz.CREATOR);
                    i2 = 30;
                    hashSet.add(Integer.valueOf(i2));
                    arrayList10 = arrayList;
                    break;
                case 31:
                    arrayList = arrayList10;
                    arrayList24 = com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, zzdz, zzbai.zzaa.CREATOR);
                    i2 = 31;
                    hashSet.add(Integer.valueOf(i2));
                    arrayList10 = arrayList;
                    break;
                case 32:
                    arrayList = arrayList10;
                    zzabVar = (zzbai.zzab) com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, zzdz, zzbai.zzab.CREATOR);
                    i2 = 32;
                    hashSet.add(Integer.valueOf(i2));
                    arrayList10 = arrayList;
                    break;
                case 33:
                    arrayList = arrayList10;
                    arrayList25 = com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, zzdz, zzbai.zzac.CREATOR);
                    i2 = 33;
                    hashSet.add(Integer.valueOf(i2));
                    arrayList10 = arrayList;
                    break;
                case 34:
                    arrayList = arrayList10;
                    arrayList26 = com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, zzdz, zzbai.zzad.CREATOR);
                    i2 = 34;
                    hashSet.add(Integer.valueOf(i2));
                    arrayList10 = arrayList;
                    break;
                case 35:
                    arrayList = arrayList10;
                    arrayList27 = com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, zzdz, zzbai.zzq.CREATOR);
                    i2 = 35;
                    hashSet.add(Integer.valueOf(i2));
                    arrayList10 = arrayList;
                    break;
                default:
                    com.google.android.gms.common.internal.safeparcel.zzb.zzb(parcel, zzdz);
                    break;
            }
        }
        ArrayList arrayList28 = arrayList10;
        if (parcel.dataPosition() == zzdA) {
            return new zzbai(hashSet, i3, arrayList2, arrayList3, str, arrayList4, arrayList5, arrayList6, arrayList7, arrayList8, str2, arrayList9, arrayList28, str3, arrayList11, arrayList12, str4, zzlVar, arrayList13, arrayList14, zztVar, arrayList15, arrayList16, arrayList17, arrayList18, arrayList19, arrayList20, str5, arrayList21, arrayList22, arrayList23, arrayList24, zzabVar, arrayList25, arrayList26, arrayList27);
        }
        StringBuilder sb = new StringBuilder(37);
        sb.append("Overread allowed size end=");
        sb.append(zzdA);
        throw new zzb.zza(sb.toString(), parcel);
    }

    @Override // android.os.Parcelable.Creator
    /* renamed from: zzrK */
    public zzbai[] newArray(int i) {
        return new zzbai[i];
    }
}
