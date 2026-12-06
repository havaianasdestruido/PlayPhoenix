package com.google.android.music.plugins;

import android.app.Application;
import com.google.android.music.Factory;
import com.google.android.music.plugins.framework.ApplicationLifecyclePlugin;
import com.google.android.music.plugins.framework.BaseApplicationLifecyclePlugin;
import com.google.android.music.utils.async.AsyncWorkers;

/* loaded from: classes.dex */
public class TrackCacheManagerPlugin extends BaseApplicationLifecyclePlugin {
    @Override // com.google.android.music.plugins.framework.BaseApplicationLifecyclePlugin, com.google.android.music.plugins.framework.ApplicationLifecyclePlugin
    public void onApplicationCreated(final Application application, ApplicationLifecyclePlugin.AppProcess appProcess) {
        if (appProcess == ApplicationLifecyclePlugin.AppProcess.MAIN_PROCESS) {
            AsyncWorkers.getBackendServiceWorker().postDelayed(new Runnable(this) { // from class: com.google.android.music.plugins.TrackCacheManagerPlugin.1
                @Override // java.lang.Runnable
                public void run() {
                    Factory.getTrackCacheManager(application).clearStaleEphemeralContent();
                }
            }, 5000L);
        }
    }
}
