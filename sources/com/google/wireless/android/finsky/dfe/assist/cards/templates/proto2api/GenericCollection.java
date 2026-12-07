package com.google.wireless.android.finsky.dfe.assist.cards.templates.proto2api;

import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.Parser;
import com.google.wireless.android.finsky.dfe.assist.actions.proto2api.Action;
import com.google.wireless.android.finsky.dfe.assist.cards.proto2api.AssistCard;
import com.google.wireless.android.finsky.dfe.assist.cards.proto2api.AssistCardButton;
import com.google.wireless.android.finsky.dfe.assist.cards.proto2api.TextGroup;

/* loaded from: classes2.dex */
public final class GenericCollection extends GeneratedMessageLite<GenericCollection, GenericCollection.Builder> implements GenericCollectionOrBuilder {
    private static final GenericCollection DEFAULT_INSTANCE;
    private static volatile Parser<GenericCollection> PARSER;
    private AssistCard assistCard_;
    private int bitField0_;
    private AssistCardButton button_;
    private byte memoizedIsInitialized = 2;
    private TextGroup messageTextGroup_;
    private Action moreIconAction_;
    private AssistCardButton secondaryButton_;

    private GenericCollection() {
    }

    /* loaded from: classes2.dex */
    public static final class Builder extends GeneratedMessageLite.Builder<GenericCollection, GenericCollection.Builder> implements GenericCollectionOrBuilder {
        /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
            this();
        }

        private Builder() {
            super(GenericCollection.DEFAULT_INSTANCE);
        }
    }

    /* renamed from: com.google.wireless.android.finsky.dfe.assist.cards.templates.proto2api.GenericCollection$1  reason: invalid class name */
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
                return new GenericCollection();
            case 2:
                return new Builder(null);
            case 3:
                return newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0005\u0000\u0001\u0001\b\u0005\u0000\u0000\u0005\u0001Љ\u0000\u0005Љ\u0003\u0006Љ\u0005\u0007Љ\u0006\bЉ\u0004", new Object[]{"bitField0_", "assistCard_", "button_", "messageTextGroup_", "moreIconAction_", "secondaryButton_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<GenericCollection> parser = PARSER;
                if (parser == null) {
                    synchronized (GenericCollection.class) {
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
        GenericCollection genericCollection = new GenericCollection();
        DEFAULT_INSTANCE = genericCollection;
        GeneratedMessageLite.registerDefaultInstance(GenericCollection.class, genericCollection);
    }
}
