package com.google.android.gms.udc;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.zzb;
import com.google.android.gms.udc.UdcCacheResponse;

/* loaded from: classes.dex */
public class zzk implements Parcelable.Creator<UdcCacheResponse.UdcSetting> {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static void zza(UdcCacheResponse.UdcSetting udcSetting, Parcel parcel, int i) {
        int zzdB = com.google.android.gms.common.internal.safeparcel.zzc.zzdB(parcel);
        com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 2, udcSetting.getSettingId());
        com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 3, udcSetting.getSettingValue());
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 4, (Parcelable) udcSetting.getSettingAvailability(), i, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zzK(parcel, zzdB);
    }

    @Override // android.os.Parcelable.Creator
    /* renamed from: zzrV */
    public UdcCacheResponse.UdcSetting createFromParcel(Parcel parcel) {
        int zzdA = com.google.android.gms.common.internal.safeparcel.zzb.zzdA(parcel);
        int i = 0;
        UdcCacheResponse.SettingAvailability settingAvailability = null;
        int i2 = 0;
        while (parcel.dataPosition() < zzdA) {
            int zzdz = com.google.android.gms.common.internal.safeparcel.zzb.zzdz(parcel);
            int zzgg = com.google.android.gms.common.internal.safeparcel.zzb.zzgg(zzdz);
            if (zzgg == 2) {
                i = com.google.android.gms.common.internal.safeparcel.zzb.zzg(parcel, zzdz);
            } else if (zzgg == 3) {
                i2 = com.google.android.gms.common.internal.safeparcel.zzb.zzg(parcel, zzdz);
            } else if (zzgg != 4) {
                com.google.android.gms.common.internal.safeparcel.zzb.zzb(parcel, zzdz);
            } else {
                settingAvailability = (UdcCacheResponse.SettingAvailability) com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, zzdz, UdcCacheResponse.SettingAvailability.CREATOR);
            }
        }
        if (parcel.dataPosition() == zzdA) {
            return new UdcCacheResponse.UdcSetting(i, i2, settingAvailability);
        }
        StringBuilder sb = new StringBuilder(37);
        sb.append("Overread allowed size end=");
        sb.append(zzdA);
        throw new zzb.zza(sb.toString(), parcel);
    }

    @Override // android.os.Parcelable.Creator
    /* renamed from: zzxx */
    public UdcCacheResponse.UdcSetting[] newArray(int i) {
        return new UdcCacheResponse.UdcSetting[i];
    }
}
