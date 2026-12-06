package com.google.android.libraries.performance.primes;

/* loaded from: classes.dex */
public final class PrimesTikTokTraceConfigurations {
    private final DynamicSampler dynamicSampler;
    private final boolean isEnabled;
    private final boolean recordTimerDuration;
    private final int sampleRatePerSecond;

    /* loaded from: classes.dex */
    public interface DynamicSampler {
    }

    /* loaded from: classes.dex */
    public static final class UniformSampler implements DynamicSampler {
        final float probability;

        public UniformSampler(float probability) {
            this.probability = probability;
        }
    }

    public boolean isEnabled() {
        return this.isEnabled;
    }

    public int getSampleRatePerSecond() {
        return this.sampleRatePerSecond;
    }

    private PrimesTikTokTraceConfigurations(boolean isEnabled, int sampleRatePerSecond, boolean recordTimerDuration, DynamicSampler dynamicSampler) {
        this.isEnabled = isEnabled;
        this.sampleRatePerSecond = sampleRatePerSecond;
        this.recordTimerDuration = recordTimerDuration;
        this.dynamicSampler = dynamicSampler;
    }

    public static Builder newBuilder() {
        return new Builder().setSampleRatePerSecond(10);
    }

    /* loaded from: classes.dex */
    public static final class Builder {
        private DynamicSampler dynamicSampler;
        private boolean isEnabled;
        private boolean recordTimerDuration;
        private int sampleRatePerSecond;

        private Builder() {
            this.recordTimerDuration = true;
            this.dynamicSampler = new UniformSampler(1.0f);
        }

        public Builder setSampleRatePerSecond(int sampleRatePerSecond) {
            this.sampleRatePerSecond = sampleRatePerSecond;
            return this;
        }

        public PrimesTikTokTraceConfigurations build() {
            return new PrimesTikTokTraceConfigurations(this.isEnabled, this.sampleRatePerSecond, this.recordTimerDuration, this.dynamicSampler);
        }
    }
}
