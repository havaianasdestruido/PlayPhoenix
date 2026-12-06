package com.google.android.gms.udc;

import android.content.Context;
import android.os.Looper;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.internal.zzbrm;
import com.google.android.gms.internal.zzbro;

/* loaded from: classes.dex */
public final class Udc {
    public static final Api.zzf<zzbro> zzaiF = new Api.zzf<>();
    static final Api.zza<zzbro, Api.ApiOptions.NoOptions> zzaiG = new Api.zza<zzbro, Api.ApiOptions.NoOptions>() { // from class: com.google.android.gms.udc.Udc.1
        @Override // com.google.android.gms.common.api.Api.zza
        /* renamed from: zzae */
        public zzbro zza(Context context, Looper looper, com.google.android.gms.common.internal.zzg zzgVar, Api.ApiOptions.NoOptions noOptions, GoogleApiClient.ConnectionCallbacks connectionCallbacks, GoogleApiClient.OnConnectionFailedListener onConnectionFailedListener) {
            return new zzbro(context, looper, zzgVar, connectionCallbacks, onConnectionFailedListener);
        }
    };
    public static final Api<Api.ApiOptions.NoOptions> API = new Api<>("Udc.API", zzaiG, zzaiF);
    public static final UdcApi UdcApi = new zzbrm();
}
