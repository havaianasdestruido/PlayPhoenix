package com.google.android.gms.auth.api;

import android.content.Context;
import android.os.Looper;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.internal.zzg;
import com.google.android.gms.internal.zzti;

/* loaded from: classes.dex */
public final class zza {
    public static final Api.zzf<zzti> zzalq = new Api.zzf<>();
    private static final Api.zza<zzti, AuthProxyOptions> zzalr = new Api.zza<zzti, AuthProxyOptions>() { // from class: com.google.android.gms.auth.api.zza.1
        @Override // com.google.android.gms.common.api.Api.zza
        public zzti zza(Context context, Looper looper, zzg zzgVar, AuthProxyOptions authProxyOptions, GoogleApiClient.ConnectionCallbacks connectionCallbacks, GoogleApiClient.OnConnectionFailedListener onConnectionFailedListener) {
            return new zzti(context, looper, zzgVar, authProxyOptions, connectionCallbacks, onConnectionFailedListener);
        }
    };
    public static final Api<AuthProxyOptions> API = new Api<>("Auth.PROXY_API", zzalr, zzalq);
}
