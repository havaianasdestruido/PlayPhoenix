package logs.proto.wireless.performance.mobile;

import com.google.common.logging.proto2api.Logrecord$LogRecordProto;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.Internal;
import com.google.protobuf.MessageLiteOrBuilder;
import com.google.protobuf.Parser;

/* loaded from: classes.dex */
public final class SystemHealthProto$ClientErrorLoggingMetric extends GeneratedMessageLite<SystemHealthProto$ClientErrorLoggingMetric, Builder> implements MessageLiteOrBuilder {
    private static final SystemHealthProto$ClientErrorLoggingMetric DEFAULT_INSTANCE;
    private static volatile Parser<SystemHealthProto$ClientErrorLoggingMetric> PARSER;
    private int bitField0_;
    private Logrecord$LogRecordProto logRecord_;
    private byte memoizedIsInitialized = 2;
    private String activeComponentName_ = "";
    private String threadName_ = "";
    private Internal.ProtobufList allowedParameters_ = emptyProtobufList();
    private Internal.ProtobufList<String> traceSpans_ = GeneratedMessageLite.emptyProtobufList();

    /* loaded from: classes.dex */
    public final class Builder extends GeneratedMessageLite.Builder<SystemHealthProto$ClientErrorLoggingMetric, Builder> implements MessageLiteOrBuilder {
        private Builder() {
            super(SystemHealthProto$ClientErrorLoggingMetric.DEFAULT_INSTANCE);
        }

        /* synthetic */ Builder(SystemHealthProto$1 systemHealthProto$1) {
            this();
        }
    }

    static {
        SystemHealthProto$ClientErrorLoggingMetric systemHealthProto$ClientErrorLoggingMetric = new SystemHealthProto$ClientErrorLoggingMetric();
        DEFAULT_INSTANCE = systemHealthProto$ClientErrorLoggingMetric;
        GeneratedMessageLite.registerDefaultInstance(SystemHealthProto$ClientErrorLoggingMetric.class, systemHealthProto$ClientErrorLoggingMetric);
    }

    private SystemHealthProto$ClientErrorLoggingMetric() {
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        switch (SystemHealthProto$1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()]) {
            case 1:
                return new SystemHealthProto$ClientErrorLoggingMetric();
            case 2:
                return new Builder(null);
            case 3:
                return newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0001\u0000\u0001\u0005\u0005\u0001\u0000\u0000\u0001\u0005ᐉ\u0004", new Object[]{"bitField0_", "logRecord_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<SystemHealthProto$ClientErrorLoggingMetric> parser = PARSER;
                if (parser == null) {
                    synchronized (SystemHealthProto$ClientErrorLoggingMetric.class) {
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
