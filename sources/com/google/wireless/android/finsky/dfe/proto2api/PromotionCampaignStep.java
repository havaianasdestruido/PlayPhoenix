package com.google.wireless.android.finsky.dfe.proto2api;

import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.Internal;
import com.google.protobuf.Parser;
import com.google.wireless.android.finsky.proto2api.Common;

/* loaded from: classes2.dex */
public final class PromotionCampaignStep extends GeneratedMessageLite<PromotionCampaignStep, PromotionCampaignStep.Builder> implements PromotionCampaignStepOrBuilder {
    private static final PromotionCampaignStep DEFAULT_INSTANCE;
    private static volatile Parser<PromotionCampaignStep> PARSER;
    private int bitField0_;
    private PromotionCampaignStepButton button_;
    private Common.Image image_;
    private byte memoizedIsInitialized = 2;

    private PromotionCampaignStep() {
    }

    /* loaded from: classes2.dex */
    public enum CompletionStage implements Internal.EnumLite {
        UNKNOWN_COMPLETION_STAGE(0),
        NOT_STARTED(1),
        IN_PROGRESS(2),
        COMPLETED(3);
        
        private static final Internal.EnumLiteMap<CompletionStage> internalValueMap = new Internal.EnumLiteMap<CompletionStage>() { // from class: com.google.wireless.android.finsky.dfe.proto2api.PromotionCampaignStep.CompletionStage.1
            @Override // com.google.protobuf.Internal.EnumLiteMap
            public CompletionStage findValueByNumber(int number) {
                return CompletionStage.forNumber(number);
            }
        };
        private final int value;

        @Override // com.google.protobuf.Internal.EnumLite
        public final int getNumber() {
            return this.value;
        }

        public static CompletionStage forNumber(int value) {
            if (value != 0) {
                if (value != 1) {
                    if (value != 2) {
                        if (value == 3) {
                            return COMPLETED;
                        }
                        return null;
                    }
                    return IN_PROGRESS;
                }
                return NOT_STARTED;
            }
            return UNKNOWN_COMPLETION_STAGE;
        }

        @Override // java.lang.Enum
        public String toString() {
            return "<" + getClass().getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + getNumber() + " name=" + name() + '>';
        }

        CompletionStage(int value) {
            this.value = value;
        }
    }

    /* loaded from: classes2.dex */
    public static final class Builder extends GeneratedMessageLite.Builder<PromotionCampaignStep, PromotionCampaignStep.Builder> implements PromotionCampaignStepOrBuilder {
        /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
            this();
        }

        private Builder() {
            super(PromotionCampaignStep.DEFAULT_INSTANCE);
        }
    }

    /* renamed from: com.google.wireless.android.finsky.dfe.proto2api.PromotionCampaignStep$1  reason: invalid class name */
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

    @Override // com.google.protobuf.GeneratedMessageLite
    protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke method, Object arg0, Object arg1) {
        switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[method.ordinal()]) {
            case 1:
                return new PromotionCampaignStep();
            case 2:
                return new Builder(null);
            case 3:
                return newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0002\u0000\u0001\u0004\u0006\u0002\u0000\u0000\u0002\u0004Љ\u0003\u0006Љ\u0004", new Object[]{"bitField0_", "image_", "button_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<PromotionCampaignStep> parser = PARSER;
                if (parser == null) {
                    synchronized (PromotionCampaignStep.class) {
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
                this.memoizedIsInitialized = (byte) (arg0 == null ? 0 : 1);
                return null;
            default:
                throw new UnsupportedOperationException();
        }
    }

    static {
        PromotionCampaignStep promotionCampaignStep = new PromotionCampaignStep();
        DEFAULT_INSTANCE = promotionCampaignStep;
        GeneratedMessageLite.registerDefaultInstance(PromotionCampaignStep.class, promotionCampaignStep);
    }
}
