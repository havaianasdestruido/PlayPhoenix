package logs.proto.wireless.performance.mobile;

import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.MessageLiteOrBuilder;
import com.google.protobuf.Parser;

/* loaded from: classes.dex */
public final class SystemHealthProto$PrimesStats extends GeneratedMessageLite<SystemHealthProto$PrimesStats, Builder> implements MessageLiteOrBuilder {
    private static final SystemHealthProto$PrimesStats DEFAULT_INSTANCE;
    private static volatile Parser<SystemHealthProto$PrimesStats> PARSER;
    private int bitField0_;
    private PrimesDebugMessage primesDebugMessage_;
    private byte memoizedIsInitialized = 2;
    private int estimatedCount_ = 1;

    /* loaded from: classes.dex */
    public final class Builder extends GeneratedMessageLite.Builder<SystemHealthProto$PrimesStats, Builder> implements MessageLiteOrBuilder {
        private Builder() {
            super(SystemHealthProto$PrimesStats.DEFAULT_INSTANCE);
        }

        /* synthetic */ Builder(SystemHealthProto$1 systemHealthProto$1) {
            this();
        }
    }

    /* loaded from: classes.dex */
    public final class PrimesDebugMessage extends GeneratedMessageLite<PrimesDebugMessage, Builder> implements MessageLiteOrBuilder {
        private static final PrimesDebugMessage DEFAULT_INSTANCE;
        private static volatile Parser<PrimesDebugMessage> PARSER;
        private int bitField0_;
        private byte memoizedIsInitialized = 2;
        private SystemHealthProto$CrashMetric previousCrash_;

        /* loaded from: classes.dex */
        public final class Builder extends GeneratedMessageLite.Builder<PrimesDebugMessage, Builder> implements MessageLiteOrBuilder {
            private Builder() {
                super(PrimesDebugMessage.DEFAULT_INSTANCE);
            }

            /* synthetic */ Builder(SystemHealthProto$1 systemHealthProto$1) {
                this();
            }
        }

        static {
            PrimesDebugMessage primesDebugMessage = new PrimesDebugMessage();
            DEFAULT_INSTANCE = primesDebugMessage;
            GeneratedMessageLite.registerDefaultInstance(PrimesDebugMessage.class, primesDebugMessage);
        }

        private PrimesDebugMessage() {
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            switch (SystemHealthProto$1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()]) {
                case 1:
                    return new PrimesDebugMessage();
                case 2:
                    return new Builder(null);
                case 3:
                    return newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0001\u0001ᐉ\u0000", new Object[]{"bitField0_", "previousCrash_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<PrimesDebugMessage> parser = PARSER;
                    if (parser == null) {
                        synchronized (PrimesDebugMessage.class) {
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
                    this.memoizedIsInitialized = obj == null ? (byte) 0 : (byte) 1;
                    return null;
                default:
                    throw new UnsupportedOperationException();
            }
        }
    }

    static {
        SystemHealthProto$PrimesStats systemHealthProto$PrimesStats = new SystemHealthProto$PrimesStats();
        DEFAULT_INSTANCE = systemHealthProto$PrimesStats;
        GeneratedMessageLite.registerDefaultInstance(SystemHealthProto$PrimesStats.class, systemHealthProto$PrimesStats);
    }

    private SystemHealthProto$PrimesStats() {
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        switch (SystemHealthProto$1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()]) {
            case 1:
                return new SystemHealthProto$PrimesStats();
            case 2:
                return new Builder(null);
            case 3:
                return newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0001\u0000\u0001\u0003\u0003\u0001\u0000\u0000\u0001\u0003ᐉ\u0002", new Object[]{"bitField0_", "primesDebugMessage_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<SystemHealthProto$PrimesStats> parser = PARSER;
                if (parser == null) {
                    synchronized (SystemHealthProto$PrimesStats.class) {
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
                this.memoizedIsInitialized = obj == null ? (byte) 0 : (byte) 1;
                return null;
            default:
                throw new UnsupportedOperationException();
        }
    }
}
