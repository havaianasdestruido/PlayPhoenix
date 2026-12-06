package com.google.play.takeout;

import com.google.protobuf.Internal;

/* loaded from: classes2.dex */
public enum SemanticType implements Internal.EnumLite {
    UNKNOWN_SEMANTIC_TYPE(0),
    TIME_MILLISECOND(1);
    
    private static final Internal.EnumLiteMap<SemanticType> internalValueMap = new Internal.EnumLiteMap<SemanticType>() { // from class: com.google.play.takeout.SemanticType.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.google.protobuf.Internal.EnumLiteMap
        public SemanticType findValueByNumber(int number) {
            return SemanticType.forNumber(number);
        }
    };
    private final int value;

    @Override // com.google.protobuf.Internal.EnumLite
    public final int getNumber() {
        return this.value;
    }

    public static SemanticType forNumber(int value) {
        if (value != 0) {
            if (value == 1) {
                return TIME_MILLISECOND;
            }
            return null;
        }
        return UNKNOWN_SEMANTIC_TYPE;
    }

    public static Internal.EnumLiteMap<SemanticType> internalGetValueMap() {
        return internalValueMap;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "<" + getClass().getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + getNumber() + " name=" + name() + '>';
    }

    SemanticType(int value) {
        this.value = value;
    }
}
