package com.google.android.gms.auth.firstparty.dataservice;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.auth.firstparty.shared.AppDescription;

/* loaded from: classes.dex */
public class OtpRequest extends com.google.android.gms.common.internal.safeparcel.zza {
    public static final Parcelable.Creator<OtpRequest> CREATOR = new zzt();
    public final String accountName;
    public final AppDescription callerDescription;
    public final byte[] challenge;
    public final boolean isLegacyRequest;
    final int mVersion;

    /* JADX INFO: Access modifiers changed from: package-private */
    public OtpRequest(int i, String str, AppDescription appDescription, byte[] bArr, boolean z) {
        this.mVersion = i;
        this.accountName = str;
        this.challenge = bArr;
        this.callerDescription = (AppDescription) com.google.android.gms.common.internal.zzac.zzb(appDescription, "Caller's app description cannot be null!");
        this.isLegacyRequest = z;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        zzt.zza(this, parcel, i);
    }
}
