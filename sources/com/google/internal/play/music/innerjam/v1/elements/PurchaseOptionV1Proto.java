package com.google.internal.play.music.innerjam.v1.elements;

import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.Internal;
import com.google.protobuf.MessageLiteOrBuilder;
import com.google.protobuf.Parser;

/* loaded from: classes2.dex */
public final class PurchaseOptionV1Proto {

    /* loaded from: classes2.dex */
    public interface FinskyOfferOrBuilder extends MessageLiteOrBuilder {
    }

    /* loaded from: classes2.dex */
    public interface FoplessOfferOrBuilder extends MessageLiteOrBuilder {
    }

    /* loaded from: classes2.dex */
    public interface PurchaseOptionOrBuilder extends MessageLiteOrBuilder {
    }

    /* loaded from: classes2.dex */
    public interface SubscriptionPurchaseInfoOrBuilder extends MessageLiteOrBuilder {
    }

    /* loaded from: classes2.dex */
    public enum AcquireServiceProvider implements Internal.EnumLite {
        ACQUIRE_SERVICE_PROVIDER_UNSPECIFIED(0),
        FINSKY(1),
        FAMILY_ONBOARDING(2),
        UNRECOGNIZED(-1);
        
        private static final Internal.EnumLiteMap<AcquireServiceProvider> internalValueMap = new Internal.EnumLiteMap<AcquireServiceProvider>() { // from class: com.google.internal.play.music.innerjam.v1.elements.PurchaseOptionV1Proto.AcquireServiceProvider.1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.google.protobuf.Internal.EnumLiteMap
            public AcquireServiceProvider findValueByNumber(int number) {
                return AcquireServiceProvider.forNumber(number);
            }
        };
        private final int value;

        @Override // com.google.protobuf.Internal.EnumLite
        public final int getNumber() {
            if (this == UNRECOGNIZED) {
                throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
            }
            return this.value;
        }

        public static AcquireServiceProvider forNumber(int value) {
            if (value != 0) {
                if (value != 1) {
                    if (value == 2) {
                        return FAMILY_ONBOARDING;
                    }
                    return null;
                }
                return FINSKY;
            }
            return ACQUIRE_SERVICE_PROVIDER_UNSPECIFIED;
        }

        @Override // java.lang.Enum
        public String toString() {
            StringBuilder sb = new StringBuilder("<");
            sb.append(getClass().getName());
            sb.append('@');
            sb.append(Integer.toHexString(System.identityHashCode(this)));
            if (this != UNRECOGNIZED) {
                sb.append(" number=");
                sb.append(getNumber());
            }
            sb.append(" name=");
            sb.append(name());
            sb.append('>');
            return sb.toString();
        }

        AcquireServiceProvider(int value) {
            this.value = value;
        }
    }

    /* loaded from: classes2.dex */
    public static final class PurchaseOption extends GeneratedMessageLite<PurchaseOption, PurchaseOption.Builder> implements PurchaseOptionOrBuilder {
        private static final PurchaseOption DEFAULT_INSTANCE;
        private static volatile Parser<PurchaseOption> PARSER;
        private int typeCase_ = 0;
        private Object type_;

        private PurchaseOption() {
        }

        /* loaded from: classes2.dex */
        public enum TypeCase {
            CATALOG_TRACK(1),
            CATALOG_ALBUM(2),
            SUBSCRIPTION(3),
            TYPE_NOT_SET(0);
            
            private final int value;

            TypeCase(int value) {
                this.value = value;
            }

            public static TypeCase forNumber(int value) {
                if (value != 0) {
                    if (value != 1) {
                        if (value != 2) {
                            if (value == 3) {
                                return SUBSCRIPTION;
                            }
                            return null;
                        }
                        return CATALOG_ALBUM;
                    }
                    return CATALOG_TRACK;
                }
                return TYPE_NOT_SET;
            }
        }

        public TypeCase getTypeCase() {
            return TypeCase.forNumber(this.typeCase_);
        }

