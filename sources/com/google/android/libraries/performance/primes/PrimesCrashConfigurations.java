package com.google.android.libraries.performance.primes;

import com.google.android.libraries.performance.primes.transmitter.StackTraceTransmitter;

/* loaded from: classes.dex */
public class PrimesCrashConfigurations {
    private final boolean deferredInitLogging;
    private final boolean enabled;
    private final CrashMetricExtensionProvider metricExtensionProvider;
    private final boolean sendStackTraces;
    private final StackTraceTransmitter stackTraceTransmitter;
    private final float startupSamplePercentage;

    @Deprecated
    public PrimesCrashConfigurations() {
        this(false);
    }

    @Deprecated
    public PrimesCrashConfigurations(boolean enabled, CrashMetricExtensionProvider metricExtensionProvider) {
        this(enabled, 100.0f, metricExtensionProvider, StackTraceTransmitter.NOOP_TRANSMITTER, false, false);
    }

    @Deprecated
    public PrimesCrashConfigurations(boolean enabled) {
        this(enabled, null);
    }

    private PrimesCrashConfigurations(boolean enabled, float startupSamplePercentage, CrashMetricExtensionProvider metricExtensionProvider, StackTraceTransmitter stackTraceTransmitter, boolean sendStackTraces, boolean deferredInitLogging) {
        this.enabled = enabled;
        this.startupSamplePercentage = startupSamplePercentage;
        this.sendStackTraces = sendStackTraces;
        if (!sendStackTraces) {
            this.stackTraceTransmitter = StackTraceTransmitter.NOOP_TRANSMITTER;
        } else {
            this.stackTraceTransmitter = stackTraceTransmitter;
        }
        this.metricExtensionProvider = metricExtensionProvider;
        this.deferredInitLogging = deferredInitLogging;
    }

    public boolean isEnabled() {
        return this.enabled;
    }

    public float getStartupSamplePercentage() {
        return this.startupSamplePercentage;
    }

    public StackTraceTransmitter getStackTraceTransmitter() {
        return this.stackTraceTransmitter;
    }

    public boolean isSendStackTraces() {
        return this.sendStackTraces;
    }

    public boolean isDeferredInitLogging() {
        return this.deferredInitLogging;
    }

    public CrashMetricExtensionProvider getMetricExtensionProvider() {
        return this.metricExtensionProvider;
    }

    public static Builder newBuilder() {
        return new Builder();
    }

    /* loaded from: classes.dex */
    public static final class Builder {
        private boolean deferredInitLogging;
        private boolean enabled;
        private CrashMetricExtensionProvider metricExtensionProvider;
        private boolean sendStackTraces;
        private float startupSamplePercentage = 100.0f;
        private StackTraceTransmitter stackTraceTransmitter = StackTraceTransmitter.NOOP_TRANSMITTER;

        public Builder setEnabled(boolean enabled) {
            this.enabled = enabled;
            return this;
        }

        public PrimesCrashConfigurations build() {
            return new PrimesCrashConfigurations(this.enabled, this.startupSamplePercentage, this.metricExtensionProvider, this.stackTraceTransmitter, this.sendStackTraces, this.deferredInitLogging);
        }
    }
}
