package com.google.android.music.sync.google.gcm;

import com.google.wireless.android.skyjam.proto.log.client.nano.PlayMusicLogClient;

import android.accounts.Account;
import android.app.AlarmManager;
import android.app.Notification;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.UriMatcher;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.os.Bundle;
import android.support.v4.app.NotificationCompat;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.gcm.GoogleCloudMessaging;
import com.google.android.gsf.Gservices;
import com.google.android.music.R;
import com.google.android.music.cloudclient.GetNotificationResponse;
import com.google.android.music.cloudclient.MusicCloud;
import com.google.android.music.eventlog.MusicEventLogger;
import com.google.android.music.navigation.AppNavigationHelper;
import com.google.android.music.notifications.NotificationUtils;
import com.google.android.music.sync.google.gcm.NotificationDetails;
import com.google.android.music.sync.google.gcm.message.DeviceGroupNotificationDismissalMessage;
import com.google.android.music.sync.google.gcm.message.DeviceGroupNotificationLightMessage;
import com.google.android.music.utils.DebugUtils;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import java.io.IOException;
import java.util.Date;
import java.util.Random;
import java.util.concurrent.TimeUnit;

/* loaded from: classes2.dex */
public class DeviceGroupNotificationUtil {
    private AlarmManager mAlarmManager;
    private Context mContext;
    private GoogleCloudMessaging mGoogleCloudMessaging;
    private Helper mHelper;
    private MusicCloud mMusicCloud;
    private MusicEventLogger mMusicEventLogger;
    private NotificationManager mNotificationManager;
    private static final boolean DEBUG = DebugUtils.isLoggable(DebugUtils.MusicTag.NOTIFICATIONS);
    private static final UriMatcher sUriMatcher = new UriMatcher(-1);
    private static final ImmutableList<String> SUPPORTED_SCHEMES = ImmutableList.of("http", "https");

    /* loaded from: classes2.dex */
    public interface Helper {
        PendingIntent makeDismissPendingIntent(Context context, NotificationDetails notificationDetails);

        PendingIntent makeShowPendingIntent(Context context, NotificationDetails notificationDetails);

        void scheduleNotificationFetch(Context context, DeviceGroupNotificationLightMessage message, long fetchTimeMs);
    }

    static {
        sUriMatcher.addURI("play.google.com", "music", 1);
        sUriMatcher.addURI("play.google.com", "music/listen", 1);
        sUriMatcher.addURI("play.google.com", "music/m/*", 1);
        sUriMatcher.addURI("play.google.com", "music/r/m/*", 1);
        sUriMatcher.addURI("play.google.com", "music/r/playlist/*", 1);
        sUriMatcher.addURI("play.google.com", "music/uq", 1);
    }

    public DeviceGroupNotificationUtil(Context context, AlarmManager alarmManager, GoogleCloudMessaging googleCloudMessaging, MusicCloud musicCloud, MusicEventLogger musicEventLogger, NotificationManager notificationManager, Helper helper) {
        this.mContext = context;
        this.mAlarmManager = alarmManager;
        this.mGoogleCloudMessaging = googleCloudMessaging;
        this.mMusicCloud = musicCloud;
        this.mMusicEventLogger = musicEventLogger;
        this.mNotificationManager = notificationManager;
        this.mHelper = helper;
    }

    public void onMessageTypeDismissal(DeviceGroupNotificationDismissalMessage message, Account syncAccount) {
        Preconditions.checkNotNull(syncAccount, "Sync Account must not be null");
        Log.i("DeviceGroupNtfctnUtil", "Handling remote dismissal.");
        if (!emailMatchesAccount(message.getEmail(), syncAccount)) {
            Log.i("DeviceGroupNtfctnUtil", "Remote dismissal is for another account, skipping.");
            return;
        }
        this.mNotificationManager.cancel(getNotificationTag(message.getNotificationId()), 0);
        this.mMusicEventLogger.logNotificationDismissedEvent(message.getNotificationId(), PlayMusicLogClient.PlaylogMusicClientExtension.NotificationEventInfo.DismissedInfo.DismissedReason.DISMISSED_REMOTELY);
    }

