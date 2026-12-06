package com.google.android.music.lifecycle;

import android.app.ListActivity;
import android.os.Bundle;
import android.os.PersistableBundle;

/* loaded from: classes2.dex */
public abstract class LifecycleLoggedListActivity extends ListActivity implements LifecycleLoggable {
    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        logLifecycleEvent("Activity created");
    }

    @Override // android.app.Activity
    public void onCreate(Bundle savedInstanceState, PersistableBundle persistentState) {
        super.onCreate(savedInstanceState, persistentState);
        logLifecycleEvent("Activity created");
    }

    @Override // android.app.Activity
    protected void onStart() {
        super.onStart();
        logLifecycleEvent("Activity started");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.app.Activity
    public void onRestart() {
        super.onRestart();
        logLifecycleEvent("Activity restarted");
    }

    @Override // android.app.Activity
    protected void onResume() {
        super.onResume();
        logLifecycleEvent("Activity resumed");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.app.Activity
    public void onPause() {
        logLifecycleEvent("Activity paused");
        super.onPause();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.app.Activity
    public void onStop() {
        logLifecycleEvent("Activity stopped");
        super.onStop();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.app.ListActivity, android.app.Activity
    public void onDestroy() {
        logLifecycleEvent("Activity destroyed");
        super.onDestroy();
    }

    public void logLifecycleEvent(String event) {
        LifecycleLogHelper.logMessage(this, event);
    }
}
