package com.google.wireless.android.finsky.dfe.proto2api;

import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.MessageLiteOrBuilder;
import com.google.protobuf.Parser;
import com.google.wireless.android.finsky.dfe.billing.InitiateAcquire;
import com.google.wireless.android.finsky.dfe.billing.InitiateBillingDialogFlow;
import com.google.wireless.android.finsky.proto2api.Common;

/* loaded from: classes2.dex */
public final class ResolveLink {

    /* loaded from: classes2.dex */
    public interface AndroidChurnEligibleDevicesLinkOrBuilder extends MessageLiteOrBuilder {
    }

    /* loaded from: classes2.dex */
    public interface CancelSubscriptionOrBuilder extends MessageLiteOrBuilder {
    }

    /* loaded from: classes2.dex */
    public interface ConfirmSubscriptionPriceChangeOrBuilder extends MessageLiteOrBuilder {
    }

    /* loaded from: classes2.dex */
    public interface DirectPurchaseOrBuilder extends MessageLiteOrBuilder {
    }

    /* loaded from: classes2.dex */
    public interface FamilyCreationOrBuilder extends MessageLiteOrBuilder {
    }

    /* loaded from: classes2.dex */
    public interface FamilyManagementOrBuilder extends MessageLiteOrBuilder {
    }

    /* loaded from: classes2.dex */
    public interface FamilyRemoteEscalationOrBuilder extends MessageLiteOrBuilder {
    }

    /* loaded from: classes2.dex */
    public interface LoyaltyHomeOrBuilder extends MessageLiteOrBuilder {
    }

    /* loaded from: classes2.dex */
    public interface LoyaltyPointsHistoryOrBuilder extends MessageLiteOrBuilder {
    }

    /* loaded from: classes2.dex */
    public interface LoyaltyRewardPackagePageOrBuilder extends MessageLiteOrBuilder {
    }

    /* loaded from: classes2.dex */
    public interface MyAppsLinkOrBuilder extends MessageLiteOrBuilder {
    }

    /* loaded from: classes2.dex */
    public interface PlayPassBenefitsOrBuilder extends MessageLiteOrBuilder {
    }

    /* loaded from: classes2.dex */
    public interface ReactivateSubscriptionOrBuilder extends MessageLiteOrBuilder {
    }

    /* loaded from: classes2.dex */
    public interface RedeemGiftCardOrBuilder extends MessageLiteOrBuilder {
    }

    /* loaded from: classes2.dex */
    public interface ResolvedLinkOrBuilder extends MessageLiteOrBuilder {
    }

    /* loaded from: classes2.dex */
    public interface SettingsLinkOrBuilder extends MessageLiteOrBuilder {
    }

    /* loaded from: classes2.dex */
    public interface UninstallManagerDestinationOrBuilder extends MessageLiteOrBuilder {
    }

    /* loaded from: classes2.dex */
    public interface UpdateContactEmailOrBuilder extends MessageLiteOrBuilder {
    }

    /* loaded from: classes2.dex */
    public interface UpdateSubscriptionInstrumentOrBuilder extends MessageLiteOrBuilder {
    }

    /* loaded from: classes2.dex */
    public static final class ResolvedLink extends GeneratedMessageLite<ResolvedLink, ResolvedLink.Builder> implements ResolvedLinkOrBuilder {
        private static final ResolvedLink DEFAULT_INSTANCE;
        private static volatile Parser<ResolvedLink> PARSER;
        private int bitField0_;
        private int bitField1_;
        private PromotionCampaignRewardDetail campaignRewardDetail_;
        private CancelSubscription cancelSubscription_;
        private ConfirmSubscriptionPriceChange confirmSubscriptionPriceChange_;
        private ResolvedLink deeplinkUpLink_;
        private Common.Docid docid_;
        private InitiateAcquire initiateAcquire_;
        private InitiateBillingDialogFlow initiateBillingDialogFlow_;
        private byte memoizedIsInitialized = 2;
        private ReactivateSubscription reactivateSubscription_;
        private UpdateSubscriptionInstrument updateSubscriptionInstrument_;

        private ResolvedLink() {
        }

