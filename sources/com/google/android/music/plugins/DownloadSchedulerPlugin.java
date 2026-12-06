package com.google.android.music.plugins;

import android.app.Application;
import android.content.Intent;
import com.google.android.music.plugins.framework.ApplicationLifecyclePlugin;
import com.google.android.music.plugins.framework.BaseApplicationLifecyclePlugin;
import com.google.android.music.utils.ImplicitBroadcastUtil;
import com.google.android.music.utils.async.AsyncWorkers;

/* loaded from: classes.dex */
public class DownloadSchedulerPlugin extends BaseApplicationLifecyclePlugin {
    @Override // com.google.android.music.plugins.framework.BaseApplicationLifecyclePlugin, com.google.android.music.plugins.framework.ApplicationLifecyclePlugin
    public void onApplicationCreated(final Application application, ApplicationLifecyclePlugin.AppProcess appProcess) {
        if (appProcess == ApplicationLifecyclePlugin.AppProcess.MAIN_PROCESS) {
            AsyncWorkers.getBackendServiceWorker().postDelayed(new Runnable(application) { // from class: com.google.android.music.plugins.DownloadSchedulerPlugin$$Lambda$0
                private final Application arg$1;

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.arg$1 = application;
                }

                @Override // java.lang.Runnable
                public void run() {
                    ImplicitBroadcastUtil.send(this.arg$1, new Intent("com.google.android.music.START_DOWNLOAD_SCHEDULING"));
                }
            }, 5000L);
        }
    }
}
