package com.google.android.gms.auth.firstparty.dataservice;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes.dex */
public class PasswordSettings extends com.google.android.gms.common.internal.safeparcel.zza {
    public static final Parcelable.Creator<PasswordSettings> CREATOR = new zzx();
    public final String recoveryUrl;
    public final String status;
    final int version;

    /* JADX INFO: Access modifiers changed from: package-private */
    public PasswordSettings(int i, String str, String str2) {
        this.version = i;
        this.status = str;
        this.recoveryUrl = str2;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        zzx.zza(this, parcel, i);
    }
}
