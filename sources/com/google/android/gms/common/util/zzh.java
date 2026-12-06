package com.google.android.gms.common.util;

import android.os.SystemClock;

/* loaded from: classes.dex */
public class zzh implements Clock {
    private static zzh zzaUK = new zzh();

    private zzh() {
    }

    public static Clock zzAM() {
        return zzaUK;
    }

    @Override // com.google.android.gms.common.util.Clock
    public long currentTimeMillis() {
        return System.currentTimeMillis();
    }

    @Override // com.google.android.gms.common.util.Clock
    public long elapsedRealtime() {
        return SystemClock.elapsedRealtime();
    }

    @Override // com.google.android.gms.common.util.Clock
    public long nanoTime() {
        return System.nanoTime();
    }
}
