package com.google.android.libraries.performance.primes;
import com.google.android.music.R;

import android.app.Activity;
import android.app.Application;
import android.content.SharedPreferences;
import android.os.Build;
import android.os.Bundle;
import com.google.android.libraries.performance.primes.AppLifecycleListener;
import com.google.android.libraries.stitch.util.Preconditions;
import com.google.common.base.Supplier;
import com.google.common.util.concurrent.ListeningScheduledExecutorService;
import java.lang.Thread;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes.dex */
final class PrimesApiImpl implements PrimesApi {
    static final AtomicInteger instanceCounter = new AtomicInteger();
    private final Application application;
    private final Supplier<ListeningScheduledExecutorService> executorServiceSupplier;
    private final AtomicReference<PrimesApi> primesApiRef = new AtomicReference<>();
    private final AtomicBoolean crashMonitorStarted = new AtomicBoolean();
    private final CountDownLatch initializationDoneSignal = new CountDownLatch(1);

    /* JADX INFO: Access modifiers changed from: package-private */
    public PrimesApiImpl(Application application, Supplier<ListeningScheduledExecutorService> executorServiceSupplier, boolean earlyTimerSupport) {
        Preconditions.checkState(isPrimesSupported());
        this.application = (Application) Preconditions.checkNotNull(application);
        this.executorServiceSupplier = (Supplier) Preconditions.checkNotNull(executorServiceSupplier);
        instanceCounter.incrementAndGet();
        this.primesApiRef.set(new PreInitPrimesApi(earlyTimerSupport));
    }

