package com.google.android.libraries.performance.primes;

import android.util.Log;
import com.google.android.libraries.stitch.util.Preconditions;
import java.util.Locale;

/* loaded from: classes.dex */
public final class PrimesLog {
    private static boolean logAll;

    private static <T> String message(String msg, T... args) {
        Preconditions.checkNotNull(args);
        return args.length == 0 ? msg : String.format(Locale.US, msg, args);
    }

    private static <T> void log(int priority, String tag, String msg, T... args) {
        if (logAll || Log.isLoggable(tag, priority)) {
            Log.println(priority, tag, message(msg, args));
        }
    }

    private static <T> void log(int priority, String tag, Throwable ex, String msg, T... args) {
        if (Log.isLoggable(tag, priority)) {
            if (priority == 2) {
                Log.v(tag, message(msg, args), ex);
            } else if (priority == 3) {
                Log.d(tag, message(msg, args), ex);
            } else if (priority == 4) {
                Log.i(tag, message(msg, args), ex);
            } else if (priority == 5) {
                Log.w(tag, message(msg, args), ex);
            } else if (priority == 6) {
                Log.e(tag, message(msg, args), ex);
            } else {
                w("PrimesLog", "unexpected priority: %d for log %s: %s", Integer.valueOf(priority), tag, message(msg, args));
            }
        }
    }

    public static <T> void warning(String msg, T... args) {
        Log.w("Primes", message(msg, args));
    }

    public static <T> void v(String tag, String msg, T... args) {
        log(2, tag, msg, args);
    }

    public static boolean vLoggable(String tag) {
        return Log.isLoggable(tag, 2);
    }

    public static <T> void d(String tag, String msg, T... args) {
        log(3, tag, msg, args);
    }

    public static <T> void d(String tag, String msg, Throwable ex, T... args) {
        log(3, tag, ex, msg, args);
    }

    public static boolean dLoggable(String tag) {
        return Log.isLoggable(tag, 3);
    }

    public static <T> void i(String tag, String msg, T... args) {
        log(4, tag, msg, args);
    }

    public static <T> void w(String tag, String msg, T... args) {
        log(5, tag, msg, args);
    }

    public static <T> void w(String tag, String msg, Throwable ex, T... args) {
        log(5, tag, ex, msg, args);
    }

    public static <T> void e(String tag, String msg, T... args) {
        log(6, tag, msg, args);
    }

    public static <T> void e(String tag, String msg, Throwable ex, T... args) {
        log(6, tag, ex, msg, args);
    }
}
