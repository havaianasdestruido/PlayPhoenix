package com.google.android.gms.location.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.safeparcel.zzb;

/* loaded from: classes.dex */
public class zzg implements Parcelable.Creator<zzf> {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static void zza(zzf zzfVar, Parcel parcel, int i) {
        int zzdB = com.google.android.gms.common.internal.safeparcel.zzc.zzdB(parcel);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 1, (Parcelable) zzfVar.getStatus(), i, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zzK(parcel, zzdB);
    }

    @Override // android.os.Parcelable.Creator
    /* renamed from: zzjZ */
    public zzf createFromParcel(Parcel parcel) {
        int zzdA = zzb.zzdA(parcel);
        Status status = null;
        while (parcel.dataPosition() < zzdA) {
            int zzdz = zzb.zzdz(parcel);
            if (zzb.zzgg(zzdz) != 1) {
                zzb.zzb(parcel, zzdz);
            } else {
                status = (Status) zzb.zza(parcel, zzdz, Status.CREATOR);
            }
        }
        if (parcel.dataPosition() == zzdA) {
            return new zzf(status);
        }
        StringBuilder sb = new StringBuilder(37);
        sb.append("Overread allowed size end=");
        sb.append(zzdA);
        throw new zzb.zza(sb.toString(), parcel);
    }

    @Override // android.os.Parcelable.Creator
    /* renamed from: zzok */
    public zzf[] newArray(int i) {
        return new zzf[i];
    }
}
