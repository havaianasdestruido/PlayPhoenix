package com.google.android.gms.wearable.internal;

import android.os.RemoteException;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.PendingResult;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.internal.zzyr;
import com.google.android.gms.internal.zzzw;

/* loaded from: classes.dex */
final class zzb<T> extends zzm<Status> {
    private zza<T> cP;
    private T mListener;
    private zzzw<T> zzaOL;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public interface zza<T> {
        void zza(zzcv zzcvVar, com.google.android.gms.internal.zzyr.zzb<Status> zzbVar, T t, zzzw<T> zzzwVar) throws RemoteException;
    }

    private zzb(GoogleApiClient googleApiClient, T t, zzzw<T> zzzwVar, zza<T> zzaVar) {
        super(googleApiClient);
        this.mListener = (T) com.google.android.gms.common.internal.zzac.zzC(t);
        this.zzaOL = (zzzw) com.google.android.gms.common.internal.zzac.zzC(zzzwVar);
        this.cP = (zza) com.google.android.gms.common.internal.zzac.zzC(zzaVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static <T> PendingResult<Status> zza(GoogleApiClient googleApiClient, zza<T> zzaVar, T t) {
        return googleApiClient.zza(new com.google.android.gms.wearable.internal.zzb(googleApiClient, t, googleApiClient.zzu(t), zzaVar));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.gms.internal.zzyr.zza
    public void zza(zzcv zzcvVar) throws RemoteException {
        this.cP.zza(zzcvVar, this, this.mListener, this.zzaOL);
        this.mListener = null;
        this.zzaOL = null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.gms.internal.zzyt
    /* renamed from: zzd */
    public Status createFailedResult(Status status) {
        this.mListener = null;
        this.zzaOL = null;
        return status;
    }
}
