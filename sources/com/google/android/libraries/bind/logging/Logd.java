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

    public Logd(String str) {
        this.tag = str;
    }

    public static Logd get(Class<?> cls) {
        return get(cls.getSimpleName());
    }

    public static Logd get(String str) {
        if (existingClassLoggers.containsKey(str)) {
            return existingClassLoggers.get(str);
        }
        Logd logd = new Logd(str);
        existingClassLoggers.put(str, logd);
        return logd;
    }

    private static String safeFormat(Throwable th, String str, Object... objArr) {
        if (str != null && objArr != null && objArr.length != 0) {
            str = String.format(str, objArr);
        }
        if (str == null) {
            str = "";
        }
        if (th != null) {
            String stackTraceString = Log.getStackTraceString(th);
            return new StringBuilder(String.valueOf(str).length() + 1 + String.valueOf(stackTraceString).length()).append(str).append("\n").append(stackTraceString).toString();
        }
        return str;
    }

    public void d(String str, Object... objArr) {
        if (isEnabled()) {
            sysLogHandler.log(3, this.tag, safeFormat(null, str, objArr));
        }
    }

    public void e(String str, Object... objArr) {
        e(null, str, objArr);
    }

    public void e(Throwable th, String str, Object... objArr) {
        sysLogHandler.log(6, this.tag, safeFormat(th, str, objArr));
    }

    public void i(String str, Object... objArr) {
        i(null, str, objArr);
    }

    public void i(Throwable th, String str, Object... objArr) {
        if (isEnabled()) {
            sysLogHandler.log(4, this.tag, safeFormat(th, str, objArr));
        }
    }

    public void ii(String str, Object... objArr) {
        ii(null, str, objArr);
    }

    public void ii(Throwable th, String str, Object... objArr) {
        sysLogHandler.log(4, this.tag, safeFormat(th, str, objArr));
    }

    public boolean isEnabled() {
        return this.enabled || enableAll;
    }

    public void w(String str, Object... objArr) {
        w(null, str, objArr);
    }

    public void w(Throwable th, String str, Object... objArr) {
        sysLogHandler.log(5, this.tag, safeFormat(th, str, objArr));
    }
}
