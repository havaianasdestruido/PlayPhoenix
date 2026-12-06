package com.google.android.gms.common.util;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.PowerManager;
import android.os.SystemClock;

/* loaded from: classes.dex */
public final class zzj {
    private static long zzaUR;
    private static IntentFilter zzaUQ = new IntentFilter("android.intent.action.BATTERY_CHANGED");
    private static float zzaUS = Float.NaN;

    public static boolean zzb(PowerManager powerManager) {
        return zzt.zzAX() ? powerManager.isInteractive() : powerManager.isScreenOn();
    }

    public static int zzbk(Context context) {
        if (context == null || context.getApplicationContext() == null) {
            return -1;
        }
        Intent registerReceiver = context.getApplicationContext().registerReceiver(null, zzaUQ);
        int i = ((registerReceiver == null ? 0 : registerReceiver.getIntExtra("plugged", 0)) & 7) != 0 ? 1 : 0;
        PowerManager powerManager = (PowerManager) context.getSystemService("power");
        if (powerManager == null) {
            return -1;
        }
        return ((zzb(powerManager) ? 1 : 0) << 1) | i;
    }

    public static synchronized float zzbl(Context context) {
        synchronized (zzj.class) {
            if (SystemClock.elapsedRealtime() - zzaUR < 60000 && !Float.isNaN(zzaUS)) {
                return zzaUS;
            }
            Intent registerReceiver = context.getApplicationContext().registerReceiver(null, zzaUQ);
            if (registerReceiver != null) {
                zzaUS = registerReceiver.getIntExtra("level", -1) / registerReceiver.getIntExtra("scale", -1);
            }
            zzaUR = SystemClock.elapsedRealtime();
            return zzaUS;
        }
    }
}
