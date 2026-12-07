package com.google.android.music.messages;

import com.google.wireless.android.skyjam.proto.log.client.nano.PlayMusicLogClient;

import android.app.NotificationManager;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.google.android.music.Factory;
import com.google.android.music.innerjam.actions.ActionContext;
import com.google.android.music.innerjam.actions.ActionRegistry;
import com.google.android.music.messages.models.MessageSlot;
import com.google.android.music.models.innerjam.elements.Action;
import com.google.android.music.models.innerjam.renderers.IconTextButtonDescriptor;
import com.google.android.music.models.innerjam.renderers.Message;
import com.google.android.music.notifications.NotificationId;
import com.google.android.music.preferences.MusicPreferences;
import com.google.android.music.sync.google.gcm.IntentUtils;
import com.google.common.base.Preconditions;

/* loaded from: classes2.dex */
public class SystemNotificationMessageBroadcastReceiver extends BroadcastReceiver {
    ActionRegistry mActionRegistry;
    private Context mContext;
    MessageEventLogger mMessageEventLogger;
    MusicPreferences mMusicPreferences;
    NotificationManager mNotificationManager;

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        injectDependencies(context);
        if ("notification-click".equals(intent.getAction())) {
            onNotificationClick((MessageSlot) IntentUtils.getParcelable(intent, "message-slot"), (Message) IntentUtils.getParcelable(intent, "message"), (NotificationId) IntentUtils.getParcelable(intent, "notification-id"));
        } else if ("button-click".equals(intent.getAction())) {
            onButtonClick((MessageSlot) IntentUtils.getParcelable(intent, "message-slot"), (Message) IntentUtils.getParcelable(intent, "message"), intent.getIntExtra("button-index", -1), (NotificationId) IntentUtils.getParcelable(intent, "notification-id"));
        } else if ("dismiss".equals(intent.getAction())) {
            this.mMusicPreferences.incrementHeadphoneRecNoInteractionCount();
            onDismiss((MessageSlot) IntentUtils.getParcelable(intent, "message-slot"), (Message) IntentUtils.getParcelable(intent, "message"), PlayMusicLogClient.PlaylogMusicClientExtension.NotificationEventInfo.DismissedInfo.DismissedReason.DISMISSED);
        } else if ("com.google.android.music.HEADPHONE_NOTIFICATION_AUTOHIDE_TIMEOUT".equals(intent.getAction())) {
            this.mMusicPreferences.incrementHeadphoneRecNoInteractionCount();
            this.mNotificationManager.cancel(1337);
        }
        turnOffHeadphoneRecsIfInactive();
    }

    private void turnOffHeadphoneRecsIfInactive() {
        if (this.mMusicPreferences.noInteractionWithHeadphoneRecs()) {
            this.mMusicPreferences.setHeadphoneRecommendationNotificationEnabled(false);
        }
    }

    protected void injectDependencies(Context context) {
        this.mContext = context.getApplicationContext();
        if (this.mActionRegistry == null) {
            this.mActionRegistry = Factory.getActionRegistry(context);
        }
        if (this.mMessageEventLogger == null) {
            this.mMessageEventLogger = new MessageEventLogger(Factory.getMusicEventLogger(context));
        }
        if (this.mNotificationManager == null) {
            this.mNotificationManager = (NotificationManager) this.mContext.getSystemService("notification");
        }
        if (this.mMusicPreferences == null) {
            this.mMusicPreferences = Factory.getMusicPreferences(context);
        }
    }

    private void onNotificationClick(MessageSlot messageSlot, Message message, NotificationId notificationId) {
        Preconditions.checkNotNull(message, "message cannot be null");
        ActionContext build = ActionContext.newBuilder().setContext(this.mContext).build();
        for (Action action : message.getSystemNotificationMessage().getBodyClickActions()) {
            this.mActionRegistry.tryHandle(action, build);
        }
        this.mMusicPreferences.resetHeadphoneRecNoInteractionCount();
        this.mNotificationManager.cancel(notificationId.tag(), notificationId.id());
    }

    private void onButtonClick(MessageSlot messageSlot, Message message, int buttonIndex, NotificationId notificationId) {
        Preconditions.checkNotNull(message, "message cannot be null");
        boolean z = false;
        Preconditions.checkArgument(buttonIndex >= 0, "buttonIndex must be greater than 0");
        IconTextButtonDescriptor iconTextButtonDescriptor = message.getSystemNotificationMessage().getButtons().get(buttonIndex);
        ActionContext build = ActionContext.newBuilder().setContext(this.mContext).build();
        for (Action action : iconTextButtonDescriptor.getClickActions()) {
            this.mActionRegistry.tryHandle(action, build);
            if (!z && action.getStartPlayableItem() != null) {
                z = true;
            }
        }
        if (z) {
            this.mMusicPreferences.resetHeadphoneRecNoInteractionCount();
        } else {
            this.mMusicPreferences.incrementHeadphoneRecNoInteractionCount();
        }
        this.mMessageEventLogger.logAction(message, messageSlot, iconTextButtonDescriptor.getClickActions());
        this.mNotificationManager.cancel(notificationId.tag(), notificationId.id());
        onDismiss(messageSlot, message, PlayMusicLogClient.PlaylogMusicClientExtension.NotificationEventInfo.DismissedInfo.DismissedReason.CLICKED);
    }

    private void onDismiss(MessageSlot messageSlot, Message message, PlayMusicLogClient.PlaylogMusicClientExtension.NotificationEventInfo.DismissedInfo.DismissedReason dismissedReason) {
        this.mMessageEventLogger.logDismiss(message, messageSlot, dismissedReason);
    }
}
