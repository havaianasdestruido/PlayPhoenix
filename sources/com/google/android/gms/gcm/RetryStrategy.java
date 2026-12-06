package com.google.android.gms.gcm;

/* loaded from: classes.dex */
public class RetryStrategy {
    public static final RetryStrategy PRESET_EXPONENTIAL = new RetryStrategy(0, 30, 3600);
    public static final RetryStrategy PRESET_LINEAR = new RetryStrategy(1, 30, 3600);
    private final int zzbxJ;
    private final int zzbxK;
    private final int zzbxL;

    private RetryStrategy(int i, int i2, int i3) {
        this.zzbxJ = i;
        this.zzbxK = i2;
        this.zzbxL = i3;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof RetryStrategy) {
            RetryStrategy retryStrategy = (RetryStrategy) obj;
            return retryStrategy.zzbxJ == this.zzbxJ && retryStrategy.zzbxK == this.zzbxK && retryStrategy.zzbxL == this.zzbxL;
        }
        return false;
    }

    public int hashCode() {
        return (((((this.zzbxJ + 1) ^ 1000003) * 1000003) ^ this.zzbxK) * 1000003) ^ this.zzbxL;
    }

    public String toString() {
        int i = this.zzbxJ;
        int i2 = this.zzbxK;
        int i3 = this.zzbxL;
        StringBuilder sb = new StringBuilder(74);
        sb.append("policy=");
        sb.append(i);
        sb.append(" initial_backoff=");
        sb.append(i2);
        sb.append(" maximum_backoff=");
        sb.append(i3);
        return sb.toString();
    }
}
