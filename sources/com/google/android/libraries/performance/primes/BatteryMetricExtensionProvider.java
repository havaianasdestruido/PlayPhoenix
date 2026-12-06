package com.google.android.libraries.performance.primes;

import logs.proto.wireless.performance.mobile.BatteryMetric;
import logs.proto.wireless.performance.mobile.ExtensionMetric;

/* loaded from: classes.dex */
public interface BatteryMetricExtensionProvider {
    ExtensionMetric.MetricExtension getMetricExtension(String customEventName, BatteryMetric.BatteryStatsDiff.SampleInfo sampleInfo);
}
