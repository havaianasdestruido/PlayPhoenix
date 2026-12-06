package com.google.android.music.utils.async2;

import java.util.concurrent.Callable;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* loaded from: classes2.dex */
class LoggingScheduledExecutorService extends LoggingExecutorService implements ScheduledExecutorService {
    public LoggingScheduledExecutorService(ScheduledExecutorService wrappedService) {
        super(wrappedService);
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public ScheduledFuture<?> scheduleAtFixedRate(Runnable command, long initialDelay, long period, TimeUnit unit) {
        return ((ScheduledExecutorService) this.mWrappedService).scheduleAtFixedRate(wrapRunnable(command), initialDelay, period, unit);
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public ScheduledFuture<?> schedule(Runnable command, long delay, TimeUnit unit) {
        return ((ScheduledExecutorService) this.mWrappedService).schedule(wrapRunnable(command), delay, unit);
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public <V> ScheduledFuture<V> schedule(Callable<V> callable, long delay, TimeUnit unit) {
        return ((ScheduledThreadPoolExecutor) this.mWrappedService).schedule(wrapCallable(callable), delay, unit);
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public ScheduledFuture<?> scheduleWithFixedDelay(Runnable command, long initialDelay, long delay, TimeUnit unit) {
        return ((ScheduledExecutorService) this.mWrappedService).scheduleWithFixedDelay(wrapRunnable(command), initialDelay, delay, unit);
    }
}
