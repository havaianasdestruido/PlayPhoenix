package com.google.android.wearable.datatransfer.internal;

import java.util.concurrent.TimeUnit;

/* loaded from: classes2.dex */
public final class RetryPolicy {
    public static final RetryPolicy DEFAULT = new RetryPolicy((int) TimeUnit.SECONDS.toMillis(5), (int) TimeUnit.HOURS.toMillis(6), 5);
    public final int retryBaseDelayMillis;
    public final int retryCountMax;
    public final RetryIntervalCalculator retryIntervalCalculator;
    public final int retryMaxDelayMillis;

    public RetryPolicy(int retryBaseDelayMillis, int retryMaxDelayMillis, int retryCountMax) {
        Preconditions.checkArgument(retryBaseDelayMillis >= 0, "retryBaseDelayMillis negative: %s", Integer.valueOf(retryBaseDelayMillis));
        Preconditions.checkArgument(retryMaxDelayMillis >= retryBaseDelayMillis, "retryMaxDelayMillis less than retryBaseDelayMillis: %s < %s", Integer.valueOf(retryMaxDelayMillis), Integer.valueOf(retryBaseDelayMillis));
        Preconditions.checkArgument(retryCountMax >= 0, "retryCountMax negative: %s", Integer.valueOf(retryCountMax));
        this.retryBaseDelayMillis = retryBaseDelayMillis;
        this.retryMaxDelayMillis = retryMaxDelayMillis;
        this.retryCountMax = retryCountMax;
        this.retryIntervalCalculator = new RetryIntervalCalculator(retryBaseDelayMillis, retryMaxDelayMillis);
    }

    public String toString() {
        int i = this.retryBaseDelayMillis;
        int i2 = this.retryMaxDelayMillis;
        int i3 = this.retryCountMax;
        StringBuilder sb = new StringBuilder(105);
        sb.append("RetryPolicy{retryBaseDelayMillis=");
        sb.append(i);
        sb.append(", retryMaxDelayMillis=");
        sb.append(i2);
        sb.append(", retryCountMax=");
        sb.append(i3);
        sb.append('}');
        return sb.toString();
    }
}
