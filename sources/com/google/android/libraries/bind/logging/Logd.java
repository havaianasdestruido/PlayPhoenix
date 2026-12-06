package com.google.android.libraries.bind.logging;

import android.util.Log;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes.dex */
public class Logd {
    private static boolean enableAll;
    protected static Map<String, Logd> existingClassLoggers = new ConcurrentHashMap();
    protected static LogHandler sysLogHandler = new SystemLogHandler();
    protected boolean enabled;
    protected String tag;

    public static Logd get(Class<?> clazz) {
        return get(clazz.getSimpleName());
    }

    public static Logd get(String tag) {
        if (existingClassLoggers.containsKey(tag)) {
            return existingClassLoggers.get(tag);
        }
        Logd logd = new Logd(tag);
        existingClassLoggers.put(tag, logd);
        return logd;
    }

    public Logd(String tag) {
        this.tag = tag;
    }

    public boolean isEnabled() {
        return this.enabled || enableAll;
    }

    public void d(String format, Object... args) {
        if (isEnabled()) {
            sysLogHandler.log(3, this.tag, safeFormat(null, format, args));
        }
    }

    public void w(Throwable tr, String format, Object... args) {
        sysLogHandler.log(5, this.tag, safeFormat(tr, format, args));
    }

    public void w(String format, Object... args) {
        w(null, format, args);
    }

    public void e(Throwable tr, String format, Object... args) {
        sysLogHandler.log(6, this.tag, safeFormat(tr, format, args));
    }

    public void e(String format, Object... args) {
        e(null, format, args);
    }

    public void i(Throwable tr, String format, Object... args) {
        if (isEnabled()) {
            sysLogHandler.log(4, this.tag, safeFormat(tr, format, args));
        }
    }

    public void i(String format, Object... args) {
        i(null, format, args);
    }

    public void ii(Throwable tr, String format, Object... args) {
        sysLogHandler.log(4, this.tag, safeFormat(tr, format, args));
    }

    public void ii(String format, Object... args) {
        ii(null, format, args);
    }

    private static String safeFormat(Throwable optThrowable, String msg, Object... args) {
        if (msg != null && args != null && args.length != 0) {
            msg = String.format(msg, args);
        }
        if (msg == null) {
            msg = "";
        }
        if (optThrowable != null) {
            String stackTraceString = Log.getStackTraceString(optThrowable);
            StringBuilder sb = new StringBuilder(String.valueOf(msg).length() + 1 + String.valueOf(stackTraceString).length());
            sb.append(msg);
            sb.append("\n");
            sb.append(stackTraceString);
            return sb.toString();
        }
        return msg;
    }
}
