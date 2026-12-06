package com.google.android.gms.auth.firstparty.dataservice;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.auth.firstparty.shared.AccountCredentials;
import com.google.android.gms.auth.firstparty.shared.CaptchaSolution;

/* loaded from: classes.dex */
public class UpdateCredentialsRequest extends com.google.android.gms.common.internal.safeparcel.zza {
    public static final Parcelable.Creator<UpdateCredentialsRequest> CREATOR = new zzae();
    final int version;
    CaptchaSolution zzanl;
    AccountCredentials zzant;

    public UpdateCredentialsRequest() {
        this.version = 1;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public UpdateCredentialsRequest(int i, AccountCredentials accountCredentials, CaptchaSolution captchaSolution) {
        this.version = i;
        this.zzant = accountCredentials;
        this.zzanl = captchaSolution;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        zzae.zza(this, parcel, i);
    }
}
