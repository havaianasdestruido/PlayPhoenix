package logs.proto.wireless.performance.mobile;

import android.support.v4.app.NotificationCompat;
import com.google.protobuf.AbstractMessageLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.Internal;
import com.google.protobuf.MessageLiteOrBuilder;
import com.google.protobuf.Parser;

/* loaded from: classes2.dex */
public final class PrimesTraceOuterClass {

    /* loaded from: classes2.dex */
    public interface PrimesTraceOrBuilder extends MessageLiteOrBuilder {
    }

    /* loaded from: classes2.dex */
    public interface SpanOrBuilder extends MessageLiteOrBuilder {
    }

    /* loaded from: classes2.dex */
    public enum EndStatus implements Internal.EnumLite {
        UNKNOWN_STATUS(0),
        SUCCESS(1),
        ERROR(2),
        CANCEL(3);
        
        private static final Internal.EnumLiteMap<EndStatus> internalValueMap = new Internal.EnumLiteMap<EndStatus>() { // from class: logs.proto.wireless.performance.mobile.PrimesTraceOuterClass.EndStatus.1
            @Override // com.google.protobuf.Internal.EnumLiteMap
            public EndStatus findValueByNumber(int number) {
                return EndStatus.forNumber(number);
            }
        };
        private final int value;

        @Override // com.google.protobuf.Internal.EnumLite
        public final int getNumber() {
            return this.value;
        }

        public static EndStatus forNumber(int value) {
            if (value != 0) {
                if (value != 1) {
                    if (value != 2) {
                        if (value == 3) {
                            return CANCEL;
                        }
                        return null;
                    }
                    return ERROR;
                }
                return SUCCESS;
            }
            return UNKNOWN_STATUS;
        }

        public static Internal.EnumVerifier internalGetVerifier() {
            return EndStatusVerifier.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* loaded from: classes2.dex */
        public static final class EndStatusVerifier implements Internal.EnumVerifier {
            static final Internal.EnumVerifier INSTANCE = new EndStatusVerifier();

            private EndStatusVerifier() {
            }

            @Override // com.google.protobuf.Internal.EnumVerifier
            public boolean isInRange(int number) {
                return EndStatus.forNumber(number) != null;
            }
        }

        @Override // java.lang.Enum
        public String toString() {
            return "<" + getClass().getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + getNumber() + " name=" + name() + '>';
        }

        EndStatus(int value) {
            this.value = value;
        }
    }

    /* loaded from: classes2.dex */
    public static final class PrimesTrace extends GeneratedMessageLite<PrimesTrace, PrimesTrace.Builder> implements PrimesTraceOrBuilder {
        private static final PrimesTrace DEFAULT_INSTANCE;
        private static volatile Parser<PrimesTrace> PARSER;
        private int bitField0_;
        private Internal.ProtobufList<Span> spans_ = emptyProtobufList();
        private long traceId_;
        private int traceType_;

        private PrimesTrace() {
        }

        /* loaded from: classes2.dex */
        public enum TraceType implements Internal.EnumLite {
            UNKNOWN(0),
            TIKTOK_TRACE(1),
            MINI_TRACE(2),
            PRIMES_TRACE(3);
            
            private static final Internal.EnumLiteMap<TraceType> internalValueMap = new Internal.EnumLiteMap<TraceType>() { // from class: logs.proto.wireless.performance.mobile.PrimesTraceOuterClass.PrimesTrace.TraceType.1
                @Override // com.google.protobuf.Internal.EnumLiteMap
                public TraceType findValueByNumber(int number) {
                    return TraceType.forNumber(number);
                }
            };
            private final int value;

            @Override // com.google.protobuf.Internal.EnumLite
            public final int getNumber() {
                return this.value;
            }

            public static TraceType forNumber(int value) {
                if (value != 0) {
                    if (value != 1) {
                        if (value != 2) {
                            if (value == 3) {
                                return PRIMES_TRACE;
                            }
                            return null;
                        }
                        return MINI_TRACE;
                    }
                    return TIKTOK_TRACE;
                }
                return UNKNOWN;
            }

            public static Internal.EnumVerifier internalGetVerifier() {
                return TraceTypeVerifier.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            /* loaded from: classes2.dex */
            public static final class TraceTypeVerifier implements Internal.EnumVerifier {
                static final Internal.EnumVerifier INSTANCE = new TraceTypeVerifier();

                private TraceTypeVerifier() {
                }

                @Override // com.google.protobuf.Internal.EnumVerifier
                public boolean isInRange(int number) {
                    return TraceType.forNumber(number) != null;
                }
            }

            @Override // java.lang.Enum
            public String toString() {
                return "<" + getClass().getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + getNumber() + " name=" + name() + '>';
            }

            TraceType(int value) {
                this.value = value;
            }
        }

        public boolean hasTraceId() {
            return (this.bitField0_ & 1) != 0;
        }

