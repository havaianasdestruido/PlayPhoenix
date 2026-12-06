package com.google.android.gms.auth.firstparty.dataservice;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes.dex */
public class CheckFactoryResetPolicyComplianceResponse extends com.google.android.gms.common.internal.safeparcel.zza {
    public static final Parcelable.Creator<CheckFactoryResetPolicyComplianceResponse> CREATOR = new zzg();
    @Deprecated
    public final boolean isCompliant;
    public final int status;
    final int version;

    /* JADX INFO: Access modifiers changed from: package-private */
    public CheckFactoryResetPolicyComplianceResponse(int i, int i2) {
        this.version = i;
        this.isCompliant = i2 == 1;
        this.status = i2;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        zzg.zza(this, parcel, i);
    }
}
