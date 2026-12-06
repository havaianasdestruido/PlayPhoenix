package com.google.android.gms.internal;

import android.util.Log;

@zzlz
/* loaded from: classes.dex */
public class zzqa {
    public static void d(String str) {
        if (zzao(3)) {
            Log.d("Ads", str);
        }
    }

    public static void d(String str, Throwable th) {
        if (zzao(3)) {
            Log.d("Ads", str, th);
        }
    }

    public static void e(String str) {
        if (zzao(6)) {
            Log.e("Ads", str);
        }
    }

    public static void e(String str, Throwable th) {
        if (zzao(6)) {
            Log.e("Ads", str, th);
        }
    }

    public static void i(String str) {
        if (zzao(4)) {
            Log.i("Ads", str);
        }
    }

    public static void w(String str) {
        if (zzao(5)) {
            Log.w("Ads", str);
        }
    }

    public static void w(String str, Throwable th) {
        if (zzao(5)) {
            Log.w("Ads", str, th);
        }
    }

    public static boolean zzao(int i) {
        return i >= 5 || Log.isLoggable("Ads", i);
    }
}
