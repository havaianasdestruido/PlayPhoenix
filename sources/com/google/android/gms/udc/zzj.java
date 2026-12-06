package com.google.android.gms.udc;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.zzb;
import com.google.android.gms.udc.UdcCacheResponse;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class zzj implements Parcelable.Creator<UdcCacheResponse> {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static void zza(UdcCacheResponse udcCacheResponse, Parcel parcel, int i) {
        int zzdB = com.google.android.gms.common.internal.safeparcel.zzc.zzdB(parcel);
        com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 2, udcCacheResponse.getSettings(), false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 3, udcCacheResponse.getConsentableSettings(), false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 4, udcCacheResponse.canMostLikelyStartConsentFlow());
        com.google.android.gms.common.internal.safeparcel.zzc.zzK(parcel, zzdB);
    }

    @Override // android.os.Parcelable.Creator
    /* renamed from: zzrU */
    public UdcCacheResponse createFromParcel(Parcel parcel) {
        int zzdA = com.google.android.gms.common.internal.safeparcel.zzb.zzdA(parcel);
        ArrayList arrayList = null;
        int[] iArr = null;
        boolean z = false;
        while (parcel.dataPosition() < zzdA) {
            int zzdz = com.google.android.gms.common.internal.safeparcel.zzb.zzdz(parcel);
            int zzgg = com.google.android.gms.common.internal.safeparcel.zzb.zzgg(zzdz);
            if (zzgg == 2) {
                arrayList = com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, zzdz, UdcCacheResponse.UdcSetting.CREATOR);
            } else if (zzgg == 3) {
                iArr = com.google.android.gms.common.internal.safeparcel.zzb.zzw(parcel, zzdz);
            } else if (zzgg != 4) {
                com.google.android.gms.common.internal.safeparcel.zzb.zzb(parcel, zzdz);
            } else {
                z = com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, zzdz);
            }
        }
        if (parcel.dataPosition() == zzdA) {
            return new UdcCacheResponse(arrayList, iArr, z);
        }
        StringBuilder sb = new StringBuilder(37);
        sb.append("Overread allowed size end=");
        sb.append(zzdA);
        throw new zzb.zza(sb.toString(), parcel);
    }

    @Override // android.os.Parcelable.Creator
    /* renamed from: zzxw */
    public UdcCacheResponse[] newArray(int i) {
        return new UdcCacheResponse[i];
    }
}
