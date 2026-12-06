package com.google.firebase.appindexing.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.zzb;
import com.google.firebase.appindexing.internal.zza;

/* loaded from: classes2.dex */
public class zzo implements Parcelable.Creator<zza.C0201zza> {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static void zza(zza.C0201zza c0201zza, Parcel parcel, int i) {
        int zzdB = com.google.android.gms.common.internal.safeparcel.zzc.zzdB(parcel);
        com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 1, c0201zza.getEventStatus());
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 2, c0201zza.zzadG());
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 3, c0201zza.zzadH(), false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 4, c0201zza.getAccountName(), false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 5, c0201zza.zzadI(), false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 6, c0201zza.zzadJ());
        com.google.android.gms.common.internal.safeparcel.zzc.zzK(parcel, zzdB);
    }

    @Override // android.os.Parcelable.Creator
    /* renamed from: zzAC */
    public zza.C0201zza[] newArray(int i) {
        return new zza.C0201zza[i];
    }

    @Override // android.os.Parcelable.Creator
    /* renamed from: zzuK */
    public zza.C0201zza createFromParcel(Parcel parcel) {
        int zzdA = com.google.android.gms.common.internal.safeparcel.zzb.zzdA(parcel);
        String str = null;
        String str2 = null;
        byte[] bArr = null;
        int i = 0;
        boolean z = false;
        boolean z2 = false;
        while (parcel.dataPosition() < zzdA) {
            int zzdz = com.google.android.gms.common.internal.safeparcel.zzb.zzdz(parcel);
            switch (com.google.android.gms.common.internal.safeparcel.zzb.zzgg(zzdz)) {
                case 1:
                    i = com.google.android.gms.common.internal.safeparcel.zzb.zzg(parcel, zzdz);
                    break;
                case 2:
                    z = com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, zzdz);
                    break;
                case 3:
                    str = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, zzdz);
                    break;
                case 4:
                    str2 = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, zzdz);
                    break;
                case 5:
                    bArr = com.google.android.gms.common.internal.safeparcel.zzb.zzt(parcel, zzdz);
                    break;
                case 6:
                    z2 = com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, zzdz);
                    break;
                default:
                    com.google.android.gms.common.internal.safeparcel.zzb.zzb(parcel, zzdz);
                    break;
            }
        }
        if (parcel.dataPosition() == zzdA) {
            return new zza.C0201zza(i, z, str, str2, bArr, z2);
        }
        StringBuilder sb = new StringBuilder(37);
        sb.append("Overread allowed size end=");
        sb.append(zzdA);
        throw new zzb.zza(sb.toString(), parcel);
    }
}
