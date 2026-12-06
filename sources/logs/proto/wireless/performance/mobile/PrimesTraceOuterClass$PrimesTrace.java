package logs.proto.wireless.performance.mobile;

import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.Internal;
import com.google.protobuf.MessageLiteOrBuilder;
import com.google.protobuf.Parser;

/* loaded from: classes.dex */
public final class PrimesTraceOuterClass$PrimesTrace extends GeneratedMessageLite<PrimesTraceOuterClass$PrimesTrace, Builder> implements MessageLiteOrBuilder {
    private static final PrimesTraceOuterClass$PrimesTrace DEFAULT_INSTANCE;
    private static volatile Parser<PrimesTraceOuterClass$PrimesTrace> PARSER;
    private int bitField0_;
    private byte memoizedIsInitialized = 2;
    private Internal.ProtobufList spans_ = emptyProtobufList();
    private PrimesTraceOuterClass$StartupMeasurements startupMeasurements_;

    /* loaded from: classes.dex */
    public final class Builder extends GeneratedMessageLite.Builder<PrimesTraceOuterClass$PrimesTrace, Builder> implements MessageLiteOrBuilder {
        private Builder() {
            super(PrimesTraceOuterClass$PrimesTrace.DEFAULT_INSTANCE);
        }

        /* synthetic */ Builder(PrimesTraceOuterClass$1 primesTraceOuterClass$1) {
            this();
        }
    }

    static {
        PrimesTraceOuterClass$PrimesTrace primesTraceOuterClass$PrimesTrace = new PrimesTraceOuterClass$PrimesTrace();
        DEFAULT_INSTANCE = primesTraceOuterClass$PrimesTrace;
        GeneratedMessageLite.registerDefaultInstance(PrimesTraceOuterClass$PrimesTrace.class, primesTraceOuterClass$PrimesTrace);
    }

    private PrimesTraceOuterClass$PrimesTrace() {
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        switch (PrimesTraceOuterClass$1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()]) {
            case 1:
                return new PrimesTraceOuterClass$PrimesTrace();
            case 2:
                return new Builder(null);
            case 3:
                return newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0001\u0000\u0001\u0006\u0006\u0001\u0000\u0000\u0000\u0006ဉ\u0004", new Object[]{"bitField0_", "startupMeasurements_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<PrimesTraceOuterClass$PrimesTrace> parser = PARSER;
                if (parser == null) {
                    synchronized (PrimesTraceOuterClass$PrimesTrace.class) {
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
