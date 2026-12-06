package com.google.firebase.appindexing.internal;

import android.content.Context;
import android.os.IBinder;
import android.os.Looper;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.firebase.appindexing.internal.zzl;

/* loaded from: classes2.dex */
public class zzc extends com.google.android.gms.common.internal.zzl<zzl> {
    private static final Api.zzf<zzc> zzaiF = new Api.zzf<>();
    private static final Api.zza<zzc, Api.ApiOptions.NoOptions> zzaiG = new Api.zza<zzc, Api.ApiOptions.NoOptions>() { // from class: com.google.firebase.appindexing.internal.zzc.1
        @Override // com.google.android.gms.common.api.Api.zza
        /* renamed from: zzag */
        public zzc zza(Context context, Looper looper, com.google.android.gms.common.internal.zzg zzgVar, Api.ApiOptions.NoOptions noOptions, GoogleApiClient.ConnectionCallbacks connectionCallbacks, GoogleApiClient.OnConnectionFailedListener onConnectionFailedListener) {
            return new zzc(context, looper, zzgVar, connectionCallbacks, onConnectionFailedListener);
        }
    };
    static final Api<Api.ApiOptions.NoOptions> API = new Api<>("AppIndexing.API", zzaiG, zzaiF);

    public zzc(Context context, Looper looper, com.google.android.gms.common.internal.zzg zzgVar, GoogleApiClient.ConnectionCallbacks connectionCallbacks, GoogleApiClient.OnConnectionFailedListener onConnectionFailedListener) {
        super(context, looper, 113, zzgVar, connectionCallbacks, onConnectionFailedListener);
    }

    @Override // com.google.android.gms.common.internal.zzf
    protected String zzeJ() {
        return "com.google.android.gms.icing.APP_INDEXING_SERVICE";
    }

    @Override // com.google.android.gms.common.internal.zzf
    protected String zzeK() {
        return "com.google.firebase.appindexing.internal.IAppIndexingService";
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.gms.common.internal.zzf
    /* renamed from: zzjB */
    public zzl zzh(IBinder iBinder) {
        return zzl.zza.zzjD(iBinder);
    }
}
