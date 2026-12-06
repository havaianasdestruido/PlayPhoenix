package com.google.android.gms.location.places.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.zzb;
import com.google.android.gms.common.internal.safeparcel.zzc;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class zzj implements Parcelable.Creator<zzi> {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static void zza(zzi zziVar, Parcel parcel, int i) {
        int zzdB = zzc.zzdB(parcel);
        zzc.zza(parcel, 1, (Parcelable) zziVar.zzbGo, i, false);
        zzc.zza(parcel, 2, zziVar.zzbGp);
        zzc.zza(parcel, 3, zziVar.zzbGq);
        zzc.zzc(parcel, 4, zziVar.zzbGr);
        zzc.zzb(parcel, 5, zziVar.zzbGs, false);
        zzc.zzc(parcel, 1000, zziVar.mVersionCode);
        zzc.zzK(parcel, zzdB);
    }

    @Override // android.os.Parcelable.Creator
    /* renamed from: zzkr */
    public zzi createFromParcel(Parcel parcel) {
        int zzdA = com.google.android.gms.common.internal.safeparcel.zzb.zzdA(parcel);
        PlaceEntity placeEntity = null;
        ArrayList<String> arrayList = null;
        int i = 0;
        float f = 0.0f;
        float f2 = 0.0f;
        int i2 = 0;
        while (parcel.dataPosition() < zzdA) {
            int zzdz = com.google.android.gms.common.internal.safeparcel.zzb.zzdz(parcel);
            int zzgg = com.google.android.gms.common.internal.safeparcel.zzb.zzgg(zzdz);
            if (zzgg == 1) {
                placeEntity = (PlaceEntity) com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, zzdz, PlaceEntity.CREATOR);
            } else if (zzgg == 2) {
                f = com.google.android.gms.common.internal.safeparcel.zzb.zzl(parcel, zzdz);
            } else if (zzgg == 3) {
                f2 = com.google.android.gms.common.internal.safeparcel.zzb.zzl(parcel, zzdz);
            } else if (zzgg == 4) {
                i2 = com.google.android.gms.common.internal.safeparcel.zzb.zzg(parcel, zzdz);
            } else if (zzgg == 5) {
                arrayList = com.google.android.gms.common.internal.safeparcel.zzb.zzF(parcel, zzdz);
            } else if (zzgg != 1000) {
                com.google.android.gms.common.internal.safeparcel.zzb.zzb(parcel, zzdz);
            } else {
                i = com.google.android.gms.common.internal.safeparcel.zzb.zzg(parcel, zzdz);
            }
        }
        if (parcel.dataPosition() == zzdA) {
            return new zzi(i, placeEntity, f, f2, i2, arrayList);
        }
        StringBuilder sb = new StringBuilder(37);
        sb.append("Overread allowed size end=");
        sb.append(zzdA);
        throw new zzb.zza(sb.toString(), parcel);
    }

    @Override // android.os.Parcelable.Creator
    /* renamed from: zzoH */
    public zzi[] newArray(int i) {
        return new zzi[i];
    }
}
