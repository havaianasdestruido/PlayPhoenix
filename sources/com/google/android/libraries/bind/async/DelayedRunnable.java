package com.google.android.libraries.bind.async;

import android.os.Handler;
import android.os.SystemClock;
import com.google.android.libraries.bind.util.Provider;

/* loaded from: classes.dex */
public final class DelayedRunnable {
    private final Runnable baseRunnable;
    private final Provider<Handler> handlerProvider;
    private final Object lock;
    private long originallyScheduledTime = -1;
    private long scheduledTime = -1;
    private final Runnable wrapperRunnable;

    public DelayedRunnable(final Handler handler, Runnable runnable) {
        this.baseRunnable = runnable;
        this.handlerProvider = new Provider(handler) { // from class: com.google.android.libraries.bind.async.DelayedRunnable$$Lambda$0
            private final Handler arg$1;

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.arg$1 = handler;
            }

            @Override // com.google.android.libraries.bind.util.Provider
            public Object get() {
                return DelayedRunnable.lambda$new$0$DelayedRunnable(this.arg$1);
            }
        };
        Runnable wrapperRunnable = getWrapperRunnable();
        this.wrapperRunnable = wrapperRunnable;
        this.lock = wrapperRunnable;
    }

    private long adjustScheduledExecutionTimeForMax(long j, long j2) {
        long j3 = this.originallyScheduledTime;
        return j - j3 > j2 ? Math.max(j3 + j2, SystemClock.uptimeMillis() + 32) : j;
    }

    private Runnable getWrapperRunnable() {
        return new Runnable(this) { // from class: com.google.android.libraries.bind.async.DelayedRunnable$$Lambda$1
            private final DelayedRunnable arg$1;

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.arg$1 = this;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.arg$1.lambda$getWrapperRunnable$1$DelayedRunnable();
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ Handler lambda$new$0$DelayedRunnable(Handler handler) {
        return handler;
    }

    private void rescheduleAtTime(long j) {
        if (this.originallyScheduledTime == -1) {
            this.originallyScheduledTime = SystemClock.uptimeMillis();
        }
        this.scheduledTime = j;
        Handler handler = this.handlerProvider.get();
        if (handler != null) {
            handler.removeCallbacks(this.wrapperRunnable);
            if (handler.postAtTime(this.wrapperRunnable, this.scheduledTime)) {
                return;
            }
            unschedule();
        }
    }

    private void unschedule() {
        this.originallyScheduledTime = -1L;
        this.scheduledTime = -1L;
    }

    public boolean isScheduled() {
        boolean z;
        synchronized (this.lock) {
            z = this.scheduledTime > 0;
        }
        return z;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void lambda$getWrapperRunnable$1$DelayedRunnable() {
        synchronized (this.lock) {
            unschedule();
        }
        this.baseRunnable.run();
    }

    public boolean postDelayed(long j, int i) {
        return postDelayed(j, -1L, i);
    }

    public boolean postDelayed(long j, long j2, int i) {
        long uptimeMillis = SystemClock.uptimeMillis() + j;
        synchronized (this.lock) {
            if (!isScheduled()) {
                rescheduleAtTime(uptimeMillis);
                return false;
            }
            if (i == 4 || ((i == 0 && uptimeMillis < this.scheduledTime) || ((i == 1 || i == 2) && uptimeMillis > this.scheduledTime))) {
                if (i == 2) {
                    uptimeMillis = adjustScheduledExecutionTimeForMax(uptimeMillis, j2);
                }
                rescheduleAtTime(uptimeMillis);
            }
            return true;
        }
    }
}
