package com.google.android.gms.internal;

import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Looper;
import com.google.android.gms.auth.api.Auth;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.internal.zzte;

/* loaded from: classes.dex */
public final class zzsx extends com.google.android.gms.common.internal.zzl<zzte> {
    private final Auth.AuthCredentialsOptions zzamf;

    public zzsx(Context context, Looper looper, com.google.android.gms.common.internal.zzg zzgVar, Auth.AuthCredentialsOptions authCredentialsOptions, GoogleApiClient.ConnectionCallbacks connectionCallbacks, GoogleApiClient.OnConnectionFailedListener onConnectionFailedListener) {
        super(context, looper, 68, zzgVar, connectionCallbacks, onConnectionFailedListener);
        this.zzamf = authCredentialsOptions;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.gms.common.internal.zzf
    /* renamed from: zzaQ */
    public zzte zzh(IBinder iBinder) {
        return zzte.zza.zzaS(iBinder);
    }

    @Override // com.google.android.gms.common.internal.zzf
    protected String zzeJ() {
        return "com.google.android.gms.auth.api.credentials.service.START";
    }

    @Override // com.google.android.gms.common.internal.zzf
    protected String zzeK() {
        return "com.google.android.gms.auth.api.credentials.internal.ICredentialsService";
    }

    @Override // com.google.android.gms.common.internal.zzf
    protected Bundle zzql() {
        Auth.AuthCredentialsOptions authCredentialsOptions = this.zzamf;
        return authCredentialsOptions == null ? new Bundle() : authCredentialsOptions.zzql();
    }
    public void zza(zzgx zzgxVar) {  }
}
