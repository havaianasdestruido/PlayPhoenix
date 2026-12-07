package com.google.android.gms.internal;

import android.os.RemoteException;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.Result;
import com.google.android.gms.internal.zzbew;
import com.google.android.gms.internal.zzyr;

/* loaded from: classes.dex */
public abstract class zzbex<R extends Result, C extends zzbew<?>> extends zzyr.zza<R, C> {
    /* JADX INFO: Access modifiers changed from: protected */
    public zzbex(Api<Api.ApiOptions.NoOptions> api, GoogleApiClient googleApiClient) {
        super(api, googleApiClient);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.zzyr.zza, com.google.android.gms.internal.zzyr.zzb
    public void setResult(R obj) {
        super.zzb((zzbex<R, C>) ((Result) obj));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.zzyr.zza

    protected abstract void zza(C c) throws RemoteException;
}
