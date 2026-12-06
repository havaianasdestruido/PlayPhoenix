package com.google.android.gms.search.global;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.zzb;
import com.google.android.gms.search.global.GetPendingExperimentIdsCall;

/* loaded from: classes.dex */
public class zzg implements Parcelable.Creator<GetPendingExperimentIdsCall.Request> {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static void zza(GetPendingExperimentIdsCall.Request request, Parcel parcel, int i) {
        com.google.android.gms.common.internal.safeparcel.zzc.zzK(parcel, com.google.android.gms.common.internal.safeparcel.zzc.zzdB(parcel));
    }

    @Override // android.os.Parcelable.Creator
    /* renamed from: zzpY */
    public GetPendingExperimentIdsCall.Request createFromParcel(Parcel parcel) {
        int zzdA = com.google.android.gms.common.internal.safeparcel.zzb.zzdA(parcel);
        while (parcel.dataPosition() < zzdA) {
            com.google.android.gms.common.internal.safeparcel.zzb.zzb(parcel, com.google.android.gms.common.internal.safeparcel.zzb.zzdz(parcel));
        }
        if (parcel.dataPosition() == zzdA) {
            return new GetPendingExperimentIdsCall.Request();
        }
        StringBuilder sb = new StringBuilder(37);
        sb.append("Overread allowed size end=");
        sb.append(zzdA);
        throw new zzb.zza(sb.toString(), parcel);
    }

    @Override // android.os.Parcelable.Creator
    /* renamed from: zzvf */
    public GetPendingExperimentIdsCall.Request[] newArray(int i) {
        return new GetPendingExperimentIdsCall.Request[i];
    }
}
