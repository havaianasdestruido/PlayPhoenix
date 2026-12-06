package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.zzb;

/* loaded from: classes.dex */
public class zzy implements Parcelable.Creator<WifiScan> {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static void zza(WifiScan wifiScan, Parcel parcel, int i) {
        int zzdB = com.google.android.gms.common.internal.safeparcel.zzc.zzdB(parcel);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 1, wifiScan.getElapsedRealtimeMs());
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 2, wifiScan.zzbEl, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zzK(parcel, zzdB);
    }

    @Override // android.os.Parcelable.Creator
    /* renamed from: zzjX */
    public WifiScan createFromParcel(Parcel parcel) {
        int zzdA = com.google.android.gms.common.internal.safeparcel.zzb.zzdA(parcel);
        long[] jArr = WifiScan.zzbEj;
        long j = 0;
        while (parcel.dataPosition() < zzdA) {
            int zzdz = com.google.android.gms.common.internal.safeparcel.zzb.zzdz(parcel);
            int zzgg = com.google.android.gms.common.internal.safeparcel.zzb.zzgg(zzdz);
            if (zzgg == 1) {
                j = com.google.android.gms.common.internal.safeparcel.zzb.zzi(parcel, zzdz);
            } else if (zzgg != 2) {
                com.google.android.gms.common.internal.safeparcel.zzb.zzb(parcel, zzdz);
            } else {
                jArr = com.google.android.gms.common.internal.safeparcel.zzb.zzx(parcel, zzdz);
            }
        }
        if (parcel.dataPosition() == zzdA) {
            return new WifiScan(j, jArr);
        }
        StringBuilder sb = new StringBuilder(37);
        sb.append("Overread allowed size end=");
        sb.append(zzdA);
        throw new zzb.zza(sb.toString(), parcel);
    }

    @Override // android.os.Parcelable.Creator
    /* renamed from: zzoi */
    public WifiScan[] newArray(int i) {
        return new WifiScan[i];
    }
}
