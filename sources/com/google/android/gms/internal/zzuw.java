package com.google.android.gms.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.zzb;

/* loaded from: classes.dex */
public class zzuw implements Parcelable.Creator<zzuv> {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static void zza(zzuv zzuvVar, Parcel parcel, int i) {
        int zzdB = com.google.android.gms.common.internal.safeparcel.zzc.zzdB(parcel);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 2, zzuvVar.zzrH());
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 3, zzuvVar.zzrG());
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 4, zzuvVar.zzrF());
        com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 5, zzuvVar.getHumidity());
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 6, zzuvVar.getConditions(), false);
        com.google.android.gms.common.internal.safeparcel.zzc.zzK(parcel, zzdB);
    }

    @Override // android.os.Parcelable.Creator
    /* renamed from: zzcb */
    public zzuv createFromParcel(Parcel parcel) {
        int zzdA = com.google.android.gms.common.internal.safeparcel.zzb.zzdA(parcel);
        int[] iArr = null;
        float f = 0.0f;
        float f2 = 0.0f;
        float f3 = 0.0f;
        int i = 0;
        while (parcel.dataPosition() < zzdA) {
            int zzdz = com.google.android.gms.common.internal.safeparcel.zzb.zzdz(parcel);
            int zzgg = com.google.android.gms.common.internal.safeparcel.zzb.zzgg(zzdz);
            if (zzgg == 2) {
                f = com.google.android.gms.common.internal.safeparcel.zzb.zzl(parcel, zzdz);
            } else if (zzgg == 3) {
                f2 = com.google.android.gms.common.internal.safeparcel.zzb.zzl(parcel, zzdz);
            } else if (zzgg == 4) {
                f3 = com.google.android.gms.common.internal.safeparcel.zzb.zzl(parcel, zzdz);
            } else if (zzgg == 5) {
                i = com.google.android.gms.common.internal.safeparcel.zzb.zzg(parcel, zzdz);
            } else if (zzgg != 6) {
                com.google.android.gms.common.internal.safeparcel.zzb.zzb(parcel, zzdz);
            } else {
                iArr = com.google.android.gms.common.internal.safeparcel.zzb.zzw(parcel, zzdz);
            }
        }
        if (parcel.dataPosition() == zzdA) {
            return new zzuv(f, f2, f3, i, iArr);
        }
        StringBuilder sb = new StringBuilder(37);
        sb.append("Overread allowed size end=");
        sb.append(zzdA);
        throw new zzb.zza(sb.toString(), parcel);
    }

    @Override // android.os.Parcelable.Creator
    /* renamed from: zzdv */
    public zzuv[] newArray(int i) {
        return new zzuv[i];
    }
}
