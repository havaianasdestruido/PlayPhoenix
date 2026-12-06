package com.google.android.gms.auth.frp;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.zza;

/* loaded from: classes.dex */
public class UnlockFactoryResetProtectionResponse extends zza {
    public static final Parcelable.Creator<UnlockFactoryResetProtectionResponse> CREATOR = new zzc();
    public final int status;
    final int version;

    /* JADX INFO: Access modifiers changed from: package-private */
    public UnlockFactoryResetProtectionResponse(int i, int i2) {
        this.version = i;
        this.status = i2;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        zzc.zza(this, parcel, i);
    }
}
