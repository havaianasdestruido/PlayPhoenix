package com.google.android.gms.appdatasearch;

import android.content.Context;
import android.os.Looper;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.internal.zzrl;
import com.google.android.gms.internal.zzrn;

/* loaded from: classes.dex */
public final class AppDataSearch {
    public static final Api.zzf<zzrl> zzafQ = new Api.zzf<>();
    private static final Api.zza<zzrl, Api.ApiOptions.NoOptions> zzafR = new Api.zza<zzrl, Api.ApiOptions.NoOptions>() { // from class: com.google.android.gms.appdatasearch.AppDataSearch.1
        @Override // com.google.android.gms.common.api.Api.zza
        public zzrl zza(Context context, Looper looper, com.google.android.gms.common.internal.zzg zzgVar, Api.ApiOptions.NoOptions noOptions, GoogleApiClient.ConnectionCallbacks connectionCallbacks, GoogleApiClient.OnConnectionFailedListener onConnectionFailedListener) {
            return new zzrl(context, looper, zzgVar, connectionCallbacks, onConnectionFailedListener);
        }
    };
    public static final Api<Api.ApiOptions.NoOptions> LIGHTWEIGHT_API = new Api<>("AppDataSearch.LIGHTWEIGHT_API", zzafR, zzafQ);
    public static final UsageReportingApi UsageReportingApi = new zzrn();
}
