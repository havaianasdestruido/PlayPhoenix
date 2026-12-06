package com.google.android.gms.internal;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes.dex */
public final class zzazh extends com.google.android.gms.common.internal.safeparcel.zza {
    public static final Parcelable.Creator<zzazh> CREATOR = new zzazi();
    private final int mVersionCode;
    final String zzajo;
    final Bundle zzbXH;
    final boolean zzbXL;
    final boolean zzbZF;
    final boolean zzbZG;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzazh(int i, boolean z, boolean z2, boolean z3, String str, Bundle bundle) {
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
        return com.google.android.gms.common.internal.zzaa.zzB(this).zzh("useOfflineDatabase", Boolean.valueOf(this.zzbZF)).zzh("useWebData", Boolean.valueOf(this.zzbXL)).zzh("endpoint", this.zzajo).toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        zzazi.zza(this, parcel, i);
    }
}
