package com.google.android.libraries.performance.primes;

/* loaded from: classes.dex */
public final class PrimesMemoryLeakConfigurations {
    private final boolean enabled;
    private final boolean heapDumpEnabled;
    private final boolean quantifyLeakSizeEnabled;

    public PrimesMemoryLeakConfigurations(boolean leakCountEnabled) {
        this(leakCountEnabled, false);
    }

    public PrimesMemoryLeakConfigurations(boolean leakCountEnabled, boolean heapDumpEnabled) {
        this(leakCountEnabled, heapDumpEnabled, false);
    }

    private PrimesMemoryLeakConfigurations(boolean leakCountEnabled, boolean heapDumpEnabled, boolean quantifyLeakSizeEnabled) {
        this.enabled = leakCountEnabled || heapDumpEnabled;
        this.heapDumpEnabled = heapDumpEnabled;
        this.quantifyLeakSizeEnabled = quantifyLeakSizeEnabled;
    }

    public boolean isEnabled() {
        return this.enabled;
    }

    public boolean isHeapDumpEnabled() {
        return this.heapDumpEnabled;
    }

    public boolean isQuantifyLeakSizeEnabled() {
        return this.quantifyLeakSizeEnabled;
    }
}
