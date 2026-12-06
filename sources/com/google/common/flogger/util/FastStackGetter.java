package com.google.common.flogger.util;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* loaded from: classes2.dex */
final class FastStackGetter {
    private final Method getDepthMethod;
    private final Method getElementMethod;
    private final Object javaLangAccess;

    public static FastStackGetter createIfSupported() {
        try {
            Object invoke = Class.forName("sun.misc.SharedSecrets").getMethod("getJavaLangAccess", new Class[0]).invoke(null, new Object[0]);
            Method method = Class.forName("sun.misc.JavaLangAccess").getMethod("getStackTraceElement", Throwable.class, Integer.TYPE);
            Method method2 = Class.forName("sun.misc.JavaLangAccess").getMethod("getStackTraceDepth", Throwable.class);
            StackTraceElement stackTraceElement = (StackTraceElement) method.invoke(invoke, new Throwable(), 0);
            ((Integer) method2.invoke(invoke, new Throwable())).intValue();
            return new FastStackGetter(invoke, method, method2);
        } catch (ThreadDeath e) {
            throw e;
        } catch (Throwable th) {
            return null;
        }
    }

    private FastStackGetter(Object javaLangAccess, Method getElementMethod, Method getDepthMethod) {
        this.javaLangAccess = javaLangAccess;
        this.getElementMethod = getElementMethod;
        this.getDepthMethod = getDepthMethod;
    }

    public StackTraceElement getStackTraceElement(Throwable throwable, int n) {
        try {
            return (StackTraceElement) this.getElementMethod.invoke(this.javaLangAccess, throwable, Integer.valueOf(n));
        } catch (IllegalAccessException e) {
            throw new AssertionError(e);
        } catch (InvocationTargetException e2) {
            if (e2.getCause() instanceof RuntimeException) {
                throw ((RuntimeException) e2.getCause());
            }
            if (e2.getCause() instanceof Error) {
                throw ((Error) e2.getCause());
            }
            throw new RuntimeException(e2.getCause());
        }
    }

    public int getStackTraceDepth(Throwable throwable) {
        try {
            return ((Integer) this.getDepthMethod.invoke(this.javaLangAccess, throwable)).intValue();
        } catch (IllegalAccessException e) {
            throw new AssertionError(e);
        } catch (InvocationTargetException e2) {
            if (e2.getCause() instanceof RuntimeException) {
                throw ((RuntimeException) e2.getCause());
            }
            if (e2.getCause() instanceof Error) {
                throw ((Error) e2.getCause());
            }
            throw new RuntimeException(e2.getCause());
        }
    }
}
