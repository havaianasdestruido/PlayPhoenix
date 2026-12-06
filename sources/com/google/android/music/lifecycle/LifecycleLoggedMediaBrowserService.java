package com.google.android.music.lifecycle;

import android.content.Intent;
import android.support.v4.media.MediaBrowserServiceCompat;

/* loaded from: classes2.dex */
public abstract class LifecycleLoggedMediaBrowserService extends MediaBrowserServiceCompat implements LifecycleLoggable {
    @Override // android.support.v4.media.MediaBrowserServiceCompat, android.app.Service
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
