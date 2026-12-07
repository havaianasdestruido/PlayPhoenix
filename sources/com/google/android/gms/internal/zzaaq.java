package com.google.android.gms.internal;

import android.os.Handler;
import android.os.Message;
import android.util.Log;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.PendingResult;
import com.google.android.gms.common.api.Releasable;
import com.google.android.gms.common.api.Result;
import com.google.android.gms.common.api.ResultCallback;
import com.google.android.gms.common.api.ResultCallbacks;
import com.google.android.gms.common.api.ResultTransform;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.TransformedResult;
import java.lang.ref.WeakReference;

/* loaded from: classes.dex */
public class zzaaq<R extends Result> extends TransformedResult<R> implements ResultCallback<R> {
    private final WeakReference<GoogleApiClient> zzaAq;
    private final Object zzaLL;
    private ResultTransform<? super R, ? extends Result> zzaOU;
    private zzaaq<? extends Result> zzaOV;
    private volatile ResultCallbacks<? super R> zzaOW;
    private PendingResult<R> zzaOX;
    private Status zzaOY;
    private final zza zzaOZ;
    private boolean zzaPa;

    /* loaded from: classes.dex */
    private final class zza extends Handler {
        final /* synthetic */ zzaaq zzaPc;

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            int i = message.what;
            if (i == 0) {
                PendingResult<?> pendingResult = (PendingResult) message.obj;
                synchronized (this.zzaPc.zzaLL) {
                    if (pendingResult == null) {
                        this.zzaPc.zzaOV.zzS(new Status(13, "Transform returned null"));
                    } else if (pendingResult instanceof zzaag) {
                        this.zzaPc.zzaOV.zzS(((zzaag) pendingResult).getStatus());
                    } else {
                        this.zzaPc.zzaOV.zza(pendingResult);
                    }
                }
            } else if (i == 1) {
                RuntimeException runtimeException = (RuntimeException) message.obj;
                String valueOf = String.valueOf(runtimeException.getMessage());
                Log.e("TransformedResultImpl", valueOf.length() != 0 ? "Runtime exception on the transformation worker thread: ".concat(valueOf) : new String("Runtime exception on the transformation worker thread: "));
                throw runtimeException;
            } else {
                int i2 = message.what;
                StringBuilder sb = new StringBuilder(70);
                sb.append("TransformationResultHandler received unknown message type: ");
                sb.append(i2);
                Log.e("TransformedResultImpl", sb.toString());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzS(Status status) {
        synchronized (this.zzaLL) {
            this.zzaOY = status;
            zzT(status);
        }
    }

    private void zzT(Status status) {
        synchronized (this.zzaLL) {
            if (this.zzaOU != null) {
                Status onFailure = this.zzaOU.onFailure(status);
                com.google.android.gms.common.internal.zzac.zzb(onFailure, "onFailure must not return null");
                this.zzaOV.zzS(onFailure);
            } else if (zzyR()) {
                this.zzaOW.onFailure(status);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzd(Result result) {
        if (result instanceof Releasable) {
            try {
                ((Releasable) result).release();
            } catch (RuntimeException e) {
                String valueOf = String.valueOf(result);
                StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 18);
                sb.append("Unable to release ");
                sb.append(valueOf);
                Log.w("TransformedResultImpl", sb.toString(), e);
            }
        }
    }

    private void zzyP() {
        if (this.zzaOU == null && this.zzaOW == null) {
            return;
        }
        GoogleApiClient googleApiClient = this.zzaAq.get();
        if (!this.zzaPa && this.zzaOU != null && googleApiClient != null) {
            googleApiClient.zza(this);
            this.zzaPa = true;
        }
        Status status = this.zzaOY;
        if (status != null) {
            zzT(status);
            return;
        }
        PendingResult<R> pendingResult = this.zzaOX;
        if (pendingResult != null) {
            pendingResult.setResultCallback(this);
        }
    }

    private boolean zzyR() {
        return (this.zzaOW == null || this.zzaAq.get() == null) ? false : true;
    }

    @Override // com.google.android.gms.common.api.ResultCallback
    public void onResult(final R r) {
        synchronized (this.zzaLL) {
            if (!r.getStatus().isSuccess()) {
                zzS(r.getStatus());
                zzd(r);
            } else if (this.zzaOU != null) {
                zzaaf.zzyh().submit(new Runnable() { // from class: com.google.android.gms.internal.zzaaq.1
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // java.lang.Runnable
                    public void run() {
                        GoogleApiClient googleApiClient;
                        try {
                            try {
                                zzyt.zzaLK.set(true);
                                zzaaq.this.zzaOZ.sendMessage(zzaaq.this.zzaOZ.obtainMessage(0, zzaaq.this.zzaOU.onSuccess(r)));
                                zzyt.zzaLK.set(false);
                                zzaaq.this.zzd(r);
                                googleApiClient = (GoogleApiClient) zzaaq.this.zzaAq.get();
                                if (googleApiClient == null) {
                                    return;
                                }
                            } catch (RuntimeException e) {
                                zzaaq.this.zzaOZ.sendMessage(zzaaq.this.zzaOZ.obtainMessage(1, e));
                                zzyt.zzaLK.set(false);
                                zzaaq.this.zzd(r);
                                googleApiClient = (GoogleApiClient) zzaaq.this.zzaAq.get();
                                if (googleApiClient == null) {
                                    return;
                                }
                            }
                            googleApiClient.zzb(zzaaq.this);
                        } catch (Throwable th) {
                            zzyt.zzaLK.set(false);
                            zzaaq.this.zzd(r);
                            GoogleApiClient googleApiClient2 = (GoogleApiClient) zzaaq.this.zzaAq.get();
                            if (googleApiClient2 != null) {
                                googleApiClient2.zzb(zzaaq.this);
                            }
                            throw th;
                        }
                    }
                });
            } else if (zzyR()) {
                this.zzaOW.onSuccess(r);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void zza(PendingResult<?> pendingResult) {
        synchronized (this.zzaLL) {
            this.zzaOX = (PendingResult<R>) pendingResult;
            zzyP();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void zzyQ() {
        this.zzaOW = null;
    }
}
