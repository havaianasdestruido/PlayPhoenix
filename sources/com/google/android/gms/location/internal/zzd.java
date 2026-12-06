package com.google.android.gms.location.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.zzb;

/* loaded from: classes.dex */
public class zzd implements Parcelable.Creator<zzc> {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static void zza(zzc zzcVar, Parcel parcel, int i) {
        int zzdB = com.google.android.gms.common.internal.safeparcel.zzc.zzdB(parcel);
        com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 1, zzcVar.uid);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 2, zzcVar.packageName, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zzK(parcel, zzdB);
    }

    @Override // android.os.Parcelable.Creator
    /* renamed from: zzjY */
    public zzc createFromParcel(Parcel parcel) {
        int zzdA = zzb.zzdA(parcel);
        int i = 0;
        String str = null;
        while (parcel.dataPosition() < zzdA) {
            int zzdz = zzb.zzdz(parcel);
            int zzgg = zzb.zzgg(zzdz);
            if (zzgg == 1) {
                i = zzb.zzg(parcel, zzdz);
            } else if (zzgg != 2) {
                zzb.zzb(parcel, zzdz);
            } else {
                str = zzb.zzq(parcel, zzdz);
            }
        }
        if (parcel.dataPosition() == zzdA) {
            return new zzc(i, str);
        }
        StringBuilder sb = new StringBuilder(37);
        sb.append("Overread allowed size end=");
        sb.append(zzdA);
        throw new zzb.zza(sb.toString(), parcel);
    }

    @Override // android.os.Parcelable.Creator
    /* renamed from: zzoj */
    public zzc[] newArray(int i) {
        return new zzc[i];
    }
}
