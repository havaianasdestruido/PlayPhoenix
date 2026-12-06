package com.google.android.libraries.performance.primes;

import com.google.android.libraries.performance.primes.sampling.PrimesSampling;
import com.google.android.libraries.performance.primes.transmitter.MetricTransmitter;
import com.google.android.libraries.stitch.util.Preconditions;
import com.google.common.base.Supplier;
import com.google.common.util.concurrent.ListeningScheduledExecutorService;
import javax.inject.Provider;
import logs.proto.wireless.performance.mobile.ExtensionMetric;
import logs.proto.wireless.performance.mobile.SystemHealthProto;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class MetricRecorder {
    private final Supplier<ListeningScheduledExecutorService> executorServiceSupplier;
    private final PrimesSampling instrumentationSampling;
    private final Supplier<MetricStamper> metricStamperSupplier;
    private final Provider<MetricTransmitter> metricTransmitterProvider;
    private final RunIn whereToRun;

    /* loaded from: classes.dex */
    public enum RunIn {
        SAME_THREAD,
        BACKGROUND_THREAD
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public MetricRecorder(Provider<MetricTransmitter> metricTransmitterProvider, Supplier<MetricStamper> metricStamperSupplier, Supplier<ListeningScheduledExecutorService> executorServiceSupplier, RunIn whereToRun, int sampleRatePerSecond) {
        this.metricTransmitterProvider = (Provider) Preconditions.checkNotNull(metricTransmitterProvider);
        this.metricStamperSupplier = (Supplier) Preconditions.checkNotNull(metricStamperSupplier);
        this.executorServiceSupplier = executorServiceSupplier;
        this.whereToRun = whereToRun;
        this.instrumentationSampling = new PrimesSampling(sampleRatePerSecond);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean shouldRecord() {
        return !this.instrumentationSampling.isSampleRateExceeded();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void record(String customEventName, boolean isEventNameConstant, SystemHealthProto.SystemHealthMetric message, ExtensionMetric.MetricExtension metricExtension, String accountableComponentName) {
        record(this.whereToRun, customEventName, isEventNameConstant, message, metricExtension, accountableComponentName);
    }

    private void record(RunIn where, final String customEventName, boolean isEventNameConstant, final SystemHealthProto.SystemHealthMetric message, final ExtensionMetric.MetricExtension metricExtension, final String accountableComponentName) {
        if (where == RunIn.SAME_THREAD) {
            lambda$recordInBackground$0$MetricRecorder(customEventName, isEventNameConstant, message, metricExtension, accountableComponentName);
        } else {
            recordInBackground(customEventName, isEventNameConstant, message, metricExtension, accountableComponentName);
        }
    }

    private void recordInBackground(final String customEventName, final boolean isEventNameConstant, final SystemHealthProto.SystemHealthMetric message, final ExtensionMetric.MetricExtension metricExtension, final String accountableComponentName) {
        this.executorServiceSupplier.get().submit(new Runnable(this, customEventName, isEventNameConstant, message, metricExtension, accountableComponentName) { // from class: com.google.android.libraries.performance.primes.MetricRecorder$$Lambda$0
            private final MetricRecorder arg$1;
            private final String arg$2;
            private final boolean arg$3;
            private final SystemHealthProto.SystemHealthMetric arg$4;
            private final ExtensionMetric.MetricExtension arg$5;
            private final String arg$6;

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.arg$1 = this;
                this.arg$2 = customEventName;
                this.arg$3 = isEventNameConstant;
                this.arg$4 = message;
                this.arg$5 = metricExtension;
                this.arg$6 = accountableComponentName;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.arg$1.lambda$recordInBackground$0$MetricRecorder(this.arg$2, this.arg$3, this.arg$4, this.arg$5, this.arg$6);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: recordInternal */
    public void lambda$recordInBackground$0$MetricRecorder(String customEventName, boolean isEventNameConstant, SystemHealthProto.SystemHealthMetric metric, ExtensionMetric.MetricExtension metricExtension, String accountableComponentName) {
        if (metric == null) {
            String valueOf = String.valueOf(customEventName);
            PrimesLog.w("MetricRecorder", valueOf.length() != 0 ? "metric is null, skipping recorded metric for event: ".concat(valueOf) : new String("metric is null, skipping recorded metric for event: "), new Object[0]);
            return;
        }
        SystemHealthProto.SystemHealthMetric.Builder builder = this.metricStamperSupplier.get().stamp(metric).toBuilder();
        if (isEventNameConstant) {
            if (customEventName != null) {
                builder.setConstantEventName(customEventName);
            } else {
                builder.clearConstantEventName();
            }
        } else if (customEventName != null) {
            builder.setCustomEventName(customEventName);
        } else {
            builder.clearCustomEventName();
        }
        if (metricExtension != null) {
            builder.setMetricExtension(metricExtension);
        }
        if (accountableComponentName != null) {
            builder.setAccountableComponent(SystemHealthProto.AccountableComponent.newBuilder().setCustomName(accountableComponentName));
        }
        this.metricTransmitterProvider.get().send(builder.build());
        this.instrumentationSampling.incrementSampleCount();
    }
}
