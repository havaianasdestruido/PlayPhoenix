package com.google.android.libraries.performance.primes;

import android.app.Application;
import com.google.android.libraries.performance.primes.MetricRecorder;
import com.google.android.libraries.performance.primes.sampling.ProbabilitySampler;
import com.google.android.libraries.performance.primes.transmitter.MetricTransmitter;
import com.google.common.base.Optional;
import com.google.common.base.Supplier;
import com.google.common.util.concurrent.ListeningScheduledExecutorService;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import javax.inject.Provider;
import logs.proto.wireless.performance.mobile.ExtensionMetric;
import logs.proto.wireless.performance.mobile.SystemHealthProto;

/* loaded from: classes.dex */
class TimerMetricService extends AbstractMetricService {
    private static final Set<String> reservedEventNames = new HashSet(Arrays.asList("Cold startup", "Cold startup interactive", "Cold startup interactive before onDraw", "Warm startup", "Warm startup interactive", "Warm startup interactive before onDraw", "Warm startup activity onStart"));
    private final Optional<PrimesPerEventConfigurationFlags> perEventConfigFlags;
    private final ProbabilitySampler probabilitySampler;
    final ConcurrentHashMap<String, TimerEvent> timerEvents;

    private static SystemHealthProto.TimerMetric getTimerMetric(TimerEvent event) {
        return SystemHealthProto.TimerMetric.newBuilder().setDurationMs(event.getDuration()).setEndStatus(event.getTimerStatus().toProto()).build();
    }

    private static SystemHealthProto.SystemHealthMetric getMetric(TimerEvent event, String accountableComponentName) {
        SystemHealthProto.SystemHealthMetric.Builder timerMetric = SystemHealthProto.SystemHealthMetric.newBuilder().setTimerMetric(getTimerMetric(event));
        if (accountableComponentName != null) {
            timerMetric.setAccountableComponent(SystemHealthProto.AccountableComponent.newBuilder().setCustomName(accountableComponentName));
        }
        return timerMetric.build();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static TimerMetricService createService(Provider<MetricTransmitter> transmitterProvider, Application application, Supplier<MetricStamper> metricStamperSupplier, Supplier<ListeningScheduledExecutorService> executorServiceSupplier, PrimesTimerConfigurations configs, Optional<ConcurrentHashMap<String, TimerEvent>> timerEvents) {
        return new TimerMetricService(transmitterProvider, application, metricStamperSupplier, executorServiceSupplier, ProbabilitySampler.getDefaultInstance(configs.getSamplingProbability()), configs.getSampleRatePerSecond(), configs.getPerEventConfigFlags(), timerEvents.or(new ConcurrentHashMap<>()));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public TimerMetricService(Provider<MetricTransmitter> transmitter, Application application, Supplier<MetricStamper> metricStamperSupplier, Supplier<ListeningScheduledExecutorService> executorServiceSupplier, ProbabilitySampler probabilitySampler, int maxSamplesPerSecond, Optional<PrimesPerEventConfigurationFlags> perEventConfigFlags, ConcurrentHashMap<String, TimerEvent> timerEvents) {
        super(transmitter, application, metricStamperSupplier, executorServiceSupplier, MetricRecorder.RunIn.SAME_THREAD, maxSamplesPerSecond);
        this.probabilitySampler = probabilitySampler;
        this.timerEvents = timerEvents;
        this.perEventConfigFlags = perEventConfigFlags;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void recordStartupTimer(TimerEvent event, String customEventName, boolean isEventNameConstant, String accountableComponentName) {
        if (this.probabilitySampler.isSampleAllowed() && shouldRecord()) {
            recordSystemHealthMetricInBackground(customEventName, isEventNameConstant, getMetric(event, accountableComponentName), null);
        }
    }

    private void recordSystemHealthMetricInBackground(final String eventName, final boolean isEventNameConstant, final SystemHealthProto.SystemHealthMetric metric, final ExtensionMetric.MetricExtension extension) {
        PrimesExecutors.handleFuture(getListeningScheduledExecutorService().submit(new Runnable() { // from class: com.google.android.libraries.performance.primes.TimerMetricService.1
            @Override // java.lang.Runnable
            public void run() {
                if (TimerMetricService.this.perEventConfigFlags.isPresent()) {
                    if (((PrimesPerEventConfigurationFlags) TimerMetricService.this.perEventConfigFlags.get()).isFlagEnabled(eventName)) {
                        TimerMetricService.this.recordSystemHealthMetric(eventName, isEventNameConstant, metric, extension);
                        return;
                    }
                    return;
                }
                TimerMetricService.this.recordSystemHealthMetric(eventName, isEventNameConstant, metric, extension);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.libraries.performance.primes.AbstractMetricService
    public void shutdownService() {
        this.timerEvents.clear();
    }
}
