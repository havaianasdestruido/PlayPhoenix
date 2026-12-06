package com.google.android.gms.location.places;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.zzaa;

/* loaded from: classes.dex */
public final class PlaceRequest extends com.google.android.gms.common.internal.safeparcel.zza {
    public static final Parcelable.Creator<PlaceRequest> CREATOR = new zzj();
    private final int mPriority;
    final int mVersionCode;
    private final long zzbDN;
    private final long zzbDn;
    private final PlaceFilter zzbFE;
    private final boolean zzbFF;
    private final boolean zzbFG;

    public PlaceRequest(int i, PlaceFilter placeFilter, long j, int i2, long j2, boolean z, boolean z2) {
        this.mVersionCode = i;
        this.zzbFE = placeFilter;
        this.zzbDN = j;
        this.mPriority = i2;
        this.zzbDn = j2;
        this.zzbFF = z;
        this.zzbFG = z2;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof PlaceRequest) {
            PlaceRequest placeRequest = (PlaceRequest) obj;
            return zzaa.equal(this.zzbFE, placeRequest.zzbFE) && this.zzbDN == placeRequest.zzbDN && this.mPriority == placeRequest.mPriority && this.zzbDn == placeRequest.zzbDn && this.zzbFF == placeRequest.zzbFF;
        }
        return false;
    }

    public long getExpirationTime() {
        return this.zzbDn;
    }

    @Deprecated
    public PlaceFilter getFilter() {
        return this.zzbFE;
    }

    public long getInterval() {
        return this.zzbDN;
    }

    public int getPriority() {
        return this.mPriority;
    }

    public int hashCode() {
        return zzaa.hashCode(this.zzbFE, Long.valueOf(this.zzbDN), Integer.valueOf(this.mPriority), Long.valueOf(this.zzbDn), Boolean.valueOf(this.zzbFF));
    }

    public boolean shouldReceiveFailures() {
        return this.zzbFF;
    }

    public String toString() {
        return zzaa.zzB(this).zzh("filter", this.zzbFE).zzh("interval", Long.valueOf(this.zzbDN)).zzh("priority", Integer.valueOf(this.mPriority)).zzh("expireAt", Long.valueOf(this.zzbDn)).zzh("receiveFailures", Boolean.valueOf(this.zzbFF)).toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        zzj.zza(this, parcel, i);
    }

    public boolean zzKz() {
        return this.zzbFG;
    }
}
