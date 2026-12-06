package com.google.android.music.plugins;

import android.app.Application;
import com.google.android.gsf.Gservices;
import com.google.android.music.plugins.framework.ApplicationLifecyclePlugin;
import com.google.android.music.plugins.framework.BaseApplicationLifecyclePlugin;
import com.google.android.music.preferences.MusicPreferences;
import com.google.android.music.sync.SyncManager;

/* loaded from: classes.dex */
public class SyncPlugin extends BaseApplicationLifecyclePlugin {
    private MusicPreferences mMusicPreferences;

    public SyncPlugin(MusicPreferences musicPreferences) {
        this.mMusicPreferences = musicPreferences;
    }

    @Override // com.google.android.music.plugins.framework.BaseApplicationLifecyclePlugin, com.google.android.music.plugins.framework.ApplicationLifecyclePlugin
    public void onApplicationCreated(Application application, ApplicationLifecyclePlugin.AppProcess appProcess) {
        if (appProcess == ApplicationLifecyclePlugin.AppProcess.UI_PROCESS) {
            SyncManager.onApplicationCreated(this.mMusicPreferences, application);
        }
        if (appProcess == ApplicationLifecyclePlugin.AppProcess.MAIN_PROCESS) {
            this.mMusicPreferences.setUseWorkManagerPeriodicSync(Gservices.getBoolean(application.getContentResolver(), "music_use_workmanager_periodic_sync", true));
        }
    }
}
