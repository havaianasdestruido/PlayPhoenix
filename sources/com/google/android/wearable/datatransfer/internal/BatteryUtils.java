package com.google.android.wearable.datatransfer.internal;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;

/* loaded from: classes2.dex */
final class BatteryUtils {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static Intent getBatteryStatus(Context context) {
        return context.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean isOnRealPowerSource(Intent batteryStatusIntent) {
        return (batteryStatusIntent.getIntExtra("plugged", 0) & 3) != 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int getBatteryChargePercentage(Intent batteryStatusIntent) {
        int intExtra = batteryStatusIntent.getIntExtra("level", -1);
        int intExtra2 = batteryStatusIntent.getIntExtra("scale", -1);
        if (intExtra == -1 || intExtra2 == -1) {
            return 5;
        }
        return (intExtra * 100) / intExtra2;
    }
}
