package com.google.android.gms.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.zzb;

/* loaded from: classes.dex */
public class zzadb implements Parcelable.Creator<zzada> {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static void zza(zzada zzadaVar, Parcel parcel, int i) {
        int zzdB = com.google.android.gms.common.internal.safeparcel.zzc.zzdB(parcel);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 2, zzadaVar.zzBX(), false);
        com.google.android.gms.common.internal.safeparcel.zzc.zzK(parcel, zzdB);
    }

    @Override // android.os.Parcelable.Creator
    /* renamed from: zzdV */
    public zzada createFromParcel(Parcel parcel) {
        int zzdA = com.google.android.gms.common.internal.safeparcel.zzb.zzdA(parcel);
        byte[] bArr = null;
        while (parcel.dataPosition() < zzdA) {
            int zzdz = com.google.android.gms.common.internal.safeparcel.zzb.zzdz(parcel);
            if (com.google.android.gms.common.internal.safeparcel.zzb.zzgg(zzdz) != 2) {
                com.google.android.gms.common.internal.safeparcel.zzb.zzb(parcel, zzdz);
            } else {
                bArr = com.google.android.gms.common.internal.safeparcel.zzb.zzt(parcel, zzdz);
            }
        }
        if (parcel.dataPosition() == zzdA) {
            return new zzada(bArr);
        }
        StringBuilder sb = new StringBuilder(37);
        sb.append("Overread allowed size end=");
        sb.append(zzdA);
        throw new zzb.zza(sb.toString(), parcel);
    }

    @Override // android.os.Parcelable.Creator
    /* renamed from: zzgN */
    public zzada[] newArray(int i) {
        return new zzada[i];
    }
}
