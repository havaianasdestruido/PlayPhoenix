package com.google.wireless.android.finsky.dfe.video.proto2api;

import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.Internal;
import com.google.protobuf.Parser;
import com.google.wireless.android.finsky.dfe.proto2api.Link;
import com.google.wireless.android.finsky.proto2api.Common;

/* loaded from: classes2.dex */
public final class WatchAction extends GeneratedMessageLite<WatchAction, WatchAction.Builder> implements WatchActionOrBuilder {
    private static final WatchAction DEFAULT_INSTANCE;
    private static volatile Parser<WatchAction> PARSER;
    private int bitField0_;
    private Common.Image icon_;
    private Link link_;
    private Common.Image logo_;
    private byte memoizedIsInitialized = 2;

    private WatchAction() {
    }

    /* loaded from: classes2.dex */
    public enum WatchRestriction implements Internal.EnumLite {
        UNKNOWN(0),
        SUBSCRIPTION_REQUIRED(1),
        FREE(2),
        TRANSACTIONAL(3);
        
        private static final Internal.EnumLiteMap<WatchRestriction> internalValueMap = new Internal.EnumLiteMap<WatchRestriction>() { // from class: com.google.wireless.android.finsky.dfe.video.proto2api.WatchAction.WatchRestriction.1
            @Override // com.google.protobuf.Internal.EnumLiteMap
            public WatchRestriction findValueByNumber(int number) {
                return WatchRestriction.forNumber(number);
            }
        };
        private final int value;

        @Override // com.google.protobuf.Internal.EnumLite
        public final int getNumber() {
            return this.value;
        }

        public static WatchRestriction forNumber(int value) {
            if (value != 0) {
                if (value != 1) {
                    if (value != 2) {
                        if (value == 3) {
                            return TRANSACTIONAL;
                        }
                        return null;
                    }
                    return FREE;
                }
                return SUBSCRIPTION_REQUIRED;
            }
            return UNKNOWN;
        }

        @Override // java.lang.Enum
        public String toString() {
            return "<" + getClass().getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + getNumber() + " name=" + name() + '>';
        }

        WatchRestriction(int value) {
            this.value = value;
        }
    }

    /* loaded from: classes2.dex */
    public static final class Builder extends GeneratedMessageLite.Builder<WatchAction, WatchAction.Builder> implements WatchActionOrBuilder {
        /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
            this();
        }

        private Builder() {
            super(WatchAction.DEFAULT_INSTANCE);
        }
    }

    /* renamed from: com.google.wireless.android.finsky.dfe.video.proto2api.WatchAction$1  reason: invalid class name */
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
                return new WatchAction();
            case 2:
                return new Builder(null);
            case 3:
                return newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0003\u0000\u0001\u0005\u0007\u0003\u0000\u0000\u0003\u0005Љ\u0004\u0006Љ\u0005\u0007Љ\u0006", new Object[]{"bitField0_", "link_", "icon_", "logo_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<WatchAction> parser = PARSER;
                if (parser == null) {
                    synchronized (WatchAction.class) {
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
        WatchAction watchAction = new WatchAction();
        DEFAULT_INSTANCE = watchAction;
        GeneratedMessageLite.registerDefaultInstance(WatchAction.class, watchAction);
    }
}
