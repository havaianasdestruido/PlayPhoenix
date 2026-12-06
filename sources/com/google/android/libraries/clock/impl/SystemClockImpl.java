package com.google.android.libraries.clock.impl;

import android.os.Build;
import android.os.SystemClock;
import com.google.android.libraries.clock.Clock;

/* loaded from: classes.dex */
public final class SystemClockImpl implements Clock {
    private static final boolean ELAPSED_REALTIME_NANOS_EXISTS = elapsedRealtimeNanosExists();

    private static boolean elapsedRealtimeNanosExists() {
        try {
            if (Build.VERSION.SDK_INT >= 17) {
                SystemClock.elapsedRealtimeNanos();
                return true;
            }
            return false;
        } catch (Throwable th) {
            return false;
        }
    }

    @Override // com.google.android.libraries.clock.Clock
    public long currentTimeMillis() {
        return System.currentTimeMillis();
    }
}
