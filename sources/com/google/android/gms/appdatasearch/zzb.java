package com.google.android.gms.appdatasearch;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.zzb;

/* loaded from: classes.dex */
public class zzb implements Parcelable.Creator<CorpusScoringInfo> {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static void zza(CorpusScoringInfo corpusScoringInfo, Parcel parcel, int i) {
        int zzdB = com.google.android.gms.common.internal.safeparcel.zzc.zzdB(parcel);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 1, (Parcelable) corpusScoringInfo.corpus, i, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 2, corpusScoringInfo.weight);
        com.google.android.gms.common.internal.safeparcel.zzc.zzc(parcel, 3, corpusScoringInfo.maxResults);
        com.google.android.gms.common.internal.safeparcel.zzc.zzK(parcel, zzdB);
    }

    @Override // android.os.Parcelable.Creator
    /* renamed from: zzaD */
    public CorpusScoringInfo[] newArray(int i) {
        return new CorpusScoringInfo[i];
    }

    @Override // android.os.Parcelable.Creator
    /* renamed from: zzz */
    public CorpusScoringInfo createFromParcel(Parcel parcel) {
        int zzdA = com.google.android.gms.common.internal.safeparcel.zzb.zzdA(parcel);
        int i = 0;
        CorpusId corpusId = null;
        int i2 = 0;
        while (parcel.dataPosition() < zzdA) {
            int zzdz = com.google.android.gms.common.internal.safeparcel.zzb.zzdz(parcel);
            int zzgg = com.google.android.gms.common.internal.safeparcel.zzb.zzgg(zzdz);
            if (zzgg == 1) {
                corpusId = (CorpusId) com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, zzdz, CorpusId.CREATOR);
            } else if (zzgg == 2) {
                i = com.google.android.gms.common.internal.safeparcel.zzb.zzg(parcel, zzdz);
            } else if (zzgg != 3) {
                com.google.android.gms.common.internal.safeparcel.zzb.zzb(parcel, zzdz);
            } else {
                i2 = com.google.android.gms.common.internal.safeparcel.zzb.zzg(parcel, zzdz);
            }
        }
        if (parcel.dataPosition() == zzdA) {
            return new CorpusScoringInfo(corpusId, i, i2);
        }
        StringBuilder sb = new StringBuilder(37);
        sb.append("Overread allowed size end=");
        sb.append(zzdA);
        throw new zzb.zza(sb.toString(), parcel);
    }
}
