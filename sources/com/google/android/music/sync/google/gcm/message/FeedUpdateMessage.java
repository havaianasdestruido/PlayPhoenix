package com.google.android.music.sync.google.gcm.message;

import android.os.Bundle;
import android.support.v4.app.NotificationCompat;
import android.text.TextUtils;
import com.google.android.music.sync.google.gcm.message.GcmMessage;

/* loaded from: classes2.dex */
public class FeedUpdateMessage implements GcmMessage {
    private String mEmail;
    private final String mFeed;
    private String mJsonSyncHint;

    public FeedUpdateMessage(String feed, String jsonStringHint, String email) {
        if (TextUtils.isEmpty(feed)) {
            throw new IllegalArgumentException("feed cannot be empty");
        }
        if (TextUtils.isEmpty(email)) {
            throw new IllegalArgumentException("email cannot be empty");
        }
        this.mJsonSyncHint = jsonStringHint;
        this.mFeed = feed;
        this.mEmail = email;
    }

    public static FeedUpdateMessage parse(Bundle bundle) throws ParsingException {
        if (bundle == null) {
            throw new ParsingException("Bundle is null. Unable to parse to FeedUpdateMessage.");
        }
        String string = bundle.getString("type");
        String messageTypeString = GcmMessage.MessageType.FEED_UPDATE.getMessageTypeString();
        if (!messageTypeString.equals(string)) {
            throw new ParsingException(String.format("Expected type to be: %s, was: %s: ", messageTypeString, string));
        }
        String string2 = bundle.getString("feed");
        if (TextUtils.isEmpty(string2)) {
            throw new ParsingException("Unable to parse FeedUpdateMessage; \"feed\" cannot be empty.");
        }
        String string3 = bundle.getString(NotificationCompat.CATEGORY_EMAIL);
        if (TextUtils.isEmpty(string3)) {
            throw new ParsingException("Unable to parse FeedUpdateMessage; \"email\" cannot be empty.");
        }
        return new FeedUpdateMessage(string2, bundle.getString("sync_hint"), string3);
    }

    @Override // com.google.android.music.sync.google.gcm.message.GcmMessage
    public GcmMessage.MessageType getMessageType() {
        return GcmMessage.MessageType.FEED_UPDATE;
    }

    public String getJsonSyncHint() {
        return this.mJsonSyncHint;
    }

    public String getFeed() {
        return this.mFeed;
    }

    @Override // com.google.android.music.sync.google.gcm.message.GcmMessage
    public String getEmail() {
        return this.mEmail;
    }
}
