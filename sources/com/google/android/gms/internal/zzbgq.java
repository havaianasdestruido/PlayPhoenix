package com.google.android.gms.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.ConnectionResult;

/* loaded from: classes.dex */
public class zzbgq extends com.google.android.gms.common.internal.safeparcel.zza {
    public static final Parcelable.Creator<zzbgq> CREATOR = new zzbgr();
    final int mVersionCode;
    private final ConnectionResult zzaSG;
    private final com.google.android.gms.common.internal.zzaf zzcqK;

    public zzbgq(int i) {
        this(new ConnectionResult(i, null), null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzbgq(int i, ConnectionResult connectionResult, com.google.android.gms.common.internal.zzaf zzafVar) {
        this.mVersionCode = i;
        this.zzaSG = connectionResult;
        this.zzcqK = zzafVar;
    }

    public zzbgq(ConnectionResult connectionResult, com.google.android.gms.common.internal.zzaf zzafVar) {
        this(1, connectionResult, zzafVar);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        zzbgr.zza(this, parcel, i);
    }

    public ConnectionResult zzAb() {
        return this.zzaSG;
    }

    public com.google.android.gms.common.internal.zzaf zzWj() {
        return this.zzcqK;
    }
}
