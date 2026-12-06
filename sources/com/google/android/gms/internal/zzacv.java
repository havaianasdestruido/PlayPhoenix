package com.google.android.gms.internal;

import android.os.RemoteException;
import com.google.android.gms.awareness.FenceApi;
import com.google.android.gms.awareness.fence.FenceQueryRequest;
import com.google.android.gms.awareness.fence.FenceQueryResult;
import com.google.android.gms.awareness.fence.FenceUpdateRequest;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.PendingResult;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.internal.zzaeg;

/* loaded from: classes.dex */
public class zzacv implements FenceApi {
    @Override // com.google.android.gms.awareness.FenceApi
    public PendingResult<FenceQueryResult> queryFences(GoogleApiClient googleApiClient, final FenceQueryRequest fenceQueryRequest) {
        return googleApiClient.zza((GoogleApiClient) new zzaeg.zzb(this, googleApiClient) { // from class: com.google.android.gms.internal.zzacv.2
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.google.android.gms.internal.zzyr.zza
            public void zza(zzaeh zzaehVar) throws RemoteException {
                zzaehVar.zza(this, (zzadc) fenceQueryRequest);
            }
        });
    }

    @Override // com.google.android.gms.awareness.FenceApi
    public PendingResult<Status> updateFences(GoogleApiClient googleApiClient, final FenceUpdateRequest fenceUpdateRequest) {
        return googleApiClient.zza((GoogleApiClient) new zzaeg.zze(this, googleApiClient) { // from class: com.google.android.gms.internal.zzacv.1
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.google.android.gms.internal.zzyr.zza
            public void zza(zzaeh zzaehVar) throws RemoteException {
                zzaehVar.zza(this, (zzadk) fenceUpdateRequest);
            }
        });
    }
}
