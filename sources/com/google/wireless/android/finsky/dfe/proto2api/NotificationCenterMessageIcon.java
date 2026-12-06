package com.google.wireless.android.finsky.dfe.proto2api;

import com.google.protobuf.Internal;

/* loaded from: classes2.dex */
public enum NotificationCenterMessageIcon implements Internal.EnumLite {
    UNKNOWN_NOTIFICATION_CENTER_MESSAGE_ICON(0),
    DEFAULT_ICON(1),
    PROMOTION_GIFT(2),
    GENERIC_STORE_ICON(3);
    
    private static final Internal.EnumLiteMap<NotificationCenterMessageIcon> internalValueMap = new Internal.EnumLiteMap<NotificationCenterMessageIcon>() { // from class: com.google.wireless.android.finsky.dfe.proto2api.NotificationCenterMessageIcon.1
        @Override // com.google.protobuf.Internal.EnumLiteMap
        public NotificationCenterMessageIcon findValueByNumber(int number) {
            return NotificationCenterMessageIcon.forNumber(number);
        }
    };
    private final int value;

    @Override // com.google.protobuf.Internal.EnumLite
    public final int getNumber() {
        return this.value;
    }

    public static NotificationCenterMessageIcon forNumber(int value) {
        if (value != 0) {
            if (value != 1) {
                if (value != 2) {
                    if (value == 3) {
                        return GENERIC_STORE_ICON;
                    }
                    return null;
                }
                return PROMOTION_GIFT;
            }
            return DEFAULT_ICON;
        }
        return UNKNOWN_NOTIFICATION_CENTER_MESSAGE_ICON;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "<" + getClass().getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + getNumber() + " name=" + name() + '>';
    }

    NotificationCenterMessageIcon(int value) {
        this.value = value;
    }
}
