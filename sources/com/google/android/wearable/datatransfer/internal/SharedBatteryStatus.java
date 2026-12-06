package com.google.android.wearable.datatransfer.internal;

import com.google.android.gms.wearable.DataMap;

/* loaded from: classes2.dex */
final class SharedBatteryStatus {
    final boolean batteryLow;
    final long timestamp;

    /* JADX INFO: Access modifiers changed from: package-private */
    public SharedBatteryStatus(long timestamp, boolean batteryLow) {
        this.timestamp = timestamp;
        this.batteryLow = batteryLow;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static SharedBatteryStatus fromDataMap(DataMap map) {
        return new SharedBatteryStatus(map.getLong("timestamp", 0L), map.getBoolean("batteryLow", false));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void toDataMap(DataMap mapToMutate) {
        mapToMutate.putLong("timestamp", this.timestamp);
        mapToMutate.putBoolean("batteryLow", this.batteryLow);
    }
}
