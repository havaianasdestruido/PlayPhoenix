package com.google.android.gms.search.administration;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes.dex */
public class zzg extends com.google.android.gms.common.internal.safeparcel.zza {
    public static final Parcelable.Creator<zzg> CREATOR = new zzh();
    private String corpusName;
    private String packageName;
    private String type;

    public zzg(String str, String str2, String str3) {
        this.packageName = str;
        this.corpusName = str2;
        this.type = str3;
    }

    public String getCorpusName() {
        return this.corpusName;
    }

    public String getPackageName() {
        return this.packageName;
    }

    public String getType() {
        return this.type;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        zzh.zza(this, parcel, i);
    }
}
