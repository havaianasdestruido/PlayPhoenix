package com.google.android.libraries.performance.primes;

import java.lang.Thread;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
final class ConfiguredPrimesApi implements PrimesApi {
    final LazyMetricServices lazyServices;
    private final String packageName;

    /* JADX INFO: Access modifiers changed from: package-private */
    public ConfiguredPrimesApi(LazyMetricServices lazyServices, String packageName) {
        this.lazyServices = lazyServices;
        this.packageName = packageName;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public List<PrimesStartupListener> initAndGetServices() {
        List<PrimesStartupListener> startMetricServices = startMetricServices();
        if (this.lazyServices.memoryLeakMetricEnabled()) {
            this.lazyServices.memoryLeakMetricService().startMonitoring();
        } else {
            logDebug("Memory Leak metric disabled", new Object[0]);
        }
        return startMetricServices;
    }

    private List<PrimesStartupListener> startMetricServices() {
        ArrayList arrayList = new ArrayList();
        if (this.lazyServices.crashMetricEnabled()) {
            arrayList.add(this.lazyServices.crashMetricService());
        } else {
            logDebug("Crash metric disabled - not registering for startup notifications.", new Object[0]);
        }
        if (this.lazyServices.strictModeEnabled()) {
            arrayList.add(this.lazyServices.strictModeService());
        } else {
            logDebug("Strict mode disabled", new Object[0]);
        }
        if (this.lazyServices.autoPackageMetricEnabled()) {
            arrayList.add(this.lazyServices.packageMetricService());
            logDebug("Package metric: registered for startup notifications", new Object[0]);
        }
        if (this.lazyServices.batteryMetricEnabled()) {
            arrayList.add(this.lazyServices.batteryMetricService());
            logDebug("Battery metrics enabled", new Object[0]);
        } else {
            logDebug("Battery metric disabled", new Object[0]);
        }
        if (this.lazyServices.magicEyeLogEnabled()) {
            arrayList.add(this.lazyServices.magicEyeLogService());
        } else {
            logDebug("MagicEye logging metric disabled", new Object[0]);
        }
        if (this.lazyServices.frameMetricEnabled()) {
            arrayList.add(this.lazyServices.frameMetricService());
        }
        if (this.lazyServices.cpuProfilingEnabled()) {
            arrayList.add(this.lazyServices.cpuProfilingService());
        } else {
            logDebug("Cpu profiling disabled", new Object[0]);
        }
        if (this.lazyServices.startupMetricEnabled()) {
            this.lazyServices.startupMetricHandler();
        } else {
            logDebug("Startup metric disabled", new Object[0]);
        }
        return arrayList;
    }

    private void logDebug(String msg, Object... args) {
        if (PrimesLog.dLoggable("Primes")) {
            String str = this.packageName;
            StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 2 + String.valueOf(msg).length());
            sb.append(str);
            sb.append(": ");
            sb.append(msg);
            PrimesLog.d("Primes", sb.toString(), args);
        }
    }

    @Override // com.google.android.libraries.performance.primes.PrimesApi
    public void shutdown() {
        this.lazyServices.getShutdown().shutdown();
    }

    @Override // com.google.android.libraries.performance.primes.PrimesApi
    public void startMemoryMonitor() {
        if (this.lazyServices.memoryMetricEnabled()) {
            this.lazyServices.memoryMetricService().startMonitoring();
        }
    }

    @Override // com.google.android.libraries.performance.primes.PrimesApi
    public Thread.UncaughtExceptionHandler wrapCrashReportingIntoUncaughtExceptionHandler(Thread.UncaughtExceptionHandler handler) {
        if (this.lazyServices.crashMetricEnabled()) {
            return this.lazyServices.crashMetricService().wrapUncaughtExceptionHandlerWithPrimesHandler(handler);
        }
        logDebug("Primes crash monitoring is not enabled, yet a UncaughtExceptionHandler withcrash monitoring was requested.", new Object[0]);
        return handler;
    }
}
