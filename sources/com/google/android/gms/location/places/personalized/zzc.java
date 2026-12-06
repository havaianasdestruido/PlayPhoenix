package com.google.android.gms.location.places.personalized;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.safeparcel.zzb;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class zzc implements Parcelable.Creator<AliasedPlacesResult> {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static void zza(AliasedPlacesResult aliasedPlacesResult, Parcel parcel, int i) {
        int zzdB = com.google.android.gms.common.internal.safeparcel.zzc.zzdB(parcel);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 1, (Parcelable) aliasedPlacesResult.getStatus(), i, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 2, aliasedPlacesResult.getAliasedPlaces(), false);
        com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 1000, aliasedPlacesResult.mVersionCode);
        com.google.android.gms.common.internal.safeparcel.zzc.zzK(parcel, zzdB);
    }

    @Override // android.os.Parcelable.Creator
    /* renamed from: zzkA */
    public AliasedPlacesResult createFromParcel(Parcel parcel) {
        int zzdA = zzb.zzdA(parcel);
        Status status = null;
        int i = 0;
        ArrayList arrayList = null;
        while (parcel.dataPosition() < zzdA) {
            int zzdz = zzb.zzdz(parcel);
            int zzgg = zzb.zzgg(zzdz);
            if (zzgg == 1) {
                status = (Status) zzb.zza(parcel, zzdz, Status.CREATOR);
            } else if (zzgg == 2) {
                arrayList = zzb.zzc(parcel, zzdz, AliasedPlace.CREATOR);
            } else if (zzgg != 1000) {
                zzb.zzb(parcel, zzdz);
            } else {
                i = zzb.zzg(parcel, zzdz);
            }
        }
        if (parcel.dataPosition() == zzdA) {
            return new AliasedPlacesResult(i, status, arrayList);
        }
        StringBuilder sb = new StringBuilder(37);
        sb.append("Overread allowed size end=");
        sb.append(zzdA);
        throw new zzb.zza(sb.toString(), parcel);
    }

    @Override // android.os.Parcelable.Creator
    /* renamed from: zzoR */
    public AliasedPlacesResult[] newArray(int i) {
        return new AliasedPlacesResult[i];
    }
}
