package com.google.android.gms.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.auth.api.credentials.PasswordSpecification;

/* loaded from: classes.dex */
public final class zzta extends com.google.android.gms.common.internal.safeparcel.zza {
    public static final Parcelable.Creator<zzta> CREATOR = new zztb();
    final int mVersionCode;
    private final PasswordSpecification zzalp;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzta(int i, PasswordSpecification passwordSpecification) {
        this.mVersionCode = i;
        this.zzalp = passwordSpecification;
    }

    public PasswordSpecification getPasswordSpecification() {
        return this.zzalp;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        zztb.zza(this, parcel, i);
    }
}