    public void onMessageTypeLightNotification(DeviceGroupNotificationLightMessage message, Account syncAccount) {
        Preconditions.checkNotNull(syncAccount, "Sync Account must not be null");
        Log.i("DeviceGroupNtfctnUtil", "Handling light notification.");
        if (!emailMatchesAccount(message.getEmail(), syncAccount)) {
            Log.i("DeviceGroupNtfctnUtil", "Light notification is for another account, skipping.");
            return;
        }
        this.mMusicEventLogger.logNotificationReceivedLightTickleEvent(message.getNotificationId());
        long fetchNotificationTime = getFetchNotificationTime(System.currentTimeMillis(), message.isTimeSensitive(), DEBUG);
        String valueOf = String.valueOf(new Date(fetchNotificationTime));
        StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 34);
        sb.append("Scheduling notification fetch for ");
        sb.append(valueOf);
        Log.i("DeviceGroupNtfctnUtil", sb.toString());
        this.mHelper.scheduleNotificationFetch(this.mContext, message, fetchNotificationTime);
    }

    long getFetchNotificationTime(long nowMillis, boolean isTimeSensitive, boolean isDebugEnabled) {
        long j;
        if (isDebugEnabled) {
            j = 5;
        } else if (isTimeSensitive) {
            j = Gservices.getLong(this.mContext.getContentResolver(), "music_notification_details_time_sensitive_fetch_jitter_sec", 3600L);
        } else {
            j = Gservices.getLong(this.mContext.getContentResolver(), "music_notification_details_fetch_jitter_sec", 28800L);
        }
        return nowMillis + (Math.abs(new Random().nextLong()) % TimeUnit.SECONDS.toMillis(j));
    }

    private void scheduleNotification(NotificationDetails notificationDetails, GetNotificationResponse response, boolean isTimeSensitive) {
        long nextNotificationTime = NotificationAlarmHelper.fromFetchNotificationResponse(response).getNextNotificationTime(this.mContext, isTimeSensitive);
        if (DEBUG && nextNotificationTime != -1) {
            nextNotificationTime = System.currentTimeMillis() + TimeUnit.SECONDS.toMillis(5L);
        }
        if (nextNotificationTime == -1) {
            Log.e("DeviceGroupNtfctnUtil", String.format("Notification: %s was already expired", notificationDetails.getNotificationId()));
            this.mMusicEventLogger.logNotificationUnsupportedEvent(notificationDetails.getNotificationId(), PlayMusicLogClient.PlaylogMusicClientExtension.NotificationEventInfo.UnsupportedNotificationInfo.Reason.EXPIRED);
            return;
        }
        String valueOf = String.valueOf(new Date(nextNotificationTime));
        StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 33);
        sb.append("Scheduling notification show for ");
        sb.append(valueOf);
        Log.i("DeviceGroupNtfctnUtil", sb.toString());
        this.mAlarmManager.set(0, nextNotificationTime, this.mHelper.makeShowPendingIntent(this.mContext, notificationDetails));
        this.mMusicEventLogger.logNotificationScheduledToBeShownEvent(notificationDetails.getNotificationId());
    }

    public void showNotification(NotificationDetails notificationDetails) {
        Notification buildNotification = buildNotification(notificationDetails);
        this.mNotificationManager.notify(getNotificationTag(notificationDetails.getNotificationId()), 0, buildNotification);
        this.mMusicEventLogger.logNotificationShownEvent(notificationDetails.getNotificationId());
    }

    Notification buildNotification(NotificationDetails notificationDetails) {
        PendingIntent makeDismissPendingIntent = this.mHelper.makeDismissPendingIntent(this.mContext, notificationDetails);
        Intent newClickIntent = DeviceGroupNotificationRoutingActivity.newClickIntent(this.mContext, notificationDetails);
        Intent newSettingsIntent = DeviceGroupNotificationRoutingActivity.newSettingsIntent(this.mContext, notificationDetails);
        NotificationCompat.Builder deleteIntent = NotificationUtils.makeBaseNotificationBuilder(this.mContext, "account_v1").setPriority(2).setLocalOnly(true).setLargeIcon(BitmapFactory.decodeResource(this.mContext.getResources(), R.mipmap.ic_launcher_play_music)).setContentTitle(notificationDetails.getTitle()).setContentText(notificationDetails.getBody()).setContentIntent(newActivityPendingIntent(this.mContext, newClickIntent)).setDeleteIntent(makeDismissPendingIntent);
        if (notificationDetails.isWelcomeNotification()) {
            deleteIntent.addAction(R.drawable.btn_notification_play, this.mContext.getString(R.string.top_menu_mainstage), newActivityPendingIntent(this.mContext, newClickIntent)).addAction(R.drawable.btn_notification_settings, this.mContext.getString(R.string.settings), newActivityPendingIntent(this.mContext, newSettingsIntent));
        }
        return deleteIntent.build();
    }

    public void onNotificationDismissedLocally(NotificationDetails notificationDetails, Account syncAccount, String deviceGroupKey, PlayMusicLogClient.PlaylogMusicClientExtension.NotificationEventInfo.DismissedInfo.DismissedReason dismissedReason) {
        if (TextUtils.isEmpty(deviceGroupKey)) {
            Log.w("DeviceGroupNtfctnUtil", "Unable to broadcast dismissal, no device group.");
        } else {
            Bundle bundle = new DeviceGroupNotificationDismissalMessage(notificationDetails.getNotificationId(), syncAccount.name).toBundle();
            bundle.putString("gcm.notification.content_available", "true");
            String valueOf = String.valueOf(System.currentTimeMillis());
            try {
                this.mGoogleCloudMessaging.send(deviceGroupKey, valueOf, bundle);
            } catch (IOException e) {
                String valueOf2 = String.valueOf(valueOf);
                Log.e("DeviceGroupNtfctnUtil", valueOf2.length() != 0 ? "onNotificationDismissedLocally: FAILED to send message ".concat(valueOf2) : new String("onNotificationDismissedLocally: FAILED to send message "));
            }
        }
        this.mMusicEventLogger.logNotificationDismissedEvent(notificationDetails.getNotificationId(), dismissedReason);
    }

    public void onNotificationClicked(NotificationDetails notificationDetails) {
        Uri parse = Uri.parse(notificationDetails.getClickUrl());
        if (notificationDetails.shouldRouteClickUrlInternally()) {
            AppNavigationHelper.tryStartDeepLink(this.mContext, parse);
        } else {
            Intent intent = new Intent("android.intent.action.VIEW", parse);
            intent.setFlags(268435456);
            this.mContext.startActivity(intent);
        }
        this.mMusicEventLogger.logNotificationClickedEvent(notificationDetails.getNotificationId(), notificationDetails.getPcampaignId(), notificationDetails.getClickUrl(), notificationDetails.shouldRouteClickUrlInternally());
    }

    public void fetchNotification(DeviceGroupNotificationLightMessage message) {
        GetNotificationResponse getNotificationResponse;
        Preconditions.checkNotNull(message);
        try {
            getNotificationResponse = this.mMusicCloud.getNotification(message.getNotificationId());
        } catch (IOException | InterruptedException e) {
            Log.e("DeviceGroupNtfctnUtil", "error fetching notification", e);
            getNotificationResponse = null;
        }
        if (!GetNotificationResponse.areCustomObjectFieldsSet(getNotificationResponse)) {
            String valueOf = String.valueOf(getNotificationResponse);
            StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 26);
            sb.append("incomplete notification: \n");
            sb.append(valueOf);
            Log.e("DeviceGroupNtfctnUtil", sb.toString());
            return;
        }
        this.mMusicEventLogger.logNotificationFetchedEvent(getNotificationResponse.mNotification.mNotificationId, getNotificationResponse.mNotification.mNotificationAvailable, PlayMusicLogClient.PlaylogMusicClientExtension.NotificationEventInfo.FetchedNotificationInfo.UnavailableReason.forNumber(getNotificationResponse.mNotification.mUnavailableReason), getNotificationResponse.mNotification.mPcampaignId);
        if (!getNotificationResponse.mNotification.mNotificationAvailable) {
            int i = getNotificationResponse.mNotification.mUnavailableReason;
            StringBuilder sb2 = new StringBuilder(44);
            sb2.append("notification unavailable, reason:");
            sb2.append(i);
            Log.e("DeviceGroupNtfctnUtil", sb2.toString());
            return;
        }
        try {
            NotificationDetails fromGetNotificationResponse = NotificationDetails.fromGetNotificationResponse(getNotificationResponse);
            if (!supportsClickAction(fromGetNotificationResponse)) {
                Log.e("DeviceGroupNtfctnUtil", "Unsupported click action");
                this.mMusicEventLogger.logNotificationUnsupportedEvent(getNotificationResponse.mNotification.mNotificationId, PlayMusicLogClient.PlaylogMusicClientExtension.NotificationEventInfo.UnsupportedNotificationInfo.Reason.UNSUPPORTED_CLICK_ACTION);
                return;
            }
            scheduleNotification(fromGetNotificationResponse, getNotificationResponse, message.isTimeSensitive());
        } catch (NotificationDetails.UnsupportedClickActionException e2) {
            String valueOf2 = String.valueOf(e2);
            StringBuilder sb3 = new StringBuilder(String.valueOf(valueOf2).length() + 58);
            sb3.append("Unable to convert server response to NotificationDetails: ");
            sb3.append(valueOf2);
            Log.e("DeviceGroupNtfctnUtil", sb3.toString());
            this.mMusicEventLogger.logNotificationUnsupportedEvent(getNotificationResponse.mNotification.mNotificationId, PlayMusicLogClient.PlaylogMusicClientExtension.NotificationEventInfo.UnsupportedNotificationInfo.Reason.UNSUPPORTED_CLICK_ACTION);
        } catch (NotificationDetails.ParsingException e3) {
            String valueOf3 = String.valueOf(e3);
            StringBuilder sb4 = new StringBuilder(String.valueOf(valueOf3).length() + 58);
            sb4.append("Unable to convert server response to NotificationDetails: ");
            sb4.append(valueOf3);
            Log.e("DeviceGroupNtfctnUtil", sb4.toString());
        }
    }

    public void cancelNotification(String notificationId) {
        this.mNotificationManager.cancel(getNotificationTag(notificationId), 0);
    }

    static String getNotificationTag(String notificationId) {
        String valueOf = String.valueOf("device-group-notification:");
        String valueOf2 = String.valueOf(notificationId);
        return valueOf2.length() != 0 ? valueOf.concat(valueOf2) : new String(valueOf);
    }

    private static boolean emailMatchesAccount(String emailInMessage, Account account) {
        return account.name.equals(emailInMessage);
    }

    public static PendingIntent newBroadcastPendingIntent(Context context, Intent intent) {
        return PendingIntent.getBroadcast(context, 0, intent, 134217728);
    }

    public static PendingIntent newActivityPendingIntent(Context context, Intent intent) {
        return PendingIntent.getActivity(context, 0, intent, 134217728);
    }

    static boolean supportsClickAction(NotificationDetails notificationDetails) {
        if (notificationDetails.shouldRouteClickUrlInternally()) {
            Uri parse = Uri.parse(notificationDetails.getClickUrl());
            return SUPPORTED_SCHEMES.contains(parse.getScheme()) && sUriMatcher.match(parse) == 1;
        }
        return true;
    }
}
