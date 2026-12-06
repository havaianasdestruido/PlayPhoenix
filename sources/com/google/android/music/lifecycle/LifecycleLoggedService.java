package com.google.android.music.lifecycle;

import android.app.Service;
import android.content.Intent;

/* loaded from: classes2.dex */
public abstract class LifecycleLoggedService extends Service implements LifecycleLoggable {
    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        logLifecycleEvent("Service created");
    }

    @Override // android.app.Service
    public void onStart(Intent intent, int startId) {
        super.onStart(intent, startId);
        logLifecycleEvent(String.format("Service started with intent %s", intent));
    }

    @Override // android.app.Service
    public void onDestroy() {
        logLifecycleEvent("Service destroyed");
        super.onDestroy();
    }

    public void logLifecycleEvent(String event) {
        LifecycleLogHelper.logMessage(this, event);
    }
}
