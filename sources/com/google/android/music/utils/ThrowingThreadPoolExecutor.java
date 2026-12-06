package com.google.android.music.utils;

import com.google.android.music.log.Log;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.FutureTask;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* loaded from: classes2.dex */
public class ThrowingThreadPoolExecutor extends ThreadPoolExecutor {
    public ThrowingThreadPoolExecutor(int corePoolSize, int maximumPoolSize, long keepAliveTime, TimeUnit unit, BlockingQueue<Runnable> workQueue, ThreadFactory threadFactory) {
        super(corePoolSize, maximumPoolSize, keepAliveTime, unit, workQueue, threadFactory);
    }

    public ThrowingThreadPoolExecutor(int corePoolSize, int maximumPoolSize, long keepAliveTime, TimeUnit unit, BlockingQueue<Runnable> workQueue, ThreadFactory threadFactory, RejectedExecutionHandler handler) {
        super(corePoolSize, maximumPoolSize, keepAliveTime, unit, workQueue, threadFactory, handler);
    }

    @Override // java.util.concurrent.ThreadPoolExecutor
    protected void afterExecute(Runnable r, Throwable t) {
        super.afterExecute(r, t);
        if (t == null && (r instanceof FutureTask)) {
            try {
                ((FutureTask) r).get();
            } catch (InterruptedException e) {
                Log.i("ThrowingExecutor", "Thread interrupted while awaiting completion");
            } catch (ExecutionException e2) {
                t = e2;
            }
        }
        if (t instanceof ExecutionException) {
            t = t.getCause();
        }
        if (t != null) {
            handleThrowable(t);
        }
    }

    protected void handleThrowable(Throwable t) {
        if (t instanceof RuntimeException) {
            throw ((RuntimeException) t);
        }
        throw new RuntimeException(t);
    }
}
