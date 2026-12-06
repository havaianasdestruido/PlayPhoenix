package com.google.android.play.utils;

import android.util.Log;
import com.google.android.flib.log.Blog;
import java.util.Locale;

/* loaded from: classes2.dex */
public class PlayCommonLog {
    private static final long START_TIME = System.currentTimeMillis();

    public static void v(String format, Object... args) {
        Blog.v("PlayCommon", format, args);
    }

    public static void d(String format, Object... args) {
        Blog.d("PlayCommon", format, args);
    }

    public static void i(String format, Object... args) {
        Blog.i("PlayCommon", format, args);
    }

    public static void w(String format, Object... args) {
        Blog.w("PlayCommon", format, args);
    }

    public static void e(String format, Object... args) {
        Blog.e("PlayCommon", format, args);
    }

    public static void wtf(String format, Object... args) {
        Blog.wtf("PlayCommon", format, args);
    }

    public static void logTiming(String msg, Object... args) {
        if (Log.isLoggable("PlayCommon", 2)) {
            if (args != null && args.length != 0) {
                msg = String.format(Locale.US, msg, args);
            }
            v("%4dms: %s", Long.valueOf(System.currentTimeMillis() - START_TIME), msg);
        }
    }
}
