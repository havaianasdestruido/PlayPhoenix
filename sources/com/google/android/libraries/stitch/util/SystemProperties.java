package com.google.android.libraries.stitch.util;

import android.util.Log;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import java.lang.reflect.Method;

/* loaded from: classes.dex */
public final class SystemProperties {
    private static final Method sGetIntMethod;
    private static final Method sGetLongMethod;
    private static final Method sGetStringMethod;

    static {
        Method method;
        Method method2;
        Class<?> cls;
        Method method3 = null;
        try {
            cls = Class.forName("android.os.SystemProperties");
            method = cls.getMethod("get", String.class, String.class);
        } catch (Exception e) {
            e = e;
            method = null;
            method2 = null;
        } catch (Throwable th) {
            th = th;
            method = null;
            method2 = null;
        }
        try {
            method2 = cls.getMethod("getInt", String.class, Integer.TYPE);
        } catch (Exception e2) {
            e = e2;
            method2 = null;
        } catch (Throwable th2) {
            th = th2;
            method2 = null;
            sGetStringMethod = method;
            sGetIntMethod = method2;
            sGetLongMethod = null;
            throw th;
        }
        try {
            try {
                method3 = cls.getMethod("getLong", String.class, Long.TYPE);
            } catch (Throwable th3) {
                th = th3;
                sGetStringMethod = method;
                sGetIntMethod = method2;
                sGetLongMethod = null;
                throw th;
            }
        } catch (Exception e3) {
            e = e3;
            ThrowableExtension.printStackTrace(e);
            sGetStringMethod = method;
            sGetIntMethod = method2;
            sGetLongMethod = method3;
        }
        sGetStringMethod = method;
        sGetIntMethod = method2;
        sGetLongMethod = method3;
    }

    public static String getString(String key, String defaultValue) {
        try {
            String str = (String) sGetStringMethod.invoke(null, key, defaultValue);
            if (defaultValue == null) {
                if ("".equals(str)) {
                    return null;
                }
            }
            return str;
        } catch (Exception e) {
            Log.e("SystemProperties", "get error", e);
            return defaultValue;
        }
    }
}
