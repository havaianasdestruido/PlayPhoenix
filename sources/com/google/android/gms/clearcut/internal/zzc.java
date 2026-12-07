package com.google.android.gms.clearcut.internal;

import android.content.Context;
import android.os.IBinder;
import android.os.Looper;
import android.os.RemoteException;
import com.google.android.gms.clearcut.LogEventParcelable;
import com.google.android.gms.clearcut.internal.zzh;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.internal.zzl;

/* loaded from: classes.dex */
public class zzc extends zzl<com.google.android.gms.clearcut.internal.zzh> {
    public zzc(Context context, Looper looper, com.google.android.gms.common.internal.zzg zzgVar, GoogleApiClient.ConnectionCallbacks connectionCallbacks, GoogleApiClient.OnConnectionFailedListener onConnectionFailedListener) {
        super(context, looper, 40, zzgVar, connectionCallbacks, onConnectionFailedListener);
    }

    public void zza(com.google.android.gms.clearcut.internal.zzg zzgVar, LogEventParcelable logEventParcelable) throws RemoteException {
        ((com.google.android.gms.clearcut.internal.zzh) zzzw()).zza(zzgVar, logEventParcelable);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.gms.common.internal.zzf
    /* renamed from: zzcS */
    public com.google.android.gms.clearcut.internal.zzh zzh(IBinder iBinder) {
        return com.google.android.gms.clearcut.internal.zzh.zza.zzcW(iBinder);
    }

    @Override // com.google.android.gms.common.internal.zzf
    protected String zzeJ() {
        return "com.google.android.gms.clearcut.service.START";
    }

    @Override // com.google.android.gms.common.internal.zzf
    protected String zzeK() {
        return "com.google.android.gms.clearcut.internal.IClearcutLoggerService";
    }
}
