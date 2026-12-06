package com.google.android.gms.common.api;

import android.os.Looper;
import com.google.android.gms.common.internal.zzac;
import com.google.android.gms.internal.zzaal;

/* loaded from: classes.dex */
public final class PendingResults {
    public static PendingResult<Status> immediatePendingResult(Status status) {
        zzac.zzb(status, "Result must not be null");
        zzaal zzaalVar = new zzaal(Looper.getMainLooper());
        zzaalVar.zzb((zzaal) status);
        return zzaalVar;
    }
}
