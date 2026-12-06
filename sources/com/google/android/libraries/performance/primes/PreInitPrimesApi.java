package com.google.android.libraries.performance.primes;

import com.google.common.base.Optional;
import java.lang.Thread;
import java.util.Queue;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes.dex */
final class PreInitPrimesApi implements PrimesApi {
    private volatile ConfiguredPrimesApi initializedPrimesApi;
    private final Optional<ConcurrentHashMap<String, TimerEvent>> timerEvents;
    private final AtomicReference<Runnable> primesInitTaskRef = new AtomicReference<>();
    private final AtomicReference<CountDownLatch> primesInitDoneRef = new AtomicReference<>();
    private final Queue<ScheduledApiCall> scheduledApiCalls = new ConcurrentLinkedQueue();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public interface ScheduledApiCall {
        void callApi(ConfiguredPrimesApi primesApi);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public PreInitPrimesApi(boolean earlyTimerSupport) {
        Optional<ConcurrentHashMap<String, TimerEvent>> absent;
        if (earlyTimerSupport) {
            absent = Optional.of(new ConcurrentHashMap());
        } else {
            absent = Optional.absent();
        }
        this.timerEvents = absent;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Optional<ConcurrentHashMap<String, TimerEvent>> getTimerEvents() {
        return this.timerEvents;
    }

    private void schedule(ScheduledApiCall call) {
        synchronized (this.scheduledApiCalls) {
            if (this.initializedPrimesApi == null) {
                this.scheduledApiCalls.add(call);
            } else {
                call.callApi(this.initializedPrimesApi);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void executeScheduledCallsOn(ConfiguredPrimesApi primesApi) {
        flushQueue(primesApi);
        synchronized (this.scheduledApiCalls) {
            this.initializedPrimesApi = primesApi;
        }
        flushQueue(primesApi);
    }

    private void flushQueue(ConfiguredPrimesApi primesApi) {
        ScheduledApiCall poll = this.scheduledApiCalls.poll();
        while (poll != null) {
            poll.callApi(primesApi);
            poll = this.scheduledApiCalls.poll();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void setPrimesInitTask(Runnable primesInitTask, CountDownLatch initDoneSignal) {
        this.primesInitTaskRef.set(primesInitTask);
        this.primesInitDoneRef.set(initDoneSignal);
    }

    /* renamed from: com.google.android.libraries.performance.primes.PreInitPrimesApi$1  reason: invalid class name */
    /* loaded from: classes.dex */
    class AnonymousClass1 implements ScheduledApiCall {
        final /* synthetic */ Runnable val$runnable;

        @Override // com.google.android.libraries.performance.primes.PreInitPrimesApi.ScheduledApiCall
        public void callApi(ConfiguredPrimesApi primesApi) {
            this.val$runnable.run();
        }
    }

    @Override // com.google.android.libraries.performance.primes.PrimesApi
    public void startMemoryMonitor() {
        schedule(new ScheduledApiCall(this) { // from class: com.google.android.libraries.performance.primes.PreInitPrimesApi.2
            @Override // com.google.android.libraries.performance.primes.PreInitPrimesApi.ScheduledApiCall
            public void callApi(ConfiguredPrimesApi primesApi) {
                primesApi.startMemoryMonitor();
            }
        });
    }

    @Override // com.google.android.libraries.performance.primes.PrimesApi
    public Thread.UncaughtExceptionHandler wrapCrashReportingIntoUncaughtExceptionHandler(Thread.UncaughtExceptionHandler handler) {
        EarlyUncaughtExceptionHandler earlyUncaughtExceptionHandler = new EarlyUncaughtExceptionHandler(handler, this.primesInitTaskRef, this.primesInitDoneRef, null);
        schedule(earlyUncaughtExceptionHandler);
        return earlyUncaughtExceptionHandler;
    }

    @Override // com.google.android.libraries.performance.primes.PrimesApi
    public void shutdown() {
        this.scheduledApiCalls.clear();
    }

    /* loaded from: classes.dex */
    static final class EarlyUncaughtExceptionHandler implements ScheduledApiCall, Thread.UncaughtExceptionHandler {
        private volatile PrimesApi initializedPrimesApi;
        private final Thread.UncaughtExceptionHandler prevHandler;
        private final AtomicReference<CountDownLatch> primesInitDoneRef;
        private final AtomicReference<Runnable> primesInitTaskRef;

        /* synthetic */ EarlyUncaughtExceptionHandler(Thread.UncaughtExceptionHandler uncaughtExceptionHandler, AtomicReference atomicReference, AtomicReference atomicReference2, AnonymousClass1 anonymousClass1) {
            this(uncaughtExceptionHandler, atomicReference, atomicReference2);
        }

        private EarlyUncaughtExceptionHandler(Thread.UncaughtExceptionHandler prevHandler, AtomicReference<Runnable> primesInitTaskRef, AtomicReference<CountDownLatch> primesInitDoneRef) {
            this.prevHandler = prevHandler;
            this.primesInitTaskRef = primesInitTaskRef;
            this.primesInitDoneRef = primesInitDoneRef;
        }

        @Override // com.google.android.libraries.performance.primes.PreInitPrimesApi.ScheduledApiCall
        public void callApi(ConfiguredPrimesApi primesApi) {
            this.initializedPrimesApi = primesApi;
        }

        @Override // java.lang.Thread.UncaughtExceptionHandler
        public void uncaughtException(Thread thread, Throwable throwable) {
            if (this.initializedPrimesApi == null) {
                Runnable andSet = this.primesInitTaskRef.getAndSet(null);
                CountDownLatch andSet2 = this.primesInitDoneRef.getAndSet(null);
                try {
                    if (andSet != null && andSet2 != null) {
                        Executors.newSingleThreadExecutor(PreInitPrimesApi$EarlyUncaughtExceptionHandler$$Lambda$0.$instance).execute(andSet);
                        andSet2.await(1000L, TimeUnit.MILLISECONDS);
                    } else {
                        Thread.sleep(100L);
                    }
                } catch (InterruptedException e) {
                    PrimesLog.w("Primes", "Wait for initialization is interrupted", new Object[0]);
                    Thread.currentThread().interrupt();
                }
            }
            if (this.initializedPrimesApi != null) {
                this.initializedPrimesApi.wrapCrashReportingIntoUncaughtExceptionHandler(this.prevHandler).uncaughtException(thread, throwable);
                return;
            }
            Thread.UncaughtExceptionHandler uncaughtExceptionHandler = this.prevHandler;
            if (uncaughtExceptionHandler != null) {
                uncaughtExceptionHandler.uncaughtException(thread, throwable);
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public static final /* synthetic */ Thread lambda$uncaughtException$0$PreInitPrimesApi$EarlyUncaughtExceptionHandler(Runnable runnable) {
            return new Thread(runnable, "Primes-preInit");
        }
    }
}
