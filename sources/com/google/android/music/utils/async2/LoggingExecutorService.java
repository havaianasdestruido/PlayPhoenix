package com.google.android.music.utils.async2;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes2.dex */
public class LoggingExecutorService implements ExecutorService {
    protected final ExecutorService mWrappedService;

    public LoggingExecutorService(ExecutorService wrappedService) {
        this.mWrappedService = wrappedService;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public Runnable wrapRunnable(Runnable runnable) {
        if (runnable instanceof MetadataRunnable) {
            MetadataRunnable metadataRunnable = (MetadataRunnable) runnable;
            return new RunnableWrapper(metadataRunnable.getContainedRunnable(), metadataRunnable);
        }
        return new RunnableWrapper(runnable);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public <T> CallableWrapper<T> wrapCallable(Callable<T> callable) {
        return new CallableWrapper<>(callable);
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable command) {
        this.mWrappedService.execute(wrapRunnable(command));
    }

    @Override // java.util.concurrent.ExecutorService
    public void shutdown() {
        this.mWrappedService.shutdown();
    }

    @Override // java.util.concurrent.ExecutorService
    public List<Runnable> shutdownNow() {
        return this.mWrappedService.shutdownNow();
    }

    @Override // java.util.concurrent.ExecutorService
    public boolean isShutdown() {
        return this.mWrappedService.isShutdown();
    }

    @Override // java.util.concurrent.ExecutorService
    public boolean awaitTermination(long timeout, TimeUnit unit) throws InterruptedException {
        return this.mWrappedService.awaitTermination(timeout, unit);
    }

    @Override // java.util.concurrent.ExecutorService
    public boolean isTerminated() {
        return this.mWrappedService.isTerminated();
    }

    @Override // java.util.concurrent.ExecutorService
    public Future<?> submit(Runnable task) {
        return this.mWrappedService.submit(wrapRunnable(task));
    }

    @Override // java.util.concurrent.ExecutorService
    public <T> Future<T> submit(Callable<T> task) {
        return this.mWrappedService.submit(wrapCallable(task));
    }

    @Override // java.util.concurrent.ExecutorService
    public <T> Future<T> submit(Runnable task, T result) {
        return this.mWrappedService.submit(wrapRunnable(task), result);
    }

    @Override // java.util.concurrent.ExecutorService
    public <T> List<Future<T>> invokeAll(Collection<? extends Callable<T>> tasks) throws InterruptedException {
        return this.mWrappedService.invokeAll(wrapTasks(tasks));
    }

    @Override // java.util.concurrent.ExecutorService
    public <T> List<Future<T>> invokeAll(Collection<? extends Callable<T>> tasks, long timeout, TimeUnit unit) throws InterruptedException {
        return this.mWrappedService.invokeAll(wrapTasks(tasks), timeout, unit);
    }

    @Override // java.util.concurrent.ExecutorService
    public <T> T invokeAny(Collection<? extends Callable<T>> tasks) throws InterruptedException, ExecutionException {
        return (T) this.mWrappedService.invokeAny(wrapTasks(tasks));
    }

    @Override // java.util.concurrent.ExecutorService
    public <T> T invokeAny(Collection<? extends Callable<T>> tasks, long timeout, TimeUnit unit) throws InterruptedException, ExecutionException, TimeoutException {
        return (T) this.mWrappedService.invokeAny(wrapTasks(tasks), timeout, unit);
    }

    private <T> Collection<CallableWrapper<T>> wrapTasks(Collection<? extends Callable<T>> tasks) {
        ArrayList arrayList = new ArrayList();
        for (Callable<T> callable : tasks) {
            arrayList.add(wrapCallable(callable));
        }
        return arrayList;
    }
}
