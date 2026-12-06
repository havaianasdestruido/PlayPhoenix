package com.google.android.music.sync;

import android.content.Context;
import android.content.Intent;
import com.google.android.gsf.Gservices;
import com.google.android.music.Factory;
import com.google.android.music.lifecycle.LifecycleLoggedBroadcastReceiver;

/* loaded from: classes2.dex */
public class ConfigSyncOnUpgradeBroadcastReceiver extends LifecycleLoggedBroadcastReceiver {
    @Override // com.google.android.music.lifecycle.LifecycleLoggedBroadcastReceiver, android.content.BroadcastReceiver
    public void onReceive(final Context context, Intent intent) {
        super.onReceive(context, intent);
        if (Gservices.getBoolean(context.getContentResolver(), "music_enable_post_upgrade_config_sync", true)) {
            SyncManager.onPackageReplaced(Factory.getMusicPreferences(context));
        }
    }
}
