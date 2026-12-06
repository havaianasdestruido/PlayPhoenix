package com.google.android.libraries.performance.primes;

import logs.proto.wireless.performance.mobile.BatteryMetric;
import logs.proto.wireless.performance.mobile.ExtensionMetric;

/* loaded from: classes.dex */
public final class PrimesBatteryConfigurations {
    private static final BatteryMetricExtensionProvider DEFAULT_METRIC_EXTENSION_PROVIDER = PrimesBatteryConfigurations$$Lambda$0.$instance;
    private final boolean enabled;
    private final BatteryMetricExtensionProvider metricExtensionProvider;

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ ExtensionMetric.MetricExtension lambda$static$0$PrimesBatteryConfigurations(String str, BatteryMetric.BatteryStatsDiff.SampleInfo sampleInfo) {
        return null;
    }

    @Deprecated
    public PrimesBatteryConfigurations(boolean enabled, BatteryMetricExtensionProvider metricExtensionProvider) {
        this.enabled = enabled;
        this.metricExtensionProvider = metricExtensionProvider;
    }

    public boolean isEnabled() {
        return this.enabled;
    }

    public BatteryMetricExtensionProvider getMetricExtensionProvider() {
        return this.metricExtensionProvider;
    }

    public static Builder newBuilder() {
        return new Builder();
    }

    /* loaded from: classes.dex */
    public static final class Builder {
        private boolean enabled;
        private BatteryMetricExtensionProvider metricExtensionProvider;

        private Builder() {
        }

        public PrimesBatteryConfigurations build() {
            if (this.metricExtensionProvider == null) {
                this.metricExtensionProvider = PrimesBatteryConfigurations.DEFAULT_METRIC_EXTENSION_PROVIDER;
            }
            return new PrimesBatteryConfigurations(this.enabled, this.metricExtensionProvider);
        }
    }
}
