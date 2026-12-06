package com.google.android.libraries.performance.primes.battery;

import android.os.health.HealthStats;
import com.google.android.libraries.performance.primes.BatteryMetricExtensionProvider;
import com.google.android.libraries.performance.primes.MetricStamper;
import com.google.android.libraries.performance.primes.PrimesLog;
import com.google.android.libraries.performance.primes.battery.StatsStorage;
import com.google.android.libraries.stitch.util.Preconditions;
import com.google.common.base.Supplier;
import java.util.Objects;
import logs.proto.wireless.performance.mobile.BatteryMetric;
import logs.proto.wireless.performance.mobile.ExtensionMetric;
import logs.proto.wireless.performance.mobile.SystemHealthProto;

/* loaded from: classes.dex */
public final class BatteryCapture {
    private final BatteryMetricExtensionProvider metricExtensionProvider;
    private final Supplier<MetricStamper> metricStamperSupplier;
    private final TimeCapture systemClockElapsedRealtimeCapture;
    private final TimeCapture systemCurrentTimeCapture;
    private final SystemHealthCapture systemHealthCapture;

    /* loaded from: classes.dex */
    public interface TimeCapture {
        long getTime();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public long versionNameHash() {
        String versionName = this.metricStamperSupplier.get().getVersionName();
        if (versionName == null) {
            return 0L;
        }
        return versionName.hashCode();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Long primesVersion() {
        return this.metricStamperSupplier.get().getPrimesVersion();
    }

    public BatteryCapture(Supplier<MetricStamper> metricStamperSupplier, SystemHealthCapture systemHealthCapture, TimeCapture systemCurrentTimeCapture, TimeCapture systemClockElapsedRealtimeCapture, BatteryMetricExtensionProvider metricExtensionProvider) {
        this.systemHealthCapture = systemHealthCapture;
        this.systemCurrentTimeCapture = systemCurrentTimeCapture;
        this.systemClockElapsedRealtimeCapture = systemClockElapsedRealtimeCapture;
        this.metricExtensionProvider = metricExtensionProvider;
        this.metricStamperSupplier = metricStamperSupplier;
    }

    /* loaded from: classes.dex */
    public final class Snapshot {
        final Long currentTime;
        final String customEventName;
        final Long elapsedTime;
        final HealthStats healthStats;
        final Boolean isEventNameConstant;
        final ExtensionMetric.MetricExtension metricExtension;
        final BatteryMetric.BatteryStatsDiff.SampleInfo sampleInfo;

        private Snapshot(Long elapsedTime, Long currentTime, HealthStats healthStats, BatteryMetric.BatteryStatsDiff.SampleInfo sampleInfo, String customEventName, Boolean isEventNameConstant, ExtensionMetric.MetricExtension metricExtension) {
            this.elapsedTime = elapsedTime;
            this.currentTime = currentTime;
            this.healthStats = healthStats;
            this.sampleInfo = sampleInfo;
            this.customEventName = customEventName;
            this.isEventNameConstant = isEventNameConstant;
            this.metricExtension = metricExtension;
        }

        public StatsStorage.StatsRecord toStatsRecord() {
            return new StatsStorage.StatsRecord(BatteryCapture.this.systemHealthCapture.convertStats(this.healthStats), this.elapsedTime, this.currentTime, BatteryCapture.this.primesVersion(), Long.valueOf(BatteryCapture.this.versionNameHash()), this.sampleInfo, this.customEventName, this.isEventNameConstant, this.metricExtension);
        }
    }

    public Snapshot takeSnapshot(BatteryMetric.BatteryStatsDiff.SampleInfo sampleInfo, String customEventName, boolean isEventNameConstant) {
        return new Snapshot(Long.valueOf(this.systemClockElapsedRealtimeCapture.getTime()), Long.valueOf(this.systemCurrentTimeCapture.getTime()), this.systemHealthCapture.uidHealthStats(), sampleInfo, customEventName, Boolean.valueOf(isEventNameConstant), this.metricExtensionProvider.getMetricExtension(customEventName, sampleInfo));
    }

    public SystemHealthProto.SystemHealthMetric createBatteryMetric(StatsStorage.StatsRecord start, StatsStorage.StatsRecord end) {
        if (!consistentRecords(start, end)) {
            PrimesLog.d("BatteryCapture", "inconsistent stats", new Object[0]);
            return null;
        }
        BatteryMetric.UidHealthProto diffStats = this.systemHealthCapture.diffStats(end.getProto(), start.getProto());
        if (diffStats == null) {
            PrimesLog.d("BatteryCapture", "null diff", new Object[0]);
            return null;
        } else if (!diffStats.hasRealtimeBatteryMs() || diffStats.getRealtimeBatteryMs() <= 0) {
            PrimesLog.d("BatteryCapture", "invalid realtime", new Object[0]);
            return null;
        } else {
            BatteryMetric.BatteryStatsDiff.Builder durationMs = BatteryMetric.BatteryStatsDiff.newBuilder().setDurationMs(((Long) Preconditions.checkNotNull(end.getElapsedTime())).longValue() - ((Long) Preconditions.checkNotNull(start.getElapsedTime())).longValue());
            if (start.getSampleInfo() != null) {
                durationMs.setStartInfo((BatteryMetric.BatteryStatsDiff.SampleInfo) Preconditions.checkNotNull(start.getSampleInfo()));
            }
            if (start.getCustomEventName() != null) {
                if (((Boolean) Preconditions.checkNotNull(start.isEventNameConstant())).booleanValue()) {
                    durationMs.setStartConstantEventName((String) Preconditions.checkNotNull(start.getCustomEventName()));
                } else {
                    durationMs.setStartCustomEventName((String) Preconditions.checkNotNull(start.getCustomEventName()));
                }
            }
            if (start.getMetricExtension() != null) {
                durationMs.setStartMetricExtension((ExtensionMetric.MetricExtension) Preconditions.checkNotNull(start.getMetricExtension()));
            }
            if (end.getSampleInfo() != null) {
                durationMs.setEndInfo((BatteryMetric.BatteryStatsDiff.SampleInfo) Preconditions.checkNotNull(end.getSampleInfo()));
            }
            if (end.getElapsedTime() != null) {
                durationMs.setElapedRealtimeMs(((Long) Preconditions.checkNotNull(end.getElapsedTime())).longValue());
            }
            durationMs.setUidHealthProtoDiff(diffStats);
            return SystemHealthProto.SystemHealthMetric.newBuilder().setBatteryUsageMetric(BatteryMetric.BatteryUsageMetric.newBuilder().setBatteryStatsDiff(durationMs)).build();
        }
    }

    private static boolean consistentRecords(StatsStorage.StatsRecord stats, StatsStorage.StatsRecord otherStats) {
        return stats != null && otherStats != null && matchesVersion(stats, otherStats) && similarDuration(stats, otherStats);
    }

    private static boolean matchesVersion(StatsStorage.StatsRecord stats, StatsStorage.StatsRecord otherStats) {
        return Objects.equals(stats.getPrimesVersion(), otherStats.getPrimesVersion()) && Objects.equals(stats.getVersionNameHash(), otherStats.getVersionNameHash());
    }

    private static boolean similarDuration(StatsStorage.StatsRecord stats, StatsStorage.StatsRecord otherStats) {
        if (stats.getElapsedTime() == null || stats.getCurrentTime() == null || otherStats.getElapsedTime() == null || otherStats.getCurrentTime() == null) {
            return false;
        }
        long longValue = ((Long) Preconditions.checkNotNull(otherStats.getElapsedTime())).longValue() - ((Long) Preconditions.checkNotNull(stats.getElapsedTime())).longValue();
        long longValue2 = ((Long) Preconditions.checkNotNull(otherStats.getCurrentTime())).longValue() - ((Long) Preconditions.checkNotNull(stats.getCurrentTime())).longValue();
        if (longValue2 <= 0) {
            return false;
        }
        long abs = Math.abs(longValue - longValue2);
        if (abs >= 25) {
            double d = abs;
            double d2 = longValue2;
            Double.isNaN(d);
            Double.isNaN(d2);
            if (d / d2 > 3.472222222222222E-5d) {
                return false;
            }
        }
        return true;
    }
}
