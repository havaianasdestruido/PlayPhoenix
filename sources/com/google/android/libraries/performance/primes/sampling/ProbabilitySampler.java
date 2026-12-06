package com.google.android.libraries.performance.primes.sampling;

import android.os.SystemClock;
import com.google.android.libraries.stitch.util.Preconditions;
import java.util.Random;

/* loaded from: classes.dex */
public final class ProbabilitySampler {
    private final Random random;
    private final float samplingRate;

    private ProbabilitySampler(float samplingRate, Random random) {
        Preconditions.checkArgument(samplingRate >= 0.0f && samplingRate <= 1.0f, "Sampling rate should be a floating number >= 0 and <= 1.");
        this.samplingRate = samplingRate;
        this.random = random;
    }

    public static ProbabilitySampler getDefaultInstance(float samplingRate) {
        return new ProbabilitySampler(samplingRate, new Random(SystemClock.elapsedRealtime()));
    }

    public boolean isSampleAllowed() {
        return this.random.nextFloat() < this.samplingRate;
    }
}
