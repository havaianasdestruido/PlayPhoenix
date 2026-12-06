package com.google.android.libraries.performance.primes;

import android.app.Application;

/* loaded from: classes.dex */
public class AppLifecycleMonitor {
    private static volatile AppLifecycleMonitor instance;
    final AppLifecycleTracker tracker = new AppLifecycleTracker();

    public static AppLifecycleMonitor getInstance(Application application) {
        if (instance == null) {
            synchronized (AppLifecycleMonitor.class) {
                if (instance == null) {
                    instance = newInstance(application);
                }
            }
        }
        return instance;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void shutdownInstance(Application application) {
        synchronized (AppLifecycleMonitor.class) {
            if (instance != null) {
                instance.detachFromApp(application);
                instance = null;
            }
        }
    }

    static AppLifecycleMonitor newInstance(Application application) {
        AppLifecycleMonitor appLifecycleMonitor = new AppLifecycleMonitor();
        appLifecycleMonitor.attachToApp(application);
        return appLifecycleMonitor;
    }

    private AppLifecycleMonitor() {
    }

    private void attachToApp(Application application) {
        this.tracker.attachToApp(application);
    }

    private void detachFromApp(Application application) {
        this.tracker.detachFromApp(application);
    }

    public void register(AppLifecycleListener listener) {
        this.tracker.register(listener);
    }

    public void unregister(AppLifecycleListener listener) {
        this.tracker.unregister(listener);
    }

    public int getActivityResumedCount() {
        return this.tracker.getActivityResumedCount();
    }
}
