package com.google.internal.play.music.context.v1;

import com.google.internal.play.music.identifiers.v1.CapabilityIdV1Proto;
import com.google.protobuf.AbstractMessageLite;
import com.google.protobuf.ByteString;
import com.google.protobuf.Duration;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.Internal;
import com.google.protobuf.MessageLiteOrBuilder;
import com.google.protobuf.Parser;

/* loaded from: classes2.dex */
public final class ClientContextV1Proto {

    /* loaded from: classes2.dex */
    public interface CapabilityOrBuilder extends MessageLiteOrBuilder {
    }

    /* loaded from: classes2.dex */
    public interface ClientContextOrBuilder extends MessageLiteOrBuilder {
    }

    /* loaded from: classes2.dex */
    public enum ClientType implements Internal.EnumLite {
        CLIENT_TYPE_UNSPECIFIED(0),
        ANDROID(1),
        IOS(2),
        WEB(3),
        SONOS(4),
        ANDROID_WEAR(5),
        ANDROID_AUTO(6),
        CARPLAY(7),
        GOOGLE_HOME_APP(8),
        INTEGRATIONS(9),
        ASSISTANT_SMART_DISPLAY(10),
        ASSISTANT_SDK(11),
        ASSISTANT_ON_MOBILE(12),
        UNRECOGNIZED(-1);
        
        private static final Internal.EnumLiteMap<ClientType> internalValueMap = new Internal.EnumLiteMap<ClientType>() { // from class: com.google.internal.play.music.context.v1.ClientContextV1Proto.ClientType.1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.google.protobuf.Internal.EnumLiteMap
            public ClientType findValueByNumber(int number) {
                return ClientType.forNumber(number);
            }
        };
        private final int value;

        @Override // com.google.protobuf.Internal.EnumLite
        public final int getNumber() {
            if (this == UNRECOGNIZED) {
                throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
            }
            return this.value;
        }

        public static ClientType forNumber(int value) {
            switch (value) {
                case 0:
                    return CLIENT_TYPE_UNSPECIFIED;
                case 1:
                    return ANDROID;
                case 2:
                    return IOS;
                case 3:
                    return WEB;
                case 4:
                    return SONOS;
                case 5:
                    return ANDROID_WEAR;
                case 6:
                    return ANDROID_AUTO;
                case 7:
                    return CARPLAY;
                case 8:
                    return GOOGLE_HOME_APP;
                case 9:
                    return INTEGRATIONS;
                case 10:
                    return ASSISTANT_SMART_DISPLAY;
                case 11:
                    return ASSISTANT_SDK;
                case 12:
                    return ASSISTANT_ON_MOBILE;
                default:
                    return null;
            }
        }

        @Override // java.lang.Enum
        public String toString() {
            StringBuilder sb = new StringBuilder("<");
            sb.append(getClass().getName());
            sb.append('@');
            sb.append(Integer.toHexString(System.identityHashCode(this)));
            if (this != UNRECOGNIZED) {
                sb.append(" number=");
                sb.append(getNumber());
            }
            sb.append(" name=");
            sb.append(name());
            sb.append('>');
            return sb.toString();
        }

        ClientType(int value) {
            this.value = value;
        }
    }

    /* loaded from: classes2.dex */
    public enum CapabilityStatus implements Internal.EnumLite {
        CAPABILITY_STATUS_UNSPECIFIED(0),
        NOT_SUPPORTED(1),
        SUPPORTED(2),
        ENABLED(3),
        BLOCKED(4),
        UNRECOGNIZED(-1);
        
        private static final Internal.EnumLiteMap<CapabilityStatus> internalValueMap = new Internal.EnumLiteMap<CapabilityStatus>() { // from class: com.google.internal.play.music.context.v1.ClientContextV1Proto.CapabilityStatus.1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.google.protobuf.Internal.EnumLiteMap
            public CapabilityStatus findValueByNumber(int number) {
                return CapabilityStatus.forNumber(number);
            }
        };
        private final int value;

        @Override // com.google.protobuf.Internal.EnumLite
        public final int getNumber() {
            if (this == UNRECOGNIZED) {
                throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
            }
            return this.value;
        }

        public static CapabilityStatus forNumber(int value) {
            if (value != 0) {
                if (value != 1) {
                    if (value != 2) {
                        if (value != 3) {
                            if (value == 4) {
                                return BLOCKED;
                            }
                            return null;
                        }
                        return ENABLED;
                    }
                    return SUPPORTED;
                }
                return NOT_SUPPORTED;
            }
            return CAPABILITY_STATUS_UNSPECIFIED;
        }

        @Override // java.lang.Enum
        public String toString() {
            StringBuilder sb = new StringBuilder("<");
            sb.append(getClass().getName());
            sb.append('@');
            sb.append(Integer.toHexString(System.identityHashCode(this)));
            if (this != UNRECOGNIZED) {
                sb.append(" number=");
                sb.append(getNumber());
            }
            sb.append(" name=");
            sb.append(name());
            sb.append('>');
            return sb.toString();
        }

