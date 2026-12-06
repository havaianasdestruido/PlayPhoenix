package org.junit.internal.management;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import org.junit.internal.Classes;

/* loaded from: classes2.dex */
final class ReflectiveThreadMXBean implements ThreadMXBean {
    private final Object threadMxBean;

    /* loaded from: classes2.dex */
    private static final class Holder {
        static final Method getThreadCpuTimeMethod;
        static final Method isThreadCpuTimeSupportedMethod;

        static {
            Method method;
            Method method2 = null;
            try {
                Class<?> cls = Classes.getClass("java.lang.management.ThreadMXBean");
                method = cls.getMethod("getThreadCpuTime", Long.TYPE);
                try {
                    method2 = cls.getMethod("isThreadCpuTimeSupported", new Class[0]);
                } catch (ClassNotFoundException e) {
                } catch (NoSuchMethodException e2) {
                } catch (SecurityException e3) {
                }
            } catch (ClassNotFoundException e4) {
                method = null;
            } catch (NoSuchMethodException e5) {
                method = null;
            } catch (SecurityException e6) {
                method = null;
            }
            getThreadCpuTimeMethod = method;
            isThreadCpuTimeSupportedMethod = method2;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public ReflectiveThreadMXBean(Object threadMxBean) {
        this.threadMxBean = threadMxBean;
    }

    @Override // org.junit.internal.management.ThreadMXBean
    public long getThreadCpuTime(long id) {
        if (Holder.getThreadCpuTimeMethod != null) {
            try {
                return ((Long) Holder.getThreadCpuTimeMethod.invoke(this.threadMxBean, Long.valueOf(id))).longValue();
            } catch (ClassCastException | IllegalAccessException | IllegalArgumentException | InvocationTargetException e) {
                throw new UnsupportedOperationException("Unable to access ThreadMXBean", e);
            }
        }
        throw new UnsupportedOperationException("Unable to access ThreadMXBean");
    }

    @Override // org.junit.internal.management.ThreadMXBean
    public boolean isThreadCpuTimeSupported() {
        if (Holder.isThreadCpuTimeSupportedMethod != null) {
            try {
                return ((Boolean) Holder.isThreadCpuTimeSupportedMethod.invoke(this.threadMxBean, new Object[0])).booleanValue();
            } catch (ClassCastException e) {
            } catch (IllegalAccessException e2) {
            } catch (IllegalArgumentException e3) {
            } catch (InvocationTargetException e4) {
            }
        }
        return false;
    }
}