        /* loaded from: classes2.dex */
        public static final class Builder extends GeneratedMessageLite.Builder<ResolvedLink, ResolvedLink.Builder> implements ResolvedLinkOrBuilder {
            /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                this();
            }

            private Builder() {
                super(ResolvedLink.DEFAULT_INSTANCE);
            }
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke method, Object arg0, Object arg1) {
            switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[method.ordinal()]) {
                case 1:
                    return new ResolvedLink();
                case 2:
                    return new Builder(null);
                case 3:
                    return newMessageInfo(DEFAULT_INSTANCE, "\u0001\t\u0000\u0002\b5\t\u0000\u0000\t\bЉ2 Љ\u0018&Љ\u001d'Љ\u001e(Љ\u001f*Љ!/Љ&0Љ'5Љ,", new Object[]{"bitField0_", "bitField1_", "docid_", "deeplinkUpLink_", "reactivateSubscription_", "cancelSubscription_", "confirmSubscriptionPriceChange_", "updateSubscriptionInstrument_", "initiateAcquire_", "initiateBillingDialogFlow_", "campaignRewardDetail_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<ResolvedLink> parser = PARSER;
                    if (parser == null) {
                        synchronized (ResolvedLink.class) {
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
            ResolvedLink resolvedLink = new ResolvedLink();
            DEFAULT_INSTANCE = resolvedLink;
            GeneratedMessageLite.registerDefaultInstance(ResolvedLink.class, resolvedLink);
        }
    }

    /* renamed from: com.google.wireless.android.finsky.dfe.proto2api.ResolveLink$1  reason: invalid class name */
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
    public static final class DirectPurchase extends GeneratedMessageLite<DirectPurchase, DirectPurchase.Builder> implements DirectPurchaseOrBuilder {
        private static final DirectPurchase DEFAULT_INSTANCE;
        private static volatile Parser<DirectPurchase> PARSER;

        private DirectPurchase() {
        }

        /* loaded from: classes2.dex */
        public static final class Builder extends GeneratedMessageLite.Builder<DirectPurchase, DirectPurchase.Builder> implements DirectPurchaseOrBuilder {
            /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                this();
            }

            private Builder() {
                super(DirectPurchase.DEFAULT_INSTANCE);
            }
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke method, Object arg0, Object arg1) {
            switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[method.ordinal()]) {
                case 1:
                    return new DirectPurchase();
                case 2:
                    return new Builder(null);
                case 3:
                    return newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0000", new Object[0]);
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<DirectPurchase> parser = PARSER;
                    if (parser == null) {
                        synchronized (DirectPurchase.class) {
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
            DirectPurchase directPurchase = new DirectPurchase();
            DEFAULT_INSTANCE = directPurchase;
            GeneratedMessageLite.registerDefaultInstance(DirectPurchase.class, directPurchase);
        }

        public static Parser<DirectPurchase> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }
    }

    /* loaded from: classes2.dex */
    public static final class RedeemGiftCard extends GeneratedMessageLite<RedeemGiftCard, RedeemGiftCard.Builder> implements RedeemGiftCardOrBuilder {
        private static final RedeemGiftCard DEFAULT_INSTANCE;
        private static volatile Parser<RedeemGiftCard> PARSER;

        private RedeemGiftCard() {
        }

        /* loaded from: classes2.dex */
        public static final class Builder extends GeneratedMessageLite.Builder<RedeemGiftCard, RedeemGiftCard.Builder> implements RedeemGiftCardOrBuilder {
            /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                this();
            }

            private Builder() {
                super(RedeemGiftCard.DEFAULT_INSTANCE);
            }
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke method, Object arg0, Object arg1) {
            switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[method.ordinal()]) {
                case 1:
                    return new RedeemGiftCard();
                case 2:
                    return new Builder(null);
                case 3:
                    return newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0000", new Object[0]);
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<RedeemGiftCard> parser = PARSER;
                    if (parser == null) {
                        synchronized (RedeemGiftCard.class) {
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
            RedeemGiftCard redeemGiftCard = new RedeemGiftCard();
            DEFAULT_INSTANCE = redeemGiftCard;
            GeneratedMessageLite.registerDefaultInstance(RedeemGiftCard.class, redeemGiftCard);
        }

        public static Parser<RedeemGiftCard> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }
    }

    /* loaded from: classes2.dex */
    public static final class FamilyCreation extends GeneratedMessageLite<FamilyCreation, FamilyCreation.Builder> implements FamilyCreationOrBuilder {
        private static final FamilyCreation DEFAULT_INSTANCE;
        private static volatile Parser<FamilyCreation> PARSER;

        private FamilyCreation() {
        }

        /* loaded from: classes2.dex */
        public static final class Builder extends GeneratedMessageLite.Builder<FamilyCreation, FamilyCreation.Builder> implements FamilyCreationOrBuilder {
            /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                this();
            }

            private Builder() {
                super(FamilyCreation.DEFAULT_INSTANCE);
            }
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke method, Object arg0, Object arg1) {
            switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[method.ordinal()]) {
                case 1:
                    return new FamilyCreation();
                case 2:
                    return new Builder(null);
                case 3:
                    return newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0000", new Object[0]);
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<FamilyCreation> parser = PARSER;
                    if (parser == null) {
                        synchronized (FamilyCreation.class) {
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
            FamilyCreation familyCreation = new FamilyCreation();
            DEFAULT_INSTANCE = familyCreation;
            GeneratedMessageLite.registerDefaultInstance(FamilyCreation.class, familyCreation);
        }

        public static Parser<FamilyCreation> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }
    }

    /* loaded from: classes2.dex */
    public static final class FamilyManagement extends GeneratedMessageLite<FamilyManagement, FamilyManagement.Builder> implements FamilyManagementOrBuilder {
        private static final FamilyManagement DEFAULT_INSTANCE;
        private static volatile Parser<FamilyManagement> PARSER;

        private FamilyManagement() {
        }

        /* loaded from: classes2.dex */
        public static final class Builder extends GeneratedMessageLite.Builder<FamilyManagement, FamilyManagement.Builder> implements FamilyManagementOrBuilder {
            /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                this();
            }

            private Builder() {
                super(FamilyManagement.DEFAULT_INSTANCE);
            }
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke method, Object arg0, Object arg1) {
            switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[method.ordinal()]) {
                case 1:
                    return new FamilyManagement();
                case 2:
                    return new Builder(null);
                case 3:
                    return newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0000", null);
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<FamilyManagement> parser = PARSER;
                    if (parser == null) {
                        synchronized (FamilyManagement.class) {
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
            FamilyManagement familyManagement = new FamilyManagement();
            DEFAULT_INSTANCE = familyManagement;
            GeneratedMessageLite.registerDefaultInstance(FamilyManagement.class, familyManagement);
        }

        public static Parser<FamilyManagement> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }
    }

    /* loaded from: classes2.dex */
    public static final class FamilyRemoteEscalation extends GeneratedMessageLite<FamilyRemoteEscalation, FamilyRemoteEscalation.Builder> implements FamilyRemoteEscalationOrBuilder {
        private static final FamilyRemoteEscalation DEFAULT_INSTANCE;
        private static volatile Parser<FamilyRemoteEscalation> PARSER;

        private FamilyRemoteEscalation() {
        }

        /* loaded from: classes2.dex */
        public static final class Builder extends GeneratedMessageLite.Builder<FamilyRemoteEscalation, FamilyRemoteEscalation.Builder> implements FamilyRemoteEscalationOrBuilder {
            /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                this();
            }

            private Builder() {
                super(FamilyRemoteEscalation.DEFAULT_INSTANCE);
            }
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke method, Object arg0, Object arg1) {
            switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[method.ordinal()]) {
                case 1:
                    return new FamilyRemoteEscalation();
                case 2:
                    return new Builder(null);
                case 3:
                    return newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0000", new Object[0]);
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<FamilyRemoteEscalation> parser = PARSER;
                    if (parser == null) {
                        synchronized (FamilyRemoteEscalation.class) {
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
            FamilyRemoteEscalation familyRemoteEscalation = new FamilyRemoteEscalation();
            DEFAULT_INSTANCE = familyRemoteEscalation;
            GeneratedMessageLite.registerDefaultInstance(FamilyRemoteEscalation.class, familyRemoteEscalation);
        }

        public static Parser<FamilyRemoteEscalation> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }
    }

    /* loaded from: classes2.dex */
    public static final class PlayPassBenefits extends GeneratedMessageLite<PlayPassBenefits, PlayPassBenefits.Builder> implements PlayPassBenefitsOrBuilder {
        private static final PlayPassBenefits DEFAULT_INSTANCE;
        private static volatile Parser<PlayPassBenefits> PARSER;

        private PlayPassBenefits() {
        }

        /* loaded from: classes2.dex */
        public static final class Builder extends GeneratedMessageLite.Builder<PlayPassBenefits, PlayPassBenefits.Builder> implements PlayPassBenefitsOrBuilder {
            /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                this();
            }

            private Builder() {
                super(PlayPassBenefits.DEFAULT_INSTANCE);
            }
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke method, Object arg0, Object arg1) {
            switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[method.ordinal()]) {
                case 1:
                    return new PlayPassBenefits();
                case 2:
                    return new Builder(null);
                case 3:
                    return newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0000", null);
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<PlayPassBenefits> parser = PARSER;
                    if (parser == null) {
                        synchronized (PlayPassBenefits.class) {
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
            PlayPassBenefits playPassBenefits = new PlayPassBenefits();
            DEFAULT_INSTANCE = playPassBenefits;
            GeneratedMessageLite.registerDefaultInstance(PlayPassBenefits.class, playPassBenefits);
        }

        public static Parser<PlayPassBenefits> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }
    }

    /* loaded from: classes2.dex */
    public static final class UpdateContactEmail extends GeneratedMessageLite<UpdateContactEmail, UpdateContactEmail.Builder> implements UpdateContactEmailOrBuilder {
        private static final UpdateContactEmail DEFAULT_INSTANCE;
        private static volatile Parser<UpdateContactEmail> PARSER;

        private UpdateContactEmail() {
        }

        /* loaded from: classes2.dex */
        public static final class Builder extends GeneratedMessageLite.Builder<UpdateContactEmail, UpdateContactEmail.Builder> implements UpdateContactEmailOrBuilder {
            /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                this();
            }

            private Builder() {
                super(UpdateContactEmail.DEFAULT_INSTANCE);
            }
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke method, Object arg0, Object arg1) {
            switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[method.ordinal()]) {
                case 1:
                    return new UpdateContactEmail();
                case 2:
                    return new Builder(null);
                case 3:
                    return newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0000", null);
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<UpdateContactEmail> parser = PARSER;
                    if (parser == null) {
                        synchronized (UpdateContactEmail.class) {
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
            UpdateContactEmail updateContactEmail = new UpdateContactEmail();
            DEFAULT_INSTANCE = updateContactEmail;
            GeneratedMessageLite.registerDefaultInstance(UpdateContactEmail.class, updateContactEmail);
        }

        public static Parser<UpdateContactEmail> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }
    }

    /* loaded from: classes2.dex */
    public static final class UninstallManagerDestination extends GeneratedMessageLite<UninstallManagerDestination, UninstallManagerDestination.Builder> implements UninstallManagerDestinationOrBuilder {
        private static final UninstallManagerDestination DEFAULT_INSTANCE;
        private static volatile Parser<UninstallManagerDestination> PARSER;

        private UninstallManagerDestination() {
        }

        /* loaded from: classes2.dex */
        public static final class Builder extends GeneratedMessageLite.Builder<UninstallManagerDestination, UninstallManagerDestination.Builder> implements UninstallManagerDestinationOrBuilder {
            /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                this();
            }

            private Builder() {
                super(UninstallManagerDestination.DEFAULT_INSTANCE);
            }
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke method, Object arg0, Object arg1) {
            switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[method.ordinal()]) {
                case 1:
                    return new UninstallManagerDestination();
                case 2:
                    return new Builder(null);
                case 3:
                    return newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0000", null);
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<UninstallManagerDestination> parser = PARSER;
                    if (parser == null) {
                        synchronized (UninstallManagerDestination.class) {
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
            UninstallManagerDestination uninstallManagerDestination = new UninstallManagerDestination();
            DEFAULT_INSTANCE = uninstallManagerDestination;
            GeneratedMessageLite.registerDefaultInstance(UninstallManagerDestination.class, uninstallManagerDestination);
        }

        public static Parser<UninstallManagerDestination> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }
    }

    /* loaded from: classes2.dex */
    public static final class MyAppsLink extends GeneratedMessageLite<MyAppsLink, MyAppsLink.Builder> implements MyAppsLinkOrBuilder {
        private static final MyAppsLink DEFAULT_INSTANCE;
        private static volatile Parser<MyAppsLink> PARSER;

        private MyAppsLink() {
        }

        /* loaded from: classes2.dex */
        public static final class Builder extends GeneratedMessageLite.Builder<MyAppsLink, MyAppsLink.Builder> implements MyAppsLinkOrBuilder {
            /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                this();
            }

            private Builder() {
                super(MyAppsLink.DEFAULT_INSTANCE);
            }
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke method, Object arg0, Object arg1) {
            switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[method.ordinal()]) {
                case 1:
                    return new MyAppsLink();
                case 2:
                    return new Builder(null);
                case 3:
                    return newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0000", null);
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<MyAppsLink> parser = PARSER;
                    if (parser == null) {
                        synchronized (MyAppsLink.class) {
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
            MyAppsLink myAppsLink = new MyAppsLink();
            DEFAULT_INSTANCE = myAppsLink;
            GeneratedMessageLite.registerDefaultInstance(MyAppsLink.class, myAppsLink);
        }

        public static Parser<MyAppsLink> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }
    }

    /* loaded from: classes2.dex */
    public static final class ReactivateSubscription extends GeneratedMessageLite<ReactivateSubscription, ReactivateSubscription.Builder> implements ReactivateSubscriptionOrBuilder {
        private static final ReactivateSubscription DEFAULT_INSTANCE;
        private static volatile Parser<ReactivateSubscription> PARSER;
        private int bitField0_;
        private Common.Docid docid_;
        private byte memoizedIsInitialized = 2;

        private ReactivateSubscription() {
        }

        /* loaded from: classes2.dex */
        public static final class Builder extends GeneratedMessageLite.Builder<ReactivateSubscription, ReactivateSubscription.Builder> implements ReactivateSubscriptionOrBuilder {
            /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                this();
            }

            private Builder() {
                super(ReactivateSubscription.DEFAULT_INSTANCE);
            }
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke method, Object arg0, Object arg1) {
            switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[method.ordinal()]) {
                case 1:
                    return new ReactivateSubscription();
                case 2:
                    return new Builder(null);
                case 3:
                    return newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0001\u0000\u0001\u0002\u0002\u0001\u0000\u0000\u0001\u0002Љ\u0001", new Object[]{"bitField0_", "docid_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<ReactivateSubscription> parser = PARSER;
                    if (parser == null) {
                        synchronized (ReactivateSubscription.class) {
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
            ReactivateSubscription reactivateSubscription = new ReactivateSubscription();
            DEFAULT_INSTANCE = reactivateSubscription;
            GeneratedMessageLite.registerDefaultInstance(ReactivateSubscription.class, reactivateSubscription);
        }

        public static Parser<ReactivateSubscription> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }
    }

    /* loaded from: classes2.dex */
    public static final class CancelSubscription extends GeneratedMessageLite<CancelSubscription, CancelSubscription.Builder> implements CancelSubscriptionOrBuilder {
        private static final CancelSubscription DEFAULT_INSTANCE;
        private static volatile Parser<CancelSubscription> PARSER;
        private int bitField0_;
        private Common.Docid docid_;
        private byte memoizedIsInitialized = 2;

        private CancelSubscription() {
        }

        /* loaded from: classes2.dex */
        public static final class Builder extends GeneratedMessageLite.Builder<CancelSubscription, CancelSubscription.Builder> implements CancelSubscriptionOrBuilder {
            /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                this();
            }

            private Builder() {
                super(CancelSubscription.DEFAULT_INSTANCE);
            }
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke method, Object arg0, Object arg1) {
            switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[method.ordinal()]) {
                case 1:
                    return new CancelSubscription();
                case 2:
                    return new Builder(null);
                case 3:
                    return newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0001\u0000\u0001\u0002\u0002\u0001\u0000\u0000\u0001\u0002Љ\u0001", new Object[]{"bitField0_", "docid_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<CancelSubscription> parser = PARSER;
                    if (parser == null) {
                        synchronized (CancelSubscription.class) {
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
            CancelSubscription cancelSubscription = new CancelSubscription();
            DEFAULT_INSTANCE = cancelSubscription;
            GeneratedMessageLite.registerDefaultInstance(CancelSubscription.class, cancelSubscription);
        }

        public static Parser<CancelSubscription> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }
    }

    /* loaded from: classes2.dex */
    public static final class ConfirmSubscriptionPriceChange extends GeneratedMessageLite<ConfirmSubscriptionPriceChange, ConfirmSubscriptionPriceChange.Builder> implements ConfirmSubscriptionPriceChangeOrBuilder {
        private static final ConfirmSubscriptionPriceChange DEFAULT_INSTANCE;
        private static volatile Parser<ConfirmSubscriptionPriceChange> PARSER;
        private int bitField0_;
        private PriceChangeDialog dialog_;
        private Common.Docid docid_;
        private byte memoizedIsInitialized = 2;
        private Common.Image thumbnail_;

        private ConfirmSubscriptionPriceChange() {
        }

        /* loaded from: classes2.dex */
        public static final class Builder extends GeneratedMessageLite.Builder<ConfirmSubscriptionPriceChange, ConfirmSubscriptionPriceChange.Builder> implements ConfirmSubscriptionPriceChangeOrBuilder {
            /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                this();
            }

            private Builder() {
                super(ConfirmSubscriptionPriceChange.DEFAULT_INSTANCE);
            }
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke method, Object arg0, Object arg1) {
            switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[method.ordinal()]) {
                case 1:
                    return new ConfirmSubscriptionPriceChange();
                case 2:
                    return new Builder(null);
                case 3:
                    return newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0003\u0001Љ\u0000\u0002Љ\u0001\u0003Љ\u0002", new Object[]{"bitField0_", "dialog_", "docid_", "thumbnail_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<ConfirmSubscriptionPriceChange> parser = PARSER;
                    if (parser == null) {
                        synchronized (ConfirmSubscriptionPriceChange.class) {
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
            ConfirmSubscriptionPriceChange confirmSubscriptionPriceChange = new ConfirmSubscriptionPriceChange();
            DEFAULT_INSTANCE = confirmSubscriptionPriceChange;
            GeneratedMessageLite.registerDefaultInstance(ConfirmSubscriptionPriceChange.class, confirmSubscriptionPriceChange);
        }

        public static Parser<ConfirmSubscriptionPriceChange> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }
    }

    /* loaded from: classes2.dex */
    public static final class UpdateSubscriptionInstrument extends GeneratedMessageLite<UpdateSubscriptionInstrument, UpdateSubscriptionInstrument.Builder> implements UpdateSubscriptionInstrumentOrBuilder {
        private static final UpdateSubscriptionInstrument DEFAULT_INSTANCE;
        private static volatile Parser<UpdateSubscriptionInstrument> PARSER;
        private int bitField0_;
        private Common.Docid docid_;
        private byte memoizedIsInitialized = 2;

        private UpdateSubscriptionInstrument() {
        }

        /* loaded from: classes2.dex */
        public static final class Builder extends GeneratedMessageLite.Builder<UpdateSubscriptionInstrument, UpdateSubscriptionInstrument.Builder> implements UpdateSubscriptionInstrumentOrBuilder {
            /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                this();
            }

            private Builder() {
                super(UpdateSubscriptionInstrument.DEFAULT_INSTANCE);
            }
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke method, Object arg0, Object arg1) {
            switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[method.ordinal()]) {
                case 1:
                    return new UpdateSubscriptionInstrument();
                case 2:
                    return new Builder(null);
                case 3:
                    return newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0001\u0001Љ\u0000", new Object[]{"bitField0_", "docid_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<UpdateSubscriptionInstrument> parser = PARSER;
                    if (parser == null) {
                        synchronized (UpdateSubscriptionInstrument.class) {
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
            UpdateSubscriptionInstrument updateSubscriptionInstrument = new UpdateSubscriptionInstrument();
            DEFAULT_INSTANCE = updateSubscriptionInstrument;
            GeneratedMessageLite.registerDefaultInstance(UpdateSubscriptionInstrument.class, updateSubscriptionInstrument);
        }

        public static Parser<UpdateSubscriptionInstrument> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }
    }

    /* loaded from: classes2.dex */
    public static final class SettingsLink extends GeneratedMessageLite<SettingsLink, SettingsLink.Builder> implements SettingsLinkOrBuilder {
        private static final SettingsLink DEFAULT_INSTANCE;
        private static volatile Parser<SettingsLink> PARSER;

        private SettingsLink() {
        }

        /* loaded from: classes2.dex */
        public static final class Builder extends GeneratedMessageLite.Builder<SettingsLink, SettingsLink.Builder> implements SettingsLinkOrBuilder {
            /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                this();
            }

            private Builder() {
                super(SettingsLink.DEFAULT_INSTANCE);
            }
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke method, Object arg0, Object arg1) {
            switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[method.ordinal()]) {
                case 1:
                    return new SettingsLink();
                case 2:
                    return new Builder(null);
                case 3:
                    return newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0000", new Object[0]);
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<SettingsLink> parser = PARSER;
                    if (parser == null) {
                        synchronized (SettingsLink.class) {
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
            SettingsLink settingsLink = new SettingsLink();
            DEFAULT_INSTANCE = settingsLink;
            GeneratedMessageLite.registerDefaultInstance(SettingsLink.class, settingsLink);
        }

        public static Parser<SettingsLink> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }
    }

    /* loaded from: classes2.dex */
    public static final class LoyaltyHome extends GeneratedMessageLite<LoyaltyHome, LoyaltyHome.Builder> implements LoyaltyHomeOrBuilder {
        private static final LoyaltyHome DEFAULT_INSTANCE;
        private static volatile Parser<LoyaltyHome> PARSER;

        private LoyaltyHome() {
        }

        /* loaded from: classes2.dex */
        public static final class Builder extends GeneratedMessageLite.Builder<LoyaltyHome, LoyaltyHome.Builder> implements LoyaltyHomeOrBuilder {
            /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                this();
            }

            private Builder() {
                super(LoyaltyHome.DEFAULT_INSTANCE);
            }
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke method, Object arg0, Object arg1) {
            switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[method.ordinal()]) {
                case 1:
                    return new LoyaltyHome();
                case 2:
                    return new Builder(null);
                case 3:
                    return newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0000", new Object[0]);
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<LoyaltyHome> parser = PARSER;
                    if (parser == null) {
                        synchronized (LoyaltyHome.class) {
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
            LoyaltyHome loyaltyHome = new LoyaltyHome();
            DEFAULT_INSTANCE = loyaltyHome;
            GeneratedMessageLite.registerDefaultInstance(LoyaltyHome.class, loyaltyHome);
        }

        public static Parser<LoyaltyHome> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }
    }

    /* loaded from: classes2.dex */
    public static final class LoyaltyPointsHistory extends GeneratedMessageLite<LoyaltyPointsHistory, LoyaltyPointsHistory.Builder> implements LoyaltyPointsHistoryOrBuilder {
        private static final LoyaltyPointsHistory DEFAULT_INSTANCE;
        private static volatile Parser<LoyaltyPointsHistory> PARSER;

        private LoyaltyPointsHistory() {
        }

        /* loaded from: classes2.dex */
        public static final class Builder extends GeneratedMessageLite.Builder<LoyaltyPointsHistory, LoyaltyPointsHistory.Builder> implements LoyaltyPointsHistoryOrBuilder {
            /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                this();
            }

            private Builder() {
                super(LoyaltyPointsHistory.DEFAULT_INSTANCE);
            }
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke method, Object arg0, Object arg1) {
            switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[method.ordinal()]) {
                case 1:
                    return new LoyaltyPointsHistory();
                case 2:
                    return new Builder(null);
                case 3:
                    return newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0000", null);
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<LoyaltyPointsHistory> parser = PARSER;
                    if (parser == null) {
                        synchronized (LoyaltyPointsHistory.class) {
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
            LoyaltyPointsHistory loyaltyPointsHistory = new LoyaltyPointsHistory();
            DEFAULT_INSTANCE = loyaltyPointsHistory;
            GeneratedMessageLite.registerDefaultInstance(LoyaltyPointsHistory.class, loyaltyPointsHistory);
        }

        public static Parser<LoyaltyPointsHistory> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }
    }

    /* loaded from: classes2.dex */
    public static final class AndroidChurnEligibleDevicesLink extends GeneratedMessageLite<AndroidChurnEligibleDevicesLink, AndroidChurnEligibleDevicesLink.Builder> implements AndroidChurnEligibleDevicesLinkOrBuilder {
        private static final AndroidChurnEligibleDevicesLink DEFAULT_INSTANCE;
        private static volatile Parser<AndroidChurnEligibleDevicesLink> PARSER;

        private AndroidChurnEligibleDevicesLink() {
        }

        /* loaded from: classes2.dex */
        public static final class Builder extends GeneratedMessageLite.Builder<AndroidChurnEligibleDevicesLink, AndroidChurnEligibleDevicesLink.Builder> implements AndroidChurnEligibleDevicesLinkOrBuilder {
            /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                this();
            }

            private Builder() {
                super(AndroidChurnEligibleDevicesLink.DEFAULT_INSTANCE);
            }
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke method, Object arg0, Object arg1) {
            switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[method.ordinal()]) {
                case 1:
                    return new AndroidChurnEligibleDevicesLink();
                case 2:
                    return new Builder(null);
                case 3:
                    return newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0000", new Object[0]);
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<AndroidChurnEligibleDevicesLink> parser = PARSER;
                    if (parser == null) {
                        synchronized (AndroidChurnEligibleDevicesLink.class) {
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
            AndroidChurnEligibleDevicesLink androidChurnEligibleDevicesLink = new AndroidChurnEligibleDevicesLink();
            DEFAULT_INSTANCE = androidChurnEligibleDevicesLink;
            GeneratedMessageLite.registerDefaultInstance(AndroidChurnEligibleDevicesLink.class, androidChurnEligibleDevicesLink);
        }

        public static Parser<AndroidChurnEligibleDevicesLink> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }
    }

    /* loaded from: classes2.dex */
    public static final class LoyaltyRewardPackagePage extends GeneratedMessageLite<LoyaltyRewardPackagePage, LoyaltyRewardPackagePage.Builder> implements LoyaltyRewardPackagePageOrBuilder {
        private static final LoyaltyRewardPackagePage DEFAULT_INSTANCE;
        private static volatile Parser<LoyaltyRewardPackagePage> PARSER;

        private LoyaltyRewardPackagePage() {
        }

        /* loaded from: classes2.dex */
        public static final class Builder extends GeneratedMessageLite.Builder<LoyaltyRewardPackagePage, LoyaltyRewardPackagePage.Builder> implements LoyaltyRewardPackagePageOrBuilder {
            /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                this();
            }

            private Builder() {
                super(LoyaltyRewardPackagePage.DEFAULT_INSTANCE);
            }
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke method, Object arg0, Object arg1) {
            switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[method.ordinal()]) {
                case 1:
                    return new LoyaltyRewardPackagePage();
                case 2:
                    return new Builder(null);
                case 3:
                    return newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0000", new Object[0]);
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<LoyaltyRewardPackagePage> parser = PARSER;
                    if (parser == null) {
                        synchronized (LoyaltyRewardPackagePage.class) {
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
            LoyaltyRewardPackagePage loyaltyRewardPackagePage = new LoyaltyRewardPackagePage();
            DEFAULT_INSTANCE = loyaltyRewardPackagePage;
            GeneratedMessageLite.registerDefaultInstance(LoyaltyRewardPackagePage.class, loyaltyRewardPackagePage);
        }

        public static Parser<LoyaltyRewardPackagePage> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }
    }
}
