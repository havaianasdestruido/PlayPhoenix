package com.google.android.gms.auth.frp;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.zza;

/* loaded from: classes.dex */
public class UnlockFactoryResetProtectionRequest extends zza {
    public static final Parcelable.Creator<UnlockFactoryResetProtectionRequest> CREATOR = new zzb();
    public final String accountName;
    public final String accountType;
    public final String password;
    final int version;

    /* JADX INFO: Access modifiers changed from: package-private */
    public UnlockFactoryResetProtectionRequest(int i, String str, String str2, String str3) {
        this.version = i;
        this.accountName = str;
        this.password = str2;
        this.accountType = str3;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        zzb.zza(this, parcel, i);
    }
}
