package com.google.android.gms.udc;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.zzb;
import com.google.android.gms.udc.UdcCacheResponse;

/* loaded from: classes.dex */
public class zze implements Parcelable.Creator<UdcCacheResponse.SettingAvailability> {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static void zza(UdcCacheResponse.SettingAvailability settingAvailability, Parcel parcel, int i) {
        int zzdB = com.google.android.gms.common.internal.safeparcel.zzc.zzdB(parcel);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 2, settingAvailability.canShowValue());
        com.google.android.gms.common.internal.safeparcel.zzc.zzK(parcel, zzdB);
    }

    @Override // android.os.Parcelable.Creator
    /* renamed from: zzrP */
    public UdcCacheResponse.SettingAvailability createFromParcel(Parcel parcel) {
        int zzdA = com.google.android.gms.common.internal.safeparcel.zzb.zzdA(parcel);
        boolean z = false;
        while (parcel.dataPosition() < zzdA) {
            int zzdz = com.google.android.gms.common.internal.safeparcel.zzb.zzdz(parcel);
            if (com.google.android.gms.common.internal.safeparcel.zzb.zzgg(zzdz) != 2) {
                com.google.android.gms.common.internal.safeparcel.zzb.zzb(parcel, zzdz);
            } else {
                z = com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, zzdz);
            }
        }
        if (parcel.dataPosition() == zzdA) {
            return new UdcCacheResponse.SettingAvailability(z);
        }
        StringBuilder sb = new StringBuilder(37);
        sb.append("Overread allowed size end=");
        sb.append(zzdA);
        throw new zzb.zza(sb.toString(), parcel);
    }

    @Override // android.os.Parcelable.Creator
    /* renamed from: zzxr */
    public UdcCacheResponse.SettingAvailability[] newArray(int i) {
        return new UdcCacheResponse.SettingAvailability[i];
    }
}
