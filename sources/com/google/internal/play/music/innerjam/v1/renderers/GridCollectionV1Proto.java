package com.google.internal.play.music.innerjam.v1.renderers;

import com.google.internal.play.music.innerjam.v1.renderers.ModuleNowCardV1Proto;
import com.google.internal.play.music.innerjam.v1.renderers.SquarePlayableCardV1Proto;
import com.google.internal.play.music.innerjam.v1.renderers.TallPlayableCardV1Proto;
import com.google.internal.play.music.innerjam.v1.renderers.WidePlayableCardV1Proto;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.Internal;
import com.google.protobuf.MessageLiteOrBuilder;
import com.google.protobuf.Parser;

/* loaded from: classes2.dex */
public final class GridCollectionV1Proto {

    /* loaded from: classes2.dex */
    public interface GridCollectionOrBuilder extends MessageLiteOrBuilder {
    }

    /* loaded from: classes2.dex */
    public interface GridCollectionSupportedRenderersOrBuilder extends MessageLiteOrBuilder {
    }

    /* loaded from: classes2.dex */
    public static final class GridCollection extends GeneratedMessageLite<GridCollection, GridCollection.Builder> implements GridCollectionOrBuilder {
        private static final GridCollection DEFAULT_INSTANCE;
        private static volatile Parser<GridCollection> PARSER;
        private Internal.ProtobufList<GridCollectionSupportedRenderers> renderers_ = emptyProtobufList();

        private GridCollection() {
        }

        /* loaded from: classes2.dex */
        public static final class Builder extends GeneratedMessageLite.Builder<GridCollection, GridCollection.Builder> implements GridCollectionOrBuilder {
            /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                this();
            }

            private Builder() {
                super(GridCollection.DEFAULT_INSTANCE);
            }
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke method, Object arg0, Object arg1) {
            switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[method.ordinal()]) {
                case 1:
                    return new GridCollection();
                case 2:
                    return new Builder(null);
                case 3:
                    return newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0003\u0003\u0001\u0000\u0001\u0000\u0003\u001b", new Object[]{"renderers_", GridCollectionSupportedRenderers.class});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<GridCollection> parser = PARSER;
                    if (parser == null) {
                        synchronized (GridCollection.class) {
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
            GridCollection gridCollection = new GridCollection();
            DEFAULT_INSTANCE = gridCollection;
            GeneratedMessageLite.registerDefaultInstance(GridCollection.class, gridCollection);
        }
    }

    /* renamed from: com.google.internal.play.music.innerjam.v1.renderers.GridCollectionV1Proto$1  reason: invalid class name */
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
    public static final class GridCollectionSupportedRenderers extends GeneratedMessageLite<GridCollectionSupportedRenderers, GridCollectionSupportedRenderers.Builder> implements GridCollectionSupportedRenderersOrBuilder {
        private static final GridCollectionSupportedRenderers DEFAULT_INSTANCE;
        private static volatile Parser<GridCollectionSupportedRenderers> PARSER;
        private int contentCase_;
        private Object content_;

        private GridCollectionSupportedRenderers() {
        }

        /* loaded from: classes2.dex */
        public static final class Builder extends GeneratedMessageLite.Builder<GridCollectionSupportedRenderers, GridCollectionSupportedRenderers.Builder> implements GridCollectionSupportedRenderersOrBuilder {
            /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                this();
            }

            private Builder() {
                super(GridCollectionSupportedRenderers.DEFAULT_INSTANCE);
            }
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke method, Object arg0, Object arg1) {
            switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[method.ordinal()]) {
                case 1:
                    return new GridCollectionSupportedRenderers();
                case 2:
                    return new Builder(null);
                case 3:
                    return newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0004\u0001\u0000\u0001\u0004\u0004\u0000\u0000\u0000\u0001<\u0000\u0002<\u0000\u0003<\u0000\u0004<\u0000", new Object[]{"content_", "contentCase_", SquarePlayableCardV1Proto.SquarePlayableCardDescriptor.class, ModuleNowCardV1Proto.ModuleNowCardDescriptor.class, WidePlayableCardV1Proto.WidePlayableCardDescriptor.class, TallPlayableCardV1Proto.TallPlayableCardDescriptor.class});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<GridCollectionSupportedRenderers> parser = PARSER;
                    if (parser == null) {
                        synchronized (GridCollectionSupportedRenderers.class) {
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
            GridCollectionSupportedRenderers gridCollectionSupportedRenderers = new GridCollectionSupportedRenderers();
            DEFAULT_INSTANCE = gridCollectionSupportedRenderers;
            GeneratedMessageLite.registerDefaultInstance(GridCollectionSupportedRenderers.class, gridCollectionSupportedRenderers);
        }
    }
}
