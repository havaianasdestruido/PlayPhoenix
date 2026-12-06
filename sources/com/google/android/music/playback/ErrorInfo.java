package com.google.android.music.playback;

import android.accounts.Account;
import android.app.Activity;
import android.app.Notification;
import android.app.PendingIntent;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.support.v4.app.NotificationCompat;
import android.support.v7.app.AlertDialog;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gsf.Gservices;
import com.google.android.music.Factory;
import com.google.android.music.R;
import com.google.android.music.navigation.AppNavigationHelper;
import com.google.android.music.playback2.client.PlaybackClient;
import com.google.android.music.preferences.MusicPreferences;
import com.google.android.music.purchase.Finsky;
import com.google.android.music.sync.SyncManager;
import com.google.android.music.utils.MusicUtils;

/* loaded from: classes2.dex */
public class ErrorInfo {
    public static final int DEFAULT_HELP_BUTTON_ID = R.string.stream_error_learn_more;
    private String mAlertMessage;
    private String mAlertTitle;
    private String mHttpParamAccountName;
    private String mNotificationMessage;
    private String mNotificationTitle;
    private int mInlineResId = -1;
    private int mHelpUriResId = -1;
    private int mNeutralButtonActionUriId = -1;
    private int mNeutralButtonResId = -1;
    private int mPositivetButtonActionUriId = -1;
    private int mPositiveButtonResId = R.string.error_done;

    /* loaded from: classes2.dex */
    public interface OnErrorAlertDismissed {
        void onErrorAlertDismissed();
    }

