package com.google.android.music;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import com.google.android.music.navigation.AppNavigationHelper;

/* loaded from: classes.dex */
public class ParentControlChangeHandlerInUI implements Application.ActivityLifecycleCallbacks, SharedPreferences.OnSharedPreferenceChangeListener {
    private final Context mContext;
    private volatile boolean mIsInForeground = false;
    private volatile boolean mNeedToHandleExplicitContentChange;

    public ParentControlChangeHandlerInUI(Context context) {
        this.mContext = context;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
        this.mIsInForeground = true;
        if (this.mNeedToHandleExplicitContentChange) {
            AppNavigationHelper.tryStartHome(activity);
            this.mNeedToHandleExplicitContentChange = false;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        this.mIsInForeground = false;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
    }

    @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
    public void onSharedPreferenceChanged(SharedPreferences sharedPreferences, String key) {
        if ("ExplicitRestrictedByParentControl".equals(key)) {
            if (this.mIsInForeground) {
                AppNavigationHelper.tryStartHome(this.mContext);
            } else {
                this.mNeedToHandleExplicitContentChange = true;
            }
        }
    }
}
