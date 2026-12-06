package com.google.android.music.plugins;

import android.app.Application;
import com.google.android.music.plugins.framework.ApplicationLifecyclePlugin;
import com.google.android.music.plugins.framework.BaseApplicationLifecyclePlugin;
import com.google.android.music.store.PlaylistItemRelinker;

/* loaded from: classes.dex */
public class PlaylistRelinkerPlugin extends BaseApplicationLifecyclePlugin {
    private PlaylistItemRelinker mPlaylistItemRelinker;

    @Override // com.google.android.music.plugins.framework.BaseApplicationLifecyclePlugin, com.google.android.music.plugins.framework.ApplicationLifecyclePlugin
    public void onApplicationCreated(final Application application, ApplicationLifecyclePlugin.AppProcess appProcess) {
        if (appProcess == ApplicationLifecyclePlugin.AppProcess.MAIN_PROCESS) {
            PlaylistItemRelinker playlistItemRelinker = new PlaylistItemRelinker(application);
            this.mPlaylistItemRelinker = playlistItemRelinker;
            playlistItemRelinker.register();
        }
    }

    @Override // com.google.android.music.plugins.framework.BaseApplicationLifecyclePlugin, com.google.android.music.plugins.framework.ApplicationLifecyclePlugin
    public void onApplicationTerminate(Application application, ApplicationLifecyclePlugin.AppProcess appProcess) {
        PlaylistItemRelinker playlistItemRelinker = this.mPlaylistItemRelinker;
        if (playlistItemRelinker != null) {
            playlistItemRelinker.unregister();
            this.mPlaylistItemRelinker = null;
        }
    }
}
