package com.google.android.gms.plus.service.v2whitelisted.models;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.zzb;
import com.google.android.gms.plus.service.v2whitelisted.models.Person;
import java.util.HashSet;
import java.util.Set;

/* loaded from: classes.dex */
public class zzau implements Parcelable.Creator<Person.zzab> {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static void zza(Person.zzab zzabVar, Parcel parcel, int i) {
        int zzdB = com.google.android.gms.common.internal.safeparcel.zzc.zzdB(parcel);
        Set<Integer> set = zzabVar.zzbZI;
        if (set.contains(1)) {
            com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 1, zzabVar.mVersionCode);
        }
        if (set.contains(2)) {
            com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 2, zzabVar.zzcaq, true);
        }
        if (set.contains(3)) {
            com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 3, (Parcelable) zzabVar.zzcjp, i, true);
        }
        if (set.contains(4)) {
            com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 4, zzabVar.zzUm, true);
        }
        if (set.contains(5)) {
            com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 5, zzabVar.mValue, true);
        }
        com.google.android.gms.common.internal.safeparcel.zzc.zzK(parcel, zzdB);
    }

    @Override // android.os.Parcelable.Creator
    /* renamed from: zzoF */
    public Person.zzab createFromParcel(Parcel parcel) {
        int zzdA = com.google.android.gms.common.internal.safeparcel.zzb.zzdA(parcel);
        HashSet hashSet = new HashSet();
        int i = 0;
        String str = null;
        zzj zzjVar = null;
        String str2 = null;
        String str3 = null;
        while (parcel.dataPosition() < zzdA) {
            int zzdz = com.google.android.gms.common.internal.safeparcel.zzb.zzdz(parcel);
            int zzgg = com.google.android.gms.common.internal.safeparcel.zzb.zzgg(zzdz);
            int i2 = 1;
            if (zzgg != 1) {
                i2 = 2;
                if (zzgg != 2) {
                    i2 = 3;
                    if (zzgg != 3) {
                        i2 = 4;
                        if (zzgg != 4) {
                            i2 = 5;
                            if (zzgg != 5) {
                                com.google.android.gms.common.internal.safeparcel.zzb.zzb(parcel, zzdz);
                            } else {
                                str3 = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, zzdz);
                            }
                        } else {
                            str2 = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, zzdz);
                        }
                    } else {
                        zzjVar = (zzj) com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, zzdz, zzj.CREATOR);
                    }
                } else {
                    str = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, zzdz);
                }
            } else {
                i = com.google.android.gms.common.internal.safeparcel.zzb.zzg(parcel, zzdz);
            }
            hashSet.add(Integer.valueOf(i2));
        }
        if (parcel.dataPosition() == zzdA) {
            return new Person.zzab(hashSet, i, str, zzjVar, str2, str3);
        }
        StringBuilder sb = new StringBuilder(37);
        sb.append("Overread allowed size end=");
        sb.append(zzdA);
        throw new zzb.zza(sb.toString(), parcel);
    }

    @Override // android.os.Parcelable.Creator
    /* renamed from: zztK */
    public Person.zzab[] newArray(int i) {
        return new Person.zzab[i];
    }
}
