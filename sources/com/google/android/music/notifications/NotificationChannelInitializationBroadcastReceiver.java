package com.google.android.music.notifications;

import android.content.Context;
import android.content.Intent;
import android.os.Build;
import com.google.android.music.lifecycle.LifecycleLoggedBroadcastReceiver;
import java.util.Collection;

/* loaded from: classes2.dex */
public class NotificationChannelInitializationBroadcastReceiver extends LifecycleLoggedBroadcastReceiver {
    @Override // com.google.android.music.lifecycle.LifecycleLoggedBroadcastReceiver, android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        super.onReceive(context, intent);
        if (Build.VERSION.SDK_INT >= 26) {
            initializeChannels(context);
        }
    }

    private void initializeChannels(Context context) {
        Collection<String> allChannelIds = NotificationIds.getAllChannelIds();
        NotificationChannels.deleteAllChannelsExcept(context, allChannelIds);
        NotificationChannels.createChannels(context, allChannelIds);
    }
}
