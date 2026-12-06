package com.google.android.gms.appdatasearch;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.zzb;

/* loaded from: classes.dex */
public class zzt implements Parcelable.Creator<PhraseAffinityCorpusSpec> {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static void zza(PhraseAffinityCorpusSpec phraseAffinityCorpusSpec, Parcel parcel, int i) {
        int zzdB = com.google.android.gms.common.internal.safeparcel.zzc.zzdB(parcel);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 1, (Parcelable) phraseAffinityCorpusSpec.corpus, i, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zza(parcel, 2, phraseAffinityCorpusSpec.zzagW, false);
        com.google.android.gms.common.internal.safeparcel.zzc.zzK(parcel, zzdB);
    }

    @Override // android.os.Parcelable.Creator
    /* renamed from: zzQ */
    public PhraseAffinityCorpusSpec createFromParcel(Parcel parcel) {
        int zzdA = com.google.android.gms.common.internal.safeparcel.zzb.zzdA(parcel);
        CorpusId corpusId = null;
        Bundle bundle = null;
        while (parcel.dataPosition() < zzdA) {
            int zzdz = com.google.android.gms.common.internal.safeparcel.zzb.zzdz(parcel);
            int zzgg = com.google.android.gms.common.internal.safeparcel.zzb.zzgg(zzdz);
            if (zzgg == 1) {
                corpusId = (CorpusId) com.google.android.gms.common.internal.safeparcel.zzb.zza(parcel, zzdz, CorpusId.CREATOR);
            } else if (zzgg != 2) {
                com.google.android.gms.common.internal.safeparcel.zzb.zzb(parcel, zzdz);
            } else {
                bundle = com.google.android.gms.common.internal.safeparcel.zzb.zzs(parcel, zzdz);
            }
        }
        if (parcel.dataPosition() == zzdA) {
            return new PhraseAffinityCorpusSpec(corpusId, bundle);
        }
        StringBuilder sb = new StringBuilder(37);
        sb.append("Overread allowed size end=");
        sb.append(zzdA);
        throw new zzb.zza(sb.toString(), parcel);
    }

    @Override // android.os.Parcelable.Creator
    /* renamed from: zzaU */
    public PhraseAffinityCorpusSpec[] newArray(int i) {
        return new PhraseAffinityCorpusSpec[i];
    }
}
