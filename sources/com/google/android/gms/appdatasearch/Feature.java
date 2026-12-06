package com.google.android.gms.appdatasearch;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes.dex */
public class Feature extends com.google.android.gms.common.internal.safeparcel.zza {
    public static final Parcelable.Creator<Feature> CREATOR = new zzh();
    public final int id;
    final Bundle zzagj;

    /* JADX INFO: Access modifiers changed from: package-private */
    public Feature(int i, Bundle bundle) {
        this.id = i;
        this.zzagj = bundle;
    }

    public boolean equals(Object obj) {
        if (obj instanceof Feature) {
            Feature feature = (Feature) obj;
            return com.google.android.gms.common.internal.zzaa.equal(Integer.valueOf(feature.id), Integer.valueOf(this.id)) && com.google.android.gms.common.internal.zzaa.equal(feature.zzagj, this.zzagj);
        }
        return false;
    }

    public int hashCode() {
        return com.google.android.gms.common.internal.zzaa.hashCode(Integer.valueOf(this.id), this.zzagj);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        zzh.zza(this, parcel, i);
    }
}
