package com.google.android.wearable.datatransfer.internal;

import java.security.SecureRandom;
import java.util.Random;

/* loaded from: classes2.dex */
final class RetryIntervalCalculator {
    private final int mInitialDelayMillis;
    private final int mMaxDelayMillis;
    private final Random mRandom;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RetryIntervalCalculator(int initialDelayMillis, int maxDelayMillis) {
        this(initialDelayMillis, maxDelayMillis, new SecureRandom());
    }

    RetryIntervalCalculator(int initialDelayMillis, int maxDelayMillis, Random random) {
        this.mInitialDelayMillis = initialDelayMillis;
        this.mMaxDelayMillis = maxDelayMillis;
        this.mRandom = (Random) Preconditions.checkNotNull(random, "random");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int getNextRetryDelay(int retryCount) {
        double d = this.mInitialDelayMillis;
        double pow = Math.pow(2.0d, retryCount);
        Double.isNaN(d);
        int clamp = (int) clamp(1.0d, d * pow, this.mMaxDelayMillis);
        return (clamp - (clamp / 2)) + this.mRandom.nextInt(clamp | 1);
    }

    private static double clamp(double min, double value, double max) {
        return Math.max(min, Math.min(value, max));
    }
}
