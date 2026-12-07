package com.google.wireless.android.play.logging.proto;

import android.support.v4.app.FragmentTransaction;
import android.support.v4.app.NotificationCompat;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.Internal;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.MessageLiteOrBuilder;
import com.google.protobuf.Parser;
import com.google.wireless.android.play.playlog.proto.ClientAnalytics;

/* loaded from: classes2.dex */
public final class PlayLoggingClient {

    /* loaded from: classes2.dex */
    public interface ActiveExperimentsOrBuilder extends MessageLiteOrBuilder {
    }

    /* loaded from: classes2.dex */
    public interface AndroidClientInfoOrBuilder extends MessageLiteOrBuilder {
    }

    /* loaded from: classes2.dex */
    public interface ClientInfoOrBuilder extends MessageLiteOrBuilder {
    }

    /* loaded from: classes2.dex */
    public interface DeviceStatusOrBuilder extends MessageLiteOrBuilder {
    }

    /* loaded from: classes2.dex */
    public interface LogResponseOrBuilder extends MessageLiteOrBuilder {
    }

    /* loaded from: classes2.dex */
    public interface NetworkInfoOrBuilder extends MessageLiteOrBuilder {
    }

    /* loaded from: classes2.dex */
    public interface PlayPassSubscriptionInfoOrBuilder extends MessageLiteOrBuilder {
    }

    /* renamed from: com.google.wireless.android.play.logging.proto.PlayLoggingClient$1  reason: invalid class name */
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
    public static final class ActiveExperiments extends GeneratedMessageLite<ActiveExperiments, ActiveExperiments.Builder> implements ActiveExperimentsOrBuilder {
        private static final ActiveExperiments DEFAULT_INSTANCE;
        private static volatile Parser<ActiveExperiments> PARSER;
        private int bitField0_;
        private Internal.LongList playExperiment_ = emptyLongList();

        private ActiveExperiments() {
        }