    public static ErrorInfo createErrorInfo(int errorType, Context context, boolean hasHighSpeedConnection) {
        MusicPreferences musicPreferences = Factory.getMusicPreferences(context);
        boolean isStreamOnlyOnWifi = musicPreferences.isStreamOnlyOnWifi();
        Account syncAccount = musicPreferences.getSyncAccount();
        ErrorInfo errorInfo = new ErrorInfo();
        if (errorType == 24) {
            errorInfo.setAlertText(context.getString(R.string.playback_failed_title), context.getString(R.string.playback_failed));
            errorInfo.setNotificationText(context.getString(R.string.playback_failed_title), context.getString(R.string.playback_failed));
            errorInfo.setInlineText(R.string.playback_failed);
        } else if (errorType != 25) {
            boolean z = true;
            switch (errorType) {
                case 2:
                    errorInfo.setAlertText(context.getString(R.string.stream_error_title), context.getString(R.string.stream_error_no_space_available));
                    errorInfo.setNotificationText(context.getString(R.string.stream_error_title), context.getString(R.string.stream_error_no_space_available));
                    errorInfo.setInlineText(R.string.stream_error_no_space_available);
                    break;
                case 3:
                    if ((!isStreamOnlyOnWifi || hasHighSpeedConnection) ? false : false) {
                        errorInfo.setAlertText(context.getString(R.string.stream_error_title), context.getString(R.string.stream_error_only_on_wifi));
                        errorInfo.setNotificationText(context.getString(R.string.stream_error_title), context.getString(R.string.stream_error_only_on_wifi));
                        errorInfo.setInlineText(R.string.stream_error_only_on_wifi);
                        break;
                    } else {
                        errorInfo.setAlertText(context.getString(R.string.stream_error_title), context.getString(R.string.stream_error_no_connection));
                        errorInfo.setNotificationText(context.getString(R.string.stream_error_title), context.getString(R.string.stream_error_no_connection));
                        errorInfo.setInlineText(R.string.stream_error_no_connection);
                        break;
                    }
                case 4:
                    errorInfo.setAlertText(context.getString(R.string.stream_error_unauthorized_title), context.getString(R.string.stream_error_unauthorized));
                    errorInfo.setNotificationText(context.getString(R.string.stream_error_unauthorized_title), context.getString(R.string.stream_error_unauthorized));
                    errorInfo.setInlineText(R.string.stream_error_unauthorized);
                    break;
                case 5:
                    errorInfo.setAlertText(context.getString(R.string.stream_error_device_not_authorized_short), context.getString(R.string.stream_error_device_not_authorized));
                    errorInfo.setNotificationText(context.getString(R.string.stream_error_device_not_authorized_notification_short), context.getString(R.string.stream_error_device_not_authorized_notification));
                    errorInfo.setNeutralButtonAction(-1, R.string.stream_error_device_not_authorized_not_now_button);
                    errorInfo.setPositiveButtonAction(R.string.stream_error_device_not_authorized_link, R.string.stream_error_device_not_authorized_manage_devices_button);
                    errorInfo.setInlineText(R.string.stream_error_device_not_authorized_short);
                    if (syncAccount != null) {
                        errorInfo.setHttpParamAccountName(syncAccount.name);
                        break;
                    } else {
                        Log.w("ErrorInfo", "Failed to retrieve account name");
                        break;
                    }
                case 6:
                    errorInfo.setAlertText(context.getString(R.string.stream_error_another_stream_being_played_short), context.getString(R.string.stream_error_another_stream_being_played));
                    errorInfo.setNotificationText(context.getString(R.string.stream_error_another_stream_being_played_notification_short), context.getString(R.string.stream_error_another_stream_being_played_notification));
                    errorInfo.setHelp(R.string.too_many_devices_help_link);
                    errorInfo.setInlineText(R.string.stream_error_another_stream_being_played_short);
                    break;
                case 7:
                    errorInfo.setAlertText(context.getString(R.string.stream_error_rate_limit_reached_short), context.getString(R.string.stream_error_rate_limit_reached));
                    errorInfo.setNotificationText(context.getString(R.string.stream_error_rate_limit_reached_notification_short), context.getString(R.string.stream_error_rate_limit_reached_notification));
                    errorInfo.setHelp(R.string.too_many_devices_help_link);
                    errorInfo.setInlineText(R.string.stream_error_rate_limit_reached_short);
                    break;
                case 8:
                    errorInfo.setAlertText(context.getString(R.string.stream_error_title), context.getString(R.string.fail_to_start_stream));
                    errorInfo.setNotificationText(context.getString(R.string.stream_error_title), context.getString(R.string.fail_to_start_stream));
                    errorInfo.setInlineText(R.string.fail_to_start_stream);
                    break;
                default:
                    switch (errorType) {
                        case 14:
                            errorInfo.setAlertText(context.getString(R.string.cast_error_sideloaded_content_short), context.getString(R.string.cast_error_sideloaded_content));
                            errorInfo.setNotificationText(context.getString(R.string.cast_error_sideloaded_content_notification_short), context.getString(R.string.cast_error_sideloaded_content_notification));
                            errorInfo.setInlineText(R.string.cast_error_sideloaded_content_short);
                            errorInfo.setPositiveButtonAction(R.string.cast_error_sideloaded_content_help_link, R.string.cast_error_sideloaded_content_learn_more);
                            errorInfo.setNeutralButtonAction(-1, R.string.cast_error_sideloaded_content_okay);
                            break;
                        case 15:
                            errorInfo.setAlertText(context.getString(R.string.cast_error_shared_content_short), context.getString(R.string.cast_error_shared_content));
                            errorInfo.setNotificationText(context.getString(R.string.cast_error_shared_content_notification_short), context.getString(R.string.cast_error_shared_content_notification));
                            errorInfo.setInlineText(R.string.cast_error_shared_content_short);
                            break;
                        case 16:
                            int i = Gservices.getInt(context.getContentResolver(), "music_nautlus_offline_status_ttl_days", 30);
                            errorInfo.setAlertText(context.getString(R.string.stream_error_stale_nautilus_state_short), context.getString(R.string.stream_error_stale_nautilus_state, Integer.valueOf(i)));
                            errorInfo.setNotificationText(context.getString(R.string.stream_error_stale_nautilus_state_notification_short), context.getString(R.string.stream_error_stale_nautilus_state_notification, Integer.valueOf(i)));
                            errorInfo.setInlineText(R.string.stream_error_stale_nautilus_state_short);
                            errorInfo.setPositiveButtonAction(R.string.stream_error_stale_nautilus_refresh_link, R.string.stream_error_stale_nautilus_refresh_button);
                            break;
                        case 17:
                            errorInfo.setAlertText(context.getString(R.string.stream_error_version_blacklisted_short), context.getString(R.string.stream_error_version_blacklisted));
                            errorInfo.setNotificationText(context.getString(R.string.stream_error_version_blacklisted_notification_short), context.getString(R.string.stream_error_version_blacklisted_notification));
                            errorInfo.setInlineText(R.string.stream_error_version_blacklisted_short);
                            errorInfo.setPositiveButtonAction(R.string.stream_error_version_blacklisted_update_link, R.string.stream_error_version_blacklisted_update_button);
                            errorInfo.setNeutralButtonAction(-1, R.string.stream_error_version_blacklisted_dont_update_button);
                            break;
                        default:
                            com.google.android.music.playback2.client.PlaybackState playbackState = PlaybackClient.getInstance(context).getPlaybackState();
                            if (playbackState.domain != null && !playbackState.domain.isDefaultDomain()) {
                                errorInfo.setAlertText(context.getString(R.string.stream_error_title), context.getString(R.string.fail_to_start_stream));
                                errorInfo.setNotificationText(context.getString(R.string.stream_error_title), context.getString(R.string.fail_to_start_stream));
                                errorInfo.setInlineText(R.string.fail_to_start_stream);
                                break;
                            } else {
                                errorInfo.setAlertText(context.getString(R.string.playback_failed_title), context.getString(R.string.playback_failed));
                                errorInfo.setNotificationText(context.getString(R.string.playback_failed_title), context.getString(R.string.playback_failed));
                                errorInfo.setInlineText(R.string.playback_failed);
                                break;
                            }
                    }
            }
        } else {
            errorInfo.setAlertText(context.getString(R.string.playback_failed_check_permissions_title), context.getString(R.string.playback_failed_check_permissions));
            errorInfo.setNotificationText(context.getString(R.string.playback_failed_check_permissions_title), context.getString(R.string.playback_failed_check_permissions));
            errorInfo.setInlineText(R.string.audio_preview_failed_permissions_toast);
        }
        return errorInfo;
    }

