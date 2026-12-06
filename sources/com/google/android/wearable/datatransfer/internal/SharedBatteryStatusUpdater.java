package com.google.android.wearable.datatransfer.internal;

import com.google.android.gms.common.api.GoogleApiClient;
import java.util.Map;

/* loaded from: classes2.dex */
interface SharedBatteryStatusUpdater {
    Map<String, SharedBatteryStatus> getAllBatteryStatuses(GoogleApiClient client) throws InterruptedException;

    void publishBatteryStatus(GoogleApiClient client, String batteryUpdateAction);

    void sendBatteryStatusPoke(GoogleApiClient client, String nodeId);
}
