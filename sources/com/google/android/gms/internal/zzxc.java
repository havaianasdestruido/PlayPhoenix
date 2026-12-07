package com.google.android.gms.internal;

import android.os.RemoteException;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.Status;

/* loaded from: classes.dex */
public abstract class zzxc extends zzwu<Status> {
    public zzxc(GoogleApiClient googleApiClient) {
        super(googleApiClient);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.google.android.gms.internal.zzyr.zza
    public void zza(zzwx zzwxVar) throws RemoteException {
    }

    @Override // com.google.android.gms.internal.zzyt
    /* renamed from: zzd */
    public Status createFailedResult(Status status) {
        return status;
    }
}
