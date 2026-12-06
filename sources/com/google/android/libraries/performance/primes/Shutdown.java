package com.google.android.libraries.performance.primes;

import android.content.Context;
import android.content.SharedPreferences;
import com.google.android.libraries.stitch.util.Preconditions;
import com.google.common.base.Supplier;
import com.google.common.util.concurrent.ListeningScheduledExecutorService;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public abstract class Shutdown {
    final List<ShutdownListener> listeners = new ArrayList();
    private volatile boolean shutdown;

    public abstract void init(Context context, Supplier<SharedPreferences> sharedPrefsSupplier, Supplier<ListeningScheduledExecutorService> executorServiceSupplier);

    public final boolean isShutdown() {
        return this.shutdown;
    }

    public final synchronized void shutdown() {
        if (!this.shutdown) {
            this.shutdown = true;
            PrimesLog.d("PrimesShutdown", "Shutdown ...", new Object[0]);
            synchronized (this.listeners) {
                for (ShutdownListener shutdownListener : this.listeners) {
                    try {
                        shutdownListener.onShutdown();
                    } catch (RuntimeException e) {
                        PrimesLog.d("PrimesShutdown", "ShutdownListener crashed", e, new Object[0]);
                    }
                }
                this.listeners.clear();
                PrimesLog.d("PrimesShutdown", "All ShutdownListeners notified.", new Object[0]);
            }
        }
    }

    public final void updateShutdownFlag(Supplier<Boolean> shutdownFlag) {
        if (!isShutdown() && shutdownFlag.get().booleanValue()) {
            shutdown();
        }
    }

    public final boolean registerShutdownListener(ShutdownListener listener) {
        synchronized (this.listeners) {
            if (!isShutdown()) {
                this.listeners.add((ShutdownListener) Preconditions.checkNotNull(listener));
                return true;
            }
            return false;
        }
    }
}
