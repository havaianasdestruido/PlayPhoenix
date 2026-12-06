package com.google.android.music.sync.google.gcm;

import android.content.Context;
import android.content.Intent;
import android.util.Log;
import com.google.android.music.Factory;
import com.google.android.music.lifecycle.LifecycleLoggedBroadcastReceiver;
import com.google.android.music.sync.google.work.GcmRegistrationWorker;

/* loaded from: classes2.dex */
public class PackageReplacedBroadcastReceiver extends LifecycleLoggedBroadcastReceiver {
    @Override // com.google.android.music.lifecycle.LifecycleLoggedBroadcastReceiver, android.content.BroadcastReceiver
    public void onReceive(final Context context, Intent intent) {
        super.onReceive(context, intent);
        Log.i("PackageReplacedReceiver", "Registering with GCM as a result of a package replacement");
        new GcmRegistrationWorker.Scheduler(context, Factory.getWorkManager(context), Factory.getClock()).scheduleForPackageReplaced();
    }
}
