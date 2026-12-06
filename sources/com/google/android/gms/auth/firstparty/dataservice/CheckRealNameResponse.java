package com.google.android.gms.auth.firstparty.dataservice;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes.dex */
public class CheckRealNameResponse extends com.google.android.gms.common.internal.safeparcel.zza {
    public static final Parcelable.Creator<CheckRealNameResponse> CREATOR = new zzi();
    final int version;
    String zzann;

    /* JADX INFO: Access modifiers changed from: package-private */
    public CheckRealNameResponse(int i, String str) {
        this.version = i;
        this.zzann = str;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        zzi.zza(this, parcel, i);
    }
}
