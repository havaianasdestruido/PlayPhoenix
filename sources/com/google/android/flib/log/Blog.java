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

    public static String i(String tag, String format, Object... args) {
        String buildMessage = buildMessage(format, args);
        Log.i(tag, buildMessage);
        return buildMessage;
    }

    public static String v(String tag, String format, Object... args) {
        if (!Log.isLoggable(tag, 2)) {
            return null;
        }
        String buildMessage = buildMessage(format, args);
        Log.v(tag, buildMessage);
        return buildMessage;
    }

    public static String d(String tag, String format, Object... args) {
        if (!Log.isLoggable(tag, 3)) {
            return null;
        }
        String buildMessage = buildMessage(format, args);
        Log.d(tag, buildMessage);
        return buildMessage;
    }

    public static String w(String tag, String format, Object... args) {
        String buildMessage = buildMessage(format, args);
        Log.w(tag, buildMessage);
        return buildMessage;
    }

    public static String e(String tag, String format, Object... args) {
        String buildMessage = buildMessage(format, args);
        Log.e(tag, buildMessage);
        return buildMessage;
    }

    public static String wtf(String tag, String format, Object... args) {
        String buildMessage = buildMessage(format, args);
        if (crashOnWtf) {
            throw new WhatATerribleException(buildMessage);
        }
        Log.wtf(tag, buildMessage, new WhatATerribleException());
        return buildMessage;
    }

    public static String wtf(String tag, Throwable tr, String format, Object... args) {
        String buildMessage = buildMessage(format, args);
        if (crashOnWtf) {
            throw new WhatATerribleException(buildMessage, tr);
        }
        Log.wtf(tag, buildMessage, new WhatATerribleException(tr));
        return buildMessage;
    }

    private static String buildMessage(String format, Object... args) {
        String str;
        if (args != null) {
            try {
                if (args.length != 0) {
                    format = String.format(Locale.US, format, args);
                }
            } catch (IllegalFormatException e) {
                String arrays = Arrays.toString(args);
                wtf("Blog", e, "msg: \"%s\" args: %s", format, arrays);
                StringBuilder sb = new StringBuilder(String.valueOf(format).length() + 1 + String.valueOf(arrays).length());
                sb.append(format);
                sb.append(" ");
                sb.append(arrays);
                format = sb.toString();
            }
        }
        StackTraceElement[] stackTrace = new Throwable().fillInStackTrace().getStackTrace();
        int i = 2;
        while (true) {
            if (i >= stackTrace.length) {
                str = "<unknown>";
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
                StringBuilder sb2 = new StringBuilder(String.valueOf(className).length() + 1 + String.valueOf(methodName).length());
                sb2.append(className);
                sb2.append(".");
                sb2.append(methodName);
                str = sb2.toString();
                if (showLineNumber) {
                    String valueOf = String.valueOf(str);
                    int lineNumber = stackTraceElement.getLineNumber();
                    StringBuilder sb3 = new StringBuilder(String.valueOf(valueOf).length() + 13);
                    sb3.append(valueOf);
                    sb3.append("(");
                    sb3.append(lineNumber);
                    sb3.append(")");
                    str = sb3.toString();
                }
            }
        }
        return String.format(Locale.US, "[%d] %s: %s", Long.valueOf(Thread.currentThread().getId()), str, format);
    }
}
