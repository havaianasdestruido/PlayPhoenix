package com.google.common.flogger.backend.android;

import android.os.Build;
import java.util.logging.Level;

/* loaded from: classes.dex */
public final class LogUtils {

    /* loaded from: classes.dex */
    public enum AndroidLevel {
        ASSERT(7),
        ERROR(6),
        WARN(5),
        INFO(4),
        DEBUG(3),
        VERBOSE(2);
        
        private final int value;

        AndroidLevel(int i) {
            this.value = i;
        }

        public int getValue() {
            return this.value;
        }
    }

    public static AndroidLevel getAndroidLevel(Level level) {
        int intValue = level.intValue();
        return intValue >= Level.SEVERE.intValue() ? AndroidLevel.ERROR : intValue >= Level.WARNING.intValue() ? AndroidLevel.WARN : intValue >= Level.INFO.intValue() ? AndroidLevel.INFO : intValue >= Level.FINE.intValue() ? AndroidLevel.DEBUG : AndroidLevel.VERBOSE;
    }

    public static String getValidTag(String str, String str2, boolean z) {
        String truncateToSimpleClassNameIfTooLong = truncateToSimpleClassNameIfTooLong(str, str2);
        return (z || Build.VERSION.SDK_INT < 26) ? truncateTag(truncateToSimpleClassNameIfTooLong) : truncateToSimpleClassNameIfTooLong;
    }

    public static String truncateTag(String str) {
        return str.substring(0, Math.min(str.length(), 23));
    }

    public static String truncateToSimpleClassNameIfTooLong(String str, String str2) {
        if (str.length() + str2.length() > 23) {
            str2 = str2.substring(Math.max(str2.lastIndexOf(46), str2.lastIndexOf(36)) + 1);
        }
        String valueOf = String.valueOf(str);
        String valueOf2 = String.valueOf(str2);
        return valueOf2.length() != 0 ? valueOf.concat(valueOf2) : new String(valueOf);
    }
}
