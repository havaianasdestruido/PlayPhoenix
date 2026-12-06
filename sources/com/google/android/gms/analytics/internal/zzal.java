package com.google.android.gms.analytics.internal;

import com.google.android.gms.common.util.Clock;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class zzal {
    private long zzLe;
    private final Clock zzvi;

    public zzal(Clock clock) {
        com.google.android.gms.common.internal.zzac.zzC(clock);
        this.zzvi = clock;
    }

    public zzal(Clock clock, long j) {
        com.google.android.gms.common.internal.zzac.zzC(clock);
        this.zzvi = clock;
        this.zzLe = j;
    }

    public void clear() {
        this.zzLe = 0L;
    }

    public void start() {
        this.zzLe = this.zzvi.elapsedRealtime();
    }

    public boolean zzE(long j) {
        return this.zzLe == 0 || this.zzvi.elapsedRealtime() - this.zzLe > j;
    }
}
