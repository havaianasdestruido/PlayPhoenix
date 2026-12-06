package com.google.android.libraries.performance.primes;

/* loaded from: classes.dex */
public final class PrimesStrictModeConfigurations {
    static final PrimesStrictModeConfigurations DEFAULT = new PrimesStrictModeConfigurations(false);
    private final boolean enabled;

    public PrimesStrictModeConfigurations(boolean enabled) {
        this.enabled = enabled;
    }

    public boolean isEnabled() {
        return this.enabled;
    }
}
