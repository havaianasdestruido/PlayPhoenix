package com.google.android.gms.plus.service.v2whitelisted.models;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.zzb;
import com.google.android.gms.plus.service.v2whitelisted.models.Person;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;

/* loaded from: classes.dex */
public class zzaj implements Parcelable.Creator<Person.zzt> {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static void zza(Person.zzt zztVar, Parcel parcel, int i) {
        int zzdB = com.google.android.gms.common.internal.safeparcel.zzc.zzdB(parcel);
        Set<Integer> set = zztVar.zzbZI;
        if (set.contains(1)) {
            com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 1, zztVar.mVersionCode);
        }
        if (set.contains(2)) {
            com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 2, zztVar.zzciZ, true);
        }
        if (set.contains(3)) {
            com.google.android.gms.common.internal.safeparcel.zzc.zzb(parcel, 3, zztVar.zzbGG, true);
        }
        if (set.contains(4)) {
            com.google.android.gms.common.internal.safeparcel.zzc.zzb(parcel, 4, zztVar.zzcbb, true);
        }
        if (set.contains(5)) {
            com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 5, zztVar.zzcbj);
        }
        if (set.contains(6)) {
            com.google.android.gms.common.internal.safeparcel.zzc.zzb(parcel, 6, zztVar.zzbXS, true);
        }
        if (set.contains(7)) {
            com.google.android.gms.common.internal.safeparcel.zzc.zzb(parcel, 7, zztVar.zzcbc, true);
        }
        if (set.contains(8)) {
            com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 8, zztVar.zzcjE, true);
        }
        if (set.contains(9)) {
            com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 9, zztVar.zzcbk);
        }
        if (set.contains(10)) {
            com.google.android.gms.common.internal.safeparcel.zzc.zzb(parcel, 10, zztVar.zzcbd, true);
        }
        if (set.contains(11)) {
            com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 11, (Parcelable) zztVar.zzcjF, i, true);
        }
        if (set.contains(12)) {
            com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 12, zztVar.zzcbl);
        }
        if (set.contains(13)) {
            com.google.android.gms.common.internal.safeparcel.zzc.zzb(parcel, 13, zztVar.zzcbe, true);
        }
        if (set.contains(14)) {
            com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 14, zztVar.zzcjG);
        }
        if (set.contains(15)) {
            com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 15, zztVar.zzbhv, true);
        }
        if (set.contains(16)) {
            com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 16, zztVar.zzcbf, true);
        }
        if (set.contains(17)) {
            com.google.android.gms.common.internal.safeparcel.zzc.zzb(parcel, 17, zztVar.zzcbg, true);
        }
        if (set.contains(18)) {
            com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 18, zztVar.zzcbh, true);
        }
        if (set.contains(19)) {
            com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 19, (Parcelable) zztVar.zzcjH, i, true);
        }
        com.google.android.gms.common.internal.safeparcel.zzc.zzK(parcel, zzdB);
    }

    @Override // android.os.Parcelable.Creator
    /* renamed from: zzou */
    public Person.zzt createFromParcel(Parcel parcel) {
        int i;
        int zzdA = com.google.android.gms.common.internal.safeparcel.zzb.zzdA(parcel);
        HashSet hashSet = new HashSet();
        ArrayList<String> arrayList = null;
        ArrayList<String> arrayList2 = null;
        ArrayList<String> arrayList3 = null;
        String str = null;
        ArrayList<String> arrayList4 = null;
        Person.zzt.zza zzaVar = null;
        ArrayList<String> arrayList5 = null;
        String str2 = null;
        String str3 = null;
        ArrayList<String> arrayList6 = null;
        String str4 = null;
        Person.zzt.zzb zzbVar = null;
        long j = 0;
        boolean z = false;
        boolean z2 = false;
        boolean z3 = false;
        ArrayList arrayList7 = null;
        ArrayList<String> arrayList8 = null;
        int i2 = 0;
        while (parcel.dataPosition() < zzdA) {
            int zzdz = com.google.android.gms.common.internal.safeparcel.zzb.zzdz(parcel);
            switch (com.google.android.gms.common.internal.safeparcel.zzb.zzgg(zzdz)) {
                case 1:
                    i2 = com.google.android.gms.common.internal.safeparcel.zzb.zzg(parcel, zzdz);
                    i = 1;
                    break;
                case 2:
                    arrayList7 = com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, zzdz, zza.CREATOR);
                    i = 2;
                    break;
                case 3:
                    arrayList8 = com.google.android.gms.common.internal.safeparcel.zzb.zzF(parcel, zzdz);
                    i = 3;
                    break;
                case 4:
                    arrayList = com.google.android.gms.common.internal.safeparcel.zzb.zzF(parcel, zzdz);
                    i = 4;
                    break;
                case 5:
                    z = com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, zzdz);
                    i = 5;
                    break;
                case 6:
                    arrayList2 = com.google.android.gms.common.internal.safeparcel.zzb.zzF(parcel, zzdz);
                    i = 6;
                    break;
                case 7:
                    arrayList3 = com.google.android.gms.common.internal.safeparcel.zzb.zzF(parcel, zzdz);
                    i = 7;
                    break;
                case 8:
                    str = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, zzdz);
                    i = 8;
                    break;
                case 9:
                    z2 = com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, zzdz);
                    i = 9;
                    break;
                case 10:
                    arrayList4 = com.google.android.gms.common.internal.safeparcel.zzb.zzF(parcel, zzdz);
                    i = 10;
                    break;
                case 11:
                    zzaVar = (Person.zzt.zza) com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, zzdz, Person.zzt.zza.CREATOR);
                    i = 11;
                    break;
                case 12:
                    z3 = com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, zzdz);
                    i = 12;
                    break;
                case 13:
                    arrayList5 = com.google.android.gms.common.internal.safeparcel.zzb.zzF(parcel, zzdz);
                    i = 13;
                    break;
                case 14:
                    j = com.google.android.gms.common.internal.safeparcel.zzb.zzi(parcel, zzdz);
                    i = 14;
                    break;
                case 15:
                    str2 = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, zzdz);
                    i = 15;
                    break;
                case 16:
                    str3 = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, zzdz);
                    i = 16;
                    break;
                case 17:
                    arrayList6 = com.google.android.gms.common.internal.safeparcel.zzb.zzF(parcel, zzdz);
                    i = 17;
                    break;
                case 18:
                    str4 = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, zzdz);
                    i = 18;
                    break;
                case 19:
                    zzbVar = (Person.zzt.zzb) com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, zzdz, Person.zzt.zzb.CREATOR);
                    hashSet.add(19);
                    z3 = z3;
                    continue;
                default:
                    com.google.android.gms.common.internal.safeparcel.zzb.zzb(parcel, zzdz);
                    continue;
            }
            hashSet.add(Integer.valueOf(i));
        }
        boolean z4 = z3;
        if (parcel.dataPosition() == zzdA) {
            return new Person.zzt(hashSet, i2, arrayList7, arrayList8, arrayList, z, arrayList2, arrayList3, str, z2, arrayList4, zzaVar, z4, arrayList5, j, str2, str3, arrayList6, str4, zzbVar);
        }
        StringBuilder sb = new StringBuilder(37);
        sb.append("Overread allowed size end=");
        sb.append(zzdA);
        throw new zzb.zza(sb.toString(), parcel);
    }

    @Override // android.os.Parcelable.Creator
    /* renamed from: zztz */
    public Person.zzt[] newArray(int i) {
        return new Person.zzt[i];
    }
}
