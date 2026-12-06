package com.google.android.gms.clearcut.internal;

/* loaded from: classes.dex */
public class zzk {
    public static long zzf(long j, long j2) {
        return j >= 0 ? j % j2 : (((Long.MAX_VALUE % j2) + 1) + ((j & Long.MAX_VALUE) % j2)) % j2;
    }
}
