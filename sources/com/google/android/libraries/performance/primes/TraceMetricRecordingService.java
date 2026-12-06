package com.google.android.libraries.performance.primes;

import android.app.Application;
import com.google.android.libraries.performance.primes.MetricRecorder;
import com.google.android.libraries.performance.primes.transmitter.MetricTransmitter;
import com.google.common.base.Supplier;
import com.google.common.util.concurrent.ListeningScheduledExecutorService;
import java.io.Serializable;
import javax.inject.Provider;
import logs.proto.wireless.performance.mobile.ExtensionMetric;
import logs.proto.wireless.performance.mobile.PrimesTraceOuterClass;
import logs.proto.wireless.performance.mobile.SystemHealthProto;

/* loaded from: classes.dex */
class TraceMetricRecordingService extends AbstractMetricService {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static synchronized TraceMetricRecordingService createService(Provider<MetricTransmitter> metricTransmitterProvider, Application application, Supplier<MetricStamper> metricStamperSupplier, Supplier<ListeningScheduledExecutorService> executorServiceSupplier) {
        TraceMetricRecordingService traceMetricRecordingService;
        synchronized (TraceMetricRecordingService.class) {
            traceMetricRecordingService = new TraceMetricRecordingService(metricTransmitterProvider, application, metricStamperSupplier, executorServiceSupplier);
        }
        return traceMetricRecordingService;
    }

    TraceMetricRecordingService(Provider<MetricTransmitter> metricTransmitterProvider, Application application, Supplier<MetricStamper> metricStamperSupplier, Supplier<ListeningScheduledExecutorService> executorServiceSupplier) {
        super(metricTransmitterProvider, application, metricStamperSupplier, executorServiceSupplier, MetricRecorder.RunIn.BACKGROUND_THREAD);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void record(PrimesTraceOuterClass.PrimesTrace trace, ExtensionMetric.MetricExtension metricExtension, String accountableComponentName) {
        SystemHealthProto.SystemHealthMetric build = SystemHealthProto.SystemHealthMetric.newBuilder().setPrimesTrace(trace).build();
        Serializable[] serializableArr = new Serializable[2];
        serializableArr[0] = trace.hasTraceId() ? Long.valueOf(trace.getTraceId()) : null;
        serializableArr[1] = trace.getSpans(0).getConstantName();
        PrimesLog.d("BaseTraceMetricService", "Recording trace %d: %s", serializableArr);
        recordSystemHealthMetric(build, metricExtension, accountableComponentName);
    }

    @Override // com.google.android.libraries.performance.primes.AbstractMetricService
    void shutdownService() {
    }
}
