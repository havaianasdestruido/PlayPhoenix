package com.google.android.gms.analytics.internal;

import android.content.Context;

/* loaded from: classes.dex */
public final class zzaj {
    static Boolean zzabi;
    static Object zzuq = new Object();

    public static boolean zzao(Context context) {
        com.google.android.gms.common.internal.zzac.zzC(context);
        Boolean bool = zzabi;
        if (bool != null) {
            return bool.booleanValue();
        }
        boolean zza = zzao.zza(context, "com.google.android.gms.analytics.AnalyticsReceiver", false);
        zzabi = Boolean.valueOf(zza);
        return zza;
    }
}
