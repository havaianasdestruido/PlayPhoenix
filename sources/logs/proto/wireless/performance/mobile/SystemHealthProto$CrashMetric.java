package logs.proto.wireless.performance.mobile;

import com.google.common.logging.proto2api.Logrecord$ThrowableProto;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.MessageLiteOrBuilder;
import com.google.protobuf.Parser;

/* loaded from: classes.dex */
public final class SystemHealthProto$CrashMetric extends GeneratedMessageLite<SystemHealthProto$CrashMetric, Builder> implements MessageLiteOrBuilder {
    private static final SystemHealthProto$CrashMetric DEFAULT_INSTANCE;
    private static volatile Parser<SystemHealthProto$CrashMetric> PARSER;
    private int bitField0_;
    private Logrecord$ThrowableProto exception_;
    private byte memoizedIsInitialized = 2;
    private String activeComponentName_ = "";
    private String threadName_ = "";
    private String crashClassName_ = "";

    /* loaded from: classes.dex */
    public final class Builder extends GeneratedMessageLite.Builder<SystemHealthProto$CrashMetric, Builder> implements MessageLiteOrBuilder {
        private Builder() {
            super(SystemHealthProto$CrashMetric.DEFAULT_INSTANCE);
        }

        /* synthetic */ Builder(SystemHealthProto$1 systemHealthProto$1) {
            this();
        }
    }

    static {
        SystemHealthProto$CrashMetric systemHealthProto$CrashMetric = new SystemHealthProto$CrashMetric();
        DEFAULT_INSTANCE = systemHealthProto$CrashMetric;
        GeneratedMessageLite.registerDefaultInstance(SystemHealthProto$CrashMetric.class, systemHealthProto$CrashMetric);
    }

    private SystemHealthProto$CrashMetric() {
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        switch (SystemHealthProto$1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()]) {
            case 1:
                return new SystemHealthProto$CrashMetric();
            case 2:
                return new Builder(null);
            case 3:
                return newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0001\u0000\u0001\t\t\u0001\u0000\u0000\u0001\tᐉ\b", new Object[]{"bitField0_", "exception_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<SystemHealthProto$CrashMetric> parser = PARSER;
                if (parser == null) {
                    synchronized (SystemHealthProto$CrashMetric.class) {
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
