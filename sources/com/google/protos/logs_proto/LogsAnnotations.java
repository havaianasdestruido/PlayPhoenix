package com.google.protos.logs_proto;

import com.google.protobuf.DescriptorProtos;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.Internal;
import com.google.protobuf.MessageLiteOrBuilder;
import com.google.protobuf.Parser;
import com.google.protobuf.WireFormat;

/* loaded from: classes2.dex */
public final class LogsAnnotations {
    public static final GeneratedMessageLite.GeneratedExtension<DescriptorProtos.FieldOptions, IdentifierType> idType = GeneratedMessageLite.newSingularGeneratedExtension(DescriptorProtos.FieldOptions.getDefaultInstance(), IdentifierType.LOGSID_NONE, null, IdentifierType.internalGetValueMap(), 21713708, WireFormat.FieldType.ENUM, IdentifierType.class);
    public static final GeneratedMessageLite.GeneratedExtension<DescriptorProtos.FieldOptions, Boolean> tempLogsOnly = GeneratedMessageLite.newSingularGeneratedExtension(DescriptorProtos.FieldOptions.getDefaultInstance(), false, null, null, 21623477, WireFormat.FieldType.BOOL, Boolean.class);
    public static final GeneratedMessageLite.GeneratedExtension<DescriptorProtos.FieldOptions, Boolean> isPrivateLog = GeneratedMessageLite.newSingularGeneratedExtension(DescriptorProtos.FieldOptions.getDefaultInstance(), false, null, null, 23459630, WireFormat.FieldType.BOOL, Boolean.class);
    public static final GeneratedMessageLite.GeneratedExtension<DescriptorProtos.FieldOptions, Boolean> notLoggedInSawmill = GeneratedMessageLite.newSingularGeneratedExtension(DescriptorProtos.FieldOptions.getDefaultInstance(), false, null, null, 21596320, WireFormat.FieldType.BOOL, Boolean.class);
    public static final GeneratedMessageLite.GeneratedExtension<DescriptorProtos.FieldOptions, Boolean> isEncrypted = GeneratedMessageLite.newSingularGeneratedExtension(DescriptorProtos.FieldOptions.getDefaultInstance(), false, null, null, 26652850, WireFormat.FieldType.BOOL, Boolean.class);
    public static final GeneratedMessageLite.GeneratedExtension<DescriptorProtos.FieldOptions, Integer> maxRecursionDepth = GeneratedMessageLite.newSingularGeneratedExtension(DescriptorProtos.FieldOptions.getDefaultInstance(), 0, null, null, 53697879, WireFormat.FieldType.INT32, Integer.class);
    public static final GeneratedMessageLite.GeneratedExtension<DescriptorProtos.FieldOptions, String> sawmillFilterOverrideApprovedByLogsAccess = GeneratedMessageLite.newSingularGeneratedExtension(DescriptorProtos.FieldOptions.getDefaultInstance(), "", null, null, 56871503, WireFormat.FieldType.STRING, String.class);
    public static final GeneratedMessageLite.GeneratedExtension<DescriptorProtos.MessageOptions, IdentifierType> msgIdType = GeneratedMessageLite.newSingularGeneratedExtension(DescriptorProtos.MessageOptions.getDefaultInstance(), IdentifierType.LOGSID_NONE, null, IdentifierType.internalGetValueMap(), 21713708, WireFormat.FieldType.ENUM, IdentifierType.class);
    public static final GeneratedMessageLite.GeneratedExtension<DescriptorProtos.MessageOptions, Boolean> msgTempLogsOnly = GeneratedMessageLite.newSingularGeneratedExtension(DescriptorProtos.MessageOptions.getDefaultInstance(), false, null, null, 21623477, WireFormat.FieldType.BOOL, Boolean.class);
    public static final GeneratedMessageLite.GeneratedExtension<DescriptorProtos.MessageOptions, Boolean> msgNotLoggedInSawmill = GeneratedMessageLite.newSingularGeneratedExtension(DescriptorProtos.MessageOptions.getDefaultInstance(), false, null, null, 21596320, WireFormat.FieldType.BOOL, Boolean.class);
    public static final GeneratedMessageLite.GeneratedExtension<DescriptorProtos.MessageOptions, MessageDetails> msgDetails = GeneratedMessageLite.newSingularGeneratedExtension(DescriptorProtos.MessageOptions.getDefaultInstance(), MessageDetails.getDefaultInstance(), MessageDetails.getDefaultInstance(), null, 21467048, WireFormat.FieldType.MESSAGE, MessageDetails.class);
    public static final GeneratedMessageLite.GeneratedExtension<DescriptorProtos.MessageOptions, String> fieldEncryptionKeyName = GeneratedMessageLite.newSingularGeneratedExtension(DescriptorProtos.MessageOptions.getDefaultInstance(), "", null, null, 26652850, WireFormat.FieldType.STRING, String.class);
    public static final GeneratedMessageLite.GeneratedExtension<DescriptorProtos.FileOptions, Boolean> fileNotUsedForLoggingExceptEnums = GeneratedMessageLite.newSingularGeneratedExtension(DescriptorProtos.FileOptions.getDefaultInstance(), false, null, null, 21596320, WireFormat.FieldType.BOOL, Boolean.class);
    public static final GeneratedMessageLite.GeneratedExtension<DescriptorProtos.FileOptions, Boolean> fileVettedForLogsAnnotations = GeneratedMessageLite.newSingularGeneratedExtension(DescriptorProtos.FileOptions.getDefaultInstance(), false, null, null, 28993747, WireFormat.FieldType.BOOL, Boolean.class);

