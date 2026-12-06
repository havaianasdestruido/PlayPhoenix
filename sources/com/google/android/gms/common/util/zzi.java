package com.google.android.gms.common.util;

import android.content.Context;
import android.os.Build;
import com.google.android.gms.common.GooglePlayServicesUtilLight;

/* loaded from: classes.dex */
public final class zzi {
    private static Boolean zzaUN;
    private static Boolean zzaUO;
    private static Boolean zzaUP;

    public static boolean zzAN() {
        boolean z = GooglePlayServicesUtilLight.zzaKc;
        return "user".equals(Build.TYPE);
    }

    public static boolean zzbg(Context context) {
        if (zzaUN == null) {
            zzaUN = Boolean.valueOf(zzt.zzAX() && context.getPackageManager().hasSystemFeature("android.hardware.type.watch"));
        }
        return zzaUN.booleanValue();
    }

    public static boolean zzbh(Context context) {
        return (!zzt.isAtLeastN() || zzbi(context)) && zzbg(context);
    }

    public static boolean zzbi(Context context) {
        if (zzaUO == null) {
            zzaUO = Boolean.valueOf(zzt.zzAZ() && context.getPackageManager().hasSystemFeature("cn.google"));
        }
        return zzaUO.booleanValue();
    }

    public static boolean zzbj(Context context) {
        if (zzaUP == null) {
            zzaUP = Boolean.valueOf(context.getPackageManager().hasSystemFeature("android.hardware.type.iot"));
        }
        return zzaUP.booleanValue();
    }
}
