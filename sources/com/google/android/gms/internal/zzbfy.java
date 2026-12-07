package com.google.android.gms.internal;

import android.content.Context;
import android.os.IBinder;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.internal.zzbfx;

/* loaded from: classes.dex */
public class zzbfy extends zzbew<zzbfx> {
    public zzbfy(Context context, com.google.android.gms.common.internal.zzg zzgVar, GoogleApiClient.ConnectionCallbacks connectionCallbacks, GoogleApiClient.OnConnectionFailedListener onConnectionFailedListener) {
        super(context, 32, zzgVar, connectionCallbacks, onConnectionFailedListener);
    }

    @Override // com.google.android.gms.common.internal.zzf
    protected String zzeK() {
        return "com.google.android.gms.search.queries.internal.ISearchQueriesService";
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.gms.common.internal.zzf
    /* renamed from: zzik */
    public zzbfx zzh(IBinder iBinder) {
        return zzbfx.zza.zzij(iBinder);
    }
    public void zza(zzgx zzgxVar) {  }
}
