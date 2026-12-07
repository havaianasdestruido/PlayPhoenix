package com.google.protos.datapol;

import com.google.protobuf.DescriptorProtos;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.Internal;
import com.google.protobuf.MessageLiteOrBuilder;
import com.google.protobuf.Parser;
import com.google.protobuf.WireFormat;
import com.google.protos.datapol.RetentionAnnotations;
import java.util.List;

/* loaded from: classes2.dex */
public final class SemanticAnnotations {
    public static final GeneratedMessageLite.GeneratedExtension<DescriptorProtos.FieldOptions, SemanticType> semanticType = GeneratedMessageLite.newSingularGeneratedExtension(DescriptorProtos.FieldOptions.getDefaultInstance(), SemanticType.ST_NOT_SPECIFIED, null, SemanticType.internalGetValueMap(), 40075780, WireFormat.FieldType.ENUM, SemanticType.class);
    public static final GeneratedMessageLite.GeneratedExtension<DescriptorProtos.FieldOptions, Qualifier> qualifier = GeneratedMessageLite.newSingularGeneratedExtension(DescriptorProtos.FieldOptions.getDefaultInstance(), Qualifier.getDefaultInstance(), Qualifier.getDefaultInstance(), null, 40270992, WireFormat.FieldType.MESSAGE, Qualifier.class);
    public static final GeneratedMessageLite.GeneratedExtension<DescriptorProtos.FieldOptions, LocationQualifier> locationQualifier = GeneratedMessageLite.newSingularGeneratedExtension(DescriptorProtos.FieldOptions.getDefaultInstance(), LocationQualifier.getDefaultInstance(), LocationQualifier.getDefaultInstance(), null, 69646961, WireFormat.FieldType.MESSAGE, LocationQualifier.class);
    public static final GeneratedMessageLite.GeneratedExtension<DescriptorProtos.FieldOptions, FieldDetails> fieldDetails = GeneratedMessageLite.newSingularGeneratedExtension(DescriptorProtos.FieldOptions.getDefaultInstance(), FieldDetails.getDefaultInstance(), FieldDetails.getDefaultInstance(), null, 40093572, WireFormat.FieldType.MESSAGE, FieldDetails.class);
    public static final GeneratedMessageLite.GeneratedExtension<DescriptorProtos.FieldOptions, DataFormat> dataFormat = GeneratedMessageLite.newSingularGeneratedExtension(DescriptorProtos.FieldOptions.getDefaultInstance(), DataFormat.DF_NONE, null, DataFormat.internalGetValueMap(), 40221563, WireFormat.FieldType.ENUM, DataFormat.class);
    public static final GeneratedMessageLite.GeneratedExtension<DescriptorProtos.FieldOptions, List<RetentionAnnotations.RetentionSpec>> retention = GeneratedMessageLite.newRepeatedGeneratedExtension(DescriptorProtos.FieldOptions.getDefaultInstance(), RetentionAnnotations.RetentionSpec.getDefaultInstance(), null, 40223876, WireFormat.FieldType.MESSAGE, false, RetentionAnnotations.RetentionSpec.class);
    public static final GeneratedMessageLite.GeneratedExtension<DescriptorProtos.MessageOptions, SemanticType> msgSemanticType = GeneratedMessageLite.newSingularGeneratedExtension(DescriptorProtos.MessageOptions.getDefaultInstance(), SemanticType.ST_NOT_SPECIFIED, null, SemanticType.internalGetValueMap(), 41149386, WireFormat.FieldType.ENUM, SemanticType.class);
    public static final GeneratedMessageLite.GeneratedExtension<DescriptorProtos.MessageOptions, Qualifier> msgQualifier = GeneratedMessageLite.newSingularGeneratedExtension(DescriptorProtos.MessageOptions.getDefaultInstance(), Qualifier.getDefaultInstance(), Qualifier.getDefaultInstance(), null, 41551199, WireFormat.FieldType.MESSAGE, Qualifier.class);
    public static final GeneratedMessageLite.GeneratedExtension<DescriptorProtos.MessageOptions, LocationQualifier> msgLocationQualifier = GeneratedMessageLite.newSingularGeneratedExtension(DescriptorProtos.MessageOptions.getDefaultInstance(), LocationQualifier.getDefaultInstance(), LocationQualifier.getDefaultInstance(), null, 69646961, WireFormat.FieldType.MESSAGE, LocationQualifier.class);
    public static final GeneratedMessageLite.GeneratedExtension<DescriptorProtos.MessageOptions, MessageDetails> msgDetails = GeneratedMessageLite.newSingularGeneratedExtension(DescriptorProtos.MessageOptions.getDefaultInstance(), MessageDetails.getDefaultInstance(), MessageDetails.getDefaultInstance(), null, 41744383, WireFormat.FieldType.MESSAGE, MessageDetails.class);
    public static final GeneratedMessageLite.GeneratedExtension<DescriptorProtos.MessageOptions, List<RetentionAnnotations.RetentionSpec>> msgRetention = GeneratedMessageLite.newRepeatedGeneratedExtension(DescriptorProtos.MessageOptions.getDefaultInstance(), RetentionAnnotations.RetentionSpec.getDefaultInstance(), null, 41909987, WireFormat.FieldType.MESSAGE, false, RetentionAnnotations.RetentionSpec.class);
    public static final GeneratedMessageLite.GeneratedExtension<DescriptorProtos.FileOptions, Boolean> fileVettedForDatapolAnnotations = GeneratedMessageLite.newSingularGeneratedExtension(DescriptorProtos.FileOptions.getDefaultInstance(), false, null, null, 43601160, WireFormat.FieldType.BOOL, Boolean.class);
    public static final GeneratedMessageLite.GeneratedExtension<DescriptorProtos.FileOptions, String> fileVettingStatus = GeneratedMessageLite.newSingularGeneratedExtension(DescriptorProtos.FileOptions.getDefaultInstance(), "", null, null, 71304954, WireFormat.FieldType.STRING, String.class);

