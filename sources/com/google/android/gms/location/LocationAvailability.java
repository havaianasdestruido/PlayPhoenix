package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.zzaa;

/* loaded from: classes.dex */
public final class LocationAvailability extends com.google.android.gms.common.internal.safeparcel.zza implements ReflectedParcelable {
    public static final Parcelable.Creator<LocationAvailability> CREATOR = new zzo();
    int zzbDJ;
    int zzbDK;
    long zzbDL;
    int zzbDM;

    /* JADX INFO: Access modifiers changed from: package-private */
    public LocationAvailability(int i, int i2, int i3, long j) {
        this.zzbDM = i;
        this.zzbDJ = i2;
        this.zzbDK = i3;
        this.zzbDL = j;
    }

    public boolean equals(Object obj) {
        if (obj instanceof LocationAvailability) {
            LocationAvailability locationAvailability = (LocationAvailability) obj;
            return this.zzbDM == locationAvailability.zzbDM && this.zzbDJ == locationAvailability.zzbDJ && this.zzbDK == locationAvailability.zzbDK && this.zzbDL == locationAvailability.zzbDL;
        }
        return false;
    }

    public int hashCode() {
        return zzaa.hashCode(Integer.valueOf(this.zzbDM), Integer.valueOf(this.zzbDJ), Integer.valueOf(this.zzbDK), Long.valueOf(this.zzbDL));
    }

    public boolean isLocationAvailable() {
        return this.zzbDM < 1000;
    }

    public String toString() {
        boolean isLocationAvailable = isLocationAvailable();
        StringBuilder sb = new StringBuilder(48);
        sb.append("LocationAvailability[isLocationAvailable: ");
        sb.append(isLocationAvailable);
        sb.append("]");
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        zzo.zza(this, parcel, i);
    }
}
