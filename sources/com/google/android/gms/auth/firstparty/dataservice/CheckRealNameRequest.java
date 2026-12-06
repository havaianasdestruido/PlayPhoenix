package com.google.android.gms.auth.firstparty.dataservice;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.auth.firstparty.shared.AppDescription;

/* loaded from: classes.dex */
public class CheckRealNameRequest extends com.google.android.gms.common.internal.safeparcel.zza {
    public static final Parcelable.Creator<CheckRealNameRequest> CREATOR = new zzh();
    AppDescription callingAppDescription;
    String firstName;
    String lastName;
    final int version;

    public CheckRealNameRequest() {
        this.version = 1;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public CheckRealNameRequest(int i, AppDescription appDescription, String str, String str2) {
        this.version = i;
        this.callingAppDescription = appDescription;
        this.firstName = str;
        this.lastName = str2;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        zzh.zza(this, parcel, i);
    }
}
