package com.google.android.wearable.datatransfer.internal;

import android.util.Log;
import java.lang.Thread;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes2.dex */
final class CustomThreadFactory implements ThreadFactory {
    private final String mBaseThreadName;
    private final AtomicInteger mThreadNumber = new AtomicInteger();

    public CustomThreadFactory(String baseThreadName) {
        this.mBaseThreadName = (String) Preconditions.checkNotNull(baseThreadName, "baseThreadName");
    }

    @Override // java.util.concurrent.ThreadFactory
    public Thread newThread(Runnable runnable) {
        String str = this.mBaseThreadName;
        int andIncrement = this.mThreadNumber.getAndIncrement();
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 12);
        sb.append(str);
        sb.append("-");
        sb.append(andIncrement);
        Thread thread = new Thread(runnable, sb.toString());
        thread.setUncaughtExceptionHandler(new Thread.UncaughtExceptionHandler(this) { // from class: com.google.android.wearable.datatransfer.internal.CustomThreadFactory.1
            @Override // java.lang.Thread.UncaughtExceptionHandler
            public void uncaughtException(Thread t, Throwable e) {
                String valueOf = String.valueOf(t.getName());
                Log.e("CustomThreadFactory", valueOf.length() != 0 ? "UNCAUGHT in thread ".concat(valueOf) : new String("UNCAUGHT in thread "), e);
            }
        });
        return thread;
    }
}
