package com.google.android.libraries.performance.primes.leak;

import com.google.android.libraries.performance.primes.PrimesLog;
import com.google.android.libraries.performance.primes.leak.LeakWatcherThread;
import com.google.android.libraries.stitch.util.Preconditions;
import java.io.File;

/* loaded from: classes.dex */
public class LeakWatcher {
    private LeakListener leakListener;
    private LeakWatcherThread leakWatcherThread;
    private final LeakWatcherThread.LeakWatcherThreadFactory leakWatcherThreadFactory;
    private boolean started;

    public LeakWatcher(boolean quantifyLeakSizeEnabled) {
        this(new LeakWatcherThread.LeakWatcherThreadFactory(quantifyLeakSizeEnabled));
    }

    LeakWatcher(LeakWatcherThread.LeakWatcherThreadFactory leakWatcherThreadFactory) {
        this.started = false;
        this.leakWatcherThreadFactory = (LeakWatcherThread.LeakWatcherThreadFactory) Preconditions.checkNotNull(leakWatcherThreadFactory);
    }

    public void setLeakListener(LeakListener leakListener) {
        this.leakListener = leakListener;
    }

    public synchronized void watch(Object object, String name) {
        if (this.started) {
            if (this.leakWatcherThread == null) {
                LeakWatcherThread newInstance = this.leakWatcherThreadFactory.newInstance(this.leakListener);
                this.leakWatcherThread = newInstance;
                newInstance.start();
                PrimesLog.d("LeakWatcher", "Starting leak watcher thread.", new Object[0]);
            }
            this.leakWatcherThread.watch(object, name);
        }
    }

    public synchronized void start() {
        this.started = true;
    }

    public synchronized void stop() {
        if (this.started) {
            this.started = false;
            if (this.leakWatcherThread != null) {
                this.leakWatcherThread.interrupt();
                this.leakWatcherThread = null;
            }
            PrimesLog.d("LeakWatcher", "Stopping leak watcher thread.", new Object[0]);
        }
    }

    public boolean scheduleHeapDumpAndAnalysis(File hprofFile) {
        LeakWatcherThread leakWatcherThread = this.leakWatcherThread;
        if (leakWatcherThread != null) {
            return leakWatcherThread.scheduleHeapDumpAndAnalysis(hprofFile);
        }
        return false;
    }
}
