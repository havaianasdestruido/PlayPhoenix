package com.google.wireless.android.finsky.dfe.proto2api;

import com.google.protobuf.Internal;

/* loaded from: classes2.dex */
public enum LiveOpStatusDisplay implements Internal.EnumLite {
    TYPE_UNKNOWN(0),
    TIME_BASED(1),
    EMPTY(2);
    
    private static final Internal.EnumLiteMap<LiveOpStatusDisplay> internalValueMap = new Internal.EnumLiteMap<LiveOpStatusDisplay>() { // from class: com.google.wireless.android.finsky.dfe.proto2api.LiveOpStatusDisplay.1
        @Override // com.google.protobuf.Internal.EnumLiteMap
        public LiveOpStatusDisplay findValueByNumber(int number) {
            return LiveOpStatusDisplay.forNumber(number);
        }
    };
    private final int value;

    @Override // com.google.protobuf.Internal.EnumLite
    public final int getNumber() {
        return this.value;
    }

    public static LiveOpStatusDisplay forNumber(int value) {
        if (value != 0) {
            if (value != 1) {
                if (value == 2) {
                    return EMPTY;
                }
                return null;
            }
            return TIME_BASED;
        }
        return TYPE_UNKNOWN;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "<" + getClass().getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + getNumber() + " name=" + name() + '>';
    }

    LiveOpStatusDisplay(int value) {
        this.value = value;
    }
}
