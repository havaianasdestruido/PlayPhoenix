package com.google.android.gms.internal;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.RemoteException;
import com.google.android.gms.awareness.AwarenessOptions;
import com.google.android.gms.awareness.fence.AwarenessFenceListener;
import com.google.android.gms.awareness.fence.FenceQueryResult;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.contextmanager.CurrentContextResult;
import com.google.android.gms.internal.zzaek;
import com.google.android.gms.internal.zzaen;
import com.google.android.gms.internal.zzcd;
import com.google.android.gms.internal.zzyr;

/* loaded from: classes.dex */
public class zzaeh extends com.google.android.gms.common.internal.zzl<zzaen> {
    private static zzcd.zza zzaXw = zzcd.zza.zzrm;
    private final zzaei zzaXx;
    private zzcn<AwarenessFenceListener, zzacx> zzaXz;
    private final Looper zzrD;

    public zzaeh(Context context, Looper looper, com.google.android.gms.common.internal.zzg zzgVar, AwarenessOptions awarenessOptions, GoogleApiClient.ConnectionCallbacks connectionCallbacks, GoogleApiClient.OnConnectionFailedListener onConnectionFailedListener) {
        super(context, looper, 47, zzgVar, connectionCallbacks, onConnectionFailedListener);
        this.zzrD = looper;
        String str = zzgVar.getAccount() == null ? "@@ContextManagerNullAccount@@" : zzgVar.getAccount().name;
        this.zzaXx = awarenessOptions == null ? zzaei.zzI(context, str) : zzaei.zza(context, str, awarenessOptions);
    }

    private zzcn<AwarenessFenceListener, zzacx> zzCt() {
        if (this.zzaXz == null) {
            this.zzaXz = new zzcn<>(this.zzrD, zzacx.zzaWx);
        }
        return this.zzaXz;
    }

    public static Handler zza(Looper looper) {
        zzcd.zza zzaVar = zzaXw;
        return zzaVar == null ? zzcd.zza.zzrm.zza(looper) : zzaVar.zza(looper);
    }

    public void zza(zzyr.zzb<FenceQueryResult> zzbVar, zzadc zzadcVar) throws RemoteException {
        zzzv();
        ((zzaen) zzzw()).zza(zzaek.zzi(zzbVar), this.zzaXx.packageName, this.zzaXx.accountName, this.zzaXx.moduleId, zzadcVar);
    }

    public void zza(zzyr.zzb<Status> zzbVar, zzadk zzadkVar) throws RemoteException {
        zzzv();
        zzadkVar.zza(zzCt());
        ((zzaen) zzzw()).zza(zzaek.zza(zzbVar, (zzaek.zza) null), this.zzaXx.packageName, this.zzaXx.accountName, this.zzaXx.moduleId, zzadkVar);
    }

    public void zzb(zzyr.zzb<CurrentContextResult> zzbVar, zzaed zzaedVar) throws RemoteException {
        zzzv();
        ((zzaen) zzzw()).zza(zzaek.zzg(zzbVar), this.zzaXx.packageName, this.zzaXx.accountName, this.zzaXx.moduleId, zzaedVar);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.gms.common.internal.zzf
    /* renamed from: zzdv */
    public zzaen zzh(IBinder iBinder) {
        return zzaen.zza.zzdy(iBinder);
    }

    @Override // com.google.android.gms.common.internal.zzf
    protected String zzeJ() {
        return "com.google.android.contextmanager.service.ContextManagerService.START";
    }

    @Override // com.google.android.gms.common.internal.zzf
    protected String zzeK() {
        return "com.google.android.gms.contextmanager.internal.IContextManagerService";
    }

    @Override // com.google.android.gms.common.internal.zzf
    protected Bundle zzql() {
        Bundle bundle = new Bundle();
        bundle.putByteArray("com.google.android.contextmanager.service.args", this.zzaXx.toByteArray());
        return bundle;
    }

    @Override // com.google.android.gms.common.internal.zzf
    public boolean zzzx() {
        return false;
    }
}
