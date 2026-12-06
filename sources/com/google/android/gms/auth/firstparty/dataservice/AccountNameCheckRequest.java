package com.google.android.gms.auth.firstparty.dataservice;

import android.accounts.Account;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.google.android.gms.auth.firstparty.shared.AppDescription;
import com.google.android.gms.auth.firstparty.shared.CaptchaSolution;

/* loaded from: classes.dex */
public class AccountNameCheckRequest extends com.google.android.gms.common.internal.safeparcel.zza {
    public static final Parcelable.Creator<AccountNameCheckRequest> CREATOR = new zza();
    AppDescription callingAppDescription;
    final int version;
    @Deprecated
    String zzani;
    String zzanj;
    String zzank;
    CaptchaSolution zzanl;
    Account zzanm;

    public AccountNameCheckRequest() {
        this.version = 2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public AccountNameCheckRequest(int i, String str, String str2, String str3, AppDescription appDescription, CaptchaSolution captchaSolution, Account account) {
        this.version = i;
        this.zzani = str;
        this.zzanj = str2;
        this.zzank = str3;
        this.callingAppDescription = appDescription;
        this.zzanl = captchaSolution;
        if (account != null || TextUtils.isEmpty(str)) {
            this.zzanm = account;
        } else {
            this.zzanm = new Account(str, "com.google");
        }
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        zza.zza(this, parcel, i);
    }
}
