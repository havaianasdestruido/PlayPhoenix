package com.google.android.gms.location.places.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.zzb;
import com.google.android.gms.common.internal.safeparcel.zzc;

/* loaded from: classes.dex */
public class zzp implements Parcelable.Creator<NearbyLikelihoodEntity> {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static void zza(NearbyLikelihoodEntity nearbyLikelihoodEntity, Parcel parcel, int i) {
        int zzdB = zzc.zzdB(parcel);
        zzc.zza(parcel, 1, (Parcelable) nearbyLikelihoodEntity.zzbGo, i, false);
        zzc.zza(parcel, 2, nearbyLikelihoodEntity.zzbGp);
        zzc.zzc(parcel, 1000, nearbyLikelihoodEntity.mVersionCode);
        zzc.zzK(parcel, zzdB);
    }

    @Override // android.os.Parcelable.Creator
    /* renamed from: zzks */
    public NearbyLikelihoodEntity createFromParcel(Parcel parcel) {
        int zzdA = com.google.android.gms.common.internal.safeparcel.zzb.zzdA(parcel);
        int i = 0;
        PlaceEntity placeEntity = null;
        float f = 0.0f;
        while (parcel.dataPosition() < zzdA) {
            int zzdz = com.google.android.gms.common.internal.safeparcel.zzb.zzdz(parcel);
            int zzgg = com.google.android.gms.common.internal.safeparcel.zzb.zzgg(zzdz);
            if (zzgg == 1) {
                placeEntity = (PlaceEntity) com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, zzdz, PlaceEntity.CREATOR);
            } else if (zzgg == 2) {
                f = com.google.android.gms.common.internal.safeparcel.zzb.zzl(parcel, zzdz);
            } else if (zzgg != 1000) {
                com.google.android.gms.common.internal.safeparcel.zzb.zzb(parcel, zzdz);
            } else {
                i = com.google.android.gms.common.internal.safeparcel.zzb.zzg(parcel, zzdz);
            }
        }
        if (parcel.dataPosition() == zzdA) {
            return new NearbyLikelihoodEntity(i, placeEntity, f);
        }
        StringBuilder sb = new StringBuilder(37);
        sb.append("Overread allowed size end=");
        sb.append(zzdA);
        throw new zzb.zza(sb.toString(), parcel);
    }

    @Override // android.os.Parcelable.Creator
    /* renamed from: zzoI */
    public NearbyLikelihoodEntity[] newArray(int i) {
        return new NearbyLikelihoodEntity[i];
    }
}
