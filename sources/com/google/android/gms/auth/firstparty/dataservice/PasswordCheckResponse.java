package com.google.android.gms.auth.firstparty.dataservice;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes.dex */
public class PasswordCheckResponse extends com.google.android.gms.common.internal.safeparcel.zza {
    public static final Parcelable.Creator<PasswordCheckResponse> CREATOR = new zzw();
    String status;
    final int version;
    String zzanp;
    String zzaof;

    /* JADX INFO: Access modifiers changed from: package-private */
    public PasswordCheckResponse(int i, String str, String str2, String str3) {
        this.version = i;
        this.status = str;
        this.zzaof = str2;
        this.zzanp = str3;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        zzw.zza(this, parcel, i);
    }
}
