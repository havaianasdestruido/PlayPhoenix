package com.google.android.gms.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.zzb;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class zzon implements Parcelable.Creator<zzom> {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static void zza(zzom zzomVar, Parcel parcel, int i) {
        int zzdB = com.google.android.gms.common.internal.safeparcel.zzc.zzdB(parcel);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 2, zzomVar.zzVy, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 3, zzomVar.zzVz, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 4, zzomVar.zzVA);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 5, zzomVar.zzVB);
        com.google.android.gms.common.internal.safeparcel.zzc.zzb(parcel, 6, zzomVar.zzVC, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zzK(parcel, zzdB);
    }

    @Override // android.os.Parcelable.Creator
    /* renamed from: zzak */
    public zzom[] newArray(int i) {
        return new zzom[i];
    }

    @Override // android.os.Parcelable.Creator
    /* renamed from: zzv */
    public zzom createFromParcel(Parcel parcel) {
        int zzdA = com.google.android.gms.common.internal.safeparcel.zzb.zzdA(parcel);
        String str = null;
        String str2 = null;
        ArrayList<String> arrayList = null;
        boolean z = false;
        boolean z2 = false;
        while (parcel.dataPosition() < zzdA) {
            int zzdz = com.google.android.gms.common.internal.safeparcel.zzb.zzdz(parcel);
            int zzgg = com.google.android.gms.common.internal.safeparcel.zzb.zzgg(zzdz);
            if (zzgg == 2) {
                str = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, zzdz);
            } else if (zzgg == 3) {
                str2 = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, zzdz);
            } else if (zzgg == 4) {
                z = com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, zzdz);
            } else if (zzgg == 5) {
                z2 = com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, zzdz);
            } else if (zzgg != 6) {
                com.google.android.gms.common.internal.safeparcel.zzb.zzb(parcel, zzdz);
            } else {
                arrayList = com.google.android.gms.common.internal.safeparcel.zzb.zzF(parcel, zzdz);
            }
        }
        if (parcel.dataPosition() == zzdA) {
            return new zzom(str, str2, z, z2, arrayList);
        }
        StringBuilder sb = new StringBuilder(37);
        sb.append("Overread allowed size end=");
        sb.append(zzdA);
        throw new zzb.zza(sb.toString(), parcel);
    }
}
