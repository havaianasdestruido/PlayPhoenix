package com.google.wireless.android.finsky.dfe.proto2api;

import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.MessageLiteOrBuilder;
import com.google.protobuf.Parser;
import com.google.wireless.android.finsky.dfe.apps.proto2api.AppDetails;
import com.google.wireless.android.finsky.dfe.books.proto2api.BookDetails;
import com.google.wireless.android.finsky.dfe.books.proto2api.BookSeriesDetails;
import com.google.wireless.android.finsky.dfe.music.proto2api.SongDetails;
import com.google.wireless.android.finsky.dfe.video.proto2api.TvEpisodeDetails;
import com.google.wireless.android.finsky.dfe.video.proto2api.TvSeasonDetails;
import com.google.wireless.android.finsky.dfe.video.proto2api.VideoDetails;

/* loaded from: classes2.dex */
public final class DocDetails {

    /* loaded from: classes2.dex */
    public interface DocumentDetailsOrBuilder extends MessageLiteOrBuilder {
    }

    /* loaded from: classes2.dex */
    public interface PersonDetailsOrBuilder extends MessageLiteOrBuilder {
    }

    /* loaded from: classes2.dex */
    public interface ProductDetailsOrBuilder extends MessageLiteOrBuilder {
    }

    /* loaded from: classes2.dex */
    public interface TalentDetailsOrBuilder extends MessageLiteOrBuilder {
    }

    /* loaded from: classes2.dex */
    public interface TalentExternalLinksOrBuilder extends MessageLiteOrBuilder {
    }

    /* loaded from: classes2.dex */
    public static final class DocumentDetails extends GeneratedMessageLite<DocumentDetails, DocumentDetails.Builder> implements DocumentDetailsOrBuilder {
        private static final DocumentDetails DEFAULT_INSTANCE;
        private static volatile Parser<DocumentDetails> PARSER;
        private AppDetails appDetails_;
        private int bitField0_;
        private BookDetails bookDetails_;
        private BookSeriesDetails bookSeriesDetails_;
        private byte memoizedIsInitialized = 2;
        private SongDetails songDetails_;
        private TalentDetails talentDetails_;
        private TvEpisodeDetails tvEpisodeDetails_;
        private TvSeasonDetails tvSeasonDetails_;
        private VideoDetails videoDetails_;

        private DocumentDetails() {
        }

        /* loaded from: classes2.dex */
        public static final class Builder extends GeneratedMessageLite.Builder<DocumentDetails, DocumentDetails.Builder> implements DocumentDetailsOrBuilder {
            /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                this();
            }

