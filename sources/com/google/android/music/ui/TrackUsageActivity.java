package com.google.android.music.ui;

import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import androidx.drawerlayout.widget.DrawerLayout;
import com.google.android.gms.appdatasearch.DocumentId;
import com.google.android.music.search.UsageReportingUtil;
import com.google.android.music.ui.common.ImmersiveModeUtils;

/* loaded from: classes2.dex */
public abstract class TrackUsageActivity extends BaseActivity {
    private UsageReportingUtil.IcingWrapper mIcingWrapper;

    protected abstract DocumentId getDocumentId();

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.music.ui.BaseActivity, com.google.android.music.lifecycle.LifecycleLoggedAppCompatActivity, android.support.v7.app.AppCompatActivity, android.support.v4.app.FragmentActivity, androidx.activity.ComponentActivity, android.support.v4.app.SupportActivity, android.app.Activity
    public void onCreate(Bundle savedState) {
        super.onCreate(savedState);
        this.mIcingWrapper = UsageReportingUtil.makeIcingWrapper(this);
        ImmersiveModeUtils.setupWindowInsetsListener(this);
    }

    @Override // com.google.android.music.ui.BaseActivity
    protected void configureStatusBar(DrawerLayout drawer) {
        drawer.setStatusBarBackground((Drawable) null);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.music.ui.BaseActivity, com.google.android.music.lifecycle.LifecycleLoggedAppCompatActivity, android.support.v7.app.AppCompatActivity, android.support.v4.app.FragmentActivity, android.app.Activity
    public void onStart() {
        super.onStart();
        this.mIcingWrapper.onStartViewDocument(getDocumentId());
    }

    @Override // com.google.android.music.ui.BaseActivity, android.support.v4.app.FragmentActivity, android.app.Activity
    public void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        setIntent(intent);
        this.mIcingWrapper.onNewIntent(getDocumentId());
    }

    @Override // com.google.android.music.ui.BaseActivity, com.google.android.music.lifecycle.LifecycleLoggedAppCompatActivity, android.support.v7.app.AppCompatActivity, android.support.v4.app.FragmentActivity, android.app.Activity
    public void onStop() {
        this.mIcingWrapper.onStop();
        super.onStop();
    }
}