    /* loaded from: classes2.dex */
    public interface FieldDetailsOrBuilder extends MessageLiteOrBuilder {
    }

    /* loaded from: classes2.dex */
    public interface LocationQualifierOrBuilder extends MessageLiteOrBuilder {
    }

    /* loaded from: classes2.dex */
    public interface MessageDetailsOrBuilder extends MessageLiteOrBuilder {
    }

    /* loaded from: classes2.dex */
    public interface QualifierOrBuilder extends MessageLiteOrBuilder {
    }

    /* loaded from: classes2.dex */
    public enum SemanticType implements Internal.EnumLite {
        ST_NOT_SPECIFIED(0),
        ST_NOT_REQUIRED(999),
        ST_PSEUDONYMOUS_ID(1000),
        ST_ZWIEBACK_ID(1001),
        ST_PREF_ID(1002),
        ST_BISCOTTI_ID(1003),
        ST_ANALYTICS_ID(1004),
        ST_MANDELBREAD_ID(1005),
        ST_ANDROID_LOGGING_ID2(1006),
        ST_ACSA_ID(1007),
        ST_HERREVAD_ID(1008),
        ST_IDENTIFYING_ID(1100),
        ST_EMAIL_ID(1102),
        ST_NAME(1103),
        ST_PHONE_NUMBER(1104),
        ST_GAIA_ID(1105),
        ST_USERNAME(1106),
        ST_GSERVICES_ANDROID_ID(1107),
        ST_ARES_ID(1108),
        ST_MEDICAL_RECORD_NUMBER(1109),
        ST_PAYMENTS_RISK_DATA(1110),
        ST_SPII_ID(1200),
        ST_GOVERNMENT_ID_NUMBER(1201),
        ST_HEALTHCARE_INFO(1203),
        ST_SENSITIVE_BACKGROUND_INFO(1204),
        ST_CARDHOLDER_DATA(1202),
        ST_CHD_PAN(1211),
        ST_CHD_INFO(1212),
        ST_PAYMENTS_INFO(1220),
        ST_CRITICAL_PAYMENT_INFO(1221),
        ST_PAYMENT_ID(1222),
        ST_LIMITED_USE_PAYMENTS_INFO(1223),
        ST_PAYMENTS_INFERRED_REAL_IDENTITY(1224),
        ST_PAYMENTS_TRANSACTION_INFO(1240),
        ST_NETWORK_ENDPOINT(1300),
        ST_IP_ADDRESS(1301),
        ST_HARDWARE_ID(1400),
        ST_ANDROID_LOGGING_ID(1401),
        ST_SOFTWARE_ID(1500),
        ST_USER_AGENT(1501),
        ST_ANONYMOUS_DATA(1600),
        ST_DEMOGRAPHIC_INFO(1601),
        ST_LOCATION(1700),
        ST_PRECISE_LOCATION(1701),
        ST_COARSE_LOCATION(1702),
        ST_GOOGLE_RELATIONSHIP_ID(1800),
        ST_CUSTOMER_ID(1801),
        ST_PARTNER_ID(1802),
        ST_PUBLISHER_ID(1803),
        ST_USER_CONTENT(1900),
        ST_USER_QUERY(1901),
        ST_THIRD_PARTY_DATA(2000),
        ST_TIMESTAMP(2100),
        ST_SENSITIVE_TIMESTAMP(2101),
        ST_SESSION_ID(2300),
        ST_PERSONAL_DATA(2400),
        ST_AVOCADO_ID(2500),
        ST_SECURITY_MATERIAL(2600),
        ST_SECURITY_KEY(2601),
        ST_ACCOUNT_CREDENTIAL(2602),
        ST_PAYMENTS_PCI_SAD(2603),
        ST_CONTENT_DEPENDENT(9900),
        ST_DEBUG_INFO(9901),
        ST_KEY_VALUE_PAIR(9902),
        ST_KEY(9903),
        ST_VALUE(9904),
        ST_REFERER_URL(9905);
        
