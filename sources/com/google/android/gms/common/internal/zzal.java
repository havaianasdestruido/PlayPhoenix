package com.google.android.gms.common.internal;

import android.os.IBinder;
import android.os.IInterface;
import com.google.android.gms.common.api.Api;

/* loaded from: classes.dex */
public class zzal<T extends IInterface> extends zzl<T> {
    public zzal(android.content.Context c, android.os.Looper l, int i, com.google.android.gms.common.internal.zzg g, com.google.android.gms.common.api.GoogleApiClient.ConnectionCallbacks cb, com.google.android.gms.common.api.GoogleApiClient.OnConnectionFailedListener f) {
        super(c, l, i, g, cb, f);
        throw new UnsupportedOperationException("Stripped ctor");
    }
    private final Api.zzg<T> zzaSL;

    public Api.zzg<T> zzAh() {
        return this.zzaSL;
    }

    @Override // com.google.android.gms.common.internal.zzf
    protected String zzeJ() {
        return this.zzaSL.zzeJ();
    }

    @Override // com.google.android.gms.common.internal.zzf
    protected String zzeK() {
        return this.zzaSL.zzeK();
    }

    @Override // com.google.android.gms.common.internal.zzf
    protected T zzh(IBinder iBinder) {
        return this.zzaSL.zzh(iBinder);
    }
}
