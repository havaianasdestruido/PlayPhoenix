package com.google.android.gms.plus.service.v2whitelisted.models;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.zzb;
import com.google.android.gms.plus.service.v2whitelisted.models.Person;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;

/* loaded from: classes.dex */
public class zzm implements Parcelable.Creator<Person> {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static void zza(Person person, Parcel parcel, int i) {
        int zzdB = com.google.android.gms.common.internal.safeparcel.zzc.zzdB(parcel);
        Set<Integer> set = person.zzbZI;
        if (set.contains(1)) {
            com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 1, person.mVersionCode);
        }
        if (set.contains(2)) {
            com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 2, person.zzbZL, true);
        }
        if (set.contains(3)) {
            com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 3, person.zzbXP, true);
        }
        if (set.contains(5)) {
            com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 5, person.zzbZN, true);
        }
        if (set.contains(6)) {
            com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 6, person.zzbZO, true);
        }
        if (set.contains(7)) {
            com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 7, person.zzcje, true);
        }
        if (set.contains(8)) {
            com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 8, person.zzcjf, true);
        }
        if (set.contains(9)) {
            com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 9, person.zzbZP, true);
        }
        if (set.contains(10)) {
            com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 10, person.zzbZQ, true);
        }
        if (set.contains(11)) {
            com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 11, person.zzbXQ, true);
        }
        if (set.contains(12)) {
            com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 12, person.zzbZR, true);
        }
        if (set.contains(13)) {
            com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 13, person.zztA, true);
        }
        if (set.contains(14)) {
            com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 14, (Parcelable) person.zzcjg, i, true);
        }
        if (set.contains(15)) {
            com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 15, person.zzcjh, true);
        }
        if (set.contains(17)) {
            com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 17, person.zzbZS, true);
        }
        if (set.contains(18)) {
            com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 18, person.zzGK, true);
        }
        if (set.contains(19)) {
            com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 19, person.zzGf, true);
        }
        if (set.contains(21)) {
            com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 21, person.zzbZT, true);
        }
        if (set.contains(22)) {
            com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 22, person.zzcji, true);
        }
        if (set.contains(24)) {
            com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 24, person.zzacN, true);
        }
        if (set.contains(25)) {
            com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 25, person.zzcjj, true);
        }
        if (set.contains(26)) {
            com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 26, (Parcelable) person.zzcjk, i, true);
        }
        if (set.contains(28)) {
            com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 28, person.zzbZW, true);
        }
        if (set.contains(29)) {
            com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 29, (Parcelable) person.zzcjl, i, true);
        }
        if (set.contains(30)) {
            com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 30, person.zzbZY, true);
        }
        if (set.contains(31)) {
            com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 31, person.zzbZZ, true);
        }
        if (set.contains(32)) {
            com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 32, person.zzcaa, true);
        }
        if (set.contains(33)) {
            com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 33, person.zzcab, true);
        }
        if (set.contains(34)) {
            com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 34, person.zzcjm, true);
        }
        if (set.contains(36)) {
            com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 36, person.zzcac, true);
        }
        if (set.contains(38)) {
            com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 38, person.zzcad, true);
        }
        if (set.contains(39)) {
            com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 39, person.zzcae, true);
        }
        if (set.contains(40)) {
            com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 40, person.zzcaf, true);
        }
        if (set.contains(43)) {
            com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 43, person.zzcjn, true);
        }
        if (set.contains(44)) {
            com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 44, person.zzcai, true);
        }
        if (set.contains(45)) {
            com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 45, (Parcelable) person.zzcjo, i, true);
        }
        if (set.contains(46)) {
            com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 46, person.zzcak, true);
        }
        if (set.contains(47)) {
            com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 47, person.zzcal, true);
        }
        com.google.android.gms.common.internal.safeparcel.zzc.zzK(parcel, zzdB);
    }

    @Override // android.os.Parcelable.Creator
    /* renamed from: zznX */
    public Person createFromParcel(Parcel parcel) {
        int i;
        ArrayList arrayList;
        int i2;
        int zzdA = com.google.android.gms.common.internal.safeparcel.zzb.zzdA(parcel);
        HashSet hashSet = new HashSet();
        int i3 = 0;
        ArrayList arrayList2 = null;
        ArrayList arrayList3 = null;
        ArrayList arrayList4 = null;
        ArrayList arrayList5 = null;
        ArrayList arrayList6 = null;
        ArrayList arrayList7 = null;
        ArrayList arrayList8 = null;
        ArrayList arrayList9 = null;
        ArrayList arrayList10 = null;
        String str = null;
        ArrayList arrayList11 = null;
        Person.zzk zzkVar = null;
        ArrayList arrayList12 = null;
        ArrayList arrayList13 = null;
        String str2 = null;
        ArrayList arrayList14 = null;
        ArrayList arrayList15 = null;
        ArrayList arrayList16 = null;
        String str3 = null;
        ArrayList arrayList17 = null;
        Person.zzr zzrVar = null;
        ArrayList arrayList18 = null;
        Person.zzt zztVar = null;
        ArrayList arrayList19 = null;
        ArrayList arrayList20 = null;
        ArrayList arrayList21 = null;
        ArrayList arrayList22 = null;
        ArrayList arrayList23 = null;
        ArrayList arrayList24 = null;
        ArrayList arrayList25 = null;
        String str4 = null;
        ArrayList arrayList26 = null;
        ArrayList arrayList27 = null;
        ArrayList arrayList28 = null;
        Person.zzae zzaeVar = null;
        ArrayList arrayList29 = null;
        ArrayList arrayList30 = null;
        while (parcel.dataPosition() < zzdA) {
            int zzdz = com.google.android.gms.common.internal.safeparcel.zzb.zzdz(parcel);
            switch (com.google.android.gms.common.internal.safeparcel.zzb.zzgg(zzdz)) {
                case 1:
                    i3 = com.google.android.gms.common.internal.safeparcel.zzb.zzg(parcel, zzdz);
                    i = 1;
                    hashSet.add(Integer.valueOf(i));
                    break;
                case 2:
                    arrayList2 = com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, zzdz, Person.zza.CREATOR);
                    i = 2;
                    hashSet.add(Integer.valueOf(i));
                    break;
                case 3:
                    arrayList3 = com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, zzdz, Person.zzb.CREATOR);
                    i = 3;
                    hashSet.add(Integer.valueOf(i));
                    break;
                case 4:
                case 16:
                case 20:
                case 23:
                case 27:
                case 35:
                case 37:
                case 41:
                case 42:
                default:
                    com.google.android.gms.common.internal.safeparcel.zzb.zzb(parcel, zzdz);
                    break;
                case 5:
                    arrayList4 = com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, zzdz, Person.zzc.CREATOR);
                    i = 5;
                    hashSet.add(Integer.valueOf(i));
                    break;
                case 6:
                    arrayList5 = com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, zzdz, Person.zzd.CREATOR);
                    i = 6;
                    hashSet.add(Integer.valueOf(i));
                    break;
                case 7:
                    arrayList6 = com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, zzdz, Person.zze.CREATOR);
                    i = 7;
                    hashSet.add(Integer.valueOf(i));
                    break;
                case 8:
                    arrayList7 = com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, zzdz, Person.zzf.CREATOR);
                    i = 8;
                    hashSet.add(Integer.valueOf(i));
                    break;
                case 9:
                    arrayList8 = com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, zzdz, Person.zzg.CREATOR);
                    i = 9;
                    hashSet.add(Integer.valueOf(i));
                    break;
                case 10:
                    arrayList9 = com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, zzdz, Person.zzh.CREATOR);
                    i = 10;
                    hashSet.add(Integer.valueOf(i));
                    break;
                case 11:
                    arrayList10 = com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, zzdz, Person.zzi.CREATOR);
                    i = 11;
                    hashSet.add(Integer.valueOf(i));
                    break;
                case 12:
                    str = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, zzdz);
                    i = 12;
                    hashSet.add(Integer.valueOf(i));
                    break;
                case 13:
                    arrayList11 = com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, zzdz, Person.zzj.CREATOR);
                    i = 13;
                    hashSet.add(Integer.valueOf(i));
                    break;
                case 14:
                    arrayList = arrayList11;
                    zzkVar = (Person.zzk) com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, zzdz, Person.zzk.CREATOR);
                    i2 = 14;
                    hashSet.add(Integer.valueOf(i2));
                    arrayList11 = arrayList;
                    break;
                case 15:
                    arrayList = arrayList11;
                    arrayList12 = com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, zzdz, Person.zzl.CREATOR);
                    i2 = 15;
                    hashSet.add(Integer.valueOf(i2));
                    arrayList11 = arrayList;
                    break;
                case 17:
                    arrayList = arrayList11;
                    arrayList13 = com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, zzdz, Person.zzm.CREATOR);
                    i2 = 17;
                    hashSet.add(Integer.valueOf(i2));
                    arrayList11 = arrayList;
                    break;
                case 18:
                    str2 = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, zzdz);
                    i = 18;
                    hashSet.add(Integer.valueOf(i));
                    break;
                case 19:
                    arrayList = arrayList11;
                    arrayList14 = com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, zzdz, Person.zzn.CREATOR);
                    i2 = 19;
                    hashSet.add(Integer.valueOf(i2));
                    arrayList11 = arrayList;
                    break;
                case 21:
                    arrayList = arrayList11;
                    arrayList15 = com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, zzdz, Person.zzo.CREATOR);
                    i2 = 21;
                    hashSet.add(Integer.valueOf(i2));
                    arrayList11 = arrayList;
                    break;
                case 22:
                    arrayList = arrayList11;
                    arrayList16 = com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, zzdz, Person.zzp.CREATOR);
                    i2 = 22;
                    hashSet.add(Integer.valueOf(i2));
                    arrayList11 = arrayList;
                    break;
                case 24:
                    str3 = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, zzdz);
                    i = 24;
                    hashSet.add(Integer.valueOf(i));
                    break;
                case 25:
                    arrayList = arrayList11;
                    arrayList17 = com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, zzdz, Person.zzq.CREATOR);
                    i2 = 25;
                    hashSet.add(Integer.valueOf(i2));
                    arrayList11 = arrayList;
                    break;
                case 26:
                    arrayList = arrayList11;
                    zzrVar = (Person.zzr) com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, zzdz, Person.zzr.CREATOR);
                    i2 = 26;
                    hashSet.add(Integer.valueOf(i2));
                    arrayList11 = arrayList;
                    break;
                case 28:
                    arrayList = arrayList11;
                    arrayList18 = com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, zzdz, Person.zzs.CREATOR);
                    i2 = 28;
                    hashSet.add(Integer.valueOf(i2));
                    arrayList11 = arrayList;
                    break;
                case 29:
                    arrayList = arrayList11;
                    zztVar = (Person.zzt) com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, zzdz, Person.zzt.CREATOR);
                    i2 = 29;
                    hashSet.add(Integer.valueOf(i2));
                    arrayList11 = arrayList;
                    break;
                case 30:
                    arrayList = arrayList11;
                    arrayList19 = com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, zzdz, Person.zzu.CREATOR);
                    i2 = 30;
                    hashSet.add(Integer.valueOf(i2));
                    arrayList11 = arrayList;
                    break;
                case 31:
                    arrayList = arrayList11;
                    arrayList20 = com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, zzdz, Person.zzv.CREATOR);
                    i2 = 31;
                    hashSet.add(Integer.valueOf(i2));
                    arrayList11 = arrayList;
                    break;
                case 32:
                    arrayList = arrayList11;
                    arrayList21 = com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, zzdz, Person.zzw.CREATOR);
                    i2 = 32;
                    hashSet.add(Integer.valueOf(i2));
                    arrayList11 = arrayList;
                    break;
                case 33:
                    arrayList = arrayList11;
                    arrayList22 = com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, zzdz, Person.zzx.CREATOR);
                    i2 = 33;
                    hashSet.add(Integer.valueOf(i2));
                    arrayList11 = arrayList;
                    break;
                case 34:
                    arrayList = arrayList11;
                    arrayList23 = com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, zzdz, Person.zzy.CREATOR);
                    i2 = 34;
                    hashSet.add(Integer.valueOf(i2));
                    arrayList11 = arrayList;
                    break;
                case 36:
                    arrayList = arrayList11;
                    arrayList24 = com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, zzdz, Person.zzz.CREATOR);
                    i2 = 36;
                    hashSet.add(Integer.valueOf(i2));
                    arrayList11 = arrayList;
                    break;
                case 38:
                    arrayList = arrayList11;
                    arrayList25 = com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, zzdz, Person.zzaa.CREATOR);
                    i2 = 38;
                    hashSet.add(Integer.valueOf(i2));
                    arrayList11 = arrayList;
                    break;
                case 39:
                    str4 = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, zzdz);
                    i = 39;
                    hashSet.add(Integer.valueOf(i));
                    break;
                case 40:
                    arrayList = arrayList11;
                    arrayList26 = com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, zzdz, Person.zzab.CREATOR);
                    i2 = 40;
                    hashSet.add(Integer.valueOf(i2));
                    arrayList11 = arrayList;
                    break;
                case 43:
                    arrayList = arrayList11;
                    arrayList27 = com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, zzdz, Person.zzac.CREATOR);
                    i2 = 43;
                    hashSet.add(Integer.valueOf(i2));
                    arrayList11 = arrayList;
                    break;
                case 44:
                    arrayList = arrayList11;
                    arrayList28 = com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, zzdz, Person.zzad.CREATOR);
                    i2 = 44;
                    hashSet.add(Integer.valueOf(i2));
                    arrayList11 = arrayList;
                    break;
                case 45:
                    arrayList = arrayList11;
                    zzaeVar = (Person.zzae) com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, zzdz, Person.zzae.CREATOR);
                    i2 = 45;
                    hashSet.add(Integer.valueOf(i2));
                    arrayList11 = arrayList;
                    break;
                case 46:
                    arrayList = arrayList11;
                    arrayList29 = com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, zzdz, Person.zzaf.CREATOR);
                    i2 = 46;
                    hashSet.add(Integer.valueOf(i2));
                    arrayList11 = arrayList;
                    break;
                case 47:
                    arrayList = arrayList11;
                    arrayList30 = com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, zzdz, Person.zzag.CREATOR);
                    i2 = 47;
                    hashSet.add(Integer.valueOf(i2));
                    arrayList11 = arrayList;
                    break;
            }
        }
        ArrayList arrayList31 = arrayList11;
        if (parcel.dataPosition() == zzdA) {
            return new Person(hashSet, i3, arrayList2, arrayList3, arrayList4, arrayList5, arrayList6, arrayList7, arrayList8, arrayList9, arrayList10, str, arrayList31, zzkVar, arrayList12, arrayList13, str2, arrayList14, arrayList15, arrayList16, str3, arrayList17, zzrVar, arrayList18, zztVar, arrayList19, arrayList20, arrayList21, arrayList22, arrayList23, arrayList24, arrayList25, str4, arrayList26, arrayList27, arrayList28, zzaeVar, arrayList29, arrayList30);
        }
        StringBuilder sb = new StringBuilder(37);
        sb.append("Overread allowed size end=");
        sb.append(zzdA);
        throw new zzb.zza(sb.toString(), parcel);
    }

    @Override // android.os.Parcelable.Creator
    /* renamed from: zztc */
    public Person[] newArray(int i) {
        return new Person[i];
    }
}