        private static final Internal.EnumLiteMap<SemanticType> internalValueMap = new Internal.EnumLiteMap<SemanticType>() { // from class: com.google.protos.datapol.SemanticAnnotations.SemanticType.1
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
                if (value != 1211) {
                    if (value != 1212) {
                        if (value != 1300) {
                            if (value != 1301) {
                                if (value != 1400) {
                                    if (value != 1401) {
                                        if (value != 1500) {
                                            if (value != 1501) {
                                                if (value != 1600) {
                                                    if (value != 1601) {
                                                        switch (value) {
                                                            case 0:
                                                                break;
                                                            case 999:
                                                                return ST_NOT_REQUIRED;
                                                            case 1000:
                                                                return ST_PSEUDONYMOUS_ID;
                                                            case 1001:
                                                                return ST_ZWIEBACK_ID;
                                                            case 1002:
                                                                return ST_PREF_ID;
                                                            case 1003:
                                                                return ST_BISCOTTI_ID;
                                                            case 1004:
                                                                return ST_ANALYTICS_ID;
                                                            case 1005:
                                                                return ST_MANDELBREAD_ID;
                                                            case 1006:
                                                                return ST_ANDROID_LOGGING_ID2;
                                                            case 1007:
                                                                return ST_ACSA_ID;
                                                            case 1008:
                                                                return ST_HERREVAD_ID;
                                                            case 1100:
                                                                return ST_IDENTIFYING_ID;
                                                            case 1240:
                                                                return ST_PAYMENTS_TRANSACTION_INFO;
                                                            case 1800:
                                                                return ST_GOOGLE_RELATIONSHIP_ID;
                                                            case 1801:
                                                                return ST_CUSTOMER_ID;
                                                            case 1802:
                                                                return ST_PARTNER_ID;
                                                            case 1803:
                                                                return ST_PUBLISHER_ID;
                                                            case 1900:
                                                                return ST_USER_CONTENT;
                                                            case 1901:
                                                                return ST_USER_QUERY;
                                                            case 2000:
                                                                return ST_THIRD_PARTY_DATA;
                                                            case 2100:
                                                                return ST_TIMESTAMP;
                                                            case 2101:
                                                                return ST_SENSITIVE_TIMESTAMP;
                                                            case 2300:
                                                                return ST_SESSION_ID;
                                                            case 2400:
                                                                return ST_PERSONAL_DATA;
                                                            case 2500:
                                                                return ST_AVOCADO_ID;
                                                            case 2600:
                                                                return ST_SECURITY_MATERIAL;
                                                            case 2601:
                                                                return ST_SECURITY_KEY;
                                                            case 2602:
                                                                return ST_ACCOUNT_CREDENTIAL;
                                                            case 2603:
                                                                return ST_PAYMENTS_PCI_SAD;
                                                            case 9900:
                                                                return ST_CONTENT_DEPENDENT;
                                                            case 9901:
                                                                return ST_DEBUG_INFO;
                                                            case 9902:
                                                                return ST_KEY_VALUE_PAIR;
                                                            case 9903:
                                                                return ST_KEY;
                                                            case 9904:
                                                                return ST_VALUE;
                                                            case 9905:
                                                                return ST_REFERER_URL;
                                                            default:
                                                                switch (value) {
                                                                    case 1102:
                                                                        return ST_EMAIL_ID;
                                                                    case 1103:
                                                                        return ST_NAME;
                                                                    case 1104:
                                                                        return ST_PHONE_NUMBER;
                                                                    case 1105:
                                                                        return ST_GAIA_ID;
                                                                    case 1106:
                                                                        return ST_USERNAME;
                                                                    case 1107:
                                                                        return ST_GSERVICES_ANDROID_ID;
                                                                    case 1108:
                                                                        return ST_ARES_ID;
                                                                    case 1109:
                                                                        return ST_MEDICAL_RECORD_NUMBER;
                                                                    case 1110:
                                                                        return ST_PAYMENTS_RISK_DATA;
                                                                    default:
                                                                        switch (value) {
                                                                            case 1200:
                                                                                return ST_SPII_ID;
                                                                            case 1201:
                                                                                return ST_GOVERNMENT_ID_NUMBER;
                                                                            case 1202:
                                                                                return ST_CARDHOLDER_DATA;
                                                                            case 1203:
                                                                                return ST_HEALTHCARE_INFO;
                                                                            case 1204:
                                                                                return ST_SENSITIVE_BACKGROUND_INFO;
                                                                            default:
                                                                                switch (value) {
                                                                                    case 1220:
                                                                                        return ST_PAYMENTS_INFO;
                                                                                    case 1221:
                                                                                        return ST_CRITICAL_PAYMENT_INFO;
                                                                                    case 1222:
                                                                                        return ST_PAYMENT_ID;
                                                                                    case 1223:
                                                                                        return ST_LIMITED_USE_PAYMENTS_INFO;
                                                                                    case 1224:
                                                                                        return ST_PAYMENTS_INFERRED_REAL_IDENTITY;
                                                                                    default:
                                                                                        switch (value) {
                                                                                            case 1700:
                                                                                                return ST_LOCATION;
                                                                                            case 1701:
                                                                                                return ST_PRECISE_LOCATION;
                                                                                            case 1702:
                                                                                                return ST_COARSE_LOCATION;
                                                                                            default:
                                                                                                return null;
                                                                                        }
                                                                                }
                                                                        }
                                                                }
                                                        }
                                                    } else {
                                                        return ST_DEMOGRAPHIC_INFO;
                                                    }
                                                } else {
                                                    return ST_ANONYMOUS_DATA;
                                                }
                                            } else {
                                                return ST_USER_AGENT;
                                            }
                                        } else {
                                            return ST_SOFTWARE_ID;
                                        }
                                    } else {
                                        return ST_ANDROID_LOGGING_ID;
                                    }
                                } else {
                                    return ST_HARDWARE_ID;
                                }
                            } else {
                                return ST_IP_ADDRESS;
                            }
                        } else {
                            return ST_NETWORK_ENDPOINT;
                        }
                    } else {
                        return ST_CHD_INFO;
                    }
                } else {
                    return ST_CHD_PAN;
                }
            }
            return ST_NOT_SPECIFIED;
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

