package com.google.android.libraries.performance.primes;

import android.app.Application;
import com.google.android.libraries.performance.primes.MetricRecorder;
import com.google.android.libraries.performance.primes.sampling.ProbabilitySampler;
import com.google.android.libraries.performance.primes.tracing.Tracer;
import com.google.android.libraries.performance.primes.transmitter.MetricTransmitter;
import com.google.common.base.Optional;
import com.google.common.base.Supplier;
import com.google.common.util.concurrent.ListeningScheduledExecutorService;
import javax.inject.Provider;

/* loaded from: classes.dex */
class TraceMetricService extends AbstractMetricService {
    private final int maxTracingBufferSize;
    private final int minSpanDurationMs;
    private final ProbabilitySampler probabilitySampler;

    /* JADX INFO: Access modifiers changed from: package-private */
    public static synchronized TraceMetricService createServiceWithTikTokTracing(Provider<MetricTransmitter> metricTransmitterProvider, Application application, Supplier<MetricStamper> metricStamperSupplier, Supplier<ListeningScheduledExecutorService> executorServiceSupplier, Optional<PrimesTikTokTraceConfigurations> optionalTiktokConfig) {
        TraceMetricService traceMetricService;
        synchronized (TraceMetricService.class) {
            traceMetricService = new TraceMetricService(metricTransmitterProvider, application, metricStamperSupplier, executorServiceSupplier, optionalTiktokConfig.or(PrimesTikTokTraceConfigurations.newBuilder().build()).getSampleRatePerSecond(), 1.0f, 0, 0);
        }
        return traceMetricService;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static synchronized TraceMetricService createServiceWithPrimesTracing(Provider<MetricTransmitter> metricTransmitterProvider, Application application, Supplier<MetricStamper> metricStamperSupplier, Supplier<ListeningScheduledExecutorService> executorServiceSupplier, Optional<PrimesTraceConfigurations> optionalConfig) {
        TraceMetricService traceMetricService;
        synchronized (TraceMetricService.class) {
            PrimesTraceConfigurations or = optionalConfig.or(PrimesTraceConfigurations.newBuilder().build());
            traceMetricService = new TraceMetricService(metricTransmitterProvider, application, metricStamperSupplier, executorServiceSupplier, 10, or.getSamplingPropability(), or.getMinSpanDurationMs(), or.getMaxTracingBufferSize());
        }
        return traceMetricService;
    }

    TraceMetricService(Provider<MetricTransmitter> metricTransmitterProvider, Application application, Supplier<MetricStamper> metricStamperSupplier, Supplier<ListeningScheduledExecutorService> executorServiceSupplier, int samplingRatePerSecond, float samplingProbability, int minSpanDurationMs, int maxTracingBufferSize) {
        super(metricTransmitterProvider, application, metricStamperSupplier, executorServiceSupplier, MetricRecorder.RunIn.BACKGROUND_THREAD, samplingRatePerSecond);
        this.probabilitySampler = ProbabilitySampler.getDefaultInstance(samplingProbability);
        this.minSpanDurationMs = minSpanDurationMs;
        this.maxTracingBufferSize = maxTracingBufferSize;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void cancelTracingIfActive() {
        Tracer.cancel(PrimesToken.PRIMES_TOKEN);
    }

    @Override // com.google.android.libraries.performance.primes.AbstractMetricService
    void shutdownService() {
        Tracer.shutdown(PrimesToken.PRIMES_TOKEN);
    }
}