    public void setAlertText(String title, String message) {
        this.mAlertTitle = title;
        this.mAlertMessage = message;
    }

    public void setNotificationText(String title, String message) {
        this.mNotificationTitle = title;
        this.mNotificationMessage = message;
    }

    public void setHelp(int helpUriResId) {
        this.mHelpUriResId = helpUriResId;
    }

    public void setNeutralButtonAction(int actionUriId, int buttonId) {
        this.mNeutralButtonActionUriId = actionUriId;
        this.mNeutralButtonResId = buttonId;
    }

    public void setPositiveButtonAction(int actionUriId, int buttonId) {
        this.mPositivetButtonActionUriId = actionUriId;
        this.mPositiveButtonResId = buttonId;
    }

    public void setHttpParamAccountName(String accountName) {
        this.mHttpParamAccountName = accountName;
    }

    public void setInlineText(int messageId) {
        this.mInlineResId = messageId;
    }

    public boolean canShowAlert() {
        return (TextUtils.isEmpty(this.mAlertMessage) || TextUtils.isEmpty(this.mAlertTitle)) ? false : true;
    }

    public boolean canShowNotification() {
        return (TextUtils.isEmpty(this.mNotificationTitle) || TextUtils.isEmpty(this.mNotificationMessage)) ? false : true;
    }

    public boolean hasHelp() {
        return this.mHelpUriResId != -1;
    }

    public boolean hasNeutrualAction() {
        return this.mNeutralButtonActionUriId != -1;
    }

    public boolean hasPositiveAction() {
        return this.mPositivetButtonActionUriId != -1;
    }

    public String getAlertTitle() {
        return this.mAlertTitle;
    }

    public String getAlertMessage() {
        return this.mAlertMessage;
    }

    public String getNotificationTitle() {
        return this.mNotificationTitle;
    }

    public String getNotificationMessage() {
        return this.mNotificationMessage;
    }

    public int getHelpUriResId() {
        return this.mHelpUriResId;
    }

    public int getHelpButtonResId() {
        return DEFAULT_HELP_BUTTON_ID;
    }

    public int getNeutralButtonActionUri() {
        return this.mNeutralButtonActionUriId;
    }

    public int getNeutralButtonResId() {
        return this.mNeutralButtonResId;
    }

    public int getPositiveButtonActionUri() {
        return this.mPositivetButtonActionUriId;
    }

    public String geHttpParamAccountName() {
        return this.mHttpParamAccountName;
    }

    public int getPositiveButtonResId() {
        return this.mPositiveButtonResId;
    }

    public Notification createNotification(Context context) {
        PendingIntent createLaunchAppPendingIntent;
        String str = null;
        if (canShowNotification()) {
            if (hasNeutrualAction()) {
                str = context.getString(getNeutralButtonActionUri());
            } else if (hasPositiveAction()) {
                str = context.getString(getPositiveButtonActionUri());
            }
            if (TextUtils.isEmpty(str) && hasHelp()) {
                str = context.getString(getHelpUriResId());
            }
            if (str != null) {
                Intent intent = new Intent("android.intent.action.VIEW");
                intent.setData(MusicUtils.buildUriWithAccountName(str, geHttpParamAccountName()));
                intent.setFlags(268435456);
                createLaunchAppPendingIntent = PendingIntent.getActivity(context, 0, intent, 0);
            } else {
                createLaunchAppPendingIntent = AppNavigationHelper.createLaunchAppPendingIntent(context);
            }
            NotificationCompat.Builder builder = new NotificationCompat.Builder(context, "playback_v1");
            builder.setWhen(System.currentTimeMillis());
            builder.setAutoCancel(true);
            builder.setOnlyAlertOnce(true);
            builder.setTicker(getNotificationTitle());
            builder.setContentTitle(getNotificationTitle());
            builder.setContentText(getNotificationMessage());
            builder.setStyle(new NotificationCompat.BigTextStyle().bigText(getNotificationMessage()));
            builder.setSmallIcon(17301624);
            builder.setContentIntent(createLaunchAppPendingIntent);
            return builder.build();
        }
        return null;
    }

