package com.google.android.gms.location.places;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.zzb;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class zzc implements Parcelable.Creator<NearbyAlertFilter> {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static void zza(NearbyAlertFilter nearbyAlertFilter, Parcel parcel, int i) {
        int zzdB = com.google.android.gms.common.internal.safeparcel.zzc.zzdB(parcel);
        com.google.android.gms.common.internal.safeparcel.zzc.zzb(parcel, 1, nearbyAlertFilter.zzbFg, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 2, nearbyAlertFilter.zzbFh, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 3, nearbyAlertFilter.zzbFi, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 4, nearbyAlertFilter.zzbFj, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 5, nearbyAlertFilter.zzbFk);
        com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 1000, nearbyAlertFilter.mVersionCode);
        com.google.android.gms.common.internal.safeparcel.zzc.zzK(parcel, zzdB);
    }

    @Override // android.os.Parcelable.Creator
    /* renamed from: zzkg */
    public NearbyAlertFilter createFromParcel(Parcel parcel) {
        int zzdA = com.google.android.gms.common.internal.safeparcel.zzb.zzdA(parcel);
        ArrayList<String> arrayList = null;
        ArrayList<Integer> arrayList2 = null;
        ArrayList arrayList3 = null;
        String str = null;
        int i = 0;
        boolean z = false;
        while (parcel.dataPosition() < zzdA) {
            int zzdz = com.google.android.gms.common.internal.safeparcel.zzb.zzdz(parcel);
            int zzgg = com.google.android.gms.common.internal.safeparcel.zzb.zzgg(zzdz);
            if (zzgg == 1) {
                arrayList = com.google.android.gms.common.internal.safeparcel.zzb.zzF(parcel, zzdz);
            } else if (zzgg == 2) {
                arrayList2 = com.google.android.gms.common.internal.safeparcel.zzb.zzD(parcel, zzdz);
            } else if (zzgg == 3) {
                arrayList3 = com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, zzdz, UserDataType.CREATOR);
            } else if (zzgg == 4) {
                str = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, zzdz);
            } else if (zzgg == 5) {
                z = com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, zzdz);
            } else if (zzgg != 1000) {
                com.google.android.gms.common.internal.safeparcel.zzb.zzb(parcel, zzdz);
            } else {
                i = com.google.android.gms.common.internal.safeparcel.zzb.zzg(parcel, zzdz);
            }
        }
        if (parcel.dataPosition() == zzdA) {
            return new NearbyAlertFilter(i, arrayList, arrayList2, arrayList3, str, z);
        }
        StringBuilder sb = new StringBuilder(37);
        sb.append("Overread allowed size end=");
        sb.append(zzdA);
        throw new zzb.zza(sb.toString(), parcel);
    }

    @Override // android.os.Parcelable.Creator
    /* renamed from: zzov */
    public NearbyAlertFilter[] newArray(int i) {
        return new NearbyAlertFilter[i];
    }
}
