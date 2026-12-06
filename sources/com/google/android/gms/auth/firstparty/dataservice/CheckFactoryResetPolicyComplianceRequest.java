package com.google.android.gms.auth.firstparty.dataservice;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes.dex */
public class CheckFactoryResetPolicyComplianceRequest extends com.google.android.gms.common.internal.safeparcel.zza {
    public static final Parcelable.Creator<CheckFactoryResetPolicyComplianceRequest> CREATOR = new zzf();
    public final String accountId;
    final int version;

    /* JADX INFO: Access modifiers changed from: package-private */
    public CheckFactoryResetPolicyComplianceRequest(int i, String str) {
        this.version = i;
        this.accountId = str;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        zzf.zza(this, parcel, i);
    }
}
