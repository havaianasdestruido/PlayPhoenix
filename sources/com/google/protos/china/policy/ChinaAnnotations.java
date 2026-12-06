package com.google.protos.china.policy;

import com.google.protobuf.DescriptorProtos;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.Internal;
import com.google.protobuf.WireFormat;

/* loaded from: classes2.dex */
public final class ChinaAnnotations {
    public static final GeneratedMessageLite.GeneratedExtension<DescriptorProtos.FieldOptions, PrcRestrictionTag> restricted = GeneratedMessageLite.newSingularGeneratedExtension(DescriptorProtos.FieldOptions.getDefaultInstance(), PrcRestrictionTag.PR_ALL_RESTRICTED, null, PrcRestrictionTag.internalGetValueMap(), 61533623, WireFormat.FieldType.ENUM, PrcRestrictionTag.class);
    public static final GeneratedMessageLite.GeneratedExtension<DescriptorProtos.FieldOptions, SerializedDataTag> serializedData = GeneratedMessageLite.newSingularGeneratedExtension(DescriptorProtos.FieldOptions.getDefaultInstance(), SerializedDataTag.NONE, null, SerializedDataTag.internalGetValueMap(), 61530914, WireFormat.FieldType.ENUM, SerializedDataTag.class);

    /* loaded from: classes2.dex */
    public enum PrcRestrictionTag implements Internal.EnumLite {
        PR_ALL_RESTRICTED(0),
        PR_CONTAINS_NON_RESTRICTED(1),
        PR_CONTAINS_SERIALIZED_NON_RESTRICTED(2);
        
        private static final Internal.EnumLiteMap<PrcRestrictionTag> internalValueMap = new Internal.EnumLiteMap<PrcRestrictionTag>() { // from class: com.google.protos.china.policy.ChinaAnnotations.PrcRestrictionTag.1
            @Override // com.google.protobuf.Internal.EnumLiteMap
            public PrcRestrictionTag findValueByNumber(int number) {
                return PrcRestrictionTag.forNumber(number);
            }
        };
        private final int value;

        @Override // com.google.protobuf.Internal.EnumLite
        public final int getNumber() {
            return this.value;
        }

        public static PrcRestrictionTag forNumber(int value) {
            if (value != 0) {
                if (value != 1) {
                    if (value == 2) {
                        return PR_CONTAINS_SERIALIZED_NON_RESTRICTED;
                    }
                    return null;
                }
                return PR_CONTAINS_NON_RESTRICTED;
            }
            return PR_ALL_RESTRICTED;
        }

        public static Internal.EnumLiteMap<PrcRestrictionTag> internalGetValueMap() {
            return internalValueMap;
        }

        @Override // java.lang.Enum
        public String toString() {
            return "<" + getClass().getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + getNumber() + " name=" + name() + '>';
        }

        PrcRestrictionTag(int value) {
            this.value = value;
        }
    }

    /* loaded from: classes2.dex */
    public enum SerializedDataTag implements Internal.EnumLite {
        NONE(0),
        SD_CLEARCUT_SOURCE_EXTENSION(1),
        SD_CLEARCUT_SOURCE_EXTENSION_JS(2),
        SD_CLEARCUT_LOGEVENTS(3);
        
        private static final Internal.EnumLiteMap<SerializedDataTag> internalValueMap = new Internal.EnumLiteMap<SerializedDataTag>() { // from class: com.google.protos.china.policy.ChinaAnnotations.SerializedDataTag.1
            @Override // com.google.protobuf.Internal.EnumLiteMap
            public SerializedDataTag findValueByNumber(int number) {
                return SerializedDataTag.forNumber(number);
            }
        };
        private final int value;

        @Override // com.google.protobuf.Internal.EnumLite
        public final int getNumber() {
            return this.value;
        }

        public static SerializedDataTag forNumber(int value) {
            if (value != 0) {
                if (value != 1) {
                    if (value != 2) {
                        if (value == 3) {
                            return SD_CLEARCUT_LOGEVENTS;
                        }
                        return null;
                    }
                    return SD_CLEARCUT_SOURCE_EXTENSION_JS;
                }
                return SD_CLEARCUT_SOURCE_EXTENSION;
            }
            return NONE;
        }

        public static Internal.EnumLiteMap<SerializedDataTag> internalGetValueMap() {
            return internalValueMap;
        }

        @Override // java.lang.Enum
        public String toString() {
            return "<" + getClass().getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + getNumber() + " name=" + name() + '>';
        }

        SerializedDataTag(int value) {
            this.value = value;
        }
    }
}
