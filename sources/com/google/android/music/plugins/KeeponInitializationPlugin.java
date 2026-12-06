package com.google.android.music.plugins;

import android.app.Application;
import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import com.google.android.music.Feature;
import com.google.android.music.download.keepon.KeeponSchedulingService;
import com.google.android.music.download.keepon.KeeponSchedulingService2;
import com.google.android.music.plugins.framework.ApplicationLifecyclePlugin;
import com.google.android.music.plugins.framework.BaseApplicationLifecyclePlugin;

/* loaded from: classes.dex */
public class KeeponInitializationPlugin extends BaseApplicationLifecyclePlugin {
    @Override // com.google.android.music.plugins.framework.BaseApplicationLifecyclePlugin, com.google.android.music.plugins.framework.ApplicationLifecyclePlugin
    public void onApplicationCreated(final Application application, ApplicationLifecyclePlugin.AppProcess appProcess) {
        if (appProcess == ApplicationLifecyclePlugin.AppProcess.MAIN_PROCESS) {
            Context applicationContext = application.getApplicationContext();
            ComponentName componentName = new ComponentName(applicationContext, KeeponSchedulingService.KeeponStartupReceiver.class);
            ComponentName componentName2 = new ComponentName(applicationContext, KeeponSchedulingService2.StaticResumeKeeponReceiver.class);
            if (Feature.get().isKeeponV2Enabled(applicationContext)) {
                setReceiverEnabled(applicationContext, componentName2, setReceiverEnabled(applicationContext, componentName, false));
            } else {
                setReceiverEnabled(applicationContext, componentName, setReceiverEnabled(applicationContext, componentName2, false));
            }
        }
    }

    private boolean setReceiverEnabled(Context context, ComponentName receiver, boolean enable) {
        PackageManager packageManager = context.getPackageManager();
        boolean z = packageManager.getComponentEnabledSetting(receiver) == 1;
        if (enable != z) {
            packageManager.setComponentEnabledSetting(receiver, enable ? 1 : 2, 1);
        }
        return z;
    }
}
