package com.google.android.gms.location.reporting;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.zzb;

/* loaded from: classes.dex */
public class zze implements Parcelable.Creator<UploadRequestResult> {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static void zza(UploadRequestResult uploadRequestResult, Parcel parcel, int i) {
        int zzdB = com.google.android.gms.common.internal.safeparcel.zzc.zzdB(parcel);
        com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 2, uploadRequestResult.getResultCode());
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 3, uploadRequestResult.getRequestId());
        com.google.android.gms.common.internal.safeparcel.zzc.zzK(parcel, zzdB);
    }

    @Override // android.os.Parcelable.Creator
    /* renamed from: zzkH */
    public UploadRequestResult createFromParcel(Parcel parcel) {
        int zzdA = com.google.android.gms.common.internal.safeparcel.zzb.zzdA(parcel);
        int i = 0;
        long j = 0;
        while (parcel.dataPosition() < zzdA) {
            int zzdz = com.google.android.gms.common.internal.safeparcel.zzb.zzdz(parcel);
            int zzgg = com.google.android.gms.common.internal.safeparcel.zzb.zzgg(zzdz);
            if (zzgg == 2) {
                i = com.google.android.gms.common.internal.safeparcel.zzb.zzg(parcel, zzdz);
            } else if (zzgg != 3) {
                com.google.android.gms.common.internal.safeparcel.zzb.zzb(parcel, zzdz);
            } else {
                j = com.google.android.gms.common.internal.safeparcel.zzb.zzi(parcel, zzdz);
            }
        }
        if (parcel.dataPosition() == zzdA) {
            return new UploadRequestResult(i, j);
        }
        StringBuilder sb = new StringBuilder(37);
        sb.append("Overread allowed size end=");
        sb.append(zzdA);
        throw new zzb.zza(sb.toString(), parcel);
    }

    @Override // android.os.Parcelable.Creator
    /* renamed from: zzpa */
    public UploadRequestResult[] newArray(int i) {
        return new UploadRequestResult[i];
    }
}
