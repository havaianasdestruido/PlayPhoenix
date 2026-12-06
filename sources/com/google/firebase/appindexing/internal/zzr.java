package com.google.firebase.appindexing.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.zzb;

/* loaded from: classes2.dex */
public class zzr implements Parcelable.Creator<zzq> {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static void zza(zzq zzqVar, Parcel parcel, int i) {
        int zzdB = com.google.android.gms.common.internal.safeparcel.zzc.zzdB(parcel);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 1, zzqVar.getUrl(), false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 2, zzqVar.zzadQ(), false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 3, zzqVar.zzadR(), false);
        com.google.android.gms.common.internal.safeparcel.zzc.zzK(parcel, zzdB);
    }

    @Override // android.os.Parcelable.Creator
    /* renamed from: zzAE */
    public zzq[] newArray(int i) {
        return new zzq[i];
    }

    @Override // android.os.Parcelable.Creator
    /* renamed from: zzuM */
    public zzq createFromParcel(Parcel parcel) {
        int zzdA = com.google.android.gms.common.internal.safeparcel.zzb.zzdA(parcel);
        String str = null;
        String[] strArr = null;
        String[] strArr2 = null;
        while (parcel.dataPosition() < zzdA) {
            int zzdz = com.google.android.gms.common.internal.safeparcel.zzb.zzdz(parcel);
            int zzgg = com.google.android.gms.common.internal.safeparcel.zzb.zzgg(zzdz);
            if (zzgg == 1) {
                str = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, zzdz);
            } else if (zzgg == 2) {
                strArr = com.google.android.gms.common.internal.safeparcel.zzb.zzC(parcel, zzdz);
            } else if (zzgg != 3) {
                com.google.android.gms.common.internal.safeparcel.zzb.zzb(parcel, zzdz);
            } else {
                strArr2 = com.google.android.gms.common.internal.safeparcel.zzb.zzC(parcel, zzdz);
            }
        }
        if (parcel.dataPosition() == zzdA) {
            return new zzq(str, strArr, strArr2);
        }
        StringBuilder sb = new StringBuilder(37);
        sb.append("Overread allowed size end=");
        sb.append(zzdA);
        throw new zzb.zza(sb.toString(), parcel);
    }
}
