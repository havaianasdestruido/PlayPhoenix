package com.google.android.libraries.performance.primes.leak;

import java.util.Objects;

/* loaded from: classes.dex */
public final class LeakInfo {
    private final String path;
    private final int retainedHeapSizeBytes;

    public static LeakInfo newInstance(String path, int retainedHeapSize) {
        return new LeakInfo(path, retainedHeapSize);
    }

    private LeakInfo(String path, int retainedHeapSizeBytes) {
        this.path = path;
        this.retainedHeapSizeBytes = retainedHeapSizeBytes;
    }

    public String getPath() {
        return this.path;
    }

    public int getRetainedHeapSizeBytes() {
        return this.retainedHeapSizeBytes;
    }

    public boolean equals(Object object) {
        if (object instanceof LeakInfo) {
            LeakInfo leakInfo = (LeakInfo) object;
            return this.path.equals(leakInfo.path) && this.retainedHeapSizeBytes == leakInfo.retainedHeapSizeBytes;
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(this.path, Integer.valueOf(this.retainedHeapSizeBytes));
    }

    public String toString() {
        return String.format("{path: %s, retainedHeapSizeBytes: %d}", this.path, Integer.valueOf(this.retainedHeapSizeBytes));
    }
}
