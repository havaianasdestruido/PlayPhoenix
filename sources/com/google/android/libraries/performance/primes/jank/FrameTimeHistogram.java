package com.google.android.libraries.performance.primes.jank;

import com.google.android.libraries.stitch.util.Preconditions;
import java.util.ArrayList;
import java.util.Arrays;
import logs.proto.wireless.performance.mobile.SystemHealthProto;

/* loaded from: classes.dex */
final class FrameTimeHistogram implements FrameTimeMeasurement {
    private static final int[] BUCKETS_BOUNDS = {0, 4, 8, 10, 12, 14, 16, 18, 20, 25, 30, 40, 50, 60, 70, 80, 90, 100, 150, 200, 300, 400, 500, 600, 700, 800, 900, 1000};
    private final int[] buckets = new int[BUCKETS_BOUNDS.length];
    private int jankyFrameCount;
    private int maxRenderTimeMs;
    private int renderedFrameCount;
    private int totalFrameTimeMs;

    @Override // com.google.android.libraries.performance.primes.jank.FrameTimeMeasurement
    public void addFrame(int frameTimeMs, int maxAcceptedFrameTimeMs) {
        Preconditions.checkArgument(frameTimeMs >= 0);
        this.renderedFrameCount++;
        if (frameTimeMs > maxAcceptedFrameTimeMs) {
            this.jankyFrameCount++;
        }
        int[] iArr = this.buckets;
        int indexForFrameTime = indexForFrameTime(frameTimeMs);
        iArr[indexForFrameTime] = iArr[indexForFrameTime] + 1;
        this.maxRenderTimeMs = Math.max(this.maxRenderTimeMs, frameTimeMs);
        this.totalFrameTimeMs += frameTimeMs;
    }

    @Override // com.google.android.libraries.performance.primes.jank.FrameTimeMeasurement
    public boolean isMetricReadyToBeSent() {
        return this.renderedFrameCount != 0;
    }

    @Override // com.google.android.libraries.performance.primes.jank.FrameTimeMeasurement
    public SystemHealthProto.JankMetric getMetric() {
        if (!isMetricReadyToBeSent()) {
            return null;
        }
        return SystemHealthProto.JankMetric.newBuilder().setJankyFrameCount(this.jankyFrameCount).setRenderedFrameCount(this.renderedFrameCount).setDurationMs(this.totalFrameTimeMs).setMaxFrameRenderTimeMs(this.maxRenderTimeMs).addAllFrameTimeHistogram(Arrays.asList(createFrameTimeHistogram(this.buckets))).build();
    }

    static int indexForFrameTime(int frameTimeMs) {
        int binarySearch = Arrays.binarySearch(BUCKETS_BOUNDS, frameTimeMs);
        return binarySearch < 0 ? -(binarySearch + 2) : binarySearch;
    }

    private static SystemHealthProto.HistogramBucket[] createFrameTimeHistogram(int[] buckets) {
        ArrayList arrayList = new ArrayList();
        int i = 0;
        while (true) {
            int[] iArr = BUCKETS_BOUNDS;
            if (i < iArr.length) {
                if (buckets[i] > 0) {
                    int i2 = i + 1;
                    boolean z = i2 == iArr.length;
                    int i3 = buckets[i];
                    int[] iArr2 = BUCKETS_BOUNDS;
                    arrayList.add(makeBucket(i3, iArr2[i], z ? null : Integer.valueOf(iArr2[i2] - 1)));
                }
                i++;
            } else {
                return (SystemHealthProto.HistogramBucket[]) arrayList.toArray(new SystemHealthProto.HistogramBucket[0]);
            }
        }
    }

    private static SystemHealthProto.HistogramBucket makeBucket(int count, int minIdx, Integer maxIdx) {
        Preconditions.checkArgument(count > 0);
        SystemHealthProto.HistogramBucket.Builder count2 = SystemHealthProto.HistogramBucket.newBuilder().setMin(minIdx).setCount(count);
        if (maxIdx != null) {
            count2.setMax(maxIdx.intValue());
        }
        return count2.build();
    }
}
