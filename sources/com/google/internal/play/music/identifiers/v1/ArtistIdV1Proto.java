package com.google.internal.play.music.identifiers.v1;

import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.MessageLiteOrBuilder;
import com.google.protobuf.Parser;

/* loaded from: classes2.dex */
public final class ArtistIdV1Proto {

    /* loaded from: classes2.dex */
    public interface ArtistIdOrBuilder extends MessageLiteOrBuilder {
    }

    /* loaded from: classes2.dex */
    public interface CatalogArtistIdOrBuilder extends MessageLiteOrBuilder {
    }

    /* loaded from: classes2.dex */
    public static final class ArtistId extends GeneratedMessageLite<ArtistId, ArtistId.Builder> implements ArtistIdOrBuilder {
        private static final ArtistId DEFAULT_INSTANCE;
        private static volatile Parser<ArtistId> PARSER;
        private int typeCase_ = 0;
        private Object type_;

        private ArtistId() {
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

        public CatalogArtistId getCatalog() {
            if (this.typeCase_ == 1) {
                return (CatalogArtistId) this.type_;
            }
            return CatalogArtistId.getDefaultInstance();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setCatalog(CatalogArtistId value) {
            value.getClass();
            this.type_ = value;
            this.typeCase_ = 1;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        /* loaded from: classes2.dex */
        public static final class Builder extends GeneratedMessageLite.Builder<ArtistId, ArtistId.Builder> implements ArtistIdOrBuilder {
            /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                this();
            }

            private Builder() {
                super(ArtistId.DEFAULT_INSTANCE);
            }

            public Builder setCatalog(CatalogArtistId.Builder builderForValue) {
                copyOnWrite();
                ((ArtistId) this.instance).setCatalog(builderForValue.build());
                return this;
            }
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke method, Object arg0, Object arg1) {
            switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[method.ordinal()]) {
                case 1:
                    return new ArtistId();
                case 2:
                    return new Builder(null);
                case 3:
                    return newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0001\u0001\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001<\u0000", new Object[]{"type_", "typeCase_", CatalogArtistId.class});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<ArtistId> parser = PARSER;
                    if (parser == null) {
                        synchronized (ArtistId.class) {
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
            ArtistId artistId = new ArtistId();
            DEFAULT_INSTANCE = artistId;
            GeneratedMessageLite.registerDefaultInstance(ArtistId.class, artistId);
        }

        public static ArtistId getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }
    }

    /* renamed from: com.google.internal.play.music.identifiers.v1.ArtistIdV1Proto$1  reason: invalid class name */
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
    public static final class CatalogArtistId extends GeneratedMessageLite<CatalogArtistId, CatalogArtistId.Builder> implements CatalogArtistIdOrBuilder {
        private static final CatalogArtistId DEFAULT_INSTANCE;
        private static volatile Parser<CatalogArtistId> PARSER;
        private String metajamCompactKey_ = "";

        private CatalogArtistId() {
        }

        public String getMetajamCompactKey() {
            return this.metajamCompactKey_;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setMetajamCompactKey(String value) {
            value.getClass();
            this.metajamCompactKey_ = value;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        /* loaded from: classes2.dex */
        public static final class Builder extends GeneratedMessageLite.Builder<CatalogArtistId, CatalogArtistId.Builder> implements CatalogArtistIdOrBuilder {
            /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                this();
            }

            private Builder() {
                super(CatalogArtistId.DEFAULT_INSTANCE);
            }

            public Builder setMetajamCompactKey(String value) {
                copyOnWrite();
                ((CatalogArtistId) this.instance).setMetajamCompactKey(value);
                return this;
            }
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke method, Object arg0, Object arg1) {
            switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[method.ordinal()]) {
                case 1:
                    return new CatalogArtistId();
                case 2:
                    return new Builder(null);
                case 3:
                    return newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001Ȉ", new Object[]{"metajamCompactKey_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<CatalogArtistId> parser = PARSER;
                    if (parser == null) {
                        synchronized (CatalogArtistId.class) {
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
            CatalogArtistId catalogArtistId = new CatalogArtistId();
            DEFAULT_INSTANCE = catalogArtistId;
            GeneratedMessageLite.registerDefaultInstance(CatalogArtistId.class, catalogArtistId);
        }

        public static CatalogArtistId getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }
    }
}
