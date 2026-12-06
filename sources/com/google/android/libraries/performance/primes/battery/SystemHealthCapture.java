package com.google.android.libraries.performance.primes.battery;

import android.content.Context;
import android.os.health.HealthStats;
import android.os.health.SystemHealthManager;
import logs.proto.wireless.performance.mobile.BatteryMetric;

/* loaded from: classes.dex */
public class SystemHealthCapture {
    private final Context context;
    private final HashingNameSanitizer hashingNameSanitizer = new HashingNameSanitizer();

    public SystemHealthCapture(Context context) {
        this.context = context;
    }

    public HealthStats uidHealthStats() {
        SystemHealthManager systemHealthManager = (SystemHealthManager) this.context.getSystemService("systemhealth");
        if (systemHealthManager != null) {
            return systemHealthManager.takeMyUidSnapshot();
        }
        return null;
    }

    public BatteryMetric.UidHealthProto convertStats(HealthStats healthStats) {
        BatteryMetric.UidHealthProto.Builder builder = HealthStatsProtos.convert(healthStats).toBuilder();
        HealthStatsProtos.hashNames(builder, this.hashingNameSanitizer);
        return builder.build();
    }

    public BatteryMetric.UidHealthProto diffStats(BatteryMetric.UidHealthProto currentProto, BatteryMetric.UidHealthProto prevProto) {
        BatteryMetric.UidHealthProto subtract = HealthStatsProtos.subtract(currentProto, prevProto);
        if (subtract != null) {
            BatteryMetric.UidHealthProto.Builder builder = subtract.toBuilder();
            HealthStatsProtos.sanitizeHashedNames(builder, this.hashingNameSanitizer);
            return builder.build();
        }
        return null;
    }
}
