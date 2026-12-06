package com.google.android.libraries.performance.primes;

import android.app.Activity;
import android.app.Application;
import com.google.android.libraries.performance.primes.AppLifecycleListener;
import com.google.common.base.Supplier;
import com.google.common.util.concurrent.ListeningScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import logs.proto.wireless.performance.mobile.MemoryMetric;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class MemoryMetricMonitor {
    private final AppLifecycleMonitor appLifecycleMonitor;
    private final Callback callback;
    private final Supplier<ListeningScheduledExecutorService> executorServiceSupplier;
    private ScheduledFuture<?> futureMemoryBackgroundTask;
    private ScheduledFuture<?> futureMemoryForegroundTask;
    private final AtomicBoolean hasMemoryMonitorStarted;
    private final AppLifecycleListener.OnAppToBackground onAppToBackground;
    private final AppLifecycleListener.OnAppToForeground onAppToForeground;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public interface Callback {
        void onEvent(MemoryMetric.MemoryUsageMetric.MemoryEventCode memoryEventCode, String activityName);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public MemoryMetricMonitor(Callback callback, Application appToMonitor, Supplier<ListeningScheduledExecutorService> executorServiceSupplier) {
        this(callback, appToMonitor, executorServiceSupplier, AppLifecycleMonitor.getInstance(appToMonitor));
    }

    MemoryMetricMonitor(Callback callback, Application appToMonitor, Supplier<ListeningScheduledExecutorService> executorServiceSupplier, AppLifecycleMonitor appLifecycleMonitor) {
        this.hasMemoryMonitorStarted = new AtomicBoolean(false);
        this.onAppToBackground = new AppLifecycleListener.OnAppToBackground() { // from class: com.google.android.libraries.performance.primes.MemoryMetricMonitor.1
            @Override // com.google.android.libraries.performance.primes.AppLifecycleListener.OnAppToBackground
            public void onAppToBackground(Activity activity) {
                final String simpleName = activity.getClass().getSimpleName();
                MemoryMetricMonitor.this.callback.onEvent(MemoryMetric.MemoryUsageMetric.MemoryEventCode.APP_TO_BACKGROUND, simpleName);
                MemoryMetricMonitor.this.cancelFutureTasksIfAny();
                MemoryMetricMonitor memoryMetricMonitor = MemoryMetricMonitor.this;
                memoryMetricMonitor.futureMemoryBackgroundTask = ((ListeningScheduledExecutorService) memoryMetricMonitor.executorServiceSupplier.get()).schedule(new Runnable() { // from class: com.google.android.libraries.performance.primes.MemoryMetricMonitor.1.1
                    @Override // java.lang.Runnable
                    public void run() {
                        MemoryMetricMonitor.this.callback.onEvent(MemoryMetric.MemoryUsageMetric.MemoryEventCode.APP_IN_BACKGROUND_FOR_SECONDS, simpleName);
                    }
                }, 10L, TimeUnit.SECONDS);
            }
        };
        this.onAppToForeground = new AppLifecycleListener.OnAppToForeground() { // from class: com.google.android.libraries.performance.primes.MemoryMetricMonitor.2
            @Override // com.google.android.libraries.performance.primes.AppLifecycleListener.OnAppToForeground
            public void onAppToForeground(Activity activity) {
                final String simpleName = activity.getClass().getSimpleName();
                MemoryMetricMonitor.this.callback.onEvent(MemoryMetric.MemoryUsageMetric.MemoryEventCode.APP_TO_FOREGROUND, simpleName);
                MemoryMetricMonitor.this.cancelFutureTasksIfAny();
                MemoryMetricMonitor memoryMetricMonitor = MemoryMetricMonitor.this;
                memoryMetricMonitor.futureMemoryForegroundTask = ((ListeningScheduledExecutorService) memoryMetricMonitor.executorServiceSupplier.get()).schedule(new Runnable() { // from class: com.google.android.libraries.performance.primes.MemoryMetricMonitor.2.1
                    @Override // java.lang.Runnable
                    public void run() {
                        MemoryMetricMonitor.this.callback.onEvent(MemoryMetric.MemoryUsageMetric.MemoryEventCode.APP_IN_FOREGROUND_FOR_SECONDS, simpleName);
                    }
                }, 10L, TimeUnit.SECONDS);
            }
        };
        this.callback = callback;
        this.executorServiceSupplier = executorServiceSupplier;
        this.appLifecycleMonitor = appLifecycleMonitor;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void start() {
        if (this.hasMemoryMonitorStarted.getAndSet(true)) {
            PrimesLog.w("MemoryMetricMonitor", "Memory Monitor has already started. This MemoryMetricMonitor.start() is ignored.", new Object[0]);
            return;
        }
        this.appLifecycleMonitor.register(this.onAppToBackground);
        this.appLifecycleMonitor.register(this.onAppToForeground);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void cancelFutureTasksIfAny() {
        ScheduledFuture<?> scheduledFuture = this.futureMemoryForegroundTask;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(true);
            this.futureMemoryForegroundTask = null;
        }
        ScheduledFuture<?> scheduledFuture2 = this.futureMemoryBackgroundTask;
        if (scheduledFuture2 != null) {
            scheduledFuture2.cancel(true);
            this.futureMemoryBackgroundTask = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void stop() {
        this.appLifecycleMonitor.unregister(this.onAppToBackground);
        this.appLifecycleMonitor.unregister(this.onAppToForeground);
    }
}
