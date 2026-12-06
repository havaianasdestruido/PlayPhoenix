package com.google.common.flogger.util;

/* loaded from: classes2.dex */
public final class CallerFinder {
    private static final FastStackGetter stackGetter = FastStackGetter.createIfSupported();

    public static StackTraceElement findCallerOf(Class<?> target, Throwable throwable, int skip) {
        StackTraceElement stackTraceElement;
        Checks.checkNotNull(target, "target");
        Checks.checkNotNull(throwable, "throwable");
        if (skip < 0) {
            StringBuilder sb = new StringBuilder(42);
            sb.append("skip count cannot be negative: ");
            sb.append(skip);
            throw new IllegalArgumentException(sb.toString());
        }
        StackTraceElement[] stackTrace = stackGetter != null ? null : throwable.getStackTrace();
        boolean z = false;
        while (true) {
            try {
                if (stackGetter != null) {
                    stackTraceElement = stackGetter.getStackTraceElement(throwable, skip);
                } else {
                    stackTraceElement = stackTrace[skip];
                }
                if (target.getName().equals(stackTraceElement.getClassName())) {
                    z = true;
                } else if (z) {
                    return stackTraceElement;
                }
                skip++;
            } catch (Exception e) {
                return null;
            }
        }
    }

    public static StackTraceElement[] getStackForCallerOf(Class<?> target, Throwable throwable, int maxDepth) {
        StackTraceElement[] stackTrace;
        int length;
        StackTraceElement stackTraceElement;
        Checks.checkNotNull(target, "target");
        Checks.checkNotNull(throwable, "throwable");
        if (maxDepth <= 0 && maxDepth != -1) {
            StringBuilder sb = new StringBuilder(34);
            sb.append("invalid maximum depth: ");
            sb.append(maxDepth);
            throw new IllegalArgumentException(sb.toString());
        }
        FastStackGetter fastStackGetter = stackGetter;
        if (fastStackGetter != null) {
            stackTrace = null;
            length = fastStackGetter.getStackTraceDepth(throwable);
        } else {
            stackTrace = throwable.getStackTrace();
            length = stackTrace.length;
        }
        boolean z = false;
        for (int i = 0; i < length; i++) {
            FastStackGetter fastStackGetter2 = stackGetter;
            StackTraceElement stackTraceElement2 = fastStackGetter2 != null ? fastStackGetter2.getStackTraceElement(throwable, i) : stackTrace[i];
            if (target.getName().equals(stackTraceElement2.getClassName())) {
                z = true;
            } else if (z) {
                int i2 = length - i;
                if (maxDepth > 0 && maxDepth < i2) {
                    i2 = maxDepth;
                }
                StackTraceElement[] stackTraceElementArr = new StackTraceElement[i2];
                stackTraceElementArr[0] = stackTraceElement2;
                for (int i3 = 1; i3 < i2; i3++) {
                    FastStackGetter fastStackGetter3 = stackGetter;
                    if (fastStackGetter3 != null) {
                        stackTraceElement = fastStackGetter3.getStackTraceElement(throwable, i + i3);
                    } else {
                        stackTraceElement = stackTrace[i + i3];
                    }
                    stackTraceElementArr[i3] = stackTraceElement;
                }
                return stackTraceElementArr;
            }
        }
        return new StackTraceElement[0];
    }
}
