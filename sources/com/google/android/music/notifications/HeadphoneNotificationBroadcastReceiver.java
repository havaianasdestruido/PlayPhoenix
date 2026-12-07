package com.google.android.music.notifications;

import com.google.wireless.android.skyjam.proto.log.client.nano.PlayMusicLogClient;

import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.google.android.music.eventlog.MusicEventLogger;
import com.google.android.music.log.Log;
import com.google.android.music.sync.google.gcm.IntentUtils;
import com.google.common.base.Preconditions;
import java.util.concurrent.TimeUnit;

@Deprecated
/* loaded from: classes2.dex */
public class HeadphoneNotificationBroadcastReceiver extends BroadcastReceiver {
    private static final long NOTIFICATION_AUTOHIDE_TIME = TimeUnit.MINUTES.toMillis(1);
    private Context mContext;
    private MusicEventLogger mEventLogger;

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        if (intent.getAction().equals("com.google.android.music.NASHVILLE_NOTIFICATION_AUTOHIDE_TIMEOUT")) {
            hideNotification();
            this.mEventLogger.logNotificationDismissedEvent("NOTIF-p_nashville_test", PlayMusicLogClient.PlaylogMusicClientExtension.NotificationEventInfo.DismissedInfo.DismissedReason.DISMISSED);
        } else if (intent.getAction().equals("com.google.android.music.NASHVILLE_NOTIFICATION_DISMISSED")) {
            this.mEventLogger.logNotificationDismissedEvent("NOTIF-p_nashville_test", PlayMusicLogClient.PlaylogMusicClientExtension.NotificationEventInfo.DismissedInfo.DismissedReason.DISMISSED);
        } else if (intent.getAction().equals("com.google.android.music.NASHVILLE_NOTIFICATION_FIRE_INTENT_AND_HIDE")) {
            hideNotification();
            PendingIntent pendingIntent = (PendingIntent) IntentUtils.getParcelable(intent, "childPendingIntent");
            Preconditions.checkNotNull(pendingIntent);
            try {
                pendingIntent.send();
            } catch (PendingIntent.CanceledException e) {
                Log.e("HeadphoneNotifier", "Error firing contained intent.", e);
            }
            PlayMusicLogClient.PlaylogMusicClientExtension.NotificationEventInfo.DismissedInfo.DismissedReason forNumber = PlayMusicLogClient.PlaylogMusicClientExtension.NotificationEventInfo.DismissedInfo.DismissedReason.forNumber(intent.getIntExtra("nashvilleDismissedReason", 0));
            if (forNumber == PlayMusicLogClient.PlaylogMusicClientExtension.NotificationEventInfo.DismissedInfo.DismissedReason.CLICKED) {
                this.mEventLogger.logNotificationClickedEvent("NOTIF-p_nashville_test", "NOTIF-p_nashville_test", "", true);
            }
            this.mEventLogger.logNotificationDismissedEvent("NOTIF-p_nashville_test", forNumber);
        }
    }

    public void hideNotification() {
        ((NotificationManager) this.mContext.getSystemService("notification")).cancel(1337);
    }
}
