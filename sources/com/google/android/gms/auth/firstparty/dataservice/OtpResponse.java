package com.google.android.gms.auth.firstparty.dataservice;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes.dex */
public class OtpResponse extends com.google.android.gms.common.internal.safeparcel.zza {
    public static final Parcelable.Creator<OtpResponse> CREATOR = new zzu();
    final int mVersion;
    public final String otp;

    /* JADX INFO: Access modifiers changed from: package-private */
    public OtpResponse(int i, String str) {
        this.mVersion = i;
        this.otp = str;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        zzu.zza(this, parcel, i);
    }
}