    /* loaded from: classes2.dex */
    public interface MessageDetailsOrBuilder extends MessageLiteOrBuilder {
    }

    /* loaded from: classes2.dex */
    public enum IdentifierType implements Internal.EnumLite {
        LOGSID_NONE(0),
        LOGSID_IP_ADDRESS(1),
        LOGSID_IP_ADDRESS_INTERNAL(2),
        LOGSID_USER_AGENT(3),
        LOGSID_SENSITIVE_TIMESTAMP(4),
        LOGSID_SENSITIVE_LOCATION(5),
        LOGSID_APPROXIMATE_LOCATION(15),
        LOGSID_COARSE_LOCATION(6),
        LOGSID_OTHER_LOCATION(9),
        LOGSID_OTHER_VERSION_ID(7),
        LOGSID_REFERER(8),
        LOGSID_THIRD_PARTY_PARAMETERS(16),
        LOGSID_OTHER_PSEUDONYMOUS_ID(10),
        LOGSID_PREF(11),
        LOGSID_ZWIEBACK(12),
        LOGSID_BISCOTTI(13),
        LOGSID_CUSTOM_SESSION_ID(14),
        LOGSID_OTHER_PERSONAL_ID(20),
        LOGSID_GAIA_ID(21),
        LOGSID_EMAIL(22),
        LOGSID_USERNAME(23),
        LOGSID_PHONE_NUMBER(24),
        LOGSID_GAIA_ID_PUBLIC(207),
        LOGSID_OTHER_AUTHENTICATED_ID(30),
        LOGSID_OTHER_UNAUTHENTICATED_ID(31),
        LOGSID_PARTNER_OR_CUSTOMER_ID(32),
        LOGSID_PUBLISHER_ID(35),
        LOGSID_DASHER_ID(33),
        LOGSID_FOCUS_GROUP_ID(34),
        LOGSID_OTHER_MOBILE_DEVICE_ID(50),
        LOGSID_GSERVICES_ANDROID_ID(51),
        LOGSID_HARDWARE_ID(52),
        LOGSID_MSISDN_ID(53),
        LOGSID_BUILD_SERIAL_ID(54),
        LOGSID_UDID_ID(55),
        LOGSID_ANDROID_LOGGING_ID(56),
        LOGSID_SECURE_SETTINGS_ANDROID_ID(57),
        LOGSID_OTHER_IDENTIFYING_USER_INFO(100),
        LOGSID_USER_INPUT(200),
        LOGSID_DEMOGRAPHIC_INFO(201),
        LOGSID_GENERIC_KEY(202),
        LOGSID_GENERIC_VALUE(203),
        LOGSID_COOKIE(204),
        LOGSID_URL(205),
        LOGSID_HTTPHEADER(206);
        
