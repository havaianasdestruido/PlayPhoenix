package com.google.android.gms.location.places.personalized;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.zzaa;

@Deprecated
/* loaded from: classes.dex */
public class PlaceAlias extends com.google.android.gms.common.internal.safeparcel.zza {
    public static final Parcelable.Creator<PlaceAlias> CREATOR = new zze();
    public static final PlaceAlias HOME = new PlaceAlias(0, "Home");
    public static final PlaceAlias WORK = new PlaceAlias(0, "Work");
    final int mVersionCode;
    private final String zzbHp;

    /* JADX INFO: Access modifiers changed from: package-private */
    public PlaceAlias(int i, String str) {
        this.mVersionCode = i;
        this.zzbHp = str;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof PlaceAlias) {
            return zzaa.equal(this.zzbHp, ((PlaceAlias) obj).zzbHp);
        }
        return false;
    }

    public String getAlias() {
        return this.zzbHp;
    }

    public int hashCode() {
        return zzaa.hashCode(this.zzbHp);
    }

    public String toString() {
        return zzaa.zzB(this).zzh("alias", this.zzbHp).toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        zze.zza(this, parcel, i);
    }
}
