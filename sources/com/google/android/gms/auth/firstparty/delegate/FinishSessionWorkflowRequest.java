package com.google.android.gms.auth.firstparty.delegate;

import android.accounts.AccountAuthenticatorResponse;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.auth.firstparty.shared.AppDescription;
import com.google.android.gms.common.internal.zzac;

/* loaded from: classes.dex */
public class FinishSessionWorkflowRequest extends com.google.android.gms.common.internal.safeparcel.zza {
    public static final Parcelable.Creator<FinishSessionWorkflowRequest> CREATOR = new zzb();
    private final String mAccountType;
    public final int version;
    private Bundle zzaoF;
    private final AppDescription zzaoG;
    private AccountAuthenticatorResponse zzaoH;

    /* JADX INFO: Access modifiers changed from: package-private */
    public FinishSessionWorkflowRequest(int i, Bundle bundle, AppDescription appDescription, String str, AccountAuthenticatorResponse accountAuthenticatorResponse) {
        this.version = i;
        this.zzaoF = (Bundle) zzac.zzb(bundle, "sessionBundle cannot be null");
        this.zzaoG = (AppDescription) zzac.zzb(appDescription, "callingAppDescription cannot be null");
        this.mAccountType = zzac.zzi(str, "accountType must be provided");
        this.zzaoH = accountAuthenticatorResponse;
    }

    public String getAccountType() {
        return this.mAccountType;
    }

    public AccountAuthenticatorResponse getAmResponse() {
        return this.zzaoH;
    }

    public AppDescription getCallingAppDescription() {
        return this.zzaoG;
    }

    public Bundle getSessionBundle() {
        return new Bundle(this.zzaoF);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        zzb.zza(this, parcel, i);
    }
}
