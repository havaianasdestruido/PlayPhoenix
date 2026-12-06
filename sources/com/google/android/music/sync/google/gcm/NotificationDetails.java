package com.google.android.music.sync.google.gcm;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.music.cloudclient.GetNotificationResponse;
import com.google.common.base.Preconditions;

/* loaded from: classes2.dex */
public class NotificationDetails implements Parcelable {
    public static final Parcelable.Creator<NotificationDetails> CREATOR = new Parcelable.Creator<NotificationDetails>() { // from class: com.google.android.music.sync.google.gcm.NotificationDetails.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public NotificationDetails createFromParcel(Parcel parcel) {
            return new NotificationDetails(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public NotificationDetails[] newArray(int i) {
            return new NotificationDetails[0];
        }
    };
    private String mBody;
    private String mClickUrl;
    private boolean mIsWelcomeNotification;
    private String mNotificationId;
    private String mPcampaignId;
    private boolean mShouldRouteClickUrlInternally;
    private String mTitle;

    /* loaded from: classes2.dex */
    public static class ParsingException extends Exception {
        public ParsingException(String message) {
            super(message);
        }

        public ParsingException(String message, Throwable cause) {
            super(message, cause);
        }
    }

    /* loaded from: classes2.dex */
    public static class UnsupportedClickActionException extends ParsingException {
        public UnsupportedClickActionException(String message) {
            super(message);
        }
    }

    public NotificationDetails(String notificationId, boolean isWelcomeNotification, String pcampaignId, String title, String body, String clickUrl, boolean shouldRouteClickUrlInternally) {
        if (TextUtils.isEmpty(notificationId)) {
            throw new IllegalArgumentException("Notification id cannot be empty");
        }
        if (TextUtils.isEmpty(pcampaignId)) {
            throw new IllegalArgumentException("Pcampaign id cannot be empty");
        }
        if (TextUtils.isEmpty(title)) {
            throw new IllegalArgumentException("Title cannot be empty");
        }
        if (TextUtils.isEmpty(body)) {
            throw new IllegalArgumentException("Body cannot be empty");
        }
        if (TextUtils.isEmpty(clickUrl)) {
            throw new IllegalArgumentException("Click URL cannot be empty");
        }
        this.mNotificationId = notificationId;
        this.mIsWelcomeNotification = isWelcomeNotification;
        this.mPcampaignId = pcampaignId;
        this.mTitle = title;
        this.mBody = body;
        this.mClickUrl = clickUrl;
        this.mShouldRouteClickUrlInternally = shouldRouteClickUrlInternally;
    }

    public NotificationDetails(Parcel parcel) {
        this.mNotificationId = parcel.readString();
        this.mIsWelcomeNotification = parcel.readInt() == 1;
        this.mPcampaignId = parcel.readString();
        this.mTitle = parcel.readString();
        this.mBody = parcel.readString();
        this.mClickUrl = parcel.readString();
        this.mShouldRouteClickUrlInternally = parcel.readInt() == 1;
    }

    public String getNotificationId() {
        return this.mNotificationId;
    }

    public boolean isWelcomeNotification() {
        return this.mIsWelcomeNotification;
    }

    public String getPcampaignId() {
        return this.mPcampaignId;
    }

    public String getTitle() {
        return this.mTitle;
    }

    public String getBody() {
        return this.mBody;
    }

    public String getClickUrl() {
        return this.mClickUrl;
    }

    public boolean shouldRouteClickUrlInternally() {
        return this.mShouldRouteClickUrlInternally;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.mNotificationId);
        parcel.writeInt(this.mIsWelcomeNotification ? 1 : 0);
        parcel.writeString(this.mPcampaignId);
        parcel.writeString(this.mTitle);
        parcel.writeString(this.mBody);
        parcel.writeString(this.mClickUrl);
        parcel.writeInt(this.mShouldRouteClickUrlInternally ? 1 : 0);
    }

    public static NotificationDetails fromGetNotificationResponse(GetNotificationResponse response) throws ParsingException {
        boolean z;
        Preconditions.checkNotNull(response);
        if (!GetNotificationResponse.areCustomObjectFieldsSet(response)) {
            String valueOf = String.valueOf(response);
            StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 26);
            sb.append("incomplete notification: \n");
            sb.append(valueOf);
            Log.e("MusicNtfctnDetails", sb.toString());
            throw new ParsingException("GetNotificationResponse was missing required fields");
        }
        GetNotificationResponse.Notification notification = response.mNotification;
        int i = notification.mNotificationDetails.mClickAction.mClickActionType;
        if (i == 1) {
            z = true;
        } else if (i == 2) {
            z = false;
        } else {
            int i2 = notification.mNotificationDetails.mClickAction.mClickActionType;
            StringBuilder sb2 = new StringBuilder(41);
            sb2.append("Unsupported click action type:");
            sb2.append(i2);
            String sb3 = sb2.toString();
            Log.e("MusicNtfctnDetails", sb3);
            throw new UnsupportedClickActionException(sb3);
        }
        try {
            return new NotificationDetails(notification.mNotificationId, response.mNotification.isWelcomeNotification(), notification.mPcampaignId, notification.mNotificationDetails.mTitle, notification.mNotificationDetails.mBody, notification.mNotificationDetails.mClickAction.mDetails.mLinkUrl, z);
        } catch (IllegalArgumentException e) {
            throw new ParsingException("GetNotificationsResponse had illegal values for required fields", e);
        }
    }
}
