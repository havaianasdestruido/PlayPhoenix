package com.google.android.music.utils.async;

import com.google.android.music.utils.ArrayUtils;
import com.google.android.music.utils.DebugUtils;

/* loaded from: classes2.dex */
public class CallerTracker {
    private static final boolean CALLER_TRACKING_ENABLED = DebugUtils.isLoggable(DebugUtils.MusicTag.ASYNC);
    private final Throwable mCalledFrom;

    public CallerTracker() {
        this.mCalledFrom = CALLER_TRACKING_ENABLED ? new Throwable() : null;
    }

    public void reThrowExceptionWithCallerStackTrack(Exception exception) {
        if (this.mCalledFrom != null) {
            exception.setStackTrace((StackTraceElement[]) ArrayUtils.combine(exception.getStackTrace(), this.mCalledFrom.getStackTrace()));
        }
        throw new RuntimeException(exception.getMessage(), exception);
    }
}
