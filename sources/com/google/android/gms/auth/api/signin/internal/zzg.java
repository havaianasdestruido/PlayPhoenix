package com.google.android.gms.auth.api.signin.internal;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes.dex */
public class zzg extends com.google.android.gms.common.internal.safeparcel.zza {
    public static final Parcelable.Creator<zzg> CREATOR = new zzf();
    final int versionCode;
    private int zzahZ;
    private Bundle zzaiE;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzg(int i, int i2, Bundle bundle) {
        this.versionCode = i;
        this.zzahZ = i2;
        this.zzaiE = bundle;
    }

    public Bundle getBundle() {
        return this.zzaiE;
    }

    public int getType() {
        return this.zzahZ;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        zzf.zza(this, parcel, i);
    }
}
