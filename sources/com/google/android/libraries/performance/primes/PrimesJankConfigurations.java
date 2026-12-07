package com.google.android.libraries.performance.primes;

import logs.proto.wireless.performance.mobile.ExtensionMetric;

/* loaded from: classes.dex */
public class PrimesJankConfigurations {
    private static final JankMetricExtensionProvider DEFAULT_METRIC_EXTENSION_PROVIDER = new JankMetricExtensionProvider() { // from class: com.google.android.libraries.performance.primes.PrimesJankConfigurations.1
        @Override // com.google.android.libraries.performance.primes.JankMetricExtensionProvider
        public ExtensionMetric.MetricExtension getMetricExtension() {
            return null;
        }
    };
    private boolean enabled = false;
    private JankMetricExtensionProvider metricExtensionProvider = null;
    private boolean monitorActivities = false;
    private int sampleRatePerSecond = 0;
    private boolean useAnimator = false;

    public boolean isEnabled() {
        return this.enabled;
    }

    public boolean isMonitorActivities() {
        return this.monitorActivities;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean isUseAnimator() {
        return this.useAnimator;
    }

    public int getSampleRatePerSecond() {
        return this.sampleRatePerSecond;
    }

    public JankMetricExtensionProvider getMetricExtensionProvider() {
        return this.metricExtensionProvider;
    }
}
