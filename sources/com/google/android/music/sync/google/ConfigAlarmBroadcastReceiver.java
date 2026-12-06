package com.google.android.music.sync.google;

import android.content.Context;
import android.content.Intent;
import com.google.android.music.Factory;
import com.google.android.music.lifecycle.LifecycleLoggedBroadcastReceiver;
import com.google.android.music.sync.SyncManager;

/* loaded from: classes2.dex */
public class ConfigAlarmBroadcastReceiver extends LifecycleLoggedBroadcastReceiver {
    @Override // com.google.android.music.lifecycle.LifecycleLoggedBroadcastReceiver, android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        super.onReceive(context, intent);
        SyncManager.requestSyncConfig(Factory.getMusicPreferences(context));
    }
}
