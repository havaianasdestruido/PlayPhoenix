package com.google.android.music.notifications;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.Context;
import java.util.Collection;

/* loaded from: classes2.dex */
public final class NotificationChannels {
    public static NotificationManager getNotificationManager(Context context) {
        return (NotificationManager) context.getSystemService(NotificationManager.class);
    }

    public static void deleteAllChannelsExcept(Context context, Collection<String> currentChannelIds) {
        NotificationManager notificationManager = getNotificationManager(context);
        for (NotificationChannel notificationChannel : notificationManager.getNotificationChannels()) {
            if (!"miscellaneous".equals(notificationChannel.getId()) && !currentChannelIds.contains(notificationChannel.getId())) {
                notificationManager.deleteNotificationChannel(notificationChannel.getId());
            }
        }
    }

    public static void createChannels(Context context, Collection<String> currentChannelIds) {
        NotificationManager notificationManager = getNotificationManager(context);
        for (String str : currentChannelIds) {
            NotificationChannel notificationChannel = new NotificationChannel(str, context.getResources().getString(NotificationIds.getChannelNameFromChannelId(str)), 2);
            notificationChannel.setShowBadge(false);
            notificationManager.createNotificationChannel(notificationChannel);
        }
    }
}
