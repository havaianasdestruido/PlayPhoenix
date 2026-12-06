package com.google.firebase.appindexing.internal;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes2.dex */
public class zzq extends com.google.android.gms.common.internal.safeparcel.zza {
    public static final Parcelable.Creator<zzq> CREATOR = new zzr();
    private final String[] iu;
    private final String[] iv;
    private final String zzD;

    public zzq(String str, String[] strArr, String[] strArr2) {
        this.zzD = str;
        this.iu = strArr;
        this.iv = strArr2;
    }

    public String getUrl() {
        return this.zzD;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        zzr.zza(this, parcel, i);
    }

    public String[] zzadQ() {
        return this.iu;
    }

    public String[] zzadR() {
        return this.iv;
    }
}
