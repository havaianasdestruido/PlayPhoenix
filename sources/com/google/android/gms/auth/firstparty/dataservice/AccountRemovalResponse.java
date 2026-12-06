package com.google.android.gms.auth.firstparty.dataservice;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes.dex */
public class AccountRemovalResponse extends com.google.android.gms.common.internal.safeparcel.zza {
    public static final Parcelable.Creator<AccountRemovalResponse> CREATOR = new zzd();
    final int version;
    final String zzann;

    /* JADX INFO: Access modifiers changed from: package-private */
    public AccountRemovalResponse(int i, String str) {
        this.version = i;
        this.zzann = str;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        zzd.zza(this, parcel, i);
    }
}
