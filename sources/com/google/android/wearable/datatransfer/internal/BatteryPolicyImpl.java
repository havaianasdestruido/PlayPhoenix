package com.google.android.wearable.datatransfer.internal;

import android.content.Context;
import android.content.Intent;
import com.google.android.wearable.datatransfer.internal.BatteryPolicy;
import java.util.concurrent.TimeUnit;

/* loaded from: classes2.dex */
public final class BatteryPolicyImpl implements BatteryPolicy {
    private final Context mContext;
    private final int mOffPowerLowBatteryPercentageThreshold;
    private static final long ON_POWER_POLL_SYNCING_DELAY_MILLIS = TimeUnit.MINUTES.toMillis(5);
    private static final long ON_POWER_POLL_NOT_SYNCING_DELAY_MILLIS = TimeUnit.MINUTES.toMillis(5);
    private static final long OFF_POWER_POLL_SYNCING_DELAY_MILLIS = TimeUnit.MINUTES.toMillis(10);

    public BatteryPolicyImpl(Context context) {
        this(context, 50);
    }

    public BatteryPolicyImpl(Context context, int offPowerLowBatteryThreshold) {
        this.mContext = context;
        this.mOffPowerLowBatteryPercentageThreshold = Math.max(offPowerLowBatteryThreshold, 15);
    }

    @Override // com.google.android.wearable.datatransfer.internal.BatteryPolicy
    public BatteryPolicy.Decision apply() {
        Intent batteryStatus = BatteryUtils.getBatteryStatus(this.mContext);
        return new BatteryPolicy.Decision(shouldSync(batteryStatus), getPollDelayMillis(batteryStatus));
    }

    private Long getPollDelayMillis(Intent batteryStatusIntent) {
        boolean isOnRealPowerSource = BatteryUtils.isOnRealPowerSource(batteryStatusIntent);
        if (shouldSync(batteryStatusIntent)) {
            if (isOnRealPowerSource) {
                return Long.valueOf(ON_POWER_POLL_SYNCING_DELAY_MILLIS);
            }
            return Long.valueOf(OFF_POWER_POLL_SYNCING_DELAY_MILLIS);
        } else if (isOnRealPowerSource) {
            return Long.valueOf(ON_POWER_POLL_NOT_SYNCING_DELAY_MILLIS);
        } else {
            return null;
        }
    }

    private boolean shouldSync(Intent batteryStatusIntent) {
        int i;
        if (BatteryUtils.isOnRealPowerSource(batteryStatusIntent)) {
            i = 15;
        } else {
            i = this.mOffPowerLowBatteryPercentageThreshold;
        }
        return BatteryUtils.getBatteryChargePercentage(batteryStatusIntent) > i;
    }

    public String toString() {
        int i = this.mOffPowerLowBatteryPercentageThreshold;
        StringBuilder sb = new StringBuilder(68);
        sb.append("BatteryPolicyImpl{offPowerLowBatteryPercentageThreshold=");
        sb.append(i);
        sb.append('}');
        return sb.toString();
    }
}
