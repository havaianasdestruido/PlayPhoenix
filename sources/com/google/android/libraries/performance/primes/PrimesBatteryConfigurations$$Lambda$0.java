package com.google.android.libraries.performance.primes;

import logs.proto.wireless.performance.mobile.BatteryMetric;
import logs.proto.wireless.performance.mobile.ExtensionMetric;

/* loaded from: classes.dex */
final /* synthetic */ class PrimesBatteryConfigurations$$Lambda$0 implements BatteryMetricExtensionProvider {
    static final BatteryMetricExtensionProvider $instance = new PrimesBatteryConfigurations$$Lambda$0();

    private PrimesBatteryConfigurations$$Lambda$0() {
    }

    @Override // com.google.android.libraries.performance.primes.BatteryMetricExtensionProvider
    public ExtensionMetric.MetricExtension getMetricExtension(String str, BatteryMetric.BatteryStatsDiff.SampleInfo sampleInfo) {
        return PrimesBatteryConfigurations.lambda$static$0$PrimesBatteryConfigurations(str, sampleInfo);
    }
}
