package com.google.android.libraries.performance.primes;

import android.app.Activity;
import android.app.Application;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import com.google.android.libraries.performance.primes.AppLifecycleListener;
import com.google.android.libraries.performance.primes.MetricRecorder;
import com.google.android.libraries.performance.primes.hprof.PrimesHprofs;
import com.google.android.libraries.performance.primes.leak.LeakInfo;
import com.google.android.libraries.performance.primes.leak.LeakListener;
import com.google.android.libraries.performance.primes.leak.LeakWatcher;
import com.google.android.libraries.performance.primes.metriccapture.TimeCapture;
import com.google.android.libraries.performance.primes.transmitter.MetricTransmitter;
import com.google.android.libraries.stitch.util.Preconditions;
import com.google.common.base.Optional;
import com.google.common.base.Supplier;
import com.google.common.util.concurrent.ListeningScheduledExecutorService;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import javax.inject.Provider;
import logs.proto.wireless.performance.mobile.SystemHealthProto;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class MemoryLeakMetricService extends AbstractMetricService implements AppLifecycleListener.OnActivityDestroyed {
    private final AppLifecycleMonitor appLifecycleMonitor;
    private final Application application;
    private ScheduledFuture<?> dumpFutureTask;
    private final AtomicBoolean dumpScheduled;
    private final Supplier<ListeningScheduledExecutorService> executorServiceSupplier;
    private final boolean heapDumpEligible;
    private final boolean heapDumpEnabled;
    private final AtomicLong lastSent;
    private final boolean leakDetectionV2Enabled;
    private final LeakWatcher leakWatcher;

    MemoryLeakMetricService(Application application, boolean leakDetectionV2Enabled, boolean heapDumpEnabled, AppLifecycleMonitor appLifecycleMonitor, Supplier<MetricStamper> metricStamperSupplier, Supplier<ListeningScheduledExecutorService> executorServiceSupplier, LeakWatcher leakWatcher, Provider<MetricTransmitter> metricTransmitterProvider) {
        super(metricTransmitterProvider, application, metricStamperSupplier, executorServiceSupplier, MetricRecorder.RunIn.BACKGROUND_THREAD);
        this.lastSent = new AtomicLong();
        this.dumpScheduled = new AtomicBoolean();
        this.application = (Application) Preconditions.checkNotNull(application);
        this.leakDetectionV2Enabled = leakDetectionV2Enabled;
        this.heapDumpEnabled = heapDumpEnabled;
        this.appLifecycleMonitor = (AppLifecycleMonitor) Preconditions.checkNotNull(appLifecycleMonitor);
        this.executorServiceSupplier = (Supplier) Preconditions.checkNotNull(executorServiceSupplier);
        LeakWatcher leakWatcher2 = (LeakWatcher) Preconditions.checkNotNull(leakWatcher);
        this.leakWatcher = leakWatcher2;
        leakWatcher2.setLeakListener(new PrimesLeakListener());
        this.heapDumpEligible = PrimesHprofs.isHeapDumpEligible(application);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static MemoryLeakMetricService createService(Provider<MetricTransmitter> metricTransmitterProvider, Application application, boolean leakDetectionV2Enabled, Supplier<MetricStamper> metricStamperSupplier, Supplier<ListeningScheduledExecutorService> executorServiceSupplier, Optional<PrimesMemoryLeakConfigurations> optionalConfigs, AppLifecycleMonitor appLifecycleMonitor) {
        PrimesMemoryLeakConfigurations or = optionalConfigs.or(new PrimesMemoryLeakConfigurations(false));
        return new MemoryLeakMetricService(application, leakDetectionV2Enabled, or.isHeapDumpEnabled(), appLifecycleMonitor, metricStamperSupplier, executorServiceSupplier, new LeakWatcher(or.isQuantifyLeakSizeEnabled()), metricTransmitterProvider);
    }

    @Override // com.google.android.libraries.performance.primes.AbstractMetricService
    void shutdownService() {
        this.appLifecycleMonitor.unregister(this);
        this.leakWatcher.stop();
        cancelDumpTaskIfAny();
    }

    public void startMonitoring() {
        synchronized (this) {
            this.leakWatcher.start();
            this.appLifecycleMonitor.register(this);
        }
    }

    @Override // com.google.android.libraries.performance.primes.AppLifecycleListener.OnActivityDestroyed
    public void onActivityDestroyed(Activity activity) {
        if (!isShutdown()) {
            this.leakWatcher.watch(activity, activity.getClass().getName());
        }
    }

    /* loaded from: classes.dex */
    private final class PrimesLeakListener implements LeakListener {
        private final Map<String, LeakCounter> stats;

        private PrimesLeakListener() {
            this.stats = new HashMap();
        }

        @Override // com.google.android.libraries.performance.primes.leak.LeakListener
        public void onReleased(String name) {
            LeakCounter leakCounter = this.stats.get(name);
            if (leakCounter == null) {
                leakCounter = new LeakCounter();
                this.stats.put(name, leakCounter);
            }
            LeakCounter.access$208(leakCounter);
        }

        @Override // com.google.android.libraries.performance.primes.leak.LeakListener
        public void onLeaked(String name) {
            LeakCounter leakCounter = this.stats.get(name);
            if (leakCounter == null) {
                leakCounter = new LeakCounter();
                this.stats.put(name, leakCounter);
            }
            LeakCounter.access$308(leakCounter);
        }

        @Override // com.google.android.libraries.performance.primes.leak.LeakListener
        public void onBatchComplete(boolean leakFound) {
            SystemHealthProto.MemoryLeakMetric.Builder newBuilder = SystemHealthProto.MemoryLeakMetric.newBuilder();
            for (Map.Entry<String, LeakCounter> entry : this.stats.entrySet()) {
                String key = entry.getKey();
                LeakCounter value = entry.getValue();
                if (value.leaked > 0 || value.released > 0) {
                    newBuilder.addObjectInfo(SystemHealthProto.ObjectInfo.newBuilder().setClassName(key).setLeakedCount(value.leaked).setReleasedCount(value.released));
                    value.leaked = 0;
                    value.released = 0;
                }
            }
            if (newBuilder.getObjectInfoCount() != 0) {
                SystemHealthProto.SystemHealthMetric build = SystemHealthProto.SystemHealthMetric.newBuilder().setMemoryLeakMetric(newBuilder).build();
                if (MemoryLeakMetricService.this.shouldRecord()) {
                    MemoryLeakMetricService.this.recordSystemHealthMetric(build);
                }
            }
            if (leakFound && satisfyDumpingRequirements()) {
                scheduleHprofDump();
            }
        }

        private boolean satisfyDumpingRequirements() {
            if (MemoryLeakMetricService.this.heapDumpEligible && !MemoryLeakMetricService.this.isShutdown() && (MemoryLeakMetricService.this.heapDumpEnabled || MemoryLeakMetricService.this.leakDetectionV2Enabled)) {
                long j = MemoryLeakMetricService.this.lastSent.get();
                return j == 0 || j + 43200000 <= TimeCapture.getTime();
            }
            return false;
        }

        private void scheduleHprofDump() {
            if (MemoryLeakMetricService.this.dumpScheduled.compareAndSet(false, true)) {
                PrimesLog.d("MemoryLeakService", "Scheduling heap dump %d seconds after the next screen off.", 5);
                IntentFilter intentFilter = new IntentFilter("android.intent.action.SCREEN_OFF");
                intentFilter.addAction("android.intent.action.SCREEN_ON");
                MemoryLeakMetricService.this.application.registerReceiver(new ScreenOnOffReceiver(), intentFilter);
            }
        }

        @Override // com.google.android.libraries.performance.primes.leak.LeakListener
        public void onHeapDumpResult(List<LeakInfo> leaks) {
            SystemHealthProto.MemoryLeakMetric.Builder newBuilder = SystemHealthProto.MemoryLeakMetric.newBuilder();
            for (LeakInfo leakInfo : leaks) {
                String path = leakInfo.getPath();
                int indexOf = path.indexOf(10);
                newBuilder.addObjectInfo(SystemHealthProto.ObjectInfo.newBuilder().setClassName(indexOf < 0 ? path : path.substring(0, indexOf)).setLeakPath(path).setRetainedHeapBytes(leakInfo.getRetainedHeapSizeBytes()).setLeakedCount(1));
            }
            if (newBuilder.getObjectInfoCount() != 0) {
                SystemHealthProto.SystemHealthMetric build = SystemHealthProto.SystemHealthMetric.newBuilder().setMemoryLeakMetric(newBuilder).build();
                if (MemoryLeakMetricService.this.shouldRecord()) {
                    MemoryLeakMetricService.this.recordSystemHealthMetric(build);
                }
            }
            if (!leaks.isEmpty()) {
                PrimesLog.v("MemoryLeakService", "Primes found %d leak(s): %s", Integer.valueOf(leaks.size()), leaks);
            }
        }
    }

    /* loaded from: classes.dex */
    private static class LeakCounter {
        private int leaked;
        private int released;

        private LeakCounter() {
        }

        static /* synthetic */ int access$208(LeakCounter leakCounter) {
            int i = leakCounter.released;
            leakCounter.released = i + 1;
            return i;
        }

        static /* synthetic */ int access$308(LeakCounter leakCounter) {
            int i = leakCounter.leaked;
            leakCounter.leaked = i + 1;
            return i;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void cancelDumpTaskIfAny() {
        ScheduledFuture<?> scheduledFuture = this.dumpFutureTask;
        if (scheduledFuture != null) {
            if (!scheduledFuture.isDone()) {
                this.dumpFutureTask.cancel(true);
            }
            this.dumpFutureTask = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public final class ScreenOnOffReceiver extends BroadcastReceiver {
        ScreenOnOffReceiver() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(final Context context, Intent intent) {
            if ("android.intent.action.SCREEN_ON".equals(intent.getAction())) {
                if (MemoryLeakMetricService.this.dumpScheduled.get()) {
                    MemoryLeakMetricService.this.cancelDumpTaskIfAny();
                    return;
                }
                return;
            }
            MemoryLeakMetricService.this.cancelDumpTaskIfAny();
            MemoryLeakMetricService memoryLeakMetricService = MemoryLeakMetricService.this;
            memoryLeakMetricService.dumpFutureTask = ((ListeningScheduledExecutorService) memoryLeakMetricService.executorServiceSupplier.get()).schedule(new Runnable() { // from class: com.google.android.libraries.performance.primes.MemoryLeakMetricService.ScreenOnOffReceiver.1
                @Override // java.lang.Runnable
                public void run() {
                    if (MemoryLeakMetricService.this.dumpScheduled.compareAndSet(true, false)) {
                        context.unregisterReceiver(ScreenOnOffReceiver.this);
                        MemoryLeakMetricService.this.lastSent.set(TimeCapture.getTime());
                        MemoryLeakMetricService.this.leakWatcher.scheduleHeapDumpAndAnalysis(PrimesHprofFile.getHprofFile(context));
                    }
                }
            }, 5L, TimeUnit.SECONDS);
        }
    }
}
