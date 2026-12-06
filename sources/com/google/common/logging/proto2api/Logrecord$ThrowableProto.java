package com.google.common.logging.proto2api;

import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.Internal;
import com.google.protobuf.MessageLiteOrBuilder;
import com.google.protobuf.Parser;

/* loaded from: classes.dex */
public final class Logrecord$ThrowableProto extends GeneratedMessageLite<Logrecord$ThrowableProto, Builder> implements MessageLiteOrBuilder {
    private static final Logrecord$ThrowableProto DEFAULT_INSTANCE;
    private static volatile Parser<Logrecord$ThrowableProto> PARSER;
    private int bitField0_;
    private Logrecord$ThrowableBlockProto outermost_;
    private byte memoizedIsInitialized = 2;
    private Internal.ProtobufList<Logrecord$ThrowableBlockProto> causes_ = emptyProtobufList();
    private int language_ = 1;

    /* loaded from: classes.dex */
    public final class Builder extends GeneratedMessageLite.Builder<Logrecord$ThrowableProto, Builder> implements MessageLiteOrBuilder {
        private Builder() {
            super(Logrecord$ThrowableProto.DEFAULT_INSTANCE);
        }

        /* synthetic */ Builder(Logrecord$1 logrecord$1) {
            this();
        }
    }

    static {
        Logrecord$ThrowableProto logrecord$ThrowableProto = new Logrecord$ThrowableProto();
        DEFAULT_INSTANCE = logrecord$ThrowableProto;
        GeneratedMessageLite.registerDefaultInstance(Logrecord$ThrowableProto.class, logrecord$ThrowableProto);
    }

    private Logrecord$ThrowableProto() {
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        switch (Logrecord$1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()]) {
            case 1:
                return new Logrecord$ThrowableProto();
            case 2:
                return new Builder(null);
            case 3:
                return newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0001\u0001ᔉ\u0000", new Object[]{"bitField0_", "outermost_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<Logrecord$ThrowableProto> parser = PARSER;
                if (parser == null) {
                    synchronized (Logrecord$ThrowableProto.class) {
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
