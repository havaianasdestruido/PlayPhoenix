package com.google.android.music.lifecycle;

import android.support.multidex.MultiDexApplication;

/* loaded from: classes.dex */
public abstract class LifecycleLoggedMultiDexApplication extends MultiDexApplication implements LifecycleLoggable {
    @Override // android.app.Application
    public void onCreate() {
        super.onCreate();
        logLifecycleEvent("Application created");
    }

    @Override // android.app.Application
    public void onTerminate() {
        logLifecycleEvent("Application terminated");
        super.onTerminate();
    }

    public void logLifecycleEvent(String event) {
        LifecycleLogHelper.logMessage(this, event);
    }
}