        private static final Internal.EnumLiteMap<IdentifierType> internalValueMap = new Internal.EnumLiteMap<IdentifierType>() { // from class: com.google.protos.logs_proto.LogsAnnotations.IdentifierType.1
            @Override // com.google.protobuf.Internal.EnumLiteMap
            public IdentifierType findValueByNumber(int number) {
                return IdentifierType.forNumber(number);
            }
        };
        private final int value;

        @Override // com.google.protobuf.Internal.EnumLite
        public final int getNumber() {
            return this.value;
        }

        public static IdentifierType forNumber(int value) {
            if (value != 100) {
                switch (value) {
                    case 0:
                        return LOGSID_NONE;
                    case 1:
                        return LOGSID_IP_ADDRESS;
                    case 2:
                        return LOGSID_IP_ADDRESS_INTERNAL;
                    case 3:
                        return LOGSID_USER_AGENT;
                    case 4:
                        return LOGSID_SENSITIVE_TIMESTAMP;
                    case 5:
                        return LOGSID_SENSITIVE_LOCATION;
                    case 6:
                        return LOGSID_COARSE_LOCATION;
                    case 7:
                        return LOGSID_OTHER_VERSION_ID;
                    case 8:
                        return LOGSID_REFERER;
                    case 9:
                        return LOGSID_OTHER_LOCATION;
                    case 10:
                        return LOGSID_OTHER_PSEUDONYMOUS_ID;
                    case 11:
                        return LOGSID_PREF;
                    case 12:
                        return LOGSID_ZWIEBACK;
                    case 13:
                        return LOGSID_BISCOTTI;
                    case 14:
                        return LOGSID_CUSTOM_SESSION_ID;
                    case 15:
                        return LOGSID_APPROXIMATE_LOCATION;
                    case 16:
                        return LOGSID_THIRD_PARTY_PARAMETERS;
                    default:
                        switch (value) {
                            case 20:
                                return LOGSID_OTHER_PERSONAL_ID;
                            case 21:
                                return LOGSID_GAIA_ID;
                            case 22:
                                return LOGSID_EMAIL;
                            case 23:
                                return LOGSID_USERNAME;
                            case 24:
                                return LOGSID_PHONE_NUMBER;
                            default:
                                switch (value) {
                                    case 30:
                                        return LOGSID_OTHER_AUTHENTICATED_ID;
                                    case 31:
                                        return LOGSID_OTHER_UNAUTHENTICATED_ID;
                                    case 32:
                                        return LOGSID_PARTNER_OR_CUSTOMER_ID;
                                    case 33:
                                        return LOGSID_DASHER_ID;
                                    case 34:
                                        return LOGSID_FOCUS_GROUP_ID;
                                    case 35:
                                        return LOGSID_PUBLISHER_ID;
                                    default:
                                        switch (value) {
                                            case 50:
                                                return LOGSID_OTHER_MOBILE_DEVICE_ID;
                                            case 51:
                                                return LOGSID_GSERVICES_ANDROID_ID;
                                            case 52:
                                                return LOGSID_HARDWARE_ID;
                                            case 53:
                                                return LOGSID_MSISDN_ID;
                                            case 54:
                                                return LOGSID_BUILD_SERIAL_ID;
                                            case 55:
                                                return LOGSID_UDID_ID;
                                            case 56:
                                                return LOGSID_ANDROID_LOGGING_ID;
                                            case 57:
                                                return LOGSID_SECURE_SETTINGS_ANDROID_ID;
                                            default:
                                                switch (value) {
                                                    case 200:
                                                        return LOGSID_USER_INPUT;
                                                    case 201:
                                                        return LOGSID_DEMOGRAPHIC_INFO;
                                                    case 202:
                                                        return LOGSID_GENERIC_KEY;
                                                    case 203:
                                                        return LOGSID_GENERIC_VALUE;
                                                    case 204:
                                                        return LOGSID_COOKIE;
                                                    case 205:
                                                        return LOGSID_URL;
                                                    case 206:
                                                        return LOGSID_HTTPHEADER;
                                                    case 207:
                                                        return LOGSID_GAIA_ID_PUBLIC;
                                                    default:
                                                        return null;
                                                }
                                        }
                                }
                        }
                }
            }
            return LOGSID_OTHER_IDENTIFYING_USER_INFO;
        }

