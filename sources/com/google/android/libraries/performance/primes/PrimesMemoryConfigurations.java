package com.google.android.libraries.performance.primes;

import com.google.common.base.Optional;

/* loaded from: classes.dex */
public class PrimesMemoryConfigurations {
    private final boolean captureRssHwm;
    private final boolean enabled;
    private final boolean forceGcBeforeRecordMemory;
    private final Optional<MemoryMetricExtensionProvider> metricExtensionProvider;
    private final boolean recordMetricPerProcess;
    private final int sampleRatePerSecond;

    @Deprecated
    public PrimesMemoryConfigurations() {
        this(false);
    }

    @Deprecated
    public PrimesMemoryConfigurations(boolean enabled) {
        this(enabled, 3);
    }

    @Deprecated
    public PrimesMemoryConfigurations(boolean enabled, int sampleRatePerSecond) {
        this(enabled, sampleRatePerSecond, false);
    }

    @Deprecated
    public PrimesMemoryConfigurations(boolean enabled, int sampleRatePerSecond, boolean recordMetricPerProcess) {
        this(enabled, sampleRatePerSecond, recordMetricPerProcess, Optional.absent(), false, false);
    }

    PrimesMemoryConfigurations(boolean enabled, int sampleRatePerSecond, boolean recordMetricPerProcess, Optional<MemoryMetricExtensionProvider> metricExtensionProvider, boolean forceGcBeforeRecordMemory, boolean captureRssHwm) {
        this.enabled = enabled;
        this.sampleRatePerSecond = sampleRatePerSecond;
        this.recordMetricPerProcess = recordMetricPerProcess;
        this.metricExtensionProvider = metricExtensionProvider;
        this.forceGcBeforeRecordMemory = forceGcBeforeRecordMemory;
        this.captureRssHwm = captureRssHwm;
    }

    public boolean isEnabled() {
        return this.enabled;
    }

    public int getSampleRatePerSecond() {
        return this.sampleRatePerSecond;
    }

    public boolean recordMetricPerProcess() {
        return this.recordMetricPerProcess;
    }

    public Optional<MemoryMetricExtensionProvider> getMetricExtensionProvider() {
        return this.metricExtensionProvider;
    }

    public boolean getForceGcBeforeRecordMemory() {
        return this.forceGcBeforeRecordMemory;
    }

    public boolean getCaptureRssHwm() {
        return this.captureRssHwm;
    }

    public static Builder newBuilder() {
        return new Builder();
    }

    /* loaded from: classes.dex */
    public static final class Builder {
        private boolean captureRssHwm;
        private boolean enabled;
        private boolean forceGcBeforeRecordMemory;
        private Optional<MemoryMetricExtensionProvider> metricExtensionProvider;
        private boolean recordMetricPerProcess;
        private int sampleRatePerSecond;

        private Builder() {
            this.sampleRatePerSecond = 3;
            this.metricExtensionProvider = Optional.absent();
        }

        public Builder setEnabled(boolean enabled) {
            this.enabled = enabled;
            return this;
        }

        public Builder setSampleRatePerSecond(int sampleRatePerSecond) {
            this.sampleRatePerSecond = sampleRatePerSecond;
            return this;
        }

        public PrimesMemoryConfigurations build() {
            return new PrimesMemoryConfigurations(this.enabled, this.sampleRatePerSecond, this.recordMetricPerProcess, this.metricExtensionProvider, this.forceGcBeforeRecordMemory, this.captureRssHwm);
        }
    }
}
