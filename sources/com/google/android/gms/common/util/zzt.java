package com.google.android.gms.common.util;

import android.os.Build;

/* loaded from: classes.dex */
public final class zzt {
    public static boolean isAtLeastN() {
        return Build.VERSION.SDK_INT >= 24;
    }

    public static boolean zzAP() {
        int i = Build.VERSION.SDK_INT;
        return true;
    }

    public static boolean zzAR() {
        int i = Build.VERSION.SDK_INT;
        return true;
    }

    public static boolean zzAS() {
        return Build.VERSION.SDK_INT >= 15;
    }

    public static boolean zzAT() {
        return Build.VERSION.SDK_INT >= 16;
    }

    public static boolean zzAU() {
        return Build.VERSION.SDK_INT >= 17;
    }

    public static boolean zzAV() {
        return Build.VERSION.SDK_INT >= 18;
    }

    public static boolean zzAW() {
        return Build.VERSION.SDK_INT >= 19;
    }

    public static boolean zzAX() {
        return Build.VERSION.SDK_INT >= 20;
    }

    @Deprecated
    public static boolean zzAY() {
        return zzAZ();
    }

    public static boolean zzAZ() {
        return Build.VERSION.SDK_INT >= 21;
    }

    public static boolean zzBb() {
        return Build.VERSION.SDK_INT >= 23;
    }

    public static boolean zzBc() {
        return Build.VERSION.SDK_INT > 25 || "O".equals(Build.VERSION.CODENAME) || Build.VERSION.CODENAME.startsWith("OMR");
    }
}
