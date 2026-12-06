package com.google.android.gms.appdatasearch;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes.dex */
public class PhraseAffinityCorpusSpec extends com.google.android.gms.common.internal.safeparcel.zza {
    public static final Parcelable.Creator<PhraseAffinityCorpusSpec> CREATOR = new zzt();
    public final CorpusId corpus;
    final Bundle zzagW;

    /* JADX INFO: Access modifiers changed from: package-private */
    public PhraseAffinityCorpusSpec(CorpusId corpusId, Bundle bundle) {
        this.corpus = corpusId;
        this.zzagW = bundle;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        zzt.zza(this, parcel, i);
    }
}
