package com.google.android.music.utils.async2;

import android.content.Context;
import android.os.Build;
import android.os.SystemClock;
import com.google.android.music.Feature;
import com.google.android.music.log.Log;
import com.google.android.music.utils.MusicUtils;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes.dex */
public class TaskLogger {
    private final int mId;
    private final String mOrigin;
    private static AtomicInteger nextId = new AtomicInteger(0);
    private static boolean mIsMainProcess = true;

    /* loaded from: classes2.dex */
    public enum Verb {
        POSTED,
        STARTED,
        COMPLETED,
        CANCELLED,
        ERRORED
    }

    public static void initialize(Context context) {
        mIsMainProcess = MusicUtils.isMainProcess(context);
    }

    private TaskLogger(String extra) {
        if (Feature.get().isTracingAsyncTasks()) {
            String methodFromTrace = getMethodFromTrace();
            StringBuilder sb = new StringBuilder(String.valueOf(extra).length() + 1 + String.valueOf(methodFromTrace).length());
            sb.append(extra);
            sb.append(":");
            sb.append(methodFromTrace);
            this.mOrigin = sb.toString();
            this.mId = nextId.getAndIncrement();
            return;
        }
        this.mOrigin = null;
        this.mId = 0;
    }

    private String getMethodFromTrace() {
        StackTraceElement[] stackTrace = new Throwable().getStackTrace();
        for (int i = 0; i < stackTrace.length; i++) {
            String className = stackTrace[i].getClassName();
            String methodName = stackTrace[i].getMethodName();
            StringBuilder sb = new StringBuilder(String.valueOf(className).length() + 1 + String.valueOf(methodName).length());
            sb.append(className);
            sb.append(".");
            sb.append(methodName);
            String sb2 = sb.toString();
            if (!sb2.contains("utils.async2") && !sb2.contains("Runnable.<init>") && !sb2.contains("Callable.<init>") && !sb2.contains("FutureTask.<init>") && !sb2.contains("utils.MusicUtils.runAsync") && !sb2.contains("utils.MusicUtils.runOnUiThread") && !sb2.contains("async.AsyncWorkers.runAsync")) {
                return sb2;
            }
        }
        return "no_method";
    }

    private long getRelativeSystemTime() {
        if (Build.VERSION.SDK_INT >= 17) {
            return SystemClock.elapsedRealtimeNanos();
        }
        return TimeUnit.MILLISECONDS.toNanos(SystemClock.elapsedRealtime());
    }

    public void log(Verb verb) {
        if (Feature.get().isTracingAsyncTasks()) {
            long relativeSystemTime = getRelativeSystemTime();
            Log.i("TaskLogger", String.format("async-task-log [%d] on thread [%d] in proc [%s] started from [%s] %s at [%d]", Integer.valueOf(this.mId), Long.valueOf(Thread.currentThread().getId()), mIsMainProcess ? "main" : "ui", this.mOrigin, verb.name(), Long.valueOf(relativeSystemTime)));
        }
    }

    public static TaskLogger createLogger(String extra) {
        return new TaskLogger(extra);
    }

    public static TaskLogger createLogger() {
        return new TaskLogger("");
    }
}
