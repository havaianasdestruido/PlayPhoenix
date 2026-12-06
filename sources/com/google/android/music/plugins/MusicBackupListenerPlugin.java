package com.google.android.music.plugins;

import android.app.Application;
import com.google.android.music.plugins.framework.ApplicationLifecyclePlugin;
import com.google.android.music.plugins.framework.BaseApplicationLifecyclePlugin;
import com.google.android.music.preferences.MusicBackupPreferenceListener;
import com.google.android.music.preferences.MusicPreferences;

/* loaded from: classes.dex */
public class MusicBackupListenerPlugin extends BaseApplicationLifecyclePlugin {
    private MusicBackupPreferenceListener mBackupPreferenceListener;
    private MusicPreferences mMusicPreferences;

    public MusicBackupListenerPlugin(MusicPreferences preferences) {
        this.mMusicPreferences = preferences;
    }

    @Override // com.google.android.music.plugins.framework.BaseApplicationLifecyclePlugin, com.google.android.music.plugins.framework.ApplicationLifecyclePlugin
    public void onApplicationCreated(final Application application, ApplicationLifecyclePlugin.AppProcess appProcess) {
        if (appProcess == ApplicationLifecyclePlugin.AppProcess.MAIN_PROCESS) {
            MusicBackupPreferenceListener musicBackupPreferenceListener = new MusicBackupPreferenceListener(application, this.mMusicPreferences);
            this.mBackupPreferenceListener = musicBackupPreferenceListener;
            musicBackupPreferenceListener.initialize();
        }
    }

    @Override // com.google.android.music.plugins.framework.BaseApplicationLifecyclePlugin, com.google.android.music.plugins.framework.ApplicationLifecyclePlugin
    public void onApplicationTerminate(Application application, ApplicationLifecyclePlugin.AppProcess appProcess) {
        MusicBackupPreferenceListener musicBackupPreferenceListener = this.mBackupPreferenceListener;
        if (musicBackupPreferenceListener != null) {
            musicBackupPreferenceListener.shutdown();
            this.mBackupPreferenceListener = null;
        }
    }
}
