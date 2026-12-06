package com.google.android.libraries.performance.primes.transmitter;

import logs.proto.wireless.performance.mobile.SystemHealthProto;

/* loaded from: classes.dex */
final /* synthetic */ class MetricTransmitter$$Lambda$0 implements MetricTransmitter {
    static final MetricTransmitter $instance = new MetricTransmitter$$Lambda$0();

    private MetricTransmitter$$Lambda$0() {
    }

    @Override // com.google.android.libraries.performance.primes.transmitter.MetricTransmitter
    public void send(SystemHealthProto.SystemHealthMetric systemHealthMetric) {
        MetricTransmitter$$CC.lambda$static$0$MetricTransmitter$$CC(systemHealthMetric);
    }
}
