package com.google.android.libraries.performance.primes.battery;

import android.content.SharedPreferences;
import com.google.android.libraries.performance.primes.persistent.PersistentStorage;
import com.google.android.libraries.performance.proto.primes.persistent.PersistentFormat;
import logs.proto.wireless.performance.mobile.BatteryMetric;
import logs.proto.wireless.performance.mobile.ExtensionMetric;

/* loaded from: classes.dex */
public final class StatsStorage {
    private final PersistentStorage storage;

    /* loaded from: classes.dex */
    public static final class StatsRecord {
        private final Long currentTime;
        private final String customEventName;
        private final Long elapsedTime;
        private final Boolean isEventNameConstant;
        private final ExtensionMetric.MetricExtension metricExtension;
        private final Long primesVersion;
        private final BatteryMetric.UidHealthProto proto;
        private final BatteryMetric.BatteryStatsDiff.SampleInfo sampleInfo;
        private final Long versionNameHash;

        public StatsRecord(BatteryMetric.UidHealthProto proto, Long elapsedTime, Long currentTime, Long primesVersion, Long versionNameHash, BatteryMetric.BatteryStatsDiff.SampleInfo sampleInfo, String customEventName, Boolean isEventNameConstant, ExtensionMetric.MetricExtension metricExtension) {
            this.proto = proto;
            this.elapsedTime = elapsedTime;
            this.currentTime = currentTime;
            this.primesVersion = primesVersion;
            this.versionNameHash = versionNameHash;
            this.sampleInfo = sampleInfo;
            this.customEventName = customEventName;
            this.isEventNameConstant = isEventNameConstant;
            this.metricExtension = metricExtension;
        }

        public BatteryMetric.UidHealthProto getProto() {
            return this.proto;
        }

        public Long getElapsedTime() {
            return this.elapsedTime;
        }

        public Long getCurrentTime() {
            return this.currentTime;
        }

        public Long getPrimesVersion() {
            return this.primesVersion;
        }

        public Long getVersionNameHash() {
            return this.versionNameHash;
        }

        public BatteryMetric.BatteryStatsDiff.SampleInfo getSampleInfo() {
            return this.sampleInfo;
        }

        public String getCustomEventName() {
            return this.customEventName;
        }

        public Boolean isEventNameConstant() {
            return this.isEventNameConstant;
        }

        public ExtensionMetric.MetricExtension getMetricExtension() {
            return this.metricExtension;
        }

        public String toString() {
            return String.format("StatsRecord:\n  elapsed: %d\n  current: %d\n  Primes version: %d\n  version name #: %d\n  customName: %s\n", this.elapsedTime, this.currentTime, this.primesVersion, this.versionNameHash, this.customEventName);
        }
    }

    public StatsStorage(SharedPreferences sharedPreferences) {
        this.storage = new PersistentStorage(sharedPreferences);
    }

    public StatsRecord readStatsRecord() {
        BatteryMetric.BatteryStatsDiff.SampleInfo sampleInfo;
        PersistentFormat.BatterySnapshot batterySnapshot = (PersistentFormat.BatterySnapshot) this.storage.readProto("primes.battery.snapshot", PersistentFormat.BatterySnapshot.parser());
        if (batterySnapshot == null) {
            return null;
        }
        if (!batterySnapshot.hasSampleInfo()) {
            sampleInfo = null;
        } else {
            BatteryMetric.BatteryStatsDiff.SampleInfo forNumber = BatteryMetric.BatteryStatsDiff.SampleInfo.forNumber(batterySnapshot.getSampleInfo());
            if (forNumber != null) {
                sampleInfo = forNumber;
            } else {
                sampleInfo = BatteryMetric.BatteryStatsDiff.SampleInfo.UNKNOWN;
            }
        }
        return new StatsRecord(batterySnapshot.getUidHealthProto(), batterySnapshot.hasElapsedTime() ? Long.valueOf(batterySnapshot.getElapsedTime()) : null, batterySnapshot.hasCurrentTime() ? Long.valueOf(batterySnapshot.getCurrentTime()) : null, batterySnapshot.hasPrimesVersion() ? Long.valueOf(batterySnapshot.getPrimesVersion()) : null, batterySnapshot.hasVersionNameHash() ? Long.valueOf(batterySnapshot.getVersionNameHash()) : null, sampleInfo, batterySnapshot.hasCustomEventName() ? batterySnapshot.getCustomEventName() : null, batterySnapshot.hasIsEventNameConstant() ? Boolean.valueOf(batterySnapshot.getIsEventNameConstant()) : null, batterySnapshot.hasMetricExtension() ? batterySnapshot.getMetricExtension() : null);
    }

    public boolean writeStatsRecord(StatsRecord statsRecord) {
        PersistentFormat.BatterySnapshot.Builder newBuilder = PersistentFormat.BatterySnapshot.newBuilder();
        if (statsRecord.proto != null) {
            newBuilder.setUidHealthProto(statsRecord.proto);
        }
        if (statsRecord.elapsedTime != null) {
            newBuilder.setElapsedTime(statsRecord.elapsedTime.longValue());
        }
        if (statsRecord.currentTime != null) {
            newBuilder.setCurrentTime(statsRecord.currentTime.longValue());
        }
        if (statsRecord.primesVersion != null) {
            newBuilder.setPrimesVersion(statsRecord.primesVersion.longValue());
        }
        if (statsRecord.versionNameHash != null) {
            newBuilder.setVersionNameHash(statsRecord.versionNameHash.longValue());
        }
        if (statsRecord.sampleInfo != null) {
            newBuilder.setSampleInfo(statsRecord.sampleInfo.getNumber());
        }
        if (statsRecord.customEventName != null) {
            newBuilder.setCustomEventName(statsRecord.customEventName);
        }
        if (statsRecord.isEventNameConstant != null) {
            newBuilder.setIsEventNameConstant(statsRecord.isEventNameConstant.booleanValue());
        }
        if (statsRecord.metricExtension != null) {
            newBuilder.setMetricExtension(statsRecord.metricExtension);
        }
        return this.storage.writeProto("primes.battery.snapshot", newBuilder.build());
    }

    public void clear() {
        this.storage.remove("primes.battery.snapshot");
    }
}
