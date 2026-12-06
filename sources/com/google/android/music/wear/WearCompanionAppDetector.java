package com.google.android.music.wear;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;
import com.google.android.music.log.Log;
import com.google.common.base.Preconditions;

/* loaded from: classes2.dex */
public class WearCompanionAppDetector {
    private final Context mApplicationContext;
    private final WearSyncAvailability mSyncAvailability;

    public WearCompanionAppDetector(Context context, WearSyncAvailability syncAvailability) {
        this.mApplicationContext = context.getApplicationContext();
        this.mSyncAvailability = (WearSyncAvailability) Preconditions.checkNotNull(syncAvailability);
    }

    public void refreshWearCompanionAppPresence() {
        if (Build.VERSION.SDK_INT >= 18 && !this.mSyncAvailability.hasWearCompanionAppInstalled() && isWearCompanionAppInstalled(this.mApplicationContext)) {
            this.mSyncAvailability.setWearCompanionAppInstalled();
        }
    }

    private static boolean isWearCompanionAppInstalled(Context context) {
        boolean z = false;
        try {
            context.getPackageManager().getPackageInfo("com.google.android.wearable.app", 0);
            z = true;
        } catch (PackageManager.NameNotFoundException e) {
        }
        if (Log.isLoggable("WearCompAppAppDetector", 2)) {
            StringBuilder sb = new StringBuilder(65);
            sb.append("isWearCompanionAppInstalled:com.google.android.wearable.app ");
            sb.append(z);
            Log.v("WearCompAppAppDetector", sb.toString());
        }
        return z;
    }
}
