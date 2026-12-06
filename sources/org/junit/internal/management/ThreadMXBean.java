package org.junit.internal.management;

/* loaded from: classes2.dex */
public interface ThreadMXBean {
    long getThreadCpuTime(long id);

    boolean isThreadCpuTimeSupported();
}
