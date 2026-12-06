package logs.proto.wireless.performance.mobile;

import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.Internal;
import com.google.protobuf.MessageLiteOrBuilder;
import com.google.protobuf.Parser;

/* loaded from: classes.dex */
public final class SystemHealthProto$SystemHealthMetric extends GeneratedMessageLite<SystemHealthProto$SystemHealthMetric, Builder> implements MessageLiteOrBuilder {
    private static final SystemHealthProto$SystemHealthMetric DEFAULT_INSTANCE;
    private static volatile Parser<SystemHealthProto$SystemHealthMetric> PARSER;
    private int bitField0_;
    private SystemHealthProto$ClientErrorLoggingMetric clientErrorLoggingMetrics_;
    private SystemHealthProto$CrashMetric crashMetric_;
    private SystemHealthProto$PrimesStats primesStats_;
    private PrimesTraceOuterClass$PrimesTrace primesTrace_;
    private byte memoizedIsInitialized = 2;
    private String customEventName_ = "";
    private String constantEventName_ = "";
    private Internal.ProtobufList telemetryMetrics_ = emptyProtobufList();
    private Internal.ProtobufList aggregatedMetrics_ = emptyProtobufList();

    /* loaded from: classes.dex */
    public final class Builder extends GeneratedMessageLite.Builder<SystemHealthProto$SystemHealthMetric, Builder> implements MessageLiteOrBuilder {
        private Builder() {
            super(SystemHealthProto$SystemHealthMetric.DEFAULT_INSTANCE);
        }

        /* synthetic */ Builder(SystemHealthProto$1 systemHealthProto$1) {
            this();
        }
    }

    static {
        SystemHealthProto$SystemHealthMetric systemHealthProto$SystemHealthMetric = new SystemHealthProto$SystemHealthMetric();
        DEFAULT_INSTANCE = systemHealthProto$SystemHealthMetric;
        GeneratedMessageLite.registerDefaultInstance(SystemHealthProto$SystemHealthMetric.class, systemHealthProto$SystemHealthMetric);
    }

    private SystemHealthProto$SystemHealthMetric() {
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        switch (SystemHealthProto$1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()]) {
            case 1:
                return new SystemHealthProto$SystemHealthMetric();
            case 2:
                return new Builder(null);
            case 3:
                return newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0004\u0000\u0001\u0007\u001d\u0004\u0000\u0000\u0004\u0007ᐉ\u0006\bᐉ\u0007\u0010ᐉ\u000e\u001dᐉ\u0018", new Object[]{"bitField0_", "crashMetric_", "primesStats_", "primesTrace_", "clientErrorLoggingMetrics_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<SystemHealthProto$SystemHealthMetric> parser = PARSER;
                if (parser == null) {
                    synchronized (SystemHealthProto$SystemHealthMetric.class) {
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