        public SubscriptionPurchaseInfo getSubscription() {
            if (this.typeCase_ == 3) {
                return (SubscriptionPurchaseInfo) this.type_;
            }
            return SubscriptionPurchaseInfo.getDefaultInstance();
        }

        /* loaded from: classes2.dex */
        public static final class Builder extends GeneratedMessageLite.Builder<PurchaseOption, PurchaseOption.Builder> implements PurchaseOptionOrBuilder {
            /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                this();
            }

            private Builder() {
                super(PurchaseOption.DEFAULT_INSTANCE);
            }
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke method, Object arg0, Object arg1) {
            switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[method.ordinal()]) {
                case 1:
                    return new PurchaseOption();
                case 2:
                    return new Builder(null);
                case 3:
                    return newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0001\u0001\u0000\u0003\u0003\u0001\u0000\u0000\u0000\u0003<\u0000", new Object[]{"type_", "typeCase_", SubscriptionPurchaseInfo.class});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<PurchaseOption> parser = PARSER;
                    if (parser == null) {
                        synchronized (PurchaseOption.class) {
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
            PurchaseOption purchaseOption = new PurchaseOption();
            DEFAULT_INSTANCE = purchaseOption;
            GeneratedMessageLite.registerDefaultInstance(PurchaseOption.class, purchaseOption);
        }

        public static PurchaseOption getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }
    }

    /* renamed from: com.google.internal.play.music.innerjam.v1.elements.PurchaseOptionV1Proto$1  reason: invalid class name */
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
    public static final class SubscriptionPurchaseInfo extends GeneratedMessageLite<SubscriptionPurchaseInfo, SubscriptionPurchaseInfo.Builder> implements SubscriptionPurchaseInfoOrBuilder {
        private static final SubscriptionPurchaseInfo DEFAULT_INSTANCE;
        private static volatile Parser<SubscriptionPurchaseInfo> PARSER;
        private int acquireServiceProvider_;
        private int typeCase_ = 0;
        private Object type_;

        private SubscriptionPurchaseInfo() {
        }

        /* loaded from: classes2.dex */
        public enum TypeCase {
            FOPLESS_OFFER(1),
            FINSKY_OFFER(2),
            TYPE_NOT_SET(0);
            
            private final int value;

            TypeCase(int value) {
                this.value = value;
            }

            public static TypeCase forNumber(int value) {
                if (value != 0) {
                    if (value != 1) {
                        if (value == 2) {
                            return FINSKY_OFFER;
                        }
                        return null;
                    }
                    return FOPLESS_OFFER;
                }
                return TYPE_NOT_SET;
            }
        }

        public TypeCase getTypeCase() {
            return TypeCase.forNumber(this.typeCase_);
        }

        public FoplessOffer getFoplessOffer() {
            if (this.typeCase_ == 1) {
                return (FoplessOffer) this.type_;
            }
            return FoplessOffer.getDefaultInstance();
        }

        public FinskyOffer getFinskyOffer() {
            if (this.typeCase_ == 2) {
                return (FinskyOffer) this.type_;
            }
            return FinskyOffer.getDefaultInstance();
        }

        public AcquireServiceProvider getAcquireServiceProvider() {
            AcquireServiceProvider forNumber = AcquireServiceProvider.forNumber(this.acquireServiceProvider_);
            return forNumber == null ? AcquireServiceProvider.UNRECOGNIZED : forNumber;
        }

        /* loaded from: classes2.dex */
        public static final class Builder extends GeneratedMessageLite.Builder<SubscriptionPurchaseInfo, SubscriptionPurchaseInfo.Builder> implements SubscriptionPurchaseInfoOrBuilder {
            /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                this();
            }

