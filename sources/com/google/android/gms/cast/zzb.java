package com.google.android.gms.cast;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.zzb;

/* loaded from: classes.dex */
public class zzb implements Parcelable.Creator<AdBreakInfo> {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static void zza(AdBreakInfo adBreakInfo, Parcel parcel, int i) {
        int zzdB = com.google.android.gms.common.internal.safeparcel.zzc.zzdB(parcel);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 2, adBreakInfo.getPlaybackPositionInMs());
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 3, adBreakInfo.getId(), false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 4, adBreakInfo.getDurationInMs());
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 5, adBreakInfo.isWatched());
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 6, adBreakInfo.getBreakClipIds(), false);
        com.google.android.gms.common.internal.safeparcel.zzc.zzK(parcel, zzdB);
    }

    @Override // android.os.Parcelable.Creator
    /* renamed from: zzcN */
    public AdBreakInfo createFromParcel(Parcel parcel) {
        int zzdA = com.google.android.gms.common.internal.safeparcel.zzb.zzdA(parcel);
        String str = null;
        String[] strArr = null;
        long j = 0;
        long j2 = 0;
        boolean z = false;
        while (parcel.dataPosition() < zzdA) {
            int zzdz = com.google.android.gms.common.internal.safeparcel.zzb.zzdz(parcel);
            int zzgg = com.google.android.gms.common.internal.safeparcel.zzb.zzgg(zzdz);
            if (zzgg == 2) {
                j = com.google.android.gms.common.internal.safeparcel.zzb.zzi(parcel, zzdz);
            } else if (zzgg == 3) {
                str = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, zzdz);
            } else if (zzgg == 4) {
                j2 = com.google.android.gms.common.internal.safeparcel.zzb.zzi(parcel, zzdz);
            } else if (zzgg == 5) {
                z = com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, zzdz);
            } else if (zzgg != 6) {
                com.google.android.gms.common.internal.safeparcel.zzb.zzb(parcel, zzdz);
            } else {
                strArr = com.google.android.gms.common.internal.safeparcel.zzb.zzC(parcel, zzdz);
            }
        }
        if (parcel.dataPosition() == zzdA) {
            return new AdBreakInfo(j, str, j2, z, strArr);
        }
        StringBuilder sb = new StringBuilder(37);
        sb.append("Overread allowed size end=");
        sb.append(zzdA);
        throw new zzb.zza(sb.toString(), parcel);
    }

    @Override // android.os.Parcelable.Creator
    /* renamed from: zzeL */
    public AdBreakInfo[] newArray(int i) {
        return new AdBreakInfo[i];
    }
}
