package com.google.android.gms.auth.firstparty.dataservice;

import android.accounts.Account;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;

/* loaded from: classes.dex */
public class VerifyPinRequest extends com.google.android.gms.common.internal.safeparcel.zza {
    public static final Parcelable.Creator<VerifyPinRequest> CREATOR = new zzag();
    public final Account account;
    @Deprecated
    public final String accountName;
    public String callingPackageName;
    public final String pin;
    final int version;

    /* JADX INFO: Access modifiers changed from: package-private */
    public VerifyPinRequest(int i, String str, String str2, Account account, String str3) {
        this.version = i;
        this.accountName = str;
        this.pin = str2;
        if (account != null || TextUtils.isEmpty(str)) {
            this.account = account;
        } else {
            this.account = new Account(str, "com.google");
        }
        this.callingPackageName = str3;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        zzag.zza(this, parcel, i);
    }
}
