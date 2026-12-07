package com.google.android.gms.internal;

import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Looper;
import android.text.TextUtils;
import com.google.android.gms.auth.api.AuthProxyOptions;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.internal.zztk;

/* loaded from: classes.dex */
public final class zzti extends com.google.android.gms.common.internal.zzl<zztk> {
    private final Bundle zzals;

    public zzti(Context context, Looper looper, com.google.android.gms.common.internal.zzg zzgVar, AuthProxyOptions authProxyOptions, GoogleApiClient.ConnectionCallbacks connectionCallbacks, GoogleApiClient.OnConnectionFailedListener onConnectionFailedListener) {
        super(context, looper, 16, zzgVar, connectionCallbacks, onConnectionFailedListener);
        this.zzals = authProxyOptions == null ? new Bundle() : authProxyOptions.getAuthenticationOptions();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.gms.common.internal.zzf
    /* renamed from: zzaT */
    public zztk zzh(IBinder iBinder) {
        return zztk.zza.zzaV(iBinder);
    }

    @Override // com.google.android.gms.common.internal.zzf
    protected String zzeJ() {
        return "com.google.android.gms.auth.service.START";
    }

    @Override // com.google.android.gms.common.internal.zzf
    protected String zzeK() {
        return "com.google.android.gms.auth.api.internal.IAuthService";
    }

    @Override // com.google.android.gms.common.internal.zzf, com.google.android.gms.common.api.Api.zze
    public boolean zzqB() {
        com.google.android.gms.common.internal.zzg zzzQ = zzzQ();
        return (TextUtils.isEmpty(zzzQ.getAccountName()) || zzzQ.zzc(com.google.android.gms.auth.api.zza.API).isEmpty()) ? false : true;
    }

    @Override // com.google.android.gms.common.internal.zzf
    protected Bundle zzql() {
        return this.zzals;
    }
    public void zza(zzgx zzgxVar) {  }
}