        public static Internal.EnumLiteMap<IdentifierType> internalGetValueMap() {
            return internalValueMap;
        }

        @Override // java.lang.Enum
        public String toString() {
            return "<" + getClass().getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + getNumber() + " name=" + name() + '>';
        }

        IdentifierType(int value) {
            this.value = value;
        }
    }

    /* loaded from: classes2.dex */
    public static final class MessageDetails extends GeneratedMessageLite<MessageDetails, MessageDetails.Builder> implements MessageDetailsOrBuilder {
        private static final MessageDetails DEFAULT_INSTANCE;
        private static volatile Parser<MessageDetails> PARSER;
        private byte memoizedIsInitialized = 2;

        private MessageDetails() {
        }

        /* loaded from: classes2.dex */
        public static final class Builder extends GeneratedMessageLite.Builder<MessageDetails, MessageDetails.Builder> implements MessageDetailsOrBuilder {
            /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                this();
            }

            private Builder() {
                super(MessageDetails.DEFAULT_INSTANCE);
            }
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke method, Object arg0, Object arg1) {
            switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[method.ordinal()]) {
                case 1:
                    return new MessageDetails();
                case 2:
                    return new Builder(null);
                case 3:
                    return newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0000", new Object[0]);
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<MessageDetails> parser = PARSER;
                    if (parser == null) {
                        synchronized (MessageDetails.class) {
                            parser = PARSER;
                            if (parser == null) {
                                parser = new GeneratedMessageLite.DefaultInstanceBasedParser<>(DEFAULT_INSTANCE);
                                PARSER = parser;
                            }
                        }
                    }
                    return parser;
                case 6:
                    return Byte.valueOf(this.memoizedIsInitialized);
                case 7:
                    this.memoizedIsInitialized = (byte) (arg0 != null ? 1 : 0);
                    return null;
                default:
                    throw new UnsupportedOperationException();
            }
        }

        static {
            MessageDetails messageDetails = new MessageDetails();
            DEFAULT_INSTANCE = messageDetails;
            GeneratedMessageLite.registerDefaultInstance(MessageDetails.class, messageDetails);
        }

        public static MessageDetails getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }
    }

    /* renamed from: com.google.protos.logs_proto.LogsAnnotations$1  reason: invalid class name */
    /* loaded from: classes2.dex */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke;

        static {
            int[] iArr = new int[GeneratedMessageLite.MethodToInvoke.values().length];
            $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke = iArr;
            try {
                iArr[GeneratedMessageLite.MethodToInvoke.NEW_MUTABLE_INSTANCE.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[GeneratedMessageLite.MethodToInvoke.NEW_BUILDER.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[GeneratedMessageLite.MethodToInvoke.BUILD_MESSAGE_INFO.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            try {
                $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[GeneratedMessageLite.MethodToInvoke.GET_DEFAULT_INSTANCE.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
            }
            try {
                $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[GeneratedMessageLite.MethodToInvoke.GET_PARSER.ordinal()] = 5;
            } catch (NoSuchFieldError e5) {
            }
            try {
                $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[GeneratedMessageLite.MethodToInvoke.GET_MEMOIZED_IS_INITIALIZED.ordinal()] = 6;
            } catch (NoSuchFieldError e6) {
            }
            try {
                $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[GeneratedMessageLite.MethodToInvoke.SET_MEMOIZED_IS_INITIALIZED.ordinal()] = 7;
            } catch (NoSuchFieldError e7) {
            }
        }
    }
}
