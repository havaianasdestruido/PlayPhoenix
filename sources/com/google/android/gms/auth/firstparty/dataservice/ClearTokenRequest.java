package com.google.android.gms.auth.firstparty.dataservice;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes.dex */
public class ClearTokenRequest extends com.google.android.gms.common.internal.safeparcel.zza {
    public static final Parcelable.Creator<ClearTokenRequest> CREATOR = new zzj();
    final int version;
    String zzanu;

    public ClearTokenRequest() {
        this.version = 1;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public ClearTokenRequest(int i, String str) {
        this.version = i;
        this.zzanu = str;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        zzj.zza(this, parcel, i);
    }
}
