package com.google.android.libraries.performance.primes;

import android.app.Application;
import com.google.android.libraries.performance.primes.MetricRecorder;
import com.google.android.libraries.performance.primes.transmitter.MetricTransmitter;
import com.google.android.libraries.stitch.util.Preconditions;
import com.google.common.base.Supplier;
import com.google.common.util.concurrent.ListeningScheduledExecutorService;
import javax.inject.Provider;
import logs.proto.wireless.performance.mobile.ExtensionMetric;
import logs.proto.wireless.performance.mobile.SystemHealthProto;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public abstract class AbstractMetricService implements ShutdownListener {
    private final Application application;
    private final Supplier<ListeningScheduledExecutorService> executorServiceSupplier;
    private final MetricRecorder metricRecorder;
    private volatile boolean shutdown;

    abstract void shutdownService();

    /* JADX INFO: Access modifiers changed from: protected */
    public AbstractMetricService(Provider<MetricTransmitter> metricTransmitterProvider, Application application, Supplier<MetricStamper> metricStamperSupplier, Supplier<ListeningScheduledExecutorService> executorServiceSupplier, MetricRecorder.RunIn whereToRun) {
        this(metricTransmitterProvider, application, metricStamperSupplier, executorServiceSupplier, whereToRun, Integer.MAX_VALUE);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public AbstractMetricService(Provider<MetricTransmitter> metricTransmitterProvider, Application application, Supplier<MetricStamper> metricStamperSupplier, Supplier<ListeningScheduledExecutorService> executorServiceSupplier, MetricRecorder.RunIn whereToRun, int sampleRate) {
        Preconditions.checkNotNull(metricTransmitterProvider);
        Preconditions.checkNotNull(application);
        this.application = application;
        this.executorServiceSupplier = executorServiceSupplier;
        this.metricRecorder = new MetricRecorder(metricTransmitterProvider, metricStamperSupplier, executorServiceSupplier, whereToRun, sampleRate);
    }

    @Override // com.google.android.libraries.performance.primes.ShutdownListener
    public void onShutdown() {
        this.shutdown = true;
        shutdownService();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public boolean isShutdown() {
        return this.shutdown;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final Application getApplication() {
        return this.application;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final boolean shouldRecord() {
        return this.metricRecorder.shouldRecord();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void recordSystemHealthMetric(String customEventName, boolean isEventNameConstant, SystemHealthProto.SystemHealthMetric metric, ExtensionMetric.MetricExtension metricExtension) {
        recordSystemHealthMetric(customEventName, isEventNameConstant, metric, metricExtension, null);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void recordSystemHealthMetric(SystemHealthProto.SystemHealthMetric metric) {
        recordSystemHealthMetric(null, true, metric, null, null);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void recordSystemHealthMetric(String customEventName, boolean isEventNameConstant, SystemHealthProto.SystemHealthMetric metric) {
        recordSystemHealthMetric(customEventName, isEventNameConstant, metric, null, null);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void recordSystemHealthMetric(SystemHealthProto.SystemHealthMetric metric, ExtensionMetric.MetricExtension metricExtension, String accountableComponentName) {
        recordSystemHealthMetric(null, true, metric, metricExtension, accountableComponentName);
    }

    private void recordSystemHealthMetric(String customEventName, boolean isEventNameConstant, SystemHealthProto.SystemHealthMetric metric, ExtensionMetric.MetricExtension metricExtension, String accountableComponentName) {
        if (!isShutdown()) {
            this.metricRecorder.record(customEventName, isEventNameConstant, metric, metricExtension, accountableComponentName);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final ListeningScheduledExecutorService getListeningScheduledExecutorService() {
        return this.executorServiceSupplier.get();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final Supplier<ListeningScheduledExecutorService> getScheduledExecutorSupplier() {
        return this.executorServiceSupplier;
    }
}
