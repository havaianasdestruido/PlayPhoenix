package com.google.internal.play.music.identifiers.v1;

import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.MessageLiteOrBuilder;
import com.google.protobuf.Parser;

/* loaded from: classes2.dex */
public final class PodcastEpisodeIdV1Proto {

    /* loaded from: classes2.dex */
    public interface CatalogPodcastEpisodeIdOrBuilder extends MessageLiteOrBuilder {
    }

    /* loaded from: classes2.dex */
    public interface PodcastEpisodeIdOrBuilder extends MessageLiteOrBuilder {
    }

    /* loaded from: classes2.dex */
    public static final class PodcastEpisodeId extends GeneratedMessageLite<PodcastEpisodeId, PodcastEpisodeId.Builder> implements PodcastEpisodeIdOrBuilder {
        private static final PodcastEpisodeId DEFAULT_INSTANCE;
        private static volatile Parser<PodcastEpisodeId> PARSER;
        private int typeCase_ = 0;
        private Object type_;

        private PodcastEpisodeId() {
        }

        /* loaded from: classes2.dex */
        public enum TypeCase {
            CATALOG(1),
            TYPE_NOT_SET(0);
            
            private final int value;

            TypeCase(int value) {
                this.value = value;
            }

            public static TypeCase forNumber(int value) {
                if (value != 0) {
                    if (value == 1) {
                        return CATALOG;
                    }
                    return null;
                }
                return TYPE_NOT_SET;
            }
        }

        public TypeCase getTypeCase() {
            return TypeCase.forNumber(this.typeCase_);
        }

        public CatalogPodcastEpisodeId getCatalog() {
            if (this.typeCase_ == 1) {
                return (CatalogPodcastEpisodeId) this.type_;
            }
            return CatalogPodcastEpisodeId.getDefaultInstance();
        }

        /* loaded from: classes2.dex */
        public static final class Builder extends GeneratedMessageLite.Builder<PodcastEpisodeId, PodcastEpisodeId.Builder> implements PodcastEpisodeIdOrBuilder {
            /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                this();
            }

            private Builder() {
                super(PodcastEpisodeId.DEFAULT_INSTANCE);
            }
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke method, Object arg0, Object arg1) {
            switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[method.ordinal()]) {
                case 1:
                    return new PodcastEpisodeId();
                case 2:
                    return new Builder(null);
                case 3:
                    return newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0001\u0001\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001<\u0000", new Object[]{"type_", "typeCase_", CatalogPodcastEpisodeId.class});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<PodcastEpisodeId> parser = PARSER;
                    if (parser == null) {
                        synchronized (PodcastEpisodeId.class) {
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
            PodcastEpisodeId podcastEpisodeId = new PodcastEpisodeId();
            DEFAULT_INSTANCE = podcastEpisodeId;
            GeneratedMessageLite.registerDefaultInstance(PodcastEpisodeId.class, podcastEpisodeId);
        }

        public static PodcastEpisodeId getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }
    }

    /* renamed from: com.google.internal.play.music.identifiers.v1.PodcastEpisodeIdV1Proto$1  reason: invalid class name */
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
    public static final class CatalogPodcastEpisodeId extends GeneratedMessageLite<CatalogPodcastEpisodeId, CatalogPodcastEpisodeId.Builder> implements CatalogPodcastEpisodeIdOrBuilder {
        private static final CatalogPodcastEpisodeId DEFAULT_INSTANCE;
        private static volatile Parser<CatalogPodcastEpisodeId> PARSER;
        private String metajamCompactKey_ = "";

        private CatalogPodcastEpisodeId() {
        }

        public String getMetajamCompactKey() {
            return this.metajamCompactKey_;
        }

        /* loaded from: classes2.dex */
        public static final class Builder extends GeneratedMessageLite.Builder<CatalogPodcastEpisodeId, CatalogPodcastEpisodeId.Builder> implements CatalogPodcastEpisodeIdOrBuilder {
            /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                this();
            }

            private Builder() {
                super(CatalogPodcastEpisodeId.DEFAULT_INSTANCE);
            }
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke method, Object arg0, Object arg1) {
            switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[method.ordinal()]) {
                case 1:
                    return new CatalogPodcastEpisodeId();
                case 2:
                    return new Builder(null);
                case 3:
                    return newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001Ȉ", new Object[]{"metajamCompactKey_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<CatalogPodcastEpisodeId> parser = PARSER;
                    if (parser == null) {
                        synchronized (CatalogPodcastEpisodeId.class) {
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
            CatalogPodcastEpisodeId catalogPodcastEpisodeId = new CatalogPodcastEpisodeId();
            DEFAULT_INSTANCE = catalogPodcastEpisodeId;
            GeneratedMessageLite.registerDefaultInstance(CatalogPodcastEpisodeId.class, catalogPodcastEpisodeId);
        }

        public static CatalogPodcastEpisodeId getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }
    }
}
