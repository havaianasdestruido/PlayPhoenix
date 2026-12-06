package com.google.android.gms.people.protomodel;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.zzb;

/* loaded from: classes.dex */
public class zzn implements Parcelable.Creator<zzo> {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static void zza(zzo zzoVar, Parcel parcel, int i) {
        int zzdB = com.google.android.gms.common.internal.safeparcel.zzc.zzdB(parcel);
        com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 1, zzoVar.mVersionCode);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 3, zzoVar.zzSA(), false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 4, zzoVar.zzSB(), false);
        com.google.android.gms.common.internal.safeparcel.zzc.zzK(parcel, zzdB);
    }

    @Override // android.os.Parcelable.Creator
    /* renamed from: zznk */
    public zzo createFromParcel(Parcel parcel) {
        int zzdA = com.google.android.gms.common.internal.safeparcel.zzb.zzdA(parcel);
        int i = 3;
        int i2 = 0;
        Boolean bool = null;
        while (parcel.dataPosition() < zzdA) {
            int zzdz = com.google.android.gms.common.internal.safeparcel.zzb.zzdz(parcel);
            int zzgg = com.google.android.gms.common.internal.safeparcel.zzb.zzgg(zzdz);
            if (zzgg == 1) {
                i2 = com.google.android.gms.common.internal.safeparcel.zzb.zzg(parcel, zzdz);
            } else if (zzgg == 3) {
                i = com.google.android.gms.common.internal.safeparcel.zzb.zzh(parcel, zzdz);
            } else if (zzgg != 4) {
                com.google.android.gms.common.internal.safeparcel.zzb.zzb(parcel, zzdz);
            } else {
                bool = com.google.android.gms.common.internal.safeparcel.zzb.zzd(parcel, zzdz);
            }
        }
        if (parcel.dataPosition() == zzdA) {
            return new zzo(i2, i, bool);
        }
        StringBuilder sb = new StringBuilder(37);
        sb.append("Overread allowed size end=");
        sb.append(zzdA);
        throw new zzb.zza(sb.toString(), parcel);
    }

    @Override // android.os.Parcelable.Creator
    /* renamed from: zzsj */
    public zzo[] newArray(int i) {
        return new zzo[i];
    }
}
