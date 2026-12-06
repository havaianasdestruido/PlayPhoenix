package com.google.android.music.lifecycle;

import android.app.Activity;
import android.os.Bundle;
import android.os.PersistableBundle;

/* loaded from: classes2.dex */
public abstract class LifecycleLoggedActivity extends Activity implements LifecycleLoggable {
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

    @Override // android.app.Activity
    protected void onRestart() {
        super.onRestart();
        logLifecycleEvent("Activity restarted");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.app.Activity
    public void onResume() {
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
    @Override // android.app.Activity
    public void onDestroy() {
        logLifecycleEvent("Activity destroyed");
        super.onDestroy();
    }

    public void logLifecycleEvent(String event) {
        LifecycleLogHelper.logMessage(this, event);
    }
}
