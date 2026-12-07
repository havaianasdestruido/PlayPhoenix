package com.google.android.gms.internal;

import android.content.Context;
import android.os.IBinder;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.internal.zzbfh;

/* loaded from: classes.dex */
public class zzbfd extends zzbew<zzbfh> {
    public zzbfd(Context context, com.google.android.gms.common.internal.zzg zzgVar, GoogleApiClient.ConnectionCallbacks connectionCallbacks, GoogleApiClient.OnConnectionFailedListener onConnectionFailedListener) {
        super(context, 33, zzgVar, connectionCallbacks, onConnectionFailedListener);
    }

    @Override // com.google.android.gms.common.internal.zzf
    protected String zzeK() {
        return "com.google.android.gms.search.global.internal.IGlobalSearchAdminService";
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.gms.common.internal.zzf
    /* renamed from: zzhW */
    public zzbfh zzh(IBinder iBinder) {
        return zzbfh.zza.zzhY(iBinder);
    }
    public void zza(zzgx zzgxVar) {  }
}
