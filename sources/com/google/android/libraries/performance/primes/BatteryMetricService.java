package com.google.android.libraries.performance.primes;

import android.app.Activity;
import android.app.Application;
import android.content.SharedPreferences;
import com.google.android.libraries.performance.primes.AppLifecycleListener;
import com.google.android.libraries.performance.primes.MetricRecorder;
import com.google.android.libraries.performance.primes.battery.BatteryCapture;
import com.google.android.libraries.performance.primes.battery.StatsStorage;
import com.google.android.libraries.performance.primes.battery.SystemHealthCapture;
import com.google.android.libraries.performance.primes.transmitter.MetricTransmitter;
import com.google.android.libraries.stitch.util.ThreadUtil;
import com.google.common.base.Optional;
import com.google.common.base.Preconditions;
import com.google.common.base.Supplier;
import com.google.common.util.concurrent.AsyncCallable;
import com.google.common.util.concurrent.Futures;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.ListeningScheduledExecutorService;
import java.io.IOException;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import javax.inject.Provider;
import logs.proto.wireless.performance.mobile.BatteryMetric;
import logs.proto.wireless.performance.mobile.SystemHealthProto;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class BatteryMetricService extends AbstractMetricService implements AppLifecycleListener.OnAppToBackground, AppLifecycleListener.OnAppToForeground, PrimesStartupListener {
    private final BatteryCapture batteryCapture;
    final AtomicBoolean inForeground;
    private final AtomicBoolean monitoring;
    final ConcurrentHashMap<String, ListenableFuture<BatteryCapture.Snapshot>> startSnapshots;
    private final StatsStorage storage;

    /* JADX INFO: Access modifiers changed from: package-private */
    public static BatteryMetricService createService(Provider<MetricTransmitter> metricTransmitterProvider, Application application, Supplier<MetricStamper> metricStamperSupplier, Supplier<ListeningScheduledExecutorService> executorServiceSupplier, SharedPreferences sharedPreferences, Optional<PrimesBatteryConfigurations> optionalConfigs) {
        return new BatteryMetricService(metricTransmitterProvider, application, metricStamperSupplier, executorServiceSupplier, sharedPreferences, new BatteryCapture(metricStamperSupplier, new SystemHealthCapture(application), BatteryMetricService$$Lambda$0.$instance, BatteryMetricService$$Lambda$1.$instance, optionalConfigs.or(PrimesBatteryConfigurations.newBuilder().build()).getMetricExtensionProvider()));
    }

    BatteryMetricService(Provider<MetricTransmitter> metricTransmitterProvider, Application application, Supplier<MetricStamper> metricStamperSupplier, Supplier<ListeningScheduledExecutorService> executorServiceSupplier, SharedPreferences sharedPreferences, BatteryCapture batteryCapture) {
        super(metricTransmitterProvider, application, metricStamperSupplier, executorServiceSupplier, MetricRecorder.RunIn.SAME_THREAD);
        this.monitoring = new AtomicBoolean();
        this.inForeground = new AtomicBoolean();
        this.startSnapshots = new ConcurrentHashMap<>();
        this.storage = new StatsStorage(sharedPreferences);
        this.batteryCapture = batteryCapture;
    }

    @Override // com.google.android.libraries.performance.primes.PrimesStartupListener
    public void onPrimesInitialize() {
    }

    @Override // com.google.android.libraries.performance.primes.PrimesStartupListener
    public void onFirstActivityCreated() {
        onAppToForeground(null);
        if (!this.monitoring.getAndSet(true)) {
            AppLifecycleMonitor.getInstance(getApplication()).register(this);
        }
    }

    @Override // com.google.android.libraries.performance.primes.AppLifecycleListener.OnAppToForeground
    public void onAppToForeground(Activity activity) {
        if (!this.inForeground.get()) {
            PrimesExecutors.handleListenableFuture(onAppToForeground());
        }
    }

    ListenableFuture<Void> onAppToForeground() {
        if (this.inForeground.getAndSet(true)) {
            PrimesLog.w("BatteryMetricService", "App is already in the foreground.", new Object[0]);
            return Futures.immediateCancelledFuture();
        }
        return captureAndLog(BatteryMetric.BatteryStatsDiff.SampleInfo.BACKGROUND_TO_FOREGROUND, null, true);
    }

    @Override // com.google.android.libraries.performance.primes.AppLifecycleListener.OnAppToBackground
    public void onAppToBackground(Activity activity) {
        PrimesExecutors.handleListenableFuture(onAppToBackground());
    }

    ListenableFuture<Void> onAppToBackground() {
        try {
            Preconditions.checkState(this.inForeground.getAndSet(false));
            return captureAndLog(BatteryMetric.BatteryStatsDiff.SampleInfo.FOREGROUND_TO_BACKGROUND, null, true);
        } catch (Exception e) {
            return Futures.immediateFailedFuture(e);
        }
    }

    @Override // com.google.android.libraries.performance.primes.AbstractMetricService
    void shutdownService() {
        if (this.monitoring.getAndSet(false)) {
            AppLifecycleMonitor.getInstance(getApplication()).unregister(this);
        }
        synchronized (this.storage) {
            this.storage.clear();
        }
    }

    private BatteryCapture.Snapshot captureBattery(BatteryMetric.BatteryStatsDiff.SampleInfo sampleInfo, String customEventName, boolean isEventNameConstant) {
        return this.batteryCapture.takeSnapshot(sampleInfo, customEventName, isEventNameConstant);
    }

    private void log(StatsStorage.StatsRecord startRecord, StatsStorage.StatsRecord endRecord) {
        PrimesLog.v("BatteryMetricService", "log start: %s\nend: %s", startRecord, endRecord);
        SystemHealthProto.SystemHealthMetric createBatteryMetric = this.batteryCapture.createBatteryMetric(startRecord, endRecord);
        if (createBatteryMetric != null) {
            Boolean isEventNameConstant = endRecord.isEventNameConstant();
            recordSystemHealthMetric(endRecord.getCustomEventName(), isEventNameConstant != null ? isEventNameConstant.booleanValue() : false, createBatteryMetric, endRecord.getMetricExtension());
        }
    }

    private ListenableFuture<Void> captureAndLog(final BatteryMetric.BatteryStatsDiff.SampleInfo sampleInfo, final String customEventName, final boolean isEventNameConstant) {
        return Futures.submitAsync(new AsyncCallable(this, sampleInfo, customEventName, isEventNameConstant) { // from class: com.google.android.libraries.performance.primes.BatteryMetricService$$Lambda$6
            private final BatteryMetricService arg$1;
            private final BatteryMetric.BatteryStatsDiff.SampleInfo arg$2;
            private final String arg$3;
            private final boolean arg$4;

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.arg$1 = this;
                this.arg$2 = sampleInfo;
                this.arg$3 = customEventName;
                this.arg$4 = isEventNameConstant;
            }

            @Override // com.google.common.util.concurrent.AsyncCallable
            public ListenableFuture call() {
                return this.arg$1.lambda$captureAndLog$4$BatteryMetricService(this.arg$2, this.arg$3, this.arg$4);
            }
        }, getListeningScheduledExecutorService());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ ListenableFuture lambda$captureAndLog$4$BatteryMetricService(BatteryMetric.BatteryStatsDiff.SampleInfo sampleInfo, String str, boolean z) throws Exception {
        StatsStorage.StatsRecord readStatsRecord;
        boolean writeStatsRecord;
        ThreadUtil.ensureBackgroundThread();
        if (!isShutdown()) {
            synchronized (this.storage) {
                readStatsRecord = this.storage.readStatsRecord();
            }
            StatsStorage.StatsRecord statsRecord = captureBattery(sampleInfo, str, z).toStatsRecord();
            synchronized (this.storage) {
                writeStatsRecord = this.storage.writeStatsRecord(statsRecord);
            }
            if (writeStatsRecord) {
                log(readStatsRecord, statsRecord);
            } else {
                shutdownService();
                return Futures.immediateFailedFuture(new IOException("Failure storing persistent snapshot and helper data"));
            }
        } else {
            PrimesLog.d("BatteryMetricService", "service is shutdown - skipping capture", new Object[0]);
        }
        return Futures.immediateFuture(null);
    }
}
