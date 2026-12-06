package com.google.android.gms.search.global;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.appdatasearch.Feature;
import com.google.android.gms.common.internal.safeparcel.zzb;
import com.google.android.gms.search.global.GetGlobalSearchSourcesCall;

/* loaded from: classes.dex */
public class zzc implements Parcelable.Creator<GetGlobalSearchSourcesCall.CorpusInfo> {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static void zza(GetGlobalSearchSourcesCall.CorpusInfo corpusInfo, Parcel parcel, int i) {
        int zzdB = com.google.android.gms.common.internal.safeparcel.zzc.zzdB(parcel);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 1, corpusInfo.corpusName, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 2, (Parcelable[]) corpusInfo.features, i, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 3, corpusInfo.isAppHistoryCorpus);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 4, corpusInfo.userHandle, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zzK(parcel, zzdB);
    }

    @Override // android.os.Parcelable.Creator
    /* renamed from: zzpU */
    public GetGlobalSearchSourcesCall.CorpusInfo createFromParcel(Parcel parcel) {
        int zzdA = com.google.android.gms.common.internal.safeparcel.zzb.zzdA(parcel);
        String str = null;
        Feature[] featureArr = null;
        Bundle bundle = null;
        boolean z = false;
        while (parcel.dataPosition() < zzdA) {
            int zzdz = com.google.android.gms.common.internal.safeparcel.zzb.zzdz(parcel);
            int zzgg = com.google.android.gms.common.internal.safeparcel.zzb.zzgg(zzdz);
            if (zzgg == 1) {
                str = com.google.android.gms.common.internal.safeparcel.zzb.zzq(parcel, zzdz);
            } else if (zzgg == 2) {
                featureArr = (Feature[]) com.google.android.gms.common.internal.safeparcel.zzb.zzb(parcel, zzdz, Feature.CREATOR);
            } else if (zzgg == 3) {
                z = com.google.android.gms.common.internal.safeparcel.zzb.zzc(parcel, zzdz);
            } else if (zzgg != 4) {
                com.google.android.gms.common.internal.safeparcel.zzb.zzb(parcel, zzdz);
            } else {
                bundle = com.google.android.gms.common.internal.safeparcel.zzb.zzs(parcel, zzdz);
            }
        }
        if (parcel.dataPosition() == zzdA) {
            return new GetGlobalSearchSourcesCall.CorpusInfo(str, featureArr, z, bundle);
        }
        StringBuilder sb = new StringBuilder(37);
        sb.append("Overread allowed size end=");
        sb.append(zzdA);
        throw new zzb.zza(sb.toString(), parcel);
    }

    @Override // android.os.Parcelable.Creator
    /* renamed from: zzvb */
    public GetGlobalSearchSourcesCall.CorpusInfo[] newArray(int i) {
        return new GetGlobalSearchSourcesCall.CorpusInfo[i];
    }
}
