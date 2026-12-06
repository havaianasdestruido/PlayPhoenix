package com.google.android.gms.internal;

import android.accounts.Account;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Scope;

/* loaded from: classes.dex */
public class zzbgl extends com.google.android.gms.common.internal.safeparcel.zza {
    public static final Parcelable.Creator<zzbgl> CREATOR = new zzbgm();
    final int mVersionCode;
    private final Account zzagc;
    private final String zzalL;
    private final Scope[] zzcqH;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzbgl(int i, Account account, Scope[] scopeArr, String str) {
        this.mVersionCode = i;
        this.zzagc = account;
        this.zzcqH = scopeArr;
        this.zzalL = str;
    }

    public Account getAccount() {
        return this.zzagc;
    }

    public String getServerClientId() {
        return this.zzalL;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        zzbgm.zza(this, parcel, i);
    }

    public Scope[] zzWg() {
        return this.zzcqH;
    }
}
