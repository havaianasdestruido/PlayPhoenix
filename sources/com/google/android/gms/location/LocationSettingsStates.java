package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes.dex */
public final class LocationSettingsStates extends com.google.android.gms.common.internal.safeparcel.zza {
    public static final Parcelable.Creator<LocationSettingsStates> CREATOR = new zzu();
    private final boolean zzbEc;
    private final boolean zzbEd;
    private final boolean zzbEe;
    private final boolean zzbEf;
    private final boolean zzbEg;
    private final boolean zzbEh;

    public LocationSettingsStates(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6) {
        this.zzbEc = z;
        this.zzbEd = z2;
        this.zzbEe = z3;
        this.zzbEf = z4;
        this.zzbEg = z5;
        this.zzbEh = z6;
    }

    public boolean isBlePresent() {
        return this.zzbEh;
    }

    public boolean isBleUsable() {
        return this.zzbEe;
    }

    public boolean isGpsPresent() {
        return this.zzbEf;
    }

    public boolean isGpsUsable() {
        return this.zzbEc;
    }

    public boolean isNetworkLocationPresent() {
        return this.zzbEg;
    }

    public boolean isNetworkLocationUsable() {
        return this.zzbEd;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        zzu.zza(this, parcel, i);
    }
}
