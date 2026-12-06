package com.google.android.gms.people.protomodel;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.zzb;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class zzk implements Parcelable.Creator<zzl> {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static void zza(zzl zzlVar, Parcel parcel, int i) {
        int zzdB = com.google.android.gms.common.internal.safeparcel.zzc.zzdB(parcel);
        com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 1, zzlVar.mVersionCode);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 2, zzlVar.zzSv(), false);
        com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 4, zzlVar.zzSw(), false);
        com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 5, zzlVar.zzSx(), false);
        com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 9, zzlVar.zzSy(), false);
        com.google.android.gms.common.internal.safeparcel.zzc.zzK(parcel, zzdB);
    }

    @Override // android.os.Parcelable.Creator
    /* renamed from: zznj */
    public zzl createFromParcel(Parcel parcel) {
        int zzdA = com.google.android.gms.common.internal.safeparcel.zzb.zzdA(parcel);
        String str = null;
        ArrayList arrayList = null;
        ArrayList arrayList2 = null;
        ArrayList arrayList3 = null;
        int i = 0;
        while (parcel.dataPosition() < zzdA) {
            int zzdz = com.google.android.gms.common.internal.safeparcel.zzb.zzdz(parcel);
            int zzgg = com.google.android.gms.common.internal.safeparcel.zzb.zzgg(zzdz);
            if (zzgg == 1) {
                i = com.google.android.gms.common.internal.safeparcel.zzb.zzg(parcel, zzdz);
            } else if (zzgg == 2) {
                str = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, zzdz);
            } else if (zzgg == 4) {
                arrayList = com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, zzdz, zzi.CREATOR);
            } else if (zzgg == 5) {
                arrayList2 = com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, zzdz, zzr.CREATOR);
            } else if (zzgg != 9) {
                com.google.android.gms.common.internal.safeparcel.zzb.zzb(parcel, zzdz);
            } else {
                arrayList3 = com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, zzdz, zze.CREATOR);
            }
        }
        if (parcel.dataPosition() == zzdA) {
            return new zzl(i, str, arrayList, arrayList2, arrayList3);
        }
        StringBuilder sb = new StringBuilder(37);
        sb.append("Overread allowed size end=");
        sb.append(zzdA);
        throw new zzb.zza(sb.toString(), parcel);
    }

    @Override // android.os.Parcelable.Creator
    /* renamed from: zzsi */
    public zzl[] newArray(int i) {
        return new zzl[i];
    }
}
