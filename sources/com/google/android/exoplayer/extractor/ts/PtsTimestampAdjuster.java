package com.google.android.exoplayer.extractor.ts;

/* loaded from: classes.dex */
public final class PtsTimestampAdjuster {
    private final long firstSampleTimestampUs;
    private volatile long lastPts = Long.MIN_VALUE;
    private long timestampOffsetUs;

    public PtsTimestampAdjuster(long firstSampleTimestampUs) {
        this.firstSampleTimestampUs = firstSampleTimestampUs;
    }

    public void reset() {
        this.lastPts = Long.MIN_VALUE;
    }

    public long adjustTimestamp(long pts) {
        if (this.lastPts != Long.MIN_VALUE) {
            long j = (this.lastPts + 4294967296L) / 8589934592L;
            long j2 = ((j - 1) * 8589934592L) + pts;
            pts += j * 8589934592L;
            if (Math.abs(j2 - this.lastPts) < Math.abs(pts - this.lastPts)) {
                pts = j2;
            }
        }
        long ptsToUs = ptsToUs(pts);
        if (this.firstSampleTimestampUs != Long.MAX_VALUE && this.lastPts == Long.MIN_VALUE) {
            this.timestampOffsetUs = this.firstSampleTimestampUs - ptsToUs;
        }
        this.lastPts = pts;
        return ptsToUs + this.timestampOffsetUs;
    }

    public static long ptsToUs(long pts) {
        return (pts * 1000000) / 90000;
    }
}
