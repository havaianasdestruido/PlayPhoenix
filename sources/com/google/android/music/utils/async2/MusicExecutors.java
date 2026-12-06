package com.google.android.music.utils.async2;

import com.google.android.music.Feature;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* loaded from: classes2.dex */
public class MusicExecutors {
    public static ExecutorService newSingleThreadExecutorService() {
        ExecutorService newSingleThreadExecutor = Executors.newSingleThreadExecutor();
        if (Feature.get().isTracingAsyncTasks()) {
            return new LoggingExecutorService(newSingleThreadExecutor);
        }
        return newSingleThreadExecutor;
    }

    public static ExecutorService newSingleThreadExecutorService(ThreadFactory threadFactory) {
        ExecutorService newSingleThreadExecutor = Executors.newSingleThreadExecutor(threadFactory);
        if (Feature.get().isTracingAsyncTasks()) {
            return new LoggingExecutorService(newSingleThreadExecutor);
        }
        return newSingleThreadExecutor;
    }

    public static ScheduledExecutorService newSingleThreadScheduledExecutorService(ThreadFactory threadFactory) {
        ScheduledExecutorService newSingleThreadScheduledExecutor = Executors.newSingleThreadScheduledExecutor(threadFactory);
        if (Feature.get().isTracingAsyncTasks()) {
            return new LoggingScheduledExecutorService(newSingleThreadScheduledExecutor);
        }
        return newSingleThreadScheduledExecutor;
    }

    public static ScheduledExecutorService newThreadPoolScheduledExecutorService(int corePoolSize, ThreadFactory threadFactory) {
        ScheduledExecutorService newScheduledThreadPool = Executors.newScheduledThreadPool(corePoolSize, threadFactory);
        if (Feature.get().isTracingAsyncTasks()) {
            return new LoggingScheduledExecutorService(newScheduledThreadPool);
        }
        return newScheduledThreadPool;
    }

    public static ExecutorService newFullyConfiguredThreadPoolExecutorService(int corePoolSize, int maximumPoolSize, long keepAliveTime, TimeUnit unit, BlockingQueue<Runnable> workQueue, ThreadFactory threadFactory) {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(corePoolSize, maximumPoolSize, keepAliveTime, unit, workQueue, threadFactory);
        if (Feature.get().isTracingAsyncTasks()) {
            return new LoggingExecutorService(threadPoolExecutor);
        }
        return threadPoolExecutor;
    }

    public static ExecutorService newThreadPoolExecutorService(int nThreads, ThreadFactory threadFactory) {
        ExecutorService newFixedThreadPool = Executors.newFixedThreadPool(nThreads, threadFactory);
        if (Feature.get().isTracingAsyncTasks()) {
            return new LoggingExecutorService(newFixedThreadPool);
        }
        return newFixedThreadPool;
    }

    public static ExecutorService newThreadPoolExecutorService(int nThreads) {
        ExecutorService newFixedThreadPool = Executors.newFixedThreadPool(nThreads);
        if (Feature.get().isTracingAsyncTasks()) {
            return new LoggingExecutorService(newFixedThreadPool);
        }
        return newFixedThreadPool;
    }
}
