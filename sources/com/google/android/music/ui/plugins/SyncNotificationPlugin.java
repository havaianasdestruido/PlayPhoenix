package com.google.android.music.ui.plugins;

import android.app.Application;
import com.google.android.music.Factory;
import com.google.android.music.plugins.framework.ApplicationLifecyclePlugin;
import com.google.android.music.plugins.framework.BaseApplicationLifecyclePlugin;
import com.google.android.music.ui.notifications.PodcastNotificationManager;
import com.google.android.music.ui.sync.PhoneSyncNotificationHandler;

/* loaded from: classes.dex */
public class SyncNotificationPlugin extends BaseApplicationLifecyclePlugin {
    @Override // com.google.android.music.plugins.framework.BaseApplicationLifecyclePlugin, com.google.android.music.plugins.framework.ApplicationLifecyclePlugin
    public void onApplicationCreated(Application application, ApplicationLifecyclePlugin.AppProcess appProcess) {
        super.onApplicationCreated(application, appProcess);
        if (appProcess == ApplicationLifecyclePlugin.AppProcess.MAIN_PROCESS) {
            Factory.setSyncNotificationHandler(application, new PhoneSyncNotificationHandler(application, new PodcastNotificationManager(application)));
        }
    }
}
