package com.google.android.music.ui;

import com.google.android.music.lifecycle.LifecycleLoggedActivity;
import com.google.android.music.ui.navigation.AppNavigation;

/* loaded from: classes2.dex */
public class NowPlayingLaunchDelegateActivity extends LifecycleLoggedActivity {
    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.music.lifecycle.LifecycleLoggedActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        if (isTaskRoot()) {
            AppNavigation.goHome(this);
        }
        UIStateManager.getInstance(this).showNowPlayingOnNextResume();
        finish();
    }
}
