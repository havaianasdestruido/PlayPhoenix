package com.google.android.libraries.bind.async;

import android.os.Process;
import com.google.android.libraries.bind.logging.Logd;
import com.google.common.util.concurrent.ListeningExecutorService;
import com.google.common.util.concurrent.MoreExecutors;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes.dex */
public class Queue implements Executor {
    private final ExecutorService executor;
    public final Executor fallbackIfMain;
    private final ListeningExecutorService listeningExecutor;
    private final String name;
    public final int poolSize;
    private final ThreadGroup threadGroup;
    private static final Logd LOGD = Logd.get(Queues.class);
    protected static final List<Queue> queues = new ArrayList();
    protected static final Set<String> logEnabledQueueNames = new LinkedHashSet();

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void lambda$new$0$Queue(Runnable runnable) {
        if (!AsyncUtil.isMainThread()) {
            runnable.run();
        } else {
            execute(runnable);
        }
    }

    public Queue(String name, int poolSize, boolean jankLocked) {
        this.fallbackIfMain = new Executor(this) { // from class: com.google.android.libraries.bind.async.Queue$$Lambda$0
            private final Queue arg$1;

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.arg$1 = Queue.this;
            }

            @Override // java.util.concurrent.Executor
            public void execute(Runnable runnable) {
                this.arg$1.lambda$new$0$Queue(runnable);
            }
        };
        this.name = name;
        queues.add(this);
        this.poolSize = poolSize;
        this.threadGroup = new ThreadGroup(name);
        ThreadPoolExecutor makeExecutor = makeExecutor(jankLocked);
        this.executor = makeExecutor;
        this.listeningExecutor = MoreExecutors.listeningDecorator(makeExecutor);
    }

    public Queue(String name, ExecutorService executor) {
        this.fallbackIfMain = new Executor(this) { // from class: com.google.android.libraries.bind.async.Queue$$Lambda$1
            private final Queue arg$1;

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.arg$1 = Queue.this;
            }

            @Override // java.util.concurrent.Executor
            public void execute(Runnable runnable) {
                this.arg$1.lambda$new$0$Queue(runnable);
            }
        };
        this.name = name;
        queues.add(this);
        this.poolSize = 1;
        this.threadGroup = new ThreadGroup(name);
        this.executor = executor;
        this.listeningExecutor = MoreExecutors.listeningDecorator(executor);
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        this.listeningExecutor.submit(runnable);
    }

    private ThreadPoolExecutor makeExecutor(final boolean jankLocked) {
        ThreadFactory threadFactory = new ThreadFactory() { // from class: com.google.android.libraries.bind.async.Queue.1
            private final AtomicInteger createdCount = new AtomicInteger(1);

            @Override // java.util.concurrent.ThreadFactory
            public Thread newThread(final Runnable r) {
                Runnable runnable = new Runnable() { // from class: com.google.android.libraries.bind.async.Queue.1.1
                    @Override // java.lang.Runnable
                    public void run() {
                        Process.setThreadPriority(10);
                        r.run();
                    }
                };
                String valueOf = String.valueOf(Queue.this);
                int andIncrement = this.createdCount.getAndIncrement();
                StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 13);
                sb.append(valueOf);
                sb.append(" #");
                sb.append(andIncrement);
                Thread thread = new Thread(Queue.this.threadGroup, runnable, sb.toString());
                thread.setPriority(1);
                return thread;
            }
        };
        int i = this.poolSize;
        return new ThreadPoolExecutor(this, i, i, 10L, TimeUnit.SECONDS, new LinkedBlockingQueue(), threadFactory) { // from class: com.google.android.libraries.bind.async.Queue.2
            @Override // java.util.concurrent.ThreadPoolExecutor
            protected void beforeExecute(Thread t, Runnable r) {
                super.beforeExecute(t, r);
                if (jankLocked) {
                    JankLock.global.blockUntilJankPermitted();
                }
            }
        };
    }

    public String toString() {
        return this.name;
    }
}
