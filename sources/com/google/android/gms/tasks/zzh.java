package com.google.android.gms.tasks;

import com.google.android.gms.common.internal.zzac;
import java.util.concurrent.Executor;

/* loaded from: classes.dex */
final class zzh<TResult> extends Task<TResult> {
    private TResult zzbzK;
    private boolean zzcEG;
    private Exception zzcEH;
    private final Object zzrU = new Object();
    private final zzg<TResult> zzcEF = new zzg<>();

    private void zzaaD() {
        zzac.zza(this.zzcEG, "Task is not yet complete");
    }

    private void zzaaE() {
        zzac.zza(!this.zzcEG, "Task is already complete");
    }

    private void zzaaF() {
        synchronized (this.zzrU) {
            if (this.zzcEG) {
                this.zzcEF.zza(this);
            }
        }
    }

    @Override // com.google.android.gms.tasks.Task
    public Task<TResult> addOnCompleteListener(OnCompleteListener<TResult> onCompleteListener) {
        return addOnCompleteListener(TaskExecutors.MAIN_THREAD, onCompleteListener);
    }

    @Override // com.google.android.gms.tasks.Task
    public Task<TResult> addOnCompleteListener(Executor executor, OnCompleteListener<TResult> onCompleteListener) {
        this.zzcEF.zza(new zzc(executor, onCompleteListener));
        zzaaF();
        return this;
    }

    @Override // com.google.android.gms.tasks.Task
    public Exception getException() {
        Exception exc;
        synchronized (this.zzrU) {
            exc = this.zzcEH;
        }
        return exc;
    }

    @Override // com.google.android.gms.tasks.Task
    public TResult getResult() {
        TResult tresult;
        synchronized (this.zzrU) {
            zzaaD();
            if (this.zzcEH != null) {
                throw new RuntimeExecutionException(this.zzcEH);
            }
            tresult = this.zzbzK;
        }
        return tresult;
    }

    @Override // com.google.android.gms.tasks.Task
    public boolean isSuccessful() {
        boolean z;
        synchronized (this.zzrU) {
            z = this.zzcEG && this.zzcEH == null;
        }
        return z;
    }

    public void setException(Exception exc) {
        zzac.zzb(exc, "Exception must not be null");
        synchronized (this.zzrU) {
            zzaaE();
            this.zzcEG = true;
            this.zzcEH = exc;
        }
        this.zzcEF.zza(this);
    }

    public void setResult(TResult tresult) {
        synchronized (this.zzrU) {
            zzaaE();
            this.zzcEG = true;
            this.zzbzK = tresult;
        }
        this.zzcEF.zza(this);
    }

    public boolean trySetException(Exception exc) {
        zzac.zzb(exc, "Exception must not be null");
        synchronized (this.zzrU) {
            if (this.zzcEG) {
                return false;
            }
            this.zzcEG = true;
            this.zzcEH = exc;
            this.zzcEF.zza(this);
            return true;
        }
    }
}
