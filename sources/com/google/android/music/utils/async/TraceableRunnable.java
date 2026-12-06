package com.google.android.music.utils.async;

/* loaded from: classes2.dex */
public class TraceableRunnable extends LoggedRunnable {
    private final CallerTracker mCallerTracker = new CallerTracker();
    private final Runnable mOrigRunnable;

    public TraceableRunnable(Runnable origRunnable) {
        this.mOrigRunnable = origRunnable;
    }

    @Override // com.google.android.music.utils.async.LoggedRunnable
    public void runLogged() {
        try {
            this.mOrigRunnable.run();
        } catch (Exception e) {
            this.mCallerTracker.reThrowExceptionWithCallerStackTrack(e);
        }
    }
}
