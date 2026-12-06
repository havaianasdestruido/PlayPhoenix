package com.google.android.libraries.performance.primes.jank;

import logs.proto.wireless.performance.mobile.SystemHealthProto;

/* loaded from: classes.dex */
public interface FrameTimeMeasurement {
    void addFrame(int frameTimeMs, int maxAcceptedFrameTimeMs);

    SystemHealthProto.JankMetric getMetric();

    boolean isMetricReadyToBeSent();
}
