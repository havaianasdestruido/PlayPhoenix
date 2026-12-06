package com.google.android.libraries.performance.primes;

/* loaded from: classes.dex */
public final class PrimesFlags {
    private final boolean leakDetectionEnabled;
    private final boolean leakDetectionV2Enabled;
    private final boolean magicEyeLogEnabled;
    private final boolean memorySummaryDisabled;
    private final boolean persistCrashStatsEnabled;
    private final boolean startupTraceEnabled;
    private final boolean urlAutoSanitizationEnabled;

    public static Builder newBuilder() {
        return new Builder();
    }

    PrimesFlags(boolean leakDetectionEnabled, boolean leakDetectionV2Enabled, boolean memorySummaryDisabled, boolean magicEyeLogEnabled, boolean persistCrashStatsEnabled, boolean startupTraceEnabled, boolean urlAutoSanitizationEnabled) {
        this.leakDetectionEnabled = leakDetectionEnabled;
        this.leakDetectionV2Enabled = leakDetectionV2Enabled;
        this.memorySummaryDisabled = memorySummaryDisabled;
        this.magicEyeLogEnabled = magicEyeLogEnabled;
        this.persistCrashStatsEnabled = persistCrashStatsEnabled;
        this.startupTraceEnabled = startupTraceEnabled;
        this.urlAutoSanitizationEnabled = urlAutoSanitizationEnabled;
    }

    public boolean isLeakDetectionEnabled() {
        return this.leakDetectionEnabled;
    }

    public boolean isLeakDetectionV2Enabled() {
        return this.leakDetectionV2Enabled;
    }

    public boolean isMemorySummaryDisabled() {
        return this.memorySummaryDisabled;
    }

    public boolean isMagicEyeLogEnabled() {
        return this.magicEyeLogEnabled;
    }

    public boolean isPersistCrashStatsEnabled() {
        return this.persistCrashStatsEnabled;
    }

    public boolean isStartupTraceEnabled() {
        return this.startupTraceEnabled;
    }

    public boolean isUrlAutoSanitizationEnabled() {
        return this.urlAutoSanitizationEnabled;
    }

    /* loaded from: classes.dex */
    public static class Builder {
        private boolean leakDetectionEnable;
        private boolean leakDetectionV2Enable;
        private boolean magicEyeLogEnable;
        private boolean memorySummaryDisable;
        private boolean persistCrashStatsEnable;
        private boolean startupTraceEnable = true;
        private boolean urlAutoSanitizationEnable;

        public Builder enableLeakDetection(boolean enable) {
            this.leakDetectionEnable = enable;
            return this;
        }

        public Builder enableLeakDetectionV2(boolean enable) {
            this.leakDetectionV2Enable = enable;
            return this;
        }

        public Builder disableMemorySummary(boolean disable) {
            this.memorySummaryDisable = disable;
            return this;
        }

        public Builder enableMagicEyeLog(boolean enable) {
            this.magicEyeLogEnable = enable;
            return this;
        }

        public Builder enablePersistCrashStats(boolean enable) {
            this.persistCrashStatsEnable = enable;
            return this;
        }

        public Builder enableStartupTrace(boolean enable) {
            this.startupTraceEnable = enable;
            return this;
        }

        public Builder enableUrlAutoSanitization(boolean enable) {
            this.urlAutoSanitizationEnable = enable;
            return this;
        }

        public PrimesFlags build() {
            return new PrimesFlags(this.leakDetectionEnable, this.leakDetectionV2Enable, this.memorySummaryDisable, this.magicEyeLogEnable, this.persistCrashStatsEnable, this.startupTraceEnable, this.urlAutoSanitizationEnable);
        }
    }
}
