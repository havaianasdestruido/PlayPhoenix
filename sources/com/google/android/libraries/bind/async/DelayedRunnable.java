package com.google.android.libraries.bind.async;

import android.os.Handler;
import android.os.SystemClock;

/* loaded from: classes.dex */
public class DelayedRunnable {
    private final Runnable baseRunnable;
    private final Handler handler;
    private final Object lock;
    private long scheduledTime;
    private final Runnable wrapperRunnable;

    public DelayedRunnable(Handler handler, Runnable runnable) {
        this.baseRunnable = runnable;
        this.handler = handler;
        Runnable runnable2 = new Runnable() { // from class: com.google.android.libraries.bind.async.DelayedRunnable.1
            @Override // java.lang.Runnable
            public void run() {
                synchronized (DelayedRunnable.this.lock) {
                    DelayedRunnable.this.unschedule();
                }
                DelayedRunnable.this.baseRunnable.run();
            }
        };
        this.wrapperRunnable = runnable2;
        this.lock = runnable2;
        unschedule();
    }

    public boolean postDelayed(long delayMillis, int runMode) {
        long uptimeMillis = SystemClock.uptimeMillis() + delayMillis;
        synchronized (this.lock) {
            if (!isScheduled()) {
                rescheduleAtTime(uptimeMillis);
                return false;
            }
            if (runMode == 3 || ((runMode == 0 && uptimeMillis < this.scheduledTime) || (runMode == 1 && uptimeMillis > this.scheduledTime))) {
                rescheduleAtTime(uptimeMillis);
            }
            return true;
        }
    }

    public boolean isScheduled() {
        boolean z;
        synchronized (this.lock) {
            z = this.scheduledTime > 0;
        }
        return z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void unschedule() {
        this.scheduledTime = -1L;
    }

    private void rescheduleAtTime(long uptimeMillis) {
        this.scheduledTime = uptimeMillis;
        this.handler.removeCallbacks(this.wrapperRunnable);
        if (!this.handler.postAtTime(this.wrapperRunnable, this.scheduledTime)) {
            unschedule();
        }
    }
}
