package com.google.android.music.plugins;

import android.app.Application;
import com.google.android.music.playback2.client.PlaybackBroadcastReceiver;
import com.google.android.music.plugins.framework.ApplicationLifecyclePlugin;
import com.google.android.music.plugins.framework.BaseApplicationLifecyclePlugin;

/* loaded from: classes.dex */
public class PlaybackBroadcastReceiverPlugin extends BaseApplicationLifecyclePlugin {
    private PlaybackBroadcastReceiver mPlaybackBroadcastReceiver;

    @Override // com.google.android.music.plugins.framework.BaseApplicationLifecyclePlugin, com.google.android.music.plugins.framework.ApplicationLifecyclePlugin
    public void onApplicationCreated(Application application, ApplicationLifecyclePlugin.AppProcess appProcess) {
        if (appProcess == ApplicationLifecyclePlugin.AppProcess.UI_PROCESS) {
            PlaybackBroadcastReceiver playbackBroadcastReceiver = new PlaybackBroadcastReceiver(application);
            this.mPlaybackBroadcastReceiver = playbackBroadcastReceiver;
            playbackBroadcastReceiver.register();
        }
    }

    @Override // com.google.android.music.plugins.framework.BaseApplicationLifecyclePlugin, com.google.android.music.plugins.framework.ApplicationLifecyclePlugin
    public void onApplicationTerminate(Application application, ApplicationLifecyclePlugin.AppProcess appProcess) {
        PlaybackBroadcastReceiver playbackBroadcastReceiver = this.mPlaybackBroadcastReceiver;
        if (playbackBroadcastReceiver != null) {
            playbackBroadcastReceiver.unregister();
            this.mPlaybackBroadcastReceiver = null;
        }
    }
}
