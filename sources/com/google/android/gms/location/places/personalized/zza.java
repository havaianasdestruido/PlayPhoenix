package com.google.android.gms.location.places.personalized;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.zzb;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class zza implements Parcelable.Creator<AliasedPlace> {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static void zza(AliasedPlace aliasedPlace, Parcel parcel, int i) {
        int zzdB = com.google.android.gms.common.internal.safeparcel.zzc.zzdB(parcel);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 1, aliasedPlace.getPlaceId(), false);
        com.google.android.gms.common.internal.safeparcel.zzc.zzb(parcel, 2, aliasedPlace.getPlaceAliases(), false);
        com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 1000, aliasedPlace.mVersionCode);
        com.google.android.gms.common.internal.safeparcel.zzc.zzK(parcel, zzdB);
    }

    @Override // android.os.Parcelable.Creator
    /* renamed from: zzkz */
    public AliasedPlace createFromParcel(Parcel parcel) {
        int zzdA = zzb.zzdA(parcel);
        String str = null;
        int i = 0;
        ArrayList<String> arrayList = null;
        while (parcel.dataPosition() < zzdA) {
            int zzdz = zzb.zzdz(parcel);
            int zzgg = zzb.zzgg(zzdz);
            if (zzgg == 1) {
                str = zzb.zzq(parcel, zzdz);
            } else if (zzgg == 2) {
                arrayList = zzb.zzF(parcel, zzdz);
            } else if (zzgg != 1000) {
                zzb.zzb(parcel, zzdz);
            } else {
                i = zzb.zzg(parcel, zzdz);
            }
        }
        if (parcel.dataPosition() == zzdA) {
            return new AliasedPlace(i, str, arrayList);
        }
        StringBuilder sb = new StringBuilder(37);
        sb.append("Overread allowed size end=");
        sb.append(zzdA);
        throw new zzb.zza(sb.toString(), parcel);
    }

    @Override // android.os.Parcelable.Creator
    /* renamed from: zzoQ */
    public AliasedPlace[] newArray(int i) {
        return new AliasedPlace[i];
    }
}
