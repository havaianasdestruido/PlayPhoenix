package com.google.android.gms.location.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.zzb;

/* loaded from: classes.dex */
public class zzs implements Parcelable.Creator<NlpTestingRequest> {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static void zza(NlpTestingRequest nlpTestingRequest, Parcel parcel, int i) {
        int zzdB = com.google.android.gms.common.internal.safeparcel.zzc.zzdB(parcel);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 1, nlpTestingRequest.getTriggers());
        com.google.android.gms.common.internal.safeparcel.zzc.zzK(parcel, zzdB);
    }

    @Override // android.os.Parcelable.Creator
    /* renamed from: zzkc */
    public NlpTestingRequest createFromParcel(Parcel parcel) {
        int zzdA = zzb.zzdA(parcel);
        long j = 0;
        while (parcel.dataPosition() < zzdA) {
            int zzdz = zzb.zzdz(parcel);
            if (zzb.zzgg(zzdz) != 1) {
                zzb.zzb(parcel, zzdz);
            } else {
                j = zzb.zzi(parcel, zzdz);
            }
        }
        if (parcel.dataPosition() == zzdA) {
            return new NlpTestingRequest(j);
        }
        StringBuilder sb = new StringBuilder(37);
        sb.append("Overread allowed size end=");
        sb.append(zzdA);
        throw new zzb.zza(sb.toString(), parcel);
    }

    @Override // android.os.Parcelable.Creator
    /* renamed from: zzoo */
    public NlpTestingRequest[] newArray(int i) {
        return new NlpTestingRequest[i];
    }
}
