package com.google.wireless.android.finsky.dfe.billing;

import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.Internal;
import com.google.protobuf.Parser;
import com.google.wireless.android.finsky.dfe.billing.RefreshReason;

/* loaded from: classes2.dex */
public final class DialogRefreshBlockedAction extends GeneratedMessageLite<DialogRefreshBlockedAction, DialogRefreshBlockedAction.Builder> implements DialogRefreshBlockedActionOrBuilder {
    private static final DialogRefreshBlockedAction DEFAULT_INSTANCE;
    private static volatile Parser<DialogRefreshBlockedAction> PARSER;
    private static final Internal.ListAdapter.Converter<Integer, RefreshReason.Id> refreshReason_converter_ = new Internal.ListAdapter.Converter<Integer, RefreshReason.Id>() { // from class: com.google.wireless.android.finsky.dfe.billing.DialogRefreshBlockedAction.1
        @Override // com.google.protobuf.Internal.ListAdapter.Converter
        public RefreshReason.Id convert(Integer from) {
            RefreshReason.Id forNumber = RefreshReason.Id.forNumber(from.intValue());
            return forNumber == null ? RefreshReason.Id.UNKNOWN : forNumber;
        }
    };
    private int bitField0_;
    private DialogAction fatalError_;
    private byte memoizedIsInitialized = 2;
    private DialogAction next_;

    private DialogRefreshBlockedAction() {
    }

    static {
        DialogRefreshBlockedAction dialogRefreshBlockedAction = new DialogRefreshBlockedAction();
        DEFAULT_INSTANCE = dialogRefreshBlockedAction;
        GeneratedMessageLite.registerDefaultInstance(DialogRefreshBlockedAction.class, dialogRefreshBlockedAction);
    }

    /* loaded from: classes2.dex */
    public static final class Builder extends GeneratedMessageLite.Builder<DialogRefreshBlockedAction, DialogRefreshBlockedAction.Builder> implements DialogRefreshBlockedActionOrBuilder {
        private Builder() {
            super(DialogRefreshBlockedAction.DEFAULT_INSTANCE);
        }
    }

    /* renamed from: com.google.wireless.android.finsky.dfe.billing.DialogRefreshBlockedAction$2  reason: invalid class name */
    /* loaded from: classes2.dex */
    static /* synthetic */ class AnonymousClass2 {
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
        switch (AnonymousClass2.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[method.ordinal()]) {
            case 1:
                return new DialogRefreshBlockedAction();
            case 2:
                return new Builder();
            case 3:
                return newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0002\u0000\u0001\u0002\u0003\u0002\u0000\u0000\u0002\u0002Љ\u0000\u0003Љ\u0001", new Object[]{"bitField0_", "next_", "fatalError_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<DialogRefreshBlockedAction> parser = PARSER;
                if (parser == null) {
                    synchronized (DialogRefreshBlockedAction.class) {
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
}
