package com.google.android.gms.internal;

import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes.dex */
public class zzabw implements ThreadFactory {
    private final int mPriority;
    private final String zzaVk;
    private final AtomicInteger zzaVl;
    private final ThreadFactory zzaVm;

    public zzabw(String str) {
        this(str, 0);
    }

    public zzabw(String str, int i) {
        this.zzaVl = new AtomicInteger();
        this.zzaVm = Executors.defaultThreadFactory();
        this.zzaVk = (String) com.google.android.gms.common.internal.zzac.zzb(str, "Name must not be null");
        this.mPriority = i;
    }

    @Override // java.util.concurrent.ThreadFactory
    public Thread newThread(Runnable runnable) {
        Thread newThread = this.zzaVm.newThread(new zzabx(runnable, this.mPriority));
        String str = this.zzaVk;
        int andIncrement = this.zzaVl.getAndIncrement();
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 13);
        sb.append(str);
        sb.append("[");
        sb.append(andIncrement);
        sb.append("]");
        newThread.setName(sb.toString());
        return newThread;
    }
}
