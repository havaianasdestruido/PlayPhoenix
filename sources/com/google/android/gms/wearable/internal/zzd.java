package com.google.android.gms.wearable.internal;

import android.content.IntentFilter;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.zzb;

/* loaded from: classes.dex */
public class zzd implements Parcelable.Creator<zzc> {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static void zza(zzc zzcVar, Parcel parcel, int i) {
        int zzdB = com.google.android.gms.common.internal.safeparcel.zzc.zzdB(parcel);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 2, zzcVar.zzCp(), false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 3, (Parcelable[]) zzcVar.cR, i, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 4, zzcVar.cS, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 5, zzcVar.cT, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zzK(parcel, zzdB);
    }

    @Override // android.os.Parcelable.Creator
    /* renamed from: zztR */
    public zzc createFromParcel(Parcel parcel) {
        int zzdA = com.google.android.gms.common.internal.safeparcel.zzb.zzdA(parcel);
        IBinder iBinder = null;
        IntentFilter[] intentFilterArr = null;
        String str = null;
        String str2 = null;
        while (parcel.dataPosition() < zzdA) {
            int zzdz = com.google.android.gms.common.internal.safeparcel.zzb.zzdz(parcel);
            int zzgg = com.google.android.gms.common.internal.safeparcel.zzb.zzgg(zzdz);
            if (zzgg == 2) {
                iBinder = com.google.android.gms.common.internal.safeparcel.zzb.zzr(parcel, zzdz);
            } else if (zzgg == 3) {
                intentFilterArr = (IntentFilter[]) com.google.android.gms.common.internal.safeparcel.zzb.zzb(parcel, zzdz, IntentFilter.CREATOR);
            } else if (zzgg == 4) {
                str = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, zzdz);
            } else if (zzgg != 5) {
                com.google.android.gms.common.internal.safeparcel.zzb.zzb(parcel, zzdz);
            } else {
                str2 = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, zzdz);
            }
        }
        if (parcel.dataPosition() == zzdA) {
            return new zzc(iBinder, intentFilterArr, str, str2);
        }
        StringBuilder sb = new StringBuilder(37);
        sb.append("Overread allowed size end=");
        sb.append(zzdA);
        throw new zzb.zza(sb.toString(), parcel);
    }

    @Override // android.os.Parcelable.Creator
    /* renamed from: zzzD */
    public zzc[] newArray(int i) {
        return new zzc[i];
    }
}
