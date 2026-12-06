package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.zzaa;

/* loaded from: classes.dex */
public class zzd extends com.google.android.gms.common.internal.safeparcel.zza {
    public static final Parcelable.Creator<zzd> CREATOR = new zze();
    private final int zzbCX;
    private final int zzbjl;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzd(int i, int i2) {
        this.zzbjl = i;
        this.zzbCX = i2;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof zzd) {
            zzd zzdVar = (zzd) obj;
            return this.zzbjl == zzdVar.zzbjl && this.zzbCX == zzdVar.zzbCX;
        }
        return false;
    }

    public int getActivityType() {
        return this.zzbjl;
    }

    public int hashCode() {
        return zzaa.hashCode(Integer.valueOf(this.zzbjl), Integer.valueOf(this.zzbCX));
    }

    public String toString() {
        int i = this.zzbjl;
        int i2 = this.zzbCX;
        StringBuilder sb = new StringBuilder(75);
        sb.append("ActivityTransition [mActivityType=");
        sb.append(i);
        sb.append(", mTransitionType=");
        sb.append(i2);
        sb.append("]");
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        zze.zza(this, parcel, i);
    }

    public int zzKg() {
        return this.zzbCX;
    }
}
