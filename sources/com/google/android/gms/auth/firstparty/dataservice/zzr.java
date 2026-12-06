package com.google.android.gms.auth.firstparty.dataservice;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.zzb;

/* loaded from: classes.dex */
public class zzr implements Parcelable.Creator<GplusInfoResponse> {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static void zza(GplusInfoResponse gplusInfoResponse, Parcel parcel, int i) {
        int zzdB = com.google.android.gms.common.internal.safeparcel.zzc.zzdB(parcel);
        com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 1, gplusInfoResponse.version);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 2, gplusInfoResponse.zzanY);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 3, gplusInfoResponse.firstName, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 4, gplusInfoResponse.lastName, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 5, gplusInfoResponse.zzanZ, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 6, gplusInfoResponse.zzaoa);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 7, gplusInfoResponse.zzaob);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 8, gplusInfoResponse.zzaoc, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 9, gplusInfoResponse.zzanW, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 10, gplusInfoResponse.zzaod, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zzK(parcel, zzdB);
    }

    @Override // android.os.Parcelable.Creator
    /* renamed from: zzbf */
    public GplusInfoResponse createFromParcel(Parcel parcel) {
        int zzdA = com.google.android.gms.common.internal.safeparcel.zzb.zzdA(parcel);
        String str = null;
        String str2 = null;
        String str3 = null;
        String str4 = null;
        String str5 = null;
        String str6 = null;
        int i = 0;
        boolean z = false;
        boolean z2 = false;
        boolean z3 = false;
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
                    str3 = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, zzdz);
                    break;
                case 6:
                    z2 = com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, zzdz);
                    break;
                case 7:
                    z3 = com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, zzdz);
                    break;
                case 8:
                    str4 = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, zzdz);
                    break;
                case 9:
                    str5 = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, zzdz);
                    break;
                case 10:
                    str6 = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, zzdz);
                    break;
                default:
                    com.google.android.gms.common.internal.safeparcel.zzb.zzb(parcel, zzdz);
                    break;
            }
        }
        if (parcel.dataPosition() == zzdA) {
            return new GplusInfoResponse(i, z, str, str2, str3, z2, z3, str4, str5, str6);
        }
        StringBuilder sb = new StringBuilder(37);
        sb.append("Overread allowed size end=");
        sb.append(zzdA);
        throw new zzb.zza(sb.toString(), parcel);
    }

    @Override // android.os.Parcelable.Creator
    /* renamed from: zzcw */
    public GplusInfoResponse[] newArray(int i) {
        return new GplusInfoResponse[i];
    }
}