    PrimesApi api() {
        return this.primesApiRef.get();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class FirstActivityCreateListener implements AppLifecycleListener.OnActivityCreated, ShutdownListener {
        private boolean activityCreated;
        private final AppLifecycleMonitor appLifecycleMonitor;
        private final List<PrimesStartupListener> startupListeners = new ArrayList();

        FirstActivityCreateListener(AppLifecycleMonitor appLifecycleMonitor) {
            this.appLifecycleMonitor = appLifecycleMonitor;
            appLifecycleMonitor.register(this);
        }

        @Override // com.google.android.libraries.performance.primes.ShutdownListener
        public void onShutdown() {
            this.appLifecycleMonitor.unregister(this);
        }

        @Override // com.google.android.libraries.performance.primes.AppLifecycleListener.OnActivityCreated
        public void onActivityCreated(Activity activity, Bundle bundle) {
            synchronized (this) {
                this.activityCreated = true;
            }
            this.appLifecycleMonitor.unregister(this);
            for (PrimesStartupListener primesStartupListener : this.startupListeners) {
                primesStartupListener.onFirstActivityCreated();
            }
        }

        void registerOrRun(PrimesStartupListener launchListener) {
            synchronized (this) {
                if (!this.activityCreated) {
                    this.startupListeners.add(launchListener);
                } else {
                    launchListener.onFirstActivityCreated();
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class FirstAppToBackgroundListener implements AppLifecycleListener.OnAppToBackground, ShutdownListener {
        private final AppLifecycleMonitor appLifecycleMonitor;
        private boolean appToBackground;
        private final Supplier<ListeningScheduledExecutorService> executorServiceSupplier;
        private final ArrayList<Runnable> firstToBackgroundTasks = new ArrayList<>();

        FirstAppToBackgroundListener(AppLifecycleMonitor appLifecycleMonitor, Supplier<ListeningScheduledExecutorService> executorServiceSupplier) {
            this.appLifecycleMonitor = appLifecycleMonitor;
            this.executorServiceSupplier = executorServiceSupplier;
            appLifecycleMonitor.register(this);
        }

        @Override // com.google.android.libraries.performance.primes.ShutdownListener
        public void onShutdown() {
            this.appLifecycleMonitor.unregister(this);
        }

        @Override // com.google.android.libraries.performance.primes.AppLifecycleListener.OnAppToBackground
        public void onAppToBackground(Activity activity) {
            synchronized (this.firstToBackgroundTasks) {
                if (!this.appToBackground) {
                    this.appToBackground = true;
                    this.appLifecycleMonitor.unregister(this);
                    Iterator<Runnable> it = this.firstToBackgroundTasks.iterator();
                    while (it.hasNext()) {
                        PrimesExecutors.handleFuture(this.executorServiceSupplier.get().submit(it.next()));
                    }
                    this.firstToBackgroundTasks.clear();
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Runnable createInitTriggerTask(final ExecutorService initExecutor, final PrimesConfigurationsProvider configurationsProvider, final Supplier<PrimesFlags> flagsSupplier, final Supplier<SharedPreferences> sharedPreferencesSupplier, final Supplier<Shutdown> shutdownSupplier, final boolean shutdownInitExecutor) {
        return wrapInitTask(initExecutor, createInitTask(this, configurationsProvider, flagsSupplier, sharedPreferencesSupplier, shutdownSupplier), shutdownInitExecutor);
    }

    private Runnable wrapInitTask(final ExecutorService initExecutor, final Runnable initTask, final boolean shutdownInitExecutor) {
        return oneOffRunnable(new Runnable() { // from class: com.google.android.libraries.performance.primes.PrimesApiImpl.1
            @Override // java.lang.Runnable
            public void run() {
                PrimesApiImpl.scheduleInitialization(initExecutor, PrimesApiImpl.this, initTask);
                if (shutdownInitExecutor) {
                    initExecutor.shutdown();
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Runnable createAndRegisterInitTriggerTask(final ExecutorService initExecutor, final PrimesConfigurationsProvider configurationsProvider, final Supplier<PrimesFlags> flagsSupplier, final Supplier<SharedPreferences> sharedPreferencesSupplier, final Supplier<Shutdown> shutdownSupplier, final boolean shutdownInitExecutor) {
        Runnable createInitTask = createInitTask(this, configurationsProvider, flagsSupplier, sharedPreferencesSupplier, shutdownSupplier);
        registerInitTask(createInitTask);
        return wrapInitTask(initExecutor, createInitTask, shutdownInitExecutor);
    }

    void registerInitTask(Runnable initTask) {
        PrimesApi api = api();
        if (api instanceof PreInitPrimesApi) {
            ((PreInitPrimesApi) api).setPrimesInitTask(initTask, this.initializationDoneSignal);
            PrimesLog.i("Primes", "init task registered", new Object[0]);
            return;
        }
        PrimesLog.w("Primes", "could not register init task - current api: %s", api);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void scheduleInitialization(ExecutorService initExecutor, PrimesApiImpl primesApiImpl, Runnable initTask) {
        try {
            PrimesExecutors.handleFuture(initExecutor.submit(initTask));
        } catch (RuntimeException e) {
            PrimesLog.w("Primes", "Primes failed to initialize", e, new Object[0]);
            primesApiImpl.shutdown();
        }
    }

    static Runnable oneOffRunnable(final Runnable wrappedTask) {
        return new Runnable() { // from class: com.google.android.libraries.performance.primes.PrimesApiImpl.2
            private final AtomicReference<Runnable> taskRef;

            {
                this.taskRef = new AtomicReference<>(wrappedTask);
            }

            @Override // java.lang.Runnable
            public void run() {
                Runnable andSet = this.taskRef.getAndSet(null);
                if (andSet != null) {
                    andSet.run();
                }
            }
        };
    }

    static Runnable createInitTask(PrimesApiImpl primesApiImpl, final PrimesConfigurationsProvider configurationsProvider, final Supplier<PrimesFlags> flagsSupplier, final Supplier<SharedPreferences> sharedPreferencesSupplier, final Supplier<Shutdown> shutdownSupplier) {
        final FirstActivityCreateListener firstActivityCreateListener = new FirstActivityCreateListener(AppLifecycleMonitor.getInstance(primesApiImpl.application));
        final FirstAppToBackgroundListener firstAppToBackgroundListener = new FirstAppToBackgroundListener(AppLifecycleMonitor.getInstance(primesApiImpl.application), primesApiImpl.executorServiceSupplier);
        return oneOffRunnable(new Runnable() { // from class: com.google.android.libraries.performance.primes.PrimesApiImpl.3
            @Override // java.lang.Runnable
            public void run() {
                try {
                    try {
                        PrimesLog.w("Primes", "background initialization", new Object[0]);
                        PrimesApiImpl.initializeInBackground(PrimesApiImpl.this, configurationsProvider, flagsSupplier, sharedPreferencesSupplier, shutdownSupplier, firstActivityCreateListener, firstAppToBackgroundListener);
                    } catch (RuntimeException e) {
                        PrimesLog.w("Primes", "Primes failed to initialize in the background", e, new Object[0]);
                        PrimesApiImpl.this.shutdown();
                    }
                } finally {
                    PrimesApiImpl.this.initializationDoneSignal.countDown();
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void initializeInBackground(PrimesApiImpl primesApiImpl, PrimesConfigurationsProvider configurationsProvider, Supplier<PrimesFlags> flagsSupplier, Supplier<SharedPreferences> sharedPreferencesSupplier, Supplier<Shutdown> shutdownSupplier, FirstActivityCreateListener firstActivityCreateListener, FirstAppToBackgroundListener firstAppToBackgroundListener) {
        Preconditions.checkNotNull(Integer.valueOf(R.string.primes_marker));
        Application application = primesApiImpl.application;
        Supplier<ListeningScheduledExecutorService> supplier = primesApiImpl.executorServiceSupplier;
        AtomicReference<PrimesApi> atomicReference = primesApiImpl.primesApiRef;
        Shutdown shutdown = shutdownSupplier.get();
        shutdown.registerShutdownListener(firstActivityCreateListener);
        shutdown.registerShutdownListener(firstAppToBackgroundListener);
        shutdown.init(application, sharedPreferencesSupplier, supplier);
        if (shutdown.isShutdown()) {
            primesApiImpl.shutdown();
            return;
        }
        SharedPreferences sharedPreferences = sharedPreferencesSupplier.get();
        PrimesConfigurations lazyValid = PrimesConfigurations.lazyValid((PrimesConfigurations) Preconditions.checkNotNull(configurationsProvider.get()));
        PrimesFlags primesFlags = (PrimesFlags) Preconditions.checkNotNull(flagsSupplier.get());
        if (shutdown.isShutdown()) {
            primesApiImpl.shutdown();
            return;
        }
        PrimesApi primesApi = atomicReference.get();
        PreInitPrimesApi preInitPrimesApi = primesApi instanceof PreInitPrimesApi ? (PreInitPrimesApi) primesApi : null;
        if (primesApi == null) {
            return;
        }
        ConfiguredPrimesApi configuredPrimesApi = new ConfiguredPrimesApi(new LazyMetricServices(application, supplier, lazyValid, primesFlags, sharedPreferences, shutdown, preInitPrimesApi.getTimerEvents()), application.getPackageName());
        if (shutdown.isShutdown()) {
            primesApiImpl.shutdown();
            return;
        }
        PrimesApi primesApi2 = atomicReference.get();
        if ((primesApi2 instanceof PreInitPrimesApi) && atomicReference.compareAndSet(primesApi2, configuredPrimesApi)) {
            for (PrimesStartupListener primesStartupListener : configuredPrimesApi.initAndGetServices()) {
                primesStartupListener.onPrimesInitialize();
                firstActivityCreateListener.registerOrRun(primesStartupListener);
            }
            if (!shutdown.isShutdown()) {
                ((PreInitPrimesApi) primesApi2).executeScheduledCallsOn(configuredPrimesApi);
            }
            primesApi2.shutdown();
        } else {
            PrimesLog.d("Primes", "Primes shutdown during initialization", new Object[0]);
            configuredPrimesApi.shutdown();
        }
        if (lazyValid.memoryLeakConfigurations().isPresent() || primesFlags.isLeakDetectionEnabled() || primesFlags.isLeakDetectionV2Enabled()) {
            PrimesHprofFile.deleteHeapDumpIfExists(application);
            PrimesHprofFile.deleteMiniHeapDumpHprofIfExists(application);
        }
    }

    @Override // com.google.android.libraries.performance.primes.PrimesApi
    public void shutdown() {
        this.primesApiRef.getAndSet(new NoopPrimesApi()).shutdown();
        try {
            AppLifecycleMonitor.shutdownInstance(this.application);
        } catch (RuntimeException e) {
            PrimesLog.w("Primes", "Failed to shutdown app lifecycle monitor", new Object[0]);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean isPrimesSupported() {
        if (Build.VERSION.SDK_INT < 16) {
            PrimesLog.w("Primes", "Primes calls will be ignored. API's < 16 are not supported.", new Object[0]);
            return false;
        }
        return true;
    }

    @Override // com.google.android.libraries.performance.primes.PrimesApi
    public void startMemoryMonitor() {
        api().startMemoryMonitor();
    }

    @Override // com.google.android.libraries.performance.primes.PrimesApi
    public Thread.UncaughtExceptionHandler wrapCrashReportingIntoUncaughtExceptionHandler(Thread.UncaughtExceptionHandler handler) {
        return api().wrapCrashReportingIntoUncaughtExceptionHandler(handler);
    }
}
