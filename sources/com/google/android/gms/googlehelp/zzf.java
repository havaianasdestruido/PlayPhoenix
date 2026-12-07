package com.google.android.gms.googlehelp;

import com.google.protobuf.nano.ExtendableMessageNano;
import com.google.protobuf.nano.CodedInputByteBufferNano;
import java.io.IOException;

import android.content.Context;
import android.os.AsyncTask;
import android.os.Looper;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.PendingResult;
import com.google.android.gms.common.api.ResultCallback;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.util.zzt;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

/* loaded from: classes.dex */
public class zzf {
    public static final Api.zzf<com.google.android.gms.googlehelp.internal.common.zzb> zzaiF = new Api.zzf<>();
    public static final Api.zza<com.google.android.gms.googlehelp.internal.common.zzb, Api.ApiOptions.NoOptions> zzaiG = new Api.zza<com.google.android.gms.googlehelp.internal.common.zzb, Api.ApiOptions.NoOptions>() { // from class: com.google.android.gms.googlehelp.zzf.1
        @Override // com.google.android.gms.common.api.Api.zza
        /* renamed from: zzA */
        public com.google.android.gms.googlehelp.internal.common.zzb zza(Context context, Looper looper, com.google.android.gms.common.internal.zzg zzgVar, Api.ApiOptions.NoOptions noOptions, GoogleApiClient.ConnectionCallbacks connectionCallbacks, GoogleApiClient.OnConnectionFailedListener onConnectionFailedListener) {
            return new com.google.android.gms.googlehelp.internal.common.zzb(context, looper, zzgVar, connectionCallbacks, onConnectionFailedListener);
        }
    };
    public static final Api<Api.ApiOptions.NoOptions> API = new Api<>("Help.API", zzaiG, zzaiF);
    public static final zzd zzbyU = new com.google.android.gms.googlehelp.internal.common.zza();
    private static final Executor zzbyV = Executors.newSingleThreadExecutor();

    /* loaded from: classes.dex */
    public interface zza {
        void zzJs();

        PendingResult<Status> zzn(GoogleApiClient googleApiClient);
    }

    public static void zza(final GoogleApiClient googleApiClient, final zza zzaVar) {
        AsyncTask<Void, Void, Void> asyncTask = new AsyncTask<Void, Void, Void>() { // from class: com.google.android.gms.googlehelp.zzf.2
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // android.os.AsyncTask
            public Void doInBackground(Void... voidArr) {
                if (googleApiClient.blockingConnect().isSuccess()) {
                    zzaVar.zzn(googleApiClient).setResultCallback(new ResultCallback<com.google.android.gms.common.api.Status>() { // from class: com.google.android.gms.googlehelp.zzf.2.1
                        @Override // com.google.android.gms.common.api.ResultCallback
                        /* renamed from: zzx */
                        public void onResult(com.google.android.gms.common.api.Status status) {
                            if (!status.isSuccess()) {
                                zzaVar.zzJs();
                            }
                            googleApiClient.disconnect();
                        }
                    });
                    return null;
                }
                zzaVar.zzJs();
                googleApiClient.disconnect();
                return null;
            }
        };
        zzt.zzAP();
        asyncTask.executeOnExecutor(zzbyV, new Void[0]);
    }
    /* Phase01: decompiler dropped this nested proto message; structural stub */
    public static final class InterfaceC0020zzf extends ExtendableMessageNano<InterfaceC0020zzf> {
        public InterfaceC0020zzf clear() {
            return this;
        }

        @Override
        public InterfaceC0020zzf mergeFrom(CodedInputByteBufferNano input) throws IOException {
            return this;
        }
        }
}
