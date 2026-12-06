package com.google.android.gms.signin.internal;

import android.accounts.Account;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

/* loaded from: classes.dex */
public class RecordConsentRequest extends AbstractSafeParcelable {
    public static final Parcelable.Creator<RecordConsentRequest> CREATOR = new RecordConsentRequestCreator();
    private final Account account;
    private final Scope[] scopesToConsent;
    private final String serverClientId;
    final int versionCode;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RecordConsentRequest(int i, Account account, Scope[] scopeArr, String str) {
        this.versionCode = i;
        this.account = account;
        this.scopesToConsent = scopeArr;
        this.serverClientId = str;
    }

    public Account getAccount() {
        return this.account;
    }

    public Scope[] getScopesToConsent() {
        return this.scopesToConsent;
    }

    public String getServerClientId() {
        return this.serverClientId;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        RecordConsentRequestCreator.writeToParcel(this, parcel, i);
    }
}
