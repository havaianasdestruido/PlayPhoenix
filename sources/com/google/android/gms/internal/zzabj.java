package com.google.android.gms.internal;

import android.content.Context;
import android.os.IBinder;
import android.os.Looper;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.internal.zzabl;

/* loaded from: classes.dex */
public class zzabj extends com.google.android.gms.common.internal.zzl<zzabl> {
    public zzabj(Context context, Looper looper, com.google.android.gms.common.internal.zzg zzgVar, GoogleApiClient.ConnectionCallbacks connectionCallbacks, GoogleApiClient.OnConnectionFailedListener onConnectionFailedListener) {
        super(context, looper, 39, zzgVar, connectionCallbacks, onConnectionFailedListener);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.gms.common.internal.zzf
    /* renamed from: zzdm */
    public zzabl zzh(IBinder iBinder) {
        return zzabl.zza.zzdo(iBinder);
    }

    @Override // com.google.android.gms.common.internal.zzf
    public String zzeJ() {
        return "com.google.android.gms.common.service.START";
    }

    @Override // com.google.android.gms.common.internal.zzf
    protected String zzeK() {
        return "com.google.android.gms.common.internal.service.ICommonService";
    }
    public void zza(zzgx zzgxVar) {  }
}
