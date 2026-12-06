package com.google.firebase.appindexing.internal;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.RemoteException;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.internal.zzaao;
import com.google.android.gms.internal.zzzp;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.appindexing.FirebaseAppIndex;
import com.google.firebase.appindexing.FirebaseAppIndexingInvalidArgumentException;
import com.google.firebase.appindexing.Indexable;
import java.util.concurrent.Executor;

/* loaded from: classes2.dex */
public final class zzd extends FirebaseAppIndex {
    private zzc ie;

    /* loaded from: classes2.dex */
    private static class zza extends com.google.android.gms.common.api.zzd<Api.ApiOptions.NoOptions> {
        public zza(Context context) {
            super(context, com.google.firebase.appindexing.internal.zzc.API, null, Looper.getMainLooper(), new com.google.firebase.zza());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public static abstract class zzb extends zzaao<com.google.firebase.appindexing.internal.zzc, Status> {
        private TaskCompletionSource<Status> zzamh;

        private zzb() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.android.gms.internal.zzaao
        public final void zza(com.google.firebase.appindexing.internal.zzc zzcVar, TaskCompletionSource<Status> taskCompletionSource) throws RemoteException {
            this.zzamh = taskCompletionSource;
            zza((zzl) zzcVar.zzzw());
        }

        protected abstract void zza(zzl zzlVar) throws RemoteException;

        protected zzzp zzadK() {
            return new zzzp.zza() { // from class: com.google.firebase.appindexing.internal.zzd.zzb.1
                @Override // com.google.android.gms.internal.zzzp
                public void zzx(Status status) throws RemoteException {
                    zzb.this.zzamh.setResult(status);
                }
            };
        }
    }

    /* loaded from: classes2.dex */
    static class zzc implements OnCompleteListener<Void>, Executor {
        public static int MAX_RETRIES = 10;
        public static long ij = 250;
        public static double ik = 1.5d;
        public static double il = 0.25d;
        private Task<Void> im = null;
        private final Handler mHandler;
        private final com.google.android.gms.common.api.zzd<?> zzaOK;

        public zzc(com.google.android.gms.common.api.zzd<?> zzdVar) {
            this.zzaOK = zzdVar;
            this.mHandler = new Handler(zzdVar.getLooper());
        }

        static long zzAx(int i) {
            double d = ij;
            double pow = Math.pow(ik, i);
            Double.isNaN(d);
            return (long) (d * pow * ((((Math.random() * 2.0d) - 1.0d) * il) + 1.0d));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void zza(final zzb zzbVar, final TaskCompletionSource<Void> taskCompletionSource, final int i) {
            this.zzaOK.doWrite(zzbVar).addOnCompleteListener(this, new OnCompleteListener<Status>() { // from class: com.google.firebase.appindexing.internal.zzd.zzc.1
                @Override // com.google.android.gms.tasks.OnCompleteListener
                public void onComplete(Task<Status> task) {
                    TaskCompletionSource taskCompletionSource2;
                    Exception exception;
                    if (i < zzc.MAX_RETRIES && zzc.zzc(task)) {
                        Runnable runnable = new Runnable() { // from class: com.google.firebase.appindexing.internal.zzd.zzc.1.1
                            @Override // java.lang.Runnable
                            public void run() {
                                zzc.this.zza(zzbVar, taskCompletionSource, i + 1);
                            }
                        };
                        long zzAx = zzc.zzAx(i);
                        if (zzc.this.mHandler.postDelayed(runnable, zzAx)) {
                            StringBuilder sb = new StringBuilder(47);
                            sb.append("Task will be retried in ");
                            sb.append(zzAx);
                            sb.append(" ms");
                            zzm.zzlj(sb.toString());
                            return;
                        }
                        zzm.zzlj("Failed to schedule retry -- failing immediately!");
                    }
                    if (task.isSuccessful()) {
                        Status result = task.getResult();
                        if (result.isSuccess()) {
                            taskCompletionSource.setResult(null);
                            return;
                        } else {
                            taskCompletionSource2 = taskCompletionSource;
                            exception = zzs.zzj(result, "Indexing error, please try again.");
                        }
                    } else {
                        taskCompletionSource2 = taskCompletionSource;
                        exception = task.getException();
                    }
                    taskCompletionSource2.setException(exception);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static boolean zzc(Task<Status> task) {
            if (task.isSuccessful()) {
                return zze.zzAy(task.getResult().getStatusCode());
            }
            return false;
        }

        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            this.mHandler.post(runnable);
        }

        @Override // com.google.android.gms.tasks.OnCompleteListener
        public synchronized void onComplete(Task<Void> task) {
            if (task == this.im) {
                this.im = null;
            }
        }

        public Task<Void> zzb(final zzb zzbVar) {
            Task<Void> task;
            final TaskCompletionSource<Void> taskCompletionSource = new TaskCompletionSource<>();
            Task<Void> task2 = taskCompletionSource.getTask();
            synchronized (this) {
                task = this.im;
                this.im = task2;
            }
            task2.addOnCompleteListener(this, this);
            if (task == null) {
                zza(zzbVar, taskCompletionSource, 0);
            } else {
                task.addOnCompleteListener(this, new OnCompleteListener<Void>() { // from class: com.google.firebase.appindexing.internal.zzd.zzc.2
                    @Override // com.google.android.gms.tasks.OnCompleteListener
                    public void onComplete(Task<Void> task3) {
                        zzc.this.zza(zzbVar, taskCompletionSource, 0);
                    }
                });
            }
            return task2;
        }
    }

    public zzd(Context context) {
        this(context, new zza(context));
    }

    zzd(Context context, com.google.android.gms.common.api.zzd<Api.ApiOptions.NoOptions> zzdVar) {
        this.ie = new zzc(zzdVar);
    }

    @Override // com.google.firebase.appindexing.FirebaseAppIndex
    public Task<Void> remove(final String... strArr) {
        return this.ie.zzb(new zzb(this) { // from class: com.google.firebase.appindexing.internal.zzd.2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super();
            }

            @Override // com.google.firebase.appindexing.internal.zzd.zzb
            protected void zza(zzl zzlVar) throws RemoteException {
                zzlVar.zza(zzadK(), strArr);
            }
        });
    }

    @Override // com.google.firebase.appindexing.FirebaseAppIndex
    public Task<Void> removeAll() {
        return this.ie.zzb(new zzb(this) { // from class: com.google.firebase.appindexing.internal.zzd.3
            @Override // com.google.firebase.appindexing.internal.zzd.zzb
            protected void zza(zzl zzlVar) throws RemoteException {
                zzlVar.zze(zzadK());
            }
        });
    }

    @Override // com.google.firebase.appindexing.FirebaseAppIndex
    public Task<Void> update(Indexable... indexableArr) {
        if (indexableArr == null) {
            return Tasks.forException(new NullPointerException("Indexables cannot be null."));
        }
        final Thing[] thingArr = new Thing[indexableArr.length];
        try {
            System.arraycopy(indexableArr, 0, thingArr, 0, indexableArr.length);
            return this.ie.zzb(new zzb(this) { // from class: com.google.firebase.appindexing.internal.zzd.1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super();
                }

                @Override // com.google.firebase.appindexing.internal.zzd.zzb
                protected void zza(zzl zzlVar) throws RemoteException {
                    zzlVar.zza(zzadK(), thingArr);
                }
            });
        } catch (ArrayStoreException e) {
            return Tasks.forException(new FirebaseAppIndexingInvalidArgumentException("Custom Indexable-objects are not allowed. Please use the 'Indexables'-class for creating the objects."));
        }
    }
}
