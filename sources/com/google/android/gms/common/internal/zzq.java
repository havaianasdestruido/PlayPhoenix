package com.google.android.gms.common.internal;

/* loaded from: classes.dex */
public final class zzq {
    public static final int zzaSr = 23 - " PII_LOG".length();
    private static final String zzaSs = null;
    private final String zzaSt;
    private final String zzaSu;

    public zzq(String str) {
        this(str, null);
    }

    public zzq(String str, String str2) {
        zzac.zzb(str, "log tag cannot be null");
        zzac.zzb(str.length() <= 23, "tag \"%s\" is longer than the %d character maximum", str, 23);
        this.zzaSt = str;
        if (str2 == null || str2.length() <= 0) {
            this.zzaSu = null;
        } else {
            this.zzaSu = str2;
        }
    }
}