    /* loaded from: classes2.dex */
    public enum DataFormat implements Internal.EnumLite {
        DF_NONE(0),
        DF_HTTPHEADER(1),
        DF_COOKIE(2),
        DF_URL(3),
        DF_CGI_ARGS(4),
        DF_HOST_ORDER(5),
        DF_BYTE_SWAPPED(6),
        DF_LOGGING_ELEMENT_TYPE_ID(7);
        
        private static final Internal.EnumLiteMap<DataFormat> internalValueMap = new Internal.EnumLiteMap<DataFormat>() { // from class: com.google.protos.datapol.SemanticAnnotations.DataFormat.1
            @Override // com.google.protobuf.Internal.EnumLiteMap
            public DataFormat findValueByNumber(int number) {
                return DataFormat.forNumber(number);
            }
        };
        private final int value;

        @Override // com.google.protobuf.Internal.EnumLite
        public final int getNumber() {
            return this.value;
        }

        public static DataFormat forNumber(int value) {
            switch (value) {
                case 0:
                    return DF_NONE;
                case 1:
                    return DF_HTTPHEADER;
                case 2:
                    return DF_COOKIE;
                case 3:
                    return DF_URL;
                case 4:
                    return DF_CGI_ARGS;
                case 5:
                    return DF_HOST_ORDER;
                case 6:
                    return DF_BYTE_SWAPPED;
                case 7:
                    return DF_LOGGING_ELEMENT_TYPE_ID;
                default:
                    return null;
            }
        }

