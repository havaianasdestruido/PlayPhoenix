package com.google.wireless.android.finsky.dfe.billing;

import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.Internal;
import com.google.protobuf.Parser;

/* loaded from: classes2.dex */
public final class DialogIconTextCombinationComponent extends GeneratedMessageLite<DialogIconTextCombinationComponent, DialogIconTextCombinationComponent.Builder> implements DialogIconTextCombinationComponentOrBuilder {
    private static final DialogIconTextCombinationComponent DEFAULT_INSTANCE;
    private static volatile Parser<DialogIconTextCombinationComponent> PARSER;
    private int bitField0_;
    private int endComponentCase_;
    private Object endComponent_;
    private DialogTextElement endText_;
    private DialogViewProperties middleTextViewProps_;
    private DialogImageElement startIcon_;
    private DialogTextElement startText_;
    private byte memoizedIsInitialized = 2;
    private Internal.ProtobufList<DialogLeftRightTextElement> middleText_ = emptyProtobufList();

    private DialogIconTextCombinationComponent() {
    }

    /* loaded from: classes2.dex */
    public static final class Builder extends GeneratedMessageLite.Builder<DialogIconTextCombinationComponent, DialogIconTextCombinationComponent.Builder> implements DialogIconTextCombinationComponentOrBuilder {
        /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
            this();
        }

        private Builder() {
            super(DialogIconTextCombinationComponent.DEFAULT_INSTANCE);
        }
    }

    /* renamed from: com.google.wireless.android.finsky.dfe.billing.DialogIconTextCombinationComponent$1  reason: invalid class name */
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
                return new DialogIconTextCombinationComponent();
            case 2:
                return new Builder(null);
            case 3:
                return newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0007\u0001\u0001\u0001\u0007\u0007\u0000\u0001\u0007\u0001Љ\u0000\u0002Љ\u0001\u0003м\u0000\u0004Љ\u0004\u0005Л\u0006Љ\u0005\u0007м\u0000", new Object[]{"endComponent_", "endComponentCase_", "bitField0_", "startIcon_", "startText_", DialogImageElement.class, "endText_", "middleText_", DialogLeftRightTextElement.class, "middleTextViewProps_", DialogLoadingElement.class});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<DialogIconTextCombinationComponent> parser = PARSER;
                if (parser == null) {
                    synchronized (DialogIconTextCombinationComponent.class) {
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
        DialogIconTextCombinationComponent dialogIconTextCombinationComponent = new DialogIconTextCombinationComponent();
        DEFAULT_INSTANCE = dialogIconTextCombinationComponent;
        GeneratedMessageLite.registerDefaultInstance(DialogIconTextCombinationComponent.class, dialogIconTextCombinationComponent);
    }
}
