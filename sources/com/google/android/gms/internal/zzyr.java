package com.google.android.gms.internal;

import android.os.DeadObjectException;
import android.os.RemoteException;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.Result;
import com.google.android.gms.common.api.Status;

/* loaded from: classes.dex */
public class zzyr {

    /* loaded from: classes.dex */
    public static abstract class zza<R extends Result, A extends Api.zzb> extends zzyt<R> implements zzb<R> {
        private final Api<?> zzaHI;
        private final Api.zzc<A> zzaLC;

        /* JADX INFO: Access modifiers changed from: protected */
        public zza(Api<?> api, GoogleApiClient googleApiClient) {
            super((GoogleApiClient) com.google.android.gms.common.internal.zzac.zzb(googleApiClient, "GoogleApiClient must not be null"));
            this.zzaLC = (Api.zzc<A>) api.zzwS();
            this.zzaHI = api;
        }

        private void zze(RemoteException remoteException) {
            zzP(new Status(8, remoteException.getLocalizedMessage(), null));
        }

        public final Api<?> getApi() {
            return this.zzaHI;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.android.gms.internal.zzyr.zzb
        public void setResult(R r) {
            super.zzb(r);
        }

        public final void zzP(Status status) {
            com.google.android.gms.common.internal.zzac.zzb(!status.isSuccess(), "Failed result must not be success");
            zzb(createFailedResult(status));
        }

        protected abstract void zza(A a2) throws RemoteException;

        public final void zzb(A a2) throws DeadObjectException {
            try {
                zza(a2);
            } catch (DeadObjectException e) {
                zze(e);
                throw e;
            } catch (RemoteException e2) {
                zze(e2);
            }
        }

        public final Api.zzc<A> zzwS() {
            return this.zzaLC;
        }
    }

    /* loaded from: classes.dex */
    public interface zzb<R> {
        void setResult(R r);
    }
}
