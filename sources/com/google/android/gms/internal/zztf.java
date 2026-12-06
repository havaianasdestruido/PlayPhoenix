package com.google.android.gms.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.auth.api.credentials.Credential;

/* loaded from: classes.dex */
public final class zztf extends com.google.android.gms.common.internal.safeparcel.zza {
    public static final Parcelable.Creator<zztf> CREATOR = new zztg();
    final int mVersionCode;
    private final Credential zzalY;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zztf(int i, Credential credential) {
        this.mVersionCode = i;
        this.zzalY = credential;
    }

    public Credential getCredential() {
        return this.zzalY;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        zztg.zza(this, parcel, i);
    }
}
