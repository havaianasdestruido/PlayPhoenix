package com.google.android.libraries.performance.primes;

import com.google.common.base.Optional;

/* loaded from: classes.dex */
public final class PrimesPackageConfigurations {
    private final Optional<PrimesDirStatsConfigurations> dirStatsConfigs;
    private final boolean enabled;
    private final boolean manualCapture;

    private PrimesPackageConfigurations(boolean enabled, boolean manualCapture, Optional<PrimesDirStatsConfigurations> dirStatsConfigs) {
        this.enabled = enabled;
        this.manualCapture = manualCapture;
        this.dirStatsConfigs = dirStatsConfigs;
    }

    public boolean isEnabled() {
        return this.enabled;
    }

    public boolean isManualCapture() {
        return this.manualCapture;
    }

    public Optional<PrimesDirStatsConfigurations> getDirStatsConfigurations() {
        return this.dirStatsConfigs;
    }

    public static Builder newBuilder() {
        return new Builder();
    }

    /* loaded from: classes.dex */
    public static final class Builder {
        private volatile Optional<PrimesDirStatsConfigurations> dirStatsConfigs;
        private volatile boolean enabled;
        private volatile boolean manualCapture;

        private Builder() {
            this.dirStatsConfigs = Optional.absent();
        }

        public Builder setEnabled(boolean enabled) {
            this.enabled = enabled;
            return this;
        }

        public PrimesPackageConfigurations build() {
            return new PrimesPackageConfigurations(this.enabled, this.manualCapture, this.dirStatsConfigs);
        }
    }
}
