package com.google.android.gms.internal;

import android.content.Context;
import android.os.Looper;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.GoogleApiClient;

/* loaded from: classes.dex */
public final class zzabf {
    public static final Api.zzf<zzabj> zzaiF = new Api.zzf<>();
    private static final Api.zza<zzabj, Api.ApiOptions.NoOptions> zzaiG = new Api.zza<zzabj, Api.ApiOptions.NoOptions>() { // from class: com.google.android.gms.internal.zzabf.1
        @Override // com.google.android.gms.common.api.Api.zza
        /* renamed from: zzn */
        public zzabj zza(Context context, Looper looper, com.google.android.gms.common.internal.zzg zzgVar, Api.ApiOptions.NoOptions noOptions, GoogleApiClient.ConnectionCallbacks connectionCallbacks, GoogleApiClient.OnConnectionFailedListener onConnectionFailedListener) {
            return new zzabj(context, looper, zzgVar, connectionCallbacks, onConnectionFailedListener);
        }
    };
    public static final Api<Api.ApiOptions.NoOptions> API = new Api<>("Common.API", zzaiG, zzaiF);
    public static final zzabg zzaSO = new zzabh();
}
