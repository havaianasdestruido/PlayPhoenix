package com.google.protobuf.nano;

import com.google.protobuf.ByteString;
import com.google.protobuf.DescriptorProtos;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.Internal;
import com.google.protobuf.WireFormat;
import java.util.List;

/* loaded from: classes2.dex */
public final class NanoDescriptor {
    public static final GeneratedMessageLite.GeneratedExtension<DescriptorProtos.MessageOptions, Boolean> legacyOneof = GeneratedMessageLite.newSingularGeneratedExtension(DescriptorProtos.MessageOptions.getDefaultInstance(), false, null, null, 147618788, WireFormat.FieldType.BOOL, Boolean.class);
    public static final GeneratedMessageLite.GeneratedExtension<DescriptorProtos.MessageOptions, Boolean> messageAsLite = GeneratedMessageLite.newSingularGeneratedExtension(DescriptorProtos.MessageOptions.getDefaultInstance(), true, null, null, 149418587, WireFormat.FieldType.BOOL, Boolean.class);
    public static final GeneratedMessageLite.GeneratedExtension<DescriptorProtos.MessageOptions, String> messageUnmungedFileDescriptorName = GeneratedMessageLite.newSingularGeneratedExtension(DescriptorProtos.MessageOptions.getDefaultInstance(), "", null, null, 190288050, WireFormat.FieldType.STRING, String.class);
    public static final GeneratedMessageLite.GeneratedExtension<DescriptorProtos.EnumOptions, Boolean> enumAsLite = GeneratedMessageLite.newSingularGeneratedExtension(DescriptorProtos.EnumOptions.getDefaultInstance(), true, null, null, 149419467, WireFormat.FieldType.BOOL, Boolean.class);
    public static final GeneratedMessageLite.GeneratedExtension<DescriptorProtos.EnumOptions, Boolean> legacyEnum = GeneratedMessageLite.newSingularGeneratedExtension(DescriptorProtos.EnumOptions.getDefaultInstance(), false, null, null, 163526403, WireFormat.FieldType.BOOL, Boolean.class);
    public static final GeneratedMessageLite.GeneratedExtension<DescriptorProtos.EnumOptions, String> enumUnmungedFileDescriptorName = GeneratedMessageLite.newSingularGeneratedExtension(DescriptorProtos.EnumOptions.getDefaultInstance(), "", null, null, 190295313, WireFormat.FieldType.STRING, String.class);
    public static final GeneratedMessageLite.GeneratedExtension<DescriptorProtos.FieldOptions, GenerateAs> generateAs = GeneratedMessageLite.newSingularGeneratedExtension(DescriptorProtos.FieldOptions.getDefaultInstance(), GenerateAs.NANO, null, GenerateAs.internalGetValueMap(), 179701954, WireFormat.FieldType.ENUM, GenerateAs.class);
    public static final GeneratedMessageLite.GeneratedExtension<DescriptorProtos.EnumValueOptions, Boolean> watermarkCompliant = GeneratedMessageLite.newSingularGeneratedExtension(DescriptorProtos.EnumValueOptions.getDefaultInstance(), true, null, null, 162702653, WireFormat.FieldType.BOOL, Boolean.class);
    public static final GeneratedMessageLite.GeneratedExtension<DescriptorProtos.EnumValueOptions, Boolean> emeritus = GeneratedMessageLite.newSingularGeneratedExtension(DescriptorProtos.EnumValueOptions.getDefaultInstance(), false, null, null, 163486533, WireFormat.FieldType.BOOL, Boolean.class);
    public static final GeneratedMessageLite.GeneratedExtension<DescriptorProtos.EnumValueOptions, Boolean> unmungedDepsCompliant = GeneratedMessageLite.newSingularGeneratedExtension(DescriptorProtos.EnumValueOptions.getDefaultInstance(), true, null, null, 170261731, WireFormat.FieldType.BOOL, Boolean.class);
    public static final GeneratedMessageLite.GeneratedExtension<DescriptorProtos.EnumValueOptions, List<String>> whitelisted = GeneratedMessageLite.newRepeatedGeneratedExtension(DescriptorProtos.EnumValueOptions.getDefaultInstance(), null, null, 179096040, WireFormat.FieldType.STRING, false, String.class);
    public static final GeneratedMessageLite.GeneratedExtension<DescriptorProtos.FileOptions, Munger> munger = GeneratedMessageLite.newSingularGeneratedExtension(DescriptorProtos.FileOptions.getDefaultInstance(), Munger.NONE, null, Munger.internalGetValueMap(), 155465253, WireFormat.FieldType.ENUM, Munger.class);
    public static final GeneratedMessageLite.GeneratedExtension<DescriptorProtos.FileOptions, ByteString> encodedMungee = GeneratedMessageLite.newSingularGeneratedExtension(DescriptorProtos.FileOptions.getDefaultInstance(), ByteString.EMPTY, null, null, 157245250, WireFormat.FieldType.BYTES, ByteString.class);
    public static final GeneratedMessageLite.GeneratedExtension<DescriptorProtos.FileOptions, Boolean> fileAsLite = GeneratedMessageLite.newSingularGeneratedExtension(DescriptorProtos.FileOptions.getDefaultInstance(), true, null, null, 180648220, WireFormat.FieldType.BOOL, Boolean.class);
    public static final GeneratedMessageLite.GeneratedExtension<DescriptorProtos.MethodOptions, Boolean> methodAsLite = GeneratedMessageLite.newSingularGeneratedExtension(DescriptorProtos.MethodOptions.getDefaultInstance(), false, null, null, 211030419, WireFormat.FieldType.BOOL, Boolean.class);

