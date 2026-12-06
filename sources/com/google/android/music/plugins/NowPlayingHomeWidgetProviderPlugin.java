package com.google.android.music.plugins;

import android.app.Application;
import com.google.android.music.playback.NowPlayingHomeWidgetProvider;
import com.google.android.music.plugins.framework.ApplicationLifecyclePlugin;
import com.google.android.music.plugins.framework.BaseApplicationLifecyclePlugin;

/* loaded from: classes.dex */
public class NowPlayingHomeWidgetProviderPlugin extends BaseApplicationLifecyclePlugin {
    private NowPlayingHomeWidgetProvider mNowPlayingHomeWidgetProvider;

    @Override // com.google.android.music.plugins.framework.BaseApplicationLifecyclePlugin, com.google.android.music.plugins.framework.ApplicationLifecyclePlugin
    public void onApplicationCreated(Application application, ApplicationLifecyclePlugin.AppProcess appProcess) {
        if (appProcess == ApplicationLifecyclePlugin.AppProcess.MAIN_PROCESS) {
            NowPlayingHomeWidgetProvider nowPlayingHomeWidgetProvider = new NowPlayingHomeWidgetProvider();
            this.mNowPlayingHomeWidgetProvider = nowPlayingHomeWidgetProvider;
            application.registerReceiver(nowPlayingHomeWidgetProvider, nowPlayingHomeWidgetProvider.getIntentFilter());
        }
    }

    @Override // com.google.android.music.plugins.framework.BaseApplicationLifecyclePlugin, com.google.android.music.plugins.framework.ApplicationLifecyclePlugin
    public void onApplicationTerminate(Application application, ApplicationLifecyclePlugin.AppProcess appProcess) {
        NowPlayingHomeWidgetProvider nowPlayingHomeWidgetProvider = this.mNowPlayingHomeWidgetProvider;
        if (nowPlayingHomeWidgetProvider != null) {
            application.unregisterReceiver(nowPlayingHomeWidgetProvider);
            this.mNowPlayingHomeWidgetProvider = null;
        }
    }
}
