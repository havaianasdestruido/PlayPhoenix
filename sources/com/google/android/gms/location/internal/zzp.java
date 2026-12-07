package com.google.android.gms.location.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.zzb;
import com.google.android.gms.location.LocationRequest;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class zzp implements Parcelable.Creator<zzo> {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static void zza(zzo zzoVar, Parcel parcel, int i) {
        int zzdB = com.google.android.gms.common.internal.safeparcel.zzc.zzdB(parcel);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 1, (Parcelable) zzoVar.zzbmE, i, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 5, zzoVar.zzbDa, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 6, zzoVar.mTag, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 7, zzoVar.zzbEN);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 8, zzoVar.zzbEO);
        com.google.android.gms.common.internal.safeparcel.zzc.zzK(parcel, zzdB);
    }

    @Override // android.os.Parcelable.Creator
    /* renamed from: zzka */
    public zzo createFromParcel(Parcel parcel) {
        int zzdA = zzb.zzdA(parcel);
        java.util.List<zzc> arrayList = zzo.zzbEM;
        LocationRequest locationRequest = null;
        String str = null;
        boolean z = false;
        boolean z2 = false;
        while (parcel.dataPosition() < zzdA) {
            int zzdz = zzb.zzdz(parcel);
            int zzgg = zzb.zzgg(zzdz);
            if (zzgg == 1) {
                locationRequest = (LocationRequest) zzb.zza(parcel, zzdz, LocationRequest.CREATOR);
            } else if (zzgg == 5) {
                arrayList = zzb.zzc(parcel, zzdz, zzc.CREATOR);
            } else if (zzgg == 6) {
                str = zzb.zzq(parcel, zzdz);
            } else if (zzgg == 7) {
                z = zzb.zzc(parcel, zzdz);
            } else if (zzgg != 8) {
                zzb.zzb(parcel, zzdz);
            } else {
                z2 = zzb.zzc(parcel, zzdz);
            }
        }
        if (parcel.dataPosition() == zzdA) {
            return new zzo(locationRequest, arrayList, str, z, z2);
        }
        StringBuilder sb = new StringBuilder(37);
        sb.append("Overread allowed size end=");
        sb.append(zzdA);
        throw new zzb.zza(sb.toString(), parcel);
    }

    @Override // android.os.Parcelable.Creator
    /* renamed from: zzom */
    public zzo[] newArray(int i) {
        return new zzo[i];
    }
}
