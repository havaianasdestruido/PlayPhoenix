package com.google.android.libraries.bind.util;

import android.content.Context;
import android.content.res.Resources;

/* loaded from: classes.dex */
public class Util {
    private static Context appContext;
    private static int memoryClass = -1;

    public static String getResourceName(int resId) {
        Context context = appContext;
        if (context != null) {
            try {
                return context.getResources().getResourceEntryName(resId);
            } catch (Resources.NotFoundException e) {
            }
        }
        return Integer.toString(resId);
    }

    public static void checkPrecondition(boolean state) {
        if (!state) {
            throw new IllegalStateException();
        }
    }

    public static void checkPrecondition(boolean state, String message) {
        if (!state) {
            throw new IllegalStateException(message);
        }
    }

    public static boolean objectsEqual(Object a2, Object b) {
        return a2 == null ? b == null : a2.equals(b);
    }

    public static int hashCode(Object... objects) {
        int hashCode;
        if (objects == null) {
            return 0;
        }
        int i = 1;
        for (Object obj : objects) {
            if (obj == null) {
                hashCode = 0;
            } else {
                hashCode = obj.hashCode();
            }
            i = (i * 31) + hashCode;
        }
        return i;
    }
}
