package com.google.android.music.plugins;

import android.app.Application;
import android.content.ComponentName;
import android.content.pm.PackageManager;
import com.google.android.music.Feature;
import com.google.android.music.firebase.appindex.FirebaseAppIndexingReceiver;
import com.google.android.music.plugins.framework.ApplicationLifecyclePlugin;

/* loaded from: classes.dex */
public class FirebaseIndexingFeaturePlugin implements ApplicationLifecyclePlugin {
    @Override // com.google.android.music.plugins.framework.ApplicationLifecyclePlugin
    public void onApplicationCreated(Application application, ApplicationLifecyclePlugin.AppProcess appProcess) {
        int i;
        boolean isAndroidFirebaseAppIndexingEnabled = Feature.isAndroidFirebaseAppIndexingEnabled(application);
        PackageManager packageManager = application.getPackageManager();
        ComponentName componentName = new ComponentName(application, FirebaseAppIndexingReceiver.class);
        if (isAndroidFirebaseAppIndexingEnabled) {
            i = 1;
        } else {
            i = 2;
        }
        packageManager.setComponentEnabledSetting(componentName, i, 1);
    }

    @Override // com.google.android.music.plugins.framework.ApplicationLifecyclePlugin
    public void onApplicationTrimMemory(Application application, ApplicationLifecyclePlugin.AppProcess appProcess, int level) {
    }

    @Override // com.google.android.music.plugins.framework.ApplicationLifecyclePlugin
    public void onApplicationTerminate(Application application, ApplicationLifecyclePlugin.AppProcess appProcess) {
    }
}
