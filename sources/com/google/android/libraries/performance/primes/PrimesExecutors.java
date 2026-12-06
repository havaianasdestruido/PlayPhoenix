package com.google.android.libraries.performance.primes;

import android.app.Activity;
import android.os.Process;
import com.google.android.libraries.performance.primes.AppLifecycleListener;
import com.google.android.libraries.performance.primes.PrimesExecutors;
import com.google.android.libraries.performance.primes.PrimesListeningScheduledExecutorService;
import com.google.android.libraries.performance.primes.PrimesThreadsConfigurations;
import com.google.common.base.Supplier;
import com.google.common.base.Suppliers;
import com.google.common.util.concurrent.FutureCallback;
import com.google.common.util.concurrent.Futures;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.ListeningScheduledExecutorService;
import com.google.common.util.concurrent.MoreExecutors;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes.dex */
public class PrimesExecutors {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static Supplier<ListeningScheduledExecutorService> newPrimesExecutorSupplier(PrimesThreadsConfigurations threadsConfigurations) {
        final ListeningScheduledExecutorService primesExecutorService = threadsConfigurations.getPrimesExecutorService();
        final int primesMetricExecutorPriority = threadsConfigurations.getPrimesMetricExecutorPriority();
        final int primesMetricExecutorPoolSize = threadsConfigurations.getPrimesMetricExecutorPoolSize();
        return Suppliers.memoize(new Supplier(primesExecutorService, primesMetricExecutorPriority, primesMetricExecutorPoolSize) { // from class: com.google.android.libraries.performance.primes.PrimesExecutors$$Lambda$0
            private final ListeningScheduledExecutorService arg$1;
            private final int arg$2;
            private final int arg$3;

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.arg$1 = primesExecutorService;
                this.arg$2 = primesMetricExecutorPriority;
                this.arg$3 = primesMetricExecutorPoolSize;
            }

            @Override // com.google.common.base.Supplier
            public Object get() {
                return PrimesExecutors.lambda$newPrimesExecutorSupplier$0$PrimesExecutors(this.arg$1, this.arg$2, this.arg$3);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ ListeningScheduledExecutorService lambda$newPrimesExecutorSupplier$0$PrimesExecutors(ListeningScheduledExecutorService listeningScheduledExecutorService, int i, int i2) {
        if (listeningScheduledExecutorService == null) {
            listeningScheduledExecutorService = newDefaultExecutor(i, i2);
        }
        return wrap(listeningScheduledExecutorService);
    }

    /* loaded from: classes.dex */
    private static final class OnResumeListener implements AppLifecycleListener.OnActivityResumed, Executor {
        private volatile Activity activity;
        private final PrimesThreadsConfigurations.ActivityResumedCallback activityResumedCallback;
        private boolean done;
        private final AppLifecycleMonitor lifecycleMonitor;
        private boolean resumed;
        private Runnable task;

        OnResumeListener(AppLifecycleMonitor lifecycleMonitor, PrimesThreadsConfigurations.ActivityResumedCallback activityResumedCallback) {
            this.lifecycleMonitor = lifecycleMonitor;
            this.activityResumedCallback = activityResumedCallback;
        }

        @Override // com.google.android.libraries.performance.primes.AppLifecycleListener.OnActivityResumed
        public void onActivityResumed(Activity activity) {
            this.lifecycleMonitor.unregister(this);
            synchronized (this) {
                this.activity = activity;
                if (this.task != null) {
                    runTask(this.task);
                    this.task = null;
                } else {
                    this.resumed = true;
                }
            }
        }

        @Override // java.util.concurrent.Executor
        public void execute(Runnable task) {
            synchronized (this) {
                if (!this.resumed && this.lifecycleMonitor.getActivityResumedCount() <= 0) {
                    this.task = task;
                }
                runTask(task);
            }
        }

        private void runTask(Runnable task) {
            if (!this.done) {
                this.done = true;
                PrimesThreadsConfigurations.ActivityResumedCallback activityResumedCallback = this.activityResumedCallback;
                if (activityResumedCallback == null) {
                    task.run();
                } else {
                    activityResumedCallback.onActivityResumed(this.activity, task);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Executor onActivityResumedTrigger(AppLifecycleMonitor lifecycleMonitor, PrimesThreadsConfigurations.ActivityResumedCallback activityResumedCallback) {
        OnResumeListener onResumeListener = new OnResumeListener(lifecycleMonitor, activityResumedCallback);
        lifecycleMonitor.register(onResumeListener);
        return onResumeListener;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static ExecutorService initExecutor(PrimesThreadsConfigurations threadsConfigurations) {
        if (threadsConfigurations.getPrimesExecutorService() != null) {
            return threadsConfigurations.getPrimesExecutorService();
        }
        return newInitExecutor(threadsConfigurations.getPrimesInitializationPriority());
    }

    private static ExecutorService newInitExecutor(int priority) {
        return Executors.newSingleThreadExecutor(new PrimesThreadFactory("Primes-init", priority));
    }

    private static ListeningScheduledExecutorService newDefaultExecutor(int priority, int poolSize) {
        ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = new ScheduledThreadPoolExecutor(poolSize, new PrimesThreadFactory(priority), new DefaultRejectedExecutionHandler());
        scheduledThreadPoolExecutor.setMaximumPoolSize(poolSize);
        return MoreExecutors.listeningDecorator((ScheduledExecutorService) scheduledThreadPoolExecutor);
    }

    private static ListeningScheduledExecutorService wrap(ListeningScheduledExecutorService serviceToWrap) {
        return new PrimesListeningScheduledExecutorService(serviceToWrap, DefaultFailureCallback.INSTANCE);
    }

    @Deprecated
    public static void handleFuture(Future<?> future) {
    }

    public static void handleListenableFuture(ListenableFuture<Void> listenableFuture) {
        Futures.addCallback(listenableFuture, DefaultFailureCallback.INSTANCE, MoreExecutors.directExecutor());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static final class DefaultFailureCallback implements PrimesListeningScheduledExecutorService.FailureCallback, FutureCallback<Void> {
        static final DefaultFailureCallback INSTANCE = new DefaultFailureCallback();

        private DefaultFailureCallback() {
        }

        @Override // com.google.android.libraries.performance.primes.PrimesListeningScheduledExecutorService.FailureCallback, com.google.common.util.concurrent.FutureCallback
        public void onFailure(Throwable t) {
            PrimesLog.w("PrimesExecutors", "Background task failed", t, new Object[0]);
        }

        @Override // com.google.common.util.concurrent.FutureCallback
        public void onSuccess(Void result) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static final class DefaultRejectedExecutionHandler implements RejectedExecutionHandler {
        private DefaultRejectedExecutionHandler() {
        }

        @Override // java.util.concurrent.RejectedExecutionHandler
        public void rejectedExecution(Runnable runnable, ThreadPoolExecutor threadPoolExecutor) {
            String valueOf = String.valueOf(runnable);
            StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 30);
            sb.append("Service rejected execution of ");
            sb.append(valueOf);
            PrimesLog.d("PrimesExecutors", sb.toString(), new Object[0]);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static final class PrimesThreadFactory implements ThreadFactory {
        private final AtomicInteger count;
        private final String prefix;
        private final int priority;

        PrimesThreadFactory(int priority) {
            this("Primes", priority);
        }

        PrimesThreadFactory(String prefix, int priority) {
            this.count = new AtomicInteger(1);
            this.priority = priority;
            this.prefix = prefix;
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(final Runnable runnable) {
            Runnable runnable2 = new Runnable(this, runnable) { // from class: com.google.android.libraries.performance.primes.PrimesExecutors$PrimesThreadFactory$$Lambda$0
                private final PrimesExecutors.PrimesThreadFactory arg$1;
                private final Runnable arg$2;

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.arg$1 = this;
                    this.arg$2 = runnable;
                }

                @Override // java.lang.Runnable
                public void run() {
                    this.arg$1.lambda$newThread$0$PrimesExecutors$PrimesThreadFactory(this.arg$2);
                }
            };
            String str = this.prefix;
            int andIncrement = this.count.getAndIncrement();
            StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 12);
            sb.append(str);
            sb.append("-");
            sb.append(andIncrement);
            Thread thread = new Thread(runnable2, sb.toString());
            if (thread.isDaemon()) {
                thread.setDaemon(false);
            }
            return thread;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public final /* synthetic */ void lambda$newThread$0$PrimesExecutors$PrimesThreadFactory(Runnable runnable) {
            int i = this.priority;
            if (i != 0) {
                Process.setThreadPriority(i);
            }
            runnable.run();
        }
    }
}