        CapabilityStatus(int value) {
            this.value = value;
        }
    }

    /* loaded from: classes2.dex */
    public enum ContentFilter implements Internal.EnumLite {
        CONTENT_FILTER_UNSPECIFIED(0),
        NO_PREFERENCE(1),
        FORBID_EXPLICIT(2),
        UNRECOGNIZED(-1);
        
        private static final Internal.EnumLiteMap<ContentFilter> internalValueMap = new Internal.EnumLiteMap<ContentFilter>() { // from class: com.google.internal.play.music.context.v1.ClientContextV1Proto.ContentFilter.1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.google.protobuf.Internal.EnumLiteMap
            public ContentFilter findValueByNumber(int number) {
                return ContentFilter.forNumber(number);
            }
        };
        private final int value;

        @Override // com.google.protobuf.Internal.EnumLite
        public final int getNumber() {
            if (this == UNRECOGNIZED) {
                throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
            }
            return this.value;
        }

        public static ContentFilter forNumber(int value) {
            if (value != 0) {
                if (value != 1) {
                    if (value == 2) {
                        return FORBID_EXPLICIT;
                    }
                    return null;
                }
                return NO_PREFERENCE;
            }
            return CONTENT_FILTER_UNSPECIFIED;
        }

        @Override // java.lang.Enum
        public String toString() {
            StringBuilder sb = new StringBuilder("<");
            sb.append(getClass().getName());
            sb.append('@');
            sb.append(Integer.toHexString(System.identityHashCode(this)));
            if (this != UNRECOGNIZED) {
                sb.append(" number=");
                sb.append(getNumber());
            }
            sb.append(" name=");
            sb.append(name());
            sb.append('>');
            return sb.toString();
        }

        ContentFilter(int value) {
            this.value = value;
        }
    }

    /* loaded from: classes2.dex */
    public static final class ClientContext extends GeneratedMessageLite<ClientContext, ClientContext.Builder> implements ClientContextOrBuilder {
        private static final ClientContext DEFAULT_INSTANCE;
        private static volatile Parser<ClientContext> PARSER;
        private long buildVersion_;
        private long capabilitiesVersion_;
        private int contentFilter_;
        private long gmsCoreVersion_;
        private long phoneskyVersion_;
        private Duration timezoneOffset_;
        private int type_;
        private String deviceId_ = "";
        private String locale_ = "";
        private String requestId_ = "";
        private Internal.ProtobufList<Capability> capabilities_ = emptyProtobufList();
        private Internal.ProtobufList<ByteString> deviceClientContextBytes_ = emptyProtobufList();

