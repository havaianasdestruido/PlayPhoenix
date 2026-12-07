package com.google.wireless.android.finsky.proto2api;

import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.Internal;
import com.google.protobuf.MessageLiteOrBuilder;
import com.google.protobuf.Parser;
import com.google.protobuf.WireFormat;
import com.google.protos.proto2.bridge.MessageSet;

/* loaded from: classes2.dex */
public final class Common {

    /* loaded from: classes2.dex */
    public interface BackendOrBuilder extends MessageLiteOrBuilder {
    }

    /* loaded from: classes2.dex */
    public interface CallToActionTypeOrBuilder extends MessageLiteOrBuilder {
    }

    /* loaded from: classes2.dex */
    public interface ContainerDetailsOrBuilder extends MessageLiteOrBuilder {
    }

    /* loaded from: classes2.dex */
    public interface DocidOrBuilder extends MessageLiteOrBuilder {
    }

    /* loaded from: classes2.dex */
    public interface DocumentTypeOrBuilder extends MessageLiteOrBuilder {
    }

    /* loaded from: classes2.dex */
    public interface FamilyShareabilityOrBuilder extends MessageLiteOrBuilder {
    }

    /* loaded from: classes2.dex */
    public interface GroupLicenseKeyOrBuilder extends MessageLiteOrBuilder {
    }

    /* loaded from: classes2.dex */
    public interface ImageOrBuilder extends MessageLiteOrBuilder {
    }

    /* loaded from: classes2.dex */
    public interface InstallOrBuilder extends MessageLiteOrBuilder {
    }

    /* loaded from: classes2.dex */
    public interface LicenseTermsOrBuilder extends MessageLiteOrBuilder {
    }

    /* loaded from: classes2.dex */
    public interface LicensedDocumentInfoOrBuilder extends MessageLiteOrBuilder {
    }

    /* loaded from: classes2.dex */
    public interface OfferOrBuilder extends GeneratedMessageLite.ExtendableMessageOrBuilder<Offer, Offer.Builder> {
    }

    /* loaded from: classes2.dex */
    public interface OfferPaymentOrBuilder extends MessageLiteOrBuilder {
    }

    /* loaded from: classes2.dex */
    public interface OfferTypeOrBuilder extends MessageLiteOrBuilder {
    }

    /* loaded from: classes2.dex */
    public interface RentalTermsOrBuilder extends MessageLiteOrBuilder {
    }

    /* loaded from: classes2.dex */
    public interface SignedDataOrBuilder extends MessageLiteOrBuilder {
    }

    /* loaded from: classes2.dex */
    public interface SubscriptionContentTermsOrBuilder extends MessageLiteOrBuilder {
    }

    /* loaded from: classes2.dex */
    public interface SubscriptionTermsOrBuilder extends GeneratedMessageLite.ExtendableMessageOrBuilder<SubscriptionTerms, SubscriptionTerms.Builder> {
    }

    /* loaded from: classes2.dex */
    public interface TalentRoleOrBuilder extends MessageLiteOrBuilder {
    }

    /* loaded from: classes2.dex */
    public interface TestPurchaseInfoOrBuilder extends MessageLiteOrBuilder {
    }

    /* loaded from: classes2.dex */
    public interface TimePeriodOrBuilder extends MessageLiteOrBuilder {
    }

    /* loaded from: classes2.dex */
    public interface VoucherOfferTermsOrBuilder extends MessageLiteOrBuilder {
    }

    /* loaded from: classes2.dex */
    public static final class DocumentType extends GeneratedMessageLite<DocumentType, DocumentType.Builder> implements DocumentTypeOrBuilder {
        private static final DocumentType DEFAULT_INSTANCE;
        private static volatile Parser<DocumentType> PARSER;

        private DocumentType() {
        }

        /* loaded from: classes2.dex */
        public enum Id implements Internal.EnumLite {
            ANDROID_APP(1),
            MUSIC_ALBUM(2),
            MUSIC_ARTIST(3),
            MUSIC_SONG(4),
            OCEAN_BOOK(5),
            YOUTUBE_MOVIE(6),
            CONTAINER(7),
            ANDROID_DEVELOPER(8),
            OCEAN_AUTHOR(9),
            OCEAN_NARRATOR(113),
            ANDROID_IN_APP_ITEM(11),
            EDITORIAL(12),
            APK(13),
            HARDWARE(14),
            HARDWARE_SHIPPING(41),
            HARDWARE_PROMOTION(47),
            SUBSCRIPTION(15),
            MAGAZINE(16),
            MAGAZINE_ISSUE(17),
            NEWS_EDITION(24),
            NEWS_ISSUE(25),
            TV_SHOW(18),
            TV_SEASON(19),
            TV_EPISODE(20),
            TV_BROADCASTER(21),
            BUNDLE(22),
            PLAY_BALANCE_TOP_UP(23),
            PLAY_STORED_VALUE(48),
            SUGGEST_CONTAINER(26),
            BADGE_CONTAINER(27),
            BADGE(10),
            PERSON(28),
            VOUCHER(29),
            TALENT(30),
            MUSIC_SITUATION(31),
            MUSIC_STATION(32),
            CHROME_APP(33),
            TOPIC(34),
            MUSIC_BROWSE_CATEGORY(35),
            MUSIC_CONCERT(36),
            MUSIC_VENUE(37),
            MUSIC_PODCAST_SERIES(38),
            MUSIC_PODCAST_EPISODE(39),
            MUSIC_ACCESS(40),
            ANDROID_APK(42),
            MUSIC_AUDIO_AD(43),
            OCEAN_BOOK_SERIES(44),
            CLUSTER(45),
            STREAM(46),
            ANDROID_DYNAMIC_MODULE(49),
            ENTERTAINMENT_STORY(50),
            APPS_TOPIC(51),
            VETTED_APP_FEATURE(52),
            LINK(53),
            BOOKS_EXPLORE_NEWSSTAND_POST(54),
            BOOKS_EXPLORE_YOUTUBE_VIDEO(55),
            BOOKS_EXPLORE_ANNOUNCEMENT(56),
            BOOKS_EDITORIAL_ARTICLE(57),
            MUSIC_USER_PLAYLIST(58),
            APPS_RECS_TOPIC_METADATA(59),
            MUSIC_NOW_MODULE_HEADING(60),
            VIDEO_DISTRIBUTOR(61),
            MUSIC_ADAPTIVE_HOME_CARD_IMAGE(62),
            MOVIES_PERSISTED_CLUSTER(63),
            BOOKS_PERSISTED_CLUSTER(68),
            MAGAZINES_PERSISTED_CLUSTER(73),
            ANDROID_APPS_PERSISTED_CLUSTER(74),
            ENTITY_PERSISTED_CLUSTER(75),
            MULTI_VERTICAL_PERSISTED_CLUSTER(76),
            MUSIC_PERSISTED_CLUSTER(77),
            OCEAN_AUDIOBOOK(64),
            MOVIE_PERSON(65),
            DYNAMIC_ANDROID_IN_APP_ITEM(66),
            DYNAMIC_SUBSCRIPTION(67),
            DYNAMIC_CLOUDCAST_ITEM(110),
            BOOKS_PRICE_DROP_CLUSTER(69),
            BANNER(70),
            BANNER_CONTAINER(71),
            MID_MAPPING(72),
            PUBLICATION_ACCESS(78),
            DAYDREAM_CLUSTER(79),
            ANDROID_APP_PATCHES(80),
            ANDROID_APP_LIVE_OP(81),
            MERCH_BASE_LIST(82),
            GOT_IT_CARD(83),
            LOYALTY_PLAY_CREDIT(84),
            LOYALTY_VOUCHER(85),
            LOYALTY_PERK(86),
            PROMOTION_NOTIFICATION_REMINDER(87),
            HR_BANNER(88),
            TOPIC_PAGE(89),
            CHARACTER_PAGE(90),
            EDITORIAL_PAGE_CONTAINER(91),
            VR_DISCOVERY_WINDOW(92),
            LOYALTY_POINTS(93),
            PLAY_BUNDLE(94),
            USER_VOTING_PAGE(95),
            USER_VOTING_VOTE_CLUSTER(96),
            USER_VOTING_WINNER_CLUSTER(97),
            USER_VOTING_DISCLAIMER_CLUSTER(98),
            DONATION(99),
            EDITOR_CHOICE(100),
            DEALS_AND_PROMOS(101),
            VR_VIDEO(102),
            VR_APP(103),
            LOYALTY_ASSET(104),
            ANDROID_APK_EXPERIMENT(105),
            DEVELOPER_ACCOUNT_ID(106),
            ATV_BANNER(107),
            ASSET_MODULE(108),
            YOUTUBE_VIDEO(109),
            HERO_CARD(111),
            APP_CONTENT_CLUSTER(112),
            ATV_BANNER_WRAPPER(114),
            LOYALTY_LIVE_OP(115),
            YT_REWARD_CAMPAIGN(116),
            INTERSTITIAL(117),
            LOYALTY_DONATION(118);
            
