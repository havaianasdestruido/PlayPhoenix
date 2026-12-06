package com.google.android.libraries.performance.primes;

import android.app.Application;
import android.content.SharedPreferences;
import com.google.android.libraries.performance.primes.PrimesThreadsConfigurations;
import com.google.android.libraries.performance.primes.metriccapture.ProcessStats;
import com.google.android.libraries.stitch.util.ThreadUtil;
import com.google.apps.tiktok.tracing.TracePropagation;
import com.google.apps.tiktok.tracing.Tracer;
import com.google.common.base.Supplier;
import java.util.concurrent.ExecutorService;

/* loaded from: classes.dex */
final class ApiProviderDefault implements ApiProviderFactory {
    @Override // com.google.android.libraries.performance.primes.ApiProviderFactory
    public ApiProvider create(final Application application, final PrimesConfigurationsProvider configurationsProvider, final Supplier<PrimesFlags> flagsSupplier, final Supplier<SharedPreferences> sharedPreferencesSupplier, final PrimesThreadsConfigurations threadsConfigurations, final Supplier<Shutdown> shutdownSupplier) {
        if (!PrimesApiImpl.isPrimesSupported()) {
            return new ApiProvider(this) { // from class: com.google.android.libraries.performance.primes.ApiProviderDefault.1
                @Override // com.google.android.libraries.performance.primes.ApiProvider
                public PrimesApi getPrimesApi() {
                    return new NoopPrimesApi();
                }
            };
        }
        final AppLifecycleMonitor appLifecycleMonitor = AppLifecycleMonitor.getInstance(application);
        return new ApiProvider(this) { // from class: com.google.android.libraries.performance.primes.ApiProviderDefault.2
            @Override // com.google.android.libraries.performance.primes.ApiProvider
            public PrimesApi getPrimesApi() {
                Runnable createAndRegisterInitTriggerTask;
                PrimesApiImpl primesApiImpl = new PrimesApiImpl(application, PrimesExecutors.newPrimesExecutorSupplier(threadsConfigurations), threadsConfigurations.enableEarlyTimers());
                ExecutorService initExecutor = PrimesExecutors.initExecutor(threadsConfigurations);
                PrimesThreadsConfigurations.InitAfterResumedFlag initAfterResumed = threadsConfigurations.getInitAfterResumed();
                if (initAfterResumed == null) {
                    createAndRegisterInitTriggerTask = primesApiImpl.createInitTriggerTask(initExecutor, configurationsProvider, flagsSupplier, sharedPreferencesSupplier, shutdownSupplier, threadsConfigurations.getPrimesExecutorService() == null);
                } else {
                    createAndRegisterInitTriggerTask = primesApiImpl.createAndRegisterInitTriggerTask(initExecutor, configurationsProvider, flagsSupplier, sharedPreferencesSupplier, shutdownSupplier, threadsConfigurations.getPrimesExecutorService() == null);
                }
                ApiProviderDefault.scheduleOrRunInitTask(initAfterResumed, threadsConfigurations.getActivityResumedCallback(), appLifecycleMonitor, initExecutor, createAndRegisterInitTriggerTask, new Supplier<Boolean>() { // from class: com.google.android.libraries.performance.primes.ApiProviderDefault.2.1
                    /* JADX WARN: Can't rename method to resolve collision */
                    @Override // com.google.common.base.Supplier
                    public Boolean get() {
                        return Boolean.valueOf(ProcessStats.isMyProcessInForeground(application));
                    }
                });
                return primesApiImpl;
            }
        };
    }

    static void scheduleOrRunInitTask(final PrimesThreadsConfigurations.InitAfterResumedFlag initAfterResumedFlag, final PrimesThreadsConfigurations.ActivityResumedCallback activityResumedCallback, final AppLifecycleMonitor lifecycleMonitor, final ExecutorService initExecutor, final Runnable initTask, final Supplier<Boolean> foregroundOracle) {
        if (initAfterResumedFlag != null) {
            PrimesExecutors.handleFuture(initExecutor.submit(TracePropagation.propagateRunnable(new Runnable() { // from class: com.google.android.libraries.performance.primes.ApiProviderDefault.3
                @Override // java.lang.Runnable
                public void run() {
                    Tracer.checkTrace();
                    ApiProviderDefault.initialize(AppLifecycleMonitor.this, initTask, initAfterResumedFlag, activityResumedCallback, foregroundOracle);
                }
            })));
            ThreadUtil.postDelayedOnUiThread(initTask, 7000L);
            return;
        }
        PrimesLog.w("PrimesInit", "Primes instant initialization", new Object[0]);
        initTask.run();
    }

    static void initialize(AppLifecycleMonitor lifecycleMonitor, Runnable initTask, PrimesThreadsConfigurations.InitAfterResumedFlag initAfterResumedFlag, PrimesThreadsConfigurations.ActivityResumedCallback activityResumedCallback, Supplier<Boolean> foregroundOracle) {
        boolean z = initAfterResumedFlag != null && initAfterResumedFlag.isEnabled();
        PrimesLog.w("PrimesInit", "initAfterResumed: %b", Boolean.valueOf(z));
        if (z && foregroundOracle.get().booleanValue()) {
            PrimesLog.w("PrimesInit", "scheduling Primes-init task", new Object[0]);
            PrimesExecutors.onActivityResumedTrigger(lifecycleMonitor, activityResumedCallback).execute(initTask);
            return;
        }
        PrimesLog.w("PrimesInit", "executing Primes-init task", new Object[0]);
        initTask.run();
    }
}
