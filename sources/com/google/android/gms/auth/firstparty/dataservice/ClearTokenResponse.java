package com.google.android.gms.auth.firstparty.dataservice;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes.dex */
public class ClearTokenResponse extends com.google.android.gms.common.internal.safeparcel.zza {
    public static final Parcelable.Creator<ClearTokenResponse> CREATOR = new zzk();
    final int version;
    final String zzann;

    /* JADX INFO: Access modifiers changed from: package-private */
    public ClearTokenResponse(int i, String str) {
        this.version = i;
        this.zzann = str;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        zzk.zza(this, parcel, i);
    }
}
