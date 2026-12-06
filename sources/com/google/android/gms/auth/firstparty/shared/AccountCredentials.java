package com.google.android.gms.auth.firstparty.shared;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.zzac;

/* loaded from: classes.dex */
public class AccountCredentials extends com.google.android.gms.common.internal.safeparcel.zza {
    public static final Parcelable.Creator<AccountCredentials> CREATOR = new zza();
    final String mAccountType;
    final int version;
    String zzakE;
    String zzalx;
    boolean zzaoJ;
    String zzaoK;
    String zzaoL;
    String zzaoM;
    String zzaoN;

    @Deprecated
    public AccountCredentials() {
        this("com.google");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public AccountCredentials(int i, boolean z, String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        this.version = i;
        this.zzaoJ = z;
        this.zzakE = str;
        this.zzaoK = str2;
        this.zzaoL = str3;
        this.zzalx = str4;
        this.zzaoM = str5;
        this.zzaoN = str6;
        this.mAccountType = str7;
    }

    public AccountCredentials(String str) {
        this.version = 2;
        this.mAccountType = zzac.zzi(str, "Account type can't be empty.");
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        zza.zza(this, parcel, i);
    }
}
