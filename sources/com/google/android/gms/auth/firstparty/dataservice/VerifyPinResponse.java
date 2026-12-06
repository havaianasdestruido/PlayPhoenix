package com.google.android.gms.auth.firstparty.dataservice;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes.dex */
public class VerifyPinResponse extends com.google.android.gms.common.internal.safeparcel.zza {
    public static final Parcelable.Creator<VerifyPinResponse> CREATOR = new zzah();
    public final String rapt;
    public final int status;
    final int version;

    /* JADX INFO: Access modifiers changed from: package-private */
    public VerifyPinResponse(int i, int i2, String str) {
        this.version = i;
        this.status = i2;
        this.rapt = str;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        zzah.zza(this, parcel, i);
    }
}
