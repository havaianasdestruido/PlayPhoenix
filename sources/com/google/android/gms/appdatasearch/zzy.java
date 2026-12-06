package com.google.android.gms.appdatasearch;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.zzb;

/* loaded from: classes.dex */
public class zzy implements Parcelable.Creator<RegisterSectionInfo> {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static void zza(RegisterSectionInfo registerSectionInfo, Parcel parcel, int i) {
        int zzdB = com.google.android.gms.common.internal.safeparcel.zzc.zzdB(parcel);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 1, registerSectionInfo.name, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 2, registerSectionInfo.format, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 3, registerSectionInfo.noIndex);
        com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 4, registerSectionInfo.weight);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 5, registerSectionInfo.indexPrefixes);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 6, registerSectionInfo.subsectionSeparator, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 7, (Parcelable[]) registerSectionInfo.features, i, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 8, registerSectionInfo.zzahm, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 11, registerSectionInfo.schemaOrgProperty, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zzK(parcel, zzdB);
    }

    @Override // android.os.Parcelable.Creator
    /* renamed from: zzV */
    public RegisterSectionInfo createFromParcel(Parcel parcel) {
        int zzdA = com.google.android.gms.common.internal.safeparcel.zzb.zzdA(parcel);
        String str = null;
        String str2 = null;
        String str3 = null;
        Feature[] featureArr = null;
        int[] iArr = null;
        String str4 = null;
        boolean z = false;
        int i = 1;
        boolean z2 = false;
        while (parcel.dataPosition() < zzdA) {
            int zzdz = com.google.android.gms.common.internal.safeparcel.zzb.zzdz(parcel);
            int zzgg = com.google.android.gms.common.internal.safeparcel.zzb.zzgg(zzdz);
            if (zzgg != 11) {
                switch (zzgg) {
                    case 1:
                        str = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, zzdz);
                        continue;
                    case 2:
                        str2 = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, zzdz);
                        continue;
                    case 3:
                        z = com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, zzdz);
                        continue;
                    case 4:
                        i = com.google.android.gms.common.internal.safeparcel.zzb.zzg(parcel, zzdz);
                        continue;
                    case 5:
                        z2 = com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, zzdz);
                        continue;
                    case 6:
                        str3 = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, zzdz);
                        continue;
                    case 7:
                        featureArr = (Feature[]) com.google.android.gms.common.internal.safeparcel.zzb.zzb(parcel, zzdz, Feature.CREATOR);
                        continue;
                    case 8:
                        iArr = com.google.android.gms.common.internal.safeparcel.zzb.zzw(parcel, zzdz);
                        continue;
                    default:
                        com.google.android.gms.common.internal.safeparcel.zzb.zzb(parcel, zzdz);
                        continue;
                }
            } else {
                str4 = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, zzdz);
            }
        }
        if (parcel.dataPosition() == zzdA) {
            return new RegisterSectionInfo(str, str2, z, i, z2, str3, featureArr, iArr, str4);
        }
        StringBuilder sb = new StringBuilder(37);
        sb.append("Overread allowed size end=");
        sb.append(zzdA);
        throw new zzb.zza(sb.toString(), parcel);
    }

    @Override // android.os.Parcelable.Creator
    /* renamed from: zzaZ */
    public RegisterSectionInfo[] newArray(int i) {
        return new RegisterSectionInfo[i];
    }
}
