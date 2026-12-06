package com.google.android.music.sync.google.gcm.message;

import android.os.Bundle;
import android.support.v4.app.NotificationCompat;
import android.text.TextUtils;
import com.google.android.music.sync.google.gcm.message.GcmMessage;

/* loaded from: classes2.dex */
public class DeviceGroupNotificationDismissalMessage implements GcmMessage {
    private String mEmail;
    private String mNotificationId;

    public DeviceGroupNotificationDismissalMessage(String notificationId, String email) {
        if (TextUtils.isEmpty(notificationId)) {
            throw new IllegalArgumentException("notification id cannot be empty");
        }
        if (TextUtils.isEmpty(email)) {
            throw new IllegalArgumentException("email cannot be empty");
        }
        this.mNotificationId = notificationId;
        this.mEmail = email;
    }

    public static DeviceGroupNotificationDismissalMessage parse(Bundle bundle) throws ParsingException {
        String string = bundle.getString("type");
        if (!GcmMessage.MessageType.DISMISSAL.getMessageTypeString().equals(string)) {
            throw new ParsingException(String.format("Expected type to be: %s, was: %s: ", GcmMessage.MessageType.DISMISSAL.getMessageTypeString(), string));
        }
        String string2 = bundle.getString("notification_id");
        String string3 = bundle.getString(NotificationCompat.CATEGORY_EMAIL);
        if (TextUtils.isEmpty(string2)) {
            throw new ParsingException("notification id cannot be empty");
        }
        if (TextUtils.isEmpty(string3)) {
            throw new ParsingException("email cannot be empty");
        }
        return new DeviceGroupNotificationDismissalMessage(string2, string3);
    }

    @Override // com.google.android.music.sync.google.gcm.message.GcmMessage
    public GcmMessage.MessageType getMessageType() {
        return GcmMessage.MessageType.DISMISSAL;
    }

    public Bundle toBundle() {
        Bundle bundle = new Bundle();
        bundle.putString("type", getMessageType().getMessageTypeString());
        bundle.putString(NotificationCompat.CATEGORY_EMAIL, this.mEmail);
        bundle.putString("notification_id", this.mNotificationId);
        return bundle;
    }

    public String getNotificationId() {
        return this.mNotificationId;
    }

    @Override // com.google.android.music.sync.google.gcm.message.GcmMessage
    public String getEmail() {
        return this.mEmail;
    }
}
