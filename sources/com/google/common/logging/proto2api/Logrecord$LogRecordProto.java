package com.google.common.logging.proto2api;

import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.Internal;
import com.google.protobuf.MessageLiteOrBuilder;
import com.google.protobuf.Parser;

/* loaded from: classes.dex */
public final class Logrecord$LogRecordProto extends GeneratedMessageLite<Logrecord$LogRecordProto, Builder> implements MessageLiteOrBuilder {
    private static final Logrecord$LogRecordProto DEFAULT_INSTANCE;
    private static volatile Parser<Logrecord$LogRecordProto> PARSER;
    private int bitField0_;
    private Eventid$EventIdMessage eventId_;
    private int level_;
    private Logrecord$ThrowableProto thrown_;
    private byte memoizedIsInitialized = 2;
    private String threadName_ = "";
    private String sourceClassName_ = "";
    private String sourceMethodName_ = "";
    private String messageFormat_ = "";
    private String message_ = "";
    private Internal.ProtobufList<String> parameter_ = GeneratedMessageLite.emptyProtobufList();
    private Internal.ProtobufList<String> iosCallStackSymbols_ = GeneratedMessageLite.emptyProtobufList();
    private Internal.ProtobufList iosCodeModules_ = emptyProtobufList();

    /* loaded from: classes.dex */
    public final class Builder extends GeneratedMessageLite.Builder<Logrecord$LogRecordProto, Builder> implements MessageLiteOrBuilder {
        private Builder() {
            super(Logrecord$LogRecordProto.DEFAULT_INSTANCE);
        }

        /* synthetic */ Builder(Logrecord$1 logrecord$1) {
            this();
        }
    }

    static {
        Logrecord$LogRecordProto logrecord$LogRecordProto = new Logrecord$LogRecordProto();
        DEFAULT_INSTANCE = logrecord$LogRecordProto;
        GeneratedMessageLite.registerDefaultInstance(Logrecord$LogRecordProto.class, logrecord$LogRecordProto);
    }

    private Logrecord$LogRecordProto() {
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        switch (Logrecord$1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()]) {
            case 1:
                return new Logrecord$LogRecordProto();
            case 2:
                return new Builder(null);
            case 3:
                return newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0004\u0000\u0001\u0001\b\u0004\u0000\u0000\u0004\u0001ᔉ\u0000\u0002ᔈ\u0001\u0003ᔄ\u0002\bᐉ\t", new Object[]{"bitField0_", "eventId_", "threadName_", "level_", "thrown_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<Logrecord$LogRecordProto> parser = PARSER;
                if (parser == null) {
                    synchronized (Logrecord$LogRecordProto.class) {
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
