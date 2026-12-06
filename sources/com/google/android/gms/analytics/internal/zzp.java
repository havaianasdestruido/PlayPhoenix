package com.google.android.gms.analytics.internal;

/* loaded from: classes.dex */
public enum zzp {
    NONE,
    GZIP;

    public static zzp zzbB(String str) {
        return "GZIP".equalsIgnoreCase(str) ? GZIP : NONE;
    }
}
