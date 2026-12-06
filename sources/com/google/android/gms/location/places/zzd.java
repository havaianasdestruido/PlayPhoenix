package com.google.android.gms.location.places;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.zzb;

/* loaded from: classes.dex */
public class zzd implements Parcelable.Creator<NearbyAlertRequest> {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static void zza(NearbyAlertRequest nearbyAlertRequest, Parcel parcel, int i) {
        int zzdB = com.google.android.gms.common.internal.safeparcel.zzc.zzdB(parcel);
        com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 1, nearbyAlertRequest.getTransitionTypes());
        com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 2, nearbyAlertRequest.getLoiteringTimeMillis());
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 3, (Parcelable) nearbyAlertRequest.getFilter(), i, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 4, (Parcelable) nearbyAlertRequest.getNearbyAlertFilter(), i, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 5, nearbyAlertRequest.isDebugInfoRequested());
        com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 6, nearbyAlertRequest.getRadiusType());
        com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 7, nearbyAlertRequest.getPriority());
        com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 1000, nearbyAlertRequest.getVersionCode());
        com.google.android.gms.common.internal.safeparcel.zzc.zzK(parcel, zzdB);
    }

    @Override // android.os.Parcelable.Creator
    /* renamed from: zzkh */
    public NearbyAlertRequest createFromParcel(Parcel parcel) {
        int zzdA = com.google.android.gms.common.internal.safeparcel.zzb.zzdA(parcel);
        PlaceFilter placeFilter = null;
        NearbyAlertFilter nearbyAlertFilter = null;
        int i = 0;
        int i2 = 0;
        int i3 = -1;
        boolean z = false;
        int i4 = 0;
        int i5 = 110;
        while (parcel.dataPosition() < zzdA) {
            int zzdz = com.google.android.gms.common.internal.safeparcel.zzb.zzdz(parcel);
            int zzgg = com.google.android.gms.common.internal.safeparcel.zzb.zzgg(zzdz);
            if (zzgg != 1000) {
                switch (zzgg) {
                    case 1:
                        i2 = com.google.android.gms.common.internal.safeparcel.zzb.zzg(parcel, zzdz);
                        continue;
                    case 2:
                        i3 = com.google.android.gms.common.internal.safeparcel.zzb.zzg(parcel, zzdz);
                        continue;
                    case 3:
                        placeFilter = (PlaceFilter) com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, zzdz, PlaceFilter.CREATOR);
                        continue;
                    case 4:
                        nearbyAlertFilter = (NearbyAlertFilter) com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, zzdz, NearbyAlertFilter.CREATOR);
                        continue;
                    case 5:
                        z = com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, zzdz);
                        continue;
                    case 6:
                        i4 = com.google.android.gms.common.internal.safeparcel.zzb.zzg(parcel, zzdz);
                        continue;
                    case 7:
                        i5 = com.google.android.gms.common.internal.safeparcel.zzb.zzg(parcel, zzdz);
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
            return new NearbyAlertRequest(i, i2, i3, placeFilter, nearbyAlertFilter, z, i4, i5);
        }
        StringBuilder sb = new StringBuilder(37);
        sb.append("Overread allowed size end=");
        sb.append(zzdA);
        throw new zzb.zza(sb.toString(), parcel);
    }

    @Override // android.os.Parcelable.Creator
    /* renamed from: zzow */
    public NearbyAlertRequest[] newArray(int i) {
        return new NearbyAlertRequest[i];
    }
}
