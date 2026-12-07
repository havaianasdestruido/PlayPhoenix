package com.google.android.music.messages;

import com.google.wireless.android.skyjam.proto.log.client.nano.PlayMusicLogClient;

import com.google.android.music.eventlog.MusicEventLogger;
import com.google.android.music.messages.models.MessageSlot;
import com.google.android.music.models.innerjam.elements.Action;
import com.google.android.music.models.innerjam.renderers.Message;
import java.util.List;

/* loaded from: classes2.dex */
public class MessageEventLogger {
    private MusicEventLogger mMusicEventLogger;

    public MessageEventLogger(MusicEventLogger musicEventLogger) {
        this.mMusicEventLogger = musicEventLogger;
    }

    public void logImpression(Message message, MessageSlot messageSlot) {
        if (message.getCompatibilityLoggingTokens() != null) {
            if (message.getSystemNotificationMessage() != null) {
                String notificationPcampaignId = message.getCompatibilityLoggingTokens().getNotificationPcampaignId();
                this.mMusicEventLogger.logNotificationFetchedEvent(notificationPcampaignId, true, PlayMusicLogClient.PlaylogMusicClientExtension.NotificationEventInfo.FetchedNotificationInfo.UnavailableReason.UNKNOWN_REASON, notificationPcampaignId);
                this.mMusicEventLogger.logNotificationShownEvent(notificationPcampaignId);
            } else {
                this.mMusicEventLogger.logTutorialCardImpression(message.getCompatibilityLoggingTokens().getInfoCardCollectionType(), messageSlot.getCardLoggingSection());
            }
        }
        this.mMusicEventLogger.logInnerjamImpressionAsync(message.getRenderContext().getLogToken());
    }

    public void logClick(Message message, MessageSlot messageSlot) {
        if (message.getCompatibilityLoggingTokens() != null) {
            if (message.getSystemNotificationMessage() != null) {
                String notificationPcampaignId = message.getCompatibilityLoggingTokens().getNotificationPcampaignId();
                this.mMusicEventLogger.logNotificationClickedEvent(notificationPcampaignId, notificationPcampaignId, "", true);
            } else {
                this.mMusicEventLogger.logTutorialCardClick(message.getCompatibilityLoggingTokens().getInfoCardCollectionType(), 1, messageSlot.getCardLoggingSection());
            }
        }
        this.mMusicEventLogger.logInnerjamClickAsync(message.getRenderContext().getLogToken());
    }

    public void logDismiss(Message message, MessageSlot messageSlot, PlayMusicLogClient.PlaylogMusicClientExtension.NotificationEventInfo.DismissedInfo.DismissedReason dismissedReason) {
        if (message.getCompatibilityLoggingTokens() != null) {
            if (message.getSystemNotificationMessage() != null) {
                this.mMusicEventLogger.logNotificationDismissedEvent(message.getCompatibilityLoggingTokens().getNotificationPcampaignId(), dismissedReason);
            } else {
                this.mMusicEventLogger.logTutorialCardClick(message.getCompatibilityLoggingTokens().getInfoCardCollectionType(), 0, messageSlot.getCardLoggingSection());
            }
        }
        this.mMusicEventLogger.logInnerjamDismissAsync(message.getRenderContext().getLogToken());
    }

    public void logDismiss(Message message, MessageSlot messageSlot) {
        logDismiss(message, messageSlot, PlayMusicLogClient.PlaylogMusicClientExtension.NotificationEventInfo.DismissedInfo.DismissedReason.DISMISSED);
    }

    public void logAction(Message message, MessageSlot messageSlot, List<Action> actions) {
        if (actions.size() == 0) {
            return;
        }
        if (actions.size() == 1 && actions.get(0).getDismissalOption() != null) {
            logDismiss(message, messageSlot);
        } else {
            logClick(message, messageSlot);
        }
    }
}
