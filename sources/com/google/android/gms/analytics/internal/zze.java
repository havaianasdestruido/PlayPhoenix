package com.google.android.gms.analytics.internal;

import com.google.android.gms.common.GoogleApiAvailabilityLight;

/* loaded from: classes.dex */
public class zze {
    public static final String VERSION;
    public static final String zzadz;

    static {
        String replaceAll = String.valueOf(GoogleApiAvailabilityLight.GOOGLE_PLAY_SERVICES_VERSION_CODE / 1000).replaceAll("(\\d+)(\\d)(\\d\\d)", "$1.$2.$3");
        VERSION = replaceAll;
        String valueOf = String.valueOf(replaceAll);
        zzadz = valueOf.length() != 0 ? "ma".concat(valueOf) : new String("ma");
    }
}