        private void ensurePlayExperimentIsMutable() {
            if (!this.playExperiment_.isModifiable()) {
                this.playExperiment_ = GeneratedMessageLite.mutableCopy(this.playExperiment_);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addPlayExperiment(long value) {
            ensurePlayExperimentIsMutable();
            this.playExperiment_.addLong(value);
        }

        public static ActiveExperiments parseFrom(byte[] data, ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
            return (ActiveExperiments) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, data, extensionRegistry);
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        /* loaded from: classes2.dex */
        public static final class Builder extends GeneratedMessageLite.Builder<ActiveExperiments, ActiveExperiments.Builder> implements ActiveExperimentsOrBuilder {
            /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                this();
            }

            private Builder() {
                super(ActiveExperiments.DEFAULT_INSTANCE);
            }

            public Builder addPlayExperiment(long value) {
                copyOnWrite();
                ((ActiveExperiments) this.instance).addPlayExperiment(value);
                return this;
            }
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke method, Object arg0, Object arg1) {
            switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[method.ordinal()]) {
                case 1:
                    return new ActiveExperiments();
                case 2:
                    return new Builder(null);
                case 3:
                    return newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0001\u0000\u0001\u0004\u0004\u0001\u0000\u0001\u0000\u0004\u0014", new Object[]{"bitField0_", "playExperiment_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<ActiveExperiments> parser = PARSER;
                    if (parser == null) {
                        synchronized (ActiveExperiments.class) {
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
            ActiveExperiments activeExperiments = new ActiveExperiments();
            DEFAULT_INSTANCE = activeExperiments;
            GeneratedMessageLite.registerDefaultInstance(ActiveExperiments.class, activeExperiments);
        }

        public static ActiveExperiments getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Parser<ActiveExperiments> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }
    }

    /* loaded from: classes2.dex */
    public static final class ClientInfo extends GeneratedMessageLite<ClientInfo, ClientInfo.Builder> implements ClientInfoOrBuilder {
        private static final ClientInfo DEFAULT_INSTANCE;
        private static volatile Parser<ClientInfo> PARSER;
        private AndroidClientInfo androidClientInfo_;
        private int bitField0_;
        private int clientType_;

        private ClientInfo() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setClientType(ClientAnalytics.ClientInfo.ClientType value) {
            this.clientType_ = value.getNumber();
            this.bitField0_ |= 1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setAndroidClientInfo(AndroidClientInfo value) {
            value.getClass();
            this.androidClientInfo_ = value;
            this.bitField0_ |= 2;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        /* loaded from: classes2.dex */
        public static final class Builder extends GeneratedMessageLite.Builder<ClientInfo, ClientInfo.Builder> implements ClientInfoOrBuilder {
            /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                this();
            }

            private Builder() {
                super(ClientInfo.DEFAULT_INSTANCE);
            }

            public Builder setClientType(ClientAnalytics.ClientInfo.ClientType value) {
                copyOnWrite();
                ((ClientInfo) this.instance).setClientType(value);
                return this;
            }

            public Builder setAndroidClientInfo(AndroidClientInfo.Builder builderForValue) {
                copyOnWrite();
                ((ClientInfo) this.instance).setAndroidClientInfo(builderForValue.build());
                return this;
            }
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke method, Object arg0, Object arg1) {
            switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[method.ordinal()]) {
                case 1:
                    return new ClientInfo();
                case 2:
                    return new Builder(null);
                case 3:
                    return newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001\f\u0000\u0002\t\u0001", new Object[]{"bitField0_", "clientType_", ClientAnalytics.ClientInfo.ClientType.internalGetVerifier(), "androidClientInfo_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<ClientInfo> parser = PARSER;
                    if (parser == null) {
                        synchronized (ClientInfo.class) {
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
            ClientInfo clientInfo = new ClientInfo();
            DEFAULT_INSTANCE = clientInfo;
            GeneratedMessageLite.registerDefaultInstance(ClientInfo.class, clientInfo);
        }

        public static Parser<ClientInfo> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }
    }

    /* loaded from: classes2.dex */
    public static final class AndroidClientInfo extends GeneratedMessageLite<AndroidClientInfo, AndroidClientInfo.Builder> implements AndroidClientInfoOrBuilder {
        private static final AndroidClientInfo DEFAULT_INSTANCE;
        private static volatile Parser<AndroidClientInfo> PARSER;
        private long androidId_;
        private int bitField0_;
        private int deviceDistributionAgreement_;
        private long deviceId_;
        private int gmsCoreVersionCode_;
        private boolean isMultiSimDevice_;
        private boolean isSidewinderDevice_;
        private int pairedType_;
        private int sdkVersion_;
        private String loggingId_ = "";
        private String model_ = "";
        private String product_ = "";
        private String hardware_ = "";
        private String device_ = "";
        private String osBuild_ = "";
        private String applicationBuild_ = "";
        private String mccMnc_ = "";
        private String locale_ = "";
        private String country_ = "";
        private String manufacturer_ = "";
        private String brand_ = "";
        private String board_ = "";
        private String radioVersion_ = "";
        private String fingerprint_ = "";

        private AndroidClientInfo() {
        }

        /* loaded from: classes2.dex */
        public enum PairedDeviceType implements Internal.EnumLite {
            UNKNOWN(0),
            IOS(1),
            ANDROID(2);
            
            private static final Internal.EnumLiteMap<PairedDeviceType> internalValueMap = new Internal.EnumLiteMap<PairedDeviceType>() { // from class: com.google.wireless.android.play.logging.proto.PlayLoggingClient.AndroidClientInfo.PairedDeviceType.1
                @Override // com.google.protobuf.Internal.EnumLiteMap
                public PairedDeviceType findValueByNumber(int number) {
                    return PairedDeviceType.forNumber(number);
                }
            };
            private final int value;

            @Override // com.google.protobuf.Internal.EnumLite
            public final int getNumber() {
                return this.value;
            }

            public static PairedDeviceType forNumber(int value) {
                if (value != 0) {
                    if (value != 1) {
                        if (value == 2) {
                            return ANDROID;
                        }
                        return null;
                    }
                    return IOS;
                }
                return UNKNOWN;
            }

            public static Internal.EnumVerifier internalGetVerifier() {
                return PairedDeviceTypeVerifier.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            /* loaded from: classes2.dex */
            public static final class PairedDeviceTypeVerifier implements Internal.EnumVerifier {
                static final Internal.EnumVerifier INSTANCE = new PairedDeviceTypeVerifier();

                private PairedDeviceTypeVerifier() {
                }

                @Override // com.google.protobuf.Internal.EnumVerifier
                public boolean isInRange(int number) {
                    return PairedDeviceType.forNumber(number) != null;
                }
            }

            @Override // java.lang.Enum
            public String toString() {
                return "<" + getClass().getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + getNumber() + " name=" + name() + '>';
            }

            PairedDeviceType(int value) {
                this.value = value;
            }
        }

        /* loaded from: classes2.dex */
        public enum DeviceDistributionAgreement implements Internal.EnumLite {
            UNKNOWN_AGREEMENT(0),
            MADA(1),
            EMADA(2);
            
            private static final Internal.EnumLiteMap<DeviceDistributionAgreement> internalValueMap = new Internal.EnumLiteMap<DeviceDistributionAgreement>() { // from class: com.google.wireless.android.play.logging.proto.PlayLoggingClient.AndroidClientInfo.DeviceDistributionAgreement.1
                @Override // com.google.protobuf.Internal.EnumLiteMap
                public DeviceDistributionAgreement findValueByNumber(int number) {
                    return DeviceDistributionAgreement.forNumber(number);
                }
            };
            private final int value;

            @Override // com.google.protobuf.Internal.EnumLite
            public final int getNumber() {
                return this.value;
            }

            public static DeviceDistributionAgreement forNumber(int value) {
                if (value != 0) {
                    if (value != 1) {
                        if (value == 2) {
                            return EMADA;
                        }
                        return null;
                    }
                    return MADA;
                }
                return UNKNOWN_AGREEMENT;
            }

            public static Internal.EnumVerifier internalGetVerifier() {
                return DeviceDistributionAgreementVerifier.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            /* loaded from: classes2.dex */
            public static final class DeviceDistributionAgreementVerifier implements Internal.EnumVerifier {
                static final Internal.EnumVerifier INSTANCE = new DeviceDistributionAgreementVerifier();

                private DeviceDistributionAgreementVerifier() {
                }

                @Override // com.google.protobuf.Internal.EnumVerifier
                public boolean isInRange(int number) {
                    return DeviceDistributionAgreement.forNumber(number) != null;
                }
            }

            @Override // java.lang.Enum
            public String toString() {
                return "<" + getClass().getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + getNumber() + " name=" + name() + '>';
            }

            DeviceDistributionAgreement(int value) {
                this.value = value;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setAndroidId(long value) {
            this.bitField0_ |= 1;
            this.androidId_ = value;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setLoggingId(String value) {
            value.getClass();
            this.bitField0_ |= 2;
            this.loggingId_ = value;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setDeviceId(long value) {
            this.bitField0_ |= 4;
            this.deviceId_ = value;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setSdkVersion(int value) {
            this.bitField0_ |= 8;
            this.sdkVersion_ = value;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setModel(String value) {
            value.getClass();
            this.bitField0_ |= 16;
            this.model_ = value;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setProduct(String value) {
            value.getClass();
            this.bitField0_ |= 32;
            this.product_ = value;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setHardware(String value) {
            value.getClass();
            this.bitField0_ |= 64;
            this.hardware_ = value;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setDevice(String value) {
            value.getClass();
            this.bitField0_ |= 128;
            this.device_ = value;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setOsBuild(String value) {
            value.getClass();
            this.bitField0_ |= 256;
            this.osBuild_ = value;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setApplicationBuild(String value) {
            value.getClass();
            this.bitField0_ |= NotificationCompat.FLAG_GROUP_SUMMARY;
            this.applicationBuild_ = value;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setMccMnc(String value) {
            value.getClass();
            this.bitField0_ |= 1024;
            this.mccMnc_ = value;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setLocale(String value) {
            value.getClass();
            this.bitField0_ |= 2048;
            this.locale_ = value;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setCountry(String value) {
            value.getClass();
            this.bitField0_ |= 4096;
            this.country_ = value;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setManufacturer(String value) {
            value.getClass();
            this.bitField0_ |= FragmentTransaction.TRANSIT_EXIT_MASK;
            this.manufacturer_ = value;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setBrand(String value) {
            value.getClass();
            this.bitField0_ |= 16384;
            this.brand_ = value;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setBoard(String value) {
            value.getClass();
            this.bitField0_ |= 32768;
            this.board_ = value;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setRadioVersion(String value) {
            value.getClass();
            this.bitField0_ |= 65536;
            this.radioVersion_ = value;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setFingerprint(String value) {
            value.getClass();
            this.bitField0_ |= 131072;
            this.fingerprint_ = value;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setGmsCoreVersionCode(int value) {
            this.bitField0_ |= 262144;
            this.gmsCoreVersionCode_ = value;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setIsSidewinderDevice(boolean value) {
            this.bitField0_ |= 524288;
            this.isSidewinderDevice_ = value;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setPairedType(PairedDeviceType value) {
            this.pairedType_ = value.getNumber();
            this.bitField0_ |= 1048576;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setIsMultiSimDevice(boolean value) {
            this.bitField0_ |= 2097152;
            this.isMultiSimDevice_ = value;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setDeviceDistributionAgreement(DeviceDistributionAgreement value) {
            this.deviceDistributionAgreement_ = value.getNumber();
            this.bitField0_ |= 4194304;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        /* loaded from: classes2.dex */
        public static final class Builder extends GeneratedMessageLite.Builder<AndroidClientInfo, AndroidClientInfo.Builder> implements AndroidClientInfoOrBuilder {
            /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                this();
            }

            private Builder() {
                super(AndroidClientInfo.DEFAULT_INSTANCE);
            }

            public Builder setAndroidId(long value) {
                copyOnWrite();
                ((AndroidClientInfo) this.instance).setAndroidId(value);
                return this;
            }

            public Builder setLoggingId(String value) {
                copyOnWrite();
                ((AndroidClientInfo) this.instance).setLoggingId(value);
                return this;
            }

            public Builder setDeviceId(long value) {
                copyOnWrite();
                ((AndroidClientInfo) this.instance).setDeviceId(value);
                return this;
            }

            public Builder setSdkVersion(int value) {
                copyOnWrite();
                ((AndroidClientInfo) this.instance).setSdkVersion(value);
                return this;
            }

            public Builder setModel(String value) {
                copyOnWrite();
                ((AndroidClientInfo) this.instance).setModel(value);
                return this;
            }

            public Builder setProduct(String value) {
                copyOnWrite();
                ((AndroidClientInfo) this.instance).setProduct(value);
                return this;
            }

            public Builder setHardware(String value) {
                copyOnWrite();
                ((AndroidClientInfo) this.instance).setHardware(value);
                return this;
            }

            public Builder setDevice(String value) {
                copyOnWrite();
                ((AndroidClientInfo) this.instance).setDevice(value);
                return this;
            }

            public Builder setOsBuild(String value) {
                copyOnWrite();
                ((AndroidClientInfo) this.instance).setOsBuild(value);
                return this;
            }

            public Builder setApplicationBuild(String value) {
                copyOnWrite();
                ((AndroidClientInfo) this.instance).setApplicationBuild(value);
                return this;
            }

            public Builder setMccMnc(String value) {
                copyOnWrite();
                ((AndroidClientInfo) this.instance).setMccMnc(value);
                return this;
            }

            public Builder setLocale(String value) {
                copyOnWrite();
                ((AndroidClientInfo) this.instance).setLocale(value);
                return this;
            }

            public Builder setCountry(String value) {
                copyOnWrite();
                ((AndroidClientInfo) this.instance).setCountry(value);
                return this;
            }

            public Builder setManufacturer(String value) {
                copyOnWrite();
                ((AndroidClientInfo) this.instance).setManufacturer(value);
                return this;
            }

            public Builder setBrand(String value) {
                copyOnWrite();
                ((AndroidClientInfo) this.instance).setBrand(value);
                return this;
            }

            public Builder setBoard(String value) {
                copyOnWrite();
                ((AndroidClientInfo) this.instance).setBoard(value);
                return this;
            }

            public Builder setRadioVersion(String value) {
                copyOnWrite();
                ((AndroidClientInfo) this.instance).setRadioVersion(value);
                return this;
            }

            public Builder setFingerprint(String value) {
                copyOnWrite();
                ((AndroidClientInfo) this.instance).setFingerprint(value);
                return this;
            }

            public Builder setGmsCoreVersionCode(int value) {
                copyOnWrite();
                ((AndroidClientInfo) this.instance).setGmsCoreVersionCode(value);
                return this;
            }

            public Builder setIsSidewinderDevice(boolean value) {
                copyOnWrite();
                ((AndroidClientInfo) this.instance).setIsSidewinderDevice(value);
                return this;
            }

            public Builder setPairedType(PairedDeviceType value) {
                copyOnWrite();
                ((AndroidClientInfo) this.instance).setPairedType(value);
                return this;
            }

            public Builder setIsMultiSimDevice(boolean value) {
                copyOnWrite();
                ((AndroidClientInfo) this.instance).setIsMultiSimDevice(value);
                return this;
            }

            public Builder setDeviceDistributionAgreement(DeviceDistributionAgreement value) {
                copyOnWrite();
                ((AndroidClientInfo) this.instance).setDeviceDistributionAgreement(value);
                return this;
            }
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke method, Object arg0, Object arg1) {
            switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[method.ordinal()]) {
                case 1:
                    return new AndroidClientInfo();
                case 2:
                    return new Builder(null);
                case 3:
                    return newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0017\u0000\u0001\u0001 \u0017\u0000\u0000\u0000\u0001\u0002\u0000\u0002\b\u0001\u0003\u0004\u0003\u0004\b\u0004\u0005\b\u0005\u0006\b\b\u0007\b\t\b\b\u0006\t\b\u0007\n\b\n\u000b\b\u000b\f\b\f\r\b\r\u000e\b\u000e\u000f\b\u000f\u0010\b\u0010\u0011\b\u0011\u0012\u0002\u0002\u0013\u0004\u0012\u0014\u0007\u0013\u0015\f\u0014\u001f\u0007\u0015 \f\u0016", new Object[]{"bitField0_", "androidId_", "loggingId_", "sdkVersion_", "model_", "product_", "osBuild_", "applicationBuild_", "hardware_", "device_", "mccMnc_", "locale_", "country_", "manufacturer_", "brand_", "board_", "radioVersion_", "fingerprint_", "deviceId_", "gmsCoreVersionCode_", "isSidewinderDevice_", "pairedType_", PairedDeviceType.internalGetVerifier(), "isMultiSimDevice_", "deviceDistributionAgreement_", DeviceDistributionAgreement.internalGetVerifier()});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<AndroidClientInfo> parser = PARSER;
                    if (parser == null) {
                        synchronized (AndroidClientInfo.class) {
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
            AndroidClientInfo androidClientInfo = new AndroidClientInfo();
            DEFAULT_INSTANCE = androidClientInfo;
            GeneratedMessageLite.registerDefaultInstance(AndroidClientInfo.class, androidClientInfo);
        }
    }

    /* loaded from: classes2.dex */
    public static final class DeviceStatus extends GeneratedMessageLite<DeviceStatus, DeviceStatus.Builder> implements DeviceStatusOrBuilder {
        private static final DeviceStatus DEFAULT_INSTANCE;
        private static volatile Parser<DeviceStatus> PARSER;

        private DeviceStatus() {
        }

        /* loaded from: classes2.dex */
        public static final class Builder extends GeneratedMessageLite.Builder<DeviceStatus, DeviceStatus.Builder> implements DeviceStatusOrBuilder {
            /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                this();
            }

            private Builder() {
                super(DeviceStatus.DEFAULT_INSTANCE);
            }
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke method, Object arg0, Object arg1) {
            switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[method.ordinal()]) {
                case 1:
                    return new DeviceStatus();
                case 2:
                    return new Builder(null);
                case 3:
                    return newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0000", new Object[0]);
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<DeviceStatus> parser = PARSER;
                    if (parser == null) {
                        synchronized (DeviceStatus.class) {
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
            DeviceStatus deviceStatus = new DeviceStatus();
            DEFAULT_INSTANCE = deviceStatus;
            GeneratedMessageLite.registerDefaultInstance(DeviceStatus.class, deviceStatus);
        }

        public static Parser<DeviceStatus> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }
    }

    /* loaded from: classes2.dex */
    public static final class LogResponse extends GeneratedMessageLite<LogResponse, LogResponse.Builder> implements LogResponseOrBuilder {
        private static final LogResponse DEFAULT_INSTANCE;
        private static volatile Parser<LogResponse> PARSER;
        private int bitField0_;
        private long nextRequestWaitMillis_ = -1;
        private long serverTimeMs_;

        private LogResponse() {
        }

        public long getNextRequestWaitMillis() {
            return this.nextRequestWaitMillis_;
        }

        public long getServerTimeMs() {
            return this.serverTimeMs_;
        }

        public static LogResponse parseFrom(byte[] data, ExtensionRegistryLite extensionRegistry) throws InvalidProtocolBufferException {
            return (LogResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, data, extensionRegistry);
        }

        /* loaded from: classes2.dex */
        public static final class Builder extends GeneratedMessageLite.Builder<LogResponse, LogResponse.Builder> implements LogResponseOrBuilder {
            /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                this();
            }

            private Builder() {
                super(LogResponse.DEFAULT_INSTANCE);
            }
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke method, Object arg0, Object arg1) {
            switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[method.ordinal()]) {
                case 1:
                    return new LogResponse();
                case 2:
                    return new Builder(null);
                case 3:
                    return newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u0002\u0000\u0002\u0002\u0001", new Object[]{"bitField0_", "nextRequestWaitMillis_", "serverTimeMs_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<LogResponse> parser = PARSER;
                    if (parser == null) {
                        synchronized (LogResponse.class) {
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
            LogResponse logResponse = new LogResponse();
            DEFAULT_INSTANCE = logResponse;
            GeneratedMessageLite.registerDefaultInstance(LogResponse.class, logResponse);
        }
    }

    /* loaded from: classes2.dex */
    public static final class NetworkInfo extends GeneratedMessageLite<NetworkInfo, NetworkInfo.Builder> implements NetworkInfoOrBuilder {
        private static final NetworkInfo DEFAULT_INSTANCE;
        private static volatile Parser<NetworkInfo> PARSER;

        private NetworkInfo() {
        }

        /* loaded from: classes2.dex */
        public static final class Builder extends GeneratedMessageLite.Builder<NetworkInfo, NetworkInfo.Builder> implements NetworkInfoOrBuilder {
            /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                this();
            }

            private Builder() {
                super(NetworkInfo.DEFAULT_INSTANCE);
            }
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke method, Object arg0, Object arg1) {
            switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[method.ordinal()]) {
                case 1:
                    return new NetworkInfo();
                case 2:
                    return new Builder(null);
                case 3:
                    return newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0000", new Object[0]);
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<NetworkInfo> parser = PARSER;
                    if (parser == null) {
                        synchronized (NetworkInfo.class) {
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
            NetworkInfo networkInfo = new NetworkInfo();
            DEFAULT_INSTANCE = networkInfo;
            GeneratedMessageLite.registerDefaultInstance(NetworkInfo.class, networkInfo);
        }

        public static Parser<NetworkInfo> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }
    }

    /* loaded from: classes2.dex */
    public static final class PlayPassSubscriptionInfo extends GeneratedMessageLite<PlayPassSubscriptionInfo, PlayPassSubscriptionInfo.Builder> implements PlayPassSubscriptionInfoOrBuilder {
        private static final PlayPassSubscriptionInfo DEFAULT_INSTANCE;
        private static volatile Parser<PlayPassSubscriptionInfo> PARSER;

        private PlayPassSubscriptionInfo() {
        }

        /* loaded from: classes2.dex */
        public static final class Builder extends GeneratedMessageLite.Builder<PlayPassSubscriptionInfo, PlayPassSubscriptionInfo.Builder> implements PlayPassSubscriptionInfoOrBuilder {
            /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                this();
            }

            private Builder() {
                super(PlayPassSubscriptionInfo.DEFAULT_INSTANCE);
            }
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke method, Object arg0, Object arg1) {
            switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[method.ordinal()]) {
                case 1:
                    return new PlayPassSubscriptionInfo();
                case 2:
                    return new Builder(null);
                case 3:
                    return newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0000", new Object[0]);
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<PlayPassSubscriptionInfo> parser = PARSER;
                    if (parser == null) {
                        synchronized (PlayPassSubscriptionInfo.class) {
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
            PlayPassSubscriptionInfo playPassSubscriptionInfo = new PlayPassSubscriptionInfo();
            DEFAULT_INSTANCE = playPassSubscriptionInfo;
            GeneratedMessageLite.registerDefaultInstance(PlayPassSubscriptionInfo.class, playPassSubscriptionInfo);
        }

        public static Parser<PlayPassSubscriptionInfo> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }
    }
}