            private Builder() {
                super(SubscriptionPurchaseInfo.DEFAULT_INSTANCE);
            }
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke method, Object arg0, Object arg1) {
            switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[method.ordinal()]) {
                case 1:
                    return new SubscriptionPurchaseInfo();
                case 2:
                    return new Builder(null);
                case 3:
                    return newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0003\u0001\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001<\u0000\u0002<\u0000\u0003\f", new Object[]{"type_", "typeCase_", FoplessOffer.class, FinskyOffer.class, "acquireServiceProvider_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<SubscriptionPurchaseInfo> parser = PARSER;
                    if (parser == null) {
                        synchronized (SubscriptionPurchaseInfo.class) {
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
            SubscriptionPurchaseInfo subscriptionPurchaseInfo = new SubscriptionPurchaseInfo();
            DEFAULT_INSTANCE = subscriptionPurchaseInfo;
            GeneratedMessageLite.registerDefaultInstance(SubscriptionPurchaseInfo.class, subscriptionPurchaseInfo);
        }

        public static SubscriptionPurchaseInfo getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }
    }

    /* loaded from: classes2.dex */
    public static final class FoplessOffer extends GeneratedMessageLite<FoplessOffer, FoplessOffer.Builder> implements FoplessOfferOrBuilder {
        private static final FoplessOffer DEFAULT_INSTANCE;
        private static volatile Parser<FoplessOffer> PARSER;
        private String offerId_ = "";

        private FoplessOffer() {
        }

        public String getOfferId() {
            return this.offerId_;
        }

        /* loaded from: classes2.dex */
        public static final class Builder extends GeneratedMessageLite.Builder<FoplessOffer, FoplessOffer.Builder> implements FoplessOfferOrBuilder {
            /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                this();
            }

            private Builder() {
                super(FoplessOffer.DEFAULT_INSTANCE);
            }
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke method, Object arg0, Object arg1) {
            switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[method.ordinal()]) {
                case 1:
                    return new FoplessOffer();
                case 2:
                    return new Builder(null);
                case 3:
                    return newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001Ȉ", new Object[]{"offerId_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<FoplessOffer> parser = PARSER;
                    if (parser == null) {
                        synchronized (FoplessOffer.class) {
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
            FoplessOffer foplessOffer = new FoplessOffer();
            DEFAULT_INSTANCE = foplessOffer;
            GeneratedMessageLite.registerDefaultInstance(FoplessOffer.class, foplessOffer);
        }

        public static FoplessOffer getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }
    }

    /* loaded from: classes2.dex */
    public static final class FinskyOffer extends GeneratedMessageLite<FinskyOffer, FinskyOffer.Builder> implements FinskyOfferOrBuilder {
        private static final FinskyOffer DEFAULT_INSTANCE;
        private static volatile Parser<FinskyOffer> PARSER;
        private int docType_;
        private int offerType_;
        private String backendDocId_ = "";
        private String offerId_ = "";
        private String fullDocId_ = "";

        private FinskyOffer() {
        }

        public String getBackendDocId() {
            return this.backendDocId_;
        }

        public String getOfferId() {
            return this.offerId_;
        }

        public int getOfferType() {
            return this.offerType_;
        }

        public int getDocType() {
            return this.docType_;
        }

        public String getFullDocId() {
            return this.fullDocId_;
        }

        /* loaded from: classes2.dex */
        public static final class Builder extends GeneratedMessageLite.Builder<FinskyOffer, FinskyOffer.Builder> implements FinskyOfferOrBuilder {
            /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                this();
            }

            private Builder() {
                super(FinskyOffer.DEFAULT_INSTANCE);
            }
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke method, Object arg0, Object arg1) {
            switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[method.ordinal()]) {
                case 1:
                    return new FinskyOffer();
                case 2:
                    return new Builder(null);
                case 3:
                    return newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0005\u0000\u0000\u0001\u0005\u0005\u0000\u0000\u0000\u0001Ȉ\u0002Ȉ\u0003\u0004\u0004\u0004\u0005Ȉ", new Object[]{"backendDocId_", "offerId_", "offerType_", "docType_", "fullDocId_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<FinskyOffer> parser = PARSER;
                    if (parser == null) {
                        synchronized (FinskyOffer.class) {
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
            FinskyOffer finskyOffer = new FinskyOffer();
            DEFAULT_INSTANCE = finskyOffer;
            GeneratedMessageLite.registerDefaultInstance(FinskyOffer.class, finskyOffer);
        }

        public static FinskyOffer getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }
    }
}
