package com.google.android.gms.ads.internal.overlay;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.zzb;
import com.google.android.gms.internal.zzqc;

/* loaded from: classes.dex */
public class zzg implements Parcelable.Creator<AdOverlayInfoParcel> {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static void zza(AdOverlayInfoParcel adOverlayInfoParcel, Parcel parcel, int i) {
        int zzdB = com.google.android.gms.common.internal.safeparcel.zzc.zzdB(parcel);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 2, (Parcelable) adOverlayInfoParcel.zzNr, i, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 3, adOverlayInfoParcel.zzhW(), false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 4, adOverlayInfoParcel.zzhX(), false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 5, adOverlayInfoParcel.zzhY(), false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 6, adOverlayInfoParcel.zzhZ(), false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 7, adOverlayInfoParcel.zzNw, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 8, adOverlayInfoParcel.zzNx);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 9, adOverlayInfoParcel.zzNy, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 10, adOverlayInfoParcel.zzib(), false);
        com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 11, adOverlayInfoParcel.orientation);
        com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 12, adOverlayInfoParcel.zzNA);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 13, adOverlayInfoParcel.url, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 14, (Parcelable) adOverlayInfoParcel.zzvG, i, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 15, adOverlayInfoParcel.zzia(), false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 16, adOverlayInfoParcel.zzNC, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 17, (Parcelable) adOverlayInfoParcel.zzND, i, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zzK(parcel, zzdB);
    }

    @Override // android.os.Parcelable.Creator
    /* renamed from: zzR */
    public AdOverlayInfoParcel[] newArray(int i) {
        return new AdOverlayInfoParcel[i];
    }

    @Override // android.os.Parcelable.Creator
    /* renamed from: zzl */
    public AdOverlayInfoParcel createFromParcel(Parcel parcel) {
        int zzdA = com.google.android.gms.common.internal.safeparcel.zzb.zzdA(parcel);
        zzc zzcVar = null;
        IBinder iBinder = null;
        IBinder iBinder2 = null;
        IBinder iBinder3 = null;
        IBinder iBinder4 = null;
        String str = null;
        String str2 = null;
        IBinder iBinder5 = null;
        String str3 = null;
        zzqc zzqcVar = null;
        IBinder iBinder6 = null;
        String str4 = null;
        com.google.android.gms.ads.internal.zzn zznVar = null;
        boolean z = false;
        int i = 0;
        int i2 = 0;
        while (parcel.dataPosition() < zzdA) {
            int zzdz = com.google.android.gms.common.internal.safeparcel.zzb.zzdz(parcel);
            switch (com.google.android.gms.common.internal.safeparcel.zzb.zzgg(zzdz)) {
                case 2:
                    zzcVar = (zzc) com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, zzdz, zzc.CREATOR);
                    break;
                case 3:
                    iBinder = com.google.android.gms.common.internal.safeparcel.zzb.zzr(parcel, zzdz);
                    break;
                case 4:
                    iBinder2 = com.google.android.gms.common.internal.safeparcel.zzb.zzr(parcel, zzdz);
                    break;
                case 5:
                    iBinder3 = com.google.android.gms.common.internal.safeparcel.zzb.zzr(parcel, zzdz);
                    break;
                case 6:
                    iBinder4 = com.google.android.gms.common.internal.safeparcel.zzb.zzr(parcel, zzdz);
                    break;
                case 7:
                    str = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, zzdz);
                    break;
                case 8:
                    z = com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, zzdz);
                    break;
                case 9:
                    str2 = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, zzdz);
                    break;
                case 10:
                    iBinder5 = com.google.android.gms.common.internal.safeparcel.zzb.zzr(parcel, zzdz);
                    break;
                case 11:
                    i = com.google.android.gms.common.internal.safeparcel.zzb.zzg(parcel, zzdz);
                    break;
                case 12:
                    i2 = com.google.android.gms.common.internal.safeparcel.zzb.zzg(parcel, zzdz);
                    break;
                case 13:
                    str3 = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, zzdz);
                    break;
                case 14:
                    zzqcVar = (zzqc) com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, zzdz, zzqc.CREATOR);
                    break;
                case 15:
                    iBinder6 = com.google.android.gms.common.internal.safeparcel.zzb.zzr(parcel, zzdz);
                    break;
                case 16:
                    str4 = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, zzdz);
                    break;
                case 17:
                    zznVar = (com.google.android.gms.ads.internal.zzn) com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, zzdz, com.google.android.gms.ads.internal.zzn.CREATOR);
                    break;
                default:
                    com.google.android.gms.common.internal.safeparcel.zzb.zzb(parcel, zzdz);
                    break;
            }
        }
        if (parcel.dataPosition() == zzdA) {
            return new AdOverlayInfoParcel(zzcVar, iBinder, iBinder2, iBinder3, iBinder4, str, z, str2, iBinder5, i, i2, str3, zzqcVar, iBinder6, str4, zznVar);
        }
        StringBuilder sb = new StringBuilder(37);
        sb.append("Overread allowed size end=");
        sb.append(zzdA);
        throw new zzb.zza(sb.toString(), parcel);
    }
}