        public static Internal.EnumLiteMap<DataFormat> internalGetValueMap() {
            return internalValueMap;
        }

        @Override // java.lang.Enum
        public String toString() {
            return "<" + getClass().getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + getNumber() + " name=" + name() + '>';
        }

        DataFormat(int value) {
            this.value = value;
        }
    }

    /* loaded from: classes2.dex */
    public static final class Qualifier extends GeneratedMessageLite<Qualifier, Qualifier.Builder> implements QualifierOrBuilder {
        private static final Qualifier DEFAULT_INSTANCE;
        private static volatile Parser<Qualifier> PARSER;

        private Qualifier() {
        }

        /* loaded from: classes2.dex */
        public static final class Builder extends GeneratedMessageLite.Builder<Qualifier, Qualifier.Builder> implements QualifierOrBuilder {
            /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                this();
            }

            private Builder() {
                super(Qualifier.DEFAULT_INSTANCE);
            }
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke method, Object arg0, Object arg1) {
            switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[method.ordinal()]) {
                case 1:
                    return new Qualifier();
                case 2:
                    return new Builder(null);
                case 3:
                    return newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0000", new Object[0]);
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<Qualifier> parser = PARSER;
                    if (parser == null) {
                        synchronized (Qualifier.class) {
                            parser = PARSER;
                            if (parser == null) {
                                parser = new GeneratedMessageLite.DefaultInstanceBasedParser<>(DEFAULT_INSTANCE);
                                PARSER = parser;
                            }
                        }
                    }
                    return parser;
                case 6:
                    return (byte) 1;
                case 7:
                    return null;
                default:
                    throw new UnsupportedOperationException();
            }
        }

        static {
            Qualifier qualifier = new Qualifier();
            DEFAULT_INSTANCE = qualifier;
            GeneratedMessageLite.registerDefaultInstance(Qualifier.class, qualifier);
        }

