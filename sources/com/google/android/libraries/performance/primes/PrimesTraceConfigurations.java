package com.google.android.libraries.performance.primes;

import com.google.android.libraries.stitch.util.Preconditions;

/* loaded from: classes.dex */
public final class PrimesTraceConfigurations {
    private final boolean isEnabled;
    private final int maxTracingBufferSize;
    private final int minSpanDurationMs;
    private final float samplingPropability;

    private PrimesTraceConfigurations(boolean isEnabled, float samplingPropability, int minSpanDurationMs, int maxTracingBufferSize) {
        this.isEnabled = isEnabled;
        this.samplingPropability = samplingPropability;
        this.minSpanDurationMs = minSpanDurationMs;
        this.maxTracingBufferSize = maxTracingBufferSize;
    }

    public boolean isEnabled() {
        return this.isEnabled;
    }

    public float getSamplingPropability() {
        return this.samplingPropability;
    }

    public int getMinSpanDurationMs() {
        return this.minSpanDurationMs;
    }

    public int getMaxTracingBufferSize() {
        return this.maxTracingBufferSize;
    }

    public static Builder newBuilder() {
        return new Builder().setSamplingPropability(0.5f).setSpanDurationThresholdMs(5).setMaxTracingBufferSize(1000);
    }

    /* loaded from: classes.dex */
    public static final class Builder {
        private boolean isEnabled;
        private int maxTracingBufferSize;
        private int minSpanDurationMs;
        private float samplingPropability;

        private Builder() {
        }

        public Builder setSamplingPropability(float samplingPropability) {
            Preconditions.checkState(samplingPropability >= 0.0f && samplingPropability <= 1.0f, "Probability shall be between 0 and 1.");
            this.samplingPropability = samplingPropability;
            return this;
        }

        public Builder setSpanDurationThresholdMs(int durationThresholdMs) {
            this.minSpanDurationMs = durationThresholdMs;
            return this;
        }

        public Builder setMaxTracingBufferSize(int maxTracingBufferSize) {
            this.maxTracingBufferSize = maxTracingBufferSize;
            return this;
        }

        public PrimesTraceConfigurations build() {
            return new PrimesTraceConfigurations(this.isEnabled, this.samplingPropability, this.minSpanDurationMs, this.maxTracingBufferSize);
        }
    }
}
