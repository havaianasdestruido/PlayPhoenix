package com.google.internal.play.music.innerjam.v1.renderers;

import com.google.internal.play.music.innerjam.v1.renderers.ModuleNowCardV1Proto;
import com.google.internal.play.music.innerjam.v1.renderers.PlayableItemNowCardV1Proto;
import com.google.internal.play.music.innerjam.v1.renderers.RenderContextV1Proto;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.Internal;
import com.google.protobuf.MessageLiteOrBuilder;
import com.google.protobuf.Parser;
import java.util.List;

/* loaded from: classes2.dex */
public final class NowCardV1Proto {

    /* loaded from: classes2.dex */
    public interface NowCardDescriptorOrBuilder extends MessageLiteOrBuilder {
    }

    /* loaded from: classes2.dex */
    public interface NowCardListOrBuilder extends MessageLiteOrBuilder {
    }

    /* loaded from: classes2.dex */
    public static final class NowCardList extends GeneratedMessageLite<NowCardList, NowCardList.Builder> implements NowCardListOrBuilder {
        private static final NowCardList DEFAULT_INSTANCE;
        private static volatile Parser<NowCardList> PARSER;
        private Internal.ProtobufList<NowCardDescriptor> cards_ = emptyProtobufList();

        private NowCardList() {
        }

        public List<NowCardDescriptor> getCardsList() {
            return this.cards_;
        }

        /* loaded from: classes2.dex */
        public static final class Builder extends GeneratedMessageLite.Builder<NowCardList, NowCardList.Builder> implements NowCardListOrBuilder {
            /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                this();
            }

            private Builder() {
                super(NowCardList.DEFAULT_INSTANCE);
            }
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke method, Object arg0, Object arg1) {
            switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[method.ordinal()]) {
                case 1:
                    return new NowCardList();
                case 2:
                    return new Builder(null);
                case 3:
                    return newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"cards_", NowCardDescriptor.class});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<NowCardList> parser = PARSER;
                    if (parser == null) {
                        synchronized (NowCardList.class) {
                            parser = PARSER;
                            if (parser == null) {
                                parser = new GeneratedMessageLite.DefaultInstanceBasedParser<>(DEFAULT_INSTANCE);
                                PARSER = parser;
                            }
                        }
                    }
                    return parser;
                case 6:
                    return (byte) 1;
                case 7:
                    return null;
                default:
                    throw new UnsupportedOperationException();
            }
        }

        static {
            NowCardList nowCardList = new NowCardList();
            DEFAULT_INSTANCE = nowCardList;
            GeneratedMessageLite.registerDefaultInstance(NowCardList.class, nowCardList);
        }

        public static NowCardList getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }
    }

    /* renamed from: com.google.internal.play.music.innerjam.v1.renderers.NowCardV1Proto$1  reason: invalid class name */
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

    /* loaded from: classes2.dex */
    public static final class NowCardDescriptor extends GeneratedMessageLite<NowCardDescriptor, NowCardDescriptor.Builder> implements NowCardDescriptorOrBuilder {
        private static final NowCardDescriptor DEFAULT_INSTANCE;
        private static volatile Parser<NowCardDescriptor> PARSER;
        private int cardContentCase_ = 0;
        private Object cardContent_;
        private RenderContextV1Proto.RenderContext renderContext_;

        private NowCardDescriptor() {
        }

        /* loaded from: classes2.dex */
        public enum CardContentCase {
            MODULE_CARD_DESCRIPTOR(2),
            PLAYABLE_ITEM_CARD_DESCRIPTOR(3),
            CARDCONTENT_NOT_SET(0);
            
            private final int value;

            CardContentCase(int value) {
                this.value = value;
            }

            public static CardContentCase forNumber(int value) {
                if (value != 0) {
                    if (value != 2) {
                        if (value == 3) {
                            return PLAYABLE_ITEM_CARD_DESCRIPTOR;
                        }
                        return null;
                    }
                    return MODULE_CARD_DESCRIPTOR;
                }
                return CARDCONTENT_NOT_SET;
            }
        }

        public CardContentCase getCardContentCase() {
            return CardContentCase.forNumber(this.cardContentCase_);
        }

        public boolean hasRenderContext() {
            return this.renderContext_ != null;
        }

        public RenderContextV1Proto.RenderContext getRenderContext() {
            RenderContextV1Proto.RenderContext renderContext = this.renderContext_;
            return renderContext == null ? RenderContextV1Proto.RenderContext.getDefaultInstance() : renderContext;
        }

        public ModuleNowCardV1Proto.ModuleNowCardDescriptor getModuleCardDescriptor() {
            if (this.cardContentCase_ == 2) {
                return (ModuleNowCardV1Proto.ModuleNowCardDescriptor) this.cardContent_;
            }
            return ModuleNowCardV1Proto.ModuleNowCardDescriptor.getDefaultInstance();
        }

        public PlayableItemNowCardV1Proto.PlayableItemNowCardDescriptor getPlayableItemCardDescriptor() {
            if (this.cardContentCase_ == 3) {
                return (PlayableItemNowCardV1Proto.PlayableItemNowCardDescriptor) this.cardContent_;
            }
            return PlayableItemNowCardV1Proto.PlayableItemNowCardDescriptor.getDefaultInstance();
        }

        /* loaded from: classes2.dex */
        public static final class Builder extends GeneratedMessageLite.Builder<NowCardDescriptor, NowCardDescriptor.Builder> implements NowCardDescriptorOrBuilder {
            /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                this();
            }

            private Builder() {
                super(NowCardDescriptor.DEFAULT_INSTANCE);
            }
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke method, Object arg0, Object arg1) {
            switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[method.ordinal()]) {
                case 1:
                    return new NowCardDescriptor();
                case 2:
                    return new Builder(null);
                case 3:
                    return newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0003\u0001\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001\t\u0002<\u0000\u0003<\u0000", new Object[]{"cardContent_", "cardContentCase_", "renderContext_", ModuleNowCardV1Proto.ModuleNowCardDescriptor.class, PlayableItemNowCardV1Proto.PlayableItemNowCardDescriptor.class});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<NowCardDescriptor> parser = PARSER;
                    if (parser == null) {
                        synchronized (NowCardDescriptor.class) {
                            parser = PARSER;
                            if (parser == null) {
                                parser = new GeneratedMessageLite.DefaultInstanceBasedParser<>(DEFAULT_INSTANCE);
                                PARSER = parser;
                            }
                        }
                    }
                    return parser;
                case 6:
                    return (byte) 1;
                case 7:
                    return null;
                default:
                    throw new UnsupportedOperationException();
            }
        }

        static {
            NowCardDescriptor nowCardDescriptor = new NowCardDescriptor();
            DEFAULT_INSTANCE = nowCardDescriptor;
            GeneratedMessageLite.registerDefaultInstance(NowCardDescriptor.class, nowCardDescriptor);
        }
    }
}
