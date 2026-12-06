package com.google.knowledge.graph.protomesh;

import com.google.protobuf.ByteString;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.MessageLiteOrBuilder;
import com.google.protobuf.Parser;

/* loaded from: classes.dex */
public final class Protomesh$StagingProto extends GeneratedMessageLite.ExtendableMessage<Protomesh$StagingProto, Builder> implements MessageLiteOrBuilder {
    private static final Protomesh$StagingProto DEFAULT_INSTANCE;
    private static volatile Parser<Protomesh$StagingProto> PARSER;
    private byte memoizedIsInitialized = 2;
    private String stringValue_ = "";
    private ByteString bytesValue_ = ByteString.EMPTY;

    /* loaded from: classes.dex */
    public final class Builder extends GeneratedMessageLite.ExtendableBuilder<Protomesh$StagingProto, Builder> implements MessageLiteOrBuilder {
        private Builder() {
            super(Protomesh$StagingProto.DEFAULT_INSTANCE);
        }

        /* synthetic */ Builder(Protomesh$1 protomesh$1) {
            this();
        }
    }

    static {
        Protomesh$StagingProto protomesh$StagingProto = new Protomesh$StagingProto();
        DEFAULT_INSTANCE = protomesh$StagingProto;
        GeneratedMessageLite.registerDefaultInstance(Protomesh$StagingProto.class, protomesh$StagingProto);
    }

    private Protomesh$StagingProto() {
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        switch (Protomesh$1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()]) {
            case 1:
                return new Protomesh$StagingProto();
            case 2:
                return new Builder(null);
            case 3:
                return newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0000", null);
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<Protomesh$StagingProto> parser = PARSER;
                if (parser == null) {
                    synchronized (Protomesh$StagingProto.class) {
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
