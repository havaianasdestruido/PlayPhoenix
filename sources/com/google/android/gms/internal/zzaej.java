package com.google.android.gms.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.zzb;

/* loaded from: classes.dex */
public class zzaej implements Parcelable.Creator<zzaei> {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static void zza(zzaei zzaeiVar, Parcel parcel, int i) {
        int zzdB = com.google.android.gms.common.internal.safeparcel.zzc.zzdB(parcel);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 2, zzaeiVar.accountName, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 3, zzaeiVar.packageName, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 4, zzaeiVar.uid);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 5, zzaeiVar.moduleId, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 6, zzaeiVar.zzaXD);
        com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 7, zzaeiVar.zzaXE);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 8, zzaeiVar.zzaXF, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 9, zzaeiVar.zzaXG, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 10, zzaeiVar.zzaXH);
        com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 11, zzaeiVar.pid);
        com.google.android.gms.common.internal.safeparcel.zzc.zzK(parcel, zzdB);
    }

    @Override // android.os.Parcelable.Creator
    /* renamed from: zzef */
    public zzaei createFromParcel(Parcel parcel) {
        int zzdA = com.google.android.gms.common.internal.safeparcel.zzb.zzdA(parcel);
        String str = null;
        String str2 = null;
        String str3 = null;
        String str4 = null;
        String str5 = null;
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        while (parcel.dataPosition() < zzdA) {
            int zzdz = com.google.android.gms.common.internal.safeparcel.zzb.zzdz(parcel);
            switch (com.google.android.gms.common.internal.safeparcel.zzb.zzgg(zzdz)) {
                case 2:
                    str = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, zzdz);
                    break;
                case 3:
                    str2 = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, zzdz);
                    break;
                case 4:
                    i = com.google.android.gms.common.internal.safeparcel.zzb.zzg(parcel, zzdz);
                    break;
                case 5:
                    str3 = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, zzdz);
                    break;
                case 6:
                    i2 = com.google.android.gms.common.internal.safeparcel.zzb.zzg(parcel, zzdz);
                    break;
                case 7:
                    i3 = com.google.android.gms.common.internal.safeparcel.zzb.zzg(parcel, zzdz);
                    break;
                case 8:
                    str4 = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, zzdz);
                    break;
                case 9:
                    str5 = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, zzdz);
                    break;
                case 10:
                    i4 = com.google.android.gms.common.internal.safeparcel.zzb.zzg(parcel, zzdz);
                    break;
                case 11:
                    i5 = com.google.android.gms.common.internal.safeparcel.zzb.zzg(parcel, zzdz);
                    break;
                default:
                    com.google.android.gms.common.internal.safeparcel.zzb.zzb(parcel, zzdz);
                    break;
            }
        }
        if (parcel.dataPosition() == zzdA) {
            return new zzaei(str, str2, i, str3, i2, i3, str4, str5, i4, i5);
        }
        StringBuilder sb = new StringBuilder(37);
        sb.append("Overread allowed size end=");
        sb.append(zzdA);
        throw new zzb.zza(sb.toString(), parcel);
    }

    @Override // android.os.Parcelable.Creator
    /* renamed from: zzgZ */
    public zzaei[] newArray(int i) {
        return new zzaei[i];
    }
}
