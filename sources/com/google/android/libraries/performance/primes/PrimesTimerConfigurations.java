package com.google.android.libraries.performance.primes;

import com.google.common.base.Optional;

/* loaded from: classes.dex */
public class PrimesTimerConfigurations {
    private final boolean enabled;
    private final Optional<PrimesPerEventConfigurationFlags> perEventConfigFlags;
    private final int sampleRatePerSecond;
    private final float samplingProbability;

    @Deprecated
    public PrimesTimerConfigurations() {
        this(false);
    }

    @Deprecated
    public PrimesTimerConfigurations(boolean enabled) {
        this(enabled, 10);
    }

    @Deprecated
    public PrimesTimerConfigurations(boolean enabled, int sampleRatePerSecond) {
        this(enabled, sampleRatePerSecond, null);
    }

    @Deprecated
    public PrimesTimerConfigurations(boolean enabled, int sampleRatePerSecond, PrimesPerEventConfigurationFlags perEventConfigFlags) {
        this(enabled, 1.0f, sampleRatePerSecond, Optional.fromNullable(perEventConfigFlags));
    }

    private PrimesTimerConfigurations(boolean enabled, float samplingProbability, int sampleRatePerSecond, Optional<PrimesPerEventConfigurationFlags> perEventConfigFlags) {
        this.enabled = enabled;
        this.samplingProbability = samplingProbability;
        this.sampleRatePerSecond = sampleRatePerSecond;
        this.perEventConfigFlags = perEventConfigFlags;
    }

    public boolean isEnabled() {
        return this.enabled;
    }

    public float getSamplingProbability() {
        return this.samplingProbability;
    }

    public int getSampleRatePerSecond() {
        return this.sampleRatePerSecond;
    }

    public Optional<PrimesPerEventConfigurationFlags> getPerEventConfigFlags() {
        return this.perEventConfigFlags;
    }
}
