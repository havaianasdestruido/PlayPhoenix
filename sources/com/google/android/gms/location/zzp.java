package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.zzb;

/* loaded from: classes.dex */
public class zzp implements Parcelable.Creator<LocationRequest> {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static void zza(LocationRequest locationRequest, Parcel parcel, int i) {
        int zzdB = com.google.android.gms.common.internal.safeparcel.zzc.zzdB(parcel);
        com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 1, locationRequest.mPriority);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 2, locationRequest.zzbDN);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 3, locationRequest.zzbDO);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 4, locationRequest.zzbmG);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 5, locationRequest.zzbDn);
        com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 6, locationRequest.zzbDP);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 7, locationRequest.zzbDQ);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 8, locationRequest.zzbDR);
        com.google.android.gms.common.internal.safeparcel.zzc.zzK(parcel, zzdB);
    }

    @Override // android.os.Parcelable.Creator
    /* renamed from: zzjP */
    public LocationRequest createFromParcel(Parcel parcel) {
        int zzdA = com.google.android.gms.common.internal.safeparcel.zzb.zzdA(parcel);
        long j = 3600000;
        long j2 = 600000;
        long j3 = Long.MAX_VALUE;
        long j4 = 0;
        int i = 102;
        boolean z = false;
        int i2 = Integer.MAX_VALUE;
        float f = 0.0f;
        while (parcel.dataPosition() < zzdA) {
            int zzdz = com.google.android.gms.common.internal.safeparcel.zzb.zzdz(parcel);
            switch (com.google.android.gms.common.internal.safeparcel.zzb.zzgg(zzdz)) {
                case 1:
                    i = com.google.android.gms.common.internal.safeparcel.zzb.zzg(parcel, zzdz);
                    break;
                case 2:
                    j = com.google.android.gms.common.internal.safeparcel.zzb.zzi(parcel, zzdz);
                    break;
                case 3:
                    j2 = com.google.android.gms.common.internal.safeparcel.zzb.zzi(parcel, zzdz);
                    break;
                case 4:
                    z = com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, zzdz);
                    break;
                case 5:
                    j3 = com.google.android.gms.common.internal.safeparcel.zzb.zzi(parcel, zzdz);
                    break;
                case 6:
                    i2 = com.google.android.gms.common.internal.safeparcel.zzb.zzg(parcel, zzdz);
                    break;
                case 7:
                    f = com.google.android.gms.common.internal.safeparcel.zzb.zzl(parcel, zzdz);
                    break;
                case 8:
                    j4 = com.google.android.gms.common.internal.safeparcel.zzb.zzi(parcel, zzdz);
                    break;
                default:
                    com.google.android.gms.common.internal.safeparcel.zzb.zzb(parcel, zzdz);
                    break;
            }
        }
        if (parcel.dataPosition() == zzdA) {
            return new LocationRequest(i, j, j2, z, j3, i2, f, j4);
        }
        StringBuilder sb = new StringBuilder(37);
        sb.append("Overread allowed size end=");
        sb.append(zzdA);
        throw new zzb.zza(sb.toString(), parcel);
    }

    @Override // android.os.Parcelable.Creator
    /* renamed from: zznX */
    public LocationRequest[] newArray(int i) {
        return new LocationRequest[i];
    }
}
