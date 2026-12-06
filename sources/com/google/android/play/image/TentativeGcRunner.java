package com.google.android.play.image;

import android.os.Build;
import android.os.Handler;
import android.os.HandlerThread;
import com.google.android.play.utils.config.PlayG;

/* loaded from: classes2.dex */
public class TentativeGcRunner {
    private int mAllocatedSinceLastRun;
    private boolean mEnabled;
    private Runnable mGcRunnable = new Runnable(this) { // from class: com.google.android.play.image.TentativeGcRunner.1
        @Override // java.lang.Runnable
        public void run() {
            System.gc();
        }
    };
    private Handler mHandler;
    private HandlerThread mHandlerThread;

    public TentativeGcRunner() {
        boolean z = true;
        z = (Build.VERSION.SDK_INT < 11 || Runtime.getRuntime().availableProcessors() <= 1 || !PlayG.tentativeGcRunnerEnabled.get().booleanValue()) ? false : false;
        this.mEnabled = z;
        if (z) {
            HandlerThread handlerThread = new HandlerThread("tentative-gc-runner", 10);
            this.mHandlerThread = handlerThread;
            handlerThread.start();
            this.mHandler = new Handler(this.mHandlerThread.getLooper());
        }
    }

    public void onAllocatingSoon(int size) {
        if (!this.mEnabled) {
            return;
        }
        int i = this.mAllocatedSinceLastRun + size;
        this.mAllocatedSinceLastRun = i;
        if (size > 81920 && i > 524288) {
            this.mHandler.post(this.mGcRunnable);
            this.mAllocatedSinceLastRun = 0;
        }
    }
}