            private Builder() {
                super(DocumentDetails.DEFAULT_INSTANCE);
            }
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke method, Object arg0, Object arg1) {
            switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[method.ordinal()]) {
                case 1:
                    return new DocumentDetails();
                case 2:
                    return new Builder(null);
                case 3:
                    return newMessageInfo(DEFAULT_INSTANCE, "\u0001\b\u0000\u0001\u0001\u000f\b\u0000\u0000\b\u0001Љ\u0000\u0004Љ\u0003\u0005Љ\u0004\u0006Љ\u0005\nЉ\t\u000bЉ\n\rЉ\f\u000fЉ\u000e", new Object[]{"bitField0_", "appDetails_", "songDetails_", "bookDetails_", "videoDetails_", "tvSeasonDetails_", "tvEpisodeDetails_", "talentDetails_", "bookSeriesDetails_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<DocumentDetails> parser = PARSER;
                    if (parser == null) {
                        synchronized (DocumentDetails.class) {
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
            DocumentDetails documentDetails = new DocumentDetails();
            DEFAULT_INSTANCE = documentDetails;
            GeneratedMessageLite.registerDefaultInstance(DocumentDetails.class, documentDetails);
        }
    }

    /* renamed from: com.google.wireless.android.finsky.dfe.proto2api.DocDetails$1  reason: invalid class name */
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
    public static final class ProductDetails extends GeneratedMessageLite<ProductDetails, ProductDetails.Builder> implements ProductDetailsOrBuilder {
        private static final ProductDetails DEFAULT_INSTANCE;
        private static volatile Parser<ProductDetails> PARSER;
        private byte memoizedIsInitialized = 2;

        private ProductDetails() {
        }

        /* loaded from: classes2.dex */
        public static final class Builder extends GeneratedMessageLite.Builder<ProductDetails, ProductDetails.Builder> implements ProductDetailsOrBuilder {
            /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                this();
            }

            private Builder() {
                super(ProductDetails.DEFAULT_INSTANCE);
            }
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke method, Object arg0, Object arg1) {
            switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[method.ordinal()]) {
                case 1:
                    return new ProductDetails();
                case 2:
                    return new Builder(null);
                case 3:
                    return newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0000", new Object[0]);
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<ProductDetails> parser = PARSER;
                    if (parser == null) {
                        synchronized (ProductDetails.class) {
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
                    this.memoizedIsInitialized = (byte) (arg0 != null ? 1 : 0);
                    return null;
                default:
                    throw new UnsupportedOperationException();
            }
        }

        static {
            ProductDetails productDetails = new ProductDetails();
            DEFAULT_INSTANCE = productDetails;
            GeneratedMessageLite.registerDefaultInstance(ProductDetails.class, productDetails);
        }

        public static Parser<ProductDetails> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }
    }

    /* loaded from: classes2.dex */
    public static final class PersonDetails extends GeneratedMessageLite<PersonDetails, PersonDetails.Builder> implements PersonDetailsOrBuilder {
        private static final PersonDetails DEFAULT_INSTANCE;
        private static volatile Parser<PersonDetails> PARSER;

        private PersonDetails() {
        }

        /* loaded from: classes2.dex */
        public static final class Builder extends GeneratedMessageLite.Builder<PersonDetails, PersonDetails.Builder> implements PersonDetailsOrBuilder {
            /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                this();
            }

            private Builder() {
                super(PersonDetails.DEFAULT_INSTANCE);
            }
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke method, Object arg0, Object arg1) {
            switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[method.ordinal()]) {
                case 1:
                    return new PersonDetails();
                case 2:
                    return new Builder(null);
                case 3:
                    return newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0000", new Object[0]);
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<PersonDetails> parser = PARSER;
                    if (parser == null) {
                        synchronized (PersonDetails.class) {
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
            PersonDetails personDetails = new PersonDetails();
            DEFAULT_INSTANCE = personDetails;
            GeneratedMessageLite.registerDefaultInstance(PersonDetails.class, personDetails);
        }

        public static Parser<PersonDetails> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }
    }

    /* loaded from: classes2.dex */
    public static final class TalentDetails extends GeneratedMessageLite<TalentDetails, TalentDetails.Builder> implements TalentDetailsOrBuilder {
        private static final TalentDetails DEFAULT_INSTANCE;
        private static volatile Parser<TalentDetails> PARSER;
        private int bitField0_;
        private TalentExternalLinks externalLinks_;
        private byte memoizedIsInitialized = 2;

        private TalentDetails() {
        }

        /* loaded from: classes2.dex */
        public static final class Builder extends GeneratedMessageLite.Builder<TalentDetails, TalentDetails.Builder> implements TalentDetailsOrBuilder {
            /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                this();
            }

            private Builder() {
                super(TalentDetails.DEFAULT_INSTANCE);
            }
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke method, Object arg0, Object arg1) {
            switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[method.ordinal()]) {
                case 1:
                    return new TalentDetails();
                case 2:
                    return new Builder(null);
                case 3:
                    return newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0001\u0001Љ\u0000", new Object[]{"bitField0_", "externalLinks_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<TalentDetails> parser = PARSER;
                    if (parser == null) {
                        synchronized (TalentDetails.class) {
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
            TalentDetails talentDetails = new TalentDetails();
            DEFAULT_INSTANCE = talentDetails;
            GeneratedMessageLite.registerDefaultInstance(TalentDetails.class, talentDetails);
        }
    }

    /* loaded from: classes2.dex */
    public static final class TalentExternalLinks extends GeneratedMessageLite<TalentExternalLinks, TalentExternalLinks.Builder> implements TalentExternalLinksOrBuilder {
        private static final TalentExternalLinks DEFAULT_INSTANCE;
        private static volatile Parser<TalentExternalLinks> PARSER;
        private int bitField0_;
        private Link googlePlusProfileUrl_;
        private byte memoizedIsInitialized = 2;
        private Link youtubeChannelUrl_;

        private TalentExternalLinks() {
        }

        /* loaded from: classes2.dex */
        public static final class Builder extends GeneratedMessageLite.Builder<TalentExternalLinks, TalentExternalLinks.Builder> implements TalentExternalLinksOrBuilder {
            /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                this();
            }

            private Builder() {
                super(TalentExternalLinks.DEFAULT_INSTANCE);
            }
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke method, Object arg0, Object arg1) {
            switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[method.ordinal()]) {
                case 1:
                    return new TalentExternalLinks();
                case 2:
                    return new Builder(null);
                case 3:
                    return newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0002\u0000\u0001\u0002\u0003\u0002\u0000\u0000\u0002\u0002Љ\u0000\u0003Љ\u0001", new Object[]{"bitField0_", "googlePlusProfileUrl_", "youtubeChannelUrl_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<TalentExternalLinks> parser = PARSER;
                    if (parser == null) {
                        synchronized (TalentExternalLinks.class) {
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
            TalentExternalLinks talentExternalLinks = new TalentExternalLinks();
            DEFAULT_INSTANCE = talentExternalLinks;
            GeneratedMessageLite.registerDefaultInstance(TalentExternalLinks.class, talentExternalLinks);
        }
    }
}
