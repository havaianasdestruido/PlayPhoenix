package com.google.android.libraries.bind.async;

import java.util.concurrent.Executor;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;

/* loaded from: classes.dex */
public final class JankLock implements Executor {
    public static final JankLock global = new JankLock();
    private boolean isPaused;
    private final ReentrantLock pauseLock;
    private final DelayedRunnable resumeRunnable;
    private final Condition unpaused;

    public JankLock() {
        ReentrantLock reentrantLock = new ReentrantLock();
        this.pauseLock = reentrantLock;
        this.unpaused = reentrantLock.newCondition();
        this.resumeRunnable = new DelayedRunnable(AsyncUtil.mainThreadHandler(), new Runnable() { // from class: com.google.android.libraries.bind.async.JankLock.1
            @Override // java.lang.Runnable
            public void run() {
                JankLock.this.resume();
            }
        });
    }

    public void blockUntilJankPermitted() {
        if (AsyncUtil.isMainThread()) {
            return;
        }
        this.pauseLock.lock();
        while (this.isPaused) {
            try {
                this.unpaused.awaitUninterruptibly();
            } finally {
                this.pauseLock.unlock();
            }
        }
    }

    public void pause() {
        AsyncUtil.checkMainThread();
        this.pauseLock.lock();
        try {
            this.isPaused = true;
        } finally {
            this.pauseLock.unlock();
        }
    }

    public void resume() {
        AsyncUtil.checkMainThread();
        this.pauseLock.lock();
        try {
            this.isPaused = false;
            this.unpaused.signalAll();
        } finally {
            this.pauseLock.unlock();
        }
    }

    public boolean isPaused() {
        this.pauseLock.lock();
        try {
            return this.isPaused;
        } finally {
            this.pauseLock.unlock();
        }
    }

    public void pauseTemporarily(long milliseconds) {
        pause();
        this.resumeRunnable.postDelayed(milliseconds, 1);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.libraries.bind.async.JankLock$2  reason: invalid class name */
    /* loaded from: classes.dex */
    public class AnonymousClass2 implements Runnable {
        final /* synthetic */ Executor val$blockingQueue;
        final /* synthetic */ Executor val$executor;
        final /* synthetic */ Runnable val$runnable;
        final Runnable outerRunnable = this;
        final Runnable deliveringRunnable = new Runnable() { // from class: com.google.android.libraries.bind.async.JankLock.2.1
            @Override // java.lang.Runnable
            public void run() {
                if (JankLock.this.isPaused()) {
                    AnonymousClass2.this.val$blockingQueue.execute(AnonymousClass2.this.outerRunnable);
                } else {
                    AnonymousClass2.this.val$runnable.run();
                }
            }
        };

        AnonymousClass2(final Executor val$blockingQueue, final Runnable val$runnable, final Executor val$executor) {
            this.val$blockingQueue = val$blockingQueue;
            this.val$runnable = val$runnable;
            this.val$executor = val$executor;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.val$executor.execute(this.deliveringRunnable);
        }
    }

    public void executeOn(final Runnable runnable, final Executor executor, boolean executeOnSameThreadIfUnpaused) {
        Queue queue = Queues.BIND_CPU;
        AnonymousClass2 anonymousClass2 = new AnonymousClass2(queue, runnable, executor);
        if (!isPaused()) {
            if (executeOnSameThreadIfUnpaused) {
                runnable.run();
                return;
            } else {
                anonymousClass2.run();
                return;
            }
        }
        queue.execute(anonymousClass2);
    }

    @Override // java.util.concurrent.Executor
    public void execute(final Runnable runnable) {
        executeOn(runnable, AsyncUtil.mainThreadExecutor(), false);
    }
}
