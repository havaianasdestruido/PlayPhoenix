package com.google.android.libraries.performance.primes.metriccapture;

import android.content.Context;
import android.os.Process;
import logs.proto.wireless.performance.mobile.ProcessProto;

/* loaded from: classes.dex */
public final class ProcessStatsCapture {
    public static ProcessProto.AndroidProcessStats getAndroidProcessStats(Context appContext) {
        return getAndroidProcessStats(null, appContext);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static ProcessProto.AndroidProcessStats getAndroidProcessStats(String processName, Context appContext) {
        ProcessProto.AndroidProcessStats.Builder threadCount = ProcessProto.AndroidProcessStats.newBuilder().setProcessElapsedTimeMs(Process.getElapsedCpuTime()).setIsInForeground(ProcessStats.isAppInForeground(appContext)).setThreadCount(Thread.activeCount());
        if (processName != null) {
            threadCount.setProcessName(processName);
        }
        return threadCount.build();
    }
}
