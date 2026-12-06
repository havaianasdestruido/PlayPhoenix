package com.google.common.flogger.util;

/* loaded from: classes.dex */
public final class CallerFinder {
    private static final FastStackGetter stackGetter = FastStackGetter.createIfSupported();

    public static StackTraceElement findCallerOf(Class<?> cls, Throwable th, int i) {
        Checks.checkNotNull(cls, "target");
        Checks.checkNotNull(th, "throwable");
        if (i < 0) {
            throw new IllegalArgumentException(new StringBuilder(42).append("skip count cannot be negative: ").append(i).toString());
        }
        StackTraceElement[] stackTrace = stackGetter != null ? null : th.getStackTrace();
        boolean z = false;
        while (true) {
            try {
                FastStackGetter fastStackGetter = stackGetter;
                StackTraceElement stackTraceElement = fastStackGetter != null ? fastStackGetter.getStackTraceElement(th, i) : stackTrace[i];
                if (cls.getName().equals(stackTraceElement.getClassName())) {
                    z = true;
                } else if (z) {
                    return stackTraceElement;
                }
                i++;
            } catch (Exception e) {
                return null;
            }
        }
    }

    public static StackTraceElement[] getStackForCallerOf(Class<?> cls, Throwable th, int i, int i2) {
        StackTraceElement[] stackTrace;
        int length;
        Checks.checkNotNull(cls, "target");
        Checks.checkNotNull(th, "throwable");
        if (i > 0 || i == -1) {
            if (i2 >= 0) {
                FastStackGetter fastStackGetter = stackGetter;
                if (fastStackGetter != null) {
                    length = fastStackGetter.getStackTraceDepth(th);
                    stackTrace = null;
                } else {
                    stackTrace = th.getStackTrace();
                    length = stackTrace.length;
                }
                boolean z = false;
                while (i2 < length) {
                    FastStackGetter fastStackGetter2 = stackGetter;
                    StackTraceElement stackTraceElement = fastStackGetter2 != null ? fastStackGetter2.getStackTraceElement(th, i2) : stackTrace[i2];
                    if (cls.getName().equals(stackTraceElement.getClassName())) {
                        z = true;
                    } else if (z) {
                        int i3 = length - i2;
                        if (i <= 0 || i >= i3) {
                            i = i3;
                        }
                        StackTraceElement[] stackTraceElementArr = new StackTraceElement[i];
                        stackTraceElementArr[0] = stackTraceElement;
                        for (int i4 = 1; i4 < i; i4++) {
                            FastStackGetter fastStackGetter3 = stackGetter;
                            stackTraceElementArr[i4] = fastStackGetter3 != null ? fastStackGetter3.getStackTraceElement(th, i2 + i4) : stackTrace[i2 + i4];
                        }
                        return stackTraceElementArr;
                    }
                    i2++;
                }
                return new StackTraceElement[0];
            }
            throw new IllegalArgumentException(new StringBuilder(42).append("skip count cannot be negative: ").append(i2).toString());
        }
        throw new IllegalArgumentException(new StringBuilder(34).append("invalid maximum depth: ").append(i).toString());
    }
}
