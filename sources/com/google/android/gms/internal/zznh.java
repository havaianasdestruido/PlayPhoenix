package com.google.android.gms.internal;

import android.content.Context;
import java.util.concurrent.Future;

/* loaded from: classes.dex */
public interface zznh {

    /* loaded from: classes.dex */
    public static class zza {
        public long predictedDownThroughputBps;
        public int predictedLatencyMicros;
        public long predictedUpThroughputBps;
    }

    Future<zza> zzB(Context context);
}
