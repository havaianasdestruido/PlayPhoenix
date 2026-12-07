package com.google.android.gms.internal;

import android.content.Context;
import android.os.IBinder;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.internal.zzbfs;

/* loaded from: classes.dex */
public class zzbft extends zzbew<zzbfs> {
    public zzbft(Context context, com.google.android.gms.common.internal.zzg zzgVar, GoogleApiClient.ConnectionCallbacks connectionCallbacks, GoogleApiClient.OnConnectionFailedListener onConnectionFailedListener) {
        super(context, 78, zzgVar, connectionCallbacks, onConnectionFailedListener);
    }

    @Override // com.google.android.gms.common.internal.zzf
    protected String zzeK() {
        return "com.google.android.gms.search.nativeapi.internal.INativeApiService";
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.gms.common.internal.zzf
    /* renamed from: zzih */
    public zzbfs zzh(IBinder iBinder) {
        return zzbfs.zza.zzig(iBinder);
    }
    public void zza(zzgx zzgxVar) {  }
}
