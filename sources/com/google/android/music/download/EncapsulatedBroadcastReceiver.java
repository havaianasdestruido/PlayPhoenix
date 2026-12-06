package com.google.android.music.download;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import com.google.android.music.lifecycle.LifecycleLoggedBroadcastReceiver;
import com.google.common.base.Preconditions;

/* loaded from: classes.dex */
public abstract class EncapsulatedBroadcastReceiver {
    private final Context mContext;
    private final BroadcastReceiver mInternalReceiver = new LifecycleLoggedBroadcastReceiver() { // from class: com.google.android.music.download.EncapsulatedBroadcastReceiver.1
        @Override // com.google.android.music.lifecycle.LifecycleLoggedBroadcastReceiver, android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            super.onReceive(context, intent);
            EncapsulatedBroadcastReceiver.this.onBroadcastReceived(context, intent);
        }
    };

    protected abstract IntentFilter getIntentFilter();

    protected abstract void onBroadcastReceived(Context context, Intent intent);

    public EncapsulatedBroadcastReceiver(Context context) {
        Preconditions.checkNotNull(context);
        this.mContext = context;
    }

    public void register() {
        this.mContext.registerReceiver(this.mInternalReceiver, getIntentFilter());
    }

    public void unregister() {
        this.mContext.unregisterReceiver(this.mInternalReceiver);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void setResultData(String data) {
        this.mInternalReceiver.setResultData(data);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public BroadcastReceiver.PendingResult goAsync() {
        return this.mInternalReceiver.goAsync();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public Context getContext() {
        return this.mContext;
    }
}
