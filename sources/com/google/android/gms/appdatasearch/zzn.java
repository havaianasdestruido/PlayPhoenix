package com.google.android.gms.appdatasearch;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.zzb;

/* loaded from: classes.dex */
public class zzn implements Parcelable.Creator<GlobalSearchApplicationInfo> {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static void zza(GlobalSearchApplicationInfo globalSearchApplicationInfo, Parcel parcel, int i) {
        int zzdB = com.google.android.gms.common.internal.safeparcel.zzc.zzdB(parcel);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 1, globalSearchApplicationInfo.packageName, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 2, globalSearchApplicationInfo.labelId);
        com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 3, globalSearchApplicationInfo.settingsDescriptionId);
        com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 4, globalSearchApplicationInfo.iconId);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 5, globalSearchApplicationInfo.defaultIntentAction, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 6, globalSearchApplicationInfo.defaultIntentData, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 7, globalSearchApplicationInfo.defaultIntentActivity, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 8, globalSearchApplicationInfo.sourceName, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zzK(parcel, zzdB);
    }

    @Override // android.os.Parcelable.Creator
    /* renamed from: zzK */
    public GlobalSearchApplicationInfo createFromParcel(Parcel parcel) {
        int zzdA = com.google.android.gms.common.internal.safeparcel.zzb.zzdA(parcel);
        String str = null;
        String str2 = null;
        String str3 = null;
        String str4 = null;
        String str5 = null;
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        while (parcel.dataPosition() < zzdA) {
            int zzdz = com.google.android.gms.common.internal.safeparcel.zzb.zzdz(parcel);
            switch (com.google.android.gms.common.internal.safeparcel.zzb.zzgg(zzdz)) {
                case 1:
                    str = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, zzdz);
                    break;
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
                    str3 = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, zzdz);
                    break;
                case 6:
                    str4 = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, zzdz);
                    break;
                case 7:
                    str5 = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, zzdz);
                    break;
                case 8:
                    str2 = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, zzdz);
                    break;
                default:
                    com.google.android.gms.common.internal.safeparcel.zzb.zzb(parcel, zzdz);
                    break;
            }
        }
        if (parcel.dataPosition() == zzdA) {
            return new GlobalSearchApplicationInfo(str, str2, i, i2, i3, str3, str4, str5);
        }
        StringBuilder sb = new StringBuilder(37);
        sb.append("Overread allowed size end=");
        sb.append(zzdA);
        throw new zzb.zza(sb.toString(), parcel);
    }

    @Override // android.os.Parcelable.Creator
    /* renamed from: zzaO */
    public GlobalSearchApplicationInfo[] newArray(int i) {
        return new GlobalSearchApplicationInfo[i];
    }
}
