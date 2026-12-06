package com.google.android.gms.internal;

import android.content.Context;
import java.util.concurrent.Future;

/* loaded from: classes.dex */
public interface zznh {

    /* loaded from: classes.dex */
    public static class zza {
        public final long predictedDownThroughputBps;
        public final int predictedLatencyMicros;
        public final long predictedUpThroughputBps;
    }

    Future<zza> zzB(Context context);
}
