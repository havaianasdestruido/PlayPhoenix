package com.google.android.gms.common.internal;

import com.google.android.gms.common.api.Status;

/* loaded from: classes.dex */
public class zzb {
    public static com.google.android.gms.common.api.zza zzW(Status status) {
        return status.hasResolution() ? new com.google.android.gms.common.api.zze(status) : new com.google.android.gms.common.api.zza(status);
    }
}
