package com.google.android.gms.appdatasearch;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes.dex */
public class CorpusScoringInfo extends com.google.android.gms.common.internal.safeparcel.zza {
    public static final Parcelable.Creator<CorpusScoringInfo> CREATOR = new zzb();
    public final CorpusId corpus;
    public final int maxResults;
    public final int weight;

    public CorpusScoringInfo(CorpusId corpusId, int i, int i2) {
        this.corpus = corpusId;
        this.weight = i;
        this.maxResults = i2;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        zzb.zza(this, parcel, i);
    }
}
