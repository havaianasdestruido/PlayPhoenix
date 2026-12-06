package com.google.android.music.plugins;

import android.app.Application;
import com.google.android.music.plugins.framework.ApplicationLifecyclePlugin;
import com.google.android.music.plugins.framework.BaseApplicationLifecyclePlugin;
import com.google.android.music.sync.google.gcm.AccountChangedBroadcastReceiver;

/* loaded from: classes.dex */
public class AccountChangePlugin extends BaseApplicationLifecyclePlugin {
    private AccountChangedBroadcastReceiver mAccountChangeReceiver;

    @Override // com.google.android.music.plugins.framework.BaseApplicationLifecyclePlugin, com.google.android.music.plugins.framework.ApplicationLifecyclePlugin
    public void onApplicationCreated(Application application, ApplicationLifecyclePlugin.AppProcess appProcess) {
        if (appProcess == ApplicationLifecyclePlugin.AppProcess.MAIN_PROCESS) {
            AccountChangedBroadcastReceiver accountChangedBroadcastReceiver = new AccountChangedBroadcastReceiver(application);
            this.mAccountChangeReceiver = accountChangedBroadcastReceiver;
            accountChangedBroadcastReceiver.register();
        }
    }

    @Override // com.google.android.music.plugins.framework.BaseApplicationLifecyclePlugin, com.google.android.music.plugins.framework.ApplicationLifecyclePlugin
    public void onApplicationTerminate(Application application, ApplicationLifecyclePlugin.AppProcess appProcess) {
        AccountChangedBroadcastReceiver accountChangedBroadcastReceiver = this.mAccountChangeReceiver;
        if (accountChangedBroadcastReceiver != null) {
            accountChangedBroadcastReceiver.unregister();
            this.mAccountChangeReceiver = null;
        }
    }
}
