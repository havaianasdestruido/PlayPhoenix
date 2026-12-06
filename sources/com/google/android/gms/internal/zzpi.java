package com.google.android.gms.internal;

import android.os.Process;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

@zzlz
/* loaded from: classes.dex */
public final class zzpi {
    private static final ThreadPoolExecutor zzXc = new ThreadPoolExecutor(10, 10, 1, TimeUnit.MINUTES, new LinkedBlockingQueue(), zzaV("Default"));
    private static final ThreadPoolExecutor zzXd = new ThreadPoolExecutor(5, 5, 1, TimeUnit.MINUTES, new LinkedBlockingQueue(), zzaV("Loader"));

    static {
        zzXc.allowCoreThreadTimeOut(true);
        zzXd.allowCoreThreadTimeOut(true);
    }

    public static zzqh<Void> zza(int i, final Runnable runnable) {
        ThreadPoolExecutor threadPoolExecutor;
        Callable<Void> callable;
        if (i == 1) {
            threadPoolExecutor = zzXd;
            callable = new Callable<Void>() { // from class: com.google.android.gms.internal.zzpi.1
                @Override // java.util.concurrent.Callable
                /* renamed from: zzbj */
                public Void call() {
                    runnable.run();
                    return null;
                }
            };
        } else {
            threadPoolExecutor = zzXc;
            callable = new Callable<Void>() { // from class: com.google.android.gms.internal.zzpi.2
                @Override // java.util.concurrent.Callable
                /* renamed from: zzbj */
                public Void call() {
                    runnable.run();
                    return null;
                }
            };
        }
        return zza(threadPoolExecutor, callable);
    }

    public static zzqh<Void> zza(Runnable runnable) {
        return zza(0, runnable);
    }

    public static <T> zzqh<T> zza(Callable<T> callable) {
        return zza(zzXc, callable);
    }

    public static <T> zzqh<T> zza(ExecutorService executorService, final Callable<T> callable) {
        final zzqe zzqeVar = new zzqe();
        try {
            final Future<?> submit = executorService.submit(new Runnable() { // from class: com.google.android.gms.internal.zzpi.3
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        Process.setThreadPriority(10);
                        zzqe.this.zzi(callable.call());
                    } catch (Exception e) {
                        com.google.android.gms.ads.internal.zzw.zzdb().zza(e, "AdThreadPool.submit");
                        zzqe.this.zze(e);
                    }
                }
            });
            zzqeVar.zzd(new Runnable() { // from class: com.google.android.gms.internal.zzpi.4
                @Override // java.lang.Runnable
                public void run() {
                    if (zzqe.this.isCancelled()) {
                        submit.cancel(true);
                    }
                }
            });
        } catch (RejectedExecutionException e) {
            zzpf.w("Thread execution is rejected.", e);
            zzqeVar.cancel(true);
        }
        return zzqeVar;
    }

    private static ThreadFactory zzaV(final String str) {
        return new ThreadFactory() { // from class: com.google.android.gms.internal.zzpi.5
            private final AtomicInteger zzXi = new AtomicInteger(1);

            @Override // java.util.concurrent.ThreadFactory
            public Thread newThread(Runnable runnable) {
                String str2 = str;
                int andIncrement = this.zzXi.getAndIncrement();
                StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 23);
                sb.append("AdWorker(");
                sb.append(str2);
                sb.append(") #");
                sb.append(andIncrement);
                return new Thread(runnable, sb.toString());
            }
        };
    }
}
