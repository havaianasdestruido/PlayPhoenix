package com.google.apps.framework.data;

import com.google.protobuf.Internal;

/* loaded from: classes2.dex */
public enum FrontendMethodType implements Internal.EnumLite {
    UNKNOWN_FRONTEND_METHOD_TYPE(0),
    FETCH(1),
    MUTATE(2);
    
    private static final Internal.EnumLiteMap<FrontendMethodType> internalValueMap = new Internal.EnumLiteMap<FrontendMethodType>() { // from class: com.google.apps.framework.data.FrontendMethodType.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.google.protobuf.Internal.EnumLiteMap
        public FrontendMethodType findValueByNumber(int number) {
            return FrontendMethodType.forNumber(number);
        }
    };
    private final int value;

    @Override // com.google.protobuf.Internal.EnumLite
    public final int getNumber() {
        return this.value;
    }

    public static FrontendMethodType forNumber(int value) {
        if (value != 0) {
            if (value != 1) {
                if (value == 2) {
                    return MUTATE;
                }
                return null;
            }
            return FETCH;
        }
        return UNKNOWN_FRONTEND_METHOD_TYPE;
    }

    public static Internal.EnumLiteMap<FrontendMethodType> internalGetValueMap() {
        return internalValueMap;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "<" + getClass().getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + getNumber() + " name=" + name() + '>';
    }

    FrontendMethodType(int value) {
        this.value = value;
    }
}
