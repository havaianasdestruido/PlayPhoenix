package com.google.android.music.plugins;

import android.app.Application;
import com.google.android.music.plugins.framework.ApplicationLifecyclePlugin;
import com.google.android.music.plugins.framework.BaseApplicationLifecyclePlugin;
import com.google.android.music.preferences.MusicPreferences;
import com.google.android.music.utils.MediaRouterWrapper;

/* loaded from: classes.dex */
public class MediaRouterPersistencePlugin extends BaseApplicationLifecyclePlugin {
    private MediaRouterWrapper mMediaRouterWrapper;
    private MusicPreferences mMusicPreferences;

    public MediaRouterPersistencePlugin(MusicPreferences musicPreferences) {
        this.mMusicPreferences = musicPreferences;
    }

    @Override // com.google.android.music.plugins.framework.BaseApplicationLifecyclePlugin, com.google.android.music.plugins.framework.ApplicationLifecyclePlugin
    public void onApplicationCreated(Application application, ApplicationLifecyclePlugin.AppProcess appProcess) {
        if (this.mMusicPreferences.isMediaRouteSupportEnabled()) {
            this.mMediaRouterWrapper = new MediaRouterWrapper();
        }
    }
}
