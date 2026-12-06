package com.google.android.gms.appdatasearch;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes.dex */
public class DocumentId extends com.google.android.gms.common.internal.safeparcel.zza {
    public static final Parcelable.Creator<DocumentId> CREATOR = new zze();
    final String mCorpusName;
    final String mPackageName;
    final String zzagd;

    public DocumentId(String str, String str2, String str3) {
        this.mPackageName = str;
        this.mCorpusName = str2;
        this.zzagd = str3;
    }

    public String toString() {
        return String.format("DocumentId[packageName=%s, corpusName=%s, uri=%s]", this.mPackageName, this.mCorpusName, this.zzagd);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        zze.zza(this, parcel, i);
    }
}
