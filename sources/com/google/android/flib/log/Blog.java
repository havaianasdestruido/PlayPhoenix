package com.google.android.flib.log;

import android.util.Log;
import java.util.Arrays;
import java.util.IllegalFormatException;
import java.util.Locale;

/* loaded from: classes.dex */
public final class Blog {
    private static final String BLOG_CLASS_NAME = Blog.class.getName();
    private static boolean showFullClassName = false;
    private static boolean showLineNumber = false;
    private static boolean crashOnWtf = false;

    private Blog() {
    }

    private static String buildMessage(String str, Object... objArr) {
        String str2;
        if (objArr != null) {
            try {
                if (objArr.length != 0) {
                    str = String.format(Locale.US, str, objArr);
                }
            } catch (IllegalFormatException e) {
                String arrays = Arrays.toString(objArr);
                wtf("Blog", e, "msg: \"%s\" args: %s", str, arrays);
                str = new StringBuilder(String.valueOf(str).length() + 1 + String.valueOf(arrays).length()).append(str).append(" ").append(arrays).toString();
            }
        }
        StackTraceElement[] stackTrace = new Throwable().fillInStackTrace().getStackTrace();
        int i = 2;
        while (true) {
            if (i >= stackTrace.length) {
                str2 = "<unknown>";
                break;
            }
            StackTraceElement stackTraceElement = stackTrace[i];
            String className = stackTraceElement.getClassName();
            if (className.equals(BLOG_CLASS_NAME) || className.endsWith("Log")) {
                i++;
            } else {
                if (!showFullClassName) {
                    className = className.substring(className.lastIndexOf(46) + 1);
                }
                String methodName = stackTraceElement.getMethodName();
                str2 = new StringBuilder(String.valueOf(className).length() + 1 + String.valueOf(methodName).length()).append(className).append(".").append(methodName).toString();
                if (showLineNumber) {
                    String valueOf = String.valueOf(str2);
                    str2 = new StringBuilder(String.valueOf(valueOf).length() + 13).append(valueOf).append("(").append(stackTraceElement.getLineNumber()).append(")").toString();
                }
            }
        }
        return String.format(Locale.US, "[%d] %s: %s", Long.valueOf(Thread.currentThread().getId()), str2, str);
    }

    public static String wtf(String str, String str2, Object... objArr) {
        String buildMessage = buildMessage(str2, objArr);
        if (crashOnWtf) {
            throw new WhatATerribleException(buildMessage);
        }
        Log.wtf(str, buildMessage, new WhatATerribleException());
        return buildMessage;
    }

    public static String wtf(String str, Throwable th, String str2, Object... objArr) {
        String buildMessage = buildMessage(str2, objArr);
        if (crashOnWtf) {
            throw new WhatATerribleException(buildMessage, th);
        }
        Log.wtf(str, buildMessage, new WhatATerribleException(th));
        return buildMessage;
    }
}
