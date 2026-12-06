package com.google.android.gms.internal;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes.dex */
public final class zzazj extends com.google.android.gms.common.internal.safeparcel.zza {
    public static final Parcelable.Creator<zzazj> CREATOR = new zzazk();
    private final int mVersionCode;
    final String zzajo;
    final Bundle zzbXH;
    final boolean zzbXL;
    final boolean zzbZF;
    final boolean zzbZG;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzazj(int i, boolean z, boolean z2, boolean z3, String str, Bundle bundle) {
        this.mVersionCode = i;
        this.zzbZF = z;
        this.zzbXL = z2;
        this.zzajo = str;
        this.zzbZG = z3;
        this.zzbXH = bundle == null ? new Bundle() : bundle;
    }

    public int getVersionCode() {
        return this.mVersionCode;
    }

    public String toString() {
        return com.google.android.gms.common.internal.zzaa.zzB(this).zzh("useOfflineDatabase", Boolean.valueOf(this.zzbZF)).zzh("useWebData", Boolean.valueOf(this.zzbXL)).zzh("useCP2", Boolean.valueOf(this.zzbZG)).zzh("endpoint", this.zzajo).toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        zzazk.zza(this, parcel, i);
    }
}
