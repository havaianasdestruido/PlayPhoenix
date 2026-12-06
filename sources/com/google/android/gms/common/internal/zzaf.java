package com.google.android.gms.common.internal;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.internal.zzr;

/* loaded from: classes.dex */
public class zzaf extends com.google.android.gms.common.internal.safeparcel.zza {
    public static final Parcelable.Creator<zzaf> CREATOR = new zzag();
    final int mVersionCode;
    private boolean zzaNa;
    IBinder zzaRb;
    private ConnectionResult zzaSG;
    private boolean zzaSH;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzaf(int i, IBinder iBinder, ConnectionResult connectionResult, boolean z, boolean z2) {
        this.mVersionCode = i;
        this.zzaRb = iBinder;
        this.zzaSG = connectionResult;
        this.zzaNa = z;
        this.zzaSH = z2;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof zzaf) {
            zzaf zzafVar = (zzaf) obj;
            return this.zzaSG.equals(zzafVar.zzaSG) && zzAa().equals(zzafVar.zzAa());
        }
        return false;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        zzag.zza(this, parcel, i);
    }

    public zzr zzAa() {
        return zzr.zza.zzde(this.zzaRb);
    }

    public ConnectionResult zzAb() {
        return this.zzaSG;
    }

    public boolean zzAc() {
        return this.zzaNa;
    }

    public boolean zzAd() {
        return this.zzaSH;
    }
}
