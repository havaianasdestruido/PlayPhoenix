package com.google.android.gms.auth.firstparty.dataservice;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.auth.firstparty.shared.AppDescription;
import com.google.android.gms.common.internal.safeparcel.zzb;

/* loaded from: classes.dex */
public class zzh implements Parcelable.Creator<CheckRealNameRequest> {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static void zza(CheckRealNameRequest checkRealNameRequest, Parcel parcel, int i) {
        int zzdB = com.google.android.gms.common.internal.safeparcel.zzc.zzdB(parcel);
        com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 1, checkRealNameRequest.version);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 2, (Parcelable) checkRealNameRequest.callingAppDescription, i, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 3, checkRealNameRequest.firstName, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 4, checkRealNameRequest.lastName, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zzK(parcel, zzdB);
    }

    @Override // android.os.Parcelable.Creator
    /* renamed from: zzaV */
    public CheckRealNameRequest createFromParcel(Parcel parcel) {
        int zzdA = com.google.android.gms.common.internal.safeparcel.zzb.zzdA(parcel);
        AppDescription appDescription = null;
        int i = 0;
        String str = null;
        String str2 = null;
        while (parcel.dataPosition() < zzdA) {
            int zzdz = com.google.android.gms.common.internal.safeparcel.zzb.zzdz(parcel);
            int zzgg = com.google.android.gms.common.internal.safeparcel.zzb.zzgg(zzdz);
            if (zzgg == 1) {
                i = com.google.android.gms.common.internal.safeparcel.zzb.zzg(parcel, zzdz);
            } else if (zzgg == 2) {
                appDescription = (AppDescription) com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, zzdz, AppDescription.CREATOR);
            } else if (zzgg == 3) {
                str = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, zzdz);
            } else if (zzgg != 4) {
                com.google.android.gms.common.internal.safeparcel.zzb.zzb(parcel, zzdz);
            } else {
                str2 = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, zzdz);
            }
        }
        if (parcel.dataPosition() == zzdA) {
            return new CheckRealNameRequest(i, appDescription, str, str2);
        }
        StringBuilder sb = new StringBuilder(37);
        sb.append("Overread allowed size end=");
        sb.append(zzdA);
        throw new zzb.zza(sb.toString(), parcel);
    }

    @Override // android.os.Parcelable.Creator
    /* renamed from: zzcm */
    public CheckRealNameRequest[] newArray(int i) {
        return new CheckRealNameRequest[i];
    }
}
