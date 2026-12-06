package com.google.android.music.messages.models;

import com.google.internal.play.music.innerjam.v1.MessageV1Proto;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes2.dex */
public enum MessageType {
    UNKNOWN(MessageV1Proto.MessageType.MESSAGE_TYPE_UNSPECIFIED, "UNKNOWN "),
    BOTTOM_SHEET(MessageV1Proto.MessageType.BOTTOM_SHEET, "BOTTOM_SHEET"),
    SYSTEM_NOTIFICATION(MessageV1Proto.MessageType.SYSTEM_NOTIFICATION, "SYSTEM_NOTIFICATION");
    
    private final MessageV1Proto.MessageType mCloudType;
    private final String mContentType;

    MessageType(MessageV1Proto.MessageType cloudType, String contentType) {
        this.mCloudType = cloudType;
        this.mContentType = contentType;
    }

    public MessageV1Proto.MessageType getCloudType() {
        return this.mCloudType;
    }

    public String getContentType() {
        return this.mContentType;
    }

    public static MessageType fromContentType(String contentType) {
        MessageType[] values;
        for (MessageType messageType : values()) {
            if (messageType.getContentType().equals(contentType)) {
                return messageType;
            }
        }
        return UNKNOWN;
    }

    public static MessageType parseFromContentTypeString(String contentType) {
        if (contentType == null) {
            return UNKNOWN;
        }
        return fromContentType(contentType);
    }

    public static List<MessageV1Proto.MessageType> toProtoListFromCloudType(List<MessageType> messageTypes) {
        ArrayList arrayList = new ArrayList();
        for (MessageType messageType : messageTypes) {
            arrayList.add(messageType.getCloudType());
        }
        return arrayList;
    }
}
