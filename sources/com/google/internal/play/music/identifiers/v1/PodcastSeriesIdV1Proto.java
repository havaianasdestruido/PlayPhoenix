package com.google.internal.play.music.identifiers.v1;

import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.MessageLiteOrBuilder;
import com.google.protobuf.Parser;

/* loaded from: classes2.dex */
public final class PodcastSeriesIdV1Proto {

    /* loaded from: classes2.dex */
    public interface CatalogPodcastSeriesIdOrBuilder extends MessageLiteOrBuilder {
    }

    /* loaded from: classes2.dex */
    public interface PodcastSeriesIdOrBuilder extends MessageLiteOrBuilder {
    }

    /* loaded from: classes2.dex */
    public static final class PodcastSeriesId extends GeneratedMessageLite<PodcastSeriesId, PodcastSeriesId.Builder> implements PodcastSeriesIdOrBuilder {
        private static final PodcastSeriesId DEFAULT_INSTANCE;
        private static volatile Parser<PodcastSeriesId> PARSER;
        private int typeCase_ = 0;
        private Object type_;

        private PodcastSeriesId() {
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

        public CatalogPodcastSeriesId getCatalog() {
            if (this.typeCase_ == 1) {
                return (CatalogPodcastSeriesId) this.type_;
            }
            return CatalogPodcastSeriesId.getDefaultInstance();
        }

        /* loaded from: classes2.dex */
        public static final class Builder extends GeneratedMessageLite.Builder<PodcastSeriesId, PodcastSeriesId.Builder> implements PodcastSeriesIdOrBuilder {
            /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                this();
            }

            private Builder() {
                super(PodcastSeriesId.DEFAULT_INSTANCE);
            }
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke method, Object arg0, Object arg1) {
            switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[method.ordinal()]) {
                case 1:
                    return new PodcastSeriesId();
                case 2:
                    return new Builder(null);
                case 3:
                    return newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0001\u0001\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001<\u0000", new Object[]{"type_", "typeCase_", CatalogPodcastSeriesId.class});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<PodcastSeriesId> parser = PARSER;
                    if (parser == null) {
                        synchronized (PodcastSeriesId.class) {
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
            PodcastSeriesId podcastSeriesId = new PodcastSeriesId();
            DEFAULT_INSTANCE = podcastSeriesId;
            GeneratedMessageLite.registerDefaultInstance(PodcastSeriesId.class, podcastSeriesId);
        }

        public static PodcastSeriesId getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }
    }

    /* renamed from: com.google.internal.play.music.identifiers.v1.PodcastSeriesIdV1Proto$1  reason: invalid class name */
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
    public static final class CatalogPodcastSeriesId extends GeneratedMessageLite<CatalogPodcastSeriesId, CatalogPodcastSeriesId.Builder> implements CatalogPodcastSeriesIdOrBuilder {
        private static final CatalogPodcastSeriesId DEFAULT_INSTANCE;
        private static volatile Parser<CatalogPodcastSeriesId> PARSER;
        private String metajamCompactKey_ = "";

        private CatalogPodcastSeriesId() {
        }

        public String getMetajamCompactKey() {
            return this.metajamCompactKey_;
        }

        /* loaded from: classes2.dex */
        public static final class Builder extends GeneratedMessageLite.Builder<CatalogPodcastSeriesId, CatalogPodcastSeriesId.Builder> implements CatalogPodcastSeriesIdOrBuilder {
            /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                this();
            }

            private Builder() {
                super(CatalogPodcastSeriesId.DEFAULT_INSTANCE);
            }
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke method, Object arg0, Object arg1) {
            switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[method.ordinal()]) {
                case 1:
                    return new CatalogPodcastSeriesId();
                case 2:
                    return new Builder(null);
                case 3:
                    return newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001Ȉ", new Object[]{"metajamCompactKey_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<CatalogPodcastSeriesId> parser = PARSER;
                    if (parser == null) {
                        synchronized (CatalogPodcastSeriesId.class) {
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
            CatalogPodcastSeriesId catalogPodcastSeriesId = new CatalogPodcastSeriesId();
            DEFAULT_INSTANCE = catalogPodcastSeriesId;
            GeneratedMessageLite.registerDefaultInstance(CatalogPodcastSeriesId.class, catalogPodcastSeriesId);
        }

        public static CatalogPodcastSeriesId getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }
    }
}
