package com.google.android.libraries.performance.primes;

import android.app.Application;
import com.google.android.libraries.performance.primes.sampling.ProbabilitySampler;
import com.google.android.libraries.performance.primes.transmitter.MetricTransmitter;
import com.google.common.base.Optional;
import com.google.common.base.Supplier;
import com.google.common.util.concurrent.ListeningScheduledExecutorService;
import java.util.concurrent.ConcurrentHashMap;
import javax.inject.Provider;

/* loaded from: classes.dex */
final class TimerMetricServiceWithTracing extends TimerMetricService {
    private final TraceMetricService traceMetricService;

    /* JADX INFO: Access modifiers changed from: package-private */
    public static TimerMetricServiceWithTracing createService(Provider<MetricTransmitter> transmitterProvider, Application application, Supplier<MetricStamper> metricStamperSupplier, Supplier<ListeningScheduledExecutorService> executorServiceSupplier, TraceMetricService traceMetricService, PrimesTimerConfigurations configs, Optional<ConcurrentHashMap<String, TimerEvent>> timerEvents) {
        return new TimerMetricServiceWithTracing(transmitterProvider, application, metricStamperSupplier, executorServiceSupplier, traceMetricService, ProbabilitySampler.getDefaultInstance(configs.getSamplingProbability()), configs.getSampleRatePerSecond(), configs.getPerEventConfigFlags(), timerEvents.or(new ConcurrentHashMap<>()));
    }

    TimerMetricServiceWithTracing(Provider<MetricTransmitter> transmitterProvider, Application application, Supplier<MetricStamper> metricStamperSupplier, Supplier<ListeningScheduledExecutorService> executorServiceSupplier, TraceMetricService traceMetricService, ProbabilitySampler probabilitySampler, int maxSamplesPerSecond, Optional<PrimesPerEventConfigurationFlags> perEventConfigFlags, ConcurrentHashMap<String, TimerEvent> timerEvents) {
        super(transmitterProvider, application, metricStamperSupplier, executorServiceSupplier, probabilitySampler, maxSamplesPerSecond, perEventConfigFlags, timerEvents);
        this.traceMetricService = traceMetricService;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.libraries.performance.primes.TimerMetricService, com.google.android.libraries.performance.primes.AbstractMetricService
    public void shutdownService() {
        super.shutdownService();
        this.traceMetricService.cancelTracingIfActive();
    }
}
