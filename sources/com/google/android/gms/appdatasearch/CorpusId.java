package com.google.android.gms.appdatasearch;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes.dex */
public class CorpusId extends com.google.android.gms.common.internal.safeparcel.zza {
    public static final Parcelable.Creator<CorpusId> CREATOR = new zza();
    public final String corpusName;
    public final String packageName;
    final Bundle userHandle;

    public CorpusId(String str, String str2, Bundle bundle) {
        this.packageName = str;
        this.corpusName = str2;
        this.userHandle = bundle;
    }

    public boolean equals(Object obj) {
        if (obj instanceof CorpusId) {
            CorpusId corpusId = (CorpusId) obj;
            return com.google.android.gms.common.internal.zzaa.equal(this.packageName, corpusId.packageName) && com.google.android.gms.common.internal.zzaa.equal(this.corpusName, corpusId.corpusName) && com.google.android.gms.common.internal.zzaa.equal(this.userHandle, corpusId.userHandle);
        }
        return false;
    }

    public int hashCode() {
        return com.google.android.gms.common.internal.zzaa.hashCode(this.packageName, this.corpusName, this.userHandle);
    }

    public String toString() {
        String str = this.packageName;
        String str2 = this.corpusName;
        Bundle bundle = this.userHandle;
        String valueOf = String.valueOf(bundle != null ? bundle.toString() : "null");
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 38 + String.valueOf(str2).length() + String.valueOf(valueOf).length());
        sb.append("CorpusId[package=");
        sb.append(str);
        sb.append(", corpus=");
        sb.append(str2);
        sb.append("userHandle=");
        sb.append(valueOf);
        sb.append("]");
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        zza.zza(this, parcel, i);
    }
}
