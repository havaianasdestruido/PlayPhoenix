package com.google.android.gms.cast.firstparty;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.zzb;

/* loaded from: classes.dex */
public class zzc implements Parcelable.Creator<WifiRequestInfo> {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static void zza(WifiRequestInfo wifiRequestInfo, Parcel parcel, int i) {
        int zzdB = com.google.android.gms.common.internal.safeparcel.zzc.zzdB(parcel);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 2, wifiRequestInfo.getSsid(), false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 3, wifiRequestInfo.getBssid(), false);
        com.google.android.gms.common.internal.safeparcel.zzc.zzK(parcel, zzdB);
    }

    @Override // android.os.Parcelable.Creator
    /* renamed from: zzdb */
    public WifiRequestInfo createFromParcel(Parcel parcel) {
        int zzdA = zzb.zzdA(parcel);
        String str = null;
        String str2 = null;
        while (parcel.dataPosition() < zzdA) {
            int zzdz = zzb.zzdz(parcel);
            int zzgg = zzb.zzgg(zzdz);
            if (zzgg == 2) {
                str = zzb.zzq(parcel, zzdz);
            } else if (zzgg != 3) {
                zzb.zzb(parcel, zzdz);
            } else {
                str2 = zzb.zzq(parcel, zzdz);
            }
        }
        if (parcel.dataPosition() == zzdA) {
            return new WifiRequestInfo(str, str2);
        }
        StringBuilder sb = new StringBuilder(37);
        sb.append("Overread allowed size end=");
        sb.append(zzdA);
        throw new zzb.zza(sb.toString(), parcel);
    }

    @Override // android.os.Parcelable.Creator
    /* renamed from: zzfc */
    public WifiRequestInfo[] newArray(int i) {
        return new WifiRequestInfo[i];
    }
}
