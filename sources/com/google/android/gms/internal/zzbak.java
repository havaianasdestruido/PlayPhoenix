package com.google.android.gms.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.zzb;
import com.google.android.gms.internal.zzbai;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;

/* loaded from: classes.dex */
public class zzbak implements Parcelable.Creator<zzbai.zzt> {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static void zza(zzbai.zzt zztVar, Parcel parcel, int i) {
        int zzdB = com.google.android.gms.common.internal.safeparcel.zzc.zzdB(parcel);
        Set<Integer> set = zztVar.zzbZI;
        if (set.contains(1)) {
            com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 1, zztVar.mVersionCode);
        }
        if (set.contains(2)) {
            com.google.android.gms.common.internal.safeparcel.zzc.zzb(parcel, 2, zztVar.zzbGG, true);
        }
        if (set.contains(3)) {
            com.google.android.gms.common.internal.safeparcel.zzc.zzb(parcel, 3, zztVar.zzcbb, true);
        }
        if (set.contains(4)) {
            com.google.android.gms.common.internal.safeparcel.zzc.zzb(parcel, 4, zztVar.zzbXS, true);
        }
        if (set.contains(5)) {
            com.google.android.gms.common.internal.safeparcel.zzc.zzb(parcel, 5, zztVar.zzcbc, true);
        }
        if (set.contains(6)) {
            com.google.android.gms.common.internal.safeparcel.zzc.zzb(parcel, 6, zztVar.zzcbd, true);
        }
        if (set.contains(7)) {
            com.google.android.gms.common.internal.safeparcel.zzc.zzb(parcel, 7, zztVar.zzcbe, true);
        }
        if (set.contains(8)) {
            com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 8, zztVar.zzbhv, true);
        }
        if (set.contains(9)) {
            com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 9, zztVar.zzcbf, true);
        }
        if (set.contains(10)) {
            com.google.android.gms.common.internal.safeparcel.zzc.zzb(parcel, 10, zztVar.zzcbg, true);
        }
        if (set.contains(11)) {
            com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 11, zztVar.zzcbh, true);
        }
        if (set.contains(12)) {
            com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 12, (Parcelable) zztVar.zzcbi, i, true);
        }
        if (set.contains(13)) {
            com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 13, zztVar.zzcbj);
        }
        if (set.contains(14)) {
            com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 14, zztVar.zzcbk);
        }
        if (set.contains(15)) {
            com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 15, zztVar.zzcbl);
        }
        com.google.android.gms.common.internal.safeparcel.zzc.zzK(parcel, zzdB);
    }

    @Override // android.os.Parcelable.Creator
    /* renamed from: zzmQ */
    public zzbai.zzt createFromParcel(Parcel parcel) {
        int i;
        int zzdA = com.google.android.gms.common.internal.safeparcel.zzb.zzdA(parcel);
        HashSet hashSet = new HashSet();
        ArrayList<String> arrayList = null;
        ArrayList<String> arrayList2 = null;
        ArrayList<String> arrayList3 = null;
        ArrayList<String> arrayList4 = null;
        ArrayList<String> arrayList5 = null;
        ArrayList<String> arrayList6 = null;
        String str = null;
        String str2 = null;
        ArrayList<String> arrayList7 = null;
        String str3 = null;
        zzbai.zzw zzwVar = null;
        int i2 = 0;
        boolean z = false;
        boolean z2 = false;
        boolean z3 = false;
        while (parcel.dataPosition() < zzdA) {
            int zzdz = com.google.android.gms.common.internal.safeparcel.zzb.zzdz(parcel);
            switch (com.google.android.gms.common.internal.safeparcel.zzb.zzgg(zzdz)) {
                case 1:
                    i2 = com.google.android.gms.common.internal.safeparcel.zzb.zzg(parcel, zzdz);
                    i = 1;
                    break;
                case 2:
                    arrayList = com.google.android.gms.common.internal.safeparcel.zzb.zzF(parcel, zzdz);
                    i = 2;
                    break;
                case 3:
                    arrayList2 = com.google.android.gms.common.internal.safeparcel.zzb.zzF(parcel, zzdz);
                    i = 3;
                    break;
                case 4:
                    arrayList3 = com.google.android.gms.common.internal.safeparcel.zzb.zzF(parcel, zzdz);
                    i = 4;
                    break;
                case 5:
                    arrayList4 = com.google.android.gms.common.internal.safeparcel.zzb.zzF(parcel, zzdz);
                    i = 5;
                    break;
                case 6:
                    arrayList5 = com.google.android.gms.common.internal.safeparcel.zzb.zzF(parcel, zzdz);
                    i = 6;
                    break;
                case 7:
                    arrayList6 = com.google.android.gms.common.internal.safeparcel.zzb.zzF(parcel, zzdz);
                    i = 7;
                    break;
                case 8:
                    str = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, zzdz);
                    i = 8;
                    break;
                case 9:
                    str2 = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, zzdz);
                    i = 9;
                    break;
                case 10:
                    arrayList7 = com.google.android.gms.common.internal.safeparcel.zzb.zzF(parcel, zzdz);
                    i = 10;
                    break;
                case 11:
                    str3 = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, zzdz);
                    i = 11;
                    break;
                case 12:
                    zzwVar = (zzbai.zzw) com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, zzdz, zzbai.zzw.CREATOR);
                    i = 12;
                    break;
                case 13:
                    z = com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, zzdz);
                    i = 13;
                    break;
                case 14:
                    z2 = com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, zzdz);
                    i = 14;
                    break;
                case 15:
                    z3 = com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, zzdz);
                    i = 15;
                    break;
                default:
                    com.google.android.gms.common.internal.safeparcel.zzb.zzb(parcel, zzdz);
                    continue;
            }
            hashSet.add(Integer.valueOf(i));
        }
        if (parcel.dataPosition() == zzdA) {
            return new zzbai.zzt(hashSet, i2, arrayList, arrayList2, arrayList3, arrayList4, arrayList5, arrayList6, str, str2, arrayList7, str3, zzwVar, z, z2, z3);
        }
        StringBuilder sb = new StringBuilder(37);
        sb.append("Overread allowed size end=");
        sb.append(zzdA);
        throw new zzb.zza(sb.toString(), parcel);
    }

    @Override // android.os.Parcelable.Creator
    /* renamed from: zzrL */
    public zzbai.zzt[] newArray(int i) {
        return new zzbai.zzt[i];
    }
}