        private ClientContext() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setType(ClientType value) {
            this.type_ = value.getNumber();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setBuildVersion(long value) {
            this.buildVersion_ = value;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setCapabilitiesVersion(long value) {
            this.capabilitiesVersion_ = value;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setDeviceId(String value) {
            value.getClass();
            this.deviceId_ = value;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setLocale(String value) {
            value.getClass();
            this.locale_ = value;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setRequestId(String value) {
            value.getClass();
            this.requestId_ = value;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setTimezoneOffset(Duration value) {
            value.getClass();
            this.timezoneOffset_ = value;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setContentFilter(ContentFilter value) {
            this.contentFilter_ = value.getNumber();
        }

        private void ensureCapabilitiesIsMutable() {
            if (!this.capabilities_.isModifiable()) {
                this.capabilities_ = GeneratedMessageLite.mutableCopy(this.capabilities_);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addAllCapabilities(Iterable<? extends Capability> values) {
            ensureCapabilitiesIsMutable();
            AbstractMessageLite.addAll(values, this.capabilities_);
        }

        private void ensureDeviceClientContextBytesIsMutable() {
            if (!this.deviceClientContextBytes_.isModifiable()) {
                this.deviceClientContextBytes_ = GeneratedMessageLite.mutableCopy(this.deviceClientContextBytes_);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addDeviceClientContextBytes(ByteString value) {
            value.getClass();
            ensureDeviceClientContextBytesIsMutable();
            this.deviceClientContextBytes_.add(value);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setGmsCoreVersion(long value) {
            this.gmsCoreVersion_ = value;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setPhoneskyVersion(long value) {
            this.phoneskyVersion_ = value;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        /* loaded from: classes2.dex */
        public static final class Builder extends GeneratedMessageLite.Builder<ClientContext, ClientContext.Builder> implements ClientContextOrBuilder {
            /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                this();
            }

            private Builder() {
                super(ClientContext.DEFAULT_INSTANCE);
            }

            public Builder setType(ClientType value) {
                copyOnWrite();
                ((ClientContext) this.instance).setType(value);
                return this;
            }

            public Builder setBuildVersion(long value) {
                copyOnWrite();
                ((ClientContext) this.instance).setBuildVersion(value);
                return this;
            }

            public Builder setCapabilitiesVersion(long value) {
                copyOnWrite();
                ((ClientContext) this.instance).setCapabilitiesVersion(value);
                return this;
            }

            public Builder setDeviceId(String value) {
                copyOnWrite();
                ((ClientContext) this.instance).setDeviceId(value);
                return this;
            }

            public Builder setLocale(String value) {
                copyOnWrite();
                ((ClientContext) this.instance).setLocale(value);
                return this;
            }

            public Builder setRequestId(String value) {
                copyOnWrite();
                ((ClientContext) this.instance).setRequestId(value);
                return this;
            }

            public Builder setTimezoneOffset(Duration value) {
                copyOnWrite();
                ((ClientContext) this.instance).setTimezoneOffset(value);
                return this;
            }

            public Builder setContentFilter(ContentFilter value) {
                copyOnWrite();
                ((ClientContext) this.instance).setContentFilter(value);
                return this;
            }

            public Builder addAllCapabilities(Iterable<? extends Capability> values) {
                copyOnWrite();
                ((ClientContext) this.instance).addAllCapabilities(values);
                return this;
            }

            public Builder addDeviceClientContextBytes(ByteString value) {
                copyOnWrite();
                ((ClientContext) this.instance).addDeviceClientContextBytes(value);
                return this;
            }

            public Builder setGmsCoreVersion(long value) {
                copyOnWrite();
                ((ClientContext) this.instance).setGmsCoreVersion(value);
                return this;
            }

            public Builder setPhoneskyVersion(long value) {
                copyOnWrite();
                ((ClientContext) this.instance).setPhoneskyVersion(value);
                return this;
            }
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke method, Object arg0, Object arg1) {
            switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[method.ordinal()]) {
                case 1:
                    return new ClientContext();
                case 2:
                    return new Builder(null);
                case 3:
                    return newMessageInfo(DEFAULT_INSTANCE, "\u0000\f\u0000\u0000\u0001\u000e\f\u0000\u0002\u0000\u0001\f\u0002\u0002\u0003\u0002\u0004Ȉ\u0005Ȉ\u0006Ȉ\u0007\t\t\f\n\u001b\u000b\u001c\r\u0002\u000e\u0002", new Object[]{"type_", "buildVersion_", "capabilitiesVersion_", "deviceId_", "locale_", "requestId_", "timezoneOffset_", "contentFilter_", "capabilities_", Capability.class, "deviceClientContextBytes_", "gmsCoreVersion_", "phoneskyVersion_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<ClientContext> parser = PARSER;
                    if (parser == null) {
                        synchronized (ClientContext.class) {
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
            ClientContext clientContext = new ClientContext();
            DEFAULT_INSTANCE = clientContext;
            GeneratedMessageLite.registerDefaultInstance(ClientContext.class, clientContext);
        }
    }

    /* renamed from: com.google.internal.play.music.context.v1.ClientContextV1Proto$1  reason: invalid class name */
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
    public static final class Capability extends GeneratedMessageLite<Capability, Capability.Builder> implements CapabilityOrBuilder {
        private static final Capability DEFAULT_INSTANCE;
        private static volatile Parser<Capability> PARSER;
        private CapabilityIdV1Proto.CapabilityId id_;
        private int status_;

        private Capability() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setId(CapabilityIdV1Proto.CapabilityId value) {
            value.getClass();
            this.id_ = value;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setStatus(CapabilityStatus value) {
            this.status_ = value.getNumber();
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        /* loaded from: classes2.dex */
        public static final class Builder extends GeneratedMessageLite.Builder<Capability, Capability.Builder> implements CapabilityOrBuilder {
            /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                this();
            }

            private Builder() {
                super(Capability.DEFAULT_INSTANCE);
            }

            public Builder setId(CapabilityIdV1Proto.CapabilityId value) {
                copyOnWrite();
                ((Capability) this.instance).setId(value);
                return this;
            }

            public Builder setStatus(CapabilityStatus value) {
                copyOnWrite();
                ((Capability) this.instance).setStatus(value);
                return this;
            }
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke method, Object arg0, Object arg1) {
            switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[method.ordinal()]) {
                case 1:
                    return new Capability();
                case 2:
                    return new Builder(null);
                case 3:
                    return newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\t\u0002\f", new Object[]{"id_", "status_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<Capability> parser = PARSER;
                    if (parser == null) {
                        synchronized (Capability.class) {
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
            Capability capability = new Capability();
            DEFAULT_INSTANCE = capability;
            GeneratedMessageLite.registerDefaultInstance(Capability.class, capability);
        }
    }
}