            private static final Internal.EnumLiteMap<Id> internalValueMap = new Internal.EnumLiteMap<Id>() { // from class: com.google.wireless.android.finsky.proto2api.Common.DocumentType.Id.1
                @Override // com.google.protobuf.Internal.EnumLiteMap
                public Id findValueByNumber(int number) {
                    return Id.forNumber(number);
                }
            };
            private final int value;

            @Override // com.google.protobuf.Internal.EnumLite
            public final int getNumber() {
                return this.value;
            }

            public static Id forNumber(int value) {
                switch (value) {
                    case 1:
                        return ANDROID_APP;
                    case 2:
                        return MUSIC_ALBUM;
                    case 3:
                        return MUSIC_ARTIST;
                    case 4:
                        return MUSIC_SONG;
                    case 5:
                        return OCEAN_BOOK;
                    case 6:
                        return YOUTUBE_MOVIE;
                    case 7:
                        return CONTAINER;
                    case 8:
                        return ANDROID_DEVELOPER;
                    case 9:
                        return OCEAN_AUTHOR;
                    case 10:
                        return BADGE;
                    case 11:
                        return ANDROID_IN_APP_ITEM;
                    case 12:
                        return EDITORIAL;
                    case 13:
                        return APK;
                    case 14:
                        return HARDWARE;
                    case 15:
                        return SUBSCRIPTION;
                    case 16:
                        return MAGAZINE;
                    case 17:
                        return MAGAZINE_ISSUE;
                    case 18:
                        return TV_SHOW;
                    case 19:
                        return TV_SEASON;
                    case 20:
                        return TV_EPISODE;
                    case 21:
                        return TV_BROADCASTER;
                    case 22:
                        return BUNDLE;
                    case 23:
                        return PLAY_BALANCE_TOP_UP;
                    case 24:
                        return NEWS_EDITION;
                    case 25:
                        return NEWS_ISSUE;
                    case 26:
                        return SUGGEST_CONTAINER;
                    case 27:
                        return BADGE_CONTAINER;
                    case 28:
                        return PERSON;
                    case 29:
                        return VOUCHER;
                    case 30:
                        return TALENT;
                    case 31:
                        return MUSIC_SITUATION;
                    case 32:
                        return MUSIC_STATION;
                    case 33:
                        return CHROME_APP;
                    case 34:
                        return TOPIC;
                    case 35:
                        return MUSIC_BROWSE_CATEGORY;
                    case 36:
                        return MUSIC_CONCERT;
                    case 37:
                        return MUSIC_VENUE;
                    case 38:
                        return MUSIC_PODCAST_SERIES;
                    case 39:
                        return MUSIC_PODCAST_EPISODE;
                    case 40:
                        return MUSIC_ACCESS;
                    case 41:
                        return HARDWARE_SHIPPING;
                    case 42:
                        return ANDROID_APK;
                    case 43:
                        return MUSIC_AUDIO_AD;
                    case 44:
                        return OCEAN_BOOK_SERIES;
                    case 45:
                        return CLUSTER;
                    case 46:
                        return STREAM;
                    case 47:
                        return HARDWARE_PROMOTION;
                    case 48:
                        return PLAY_STORED_VALUE;
                    case 49:
                        return ANDROID_DYNAMIC_MODULE;
                    case 50:
                        return ENTERTAINMENT_STORY;
                    case 51:
                        return APPS_TOPIC;
                    case 52:
                        return VETTED_APP_FEATURE;
                    case 53:
                        return LINK;
                    case 54:
                        return BOOKS_EXPLORE_NEWSSTAND_POST;
                    case 55:
                        return BOOKS_EXPLORE_YOUTUBE_VIDEO;
                    case 56:
                        return BOOKS_EXPLORE_ANNOUNCEMENT;
                    case 57:
                        return BOOKS_EDITORIAL_ARTICLE;
                    case 58:
                        return MUSIC_USER_PLAYLIST;
                    case 59:
                        return APPS_RECS_TOPIC_METADATA;
                    case 60:
                        return MUSIC_NOW_MODULE_HEADING;
                    case 61:
                        return VIDEO_DISTRIBUTOR;
                    case 62:
                        return MUSIC_ADAPTIVE_HOME_CARD_IMAGE;
                    case 63:
                        return MOVIES_PERSISTED_CLUSTER;
                    case 64:
                        return OCEAN_AUDIOBOOK;
                    case 65:
                        return MOVIE_PERSON;
                    case 66:
                        return DYNAMIC_ANDROID_IN_APP_ITEM;
                    case 67:
                        return DYNAMIC_SUBSCRIPTION;
                    case 68:
                        return BOOKS_PERSISTED_CLUSTER;
                    case 69:
                        return BOOKS_PRICE_DROP_CLUSTER;
                    case 70:
                        return BANNER;
                    case 71:
                        return BANNER_CONTAINER;
                    case 72:
                        return MID_MAPPING;
                    case 73:
                        return MAGAZINES_PERSISTED_CLUSTER;
                    case 74:
                        return ANDROID_APPS_PERSISTED_CLUSTER;
                    case 75:
                        return ENTITY_PERSISTED_CLUSTER;
                    case 76:
                        return MULTI_VERTICAL_PERSISTED_CLUSTER;
                    case 77:
                        return MUSIC_PERSISTED_CLUSTER;
                    case 78:
                        return PUBLICATION_ACCESS;
                    case 79:
                        return DAYDREAM_CLUSTER;
                    case 80:
                        return ANDROID_APP_PATCHES;
                    case 81:
                        return ANDROID_APP_LIVE_OP;
                    case 82:
                        return MERCH_BASE_LIST;
                    case 83:
                        return GOT_IT_CARD;
                    case 84:
                        return LOYALTY_PLAY_CREDIT;
                    case 85:
                        return LOYALTY_VOUCHER;
                    case 86:
                        return LOYALTY_PERK;
                    case 87:
                        return PROMOTION_NOTIFICATION_REMINDER;
                    case 88:
                        return HR_BANNER;
                    case 89:
                        return TOPIC_PAGE;
                    case 90:
                        return CHARACTER_PAGE;
                    case 91:
                        return EDITORIAL_PAGE_CONTAINER;
                    case 92:
                        return VR_DISCOVERY_WINDOW;
                    case 93:
                        return LOYALTY_POINTS;
                    case 94:
                        return PLAY_BUNDLE;
                    case 95:
                        return USER_VOTING_PAGE;
                    case 96:
                        return USER_VOTING_VOTE_CLUSTER;
                    case 97:
                        return USER_VOTING_WINNER_CLUSTER;
                    case 98:
                        return USER_VOTING_DISCLAIMER_CLUSTER;
                    case 99:
                        return DONATION;
                    case 100:
                        return EDITOR_CHOICE;
                    case 101:
                        return DEALS_AND_PROMOS;
                    case 102:
                        return VR_VIDEO;
                    case 103:
                        return VR_APP;
                    case 104:
                        return LOYALTY_ASSET;
                    case 105:
                        return ANDROID_APK_EXPERIMENT;
                    case 106:
                        return DEVELOPER_ACCOUNT_ID;
                    case 107:
                        return ATV_BANNER;
                    case 108:
                        return ASSET_MODULE;
                    case 109:
                        return YOUTUBE_VIDEO;
                    case 110:
                        return DYNAMIC_CLOUDCAST_ITEM;
                    case 111:
                        return HERO_CARD;
                    case 112:
                        return APP_CONTENT_CLUSTER;
                    case 113:
                        return OCEAN_NARRATOR;
                    case 114:
                        return ATV_BANNER_WRAPPER;
                    case 115:
                        return LOYALTY_LIVE_OP;
                    case 116:
                        return YT_REWARD_CAMPAIGN;
                    case 117:
                        return INTERSTITIAL;
                    case 118:
                        return LOYALTY_DONATION;
                    default:
                        return null;
                }
            }

