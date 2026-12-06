package com.google.apps.tiktok.tracing;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes2.dex */
public interface Trace extends RootTrace {
    void addCpuTimeMs(int cpuTimeMs);

    String getName();

    Trace getParent();

    boolean supportsCpuTime();
}