        public static Qualifier getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }
    }

    /* renamed from: com.google.protos.datapol.SemanticAnnotations$1  reason: invalid class name */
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

    /* loaded from: classes2.dex */
    public static final class LocationQualifier extends GeneratedMessageLite<LocationQualifier, LocationQualifier.Builder> implements LocationQualifierOrBuilder {
        private static final LocationQualifier DEFAULT_INSTANCE;
        private static volatile Parser<LocationQualifier> PARSER;

        private LocationQualifier() {
        }

        /* loaded from: classes2.dex */
        public static final class Builder extends GeneratedMessageLite.Builder<LocationQualifier, LocationQualifier.Builder> implements LocationQualifierOrBuilder {
            /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                this();
            }

            private Builder() {
                super(LocationQualifier.DEFAULT_INSTANCE);
            }
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke method, Object arg0, Object arg1) {
            switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[method.ordinal()]) {
                case 1:
                    return new LocationQualifier();
                case 2:
                    return new Builder(null);
                case 3:
                    return newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0000", new Object[0]);
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<LocationQualifier> parser = PARSER;
                    if (parser == null) {
                        synchronized (LocationQualifier.class) {
                            parser = PARSER;
                            if (parser == null) {
                                parser = new GeneratedMessageLite.DefaultInstanceBasedParser<>(DEFAULT_INSTANCE);
                                PARSER = parser;
                            }
                        }
                    }
                    return parser;
                case 6:
                    return (byte) 1;
                case 7:
                    return null;
                default:
                    throw new UnsupportedOperationException();
            }
        }

        static {
            LocationQualifier locationQualifier = new LocationQualifier();
            DEFAULT_INSTANCE = locationQualifier;
            GeneratedMessageLite.registerDefaultInstance(LocationQualifier.class, locationQualifier);
        }

        public static LocationQualifier getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }
    }

    /* loaded from: classes2.dex */
    public static final class FieldDetails extends GeneratedMessageLite<FieldDetails, FieldDetails.Builder> implements FieldDetailsOrBuilder {
        private static final FieldDetails DEFAULT_INSTANCE;
        private static volatile Parser<FieldDetails> PARSER;
        private static final Internal.ListAdapter.Converter<Integer, SemanticType> semanticType_converter_ = new Internal.ListAdapter.Converter<Integer, SemanticType>() { // from class: com.google.protos.datapol.SemanticAnnotations.FieldDetails.1
            @Override // com.google.protobuf.Internal.ListAdapter.Converter
            public SemanticType convert(Integer from) {
                SemanticType forNumber = SemanticType.forNumber(from.intValue());
                return forNumber == null ? SemanticType.ST_NOT_SPECIFIED : forNumber;
            }
        };

        private FieldDetails() {
        }

        static {
            FieldDetails fieldDetails = new FieldDetails();
            DEFAULT_INSTANCE = fieldDetails;
            GeneratedMessageLite.registerDefaultInstance(FieldDetails.class, fieldDetails);
        }

        /* loaded from: classes2.dex */
        public static final class Builder extends GeneratedMessageLite.Builder<FieldDetails, FieldDetails.Builder> implements FieldDetailsOrBuilder {
            /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                this();
            }

            private Builder() {
                super(FieldDetails.DEFAULT_INSTANCE);
            }
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke method, Object arg0, Object arg1) {
            switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[method.ordinal()]) {
                case 1:
                    return new FieldDetails();
                case 2:
                    return new Builder(null);
                case 3:
                    return newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0000", new Object[0]);
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<FieldDetails> parser = PARSER;
                    if (parser == null) {
                        synchronized (FieldDetails.class) {
                            parser = PARSER;
                            if (parser == null) {
                                parser = new GeneratedMessageLite.DefaultInstanceBasedParser<>(DEFAULT_INSTANCE);
                                PARSER = parser;
                            }
                        }
                    }
                    return parser;
                case 6:
                    return (byte) 1;
                case 7:
                    return null;
                default:
                    throw new UnsupportedOperationException();
            }
        }

        public static FieldDetails getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }
    }

    /* loaded from: classes2.dex */
    public static final class MessageDetails extends GeneratedMessageLite<MessageDetails, MessageDetails.Builder> implements MessageDetailsOrBuilder {
        private static final MessageDetails DEFAULT_INSTANCE;
        private static volatile Parser<MessageDetails> PARSER;
        private static final Internal.ListAdapter.Converter<Integer, SemanticType> semanticType_converter_ = new Internal.ListAdapter.Converter<Integer, SemanticType>() { // from class: com.google.protos.datapol.SemanticAnnotations.MessageDetails.1
            @Override // com.google.protobuf.Internal.ListAdapter.Converter
            public SemanticType convert(Integer from) {
                SemanticType forNumber = SemanticType.forNumber(from.intValue());
                return forNumber == null ? SemanticType.ST_NOT_SPECIFIED : forNumber;
            }
        };

        private MessageDetails() {
        }

        static {
            MessageDetails messageDetails = new MessageDetails();
            DEFAULT_INSTANCE = messageDetails;
            GeneratedMessageLite.registerDefaultInstance(MessageDetails.class, messageDetails);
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
                    return (byte) 1;
                case 7:
                    return null;
                default:
                    throw new UnsupportedOperationException();
            }
        }

        public static MessageDetails getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }
    }
}
