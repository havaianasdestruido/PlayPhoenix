package com.google.android.gms.auth.firstparty.dataservice;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes.dex */
public class ValidateAccountCredentialsResponse extends com.google.android.gms.common.internal.safeparcel.zza {
    public static final Parcelable.Creator<ValidateAccountCredentialsResponse> CREATOR = new zzaf();
    public final String accountId;
    public final int status;
    final int version;

    /* JADX INFO: Access modifiers changed from: package-private */
    public ValidateAccountCredentialsResponse(int i, int i2, String str) {
        this.version = i;
        this.status = i2;
        this.accountId = str;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        zzaf.zza(this, parcel, i);
    }
}
