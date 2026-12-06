package com.google.android.music;

import android.app.Activity;
import android.app.Application;
import android.os.Build;
import android.os.Bundle;
import android.os.PowerManager;

/* loaded from: classes.dex */
public class MusicActivityLifecycleCallbacks implements Application.ActivityLifecycleCallbacks {
    private static MusicActivityLifecycleCallbacks sInstance;

    private MusicActivityLifecycleCallbacks() {
    }

    public static MusicActivityLifecycleCallbacks getInstance() {
        if (sInstance == null) {
            sInstance = new MusicActivityLifecycleCallbacks();
        }
        return sInstance;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
        Factory.getArtResolver(activity).setCachingEnabled(true);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        boolean isInteractive;
        Factory.getMusicPreferences(activity).setLastUserInteraction();
        PowerManager powerManager = (PowerManager) activity.getSystemService("power");
        if (Build.VERSION.SDK_INT < 21) {
            isInteractive = powerManager.isScreenOn();
        } else {
            isInteractive = powerManager.isInteractive();
        }
        if (!isInteractive) {
            Factory.getMusicPreferences(activity).setAutoStartLastUserInteractionScreenOff(true);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
    }
}
