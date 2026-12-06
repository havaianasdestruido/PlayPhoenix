package com.google.android.gms.location.places.personalized;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.zzaa;
import java.util.List;

/* loaded from: classes.dex */
public class AliasedPlace extends com.google.android.gms.common.internal.safeparcel.zza {
    public static final Parcelable.Creator<AliasedPlace> CREATOR = new zza();
    final int mVersionCode;
    private final String zzbFD;
    private final List<String> zzbHm;

    /* JADX INFO: Access modifiers changed from: package-private */
    public AliasedPlace(int i, String str, List<String> list) {
        this.mVersionCode = i;
        this.zzbFD = str;
        this.zzbHm = list;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof AliasedPlace) {
            AliasedPlace aliasedPlace = (AliasedPlace) obj;
            return this.zzbFD.equals(aliasedPlace.zzbFD) && this.zzbHm.equals(aliasedPlace.zzbHm);
        }
        return false;
    }

    public List<String> getPlaceAliases() {
        return this.zzbHm;
    }

    public String getPlaceId() {
        return this.zzbFD;
    }

    public int hashCode() {
        return zzaa.hashCode(this.zzbFD, this.zzbHm);
    }

    public String toString() {
        return zzaa.zzB(this).zzh("placeId", this.zzbFD).zzh("placeAliases", this.zzbHm).toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        zza.zza(this, parcel, i);
    }
}
