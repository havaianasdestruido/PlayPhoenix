package com.google.android.gms.internal;

import android.os.RemoteException;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.PendingResult;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.internal.zzabi;
import com.google.android.gms.internal.zzyr;

/* loaded from: classes.dex */
public final class zzabh implements zzabg {

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class zza extends zzabe {
        private final zzyr.zzb<Status> zzaOS;

        public zza(zzyr.zzb<Status> zzbVar) {
            this.zzaOS = zzbVar;
        }

        @Override // com.google.android.gms.internal.zzabe, com.google.android.gms.internal.zzabk
        public void zzgh(int i) throws RemoteException {
            this.zzaOS.setResult(new Status(i));
        }
    }

    @Override // com.google.android.gms.internal.zzabg
    public PendingResult<Status> zzi(GoogleApiClient googleApiClient) {
        return googleApiClient.zzb((GoogleApiClient) new zzabi.zza(this, googleApiClient) { // from class: com.google.android.gms.internal.zzabh.1
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.google.android.gms.internal.zzyr.zza
            public void zza(zzabj zzabjVar) throws RemoteException {
                ((zzabl) zzabjVar.zzzw()).zza(new zza(this));
            }
        });
    }
}
