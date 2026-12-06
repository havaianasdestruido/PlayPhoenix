package com.google.android.gms.wearable.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.zzb;

/* loaded from: classes.dex */
public class zzl implements Parcelable.Creator<zzk> {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static void zza(zzk zzkVar, Parcel parcel, int i) {
        int zzdB = com.google.android.gms.common.internal.safeparcel.zzc.zzdB(parcel);
        com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 2, zzkVar.getId());
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 3, zzkVar.getAppId(), false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 4, zzkVar.getDateTime(), false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 5, zzkVar.getNotificationText(), false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 6, zzkVar.getTitle(), false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 7, zzkVar.getSubtitle(), false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 8, zzkVar.getDisplayName(), false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 9, zzkVar.getEventId());
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 10, zzkVar.getEventFlags());
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 11, zzkVar.getCategoryId());
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 12, zzkVar.getCategoryCount());
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 13, zzkVar.getPackageName(), false);
        com.google.android.gms.common.internal.safeparcel.zzc.zzK(parcel, zzdB);
    }

    @Override // android.os.Parcelable.Creator
    /* renamed from: zztU */
    public zzk createFromParcel(Parcel parcel) {
        int zzdA = com.google.android.gms.common.internal.safeparcel.zzb.zzdA(parcel);
        String str = null;
        String str2 = null;
        String str3 = null;
        String str4 = null;
        String str5 = null;
        String str6 = null;
        String str7 = null;
        int i = 0;
        byte b = 0;
        byte b2 = 0;
        byte b3 = 0;
        byte b4 = 0;
        while (parcel.dataPosition() < zzdA) {
            int zzdz = com.google.android.gms.common.internal.safeparcel.zzb.zzdz(parcel);
            switch (com.google.android.gms.common.internal.safeparcel.zzb.zzgg(zzdz)) {
                case 2:
                    i = com.google.android.gms.common.internal.safeparcel.zzb.zzg(parcel, zzdz);
                    break;
                case 3:
                    str = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, zzdz);
                    break;
                case 4:
                    str2 = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, zzdz);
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
                    str6 = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, zzdz);
                    break;
                case 9:
                    b = com.google.android.gms.common.internal.safeparcel.zzb.zze(parcel, zzdz);
                    break;
                case 10:
                    b2 = com.google.android.gms.common.internal.safeparcel.zzb.zze(parcel, zzdz);
                    break;
                case 11:
                    b3 = com.google.android.gms.common.internal.safeparcel.zzb.zze(parcel, zzdz);
                    break;
                case 12:
                    b4 = com.google.android.gms.common.internal.safeparcel.zzb.zze(parcel, zzdz);
                    break;
                case 13:
                    str7 = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, zzdz);
                    break;
                default:
                    com.google.android.gms.common.internal.safeparcel.zzb.zzb(parcel, zzdz);
                    break;
            }
        }
        if (parcel.dataPosition() == zzdA) {
            return new zzk(i, str, str2, str3, str4, str5, str6, b, b2, b3, b4, str7);
        }
        StringBuilder sb = new StringBuilder(37);
        sb.append("Overread allowed size end=");
        sb.append(zzdA);
        throw new zzb.zza(sb.toString(), parcel);
    }

    @Override // android.os.Parcelable.Creator
    /* renamed from: zzzG */
    public zzk[] newArray(int i) {
        return new zzk[i];
    }
}
