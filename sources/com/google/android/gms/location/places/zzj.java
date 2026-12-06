package com.google.android.gms.location.places;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.zzb;

/* loaded from: classes.dex */
public class zzj implements Parcelable.Creator<PlaceRequest> {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static void zza(PlaceRequest placeRequest, Parcel parcel, int i) {
        int zzdB = com.google.android.gms.common.internal.safeparcel.zzc.zzdB(parcel);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 2, (Parcelable) placeRequest.getFilter(), i, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 3, placeRequest.getInterval());
        com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 4, placeRequest.getPriority());
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 5, placeRequest.getExpirationTime());
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 6, placeRequest.shouldReceiveFailures());
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 7, placeRequest.zzKz());
        com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 1000, placeRequest.mVersionCode);
        com.google.android.gms.common.internal.safeparcel.zzc.zzK(parcel, zzdB);
    }

    @Override // android.os.Parcelable.Creator
    /* renamed from: zzkm */
    public PlaceRequest createFromParcel(Parcel parcel) {
        int zzdA = com.google.android.gms.common.internal.safeparcel.zzb.zzdA(parcel);
        PlaceFilter placeFilter = null;
        long j = -1;
        long j2 = Long.MAX_VALUE;
        int i = 0;
        int i2 = -1;
        boolean z = false;
        boolean z2 = false;
        while (parcel.dataPosition() < zzdA) {
            int zzdz = com.google.android.gms.common.internal.safeparcel.zzb.zzdz(parcel);
            int zzgg = com.google.android.gms.common.internal.safeparcel.zzb.zzgg(zzdz);
            if (zzgg != 1000) {
                switch (zzgg) {
                    case 2:
                        placeFilter = (PlaceFilter) com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, zzdz, PlaceFilter.CREATOR);
                        continue;
                    case 3:
                        j = com.google.android.gms.common.internal.safeparcel.zzb.zzi(parcel, zzdz);
                        continue;
                    case 4:
                        i2 = com.google.android.gms.common.internal.safeparcel.zzb.zzg(parcel, zzdz);
                        continue;
                    case 5:
                        j2 = com.google.android.gms.common.internal.safeparcel.zzb.zzi(parcel, zzdz);
                        continue;
                    case 6:
                        z = com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, zzdz);
                        continue;
                    case 7:
                        z2 = com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, zzdz);
                        continue;
                    default:
                        com.google.android.gms.common.internal.safeparcel.zzb.zzb(parcel, zzdz);
                        continue;
                }
            } else {
                i = com.google.android.gms.common.internal.safeparcel.zzb.zzg(parcel, zzdz);
            }
        }
        if (parcel.dataPosition() == zzdA) {
            return new PlaceRequest(i, placeFilter, j, i2, j2, z, z2);
        }
        StringBuilder sb = new StringBuilder(37);
        sb.append("Overread allowed size end=");
        sb.append(zzdA);
        throw new zzb.zza(sb.toString(), parcel);
    }

    @Override // android.os.Parcelable.Creator
    /* renamed from: zzoC */
    public PlaceRequest[] newArray(int i) {
        return new PlaceRequest[i];
    }
}
