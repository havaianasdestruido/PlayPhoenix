package com.google.common.logging.proto2api;

import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.MessageLiteOrBuilder;
import com.google.protobuf.Parser;

/* loaded from: classes.dex */
public final class ClickTrackingCgi$ClickTrackingCGI extends GeneratedMessageLite<ClickTrackingCgi$ClickTrackingCGI, Builder> implements MessageLiteOrBuilder {
    private static final ClickTrackingCgi$ClickTrackingCGI DEFAULT_INSTANCE;
    private static volatile Parser<ClickTrackingCgi$ClickTrackingCGI> PARSER;
    private int bitField0_;
    private Eventid$ClientEventIdMessage veEventId_;
    private byte memoizedIsInitialized = 2;
    private int veIndex_ = -1;
    private int nonArchivalVeIndex_ = -1;
    private int elementIndex_ = -1;
    private int resultIndex_ = -1;
    private int resultGroupElementIndex_ = -1;
    private int youtubeVeCounter_ = -1;

    /* loaded from: classes.dex */
    public final class Builder extends GeneratedMessageLite.Builder<ClickTrackingCgi$ClickTrackingCGI, Builder> implements MessageLiteOrBuilder {
        private Builder() {
            super(ClickTrackingCgi$ClickTrackingCGI.DEFAULT_INSTANCE);
        }

        /* synthetic */ Builder(ClickTrackingCgi$1 clickTrackingCgi$1) {
            this();
        }
    }

    static {
        ClickTrackingCgi$ClickTrackingCGI clickTrackingCgi$ClickTrackingCGI = new ClickTrackingCgi$ClickTrackingCGI();
        DEFAULT_INSTANCE = clickTrackingCgi$ClickTrackingCGI;
        GeneratedMessageLite.registerDefaultInstance(ClickTrackingCgi$ClickTrackingCGI.class, clickTrackingCgi$ClickTrackingCGI);
    }

    private ClickTrackingCgi$ClickTrackingCGI() {
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        switch (ClickTrackingCgi$1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()]) {
            case 1:
                return new ClickTrackingCgi$ClickTrackingCGI();
            case 2:
                return new Builder(null);
            case 3:
                return newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0001\u0000\u0001\r\r\u0001\u0000\u0000\u0001\rᐉ\u000b", new Object[]{"bitField0_", "veEventId_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<ClickTrackingCgi$ClickTrackingCGI> parser = PARSER;
                if (parser == null) {
                    synchronized (ClickTrackingCgi$ClickTrackingCGI.class) {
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