    /* loaded from: classes2.dex */
    public enum GenerateAs implements Internal.EnumLite {
        INVALID(0),
        NANO(1),
        LITE(2),
        OMIT(3);
        
        private static final Internal.EnumLiteMap<GenerateAs> internalValueMap = new Internal.EnumLiteMap<GenerateAs>() { // from class: com.google.protobuf.nano.NanoDescriptor.GenerateAs.1
            @Override // com.google.protobuf.Internal.EnumLiteMap
            public GenerateAs findValueByNumber(int number) {
                return GenerateAs.forNumber(number);
            }
        };
        private final int value;

        @Override // com.google.protobuf.Internal.EnumLite
        public final int getNumber() {
            return this.value;
        }

        public static GenerateAs forNumber(int value) {
            if (value != 0) {
                if (value != 1) {
                    if (value != 2) {
                        if (value == 3) {
                            return OMIT;
                        }
                        return null;
                    }
                    return LITE;
                }
                return NANO;
            }
            return INVALID;
        }

        public static Internal.EnumLiteMap<GenerateAs> internalGetValueMap() {
            return internalValueMap;
        }

        @Override // java.lang.Enum
        public String toString() {
            return "<" + getClass().getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + getNumber() + " name=" + name() + '>';
        }

        GenerateAs(int value) {
            this.value = value;
        }
    }

    /* loaded from: classes2.dex */
    public enum Munger implements Internal.EnumLite {
        NONE(0),
        REDUCED_NANO_PROTO(1),
        AGSA_PROTO(2),
        FIXED_CORRECT_PROTO_PLAY_ENTERTAINMENT(3),
        FIXED_CORRECT_PROTO_PLAY_STORE(4),
        WASP(5),
        COMMERCE_PAYMENTS_INSTORE_TOOLS_CONVERT_TO_NANO_PROTOS(6),
        ANDROID_UTIL_CONVERT_TO_NANO_PROTOS(7),
        SIMUX(8),
        KIDS_MANAGEMENT(9),
        ADS_EXPRESS_MOBILEAPP(10),
        INNERTUBE(11),
        HANGOUTS(12),
        TVSEARCH(13),
        FIXED_CORRECT_PROTO_PLAY_COMMON(14),
        CLOCKWORK_PROTO(15),
        GOGGLES_PROTO(16),
        S3_SPEECH_PROTO(17),
        DOTS(18),
        TESTING_NOT_WATERMARK_COMPLIANT(100),
        TESTING_WATERMARK_COMPLIANT(101);
        
        private static final Internal.EnumLiteMap<Munger> internalValueMap = new Internal.EnumLiteMap<Munger>() { // from class: com.google.protobuf.nano.NanoDescriptor.Munger.1
            @Override // com.google.protobuf.Internal.EnumLiteMap
            public Munger findValueByNumber(int number) {
                return Munger.forNumber(number);
            }
        };
        private final int value;

        @Override // com.google.protobuf.Internal.EnumLite
        public final int getNumber() {
            return this.value;
        }

        public static Munger forNumber(int value) {
            if (value != 100) {
                if (value != 101) {
                    switch (value) {
                        case 0:
                            return NONE;
                        case 1:
                            return REDUCED_NANO_PROTO;
                        case 2:
                            return AGSA_PROTO;
                        case 3:
                            return FIXED_CORRECT_PROTO_PLAY_ENTERTAINMENT;
                        case 4:
                            return FIXED_CORRECT_PROTO_PLAY_STORE;
                        case 5:
                            return WASP;
                        case 6:
                            return COMMERCE_PAYMENTS_INSTORE_TOOLS_CONVERT_TO_NANO_PROTOS;
                        case 7:
                            return ANDROID_UTIL_CONVERT_TO_NANO_PROTOS;
                        case 8:
                            return SIMUX;
                        case 9:
                            return KIDS_MANAGEMENT;
                        case 10:
                            return ADS_EXPRESS_MOBILEAPP;
                        case 11:
                            return INNERTUBE;
                        case 12:
                            return HANGOUTS;
                        case 13:
                            return TVSEARCH;
                        case 14:
                            return FIXED_CORRECT_PROTO_PLAY_COMMON;
                        case 15:
                            return CLOCKWORK_PROTO;
                        case 16:
                            return GOGGLES_PROTO;
                        case 17:
                            return S3_SPEECH_PROTO;
                        case 18:
                            return DOTS;
                        default:
                            return null;
                    }
                }
                return TESTING_WATERMARK_COMPLIANT;
            }
            return TESTING_NOT_WATERMARK_COMPLIANT;
        }

        public static Internal.EnumLiteMap<Munger> internalGetValueMap() {
            return internalValueMap;
        }

        @Override // java.lang.Enum
        public String toString() {
            return "<" + getClass().getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + getNumber() + " name=" + name() + '>';
        }

        Munger(int value) {
            this.value = value;
        }
    }
}
