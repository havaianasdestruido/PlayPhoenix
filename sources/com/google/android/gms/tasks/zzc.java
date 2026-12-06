package com.google.android.gms.tasks;

import java.util.concurrent.Executor;

/* loaded from: classes.dex */
class zzc<TResult> implements zzf<TResult> {
    private final Executor zzajg;
    private OnCompleteListener<TResult> zzcEv;
    private final Object zzrU = new Object();

    public zzc(Executor executor, OnCompleteListener<TResult> onCompleteListener) {
        this.zzajg = executor;
        this.zzcEv = onCompleteListener;
    }

    @Override // com.google.android.gms.tasks.zzf
    public void onComplete(final Task<TResult> task) {
        synchronized (this.zzrU) {
            if (this.zzcEv == null) {
                return;
            }
            this.zzajg.execute(new Runnable() { // from class: com.google.android.gms.tasks.zzc.1
                @Override // java.lang.Runnable
                public void run() {
                    synchronized (zzc.this.zzrU) {
                        if (zzc.this.zzcEv != null) {
                            zzc.this.zzcEv.onComplete(task);
                        }
                    }
                }
            });
        }
    }
}
