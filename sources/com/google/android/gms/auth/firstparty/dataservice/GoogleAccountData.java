package com.google.android.gms.auth.firstparty.dataservice;

import android.accounts.Account;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import java.util.List;

/* loaded from: classes.dex */
public class GoogleAccountData extends com.google.android.gms.common.internal.safeparcel.zza {
    public static final Parcelable.Creator<GoogleAccountData> CREATOR = new zzo();
    public Account account;
    @Deprecated
    String accountName;
    public String firstName;
    public String lastName;
    public List<String> services;
    final int version;
    boolean zzanv;

    /* JADX INFO: Access modifiers changed from: package-private */
    public GoogleAccountData(int i, String str, boolean z, List<String> list, String str2, String str3, Account account) {
        this.version = i;
        this.accountName = str;
        this.zzanv = z;
        this.services = list;
        this.firstName = str2;
        this.lastName = str3;
        if (account != null || TextUtils.isEmpty(str)) {
            this.account = account;
        } else {
            this.account = new Account(str, "com.google");
        }
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        zzo.zza(this, parcel, i);
    }
}
