package com.google.common.android.base;

import android.os.Build;
import android.os.SystemClock;
import com.google.common.base.Ticker;
import java.util.concurrent.TimeUnit;

/* loaded from: classes2.dex */
public final class AndroidTicker {
    private static final Ticker SYSTEM_TICKER = createSystemTicker();

    private static final Ticker createSystemTicker() {
        try {
            if (Build.VERSION.SDK_INT >= 17) {
                SystemClock.elapsedRealtimeNanos();
                return new Ticker() { // from class: com.google.common.android.base.AndroidTicker.1
                    @Override // com.google.common.base.Ticker
                    public long read() {
                        return SystemClock.elapsedRealtimeNanos();
                    }
                };
            }
        } catch (Throwable th) {
        }
        SystemClock.elapsedRealtime();
        return new Ticker() { // from class: com.google.common.android.base.AndroidTicker.2
            @Override // com.google.common.base.Ticker
            public long read() {
                return TimeUnit.MILLISECONDS.toNanos(SystemClock.elapsedRealtime());
            }
        };
    }

    public static Ticker systemTicker() {
        return SYSTEM_TICKER;
    }
}
