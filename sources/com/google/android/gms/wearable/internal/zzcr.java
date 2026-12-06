package com.google.android.gms.wearable.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.zzb;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class zzcr implements Parcelable.Creator<StorageInfoResponse> {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static void zza(StorageInfoResponse storageInfoResponse, Parcel parcel, int i) {
        int zzdB = com.google.android.gms.common.internal.safeparcel.zzc.zzdB(parcel);
        com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 2, storageInfoResponse.statusCode);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 3, storageInfoResponse.totalSizeBytes);
        com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 4, storageInfoResponse.packageStorageInfo, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zzK(parcel, zzdB);
    }

    @Override // android.os.Parcelable.Creator
    /* renamed from: zzAo */
    public StorageInfoResponse[] newArray(int i) {
        return new StorageInfoResponse[i];
    }

    @Override // android.os.Parcelable.Creator
    /* renamed from: zzuz */
    public StorageInfoResponse createFromParcel(Parcel parcel) {
        int zzdA = com.google.android.gms.common.internal.safeparcel.zzb.zzdA(parcel);
        int i = 0;
        long j = 0;
        ArrayList arrayList = null;
        while (parcel.dataPosition() < zzdA) {
            int zzdz = com.google.android.gms.common.internal.safeparcel.zzb.zzdz(parcel);
            int zzgg = com.google.android.gms.common.internal.safeparcel.zzb.zzgg(zzdz);
            if (zzgg == 2) {
                i = com.google.android.gms.common.internal.safeparcel.zzb.zzg(parcel, zzdz);
            } else if (zzgg == 3) {
                j = com.google.android.gms.common.internal.safeparcel.zzb.zzi(parcel, zzdz);
            } else if (zzgg != 4) {
                com.google.android.gms.common.internal.safeparcel.zzb.zzb(parcel, zzdz);
            } else {
                arrayList = com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, zzdz, PackageStorageInfo.CREATOR);
            }
        }
        if (parcel.dataPosition() == zzdA) {
            return new StorageInfoResponse(i, j, arrayList);
        }
        StringBuilder sb = new StringBuilder(37);
        sb.append("Overread allowed size end=");
        sb.append(zzdA);
        throw new zzb.zza(sb.toString(), parcel);
    }
}
