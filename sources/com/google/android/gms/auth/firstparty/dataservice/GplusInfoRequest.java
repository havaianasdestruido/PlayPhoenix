package com.google.android.gms.auth.firstparty.dataservice;

import android.accounts.Account;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.google.android.gms.auth.firstparty.shared.CaptchaSolution;

/* loaded from: classes.dex */
public class GplusInfoRequest extends com.google.android.gms.common.internal.safeparcel.zza {
    public static final Parcelable.Creator<GplusInfoRequest> CREATOR = new zzq();
    Account account;
    @Deprecated
    String accountName;
    final int version;
    CaptchaSolution zzanl;

    public GplusInfoRequest() {
        this.version = 2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public GplusInfoRequest(int i, String str, CaptchaSolution captchaSolution, Account account) {
        this.version = i;
        this.accountName = str;
        this.zzanl = captchaSolution;
        if (account != null || TextUtils.isEmpty(str)) {
            this.account = account;
        } else {
            this.account = new Account(str, "com.google");
        }
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        zzq.zza(this, parcel, i);
    }
}
