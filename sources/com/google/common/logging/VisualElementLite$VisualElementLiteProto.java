package com.google.common.logging;

import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.Internal;
import com.google.protobuf.MessageLiteOrBuilder;
import com.google.protobuf.Parser;

/* loaded from: classes.dex */
public final class VisualElementLite$VisualElementLiteProto extends GeneratedMessageLite.ExtendableMessage<VisualElementLite$VisualElementLiteProto, Builder> implements MessageLiteOrBuilder {
    private static final VisualElementLite$VisualElementLiteProto DEFAULT_INSTANCE;
    private static volatile Parser<VisualElementLite$VisualElementLiteProto> PARSER;
    private byte memoizedIsInitialized = 2;
    private int elementIndex_ = -1;
    private Internal.IntList containsElements_ = emptyIntList();
    private String targetUrl_ = "";
    private String language_ = "";
    private int adImpressionIndex_ = -1;

    /* loaded from: classes.dex */
    public final class Builder extends GeneratedMessageLite.ExtendableBuilder<VisualElementLite$VisualElementLiteProto, Builder> implements MessageLiteOrBuilder {
        private Builder() {
            super(VisualElementLite$VisualElementLiteProto.DEFAULT_INSTANCE);
        }

        /* synthetic */ Builder(VisualElementLite$1 visualElementLite$1) {
            this();
        }
    }

    static {
        VisualElementLite$VisualElementLiteProto visualElementLite$VisualElementLiteProto = new VisualElementLite$VisualElementLiteProto();
        DEFAULT_INSTANCE = visualElementLite$VisualElementLiteProto;
        GeneratedMessageLite.registerDefaultInstance(VisualElementLite$VisualElementLiteProto.class, visualElementLite$VisualElementLiteProto);
    }

    private VisualElementLite$VisualElementLiteProto() {
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        switch (VisualElementLite$1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()]) {
            case 1:
                return new VisualElementLite$VisualElementLiteProto();
            case 2:
                return new Builder(null);
            case 3:
                return newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0000", null);
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<VisualElementLite$VisualElementLiteProto> parser = PARSER;
                if (parser == null) {
                    synchronized (VisualElementLite$VisualElementLiteProto.class) {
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
