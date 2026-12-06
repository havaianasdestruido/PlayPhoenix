package com.google.android.music.utils.async;

import android.os.Handler;

/* loaded from: classes2.dex */
public class CallbackRunnable implements Runnable {
    private final CallerTracker mCallerTracker = new CallerTracker();
    private final Handler mCompletionThread;
    private final AsyncRunner mRunnable;

    public CallbackRunnable(Handler completionThread, AsyncRunner runnable) {
        this.mCompletionThread = completionThread;
        this.mRunnable = runnable;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            this.mRunnable.backgroundTask();
        } catch (Exception e) {
            this.mCallerTracker.reThrowExceptionWithCallerStackTrack(e);
        }
        this.mCompletionThread.post(new Runnable() { // from class: com.google.android.music.utils.async.CallbackRunnable.1
            @Override // java.lang.Runnable
            public void run() {
                try {
                    CallbackRunnable.this.mRunnable.taskCompleted();
                } catch (Exception e2) {
                    CallbackRunnable.this.mCallerTracker.reThrowExceptionWithCallerStackTrack(e2);
                }
            }
        });
    }
}
