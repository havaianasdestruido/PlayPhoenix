package com.google.android.libraries.performance.primes.transmitter;

import android.content.Context;
import com.google.common.util.concurrent.ListenableFuture;

/* loaded from: classes.dex */
public interface MetricSnapshotTransmitter {
    ListenableFuture<Void> transmit(Context context, MetricSnapshot metricSnapshot);
}
