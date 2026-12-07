package com.google.wireless.android.finsky.dfe.proto2api;

import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.Internal;
import com.google.protobuf.Parser;

/* loaded from: classes2.dex */
public final class SubscriptionSummaryContainer extends GeneratedMessageLite<SubscriptionSummaryContainer, SubscriptionSummaryContainer.Builder> implements SubscriptionSummaryContainerOrBuilder {
    private static final SubscriptionSummaryContainer DEFAULT_INSTANCE;
    private static volatile Parser<SubscriptionSummaryContainer> PARSER;
    private int bitField0_;
    private SubscriptionButton button_;
    private SubscriptionIconText iconMessage_;
    private SubscriptionIcon icon_;
    private Link link_;
    private byte memoizedIsInitialized = 2;
    private SubscriptionButton secondaryButton_;

    private SubscriptionSummaryContainer() {
    }

    /* loaded from: classes2.dex */
    public enum WarningRenderType implements Internal.EnumLite {
        UNKNOWN_WARNING_RENDER_TYPE(0),
        ALERT(1);
        
        private static final Internal.EnumLiteMap<WarningRenderType> internalValueMap = new Internal.EnumLiteMap<WarningRenderType>() { // from class: com.google.wireless.android.finsky.dfe.proto2api.SubscriptionSummaryContainer.WarningRenderType.1
            @Override // com.google.protobuf.Internal.EnumLiteMap
            public WarningRenderType findValueByNumber(int number) {
                return WarningRenderType.forNumber(number);
            }
        };
        private final int value;

        @Override // com.google.protobuf.Internal.EnumLite
        public final int getNumber() {
            return this.value;
        }

        public static WarningRenderType forNumber(int value) {
            if (value != 0) {
                if (value == 1) {
                    return ALERT;
                }
                return null;
            }
            return UNKNOWN_WARNING_RENDER_TYPE;
        }

        @Override // java.lang.Enum
        public String toString() {
            return "<" + getClass().getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + getNumber() + " name=" + name() + '>';
        }

        WarningRenderType(int value) {
            this.value = value;
        }
    }

    /* loaded from: classes2.dex */
    public static final class Builder extends GeneratedMessageLite.Builder<SubscriptionSummaryContainer, SubscriptionSummaryContainer.Builder> implements SubscriptionSummaryContainerOrBuilder {
        /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
            this();
        }

        private Builder() {
            super(SubscriptionSummaryContainer.DEFAULT_INSTANCE);
        }
    }

    /* renamed from: com.google.wireless.android.finsky.dfe.proto2api.SubscriptionSummaryContainer$1  reason: invalid class name */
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
                return new SubscriptionSummaryContainer();
            case 2:
                return new Builder(null);
            case 3:
                return newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0005\u0000\u0001\u0001\t\u0005\u0000\u0000\u0005\u0001Љ\u0000\u0005Љ\u0006\u0006Љ\b\bЉ\u0004\tЉ\u0007", new Object[]{"bitField0_", "icon_", "button_", "link_", "iconMessage_", "secondaryButton_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<SubscriptionSummaryContainer> parser = PARSER;
                if (parser == null) {
                    synchronized (SubscriptionSummaryContainer.class) {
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
        SubscriptionSummaryContainer subscriptionSummaryContainer = new SubscriptionSummaryContainer();
        DEFAULT_INSTANCE = subscriptionSummaryContainer;
        GeneratedMessageLite.registerDefaultInstance(SubscriptionSummaryContainer.class, subscriptionSummaryContainer);
    }
}
