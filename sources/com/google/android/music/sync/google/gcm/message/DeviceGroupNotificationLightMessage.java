package com.google.android.music.sync.google.gcm.message;

import android.os.Bundle;
import android.support.v4.app.NotificationCompat;
import android.text.TextUtils;
import androidx.work.Data;
import com.google.android.music.sync.google.gcm.message.GcmMessage;

/* loaded from: classes2.dex */
public class DeviceGroupNotificationLightMessage implements GcmMessage {
    private String mEmail;
    private boolean mIsTimeSensitive;
    private String mNotificationId;

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public interface Wrapper {
        String getString(String key);

        String getString(String key, String defaultValue);
    }

    public DeviceGroupNotificationLightMessage(String notificationId, String email, boolean isTimeSensitive) {
        if (TextUtils.isEmpty(notificationId)) {
            throw new IllegalArgumentException("notification id cannot be empty");
        }
        if (TextUtils.isEmpty(email)) {
            throw new IllegalArgumentException("email cannot be empty");
        }
        this.mNotificationId = notificationId;
        this.mEmail = email;
        this.mIsTimeSensitive = isTimeSensitive;
    }

    public static DeviceGroupNotificationLightMessage parse(Bundle bundle) throws ParsingException {
        return parse(new BundleWrapper(bundle));
    }

    public static DeviceGroupNotificationLightMessage parse(Data data) throws ParsingException {
        return parse(new DataWrapper(data));
    }

    private static DeviceGroupNotificationLightMessage parse(Wrapper wrapped) throws ParsingException {
        String string = wrapped.getString("type");
        boolean z = true;
        if (!GcmMessage.MessageType.LIGHT_NOTIFICATION.getMessageTypeString().equals(string)) {
            throw new ParsingException(String.format("Expected type to be: %s, was: %s: ", GcmMessage.MessageType.LIGHT_NOTIFICATION.getMessageTypeString(), string));
        }
        String string2 = wrapped.getString("notification_id");
        String string3 = wrapped.getString(NotificationCompat.CATEGORY_EMAIL);
        String string4 = wrapped.getString("time_sensitive", "false");
        if (!"true".equals(string4)) {
            if ("false".equals(string4)) {
                z = false;
            } else {
                String valueOf = String.valueOf(string4);
                throw new ParsingException(valueOf.length() != 0 ? "time_sensitive contained invalid value: ".concat(valueOf) : new String("time_sensitive contained invalid value: "));
            }
        }
        if (TextUtils.isEmpty(string2)) {
            throw new ParsingException("notification id cannot be empty");
        }
        if (TextUtils.isEmpty(string3)) {
            throw new ParsingException("email cannot be empty");
        }
        return new DeviceGroupNotificationLightMessage(string2, string3, z);
    }

    public Data.Builder addToData(Data.Builder builder) {
        return builder.putString("type", getMessageType().getMessageTypeString()).putString(NotificationCompat.CATEGORY_EMAIL, this.mEmail).putString("notification_id", this.mNotificationId).putString("time_sensitive", Boolean.toString(this.mIsTimeSensitive));
    }

    @Override // com.google.android.music.sync.google.gcm.message.GcmMessage
    public GcmMessage.MessageType getMessageType() {
        return GcmMessage.MessageType.LIGHT_NOTIFICATION;
    }

    public String getNotificationId() {
        return this.mNotificationId;
    }

    @Override // com.google.android.music.sync.google.gcm.message.GcmMessage
    public String getEmail() {
        return this.mEmail;
    }

    public boolean isTimeSensitive() {
        return this.mIsTimeSensitive;
    }

    /* loaded from: classes2.dex */
    private static class BundleWrapper implements Wrapper {
        private final Bundle bundle;

        BundleWrapper(Bundle bundle) {
            this.bundle = bundle;
        }

        @Override // com.google.android.music.sync.google.gcm.message.DeviceGroupNotificationLightMessage.Wrapper
        public String getString(String key) {
            return this.bundle.getString(key);
        }

        @Override // com.google.android.music.sync.google.gcm.message.DeviceGroupNotificationLightMessage.Wrapper
        public String getString(String key, String defaultValue) {
            return this.bundle.getString(key, defaultValue);
        }
    }

    /* loaded from: classes2.dex */
    private static class DataWrapper implements Wrapper {
        private final Data data;

        DataWrapper(Data data) {
            this.data = data;
        }

        @Override // com.google.android.music.sync.google.gcm.message.DeviceGroupNotificationLightMessage.Wrapper
        public String getString(String key) {
            return this.data.getString(key);
        }

        @Override // com.google.android.music.sync.google.gcm.message.DeviceGroupNotificationLightMessage.Wrapper
        public String getString(String key, String defaultValue) {
            String string = this.data.getString(key);
            if (string == null) {
                return defaultValue;
            }
            return string;
        }
    }
}
