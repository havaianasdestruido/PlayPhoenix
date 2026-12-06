package com.google.android.music.utils;

import android.content.Context;
import android.util.Log;
import java.lang.Thread;

/* loaded from: classes2.dex */
public class CrashSilentFeedbackHandler extends SilentFeedbackHandler implements Thread.UncaughtExceptionHandler {
    private final Thread.UncaughtExceptionHandler mPreviousUncaughtExceptionHandler;

    public CrashSilentFeedbackHandler(Context context, Thread.UncaughtExceptionHandler previousHandler) {
        super(context);
        this.mPreviousUncaughtExceptionHandler = previousHandler;
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public void uncaughtException(Thread t, Throwable e) {
        Thread.UncaughtExceptionHandler uncaughtExceptionHandler;
        try {
            try {
                reportException(e, FeedbackBucketType.CRASH, SilentFeedbackType.CRASH);
                uncaughtExceptionHandler = this.mPreviousUncaughtExceptionHandler;
                if (uncaughtExceptionHandler == null) {
                    return;
                }
            } catch (Exception e2) {
                Log.e("CrashSilentFeedback", "reportException failed", e2);
                uncaughtExceptionHandler = this.mPreviousUncaughtExceptionHandler;
                if (uncaughtExceptionHandler == null) {
                    return;
                }
            }
            uncaughtExceptionHandler.uncaughtException(t, e);
        } catch (Throwable th) {
            Thread.UncaughtExceptionHandler uncaughtExceptionHandler2 = this.mPreviousUncaughtExceptionHandler;
            if (uncaughtExceptionHandler2 != null) {
                uncaughtExceptionHandler2.uncaughtException(t, e);
            }
            throw th;
        }
    }
}
