package com.google.android.gms.cast;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.zzb;

/* loaded from: classes.dex */
public class zzc implements Parcelable.Creator<AdBreakStatus> {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static void zza(AdBreakStatus adBreakStatus, Parcel parcel, int i) {
        int zzdB = com.google.android.gms.common.internal.safeparcel.zzc.zzdB(parcel);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 2, adBreakStatus.getCurrentBreakTimeInMs());
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 3, adBreakStatus.getCurrentBreakClipTimeInMs());
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 4, adBreakStatus.getBreakId(), false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 5, adBreakStatus.getBreakClipId(), false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 6, adBreakStatus.getWhenSkippableInMs());
        com.google.android.gms.common.internal.safeparcel.zzc.zzK(parcel, zzdB);
    }

    @Override // android.os.Parcelable.Creator
    /* renamed from: zzcO */
    public AdBreakStatus createFromParcel(Parcel parcel) {
        int zzdA = com.google.android.gms.common.internal.safeparcel.zzb.zzdA(parcel);
        String str = null;
        String str2 = null;
        long j = 0;
        long j2 = 0;
        long j3 = 0;
        while (parcel.dataPosition() < zzdA) {
            int zzdz = com.google.android.gms.common.internal.safeparcel.zzb.zzdz(parcel);
            int zzgg = com.google.android.gms.common.internal.safeparcel.zzb.zzgg(zzdz);
            if (zzgg == 2) {
                j = com.google.android.gms.common.internal.safeparcel.zzb.zzi(parcel, zzdz);
            } else if (zzgg == 3) {
                j2 = com.google.android.gms.common.internal.safeparcel.zzb.zzi(parcel, zzdz);
            } else if (zzgg == 4) {
                str = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, zzdz);
            } else if (zzgg == 5) {
                str2 = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, zzdz);
            } else if (zzgg != 6) {
                com.google.android.gms.common.internal.safeparcel.zzb.zzb(parcel, zzdz);
            } else {
                j3 = com.google.android.gms.common.internal.safeparcel.zzb.zzi(parcel, zzdz);
            }
        }
        if (parcel.dataPosition() == zzdA) {
            return new AdBreakStatus(j, j2, str, str2, j3);
        }
        StringBuilder sb = new StringBuilder(37);
        sb.append("Overread allowed size end=");
        sb.append(zzdA);
        throw new zzb.zza(sb.toString(), parcel);
    }

    @Override // android.os.Parcelable.Creator
    /* renamed from: zzeM */
    public AdBreakStatus[] newArray(int i) {
        return new AdBreakStatus[i];
    }
}
