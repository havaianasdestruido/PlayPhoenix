package com.google.android.gms.auth.firstparty.delegate;

import android.accounts.Account;
import android.accounts.AccountAuthenticatorResponse;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.google.android.gms.auth.firstparty.shared.AppDescription;

/* loaded from: classes.dex */
public class ConfirmCredentialsWorkflowRequest extends com.google.android.gms.common.internal.safeparcel.zza {
    public static final Parcelable.Creator<ConfirmCredentialsWorkflowRequest> CREATOR = new zza();
    Account account;
    @Deprecated
    String accountName;
    AccountAuthenticatorResponse amResponse;
    AppDescription callingAppDescription;
    Bundle options;
    final int version;

    public ConfirmCredentialsWorkflowRequest() {
        this.version = 3;
        this.options = new Bundle();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public ConfirmCredentialsWorkflowRequest(int i, String str, AppDescription appDescription, Bundle bundle, Account account, AccountAuthenticatorResponse accountAuthenticatorResponse) {
        this.version = i;
        this.accountName = str;
        this.callingAppDescription = appDescription;
        this.options = bundle;
        if (account != null || TextUtils.isEmpty(str)) {
            this.account = account;
        } else {
            this.account = new Account(str, "com.google");
        }
        this.amResponse = accountAuthenticatorResponse;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        zza.zza(this, parcel, i);
    }
}
