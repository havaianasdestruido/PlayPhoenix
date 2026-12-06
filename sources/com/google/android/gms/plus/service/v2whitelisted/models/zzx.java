package com.google.android.gms.plus.service.v2whitelisted.models;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.zzb;
import com.google.android.gms.plus.service.v2whitelisted.models.Person;
import java.util.HashSet;
import java.util.Set;

/* loaded from: classes.dex */
public class zzx implements Parcelable.Creator<Person.zzi.zza.C0150zza> {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static void zza(Person.zzi.zza.C0150zza c0150zza, Parcel parcel, int i) {
        int zzdB = com.google.android.gms.common.internal.safeparcel.zzc.zzdB(parcel);
        Set<Integer> set = c0150zza.zzbZI;
        if (set.contains(1)) {
            com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 1, c0150zza.mVersionCode);
        }
        if (set.contains(2)) {
            com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 2, c0150zza.zzbqw, true);
        }
        if (set.contains(3)) {
            com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 3, c0150zza.zzcju, true);
        }
        if (set.contains(4)) {
            com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 4, c0150zza.zzcjv);
        }
        com.google.android.gms.common.internal.safeparcel.zzc.zzK(parcel, zzdB);
    }

    @Override // android.os.Parcelable.Creator
    /* renamed from: zzoi */
    public Person.zzi.zza.C0150zza createFromParcel(Parcel parcel) {
        int zzdA = com.google.android.gms.common.internal.safeparcel.zzb.zzdA(parcel);
        HashSet hashSet = new HashSet();
        int i = 0;
        long j = 0;
        String str = null;
        String str2 = null;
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
                            com.google.android.gms.common.internal.safeparcel.zzb.zzb(parcel, zzdz);
                        } else {
                            j = com.google.android.gms.common.internal.safeparcel.zzb.zzi(parcel, zzdz);
                        }
                    } else {
                        str2 = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, zzdz);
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
            return new Person.zzi.zza.C0150zza(hashSet, i, str, str2, j);
        }
        StringBuilder sb = new StringBuilder(37);
        sb.append("Overread allowed size end=");
        sb.append(zzdA);
        throw new zzb.zza(sb.toString(), parcel);
    }

    @Override // android.os.Parcelable.Creator
    /* renamed from: zztn */
    public Person.zzi.zza.C0150zza[] newArray(int i) {
        return new Person.zzi.zza.C0150zza[i];
    }
}
