package com.google.android.music.messages.models;

import com.google.wireless.android.skyjam.proto.log.client.nano.PlayMusicLogClient;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.internal.play.music.innerjam.v1.MessageV1Proto;

/* loaded from: classes2.dex */
public enum MessageSlot implements Parcelable {
    UNKNOWN(MessageV1Proto.MessageSlot.MESSAGE_SLOT_UNSPECIFIED, "UNKNOWN", PlayMusicLogClient.PlaylogMusicClientExtension.Section.UNKNOWN_SECTION),
    LISTEN_NOW(MessageV1Proto.MessageSlot.LISTEN_NOW, "LISTEN_NOW", PlayMusicLogClient.PlaylogMusicClientExtension.Section.UNKNOWN_SECTION),
    QUICK_PLAY(MessageV1Proto.MessageSlot.QUICK_PLAY, "QUICK_PLAY", PlayMusicLogClient.PlaylogMusicClientExtension.Section.THRILLER),
    SYSTEM_NOTIFICATION_AREA_BEST_GUESS(MessageV1Proto.MessageSlot.SYSTEM_NOTIFICATION_AREA_BEST_GUESS, "SYSTEM_NOTIFICATION_AREA_BEST_GUESS", PlayMusicLogClient.PlaylogMusicClientExtension.Section.UNKNOWN_SECTION);
    
    public static final Parcelable.Creator<MessageSlot> CREATOR = new Parcelable.Creator<MessageSlot>() { // from class: com.google.android.music.messages.models.MessageSlot.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public MessageSlot[] newArray(int size) {
            return new MessageSlot[size];
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public MessageSlot createFromParcel(Parcel source) {
            return MessageSlot.values()[source.readInt()];
        }
    };
    private final PlayMusicLogClient.PlaylogMusicClientExtension.Section mCardLoggingSection;
    private final MessageV1Proto.MessageSlot mCloudSlot;
    private final String mContentSlot;

    MessageSlot(MessageV1Proto.MessageSlot cloudSlot, String contentSlot, PlayMusicLogClient.PlaylogMusicClientExtension.Section cardLoggingSection) {
        this.mCloudSlot = cloudSlot;
        this.mContentSlot = contentSlot;
        this.mCardLoggingSection = cardLoggingSection;
    }

    public MessageV1Proto.MessageSlot getCloudSlot() {
        return this.mCloudSlot;
    }

    public String getContentSlot() {
        return this.mContentSlot;
    }

    public PlayMusicLogClient.PlaylogMusicClientExtension.Section getCardLoggingSection() {
        return this.mCardLoggingSection;
    }

    public static MessageSlot fromContentSlot(String contentSlot) {
        MessageSlot[] values;
        for (MessageSlot messageSlot : values()) {
            if (messageSlot.getContentSlot().equals(contentSlot)) {
                return messageSlot;
            }
        }
        return UNKNOWN;
    }

    public static MessageSlot parseFromContentSlotString(String contentSlot) {
        if (contentSlot == null) {
            return UNKNOWN;
        }
        return fromContentSlot(contentSlot);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(ordinal());
    }
}
