package com.google.android.gms.location;

import android.location.Location;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ReflectedParcelable;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public final class LocationResult extends com.google.android.gms.common.internal.safeparcel.zza implements ReflectedParcelable {
    private final List<Location> zzbDT;
    static final List<Location> zzbDS = Collections.emptyList();
    public static final Parcelable.Creator<LocationResult> CREATOR = new zzq();

    /* JADX INFO: Access modifiers changed from: package-private */
    public LocationResult(List<Location> list) {
        this.zzbDT = list;
    }

    public boolean equals(Object obj) {
        if (obj instanceof LocationResult) {
            LocationResult locationResult = (LocationResult) obj;
            if (locationResult.zzbDT.size() != this.zzbDT.size()) {
                return false;
            }
            Iterator<Location> it = locationResult.zzbDT.iterator();
            Iterator<Location> it2 = this.zzbDT.iterator();
            while (it.hasNext()) {
                if (it2.next().getTime() != it.next().getTime()) {
                    return false;
                }
            }
            return true;
        }
        return false;
    }

    public List<Location> getLocations() {
        return this.zzbDT;
    }

    public int hashCode() {
        int i = 17;
        for (Location location : this.zzbDT) {
            long time = location.getTime();
            i = (i * 31) + ((int) (time ^ (time >>> 32)));
        }
        return i;
    }

    public String toString() {
        String valueOf = String.valueOf(this.zzbDT);
        StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 27);
        sb.append("LocationResult[locations: ");
        sb.append(valueOf);
        sb.append("]");
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        zzq.zza(this, parcel, i);
    }
}
