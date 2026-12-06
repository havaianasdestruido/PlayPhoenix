package com.google.wireless.android.finsky.dfe.proto2api;

import com.google.protobuf.Internal;

/* loaded from: classes2.dex */
public enum NotificationCenterMessageState implements Internal.EnumLite {
    UNKNOWN_NOTIFICATION_CENTER_STATE(0),
    UNREAD(1),
    READ(2),
    REMOVED(3);
    
    private static final Internal.EnumLiteMap<NotificationCenterMessageState> internalValueMap = new Internal.EnumLiteMap<NotificationCenterMessageState>() { // from class: com.google.wireless.android.finsky.dfe.proto2api.NotificationCenterMessageState.1
        @Override // com.google.protobuf.Internal.EnumLiteMap
        public NotificationCenterMessageState findValueByNumber(int number) {
            return NotificationCenterMessageState.forNumber(number);
        }
    };
    private final int value;

    @Override // com.google.protobuf.Internal.EnumLite
    public final int getNumber() {
        return this.value;
    }

    public static NotificationCenterMessageState forNumber(int value) {
        if (value != 0) {
            if (value != 1) {
                if (value != 2) {
                    if (value == 3) {
                        return REMOVED;
                    }
                    return null;
                }
                return READ;
            }
            return UNREAD;
        }
        return UNKNOWN_NOTIFICATION_CENTER_STATE;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "<" + getClass().getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + getNumber() + " name=" + name() + '>';
    }

    NotificationCenterMessageState(int value) {
        this.value = value;
    }
}
