package com.google.android.gms.search.administration;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.safeparcel.zzb;
import com.google.android.gms.search.administration.zzi;

/* loaded from: classes.dex */
public class zzk implements Parcelable.Creator<zzi.zzb> {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static void zza(zzi.zzb zzbVar, Parcel parcel, int i) {
        int zzdB = com.google.android.gms.common.internal.safeparcel.zzc.zzdB(parcel);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 1, (Parcelable) zzbVar.getStatus(), i, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 2, (Parcelable[]) zzbVar.zzVR(), i, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 3, zzbVar.zzVS());
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 4, (Parcelable[]) zzbVar.zzVT(), i, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zzK(parcel, zzdB);
    }

    @Override // android.os.Parcelable.Creator
    /* renamed from: zzpy */
    public zzi.zzb createFromParcel(Parcel parcel) {
        int zzdA = com.google.android.gms.common.internal.safeparcel.zzb.zzdA(parcel);
        Status status = null;
        zzg[] zzgVarArr = null;
        AppIndexingErrorInfo[] appIndexingErrorInfoArr = null;
        long j = 0;
        while (parcel.dataPosition() < zzdA) {
            int zzdz = com.google.android.gms.common.internal.safeparcel.zzb.zzdz(parcel);
            int zzgg = com.google.android.gms.common.internal.safeparcel.zzb.zzgg(zzdz);
            if (zzgg == 1) {
                status = (Status) com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, zzdz, Status.CREATOR);
            } else if (zzgg == 2) {
                zzgVarArr = (zzg[]) com.google.android.gms.common.internal.safeparcel.zzb.zzb(parcel, zzdz, zzg.CREATOR);
            } else if (zzgg == 3) {
                j = com.google.android.gms.common.internal.safeparcel.zzb.zzi(parcel, zzdz);
            } else if (zzgg != 4) {
                com.google.android.gms.common.internal.safeparcel.zzb.zzb(parcel, zzdz);
            } else {
                appIndexingErrorInfoArr = (AppIndexingErrorInfo[]) com.google.android.gms.common.internal.safeparcel.zzb.zzb(parcel, zzdz, AppIndexingErrorInfo.CREATOR);
            }
        }
        if (parcel.dataPosition() == zzdA) {
            return new zzi.zzb(status, zzgVarArr, j, appIndexingErrorInfoArr);
        }
        StringBuilder sb = new StringBuilder(37);
        sb.append("Overread allowed size end=");
        sb.append(zzdA);
        throw new zzb.zza(sb.toString(), parcel);
    }

    @Override // android.os.Parcelable.Creator
    /* renamed from: zzuF */
    public zzi.zzb[] newArray(int i) {
        return new zzi.zzb[i];
    }
}
