package com.google.android.libraries.performance.primes.tracing;

import android.text.TextUtils;
import com.google.android.libraries.performance.primes.PrimesLog;
import com.google.android.libraries.performance.primes.PrimesToken;
import com.google.android.libraries.stitch.util.Preconditions;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes.dex */
public final class Tracer {
    private static int minSpanDurationMs = 5;
    private static int maxBufferSize = 0;
    private static final AtomicReference<TraceData> traceData = new AtomicReference<>(null);

    public static boolean start(PrimesToken token, String rootSpanName, int minSpanDurationMs2, int maxBufferSize2) {
        Preconditions.checkNotNull(token);
        Preconditions.checkNotNull(rootSpanName);
        if (traceData.get() != null) {
            PrimesLog.d("Tracer", "Ignore Tracer.start(), current active trace...", new Object[0]);
            return false;
        } else if (!traceData.compareAndSet(null, new TraceData(rootSpanName))) {
            PrimesLog.d("Tracer", "Ignore Tracer.start(), current active trace...", new Object[0]);
            return false;
        } else {
            minSpanDurationMs = minSpanDurationMs2;
            maxBufferSize = maxBufferSize2;
            PrimesLog.d("Tracer", "Start tracing with buffer: %d", Integer.valueOf(maxBufferSize2));
            return true;
        }
    }

    public static TraceData stop(PrimesToken token, String spanName) {
        Preconditions.checkNotNull(token);
        Preconditions.checkState(!TextUtils.isEmpty(spanName));
        TraceData andSet = traceData.getAndSet(null);
        if (andSet != null) {
            andSet.updateRootSpanName(spanName);
        }
        PrimesLog.d("Tracer", "Stop trace: %s", spanName);
        return andSet;
    }

    public static void cancel(PrimesToken token) {
        Preconditions.checkNotNull(token);
        TraceData andSet = traceData.getAndSet(null);
        if (andSet != null) {
            PrimesLog.d("Tracer", "Cancel trace: %s", andSet.getRootSpan().spanName);
        }
    }

    private static void clearTrace() {
        traceData.set(null);
    }

    public static void shutdown(PrimesToken token) {
        Preconditions.checkNotNull(token);
        clearTrace();
    }
}
