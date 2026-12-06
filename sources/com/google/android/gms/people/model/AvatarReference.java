package com.google.android.gms.people.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.zzaa;
import com.google.android.gms.common.internal.zzac;

/* loaded from: classes.dex */
public final class AvatarReference extends com.google.android.gms.common.internal.safeparcel.zza implements ReflectedParcelable {
    public static final Parcelable.Creator<AvatarReference> CREATOR = new zzb();
    private final int mVersionCode;
    final int zzBo;
    final String zzbZK;

    /* JADX INFO: Access modifiers changed from: package-private */
    public AvatarReference(int i, int i2, String str) {
        zzac.zzav(i2 != 0);
        this.mVersionCode = i;
        this.zzBo = i2;
        this.zzbZK = str;
    }

    public String getLocation() {
        return this.zzbZK;
    }

    public int getSource() {
        return this.zzBo;
    }

    public int getVersionCode() {
        return this.mVersionCode;
    }

    public String toString() {
        return zzaa.zzB(this).zzh("source", Integer.valueOf(this.zzBo)).zzh("location", this.zzbZK).toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        zzb.zza(this, parcel, i);
    }
}
