package com.google.android.gms.auth.firstparty.dataservice;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes.dex */
public class DeviceManagementInfoResponse extends com.google.android.gms.common.internal.safeparcel.zza {
    public static final Parcelable.Creator<DeviceManagementInfoResponse> CREATOR = new zzm();
    public final boolean isInstalled;
    public final String packageName;
    final int version;

    /* JADX INFO: Access modifiers changed from: package-private */
    public DeviceManagementInfoResponse(int i, String str, boolean z) {
        this.version = i;
        this.packageName = str;
        this.isInstalled = z;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        zzm.zza(this, parcel, i);
    }
}
