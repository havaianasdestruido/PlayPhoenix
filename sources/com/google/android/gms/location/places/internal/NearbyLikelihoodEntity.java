package com.google.android.gms.location.places.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.location.places.NearbyLikelihood;

/* loaded from: classes.dex */
public class NearbyLikelihoodEntity extends com.google.android.gms.common.internal.safeparcel.zza implements NearbyLikelihood {
    public static final Parcelable.Creator<NearbyLikelihoodEntity> CREATOR = new zzp();
    final int mVersionCode;
    final PlaceEntity zzbGo;
    final float zzbGp;

    /* JADX INFO: Access modifiers changed from: package-private */
    public NearbyLikelihoodEntity(int i, PlaceEntity placeEntity, float f) {
        this.mVersionCode = i;
        this.zzbGo = placeEntity;
        this.zzbGp = f;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof NearbyLikelihoodEntity) {
            NearbyLikelihoodEntity nearbyLikelihoodEntity = (NearbyLikelihoodEntity) obj;
            return this.zzbGo.equals(nearbyLikelihoodEntity.zzbGo) && this.zzbGp == nearbyLikelihoodEntity.zzbGp;
        }
        return false;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.google.android.gms.common.data.Freezable
    public NearbyLikelihood freeze() {
        return this;
    }

    public int hashCode() {
        return com.google.android.gms.common.internal.zzaa.hashCode(this.zzbGo, Float.valueOf(this.zzbGp));
    }

    public String toString() {
        return com.google.android.gms.common.internal.zzaa.zzB(this).zzh("nearby place", this.zzbGo).zzh("likelihood", Float.valueOf(this.zzbGp)).toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        zzp.zza(this, parcel, i);
    }
}
