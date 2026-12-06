package com.google.android.music.lifecycle;

import android.content.ContentProvider;

/* loaded from: classes2.dex */
public abstract class LifecycleLoggedContentProvider extends ContentProvider implements LifecycleLoggable {
    @Override // android.content.ContentProvider
    public boolean onCreate() {
        logLifecycleEvent("Content provider created");
        return true;
    }

    public void logLifecycleEvent(String event) {
        LifecycleLogHelper.logMessage(this, event);
    }
}
