package com.google.android.libraries.performance.primes;

import java.lang.Thread;

/* loaded from: classes.dex */
interface PrimesApi {
    void shutdown();

    void startMemoryMonitor();

    Thread.UncaughtExceptionHandler wrapCrashReportingIntoUncaughtExceptionHandler(Thread.UncaughtExceptionHandler handler);
}
