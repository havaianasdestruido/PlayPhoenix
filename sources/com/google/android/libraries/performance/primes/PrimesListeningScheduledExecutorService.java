package com.google.android.libraries.performance.primes;

import com.google.android.libraries.stitch.util.Preconditions;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.ListenableScheduledFuture;
import com.google.common.util.concurrent.ListeningScheduledExecutorService;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* loaded from: classes.dex */
final class PrimesListeningScheduledExecutorService implements ListeningScheduledExecutorService {
    private final ListeningScheduledExecutorService executor;
    private final FailureCallback failureCallback;

    /* loaded from: classes.dex */
    interface FailureCallback {
        void onFailure(Throwable t);
    }

    @Override // java.util.concurrent.ExecutorService
    public /* bridge */ /* synthetic */ Future submit(Runnable task, Object result) {
        return submit(task, (Runnable) result);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public PrimesListeningScheduledExecutorService(ListeningScheduledExecutorService listeningScheduledExecutorService, FailureCallback failureCallback) {
        this.executor = (ListeningScheduledExecutorService) Preconditions.checkNotNull(listeningScheduledExecutorService);
        this.failureCallback = (FailureCallback) Preconditions.checkNotNull(failureCallback);
    }

    private Runnable wrap(final Runnable runnable) {
        return new Runnable() { // from class: com.google.android.libraries.performance.primes.PrimesListeningScheduledExecutorService$$Lambda$0
            private final PrimesListeningScheduledExecutorService arg$1;
            private final Runnable arg$2;

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.arg$1 = PrimesListeningScheduledExecutorService.this;
                this.arg$2 = runnable;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.arg$1.lambda$wrap$0$PrimesListeningScheduledExecutorService(this.arg$2);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void lambda$wrap$0$PrimesListeningScheduledExecutorService(Runnable runnable) {
        try {
            runnable.run();
        } catch (Throwable th) {
            this.failureCallback.onFailure(th);
            throw th;
        }
    }

    private <V> Callable<V> wrap(final Callable<V> callable) {
        return new Callable<V>() { // from class: com.google.android.libraries.performance.primes.PrimesListeningScheduledExecutorService.1
            @Override // java.util.concurrent.Callable
            public V call() throws Exception {
                try {
                    return (V) callable.call();
                } catch (Throwable th) {
                    PrimesListeningScheduledExecutorService.this.failureCallback.onFailure(th);
                    throw th;
                }
            }
        };
    }

    private <V> List<? extends Callable<V>> wrapAll(Collection<? extends Callable<V>> tasks) {
        ArrayList arrayList = new ArrayList();
        for (Callable<V> callable : tasks) {
            arrayList.add(wrap(callable));
        }
        return arrayList;
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public ListenableScheduledFuture<?> schedule(Runnable command, long delay, TimeUnit unit) {
        return this.executor.schedule(wrap(command), delay, unit);
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public <V> ListenableScheduledFuture<V> schedule(Callable<V> callable, long delay, TimeUnit unit) {
        return this.executor.schedule((Callable) wrap(callable), delay, unit);
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public ListenableScheduledFuture<?> scheduleAtFixedRate(Runnable command, long initialDelay, long period, TimeUnit unit) {
        return this.executor.scheduleAtFixedRate(wrap(command), initialDelay, period, unit);
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public ListenableScheduledFuture<?> scheduleWithFixedDelay(Runnable command, long initialDelay, long delay, TimeUnit unit) {
        return this.executor.scheduleWithFixedDelay(wrap(command), initialDelay, delay, unit);
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable command) {
        this.executor.execute(wrap(command));
    }

    @Override // java.util.concurrent.ExecutorService
    public ListenableFuture<?> submit(Runnable task) {
        return this.executor.submit(wrap(task));
    }

    @Override // com.google.common.util.concurrent.ListeningExecutorService, java.util.concurrent.ExecutorService
    public <V> ListenableFuture<V> submit(Runnable task, V result) {
        return this.executor.submit(wrap(task), (Runnable) result);
    }

    @Override // java.util.concurrent.ExecutorService
    public <V> ListenableFuture<V> submit(Callable<V> task) {
        return this.executor.submit((Callable) wrap(task));
    }

    @Override // java.util.concurrent.ExecutorService
    public void shutdown() {
        this.executor.shutdown();
    }

    @Override // java.util.concurrent.ExecutorService
    public List<Runnable> shutdownNow() {
        return this.executor.shutdownNow();
    }

    @Override // java.util.concurrent.ExecutorService
    public boolean isShutdown() {
        return this.executor.isShutdown();
    }

    @Override // java.util.concurrent.ExecutorService
    public boolean isTerminated() {
        return this.executor.isTerminated();
    }

    @Override // java.util.concurrent.ExecutorService
    public boolean awaitTermination(long timeout, TimeUnit unit) throws InterruptedException {
        return this.executor.awaitTermination(timeout, unit);
    }

    @Override // java.util.concurrent.ExecutorService
    public <V> V invokeAny(Collection<? extends Callable<V>> tasks) throws InterruptedException, ExecutionException {
        return (V) this.executor.invokeAny(wrapAll(tasks));
    }

    @Override // java.util.concurrent.ExecutorService
    public <V> V invokeAny(Collection<? extends Callable<V>> tasks, long timeout, TimeUnit unit) throws InterruptedException, ExecutionException, TimeoutException {
        return (V) this.executor.invokeAny(wrapAll(tasks), timeout, unit);
    }

    @Override // java.util.concurrent.ExecutorService
    public <V> List<Future<V>> invokeAll(Collection<? extends Callable<V>> tasks) throws InterruptedException {
        return this.executor.invokeAll(wrapAll(tasks));
    }

    @Override // java.util.concurrent.ExecutorService
    public <V> List<Future<V>> invokeAll(Collection<? extends Callable<V>> tasks, long timeout, TimeUnit unit) throws InterruptedException {
        return this.executor.invokeAll(wrapAll(tasks), timeout, unit);
    }
}
