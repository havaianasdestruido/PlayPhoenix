package com.google.common.logging.proto2api;

import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.Internal;
import com.google.protobuf.MessageLiteOrBuilder;
import com.google.protobuf.Parser;

/* loaded from: classes.dex */
public final class Logrecord$ThrowableBlockProto extends GeneratedMessageLite<Logrecord$ThrowableBlockProto, Builder> implements MessageLiteOrBuilder {
    private static final Logrecord$ThrowableBlockProto DEFAULT_INSTANCE;
    private static volatile Parser<Logrecord$ThrowableBlockProto> PARSER;
    private int bitField0_;
    private byte memoizedIsInitialized = 2;
    private String originalClass_ = "";
    private String message_ = "";
    private Internal.ProtobufList stackTraceElement_ = emptyProtobufList();

    /* loaded from: classes.dex */
    public final class Builder extends GeneratedMessageLite.Builder<Logrecord$ThrowableBlockProto, Builder> implements MessageLiteOrBuilder {
        private Builder() {
            super(Logrecord$ThrowableBlockProto.DEFAULT_INSTANCE);
        }

        /* synthetic */ Builder(Logrecord$1 logrecord$1) {
            this();
        }
    }

    static {
        Logrecord$ThrowableBlockProto logrecord$ThrowableBlockProto = new Logrecord$ThrowableBlockProto();
        DEFAULT_INSTANCE = logrecord$ThrowableBlockProto;
        GeneratedMessageLite.registerDefaultInstance(Logrecord$ThrowableBlockProto.class, logrecord$ThrowableBlockProto);
    }

    private Logrecord$ThrowableBlockProto() {
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        switch (Logrecord$1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()]) {
            case 1:
                return new Logrecord$ThrowableBlockProto();
            case 2:
                return new Builder(null);
            case 3:
                return newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0001\u0001ᔈ\u0000", new Object[]{"bitField0_", "originalClass_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<Logrecord$ThrowableBlockProto> parser = PARSER;
                if (parser == null) {
                    synchronized (Logrecord$ThrowableBlockProto.class) {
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
