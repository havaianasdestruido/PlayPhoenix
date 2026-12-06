package com.google.android.gms.common.internal;

import android.accounts.Account;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

/* loaded from: classes.dex */
public class AuthAccountRequest extends AbstractSafeParcelable {
    public static final Parcelable.Creator<AuthAccountRequest> CREATOR = new AuthAccountRequestCreator();
    Account mAccount;
    @Deprecated
    final IBinder mAccountAccessorBinder;
    Integer mOauthPolicy;
    Integer mPolicyAction;
    final Scope[] mScopes;
    final int mVersionCode;

    /* JADX INFO: Access modifiers changed from: package-private */
    public AuthAccountRequest(int i, IBinder iBinder, Scope[] scopeArr, Integer num, Integer num2, Account account) {
        this.mVersionCode = i;
        this.mAccountAccessorBinder = iBinder;
        this.mScopes = scopeArr;
        this.mOauthPolicy = num;
        this.mPolicyAction = num2;
        this.mAccount = account;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        AuthAccountRequestCreator.writeToParcel(this, parcel, i);
    }
}
