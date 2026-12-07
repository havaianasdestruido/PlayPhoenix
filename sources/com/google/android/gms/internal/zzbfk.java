package com.google.android.gms.internal;

import android.content.Context;
import android.os.IBinder;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.internal.zzbfj;

/* loaded from: classes.dex */
public class zzbfk extends zzbew<zzbfj> {
    public zzbfk(Context context, com.google.android.gms.common.internal.zzg zzgVar, GoogleApiClient.ConnectionCallbacks connectionCallbacks, GoogleApiClient.OnConnectionFailedListener onConnectionFailedListener) {
        super(context, 66, zzgVar, connectionCallbacks, onConnectionFailedListener);
    }

    @Override // com.google.android.gms.common.internal.zzf
    protected String zzeK() {
        return "com.google.android.gms.search.ime.internal.IIMEUpdatesService";
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.gms.common.internal.zzf
    /* renamed from: zzib */
    public zzbfj zzh(IBinder iBinder) {
        return zzbfj.zza.zzia(iBinder);
    }
    public void zza(zzgx zzgxVar) {  }
}
