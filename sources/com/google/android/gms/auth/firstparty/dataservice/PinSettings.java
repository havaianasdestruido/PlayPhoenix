package com.google.android.gms.auth.firstparty.dataservice;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes.dex */
public class PinSettings extends com.google.android.gms.common.internal.safeparcel.zza {
    public static final Parcelable.Creator<PinSettings> CREATOR = new zzy();
    public final int length;
    public final String recoveryUrl;
    public final String resetUrl;
    public final String setupUrl;
    public final String status;
    final int version;

    /* JADX INFO: Access modifiers changed from: package-private */
    public PinSettings(int i, String str, String str2, String str3, String str4, int i2) {
        this.version = i;
        this.status = str;
        this.resetUrl = str2;
        this.setupUrl = str3;
        this.recoveryUrl = str4;
        this.length = i2;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        zzy.zza(this, parcel, i);
    }
}
