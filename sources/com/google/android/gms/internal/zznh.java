package com.google.android.gms.internal;

import android.content.Context;
import java.util.concurrent.Future;

/* loaded from: classes.dex */
public interface zznh {

    /* loaded from: classes.dex */
    public static class zza {
        public long predictedDownThroughputBps = 0L;
        public int predictedLatencyMicros = 0;
        public long predictedUpThroughputBps = 0L;
    }

    Future<zza> zzB(Context context);
}
