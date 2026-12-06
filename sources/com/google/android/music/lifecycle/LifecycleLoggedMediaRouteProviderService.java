package com.google.android.music.lifecycle;

import android.content.Intent;
import androidx.mediarouter.media.MediaRouteProviderService;

/* loaded from: classes2.dex */
public abstract class LifecycleLoggedMediaRouteProviderService extends MediaRouteProviderService implements LifecycleLoggable {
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
