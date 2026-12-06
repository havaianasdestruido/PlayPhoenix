package com.google.android.gms.search.queries;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.appdatasearch.GlobalSearchQuerySpecification;
import com.google.android.gms.common.internal.safeparcel.zzb;
import com.google.android.gms.search.queries.GlobalQueryCall;

/* loaded from: classes.dex */
public class zzh implements Parcelable.Creator<GlobalQueryCall.zzb> {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static void zza(GlobalQueryCall.zzb zzbVar, Parcel parcel, int i) {
        int zzdB = com.google.android.gms.common.internal.safeparcel.zzc.zzdB(parcel);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 1, zzbVar.query, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 2, zzbVar.start);
        com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 3, zzbVar.limit);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 4, (Parcelable) zzbVar.zzcqm, i, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zzK(parcel, zzdB);
    }

    @Override // android.os.Parcelable.Creator
    /* renamed from: zzqr */
    public GlobalQueryCall.zzb createFromParcel(Parcel parcel) {
        int zzdA = com.google.android.gms.common.internal.safeparcel.zzb.zzdA(parcel);
        int i = 0;
        String str = null;
        GlobalSearchQuerySpecification globalSearchQuerySpecification = null;
        int i2 = 0;
        while (parcel.dataPosition() < zzdA) {
            int zzdz = com.google.android.gms.common.internal.safeparcel.zzb.zzdz(parcel);
            int zzgg = com.google.android.gms.common.internal.safeparcel.zzb.zzgg(zzdz);
            if (zzgg == 1) {
                str = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, zzdz);
            } else if (zzgg == 2) {
                i = com.google.android.gms.common.internal.safeparcel.zzb.zzg(parcel, zzdz);
            } else if (zzgg == 3) {
                i2 = com.google.android.gms.common.internal.safeparcel.zzb.zzg(parcel, zzdz);
            } else if (zzgg != 4) {
                com.google.android.gms.common.internal.safeparcel.zzb.zzb(parcel, zzdz);
            } else {
                globalSearchQuerySpecification = (GlobalSearchQuerySpecification) com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, zzdz, GlobalSearchQuerySpecification.CREATOR);
            }
        }
        if (parcel.dataPosition() == zzdA) {
            return new GlobalQueryCall.zzb(str, i, i2, globalSearchQuerySpecification);
        }
        StringBuilder sb = new StringBuilder(37);
        sb.append("Overread allowed size end=");
        sb.append(zzdA);
        throw new zzb.zza(sb.toString(), parcel);
    }

    @Override // android.os.Parcelable.Creator
    /* renamed from: zzvy */
    public GlobalQueryCall.zzb[] newArray(int i) {
        return new GlobalQueryCall.zzb[i];
    }
}
