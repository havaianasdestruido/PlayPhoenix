package com.google.android.music.plugins.framework;

import android.app.Application;
import com.google.android.music.plugins.framework.ApplicationLifecyclePlugin;
import com.google.android.music.utils.MusicUtils;
import com.google.common.collect.Lists;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public class ApplicationLifecyclePluginRegistry {
    private ApplicationLifecyclePlugin.AppProcess mAppProcess;
    private Application mApplication;
    private List<ApplicationLifecyclePlugin> mPluginList = new ArrayList();

    public ApplicationLifecyclePluginRegistry(Application application) {
        ApplicationLifecyclePlugin.AppProcess appProcess;
        this.mApplication = application;
        if (MusicUtils.isUIProcess(application)) {
            appProcess = ApplicationLifecyclePlugin.AppProcess.UI_PROCESS;
        } else {
            appProcess = ApplicationLifecyclePlugin.AppProcess.MAIN_PROCESS;
        }
        this.mAppProcess = appProcess;
    }

    public void register(ApplicationLifecyclePlugin plugin) {
        this.mPluginList.add(plugin);
    }

    public void onCreate() {
        for (ApplicationLifecyclePlugin applicationLifecyclePlugin : this.mPluginList) {
            applicationLifecyclePlugin.onApplicationCreated(this.mApplication, this.mAppProcess);
        }
    }

    public void onTrimMemory(int level) {
        for (ApplicationLifecyclePlugin applicationLifecyclePlugin : this.mPluginList) {
            applicationLifecyclePlugin.onApplicationTrimMemory(this.mApplication, this.mAppProcess, level);
        }
    }

    public void onTerminate() {
        for (ApplicationLifecyclePlugin applicationLifecyclePlugin : Lists.reverse(this.mPluginList)) {
            applicationLifecyclePlugin.onApplicationTerminate(this.mApplication, this.mAppProcess);
        }
    }
}
