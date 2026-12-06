package com.google.android.gms.appdatasearch;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.zzb;

/* loaded from: classes.dex */
public class zzae implements Parcelable.Creator<StorageStats> {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static void zza(StorageStats storageStats, Parcel parcel, int i) {
        int zzdB = com.google.android.gms.common.internal.safeparcel.zzc.zzdB(parcel);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 1, (Parcelable[]) storageStats.packageStats, i, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 2, storageStats.otherReclaimableBytes);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 3, storageStats.searchDiskUsageBytes);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 4, storageStats.allServicesDiskUsageBytes);
        com.google.android.gms.common.internal.safeparcel.zzc.zzK(parcel, zzdB);
    }

    @Override // android.os.Parcelable.Creator
    /* renamed from: zzab */
    public StorageStats createFromParcel(Parcel parcel) {
        int zzdA = com.google.android.gms.common.internal.safeparcel.zzb.zzdA(parcel);
        long j = 0;
        long j2 = 0;
        long j3 = 0;
        RegisteredPackageInfo[] registeredPackageInfoArr = null;
        while (parcel.dataPosition() < zzdA) {
            int zzdz = com.google.android.gms.common.internal.safeparcel.zzb.zzdz(parcel);
            int zzgg = com.google.android.gms.common.internal.safeparcel.zzb.zzgg(zzdz);
            if (zzgg == 1) {
                registeredPackageInfoArr = (RegisteredPackageInfo[]) com.google.android.gms.common.internal.safeparcel.zzb.zzb(parcel, zzdz, RegisteredPackageInfo.CREATOR);
            } else if (zzgg == 2) {
                j = com.google.android.gms.common.internal.safeparcel.zzb.zzi(parcel, zzdz);
            } else if (zzgg == 3) {
                j2 = com.google.android.gms.common.internal.safeparcel.zzb.zzi(parcel, zzdz);
            } else if (zzgg != 4) {
                com.google.android.gms.common.internal.safeparcel.zzb.zzb(parcel, zzdz);
            } else {
                j3 = com.google.android.gms.common.internal.safeparcel.zzb.zzi(parcel, zzdz);
            }
        }
        if (parcel.dataPosition() == zzdA) {
            return new StorageStats(registeredPackageInfoArr, j, j2, j3);
        }
        StringBuilder sb = new StringBuilder(37);
        sb.append("Overread allowed size end=");
        sb.append(zzdA);
        throw new zzb.zza(sb.toString(), parcel);
    }

    @Override // android.os.Parcelable.Creator
    /* renamed from: zzbk */
    public StorageStats[] newArray(int i) {
        return new StorageStats[i];
    }
}