    public AlertDialog createAlert(final Activity activity, final OnErrorAlertDismissed dismissedListener) {
        int neutralButtonResId;
        final int i;
        if (!canShowAlert()) {
            return null;
        }
        AlertDialog.Builder builder = new AlertDialog.Builder(activity);
        builder.setMessage(getAlertMessage());
        builder.setTitle(getAlertTitle());
        int positiveButtonResId = getPositiveButtonResId();
        final int positiveButtonActionUri = getPositiveButtonActionUri();
        if (positiveButtonResId != -1) {
            builder.setPositiveButton(positiveButtonResId, new DialogInterface.OnClickListener(this) { // from class: com.google.android.music.playback.ErrorInfo.1
                @Override // android.content.DialogInterface.OnClickListener
                public void onClick(DialogInterface dialog, int which) {
                    int i2 = positiveButtonActionUri;
                    if (i2 != -1) {
                        if (i2 == R.string.stream_error_device_not_authorized_link) {
                            AppNavigationHelper.tryStartManageDevices(activity, true);
                        } else if (positiveButtonActionUri == R.string.stream_error_stale_nautilus_refresh_link) {
                            Object obj = new Object();
                            try {
                                SyncManager.requestSyncUserInitiated(MusicPreferences.getMusicPreferences(activity, obj));
                            } finally {
                                MusicPreferences.releaseMusicPreferences(obj);
                            }
                        } else if (positiveButtonActionUri == R.string.stream_error_version_blacklisted_update_link) {
                            Finsky.startUpdateAppActivity(activity);
                        } else if (positiveButtonActionUri == R.string.cast_error_sideloaded_content_help_link) {
                            AppNavigationHelper.openHelpLink(activity, activity.getString(positiveButtonActionUri));
                        } else {
                            int i3 = positiveButtonActionUri;
                            StringBuilder sb = new StringBuilder(40);
                            sb.append("Unknown positiveActionUriId: ");
                            sb.append(i3);
                            Log.wtf("ErrorInfo", sb.toString());
                        }
                    }
                    OnErrorAlertDismissed onErrorAlertDismissed = dismissedListener;
                    if (onErrorAlertDismissed != null) {
                        onErrorAlertDismissed.onErrorAlertDismissed();
                    }
                }
            });
        }
        if (hasNeutrualAction()) {
            neutralButtonResId = getNeutralButtonResId();
            i = getNeutralButtonActionUri();
        } else if (hasHelp()) {
            neutralButtonResId = getHelpButtonResId();
            i = getHelpUriResId();
        } else {
            neutralButtonResId = getNeutralButtonResId();
            i = -1;
        }
        if (neutralButtonResId != -1) {
            builder.setNeutralButton(neutralButtonResId, new DialogInterface.OnClickListener(this) { // from class: com.google.android.music.playback.ErrorInfo.2
                @Override // android.content.DialogInterface.OnClickListener
                public void onClick(DialogInterface dialog, int which) {
                    if (i != -1) {
                        AppNavigationHelper.tryStartManageDevices(activity, false);
                    }
                    OnErrorAlertDismissed onErrorAlertDismissed = dismissedListener;
                    if (onErrorAlertDismissed != null) {
                        onErrorAlertDismissed.onErrorAlertDismissed();
                    }
                }
            });
        }
        builder.setOnCancelListener(new DialogInterface.OnCancelListener(this) { // from class: com.google.android.music.playback.ErrorInfo.3
            @Override // android.content.DialogInterface.OnCancelListener
            public void onCancel(DialogInterface dialog) {
                OnErrorAlertDismissed onErrorAlertDismissed = dismissedListener;
                if (onErrorAlertDismissed != null) {
                    onErrorAlertDismissed.onErrorAlertDismissed();
                }
            }
        });
        return builder.create();
    }
}
