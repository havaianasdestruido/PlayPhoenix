package com.google.android.gms.auth.firstparty.dataservice;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.zzb;

/* loaded from: classes.dex */
public class zzn implements Parcelable.Creator<GetAndAdvanceOtpCounterResponse> {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static void zza(GetAndAdvanceOtpCounterResponse getAndAdvanceOtpCounterResponse, Parcel parcel, int i) {
        int zzdB = com.google.android.gms.common.internal.safeparcel.zzc.zzdB(parcel);
        com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 1, getAndAdvanceOtpCounterResponse.mVersion);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 2, getAndAdvanceOtpCounterResponse.counter, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zzK(parcel, zzdB);
    }

    @Override // android.os.Parcelable.Creator
    /* renamed from: zzbb */
    public GetAndAdvanceOtpCounterResponse createFromParcel(Parcel parcel) {
        int zzdA = com.google.android.gms.common.internal.safeparcel.zzb.zzdA(parcel);
        int i = 0;
        Long l = null;
        while (parcel.dataPosition() < zzdA) {
            int zzdz = com.google.android.gms.common.internal.safeparcel.zzb.zzdz(parcel);
            int zzgg = com.google.android.gms.common.internal.safeparcel.zzb.zzgg(zzdz);
            if (zzgg == 1) {
                i = com.google.android.gms.common.internal.safeparcel.zzb.zzg(parcel, zzdz);
            } else if (zzgg != 2) {
                com.google.android.gms.common.internal.safeparcel.zzb.zzb(parcel, zzdz);
            } else {
                l = com.google.android.gms.common.internal.safeparcel.zzb.zzj(parcel, zzdz);
            }
        }
        if (parcel.dataPosition() == zzdA) {
            return new GetAndAdvanceOtpCounterResponse(i, l);
        }
        StringBuilder sb = new StringBuilder(37);
        sb.append("Overread allowed size end=");
        sb.append(zzdA);
        throw new zzb.zza(sb.toString(), parcel);
    }

    @Override // android.os.Parcelable.Creator
    /* renamed from: zzcs */
    public GetAndAdvanceOtpCounterResponse[] newArray(int i) {
        return new GetAndAdvanceOtpCounterResponse[i];
    }
}
