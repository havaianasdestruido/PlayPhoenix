package com.google.android.music.utils.async;

import android.os.Handler;
import android.os.Looper;
import com.google.common.base.Preconditions;
import java.util.List;
import java.util.concurrent.AbstractExecutorService;
import java.util.concurrent.Callable;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.FutureTask;
import java.util.concurrent.TimeUnit;

/* loaded from: classes2.dex */
public class HandlerExecutorService extends AbstractExecutorService {
    private final Handler mHandler;

    public HandlerExecutorService(Handler handler) {
        this.mHandler = handler;
    }

    @Override // java.util.concurrent.AbstractExecutorService, java.util.concurrent.ExecutorService
    public Future<?> submit(Runnable task) {
        Preconditions.checkNotNull(task, "Task must not be null");
        return submit(task, null);
    }

    @Override // java.util.concurrent.AbstractExecutorService, java.util.concurrent.ExecutorService
    public <T> Future<T> submit(final Runnable task, T result) {
        Preconditions.checkNotNull(task, "Task must not be null");
        return submit(Executors.callable(task, result));
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        this.mHandler.post(runnable);
    }

    @Override // java.util.concurrent.AbstractExecutorService, java.util.concurrent.ExecutorService
    public <T> Future<T> submit(final Callable<T> task) {
        Preconditions.checkNotNull(task, "Task must not be null");
        FutureTask futureTask = new FutureTask(task);
        if (Looper.myLooper() == this.mHandler.getLooper()) {
            futureTask.run();
        } else {
            this.mHandler.post(futureTask);
        }
        return futureTask;
    }

    @Override // java.util.concurrent.ExecutorService
    public void shutdown() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.concurrent.ExecutorService
    public List<Runnable> shutdownNow() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.concurrent.ExecutorService
    public boolean isShutdown() {
        return false;
    }

    @Override // java.util.concurrent.ExecutorService
    public boolean isTerminated() {
        return false;
    }

    @Override // java.util.concurrent.ExecutorService
    public boolean awaitTermination(long l, TimeUnit timeUnit) throws InterruptedException {
        throw new UnsupportedOperationException();
    }
}
