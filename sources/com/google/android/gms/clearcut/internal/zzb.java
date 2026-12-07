package com.google.android.gms.clearcut.internal;

import android.content.Context;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.clearcut.ClearcutLogger;
import com.google.android.gms.clearcut.ClearcutLoggerApi;
import com.google.android.gms.clearcut.LogEventParcelable;
import com.google.android.gms.clearcut.internal.zzg;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.PendingResult;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.internal.zzcgg;
import com.google.android.gms.internal.zzym;
import com.google.android.gms.internal.zzyr;

/* loaded from: classes.dex */
public class zzb extends com.google.android.gms.common.api.zzd<Api.ApiOptions.NoOptions> implements ClearcutLoggerApi {

    /* loaded from: classes.dex */
    static class zza extends zzg.zza {
        zza() {
        }

        @Override // com.google.android.gms.clearcut.internal.zzg
        public void zzI(Status status) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.android.gms.clearcut.internal.zzg
        public void zzJ(Status status) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.android.gms.clearcut.internal.zzg
        public void zzK(Status status) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.android.gms.clearcut.internal.zzg
        public void zza(Status status, long j) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.android.gms.clearcut.internal.zzg
        public void zzb(Status status, long j) {
            throw new UnsupportedOperationException();
        }
    }

    /* loaded from: classes.dex */
    static final class zzd extends zzyr.zza<Status, zzc> {
        private final LogEventParcelable zzaJD;

        zzd(LogEventParcelable logEventParcelable, GoogleApiClient googleApiClient) {
            super(ClearcutLogger.API, googleApiClient);
            this.zzaJD = logEventParcelable;
        }

        @Override // com.google.android.gms.internal.zzyr.zza, com.google.android.gms.internal.zzyr.zzb
        public void setResult(Status obj) {
            super.zzb((zzd) ((Status) obj));
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.android.gms.internal.zzyr.zza
        public void zza(zzc zzcVar) throws RemoteException {
            zza zzaVar = new zza() { // from class: com.google.android.gms.clearcut.internal.zzb.zzd.1
                @Override // com.google.android.gms.clearcut.internal.zzb.zza, com.google.android.gms.clearcut.internal.zzg
                public void zzI(Status status) {
                    zzd.this.zzb((zzd) status);
                }
            };
            try {
                com.google.android.gms.clearcut.internal.zzb.zza(this.zzaJD);
                zzcVar.zza((com.google.android.gms.common.internal.zzf.zzg) (Object) zzaVar, this.zzaJD);
            } catch (RuntimeException e) {
                Log.e("ClearcutLoggerApiImpl", "derived ClearcutLogger.MessageProducer ", e);
                zzP(new Status(10, "MessageProducer"));
            }
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.android.gms.internal.zzyt
        /* renamed from: zzd */
        public Status zzbS(Status status) {
            return status;
        }
    }

    zzb(Context context) {
        super(context, ClearcutLogger.API, (Api.ApiOptions) null, new zzym());
    }

    static void zza(LogEventParcelable logEventParcelable) {
        if (logEventParcelable.extensionProducer != null && logEventParcelable.logEvent.GW.length == 0) {
            logEventParcelable.logEvent.GW = logEventParcelable.extensionProducer.toProtoBytes();
        }
        if (logEventParcelable.clientVisualElementsProducer != null && logEventParcelable.logEvent.Hd.length == 0) {
            logEventParcelable.logEvent.Hd = logEventParcelable.clientVisualElementsProducer.toProtoBytes();
        }
        logEventParcelable.logEventBytes = zzcgg.zzf(logEventParcelable.logEvent);
    }

    public static ClearcutLoggerApi zzaK(Context context) {
        return new zzb(context);
    }

    @Override // com.google.android.gms.clearcut.ClearcutLoggerApi
    public PendingResult<Status> logEvent(LogEventParcelable logEventParcelable) {
        return doBestEffortWrite(new zzd(logEventParcelable, asGoogleApiClient()));
    }
}
