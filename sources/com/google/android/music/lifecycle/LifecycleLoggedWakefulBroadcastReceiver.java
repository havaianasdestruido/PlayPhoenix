package com.google.android.music.lifecycle;

import android.content.Context;
import android.content.Intent;
import android.support.v4.content.WakefulBroadcastReceiver;

/* loaded from: classes2.dex */
public abstract class LifecycleLoggedWakefulBroadcastReceiver extends WakefulBroadcastReceiver implements LifecycleLoggable {
    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        logLifecycleEvent(String.format("Broadcast received with context %s and intent %s", context, intent));
    }

    public void logLifecycleEvent(String event) {
        LifecycleLogHelper.logMessage(this, event);
    }
}
