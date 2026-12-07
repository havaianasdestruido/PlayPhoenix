package com.google.android.libraries.performance.primes;

/* loaded from: classes.dex */
public final class PrimesProfilingConfigurations {
    private boolean enabled = false;
    private int maxBufferSizeBytes = 0;
    private int sampleDurationMs = 0;
    private int sampleDurationSkewMs = 0;
    private int sampleFrequencyMicro = 0;
    private double samplesPerEpoch = 0d;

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
