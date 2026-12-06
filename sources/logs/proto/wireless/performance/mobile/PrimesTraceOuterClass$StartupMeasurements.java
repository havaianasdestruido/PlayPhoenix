package logs.proto.wireless.performance.mobile;

import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.MapEntryLite;
import com.google.protobuf.MapFieldLite;
import com.google.protobuf.MessageLiteOrBuilder;
import com.google.protobuf.Parser;
import com.google.protobuf.WireFormat;

/* loaded from: classes.dex */
public final class PrimesTraceOuterClass$StartupMeasurements extends GeneratedMessageLite<PrimesTraceOuterClass$StartupMeasurements, Builder> implements MessageLiteOrBuilder {
    private static final PrimesTraceOuterClass$StartupMeasurements DEFAULT_INSTANCE;
    private static volatile Parser<PrimesTraceOuterClass$StartupMeasurements> PARSER;
    private MapFieldLite<Integer, Long> customMetricsMs_ = MapFieldLite.emptyMapField();

    /* loaded from: classes.dex */
    public final class Builder extends GeneratedMessageLite.Builder<PrimesTraceOuterClass$StartupMeasurements, Builder> implements MessageLiteOrBuilder {
        private Builder() {
            super(PrimesTraceOuterClass$StartupMeasurements.DEFAULT_INSTANCE);
        }

        /* synthetic */ Builder(PrimesTraceOuterClass$1 primesTraceOuterClass$1) {
            this();
        }
    }

    /* loaded from: classes.dex */
    final class CustomMetricsMsDefaultEntryHolder {
        static final MapEntryLite<Integer, Long> defaultEntry = MapEntryLite.newDefaultInstance(WireFormat.FieldType.INT32, 0, WireFormat.FieldType.INT64, 0L);
    }

    static {
        PrimesTraceOuterClass$StartupMeasurements primesTraceOuterClass$StartupMeasurements = new PrimesTraceOuterClass$StartupMeasurements();
        DEFAULT_INSTANCE = primesTraceOuterClass$StartupMeasurements;
        GeneratedMessageLite.registerDefaultInstance(PrimesTraceOuterClass$StartupMeasurements.class, primesTraceOuterClass$StartupMeasurements);
    }

    private PrimesTraceOuterClass$StartupMeasurements() {
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        switch (PrimesTraceOuterClass$1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()]) {
            case 1:
                return new PrimesTraceOuterClass$StartupMeasurements();
            case 2:
                return new Builder(null);
            case 3:
                return newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0001\u0000\u0000\u0010\u0010\u0001\u0001\u0000\u0000\u00102", new Object[]{"customMetricsMs_", CustomMetricsMsDefaultEntryHolder.defaultEntry});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<PrimesTraceOuterClass$StartupMeasurements> parser = PARSER;
                if (parser == null) {
                    synchronized (PrimesTraceOuterClass$StartupMeasurements.class) {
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
}
