package com.google.android.gms.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.zzb;

/* loaded from: classes.dex */
public class zzft implements Parcelable.Creator<zzfs> {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static void zza(zzfs zzfsVar, Parcel parcel, int i) {
        int zzdB = com.google.android.gms.common.internal.safeparcel.zzc.zzdB(parcel);
        com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 2, zzfsVar.zzBa);
        com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 3, zzfsVar.backgroundColor);
        com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 4, zzfsVar.zzBb);
        com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 5, zzfsVar.zzBc);
        com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 6, zzfsVar.zzBd);
        com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 7, zzfsVar.zzBe);
        com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 8, zzfsVar.zzBf);
        com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 9, zzfsVar.zzBg);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 10, zzfsVar.zzBh, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 11, zzfsVar.zzBi);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 12, zzfsVar.zzBj, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 13, zzfsVar.zzBk);
        com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 14, zzfsVar.zzBl);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 15, zzfsVar.query, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zzK(parcel, zzdB);
    }

    @Override // android.os.Parcelable.Creator
    /* renamed from: zzE */
    public zzfs[] newArray(int i) {
        return new zzfs[i];
    }

    @Override // android.os.Parcelable.Creator
    /* renamed from: zzh */
    public zzfs createFromParcel(Parcel parcel) {
        int zzdA = com.google.android.gms.common.internal.safeparcel.zzb.zzdA(parcel);
        String str = null;
        String str2 = null;
        String str3 = null;
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        int i6 = 0;
        int i7 = 0;
        int i8 = 0;
        int i9 = 0;
        int i10 = 0;
        int i11 = 0;
        while (parcel.dataPosition() < zzdA) {
            int zzdz = com.google.android.gms.common.internal.safeparcel.zzb.zzdz(parcel);
            switch (com.google.android.gms.common.internal.safeparcel.zzb.zzgg(zzdz)) {
                case 2:
                    i = com.google.android.gms.common.internal.safeparcel.zzb.zzg(parcel, zzdz);
                    break;
                case 3:
                    i2 = com.google.android.gms.common.internal.safeparcel.zzb.zzg(parcel, zzdz);
                    break;
                case 4:
                    i3 = com.google.android.gms.common.internal.safeparcel.zzb.zzg(parcel, zzdz);
                    break;
                case 5:
                    i4 = com.google.android.gms.common.internal.safeparcel.zzb.zzg(parcel, zzdz);
                    break;
                case 6:
                    i5 = com.google.android.gms.common.internal.safeparcel.zzb.zzg(parcel, zzdz);
                    break;
                case 7:
                    i6 = com.google.android.gms.common.internal.safeparcel.zzb.zzg(parcel, zzdz);
                    break;
                case 8:
                    i7 = com.google.android.gms.common.internal.safeparcel.zzb.zzg(parcel, zzdz);
                    break;
                case 9:
                    i8 = com.google.android.gms.common.internal.safeparcel.zzb.zzg(parcel, zzdz);
                    break;
                case 10:
                    str = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, zzdz);
                    break;
                case 11:
                    i9 = com.google.android.gms.common.internal.safeparcel.zzb.zzg(parcel, zzdz);
                    break;
                case 12:
                    str2 = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, zzdz);
                    break;
                case 13:
                    i10 = com.google.android.gms.common.internal.safeparcel.zzb.zzg(parcel, zzdz);
                    break;
                case 14:
                    i11 = com.google.android.gms.common.internal.safeparcel.zzb.zzg(parcel, zzdz);
                    break;
                case 15:
                    str3 = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, zzdz);
                    break;
                default:
                    com.google.android.gms.common.internal.safeparcel.zzb.zzb(parcel, zzdz);
                    break;
            }
        }
        if (parcel.dataPosition() == zzdA) {
            return new zzfs(i, i2, i3, i4, i5, i6, i7, i8, str, i9, str2, i10, i11, str3);
        }
        StringBuilder sb = new StringBuilder(37);
        sb.append("Overread allowed size end=");
        sb.append(zzdA);
        throw new zzb.zza(sb.toString(), parcel);
    }
}
