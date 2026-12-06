package com.google.android.libraries.performance.primes;

import com.google.android.libraries.performance.primes.transmitter.MetricTransmitter;
import java.lang.Thread;
import logs.proto.wireless.performance.mobile.SystemHealthProto;

/* loaded from: classes.dex */
final class NoopPrimesApi implements PrimesApi {
    static final MetricTransmitter noopTransmitter = new MetricTransmitter() { // from class: com.google.android.libraries.performance.primes.NoopPrimesApi.1
        @Override // com.google.android.libraries.performance.primes.transmitter.MetricTransmitter
        public void send(SystemHealthProto.SystemHealthMetric message) {
        }
    };

    @Override // com.google.android.libraries.performance.primes.PrimesApi
    public void startMemoryMonitor() {
    }

    @Override // com.google.android.libraries.performance.primes.PrimesApi
    public Thread.UncaughtExceptionHandler wrapCrashReportingIntoUncaughtExceptionHandler(Thread.UncaughtExceptionHandler handler) {
        return handler;
    }

    @Override // com.google.android.libraries.performance.primes.PrimesApi
    public void shutdown() {
    }
}
