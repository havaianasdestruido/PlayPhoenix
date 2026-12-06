package com.google.android.gms.location.places;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.zzaa;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Set;

/* loaded from: classes.dex */
public final class PlaceFilter extends AbstractPlaceFilter {
    public static final Parcelable.Creator<PlaceFilter> CREATOR = new zzf();
    private static final PlaceFilter zzbFv = new PlaceFilter();
    final int mVersionCode;
    final List<String> zzbFg;
    final List<Integer> zzbFh;
    final List<UserDataType> zzbFi;
    private final Set<String> zzbFl;
    private final Set<Integer> zzbFm;
    private final Set<UserDataType> zzbFn;
    final boolean zzbFw;

    public PlaceFilter() {
        this(false, null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public PlaceFilter(int i, List<Integer> list, boolean z, List<String> list2, List<UserDataType> list3) {
        this.mVersionCode = i;
        this.zzbFh = list == null ? Collections.emptyList() : Collections.unmodifiableList(list);
        this.zzbFw = z;
        this.zzbFi = list3 == null ? Collections.emptyList() : Collections.unmodifiableList(list3);
        this.zzbFg = list2 == null ? Collections.emptyList() : Collections.unmodifiableList(list2);
        this.zzbFm = zzQ(this.zzbFh);
        this.zzbFn = zzQ(this.zzbFi);
        this.zzbFl = zzQ(this.zzbFg);
    }

    public PlaceFilter(Collection<Integer> collection, boolean z, Collection<String> collection2, Collection<UserDataType> collection3) {
        this(0, zzy(collection), z, zzy(collection2), zzy(collection3));
    }

    public PlaceFilter(boolean z, Collection<String> collection) {
        this(null, z, collection, null);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof PlaceFilter) {
            PlaceFilter placeFilter = (PlaceFilter) obj;
            return this.zzbFm.equals(placeFilter.zzbFm) && this.zzbFw == placeFilter.zzbFw && this.zzbFn.equals(placeFilter.zzbFn) && this.zzbFl.equals(placeFilter.zzbFl);
        }
        return false;
    }

    public Set<String> getPlaceIds() {
        return this.zzbFl;
    }

    public Set<Integer> getPlaceTypes() {
        return this.zzbFm;
    }

    public int hashCode() {
        return zzaa.hashCode(this.zzbFm, Boolean.valueOf(this.zzbFw), this.zzbFn, this.zzbFl);
    }

    public String toString() {
        zzaa.zza zzB = zzaa.zzB(this);
        if (!this.zzbFm.isEmpty()) {
            zzB.zzh("types", this.zzbFm);
        }
        zzB.zzh("requireOpenNow", Boolean.valueOf(this.zzbFw));
        if (!this.zzbFl.isEmpty()) {
            zzB.zzh("placeIds", this.zzbFl);
        }
        if (!this.zzbFn.isEmpty()) {
            zzB.zzh("requestedUserDataTypes", this.zzbFn);
        }
        return zzB.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        zzf.zza(this, parcel, i);
    }
}
