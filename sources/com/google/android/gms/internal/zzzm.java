package com.google.android.gms.internal;

import android.content.Context;
import android.os.Looper;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.Api.ApiOptions;
import com.google.android.gms.common.api.Result;
import com.google.android.gms.internal.zzyr;

/* loaded from: classes.dex */
public class zzzm<O extends Api.ApiOptions> extends zzzd {
    private final com.google.android.gms.common.api.zzd<O> zzaOn;

    public zzzm(com.google.android.gms.common.api.zzd<O> zzdVar) {
        super("Method is not supported by connectionless client. APIs supporting connectionless client must not call this method.");
        this.zzaOn = zzdVar;
    }

    @Override // com.google.android.gms.common.api.GoogleApiClient
    public Context getContext() {
        return this.zzaOn.getApplicationContext();
    }

    @Override // com.google.android.gms.common.api.GoogleApiClient
    public Looper getLooper() {
        return this.zzaOn.getLooper();
    }

    @Override // com.google.android.gms.common.api.GoogleApiClient
    public <A extends Api.zzb, R extends Result, T extends zzyr.zza<R, A>> T zza(T t) {
        return (T) this.zzaOn.doRead(t);
    }

    @Override // com.google.android.gms.common.api.GoogleApiClient
    public void zza(zzaaq zzaaqVar) {
    }

    @Override // com.google.android.gms.common.api.GoogleApiClient
    public <A extends Api.zzb, T extends zzyr.zza<? extends Result, A>> T zzb(T t) {
        return (T) this.zzaOn.doWrite((com.google.android.gms.common.api.zzd<O>) t);
    }

    @Override // com.google.android.gms.common.api.GoogleApiClient
    public void zzb(zzaaq zzaaqVar) {
    }
}