        public long getTraceId() {
            return this.traceId_;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setTraceId(long value) {
            this.bitField0_ |= 1;
            this.traceId_ = value;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setTraceType(TraceType value) {
            this.traceType_ = value.getNumber();
            this.bitField0_ |= 2;
        }

        public int getSpansCount() {
            return this.spans_.size();
        }

        public Span getSpans(int index) {
            return this.spans_.get(index);
        }

        private void ensureSpansIsMutable() {
            if (!this.spans_.isModifiable()) {
                this.spans_ = GeneratedMessageLite.mutableCopy(this.spans_);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setSpans(int index, Span value) {
            value.getClass();
            ensureSpansIsMutable();
            this.spans_.set(index, value);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addAllSpans(Iterable<? extends Span> values) {
            ensureSpansIsMutable();
            AbstractMessageLite.addAll(values, this.spans_);
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        /* loaded from: classes2.dex */
        public static final class Builder extends GeneratedMessageLite.Builder<PrimesTrace, PrimesTrace.Builder> implements PrimesTraceOrBuilder {
            /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                this();
            }

            private Builder() {
                super(PrimesTrace.DEFAULT_INSTANCE);
            }

            public Builder setTraceId(long value) {
                copyOnWrite();
                ((PrimesTrace) this.instance).setTraceId(value);
                return this;
            }

            public Builder setTraceType(TraceType value) {
                copyOnWrite();
                ((PrimesTrace) this.instance).setTraceType(value);
                return this;
            }

            public int getSpansCount() {
                return ((PrimesTrace) this.instance).getSpansCount();
            }

            public Span getSpans(int index) {
                return ((PrimesTrace) this.instance).getSpans(index);
            }

            public Builder setSpans(int index, Span.Builder builderForValue) {
                copyOnWrite();
                ((PrimesTrace) this.instance).setSpans(index, builderForValue.build());
                return this;
            }

            public Builder addAllSpans(Iterable<? extends Span> values) {
                copyOnWrite();
                ((PrimesTrace) this.instance).addAllSpans(values);
                return this;
            }
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke method, Object arg0, Object arg1) {
            switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[method.ordinal()]) {
                case 1:
                    return new PrimesTrace();
                case 2:
                    return new Builder(null);
                case 3:
                    return newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0000\u0001\u0005\u0000\u0002\u001b\u0003\f\u0001", new Object[]{"bitField0_", "traceId_", "spans_", Span.class, "traceType_", TraceType.internalGetVerifier()});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<PrimesTrace> parser = PARSER;
                    if (parser == null) {
                        synchronized (PrimesTrace.class) {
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
            PrimesTrace primesTrace = new PrimesTrace();
            DEFAULT_INSTANCE = primesTrace;
            GeneratedMessageLite.registerDefaultInstance(PrimesTrace.class, primesTrace);
        }

        public static PrimesTrace getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }
    }

    /* renamed from: logs.proto.wireless.performance.mobile.PrimesTraceOuterClass$1  reason: invalid class name */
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
    public static final class Span extends GeneratedMessageLite<Span, Span.Builder> implements SpanOrBuilder {
        private static final Span DEFAULT_INSTANCE;
        private static volatile Parser<Span> PARSER;
        private int bitField0_;
        private long durationMs_;
        private long hashedName_;
        private long id_;
        private long parentId_;
        private int spanType_;
        private long startTimeMs_;
        private long threadId_;
        private String constantName_ = "";
        private String name_ = "";

        private Span() {
        }

        /* loaded from: classes2.dex */
        public enum SpanType implements Internal.EnumLite {
            NONE(0),
            TRACE(1),
            DEPRECATED_SCENARIO(2),
            METRIC(3),
            TIMER(4),
            DOMINANT_SPAN(5);
            
            private static final Internal.EnumLiteMap<SpanType> internalValueMap = new Internal.EnumLiteMap<SpanType>() { // from class: logs.proto.wireless.performance.mobile.PrimesTraceOuterClass.Span.SpanType.1
                @Override // com.google.protobuf.Internal.EnumLiteMap
                public SpanType findValueByNumber(int number) {
                    return SpanType.forNumber(number);
                }
            };
            private final int value;

            @Override // com.google.protobuf.Internal.EnumLite
            public final int getNumber() {
                return this.value;
            }

            public static SpanType forNumber(int value) {
                if (value != 0) {
                    if (value != 1) {
                        if (value != 2) {
                            if (value != 3) {
                                if (value != 4) {
                                    if (value == 5) {
                                        return DOMINANT_SPAN;
                                    }
                                    return null;
                                }
                                return TIMER;
                            }
                            return METRIC;
                        }
                        return DEPRECATED_SCENARIO;
                    }
                    return TRACE;
                }
                return NONE;
            }

            public static Internal.EnumVerifier internalGetVerifier() {
                return SpanTypeVerifier.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            /* loaded from: classes2.dex */
            public static final class SpanTypeVerifier implements Internal.EnumVerifier {
                static final Internal.EnumVerifier INSTANCE = new SpanTypeVerifier();

                private SpanTypeVerifier() {
                }

                @Override // com.google.protobuf.Internal.EnumVerifier
                public boolean isInRange(int number) {
                    return SpanType.forNumber(number) != null;
                }
            }

            @Override // java.lang.Enum
            public String toString() {
                return "<" + getClass().getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + getNumber() + " name=" + name() + '>';
            }

            SpanType(int value) {
                this.value = value;
            }
        }

        public String getConstantName() {
            return this.constantName_;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setConstantName(String value) {
            value.getClass();
            this.bitField0_ |= 1;
            this.constantName_ = value;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setHashedName(long value) {
            this.bitField0_ |= 2;
            this.hashedName_ = value;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearHashedName() {
            this.bitField0_ &= -3;
            this.hashedName_ = 0L;
        }

        public String getName() {
            return this.name_;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setName(String value) {
            value.getClass();
            this.bitField0_ |= 4;
            this.name_ = value;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearName() {
            this.bitField0_ &= -5;
            this.name_ = getDefaultInstance().getName();
        }

        public long getId() {
            return this.id_;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setId(long value) {
            this.bitField0_ |= 8;
            this.id_ = value;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setParentId(long value) {
            this.bitField0_ |= 16;
            this.parentId_ = value;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setStartTimeMs(long value) {
            this.bitField0_ |= 32;
            this.startTimeMs_ = value;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setDurationMs(long value) {
            this.bitField0_ |= 64;
            this.durationMs_ = value;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setThreadId(long value) {
            this.bitField0_ |= 256;
            this.threadId_ = value;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setSpanType(SpanType value) {
            this.spanType_ = value.getNumber();
            this.bitField0_ |= NotificationCompat.FLAG_GROUP_SUMMARY;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        /* loaded from: classes2.dex */
        public static final class Builder extends GeneratedMessageLite.Builder<Span, Span.Builder> implements SpanOrBuilder {
            /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                this();
            }

            private Builder() {
                super(Span.DEFAULT_INSTANCE);
            }

            public String getConstantName() {
                return ((Span) this.instance).getConstantName();
            }

            public Builder setConstantName(String value) {
                copyOnWrite();
                ((Span) this.instance).setConstantName(value);
                return this;
            }

            public Builder setHashedName(long value) {
                copyOnWrite();
                ((Span) this.instance).setHashedName(value);
                return this;
            }

            public Builder clearHashedName() {
                copyOnWrite();
                ((Span) this.instance).clearHashedName();
                return this;
            }

            public String getName() {
                return ((Span) this.instance).getName();
            }

            public Builder setName(String value) {
                copyOnWrite();
                ((Span) this.instance).setName(value);
                return this;
            }

            public Builder clearName() {
                copyOnWrite();
                ((Span) this.instance).clearName();
                return this;
            }

            public long getId() {
                return ((Span) this.instance).getId();
            }

            public Builder setId(long value) {
                copyOnWrite();
                ((Span) this.instance).setId(value);
                return this;
            }

            public Builder setParentId(long value) {
                copyOnWrite();
                ((Span) this.instance).setParentId(value);
                return this;
            }

            public Builder setStartTimeMs(long value) {
                copyOnWrite();
                ((Span) this.instance).setStartTimeMs(value);
                return this;
            }

            public Builder setDurationMs(long value) {
                copyOnWrite();
                ((Span) this.instance).setDurationMs(value);
                return this;
            }

            public Builder setThreadId(long value) {
                copyOnWrite();
                ((Span) this.instance).setThreadId(value);
                return this;
            }

            public Builder setSpanType(SpanType value) {
                copyOnWrite();
                ((Span) this.instance).setSpanType(value);
                return this;
            }
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke method, Object arg0, Object arg1) {
            switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[method.ordinal()]) {
                case 1:
                    return new Span();
                case 2:
                    return new Builder(null);
                case 3:
                    return newMessageInfo(DEFAULT_INSTANCE, "\u0001\t\u0000\u0001\u0001\t\t\u0000\u0000\u0000\u0001\b\u0000\u0002\u0005\u0003\u0003\u0005\u0004\u0004\u0002\u0005\u0005\u0002\u0006\u0006\u0002\b\u0007\f\t\b\u0005\u0001\t\b\u0002", new Object[]{"bitField0_", "constantName_", "id_", "parentId_", "startTimeMs_", "durationMs_", "threadId_", "spanType_", SpanType.internalGetVerifier(), "hashedName_", "name_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<Span> parser = PARSER;
                    if (parser == null) {
                        synchronized (Span.class) {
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
            Span span = new Span();
            DEFAULT_INSTANCE = span;
            GeneratedMessageLite.registerDefaultInstance(Span.class, span);
        }

        public static Span getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }
    }
}
