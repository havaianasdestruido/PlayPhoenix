package com.google.android.gms.udc;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.zzb;

/* loaded from: classes.dex */
public class zzl implements Parcelable.Creator<UdcSettingDisplayInfoRequest> {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static void zza(UdcSettingDisplayInfoRequest udcSettingDisplayInfoRequest, Parcel parcel, int i) {
        int zzdB = com.google.android.gms.common.internal.safeparcel.zzc.zzdB(parcel);
        com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 2, udcSettingDisplayInfoRequest.getSettingId());
        com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 3, udcSettingDisplayInfoRequest.getProductId());
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 4, udcSettingDisplayInfoRequest.getProductContext(), false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 5, udcSettingDisplayInfoRequest.getAccountId(), false);
        com.google.android.gms.common.internal.safeparcel.zzc.zzK(parcel, zzdB);
    }

    @Override // android.os.Parcelable.Creator
    /* renamed from: zzrW */
    public UdcSettingDisplayInfoRequest createFromParcel(Parcel parcel) {
        int zzdA = com.google.android.gms.common.internal.safeparcel.zzb.zzdA(parcel);
        int i = 0;
        String str = null;
        String str2 = null;
        int i2 = 0;
        while (parcel.dataPosition() < zzdA) {
            int zzdz = com.google.android.gms.common.internal.safeparcel.zzb.zzdz(parcel);
            int zzgg = com.google.android.gms.common.internal.safeparcel.zzb.zzgg(zzdz);
            if (zzgg == 2) {
                i = com.google.android.gms.common.internal.safeparcel.zzb.zzg(parcel, zzdz);
            } else if (zzgg == 3) {
                i2 = com.google.android.gms.common.internal.safeparcel.zzb.zzg(parcel, zzdz);
            } else if (zzgg == 4) {
                str = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, zzdz);
            } else if (zzgg != 5) {
                com.google.android.gms.common.internal.safeparcel.zzb.zzb(parcel, zzdz);
            } else {
                str2 = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, zzdz);
            }
        }
        if (parcel.dataPosition() == zzdA) {
            return new UdcSettingDisplayInfoRequest(i, i2, str, str2);
        }
        StringBuilder sb = new StringBuilder(37);
        sb.append("Overread allowed size end=");
        sb.append(zzdA);
        throw new zzb.zza(sb.toString(), parcel);
    }

    @Override // android.os.Parcelable.Creator
    /* renamed from: zzxy */
    public UdcSettingDisplayInfoRequest[] newArray(int i) {
        return new UdcSettingDisplayInfoRequest[i];
    }
}
