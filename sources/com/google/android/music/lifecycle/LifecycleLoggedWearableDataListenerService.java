package com.google.android.music.lifecycle;

import android.content.Intent;
import com.google.android.wearable.datatransfer.WearableDataListenerService;

/* loaded from: classes2.dex */
public abstract class LifecycleLoggedWearableDataListenerService extends WearableDataListenerService implements LifecycleLoggable {
    @Override // com.google.android.wearable.datatransfer.WearableDataListenerService, com.google.android.gms.wearable.WearableListenerService, android.app.Service
    public void onCreate() {
        super.onCreate();
        logLifecycleEvent("Service created");
    }

    @Override // android.app.Service
    public void onStart(Intent intent, int startId) {
        super.onStart(intent, startId);
        logLifecycleEvent(String.format("Service started with intent %s", intent));
    }

    @Override // com.google.android.wearable.datatransfer.WearableDataListenerService, com.google.android.gms.wearable.WearableListenerService, android.app.Service
    public void onDestroy() {
        logLifecycleEvent("Service destroyed");
        super.onDestroy();
    }

    public void logLifecycleEvent(String event) {
        LifecycleLogHelper.logMessage(this, event);
    }
}
