package com.google.android.gms.auth.firstparty.dataservice;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes.dex */
public class ReauthSettingsResponse extends com.google.android.gms.common.internal.safeparcel.zza {
    public static final Parcelable.Creator<ReauthSettingsResponse> CREATOR = new zzab();
    public final PasswordSettings password;
    public final PinSettings pin;
    public final int status;
    final int version;

    /* JADX INFO: Access modifiers changed from: package-private */
    public ReauthSettingsResponse(int i, int i2, PasswordSettings passwordSettings, PinSettings pinSettings) {
        this.version = i;
        this.status = i2;
        this.password = passwordSettings;
        this.pin = pinSettings;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        zzab.zza(this, parcel, i);
    }
}
