package com.google.android.libraries.performance.primes;

/* loaded from: classes.dex */
public final class PrimesProfilingConfigurations {
    private boolean enabled;
    private int maxBufferSizeBytes;
    private int sampleDurationMs;
    private int sampleDurationSkewMs;
    private int sampleFrequencyMicro;
    private double samplesPerEpoch;

    public boolean isEnabled() {
        return this.enabled;
    }

    public int getMaxBufferSizeBytes() {
        return this.maxBufferSizeBytes;
    }

    public int getSampleDurationMs() {
        return this.sampleDurationMs;
    }

    public int getSampleDurationSkewMs() {
        return this.sampleDurationSkewMs;
    }

    public int getSampleFrequencyMicro() {
        return this.sampleFrequencyMicro;
    }

    public double getSamplesPerEpoch() {
        return this.samplesPerEpoch;
    }
}
