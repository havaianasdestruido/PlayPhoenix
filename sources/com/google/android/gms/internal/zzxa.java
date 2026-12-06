package com.google.android.gms.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.cast.ApplicationMetadata;
import com.google.android.gms.common.internal.safeparcel.zzb;

/* loaded from: classes.dex */
public class zzxa implements Parcelable.Creator<zzwz> {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static void zza(zzwz zzwzVar, Parcel parcel, int i) {
        int zzdB = com.google.android.gms.common.internal.safeparcel.zzc.zzdB(parcel);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 2, zzwzVar.getVolume());
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 3, zzwzVar.zzwq());
        com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 4, zzwzVar.getActiveInputState());
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 5, (Parcelable) zzwzVar.getApplicationMetadata(), i, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 6, zzwzVar.getStandbyState());
        com.google.android.gms.common.internal.safeparcel.zzc.zzK(parcel, zzdB);
    }

    @Override // android.os.Parcelable.Creator
    /* renamed from: zzdh */
    public zzwz createFromParcel(Parcel parcel) {
        int zzdA = com.google.android.gms.common.internal.safeparcel.zzb.zzdA(parcel);
        double d = 0.0d;
        ApplicationMetadata applicationMetadata = null;
        boolean z = false;
        int i = 0;
        int i2 = 0;
        while (parcel.dataPosition() < zzdA) {
            int zzdz = com.google.android.gms.common.internal.safeparcel.zzb.zzdz(parcel);
            int zzgg = com.google.android.gms.common.internal.safeparcel.zzb.zzgg(zzdz);
            if (zzgg == 2) {
                d = com.google.android.gms.common.internal.safeparcel.zzb.zzn(parcel, zzdz);
            } else if (zzgg == 3) {
                z = com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, zzdz);
            } else if (zzgg == 4) {
                i = com.google.android.gms.common.internal.safeparcel.zzb.zzg(parcel, zzdz);
            } else if (zzgg == 5) {
                applicationMetadata = (ApplicationMetadata) com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, zzdz, ApplicationMetadata.CREATOR);
            } else if (zzgg != 6) {
                com.google.android.gms.common.internal.safeparcel.zzb.zzb(parcel, zzdz);
            } else {
                i2 = com.google.android.gms.common.internal.safeparcel.zzb.zzg(parcel, zzdz);
            }
        }
        if (parcel.dataPosition() == zzdA) {
            return new zzwz(d, z, i, applicationMetadata, i2);
        }
        StringBuilder sb = new StringBuilder(37);
        sb.append("Overread allowed size end=");
        sb.append(zzdA);
        throw new zzb.zza(sb.toString(), parcel);
    }

    @Override // android.os.Parcelable.Creator
    /* renamed from: zzfu */
    public zzwz[] newArray(int i) {
        return new zzwz[i];
    }
}
