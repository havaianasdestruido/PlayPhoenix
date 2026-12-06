package com.google.android.gms.googlehelp.common;

import com.google.android.gms.common.internal.zzac;
import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
public class Stopwatch {
    long zzbza;
    long zzbzb;

    public Stopwatch() {
        this(-1L);
    }

    public Stopwatch(long j) {
        this.zzbza = j;
        this.zzbzb = -1L;
    }

    public long elapsedMillis() {
        zzac.zzaw(this.zzbzb != -1);
        return TimeUnit.NANOSECONDS.toMillis(getTick() - this.zzbzb);
    }

    public long getTick() {
        long j = this.zzbza;
        if (j == -1) {
            return System.nanoTime();
        }
        this.zzbza = -1L;
        return j;
    }

    public Stopwatch start() {
        this.zzbzb = getTick();
        return this;
    }
}
