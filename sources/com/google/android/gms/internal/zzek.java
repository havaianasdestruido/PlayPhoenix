package com.google.android.gms.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.zzb;

/* loaded from: classes.dex */
public class zzek implements Parcelable.Creator<zzej> {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static void zza(zzej zzejVar, Parcel parcel, int i) {
        int zzdB = com.google.android.gms.common.internal.safeparcel.zzc.zzdB(parcel);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 2, zzejVar.zzzR, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 3, zzejVar.height);
        com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 4, zzejVar.heightPixels);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 5, zzejVar.zzzS);
        com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 6, zzejVar.width);
        com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 7, zzejVar.widthPixels);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 8, (Parcelable[]) zzejVar.zzzT, i, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 9, zzejVar.zzzU);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 10, zzejVar.zzzV);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 11, zzejVar.zzzW);
        com.google.android.gms.common.internal.safeparcel.zzc.zzK(parcel, zzdB);
    }

    @Override // android.os.Parcelable.Creator
    /* renamed from: zzA */
    public zzej[] newArray(int i) {
        return new zzej[i];
    }

    @Override // android.os.Parcelable.Creator
    /* renamed from: zzf */
    public zzej createFromParcel(Parcel parcel) {
        int zzdA = com.google.android.gms.common.internal.safeparcel.zzb.zzdA(parcel);
        String str = null;
        zzej[] zzejVarArr = null;
        int i = 0;
        int i2 = 0;
        boolean z = false;
        int i3 = 0;
        int i4 = 0;
        boolean z2 = false;
        boolean z3 = false;
        boolean z4 = false;
        while (parcel.dataPosition() < zzdA) {
            int zzdz = com.google.android.gms.common.internal.safeparcel.zzb.zzdz(parcel);
            switch (com.google.android.gms.common.internal.safeparcel.zzb.zzgg(zzdz)) {
                case 2:
                    str = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, zzdz);
                    break;
                case 3:
                    i = com.google.android.gms.common.internal.safeparcel.zzb.zzg(parcel, zzdz);
                    break;
                case 4:
                    i2 = com.google.android.gms.common.internal.safeparcel.zzb.zzg(parcel, zzdz);
                    break;
                case 5:
                    z = com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, zzdz);
                    break;
                case 6:
                    i3 = com.google.android.gms.common.internal.safeparcel.zzb.zzg(parcel, zzdz);
                    break;
                case 7:
                    i4 = com.google.android.gms.common.internal.safeparcel.zzb.zzg(parcel, zzdz);
                    break;
                case 8:
                    zzejVarArr = (zzej[]) com.google.android.gms.common.internal.safeparcel.zzb.zzb(parcel, zzdz, zzej.CREATOR);
                    break;
                case 9:
                    z2 = com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, zzdz);
                    break;
                case 10:
                    z3 = com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, zzdz);
                    break;
                case 11:
                    z4 = com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, zzdz);
                    break;
                default:
                    com.google.android.gms.common.internal.safeparcel.zzb.zzb(parcel, zzdz);
                    break;
            }
        }
        if (parcel.dataPosition() == zzdA) {
            return new zzej(str, i, i2, z, i3, i4, zzejVarArr, z2, z3, z4);
        }
        StringBuilder sb = new StringBuilder(37);
        sb.append("Overread allowed size end=");
        sb.append(zzdA);
        throw new zzb.zza(sb.toString(), parcel);
    }
}
