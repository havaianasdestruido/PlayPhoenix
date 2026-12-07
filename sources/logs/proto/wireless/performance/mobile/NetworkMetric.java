package logs.proto.wireless.performance.mobile;

import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.Internal;
import com.google.protobuf.MessageLiteOrBuilder;
import com.google.protobuf.Parser;

/* loaded from: classes2.dex */
public final class NetworkMetric {

    /* loaded from: classes2.dex */
    public interface NetworkEventUsageOrBuilder extends MessageLiteOrBuilder {
    }

    /* loaded from: classes2.dex */
    public interface NetworkUsageMetricOrBuilder extends MessageLiteOrBuilder {
    }

    /* loaded from: classes2.dex */
    public static final class NetworkUsageMetric extends GeneratedMessageLite<NetworkUsageMetric, NetworkUsageMetric.Builder> implements NetworkUsageMetricOrBuilder {
        private static final NetworkUsageMetric DEFAULT_INSTANCE;
        private static volatile Parser<NetworkUsageMetric> PARSER;
        private int bitField0_;
        private Internal.ProtobufList<NetworkEventUsage> networkEventUsage_ = emptyProtobufList();

        private NetworkUsageMetric() {
        }

        public int getNetworkEventUsageCount() {
            return this.networkEventUsage_.size();
        }

        public NetworkEventUsage getNetworkEventUsage(int index) {
            return this.networkEventUsage_.get(index);
        }

        private void ensureNetworkEventUsageIsMutable() {
            if (!this.networkEventUsage_.isModifiable()) {
                this.networkEventUsage_ = GeneratedMessageLite.mutableCopy(this.networkEventUsage_);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setNetworkEventUsage(int index, NetworkEventUsage value) {
            value.getClass();
            ensureNetworkEventUsageIsMutable();
            this.networkEventUsage_.set(index, value);
        }

        /* loaded from: classes2.dex */
        public static final class Builder extends GeneratedMessageLite.Builder<NetworkUsageMetric, NetworkUsageMetric.Builder> implements NetworkUsageMetricOrBuilder {
            /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                this();
            }

            private Builder() {
                super(NetworkUsageMetric.DEFAULT_INSTANCE);
            }

            public int getNetworkEventUsageCount() {
                return ((NetworkUsageMetric) this.instance).getNetworkEventUsageCount();
            }

            public NetworkEventUsage getNetworkEventUsage(int index) {
                return ((NetworkUsageMetric) this.instance).getNetworkEventUsage(index);
            }

            public Builder setNetworkEventUsage(int index, NetworkEventUsage.Builder builderForValue) {
                copyOnWrite();
                ((NetworkUsageMetric) this.instance).setNetworkEventUsage(index, builderForValue.build());
                return this;
            }
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke method, Object arg0, Object arg1) {
            switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[method.ordinal()]) {
                case 1:
                    return new NetworkUsageMetric();
                case 2:
                    return new Builder(null);
                case 3:
                    return newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"bitField0_", "networkEventUsage_", NetworkEventUsage.class});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<NetworkUsageMetric> parser = PARSER;
                    if (parser == null) {
                        synchronized (NetworkUsageMetric.class) {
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
            NetworkUsageMetric networkUsageMetric = new NetworkUsageMetric();
            DEFAULT_INSTANCE = networkUsageMetric;
            GeneratedMessageLite.registerDefaultInstance(NetworkUsageMetric.class, networkUsageMetric);
        }

        public static NetworkUsageMetric getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }
    }

    /* renamed from: logs.proto.wireless.performance.mobile.NetworkMetric$1  reason: invalid class name */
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
    public static final class NetworkEventUsage extends GeneratedMessageLite<NetworkEventUsage, NetworkEventUsage.Builder> implements NetworkEventUsageOrBuilder {
        private static final NetworkEventUsage DEFAULT_INSTANCE;
        private static volatile Parser<NetworkEventUsage> PARSER;
        private int bitField0_;
        private int hashedRpcPathMemoizedSerializedSize = -1;
        private String rpcPath_ = "";
        private Internal.LongList hashedRpcPath_ = emptyLongList();

        private NetworkEventUsage() {
        }

        public String getRpcPath() {
            return this.rpcPath_;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearRpcPath() {
            this.bitField0_ &= -262145;
            this.rpcPath_ = getDefaultInstance().getRpcPath();
        }

        private void ensureHashedRpcPathIsMutable() {
            if (!this.hashedRpcPath_.isModifiable()) {
                this.hashedRpcPath_ = GeneratedMessageLite.mutableCopy(this.hashedRpcPath_);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addHashedRpcPath(long value) {
            ensureHashedRpcPathIsMutable();
            this.hashedRpcPath_.addLong(value);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearHashedRpcPath() {
            this.hashedRpcPath_ = emptyLongList();
        }

        /* loaded from: classes2.dex */
        public static final class Builder extends GeneratedMessageLite.Builder<NetworkEventUsage, NetworkEventUsage.Builder> implements NetworkEventUsageOrBuilder {
            /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                this();
            }

            private Builder() {
                super(NetworkEventUsage.DEFAULT_INSTANCE);
            }

            public String getRpcPath() {
                return ((NetworkEventUsage) this.instance).getRpcPath();
            }

            public Builder clearRpcPath() {
                copyOnWrite();
                ((NetworkEventUsage) this.instance).clearRpcPath();
                return this;
            }

            public Builder addHashedRpcPath(long value) {
                copyOnWrite();
                ((NetworkEventUsage) this.instance).addHashedRpcPath(value);
                return this;
            }

            public Builder clearHashedRpcPath() {
                copyOnWrite();
                ((NetworkEventUsage) this.instance).clearHashedRpcPath();
                return this;
            }
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke method, Object arg0, Object arg1) {
            switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[method.ordinal()]) {
                case 1:
                    return new NetworkEventUsage();
                case 2:
                    return new Builder(null);
                case 3:
                    return newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0002\u0000\u0001\u0011\u0015\u0002\u0000\u0001\u0000\u0011\b\u0012\u0015(", new Object[]{"bitField0_", "rpcPath_", "hashedRpcPath_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<NetworkEventUsage> parser = PARSER;
                    if (parser == null) {
                        synchronized (NetworkEventUsage.class) {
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
            NetworkEventUsage networkEventUsage = new NetworkEventUsage();
            DEFAULT_INSTANCE = networkEventUsage;
            GeneratedMessageLite.registerDefaultInstance(NetworkEventUsage.class, networkEventUsage);
        }

        public static NetworkEventUsage getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }
    }
}
