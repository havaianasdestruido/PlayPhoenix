package com.google.android.libraries.performance.primes.sampling;

import android.os.SystemClock;

/* loaded from: classes.dex */
public final class PrimesSampling {
    private final int maxSamplesRate;
    private final Object mutex = new Object();
    private int samplesCount = 0;
    private long firstSampleInLastSecond = 0;

    public PrimesSampling(int samplesRate) {
        this.maxSamplesRate = samplesRate;
    }

    public boolean isSampleRateExceeded() {
        synchronized (this.mutex) {
            if (SystemClock.elapsedRealtime() - this.firstSampleInLastSecond > 1000) {
                return false;
            }
            return this.samplesCount >= this.maxSamplesRate;
        }
    }

    public void incrementSampleCount() {
        synchronized (this.mutex) {
            this.samplesCount++;
            long elapsedRealtime = SystemClock.elapsedRealtime();
            if (elapsedRealtime - this.firstSampleInLastSecond > 1000) {
                this.samplesCount = 0;
                this.firstSampleInLastSecond = elapsedRealtime;
            }
        }
    }
}
