package com.google.android.gms.location.places.personalized;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.zzb;

/* loaded from: classes.dex */
public class zze implements Parcelable.Creator<PlaceAlias> {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static void zza(PlaceAlias placeAlias, Parcel parcel, int i) {
        int zzdB = com.google.android.gms.common.internal.safeparcel.zzc.zzdB(parcel);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 1, placeAlias.getAlias(), false);
        com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 1000, placeAlias.mVersionCode);
        com.google.android.gms.common.internal.safeparcel.zzc.zzK(parcel, zzdB);
    }

    @Override // android.os.Parcelable.Creator
    /* renamed from: zzkB */
    public PlaceAlias createFromParcel(Parcel parcel) {
        int zzdA = zzb.zzdA(parcel);
        int i = 0;
        String str = null;
        while (parcel.dataPosition() < zzdA) {
            int zzdz = zzb.zzdz(parcel);
            int zzgg = zzb.zzgg(zzdz);
            if (zzgg == 1) {
                str = zzb.zzq(parcel, zzdz);
            } else if (zzgg != 1000) {
                zzb.zzb(parcel, zzdz);
            } else {
                i = zzb.zzg(parcel, zzdz);
            }
        }
        if (parcel.dataPosition() == zzdA) {
            return new PlaceAlias(i, str);
        }
        StringBuilder sb = new StringBuilder(37);
        sb.append("Overread allowed size end=");
        sb.append(zzdA);
        throw new zzb.zza(sb.toString(), parcel);
    }

    @Override // android.os.Parcelable.Creator
    /* renamed from: zzoS */
    public PlaceAlias[] newArray(int i) {
        return new PlaceAlias[i];
    }
}