            public static Internal.EnumVerifier internalGetVerifier() {
                return IdVerifier.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            /* loaded from: classes2.dex */
            public static final class IdVerifier implements Internal.EnumVerifier {
                static final Internal.EnumVerifier INSTANCE = new IdVerifier();

                private IdVerifier() {
                }

                @Override // com.google.protobuf.Internal.EnumVerifier
                public boolean isInRange(int number) {
                    return Id.forNumber(number) != null;
                }
            }

            @Override // java.lang.Enum
            public String toString() {
                return "<" + getClass().getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + getNumber() + " name=" + name() + '>';
            }

            Id(int value) {
                this.value = value;
            }
        }

        /* loaded from: classes2.dex */
        public static final class Builder extends GeneratedMessageLite.Builder<DocumentType, DocumentType.Builder> implements DocumentTypeOrBuilder {
            /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                this();
            }

            private Builder() {
                super(DocumentType.DEFAULT_INSTANCE);
            }
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke method, Object arg0, Object arg1) {
            switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[method.ordinal()]) {
                case 1:
                    return new DocumentType();
                case 2:
                    return new Builder(null);
                case 3:
                    return newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0000", null);
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<DocumentType> parser = PARSER;
                    if (parser == null) {
                        synchronized (DocumentType.class) {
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
            DocumentType documentType = new DocumentType();
            DEFAULT_INSTANCE = documentType;
            GeneratedMessageLite.registerDefaultInstance(DocumentType.class, documentType);
        }
    }

    /* renamed from: com.google.wireless.android.finsky.proto2api.Common$1  reason: invalid class name */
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
    public static final class Backend extends GeneratedMessageLite<Backend, Backend.Builder> implements BackendOrBuilder {
        private static final Backend DEFAULT_INSTANCE;
        private static volatile Parser<Backend> PARSER;

        private Backend() {
        }

        /* loaded from: classes2.dex */
        public enum Id implements Internal.EnumLite {
            MULTI_CONTAINER(0),
            OCEAN(1),
            MUSIC(2),
            ANDROID_APPS(3),
            YOUTUBE(4),
            HARDWARE(5),
            MAGAZINES(6),
            PEOPLE(9),
            COMMERCE(10),
            TV(7),
            ENTITY(11),
            CHROME(12),
            ENTERTAINMENT(13),
            EXTERNAL_ENTITLEMENT_SYNC(14),
            LOYALTY(15),
            PLAY_PASS(16),
            DONATIONS(17),
            CLOUDCAST(18);
            
            private static final Internal.EnumLiteMap<Id> internalValueMap = new Internal.EnumLiteMap<Id>() { // from class: com.google.wireless.android.finsky.proto2api.Common.Backend.Id.1
                @Override // com.google.protobuf.Internal.EnumLiteMap
                public Id findValueByNumber(int number) {
                    return Id.forNumber(number);
                }
            };
            private final int value;

            @Override // com.google.protobuf.Internal.EnumLite
            public final int getNumber() {
                return this.value;
            }

            public static Id forNumber(int value) {
                switch (value) {
                    case 0:
                        return MULTI_CONTAINER;
                    case 1:
                        return OCEAN;
                    case 2:
                        return MUSIC;
                    case 3:
                        return ANDROID_APPS;
                    case 4:
                        return YOUTUBE;
                    case 5:
                        return HARDWARE;
                    case 6:
                        return MAGAZINES;
                    case 7:
                        return TV;
                    case 8:
                    default:
                        return null;
                    case 9:
                        return PEOPLE;
                    case 10:
                        return COMMERCE;
                    case 11:
                        return ENTITY;
                    case 12:
                        return CHROME;
                    case 13:
                        return ENTERTAINMENT;
                    case 14:
                        return EXTERNAL_ENTITLEMENT_SYNC;
                    case 15:
                        return LOYALTY;
                    case 16:
                        return PLAY_PASS;
                    case 17:
                        return DONATIONS;
                    case 18:
                        return CLOUDCAST;
                }
            }

            public static Internal.EnumVerifier internalGetVerifier() {
                return IdVerifier.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            /* loaded from: classes2.dex */
            public static final class IdVerifier implements Internal.EnumVerifier {
                static final Internal.EnumVerifier INSTANCE = new IdVerifier();

                private IdVerifier() {
                }

                @Override // com.google.protobuf.Internal.EnumVerifier
                public boolean isInRange(int number) {
                    return Id.forNumber(number) != null;
                }
            }

            @Override // java.lang.Enum
            public String toString() {
                return "<" + getClass().getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + getNumber() + " name=" + name() + '>';
            }

            Id(int value) {
                this.value = value;
            }
        }

        /* loaded from: classes2.dex */
        public static final class Builder extends GeneratedMessageLite.Builder<Backend, Backend.Builder> implements BackendOrBuilder {
            /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                this();
            }

            private Builder() {
                super(Backend.DEFAULT_INSTANCE);
            }
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke method, Object arg0, Object arg1) {
            switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[method.ordinal()]) {
                case 1:
                    return new Backend();
                case 2:
                    return new Builder(null);
                case 3:
                    return newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0000", null);
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<Backend> parser = PARSER;
                    if (parser == null) {
                        synchronized (Backend.class) {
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
            Backend backend = new Backend();
            DEFAULT_INSTANCE = backend;
            GeneratedMessageLite.registerDefaultInstance(Backend.class, backend);
        }
    }

    /* loaded from: classes2.dex */
    public static final class Docid extends GeneratedMessageLite<Docid, Docid.Builder> implements DocidOrBuilder {
        private static final Docid DEFAULT_INSTANCE;
        private static volatile Parser<Docid> PARSER;
        private int backend_;
        private int bitField0_;
        private byte memoizedIsInitialized = 2;
        private String backendDocid_ = "";
        private int type_ = 1;

        private Docid() {
        }

        /* loaded from: classes2.dex */
        public static final class Builder extends GeneratedMessageLite.Builder<Docid, Docid.Builder> implements DocidOrBuilder {
            /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                this();
            }

            private Builder() {
                super(Docid.DEFAULT_INSTANCE);
            }
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke method, Object arg0, Object arg1) {
            switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[method.ordinal()]) {
                case 1:
                    return new Docid();
                case 2:
                    return new Builder(null);
                case 3:
                    return newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0003\u0001Ԉ\u0000\u0002Ԍ\u0001\u0003Ԍ\u0002", new Object[]{"bitField0_", "backendDocid_", "type_", DocumentType.Id.internalGetVerifier(), "backend_", Backend.Id.internalGetVerifier()});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<Docid> parser = PARSER;
                    if (parser == null) {
                        synchronized (Docid.class) {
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
            Docid docid = new Docid();
            DEFAULT_INSTANCE = docid;
            GeneratedMessageLite.registerDefaultInstance(Docid.class, docid);
        }

        public static Parser<Docid> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }
    }

    /* loaded from: classes2.dex */
    public static final class OfferPayment extends GeneratedMessageLite<OfferPayment, OfferPayment.Builder> implements OfferPaymentOrBuilder {
        private static final OfferPayment DEFAULT_INSTANCE;
        private static volatile Parser<OfferPayment> PARSER;

        private OfferPayment() {
        }

        /* loaded from: classes2.dex */
        public static final class Builder extends GeneratedMessageLite.Builder<OfferPayment, OfferPayment.Builder> implements OfferPaymentOrBuilder {
            /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                this();
            }

            private Builder() {
                super(OfferPayment.DEFAULT_INSTANCE);
            }
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke method, Object arg0, Object arg1) {
            switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[method.ordinal()]) {
                case 1:
                    return new OfferPayment();
                case 2:
                    return new Builder(null);
                case 3:
                    return newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0000", new Object[0]);
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<OfferPayment> parser = PARSER;
                    if (parser == null) {
                        synchronized (OfferPayment.class) {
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
            OfferPayment offerPayment = new OfferPayment();
            DEFAULT_INSTANCE = offerPayment;
            GeneratedMessageLite.registerDefaultInstance(OfferPayment.class, offerPayment);
        }

        public static Parser<OfferPayment> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }
    }

    /* loaded from: classes2.dex */
    public static final class Offer extends GeneratedMessageLite.ExtendableMessage<Offer, Offer.Builder> implements OfferOrBuilder {
        private static final Offer DEFAULT_INSTANCE;
        private static volatile Parser<Offer> PARSER;
        private int bitField0_;
        private LicenseTerms licenseTerms_;
        private long micros_;
        private SubscriptionContentTerms subscriptionContentTerms_;
        private SubscriptionTerms subscriptionTerms_;
        private VoucherOfferTerms voucherTerms_;
        private byte memoizedIsInitialized = 2;
        private String currencyCode_ = "";

        private Offer() {
        }

        /* loaded from: classes2.dex */
        public static final class Builder extends GeneratedMessageLite.ExtendableBuilder<Offer, Offer.Builder> implements OfferOrBuilder {
            /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                this();
            }

            private Builder() {
                super(Offer.DEFAULT_INSTANCE);
            }
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke method, Object arg0, Object arg1) {
            switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[method.ordinal()]) {
                case 1:
                    return new Offer();
                case 2:
                    return new Builder(null);
                case 3:
                    return newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0006\u0000\u0001\u0001\u0017\u0006\u0000\u0000\u0006\u0001Ԃ\u0001\u0002Ԉ\u0002\fЉ\u000f\u0012Љ\u0010\u0015Љ\r\u0017Љ\u0011", new Object[]{"bitField0_", "micros_", "currencyCode_", "subscriptionTerms_", "subscriptionContentTerms_", "licenseTerms_", "voucherTerms_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<Offer> parser = PARSER;
                    if (parser == null) {
                        synchronized (Offer.class) {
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
            Offer offer = new Offer();
            DEFAULT_INSTANCE = offer;
            GeneratedMessageLite.registerDefaultInstance(Offer.class, offer);
        }
    }

    /* loaded from: classes2.dex */
    public static final class Image extends GeneratedMessageLite<Image, Image.Builder> implements ImageOrBuilder {
        private static final Image DEFAULT_INSTANCE;
        private static volatile Parser<Image> PARSER;
        private int bitField0_;
        private Dimension dimension_;
        private int imageType_;
        private boolean supportsFifeUrlOptions_;
        private byte memoizedIsInitialized = 2;
        private String imageUrl_ = "";

        /* loaded from: classes2.dex */
        public interface DimensionOrBuilder extends MessageLiteOrBuilder {
        }

        private Image() {
        }

        /* loaded from: classes2.dex */
        public enum ImageType implements Internal.EnumLite {
            THUMBNAIL(0),
            PREVIEW(1),
            PROMOTIONAL(2),
            PROMOTIONAL_WIDE(14),
            PROMOTIONAL_CUTOUT(19),
            PROMOTIONAL_FULLBLEED(20),
            PROMOTIONAL_BACKGROUND(26),
            TV_BANNER(16),
            DAYDREAM_STEREO_IMAGE(17),
            VIDEO(3),
            VIDEO_THUMBNAIL(13),
            HIRES_PREVIEW(4),
            BADGE_LIST_ANNOTATION(5),
            BADGE_LIST(6),
            PAGE_HEADER_ICON(7),
            PAGE_HEADER_BANNER(8),
            DEVICE_PAGE_HEADER_BANNER(9),
            PROFILE_COVER_ART(15),
            COLLECTION_TITLE(18),
            LOGO(21),
            GENERIC(22);
            
            private static final Internal.EnumLiteMap<ImageType> internalValueMap = new Internal.EnumLiteMap<ImageType>() { // from class: com.google.wireless.android.finsky.proto2api.Common.Image.ImageType.1
                @Override // com.google.protobuf.Internal.EnumLiteMap
                public ImageType findValueByNumber(int number) {
                    return ImageType.forNumber(number);
                }
            };
            private final int value;

            @Override // com.google.protobuf.Internal.EnumLite
            public final int getNumber() {
                return this.value;
            }

            public static ImageType forNumber(int value) {
                if (value != 26) {
                    switch (value) {
                        case 0:
                            return THUMBNAIL;
                        case 1:
                            return PREVIEW;
                        case 2:
                            return PROMOTIONAL;
                        case 3:
                            return VIDEO;
                        case 4:
                            return HIRES_PREVIEW;
                        case 5:
                            return BADGE_LIST_ANNOTATION;
                        case 6:
                            return BADGE_LIST;
                        case 7:
                            return PAGE_HEADER_ICON;
                        case 8:
                            return PAGE_HEADER_BANNER;
                        case 9:
                            return DEVICE_PAGE_HEADER_BANNER;
                        default:
                            switch (value) {
                                case 13:
                                    return VIDEO_THUMBNAIL;
                                case 14:
                                    return PROMOTIONAL_WIDE;
                                case 15:
                                    return PROFILE_COVER_ART;
                                case 16:
                                    return TV_BANNER;
                                case 17:
                                    return DAYDREAM_STEREO_IMAGE;
                                case 18:
                                    return COLLECTION_TITLE;
                                case 19:
                                    return PROMOTIONAL_CUTOUT;
                                case 20:
                                    return PROMOTIONAL_FULLBLEED;
                                case 21:
                                    return LOGO;
                                case 22:
                                    return GENERIC;
                                default:
                                    return null;
                            }
                    }
                }
                return PROMOTIONAL_BACKGROUND;
            }

            public static Internal.EnumVerifier internalGetVerifier() {
                return ImageTypeVerifier.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            /* loaded from: classes2.dex */
            public static final class ImageTypeVerifier implements Internal.EnumVerifier {
                static final Internal.EnumVerifier INSTANCE = new ImageTypeVerifier();

                private ImageTypeVerifier() {
                }

                @Override // com.google.protobuf.Internal.EnumVerifier
                public boolean isInRange(int number) {
                    return ImageType.forNumber(number) != null;
                }
            }

            @Override // java.lang.Enum
            public String toString() {
                return "<" + getClass().getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + getNumber() + " name=" + name() + '>';
            }

            ImageType(int value) {
                this.value = value;
            }
        }

        /* loaded from: classes2.dex */
        public static final class Dimension extends GeneratedMessageLite<Dimension, Dimension.Builder> implements DimensionOrBuilder {
            private static final Dimension DEFAULT_INSTANCE;
            private static volatile Parser<Dimension> PARSER;
            private int bitField0_;
            private int height_;
            private byte memoizedIsInitialized = 2;
            private int width_;

            private Dimension() {
            }

            /* loaded from: classes2.dex */
            public static final class Builder extends GeneratedMessageLite.Builder<Dimension, Dimension.Builder> implements DimensionOrBuilder {
                /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                    this();
                }

                private Builder() {
                    super(Dimension.DEFAULT_INSTANCE);
                }
            }

            @Override // com.google.protobuf.GeneratedMessageLite
            protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke method, Object arg0, Object arg1) {
                switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[method.ordinal()]) {
                    case 1:
                        return new Dimension();
                    case 2:
                        return new Builder(null);
                    case 3:
                        return newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0002\u0000\u0001\u0003\u0004\u0002\u0000\u0000\u0002\u0003Ԅ\u0000\u0004Ԅ\u0001", new Object[]{"bitField0_", "width_", "height_"});
                    case 4:
                        return DEFAULT_INSTANCE;
                    case 5:
                        Parser<Dimension> parser = PARSER;
                        if (parser == null) {
                            synchronized (Dimension.class) {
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
                Dimension dimension = new Dimension();
                DEFAULT_INSTANCE = dimension;
                GeneratedMessageLite.registerDefaultInstance(Dimension.class, dimension);
            }
        }

        public ImageType getImageType() {
            ImageType forNumber = ImageType.forNumber(this.imageType_);
            return forNumber == null ? ImageType.THUMBNAIL : forNumber;
        }

        public String getImageUrl() {
            return this.imageUrl_;
        }

        public boolean getSupportsFifeUrlOptions() {
            return this.supportsFifeUrlOptions_;
        }

        /* loaded from: classes2.dex */
        public static final class Builder extends GeneratedMessageLite.Builder<Image, Image.Builder> implements ImageOrBuilder {
            /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                this();
            }

            private Builder() {
                super(Image.DEFAULT_INSTANCE);
            }
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke method, Object arg0, Object arg1) {
            switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[method.ordinal()]) {
                case 1:
                    return new Image();
                case 2:
                    return new Builder(null);
                case 3:
                    return newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0004\u0000\u0001\u0001\t\u0004\u0000\u0000\u0002\u0001\f\u0000\u0002Б\u0002\u0005Ԉ\u0003\t\u0007\u0007", new Object[]{"bitField0_", "imageType_", ImageType.internalGetVerifier(), "dimension_", "imageUrl_", "supportsFifeUrlOptions_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<Image> parser = PARSER;
                    if (parser == null) {
                        synchronized (Image.class) {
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
            Image image = new Image();
            DEFAULT_INSTANCE = image;
            GeneratedMessageLite.registerDefaultInstance(Image.class, image);
        }

        public static Parser<Image> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }
    }

    /* loaded from: classes2.dex */
    public static final class OfferType extends GeneratedMessageLite<OfferType, OfferType.Builder> implements OfferTypeOrBuilder {
        private static final OfferType DEFAULT_INSTANCE;
        private static volatile Parser<OfferType> PARSER;

        private OfferType() {
        }

        /* loaded from: classes2.dex */
        public enum Id implements Internal.EnumLite {
            PURCHASE(1),
            UNKNOWN(0),
            SAMPLE(2),
            RENTAL(3),
            RENTAL_HIGH_DEF(4),
            PREORDER(6),
            PURCHASE_HIGH_DEF(7),
            BUNDLED(8),
            GROUP_LICENSE(9),
            LICENSE(10),
            SUBSCRIPTION_CONTENT(11),
            SUBSCRIPTION(13),
            REWARD(14),
            NONE(12),
            FREE_WITH_ADS(15),
            GAME_VIDEO_CAMPAIGN_REWARD(16);
            
            private static final Internal.EnumLiteMap<Id> internalValueMap = new Internal.EnumLiteMap<Id>() { // from class: com.google.wireless.android.finsky.proto2api.Common.OfferType.Id.1
                @Override // com.google.protobuf.Internal.EnumLiteMap
                public Id findValueByNumber(int number) {
                    return Id.forNumber(number);
                }
            };
            private final int value;

            @Override // com.google.protobuf.Internal.EnumLite
            public final int getNumber() {
                return this.value;
            }

            public static Id forNumber(int value) {
                switch (value) {
                    case 0:
                        return UNKNOWN;
                    case 1:
                        return PURCHASE;
                    case 2:
                        return SAMPLE;
                    case 3:
                        return RENTAL;
                    case 4:
                        return RENTAL_HIGH_DEF;
                    case 5:
                    default:
                        return null;
                    case 6:
                        return PREORDER;
                    case 7:
                        return PURCHASE_HIGH_DEF;
                    case 8:
                        return BUNDLED;
                    case 9:
                        return GROUP_LICENSE;
                    case 10:
                        return LICENSE;
                    case 11:
                        return SUBSCRIPTION_CONTENT;
                    case 12:
                        return NONE;
                    case 13:
                        return SUBSCRIPTION;
                    case 14:
                        return REWARD;
                    case 15:
                        return FREE_WITH_ADS;
                    case 16:
                        return GAME_VIDEO_CAMPAIGN_REWARD;
                }
            }

            @Override // java.lang.Enum
            public String toString() {
                return "<" + getClass().getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + getNumber() + " name=" + name() + '>';
            }

            Id(int value) {
                this.value = value;
            }
        }

        /* loaded from: classes2.dex */
        public static final class Builder extends GeneratedMessageLite.Builder<OfferType, OfferType.Builder> implements OfferTypeOrBuilder {
            /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                this();
            }

            private Builder() {
                super(OfferType.DEFAULT_INSTANCE);
            }
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke method, Object arg0, Object arg1) {
            switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[method.ordinal()]) {
                case 1:
                    return new OfferType();
                case 2:
                    return new Builder(null);
                case 3:
                    return newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0000", null);
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<OfferType> parser = PARSER;
                    if (parser == null) {
                        synchronized (OfferType.class) {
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
            OfferType offerType = new OfferType();
            DEFAULT_INSTANCE = offerType;
            GeneratedMessageLite.registerDefaultInstance(OfferType.class, offerType);
        }
    }

    /* loaded from: classes2.dex */
    public static final class RentalTerms extends GeneratedMessageLite<RentalTerms, RentalTerms.Builder> implements RentalTermsOrBuilder {
        private static final RentalTerms DEFAULT_INSTANCE;
        private static volatile Parser<RentalTerms> PARSER;

        private RentalTerms() {
        }

        /* loaded from: classes2.dex */
        public static final class Builder extends GeneratedMessageLite.Builder<RentalTerms, RentalTerms.Builder> implements RentalTermsOrBuilder {
            /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                this();
            }

            private Builder() {
                super(RentalTerms.DEFAULT_INSTANCE);
            }
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke method, Object arg0, Object arg1) {
            switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[method.ordinal()]) {
                case 1:
                    return new RentalTerms();
                case 2:
                    return new Builder(null);
                case 3:
                    return newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0000", new Object[0]);
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<RentalTerms> parser = PARSER;
                    if (parser == null) {
                        synchronized (RentalTerms.class) {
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
            RentalTerms rentalTerms = new RentalTerms();
            DEFAULT_INSTANCE = rentalTerms;
            GeneratedMessageLite.registerDefaultInstance(RentalTerms.class, rentalTerms);
        }

        public static Parser<RentalTerms> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }
    }

    /* loaded from: classes2.dex */
    public static final class TimePeriod extends GeneratedMessageLite<TimePeriod, TimePeriod.Builder> implements TimePeriodOrBuilder {
        private static final TimePeriod DEFAULT_INSTANCE;
        private static volatile Parser<TimePeriod> PARSER;
        public static final GeneratedMessageLite.GeneratedExtension<MessageSet, TimePeriod> messageSetExtension;

        private TimePeriod() {
        }

        /* loaded from: classes2.dex */
        public static final class Builder extends GeneratedMessageLite.Builder<TimePeriod, TimePeriod.Builder> implements TimePeriodOrBuilder {
            /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                this();
            }

            private Builder() {
                super(TimePeriod.DEFAULT_INSTANCE);
            }
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke method, Object arg0, Object arg1) {
            switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[method.ordinal()]) {
                case 1:
                    return new TimePeriod();
                case 2:
                    return new Builder(null);
                case 3:
                    return newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0000", new Object[0]);
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<TimePeriod> parser = PARSER;
                    if (parser == null) {
                        synchronized (TimePeriod.class) {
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
            TimePeriod timePeriod = new TimePeriod();
            DEFAULT_INSTANCE = timePeriod;
            GeneratedMessageLite.registerDefaultInstance(TimePeriod.class, timePeriod);
            messageSetExtension = GeneratedMessageLite.newSingularGeneratedExtension(MessageSet.getDefaultInstance(), getDefaultInstance(), getDefaultInstance(), null, 43659597, WireFormat.FieldType.MESSAGE, TimePeriod.class);
        }

        public static TimePeriod getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }
    }

    /* loaded from: classes2.dex */
    public static final class SubscriptionTerms extends GeneratedMessageLite.ExtendableMessage<SubscriptionTerms, SubscriptionTerms.Builder> implements SubscriptionTermsOrBuilder {
        private static final SubscriptionTerms DEFAULT_INSTANCE;
        private static volatile Parser<SubscriptionTerms> PARSER;
        private int bitField0_;
        private int initialRecurrenceStateCase_;
        private Object initialRecurrenceState_;
        private byte memoizedIsInitialized = 2;
        private SubscriptionReplacement subscriptionReplacement_;

        /* loaded from: classes2.dex */
        public interface SubscriptionReplacementOrBuilder extends MessageLiteOrBuilder {
        }

        private SubscriptionTerms() {
        }

        /* loaded from: classes2.dex */
        public static final class SubscriptionReplacement extends GeneratedMessageLite<SubscriptionReplacement, SubscriptionReplacement.Builder> implements SubscriptionReplacementOrBuilder {
            private static final SubscriptionReplacement DEFAULT_INSTANCE;
            private static volatile Parser<SubscriptionReplacement> PARSER;
            private int bitField0_;
            private byte memoizedIsInitialized = 2;
            private Docid newDocid_;

            private SubscriptionReplacement() {
            }

            /* loaded from: classes2.dex */
            public static final class Builder extends GeneratedMessageLite.Builder<SubscriptionReplacement, SubscriptionReplacement.Builder> implements SubscriptionReplacementOrBuilder {
                /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                    this();
                }

                private Builder() {
                    super(SubscriptionReplacement.DEFAULT_INSTANCE);
                }
            }

            @Override // com.google.protobuf.GeneratedMessageLite
            protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke method, Object arg0, Object arg1) {
                switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[method.ordinal()]) {
                    case 1:
                        return new SubscriptionReplacement();
                    case 2:
                        return new Builder(null);
                    case 3:
                        return newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0001\u0001Љ\u0000", new Object[]{"bitField0_", "newDocid_"});
                    case 4:
                        return DEFAULT_INSTANCE;
                    case 5:
                        Parser<SubscriptionReplacement> parser = PARSER;
                        if (parser == null) {
                            synchronized (SubscriptionReplacement.class) {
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
                SubscriptionReplacement subscriptionReplacement = new SubscriptionReplacement();
                DEFAULT_INSTANCE = subscriptionReplacement;
                GeneratedMessageLite.registerDefaultInstance(SubscriptionReplacement.class, subscriptionReplacement);
            }
        }

        /* loaded from: classes2.dex */
        public static final class Builder extends GeneratedMessageLite.ExtendableBuilder<SubscriptionTerms, SubscriptionTerms.Builder> implements SubscriptionTermsOrBuilder {
            /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                this();
            }

            private Builder() {
                super(SubscriptionTerms.DEFAULT_INSTANCE);
            }
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke method, Object arg0, Object arg1) {
            switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[method.ordinal()]) {
                case 1:
                    return new SubscriptionTerms();
                case 2:
                    return new Builder(null);
                case 3:
                    return newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0001\u0001\u0001\f\f\u0001\u0000\u0000\u0001\fЉ\u0006", new Object[]{"initialRecurrenceState_", "initialRecurrenceStateCase_", "bitField0_", "subscriptionReplacement_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<SubscriptionTerms> parser = PARSER;
                    if (parser == null) {
                        synchronized (SubscriptionTerms.class) {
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
            SubscriptionTerms subscriptionTerms = new SubscriptionTerms();
            DEFAULT_INSTANCE = subscriptionTerms;
            GeneratedMessageLite.registerDefaultInstance(SubscriptionTerms.class, subscriptionTerms);
        }

        public static Parser<SubscriptionTerms> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }
    }

    /* loaded from: classes2.dex */
    public static final class SubscriptionContentTerms extends GeneratedMessageLite<SubscriptionContentTerms, SubscriptionContentTerms.Builder> implements SubscriptionContentTermsOrBuilder {
        private static final SubscriptionContentTerms DEFAULT_INSTANCE;
        private static volatile Parser<SubscriptionContentTerms> PARSER;
        private int bitField0_;
        private byte memoizedIsInitialized = 2;
        private Docid requiredSubscription_;

        private SubscriptionContentTerms() {
        }

        /* loaded from: classes2.dex */
        public static final class Builder extends GeneratedMessageLite.Builder<SubscriptionContentTerms, SubscriptionContentTerms.Builder> implements SubscriptionContentTermsOrBuilder {
            /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                this();
            }

            private Builder() {
                super(SubscriptionContentTerms.DEFAULT_INSTANCE);
            }
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke method, Object arg0, Object arg1) {
            switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[method.ordinal()]) {
                case 1:
                    return new SubscriptionContentTerms();
                case 2:
                    return new Builder(null);
                case 3:
                    return newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0001\u0001Љ\u0000", new Object[]{"bitField0_", "requiredSubscription_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<SubscriptionContentTerms> parser = PARSER;
                    if (parser == null) {
                        synchronized (SubscriptionContentTerms.class) {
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
            SubscriptionContentTerms subscriptionContentTerms = new SubscriptionContentTerms();
            DEFAULT_INSTANCE = subscriptionContentTerms;
            GeneratedMessageLite.registerDefaultInstance(SubscriptionContentTerms.class, subscriptionContentTerms);
        }

        public static Parser<SubscriptionContentTerms> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }
    }

    /* loaded from: classes2.dex */
    public static final class VoucherOfferTerms extends GeneratedMessageLite<VoucherOfferTerms, VoucherOfferTerms.Builder> implements VoucherOfferTermsOrBuilder {
        private static final VoucherOfferTerms DEFAULT_INSTANCE;
        private static volatile Parser<VoucherOfferTerms> PARSER;
        private byte memoizedIsInitialized = 2;

        private VoucherOfferTerms() {
        }

        /* loaded from: classes2.dex */
        public static final class Builder extends GeneratedMessageLite.Builder<VoucherOfferTerms, VoucherOfferTerms.Builder> implements VoucherOfferTermsOrBuilder {
            /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                this();
            }

            private Builder() {
                super(VoucherOfferTerms.DEFAULT_INSTANCE);
            }
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke method, Object arg0, Object arg1) {
            switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[method.ordinal()]) {
                case 1:
                    return new VoucherOfferTerms();
                case 2:
                    return new Builder(null);
                case 3:
                    return newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0000", new Object[0]);
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<VoucherOfferTerms> parser = PARSER;
                    if (parser == null) {
                        synchronized (VoucherOfferTerms.class) {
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
            VoucherOfferTerms voucherOfferTerms = new VoucherOfferTerms();
            DEFAULT_INSTANCE = voucherOfferTerms;
            GeneratedMessageLite.registerDefaultInstance(VoucherOfferTerms.class, voucherOfferTerms);
        }

        public static Parser<VoucherOfferTerms> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }
    }

    /* loaded from: classes2.dex */
    public static final class TestPurchaseInfo extends GeneratedMessageLite<TestPurchaseInfo, TestPurchaseInfo.Builder> implements TestPurchaseInfoOrBuilder {
        private static final TestPurchaseInfo DEFAULT_INSTANCE;
        private static volatile Parser<TestPurchaseInfo> PARSER;
        public static final GeneratedMessageLite.GeneratedExtension<MessageSet, TestPurchaseInfo> messageSetExtension;

        private TestPurchaseInfo() {
        }

        /* loaded from: classes2.dex */
        public static final class Builder extends GeneratedMessageLite.Builder<TestPurchaseInfo, TestPurchaseInfo.Builder> implements TestPurchaseInfoOrBuilder {
            /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                this();
            }

            private Builder() {
                super(TestPurchaseInfo.DEFAULT_INSTANCE);
            }
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke method, Object arg0, Object arg1) {
            switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[method.ordinal()]) {
                case 1:
                    return new TestPurchaseInfo();
                case 2:
                    return new Builder(null);
                case 3:
                    return newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0000", new Object[0]);
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<TestPurchaseInfo> parser = PARSER;
                    if (parser == null) {
                        synchronized (TestPurchaseInfo.class) {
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
            TestPurchaseInfo testPurchaseInfo = new TestPurchaseInfo();
            DEFAULT_INSTANCE = testPurchaseInfo;
            GeneratedMessageLite.registerDefaultInstance(TestPurchaseInfo.class, testPurchaseInfo);
            messageSetExtension = GeneratedMessageLite.newSingularGeneratedExtension(MessageSet.getDefaultInstance(), getDefaultInstance(), getDefaultInstance(), null, 176184646, WireFormat.FieldType.MESSAGE, TestPurchaseInfo.class);
        }

        public static TestPurchaseInfo getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }
    }

    /* loaded from: classes2.dex */
    public static final class FamilyShareability extends GeneratedMessageLite<FamilyShareability, FamilyShareability.Builder> implements FamilyShareabilityOrBuilder {
        private static final FamilyShareability DEFAULT_INSTANCE;
        private static volatile Parser<FamilyShareability> PARSER;

        private FamilyShareability() {
        }

        /* loaded from: classes2.dex */
        public static final class Builder extends GeneratedMessageLite.Builder<FamilyShareability, FamilyShareability.Builder> implements FamilyShareabilityOrBuilder {
            /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                this();
            }

            private Builder() {
                super(FamilyShareability.DEFAULT_INSTANCE);
            }
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke method, Object arg0, Object arg1) {
            switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[method.ordinal()]) {
                case 1:
                    return new FamilyShareability();
                case 2:
                    return new Builder(null);
                case 3:
                    return newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0000", new Object[0]);
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<FamilyShareability> parser = PARSER;
                    if (parser == null) {
                        synchronized (FamilyShareability.class) {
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
            FamilyShareability familyShareability = new FamilyShareability();
            DEFAULT_INSTANCE = familyShareability;
            GeneratedMessageLite.registerDefaultInstance(FamilyShareability.class, familyShareability);
        }

        public static Parser<FamilyShareability> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }
    }

    /* loaded from: classes2.dex */
    public static final class GroupLicenseKey extends GeneratedMessageLite<GroupLicenseKey, GroupLicenseKey.Builder> implements GroupLicenseKeyOrBuilder {
        private static final GroupLicenseKey DEFAULT_INSTANCE;
        private static volatile Parser<GroupLicenseKey> PARSER;
        private int bitField0_;
        private Docid docid_;
        private byte memoizedIsInitialized = 2;

        private GroupLicenseKey() {
        }

        /* loaded from: classes2.dex */
        public static final class Builder extends GeneratedMessageLite.Builder<GroupLicenseKey, GroupLicenseKey.Builder> implements GroupLicenseKeyOrBuilder {
            /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                this();
            }

            private Builder() {
                super(GroupLicenseKey.DEFAULT_INSTANCE);
            }
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke method, Object arg0, Object arg1) {
            switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[method.ordinal()]) {
                case 1:
                    return new GroupLicenseKey();
                case 2:
                    return new Builder(null);
                case 3:
                    return newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0001\u0000\u0001\u0002\u0002\u0001\u0000\u0000\u0001\u0002Љ\u0001", new Object[]{"bitField0_", "docid_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<GroupLicenseKey> parser = PARSER;
                    if (parser == null) {
                        synchronized (GroupLicenseKey.class) {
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
            GroupLicenseKey groupLicenseKey = new GroupLicenseKey();
            DEFAULT_INSTANCE = groupLicenseKey;
            GeneratedMessageLite.registerDefaultInstance(GroupLicenseKey.class, groupLicenseKey);
        }
    }

    /* loaded from: classes2.dex */
    public static final class LicensedDocumentInfo extends GeneratedMessageLite<LicensedDocumentInfo, LicensedDocumentInfo.Builder> implements LicensedDocumentInfoOrBuilder {
        private static final LicensedDocumentInfo DEFAULT_INSTANCE;
        private static volatile Parser<LicensedDocumentInfo> PARSER;
        private int bitField0_;
        private GroupLicenseKey groupLicenseKey_;
        private byte memoizedIsInitialized = 2;

        private LicensedDocumentInfo() {
        }

        /* loaded from: classes2.dex */
        public static final class Builder extends GeneratedMessageLite.Builder<LicensedDocumentInfo, LicensedDocumentInfo.Builder> implements LicensedDocumentInfoOrBuilder {
            /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                this();
            }

            private Builder() {
                super(LicensedDocumentInfo.DEFAULT_INSTANCE);
            }
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke method, Object arg0, Object arg1) {
            switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[method.ordinal()]) {
                case 1:
                    return new LicensedDocumentInfo();
                case 2:
                    return new Builder(null);
                case 3:
                    return newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0001\u0000\u0001\u0003\u0003\u0001\u0000\u0000\u0001\u0003Љ\u0001", new Object[]{"bitField0_", "groupLicenseKey_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<LicensedDocumentInfo> parser = PARSER;
                    if (parser == null) {
                        synchronized (LicensedDocumentInfo.class) {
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
            LicensedDocumentInfo licensedDocumentInfo = new LicensedDocumentInfo();
            DEFAULT_INSTANCE = licensedDocumentInfo;
            GeneratedMessageLite.registerDefaultInstance(LicensedDocumentInfo.class, licensedDocumentInfo);
        }
    }

    /* loaded from: classes2.dex */
    public static final class LicenseTerms extends GeneratedMessageLite<LicenseTerms, LicenseTerms.Builder> implements LicenseTermsOrBuilder {
        private static final LicenseTerms DEFAULT_INSTANCE;
        private static volatile Parser<LicenseTerms> PARSER;
        private int bitField0_;
        private GroupLicenseKey groupLicenseKey_;
        private byte memoizedIsInitialized = 2;

        private LicenseTerms() {
        }

        /* loaded from: classes2.dex */
        public static final class Builder extends GeneratedMessageLite.Builder<LicenseTerms, LicenseTerms.Builder> implements LicenseTermsOrBuilder {
            /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                this();
            }

            private Builder() {
                super(LicenseTerms.DEFAULT_INSTANCE);
            }
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke method, Object arg0, Object arg1) {
            switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[method.ordinal()]) {
                case 1:
                    return new LicenseTerms();
                case 2:
                    return new Builder(null);
                case 3:
                    return newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0001\u0001Љ\u0000", new Object[]{"bitField0_", "groupLicenseKey_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<LicenseTerms> parser = PARSER;
                    if (parser == null) {
                        synchronized (LicenseTerms.class) {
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
            LicenseTerms licenseTerms = new LicenseTerms();
            DEFAULT_INSTANCE = licenseTerms;
            GeneratedMessageLite.registerDefaultInstance(LicenseTerms.class, licenseTerms);
        }

        public static Parser<LicenseTerms> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }
    }

    /* loaded from: classes2.dex */
    public static final class Install extends GeneratedMessageLite<Install, Install.Builder> implements InstallOrBuilder {
        private static final Install DEFAULT_INSTANCE;
        private static volatile Parser<Install> PARSER;

        private Install() {
        }

        /* loaded from: classes2.dex */
        public static final class Builder extends GeneratedMessageLite.Builder<Install, Install.Builder> implements InstallOrBuilder {
            /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                this();
            }

            private Builder() {
                super(Install.DEFAULT_INSTANCE);
            }
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke method, Object arg0, Object arg1) {
            switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[method.ordinal()]) {
                case 1:
                    return new Install();
                case 2:
                    return new Builder(null);
                case 3:
                    return newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0000", new Object[0]);
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<Install> parser = PARSER;
                    if (parser == null) {
                        synchronized (Install.class) {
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
            Install install = new Install();
            DEFAULT_INSTANCE = install;
            GeneratedMessageLite.registerDefaultInstance(Install.class, install);
        }

        public static Parser<Install> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }
    }

    /* loaded from: classes2.dex */
    public static final class SignedData extends GeneratedMessageLite<SignedData, SignedData.Builder> implements SignedDataOrBuilder {
        private static final SignedData DEFAULT_INSTANCE;
        private static volatile Parser<SignedData> PARSER;
        private int bitField0_;
        private byte memoizedIsInitialized = 2;
        private String signedData_ = "";
        private String signature_ = "";

        private SignedData() {
        }

        /* loaded from: classes2.dex */
        public static final class Builder extends GeneratedMessageLite.Builder<SignedData, SignedData.Builder> implements SignedDataOrBuilder {
            /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                this();
            }

            private Builder() {
                super(SignedData.DEFAULT_INSTANCE);
            }
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke method, Object arg0, Object arg1) {
            switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[method.ordinal()]) {
                case 1:
                    return new SignedData();
                case 2:
                    return new Builder(null);
                case 3:
                    return newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0002\u0001Ԉ\u0000\u0002Ԉ\u0001", new Object[]{"bitField0_", "signedData_", "signature_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<SignedData> parser = PARSER;
                    if (parser == null) {
                        synchronized (SignedData.class) {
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
            SignedData signedData = new SignedData();
            DEFAULT_INSTANCE = signedData;
            GeneratedMessageLite.registerDefaultInstance(SignedData.class, signedData);
        }
    }

    /* loaded from: classes2.dex */
    public static final class ContainerDetails extends GeneratedMessageLite<ContainerDetails, ContainerDetails.Builder> implements ContainerDetailsOrBuilder {
        private static final ContainerDetails DEFAULT_INSTANCE;
        private static volatile Parser<ContainerDetails> PARSER;
        public static final GeneratedMessageLite.GeneratedExtension<MessageSet, ContainerDetails> messageSetExtension;

        private ContainerDetails() {
        }

        /* loaded from: classes2.dex */
        public static final class Builder extends GeneratedMessageLite.Builder<ContainerDetails, ContainerDetails.Builder> implements ContainerDetailsOrBuilder {
            /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                this();
            }

            private Builder() {
                super(ContainerDetails.DEFAULT_INSTANCE);
            }
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke method, Object arg0, Object arg1) {
            switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[method.ordinal()]) {
                case 1:
                    return new ContainerDetails();
                case 2:
                    return new Builder(null);
                case 3:
                    return newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0000", new Object[0]);
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<ContainerDetails> parser = PARSER;
                    if (parser == null) {
                        synchronized (ContainerDetails.class) {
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
            ContainerDetails containerDetails = new ContainerDetails();
            DEFAULT_INSTANCE = containerDetails;
            GeneratedMessageLite.registerDefaultInstance(ContainerDetails.class, containerDetails);
            messageSetExtension = GeneratedMessageLite.newSingularGeneratedExtension(MessageSet.getDefaultInstance(), getDefaultInstance(), getDefaultInstance(), null, 101242473, WireFormat.FieldType.MESSAGE, ContainerDetails.class);
        }

        public static ContainerDetails getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }
    }

    /* loaded from: classes2.dex */
    public static final class CallToActionType extends GeneratedMessageLite<CallToActionType, CallToActionType.Builder> implements CallToActionTypeOrBuilder {
        private static final CallToActionType DEFAULT_INSTANCE;
        private static volatile Parser<CallToActionType> PARSER;

        private CallToActionType() {
        }

        /* loaded from: classes2.dex */
        public enum Id implements Internal.EnumLite {
            DISMISSAL(1),
            URL(2),
            CONSUMPTION_APP(3);
            
            private static final Internal.EnumLiteMap<Id> internalValueMap = new Internal.EnumLiteMap<Id>() { // from class: com.google.wireless.android.finsky.proto2api.Common.CallToActionType.Id.1
                @Override // com.google.protobuf.Internal.EnumLiteMap
                public Id findValueByNumber(int number) {
                    return Id.forNumber(number);
                }
            };
            private final int value;

            @Override // com.google.protobuf.Internal.EnumLite
            public final int getNumber() {
                return this.value;
            }

            public static Id forNumber(int value) {
                if (value != 1) {
                    if (value != 2) {
                        if (value == 3) {
                            return CONSUMPTION_APP;
                        }
                        return null;
                    }
                    return URL;
                }
                return DISMISSAL;
            }

            @Override // java.lang.Enum
            public String toString() {
                return "<" + getClass().getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + getNumber() + " name=" + name() + '>';
            }

            Id(int value) {
                this.value = value;
            }
        }

        /* loaded from: classes2.dex */
        public static final class Builder extends GeneratedMessageLite.Builder<CallToActionType, CallToActionType.Builder> implements CallToActionTypeOrBuilder {
            /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                this();
            }

            private Builder() {
                super(CallToActionType.DEFAULT_INSTANCE);
            }
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke method, Object arg0, Object arg1) {
            switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[method.ordinal()]) {
                case 1:
                    return new CallToActionType();
                case 2:
                    return new Builder(null);
                case 3:
                    return newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0000", null);
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<CallToActionType> parser = PARSER;
                    if (parser == null) {
                        synchronized (CallToActionType.class) {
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
            CallToActionType callToActionType = new CallToActionType();
            DEFAULT_INSTANCE = callToActionType;
            GeneratedMessageLite.registerDefaultInstance(CallToActionType.class, callToActionType);
        }
    }

    /* loaded from: classes2.dex */
    public static final class TalentRole extends GeneratedMessageLite<TalentRole, TalentRole.Builder> implements TalentRoleOrBuilder {
        private static final TalentRole DEFAULT_INSTANCE;
        private static volatile Parser<TalentRole> PARSER;

        private TalentRole() {
        }

        /* loaded from: classes2.dex */
        public enum Id implements Internal.EnumLite {
            UNDEFINED(0),
            BOOKS_AUTHOR(1),
            MOVIES_ACTOR(2),
            MOVIES_DIRECTOR(3),
            MOVIES_PRODUCER(4),
            MUSIC_ARTIST(5),
            MUSIC_COMPOSER(6);
            
            private static final Internal.EnumLiteMap<Id> internalValueMap = new Internal.EnumLiteMap<Id>() { // from class: com.google.wireless.android.finsky.proto2api.Common.TalentRole.Id.1
                @Override // com.google.protobuf.Internal.EnumLiteMap
                public Id findValueByNumber(int number) {
                    return Id.forNumber(number);
                }
            };
            private final int value;

            @Override // com.google.protobuf.Internal.EnumLite
            public final int getNumber() {
                return this.value;
            }

            public static Id forNumber(int value) {
                switch (value) {
                    case 0:
                        return UNDEFINED;
                    case 1:
                        return BOOKS_AUTHOR;
                    case 2:
                        return MOVIES_ACTOR;
                    case 3:
                        return MOVIES_DIRECTOR;
                    case 4:
                        return MOVIES_PRODUCER;
                    case 5:
                        return MUSIC_ARTIST;
                    case 6:
                        return MUSIC_COMPOSER;
                    default:
                        return null;
                }
            }

            @Override // java.lang.Enum
            public String toString() {
                return "<" + getClass().getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + getNumber() + " name=" + name() + '>';
            }

            Id(int value) {
                this.value = value;
            }
        }

        /* loaded from: classes2.dex */
        public static final class Builder extends GeneratedMessageLite.Builder<TalentRole, TalentRole.Builder> implements TalentRoleOrBuilder {
            /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                this();
            }

            private Builder() {
                super(TalentRole.DEFAULT_INSTANCE);
            }
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke method, Object arg0, Object arg1) {
            switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[method.ordinal()]) {
                case 1:
                    return new TalentRole();
                case 2:
                    return new Builder(null);
                case 3:
                    return newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0000", null);
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<TalentRole> parser = PARSER;
                    if (parser == null) {
                        synchronized (TalentRole.class) {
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
            TalentRole talentRole = new TalentRole();
            DEFAULT_INSTANCE = talentRole;
            GeneratedMessageLite.registerDefaultInstance(TalentRole.class, talentRole);
        }
    }
}
