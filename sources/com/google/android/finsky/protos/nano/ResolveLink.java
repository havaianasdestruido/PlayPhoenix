package com.google.android.finsky.protos.nano;

import android.support.v4.app.FragmentTransaction;
import android.support.v4.app.NotificationCompat;
import com.google.android.finsky.protos.nano.SearchBehaviorProto;
import com.google.play.gateway.adapter.phonesky.proto.PhoneskyBackend;
import com.google.play.gateway.adapter.phonesky.proto.PhoneskyItemIdWithVariant;
import com.google.play.gateway.adapter.phonesky.proto.PhoneskyLink;
import com.google.protobuf.CodedOutputStream;
import com.google.protobuf.nano.CodedInputByteBufferNano;
import com.google.protobuf.nano.CodedOutputByteBufferNano;
import com.google.protobuf.nano.ExtendableMessageNano;
import com.google.protobuf.nano.WireFormatNano;
import com.google.wireless.android.finsky.dfe.billing.InitiateAcquire;
import com.google.wireless.android.finsky.dfe.billing.InitiateBillingDialogFlow;
import com.google.wireless.android.finsky.dfe.proto2api.PromotionCampaignRewardDetail;
import com.google.wireless.android.finsky.proto2api.Common;
import java.io.IOException;
import java.util.Arrays;

/* loaded from: classes.dex */
public abstract class ResolveLink {

    /* loaded from: classes.dex */
    public static final class ResolvedLink extends ExtendableMessageNano<ResolvedLink> {
        public PhoneskyLink.AdClickPing adClickPing;
        public PhoneskyLink.AddFormOfPaymentLink addFormOfPaymentLink;
        private String allReviewsUrl_;
        public com.google.wireless.android.finsky.dfe.proto2api.ResolveLink.AndroidChurnEligibleDevicesLink androidChurnEligibleDevicesLink;
        private Integer backend_;
        private int bitField0_;
        private String browseUrl_;
        public PromotionCampaignRewardDetail campaignRewardDetail;
        public com.google.wireless.android.finsky.dfe.proto2api.ResolveLink.CancelSubscription cancelSubscription;
        public com.google.wireless.android.finsky.dfe.proto2api.ResolveLink.ConfirmSubscriptionPriceChange confirmSubscriptionPriceChange;
        public ResolvedLink deeplinkUpLink;
        private String detailsUrl_;
        private String directInstallInlineDetailsUrl_;
        public com.google.wireless.android.finsky.dfe.proto2api.ResolveLink.DirectPurchase directPurchase;
        public Common.Docid docid;
        private String entertainmentStoryUrl_;
        public com.google.wireless.android.finsky.dfe.proto2api.ResolveLink.FamilyCreation familyCreation;
        private String familyLibraryUrl_;
        public com.google.wireless.android.finsky.dfe.proto2api.ResolveLink.FamilyManagement familyManagement;
        public com.google.wireless.android.finsky.dfe.proto2api.ResolveLink.FamilyRemoteEscalation familyRemoteEscalation;
        private String homeUrl_;
        public InitiateAcquire initiateAcquire;
        public InitiateBillingDialogFlow initiateBillingDialogFlow;
        private String inlineDetailsUrl_;
        public PhoneskyItemIdWithVariant.ItemIdWithVariant itemIdWithVariant;
        private Integer linkBackend_;
        public com.google.wireless.android.finsky.dfe.proto2api.ResolveLink.LoyaltyHome loyaltyHome;
        public com.google.wireless.android.finsky.dfe.proto2api.ResolveLink.LoyaltyPointsHistory loyaltyPointsHistory;
        public com.google.wireless.android.finsky.dfe.proto2api.ResolveLink.LoyaltyRewardPackagePage loyaltyRewardPackagePage;
        private String loyaltyTiersUrl_;
        private String manageSubscriptionUrl_;
        private String myAccountUrl_;
        public com.google.wireless.android.finsky.dfe.proto2api.ResolveLink.MyAppsLink myAppsLink;
        private String myAppsUrl_;
        private String myReviewsPageUrl_;
        private String orderHistoryPageUrl_;
        private String paymentMethodsPageUrl_;
        private String playPassBenefitsUrl_;
        private String playPassPaywallUrl_;
        public PhoneskyLink.PlayPassPreviewHome playPassPreviewHome;
        private String playPassSetupPageUrl_;
        public com.google.wireless.android.finsky.dfe.proto2api.ResolveLink.PlayPassBenefits playpassBenefits;
        private String query_;
        public com.google.wireless.android.finsky.dfe.proto2api.ResolveLink.ReactivateSubscription reactivateSubscription;
        public com.google.wireless.android.finsky.dfe.proto2api.ResolveLink.RedeemGiftCard redeemGiftCard;
        private String rewardsPageUrl_;
        private int searchBehavior_;
        private String searchUrl_;
        private byte[] serverLogsCookie_;
        public com.google.wireless.android.finsky.dfe.proto2api.ResolveLink.SettingsLink settingsLink;
        private String singleAppLiveOpsUrl_;
        private String subscriptionPriceChangeUrl_;
        private String subscriptionsCenterUrl_;
        private String subscriptionsPageUrl_;
        public com.google.wireless.android.finsky.dfe.proto2api.ResolveLink.UninstallManagerDestination uninstallManagerDestination;
        public com.google.wireless.android.finsky.dfe.proto2api.ResolveLink.UpdateContactEmail updateContactEmail;
        public com.google.wireless.android.finsky.dfe.proto2api.ResolveLink.UpdateSubscriptionInstrument updateSubscriptionInstrument;
        private String updateSubscriptionInstrumentUrl_;
        public PhoneskyLink.VideoCriticReviewsLink videoCriticReviewsLink;
        private String wishlistUrl_;

        public ResolvedLink() {
            clear();
        }

        public ResolvedLink clear() {
            this.bitField0_ = 0;
            this.detailsUrl_ = "";
            this.inlineDetailsUrl_ = "";
            this.browseUrl_ = "";
            this.searchUrl_ = "";
            this.wishlistUrl_ = "";
            this.myAccountUrl_ = "";
            this.paymentMethodsPageUrl_ = "";
            this.addFormOfPaymentLink = null;
            this.orderHistoryPageUrl_ = "";
            this.rewardsPageUrl_ = "";
            this.subscriptionsPageUrl_ = "";
            this.updateSubscriptionInstrumentUrl_ = "";
            this.subscriptionPriceChangeUrl_ = "";
            this.directPurchase = null;
            this.homeUrl_ = "";
            this.redeemGiftCard = null;
            this.entertainmentStoryUrl_ = "";
            this.familyCreation = null;
            this.familyManagement = null;
            this.familyRemoteEscalation = null;
            this.playpassBenefits = null;
            this.updateContactEmail = null;
            this.familyLibraryUrl_ = "";
            this.playPassBenefitsUrl_ = "";
            this.deeplinkUpLink = null;
            this.uninstallManagerDestination = null;
            this.myAppsLink = null;
            this.myAppsUrl_ = "";
            this.subscriptionsCenterUrl_ = "";
            this.reactivateSubscription = null;
            this.cancelSubscription = null;
            this.confirmSubscriptionPriceChange = null;
            this.directInstallInlineDetailsUrl_ = "";
            this.updateSubscriptionInstrument = null;
            this.manageSubscriptionUrl_ = "";
            this.settingsLink = null;
            this.loyaltyHome = null;
            this.loyaltyTiersUrl_ = "";
            this.initiateAcquire = null;
            this.initiateBillingDialogFlow = null;
            this.androidChurnEligibleDevicesLink = null;
            this.loyaltyPointsHistory = null;
            this.allReviewsUrl_ = "";
            this.singleAppLiveOpsUrl_ = "";
            this.campaignRewardDetail = null;
            this.playPassPaywallUrl_ = "";
            this.playPassSetupPageUrl_ = "";
            this.loyaltyRewardPackagePage = null;
            this.myReviewsPageUrl_ = "";
            this.videoCriticReviewsLink = null;
            this.docid = null;
            this.serverLogsCookie_ = WireFormatNano.EMPTY_BYTES;
            this.backend_ = Common.Backend.Id.MULTI_CONTAINER == null ? null : Integer.valueOf(Common.Backend.Id.MULTI_CONTAINER.getNumber());
            this.linkBackend_ = PhoneskyBackend.Backend.UNKNOWN_BACKEND == null ? null : Integer.valueOf(PhoneskyBackend.Backend.UNKNOWN_BACKEND.getNumber());
            this.query_ = "";
            this.searchBehavior_ = 0;
            this.itemIdWithVariant = null;
            this.playPassPreviewHome = null;
            this.adClickPing = null;
            this.unknownFieldData = null;
            this.cachedSize = -1;
            return this;
        }

        public boolean equals(Object o) {
            if (o == this) {
                return true;
            }
            if (o instanceof ResolvedLink) {
                ResolvedLink resolvedLink = (ResolvedLink) o;
                if ((this.bitField0_ & 1) == (resolvedLink.bitField0_ & 1) && this.detailsUrl_.equals(resolvedLink.detailsUrl_) && (this.bitField0_ & 2) == (resolvedLink.bitField0_ & 2) && this.inlineDetailsUrl_.equals(resolvedLink.inlineDetailsUrl_) && (this.bitField0_ & 4) == (resolvedLink.bitField0_ & 4) && this.browseUrl_.equals(resolvedLink.browseUrl_) && (this.bitField0_ & 8) == (resolvedLink.bitField0_ & 8) && this.searchUrl_.equals(resolvedLink.searchUrl_) && (this.bitField0_ & 16) == (resolvedLink.bitField0_ & 16) && this.wishlistUrl_.equals(resolvedLink.wishlistUrl_) && (this.bitField0_ & 32) == (resolvedLink.bitField0_ & 32) && this.myAccountUrl_.equals(resolvedLink.myAccountUrl_) && (this.bitField0_ & 64) == (resolvedLink.bitField0_ & 64) && this.paymentMethodsPageUrl_.equals(resolvedLink.paymentMethodsPageUrl_)) {
                    PhoneskyLink.AddFormOfPaymentLink addFormOfPaymentLink = this.addFormOfPaymentLink;
                    if (addFormOfPaymentLink == null) {
                        if (resolvedLink.addFormOfPaymentLink != null) {
                            return false;
                        }
                    } else if (!addFormOfPaymentLink.equals(resolvedLink.addFormOfPaymentLink)) {
                        return false;
                    }
                    if ((this.bitField0_ & 128) == (resolvedLink.bitField0_ & 128) && this.orderHistoryPageUrl_.equals(resolvedLink.orderHistoryPageUrl_) && (this.bitField0_ & 256) == (resolvedLink.bitField0_ & 256) && this.rewardsPageUrl_.equals(resolvedLink.rewardsPageUrl_) && (this.bitField0_ & NotificationCompat.FLAG_GROUP_SUMMARY) == (resolvedLink.bitField0_ & NotificationCompat.FLAG_GROUP_SUMMARY) && this.subscriptionsPageUrl_.equals(resolvedLink.subscriptionsPageUrl_) && (this.bitField0_ & 1024) == (resolvedLink.bitField0_ & 1024) && this.updateSubscriptionInstrumentUrl_.equals(resolvedLink.updateSubscriptionInstrumentUrl_) && (this.bitField0_ & 2048) == (resolvedLink.bitField0_ & 2048) && this.subscriptionPriceChangeUrl_.equals(resolvedLink.subscriptionPriceChangeUrl_)) {
                        com.google.wireless.android.finsky.dfe.proto2api.ResolveLink.DirectPurchase directPurchase = this.directPurchase;
                        if (directPurchase == null) {
                            if (resolvedLink.directPurchase != null) {
                                return false;
                            }
                        } else if (!directPurchase.equals(resolvedLink.directPurchase)) {
                            return false;
                        }
                        if ((this.bitField0_ & 4096) == (resolvedLink.bitField0_ & 4096) && this.homeUrl_.equals(resolvedLink.homeUrl_)) {
                            com.google.wireless.android.finsky.dfe.proto2api.ResolveLink.RedeemGiftCard redeemGiftCard = this.redeemGiftCard;
                            if (redeemGiftCard == null) {
                                if (resolvedLink.redeemGiftCard != null) {
                                    return false;
                                }
                            } else if (!redeemGiftCard.equals(resolvedLink.redeemGiftCard)) {
                                return false;
                            }
                            if ((this.bitField0_ & FragmentTransaction.TRANSIT_EXIT_MASK) == (resolvedLink.bitField0_ & FragmentTransaction.TRANSIT_EXIT_MASK) && this.entertainmentStoryUrl_.equals(resolvedLink.entertainmentStoryUrl_)) {
                                com.google.wireless.android.finsky.dfe.proto2api.ResolveLink.FamilyCreation familyCreation = this.familyCreation;
                                if (familyCreation == null) {
                                    if (resolvedLink.familyCreation != null) {
                                        return false;
                                    }
                                } else if (!familyCreation.equals(resolvedLink.familyCreation)) {
                                    return false;
                                }
                                com.google.wireless.android.finsky.dfe.proto2api.ResolveLink.FamilyManagement familyManagement = this.familyManagement;
                                if (familyManagement == null) {
                                    if (resolvedLink.familyManagement != null) {
                                        return false;
                                    }
                                } else if (!familyManagement.equals(resolvedLink.familyManagement)) {
                                    return false;
                                }
                                com.google.wireless.android.finsky.dfe.proto2api.ResolveLink.FamilyRemoteEscalation familyRemoteEscalation = this.familyRemoteEscalation;
                                if (familyRemoteEscalation == null) {
                                    if (resolvedLink.familyRemoteEscalation != null) {
                                        return false;
                                    }
                                } else if (!familyRemoteEscalation.equals(resolvedLink.familyRemoteEscalation)) {
                                    return false;
                                }
                                com.google.wireless.android.finsky.dfe.proto2api.ResolveLink.PlayPassBenefits playPassBenefits = this.playpassBenefits;
                                if (playPassBenefits == null) {
                                    if (resolvedLink.playpassBenefits != null) {
                                        return false;
                                    }
                                } else if (!playPassBenefits.equals(resolvedLink.playpassBenefits)) {
                                    return false;
                                }
                                com.google.wireless.android.finsky.dfe.proto2api.ResolveLink.UpdateContactEmail updateContactEmail = this.updateContactEmail;
                                if (updateContactEmail == null) {
                                    if (resolvedLink.updateContactEmail != null) {
                                        return false;
                                    }
                                } else if (!updateContactEmail.equals(resolvedLink.updateContactEmail)) {
                                    return false;
                                }
                                if ((this.bitField0_ & 16384) == (resolvedLink.bitField0_ & 16384) && this.familyLibraryUrl_.equals(resolvedLink.familyLibraryUrl_) && (this.bitField0_ & 32768) == (32768 & resolvedLink.bitField0_) && this.playPassBenefitsUrl_.equals(resolvedLink.playPassBenefitsUrl_)) {
                                    ResolvedLink resolvedLink2 = this.deeplinkUpLink;
                                    if (resolvedLink2 == null) {
                                        if (resolvedLink.deeplinkUpLink != null) {
                                            return false;
                                        }
                                    } else if (!resolvedLink2.equals(resolvedLink.deeplinkUpLink)) {
                                        return false;
                                    }
                                    com.google.wireless.android.finsky.dfe.proto2api.ResolveLink.UninstallManagerDestination uninstallManagerDestination = this.uninstallManagerDestination;
                                    if (uninstallManagerDestination == null) {
                                        if (resolvedLink.uninstallManagerDestination != null) {
                                            return false;
                                        }
                                    } else if (!uninstallManagerDestination.equals(resolvedLink.uninstallManagerDestination)) {
                                        return false;
                                    }
                                    com.google.wireless.android.finsky.dfe.proto2api.ResolveLink.MyAppsLink myAppsLink = this.myAppsLink;
                                    if (myAppsLink == null) {
                                        if (resolvedLink.myAppsLink != null) {
                                            return false;
                                        }
                                    } else if (!myAppsLink.equals(resolvedLink.myAppsLink)) {
                                        return false;
                                    }
                                    if ((this.bitField0_ & 65536) == (65536 & resolvedLink.bitField0_) && this.myAppsUrl_.equals(resolvedLink.myAppsUrl_) && (this.bitField0_ & 131072) == (131072 & resolvedLink.bitField0_) && this.subscriptionsCenterUrl_.equals(resolvedLink.subscriptionsCenterUrl_)) {
                                        com.google.wireless.android.finsky.dfe.proto2api.ResolveLink.ReactivateSubscription reactivateSubscription = this.reactivateSubscription;
                                        if (reactivateSubscription == null) {
                                            if (resolvedLink.reactivateSubscription != null) {
                                                return false;
                                            }
                                        } else if (!reactivateSubscription.equals(resolvedLink.reactivateSubscription)) {
                                            return false;
                                        }
                                        com.google.wireless.android.finsky.dfe.proto2api.ResolveLink.CancelSubscription cancelSubscription = this.cancelSubscription;
                                        if (cancelSubscription == null) {
                                            if (resolvedLink.cancelSubscription != null) {
                                                return false;
                                            }
                                        } else if (!cancelSubscription.equals(resolvedLink.cancelSubscription)) {
                                            return false;
                                        }
                                        com.google.wireless.android.finsky.dfe.proto2api.ResolveLink.ConfirmSubscriptionPriceChange confirmSubscriptionPriceChange = this.confirmSubscriptionPriceChange;
                                        if (confirmSubscriptionPriceChange == null) {
                                            if (resolvedLink.confirmSubscriptionPriceChange != null) {
                                                return false;
                                            }
                                        } else if (!confirmSubscriptionPriceChange.equals(resolvedLink.confirmSubscriptionPriceChange)) {
                                            return false;
                                        }
                                        if ((this.bitField0_ & 262144) == (262144 & resolvedLink.bitField0_) && this.directInstallInlineDetailsUrl_.equals(resolvedLink.directInstallInlineDetailsUrl_)) {
                                            com.google.wireless.android.finsky.dfe.proto2api.ResolveLink.UpdateSubscriptionInstrument updateSubscriptionInstrument = this.updateSubscriptionInstrument;
                                            if (updateSubscriptionInstrument == null) {
                                                if (resolvedLink.updateSubscriptionInstrument != null) {
                                                    return false;
                                                }
                                            } else if (!updateSubscriptionInstrument.equals(resolvedLink.updateSubscriptionInstrument)) {
                                                return false;
                                            }
                                            if ((this.bitField0_ & 524288) == (524288 & resolvedLink.bitField0_) && this.manageSubscriptionUrl_.equals(resolvedLink.manageSubscriptionUrl_)) {
                                                com.google.wireless.android.finsky.dfe.proto2api.ResolveLink.SettingsLink settingsLink = this.settingsLink;
                                                if (settingsLink == null) {
                                                    if (resolvedLink.settingsLink != null) {
                                                        return false;
                                                    }
                                                } else if (!settingsLink.equals(resolvedLink.settingsLink)) {
                                                    return false;
                                                }
                                                com.google.wireless.android.finsky.dfe.proto2api.ResolveLink.LoyaltyHome loyaltyHome = this.loyaltyHome;
                                                if (loyaltyHome == null) {
                                                    if (resolvedLink.loyaltyHome != null) {
                                                        return false;
                                                    }
                                                } else if (!loyaltyHome.equals(resolvedLink.loyaltyHome)) {
                                                    return false;
                                                }
                                                if ((this.bitField0_ & 1048576) == (1048576 & resolvedLink.bitField0_) && this.loyaltyTiersUrl_.equals(resolvedLink.loyaltyTiersUrl_)) {
                                                    InitiateAcquire initiateAcquire = this.initiateAcquire;
                                                    if (initiateAcquire == null) {
                                                        if (resolvedLink.initiateAcquire != null) {
                                                            return false;
                                                        }
                                                    } else if (!initiateAcquire.equals(resolvedLink.initiateAcquire)) {
                                                        return false;
                                                    }
                                                    InitiateBillingDialogFlow initiateBillingDialogFlow = this.initiateBillingDialogFlow;
                                                    if (initiateBillingDialogFlow == null) {
                                                        if (resolvedLink.initiateBillingDialogFlow != null) {
                                                            return false;
                                                        }
                                                    } else if (!initiateBillingDialogFlow.equals(resolvedLink.initiateBillingDialogFlow)) {
                                                        return false;
                                                    }
                                                    com.google.wireless.android.finsky.dfe.proto2api.ResolveLink.AndroidChurnEligibleDevicesLink androidChurnEligibleDevicesLink = this.androidChurnEligibleDevicesLink;
                                                    if (androidChurnEligibleDevicesLink == null) {
                                                        if (resolvedLink.androidChurnEligibleDevicesLink != null) {
                                                            return false;
                                                        }
                                                    } else if (!androidChurnEligibleDevicesLink.equals(resolvedLink.androidChurnEligibleDevicesLink)) {
                                                        return false;
                                                    }
                                                    com.google.wireless.android.finsky.dfe.proto2api.ResolveLink.LoyaltyPointsHistory loyaltyPointsHistory = this.loyaltyPointsHistory;
                                                    if (loyaltyPointsHistory == null) {
                                                        if (resolvedLink.loyaltyPointsHistory != null) {
                                                            return false;
                                                        }
                                                    } else if (!loyaltyPointsHistory.equals(resolvedLink.loyaltyPointsHistory)) {
                                                        return false;
                                                    }
                                                    if ((this.bitField0_ & 2097152) == (resolvedLink.bitField0_ & 2097152) && this.allReviewsUrl_.equals(resolvedLink.allReviewsUrl_) && (this.bitField0_ & 4194304) == (resolvedLink.bitField0_ & 4194304) && this.singleAppLiveOpsUrl_.equals(resolvedLink.singleAppLiveOpsUrl_)) {
                                                        PromotionCampaignRewardDetail promotionCampaignRewardDetail = this.campaignRewardDetail;
                                                        if (promotionCampaignRewardDetail == null) {
                                                            if (resolvedLink.campaignRewardDetail != null) {
                                                                return false;
                                                            }
                                                        } else if (!promotionCampaignRewardDetail.equals(resolvedLink.campaignRewardDetail)) {
                                                            return false;
                                                        }
                                                        if ((this.bitField0_ & 8388608) == (resolvedLink.bitField0_ & 8388608) && this.playPassPaywallUrl_.equals(resolvedLink.playPassPaywallUrl_) && (this.bitField0_ & 16777216) == (resolvedLink.bitField0_ & 16777216) && this.playPassSetupPageUrl_.equals(resolvedLink.playPassSetupPageUrl_)) {
                                                            com.google.wireless.android.finsky.dfe.proto2api.ResolveLink.LoyaltyRewardPackagePage loyaltyRewardPackagePage = this.loyaltyRewardPackagePage;
                                                            if (loyaltyRewardPackagePage == null) {
                                                                if (resolvedLink.loyaltyRewardPackagePage != null) {
                                                                    return false;
                                                                }
                                                            } else if (!loyaltyRewardPackagePage.equals(resolvedLink.loyaltyRewardPackagePage)) {
                                                                return false;
                                                            }
                                                            if ((this.bitField0_ & 33554432) == (resolvedLink.bitField0_ & 33554432) && this.myReviewsPageUrl_.equals(resolvedLink.myReviewsPageUrl_)) {
                                                                PhoneskyLink.VideoCriticReviewsLink videoCriticReviewsLink = this.videoCriticReviewsLink;
                                                                if (videoCriticReviewsLink == null) {
                                                                    if (resolvedLink.videoCriticReviewsLink != null) {
                                                                        return false;
                                                                    }
                                                                } else if (!videoCriticReviewsLink.equals(resolvedLink.videoCriticReviewsLink)) {
                                                                    return false;
                                                                }
                                                                Common.Docid docid = this.docid;
                                                                if (docid == null) {
                                                                    if (resolvedLink.docid != null) {
                                                                        return false;
                                                                    }
                                                                } else if (!docid.equals(resolvedLink.docid)) {
                                                                    return false;
                                                                }
                                                                if ((this.bitField0_ & 67108864) == (resolvedLink.bitField0_ & 67108864) && Arrays.equals(this.serverLogsCookie_, resolvedLink.serverLogsCookie_)) {
                                                                    int i = this.bitField0_;
                                                                    int i2 = 134217728 & i;
                                                                    int i3 = resolvedLink.bitField0_;
                                                                    if (i2 == (134217728 & i3) && this.backend_ == resolvedLink.backend_ && (268435456 & i) == (268435456 & i3) && this.linkBackend_ == resolvedLink.linkBackend_ && (i & 536870912) == (536870912 & i3) && this.query_.equals(resolvedLink.query_) && (this.bitField0_ & 1073741824) == (resolvedLink.bitField0_ & 1073741824) && this.searchBehavior_ == resolvedLink.searchBehavior_) {
                                                                        PhoneskyItemIdWithVariant.ItemIdWithVariant itemIdWithVariant = this.itemIdWithVariant;
                                                                        if (itemIdWithVariant == null) {
                                                                            if (resolvedLink.itemIdWithVariant != null) {
                                                                                return false;
                                                                            }
                                                                        } else if (!itemIdWithVariant.equals(resolvedLink.itemIdWithVariant)) {
                                                                            return false;
                                                                        }
                                                                        PhoneskyLink.PlayPassPreviewHome playPassPreviewHome = this.playPassPreviewHome;
                                                                        if (playPassPreviewHome == null) {
                                                                            if (resolvedLink.playPassPreviewHome != null) {
                                                                                return false;
                                                                            }
                                                                        } else if (!playPassPreviewHome.equals(resolvedLink.playPassPreviewHome)) {
                                                                            return false;
                                                                        }
                                                                        PhoneskyLink.AdClickPing adClickPing = this.adClickPing;
                                                                        if (adClickPing == null) {
                                                                            if (resolvedLink.adClickPing != null) {
                                                                                return false;
                                                                            }
                                                                        } else if (!adClickPing.equals(resolvedLink.adClickPing)) {
                                                                            return false;
                                                                        }
                                                                        if (this.unknownFieldData == null || this.unknownFieldData.isEmpty()) {
                                                                            return resolvedLink.unknownFieldData == null || resolvedLink.unknownFieldData.isEmpty();
                                                                        }
                                                                        return this.unknownFieldData.equals(resolvedLink.unknownFieldData);
                                                                    }
                                                                    return false;
                                                                }
                                                                return false;
                                                            }
                                                            return false;
                                                        }
                                                        return false;
                                                    }
                                                    return false;
                                                }
                                                return false;
                                            }
                                            return false;
                                        }
                                        return false;
                                    }
                                    return false;
                                }
                                return false;
                            }
                            return false;
                        }
                        return false;
                    }
                    return false;
                }
                return false;
            }
            return false;
        }

        public int hashCode() {
            int hashCode = ((((((((((((((527 + getClass().getName().hashCode()) * 31) + this.detailsUrl_.hashCode()) * 31) + this.inlineDetailsUrl_.hashCode()) * 31) + this.browseUrl_.hashCode()) * 31) + this.searchUrl_.hashCode()) * 31) + this.wishlistUrl_.hashCode()) * 31) + this.myAccountUrl_.hashCode()) * 31) + this.paymentMethodsPageUrl_.hashCode();
            PhoneskyLink.AddFormOfPaymentLink addFormOfPaymentLink = this.addFormOfPaymentLink;
            int i = 0;
            int hashCode2 = (((((((((((hashCode * 31) + (addFormOfPaymentLink == null ? 0 : addFormOfPaymentLink.hashCode())) * 31) + this.orderHistoryPageUrl_.hashCode()) * 31) + this.rewardsPageUrl_.hashCode()) * 31) + this.subscriptionsPageUrl_.hashCode()) * 31) + this.updateSubscriptionInstrumentUrl_.hashCode()) * 31) + this.subscriptionPriceChangeUrl_.hashCode();
            com.google.wireless.android.finsky.dfe.proto2api.ResolveLink.DirectPurchase directPurchase = this.directPurchase;
            int hashCode3 = (((hashCode2 * 31) + (directPurchase == null ? 0 : directPurchase.hashCode())) * 31) + this.homeUrl_.hashCode();
            com.google.wireless.android.finsky.dfe.proto2api.ResolveLink.RedeemGiftCard redeemGiftCard = this.redeemGiftCard;
            int hashCode4 = (((hashCode3 * 31) + (redeemGiftCard == null ? 0 : redeemGiftCard.hashCode())) * 31) + this.entertainmentStoryUrl_.hashCode();
            com.google.wireless.android.finsky.dfe.proto2api.ResolveLink.FamilyCreation familyCreation = this.familyCreation;
            int hashCode5 = (hashCode4 * 31) + (familyCreation == null ? 0 : familyCreation.hashCode());
            com.google.wireless.android.finsky.dfe.proto2api.ResolveLink.FamilyManagement familyManagement = this.familyManagement;
            int hashCode6 = (hashCode5 * 31) + (familyManagement == null ? 0 : familyManagement.hashCode());
            com.google.wireless.android.finsky.dfe.proto2api.ResolveLink.FamilyRemoteEscalation familyRemoteEscalation = this.familyRemoteEscalation;
            int hashCode7 = (hashCode6 * 31) + (familyRemoteEscalation == null ? 0 : familyRemoteEscalation.hashCode());
            com.google.wireless.android.finsky.dfe.proto2api.ResolveLink.PlayPassBenefits playPassBenefits = this.playpassBenefits;
            int hashCode8 = (hashCode7 * 31) + (playPassBenefits == null ? 0 : playPassBenefits.hashCode());
            com.google.wireless.android.finsky.dfe.proto2api.ResolveLink.UpdateContactEmail updateContactEmail = this.updateContactEmail;
            int hashCode9 = (((((hashCode8 * 31) + (updateContactEmail == null ? 0 : updateContactEmail.hashCode())) * 31) + this.familyLibraryUrl_.hashCode()) * 31) + this.playPassBenefitsUrl_.hashCode();
            ResolvedLink resolvedLink = this.deeplinkUpLink;
            int hashCode10 = (hashCode9 * 31) + (resolvedLink == null ? 0 : resolvedLink.hashCode());
            com.google.wireless.android.finsky.dfe.proto2api.ResolveLink.UninstallManagerDestination uninstallManagerDestination = this.uninstallManagerDestination;
            int hashCode11 = (hashCode10 * 31) + (uninstallManagerDestination == null ? 0 : uninstallManagerDestination.hashCode());
            com.google.wireless.android.finsky.dfe.proto2api.ResolveLink.MyAppsLink myAppsLink = this.myAppsLink;
            int hashCode12 = (((((hashCode11 * 31) + (myAppsLink == null ? 0 : myAppsLink.hashCode())) * 31) + this.myAppsUrl_.hashCode()) * 31) + this.subscriptionsCenterUrl_.hashCode();
            com.google.wireless.android.finsky.dfe.proto2api.ResolveLink.ReactivateSubscription reactivateSubscription = this.reactivateSubscription;
            int hashCode13 = (hashCode12 * 31) + (reactivateSubscription == null ? 0 : reactivateSubscription.hashCode());
            com.google.wireless.android.finsky.dfe.proto2api.ResolveLink.CancelSubscription cancelSubscription = this.cancelSubscription;
            int hashCode14 = (hashCode13 * 31) + (cancelSubscription == null ? 0 : cancelSubscription.hashCode());
            com.google.wireless.android.finsky.dfe.proto2api.ResolveLink.ConfirmSubscriptionPriceChange confirmSubscriptionPriceChange = this.confirmSubscriptionPriceChange;
            int hashCode15 = (((hashCode14 * 31) + (confirmSubscriptionPriceChange == null ? 0 : confirmSubscriptionPriceChange.hashCode())) * 31) + this.directInstallInlineDetailsUrl_.hashCode();
            com.google.wireless.android.finsky.dfe.proto2api.ResolveLink.UpdateSubscriptionInstrument updateSubscriptionInstrument = this.updateSubscriptionInstrument;
            int hashCode16 = (((hashCode15 * 31) + (updateSubscriptionInstrument == null ? 0 : updateSubscriptionInstrument.hashCode())) * 31) + this.manageSubscriptionUrl_.hashCode();
            com.google.wireless.android.finsky.dfe.proto2api.ResolveLink.SettingsLink settingsLink = this.settingsLink;
            int hashCode17 = (hashCode16 * 31) + (settingsLink == null ? 0 : settingsLink.hashCode());
            com.google.wireless.android.finsky.dfe.proto2api.ResolveLink.LoyaltyHome loyaltyHome = this.loyaltyHome;
            int hashCode18 = (((hashCode17 * 31) + (loyaltyHome == null ? 0 : loyaltyHome.hashCode())) * 31) + this.loyaltyTiersUrl_.hashCode();
            InitiateAcquire initiateAcquire = this.initiateAcquire;
            int hashCode19 = (hashCode18 * 31) + (initiateAcquire == null ? 0 : initiateAcquire.hashCode());
            InitiateBillingDialogFlow initiateBillingDialogFlow = this.initiateBillingDialogFlow;
            int hashCode20 = (hashCode19 * 31) + (initiateBillingDialogFlow == null ? 0 : initiateBillingDialogFlow.hashCode());
            com.google.wireless.android.finsky.dfe.proto2api.ResolveLink.AndroidChurnEligibleDevicesLink androidChurnEligibleDevicesLink = this.androidChurnEligibleDevicesLink;
            int hashCode21 = (hashCode20 * 31) + (androidChurnEligibleDevicesLink == null ? 0 : androidChurnEligibleDevicesLink.hashCode());
            com.google.wireless.android.finsky.dfe.proto2api.ResolveLink.LoyaltyPointsHistory loyaltyPointsHistory = this.loyaltyPointsHistory;
            int hashCode22 = (((((hashCode21 * 31) + (loyaltyPointsHistory == null ? 0 : loyaltyPointsHistory.hashCode())) * 31) + this.allReviewsUrl_.hashCode()) * 31) + this.singleAppLiveOpsUrl_.hashCode();
            PromotionCampaignRewardDetail promotionCampaignRewardDetail = this.campaignRewardDetail;
            int hashCode23 = (((((hashCode22 * 31) + (promotionCampaignRewardDetail == null ? 0 : promotionCampaignRewardDetail.hashCode())) * 31) + this.playPassPaywallUrl_.hashCode()) * 31) + this.playPassSetupPageUrl_.hashCode();
            com.google.wireless.android.finsky.dfe.proto2api.ResolveLink.LoyaltyRewardPackagePage loyaltyRewardPackagePage = this.loyaltyRewardPackagePage;
            int hashCode24 = (((hashCode23 * 31) + (loyaltyRewardPackagePage == null ? 0 : loyaltyRewardPackagePage.hashCode())) * 31) + this.myReviewsPageUrl_.hashCode();
            PhoneskyLink.VideoCriticReviewsLink videoCriticReviewsLink = this.videoCriticReviewsLink;
            int hashCode25 = (hashCode24 * 31) + (videoCriticReviewsLink == null ? 0 : videoCriticReviewsLink.hashCode());
            Common.Docid docid = this.docid;
            int hashCode26 = (((hashCode25 * 31) + (docid == null ? 0 : docid.hashCode())) * 31) + Arrays.hashCode(this.serverLogsCookie_);
            Integer num = this.backend_;
            if (num != null) {
                hashCode26 = (hashCode26 * 31) + num.intValue();
            }
            Integer num2 = this.linkBackend_;
            if (num2 != null) {
                hashCode26 = (hashCode26 * 31) + num2.intValue();
            }
            int hashCode27 = (((hashCode26 * 31) + this.query_.hashCode()) * 31) + this.searchBehavior_;
            PhoneskyItemIdWithVariant.ItemIdWithVariant itemIdWithVariant = this.itemIdWithVariant;
            int hashCode28 = (hashCode27 * 31) + (itemIdWithVariant == null ? 0 : itemIdWithVariant.hashCode());
            PhoneskyLink.PlayPassPreviewHome playPassPreviewHome = this.playPassPreviewHome;
            int hashCode29 = (hashCode28 * 31) + (playPassPreviewHome == null ? 0 : playPassPreviewHome.hashCode());
            PhoneskyLink.AdClickPing adClickPing = this.adClickPing;
            int hashCode30 = ((hashCode29 * 31) + (adClickPing == null ? 0 : adClickPing.hashCode())) * 31;
            if (this.unknownFieldData != null && !this.unknownFieldData.isEmpty()) {
                i = this.unknownFieldData.hashCode();
            }
            return hashCode30 + i;
        }

        @Override // com.google.protobuf.nano.ExtendableMessageNano, com.google.protobuf.nano.MessageNano
        public void writeTo(CodedOutputByteBufferNano output) throws IOException {
            Integer num;
            Integer num2;
            if ((this.bitField0_ & 1) != 0) {
                output.writeString(1, this.detailsUrl_);
            }
            if ((this.bitField0_ & 4) != 0) {
                output.writeString(2, this.browseUrl_);
            }
            if ((this.bitField0_ & 8) != 0) {
                output.writeString(3, this.searchUrl_);
            }
            com.google.wireless.android.finsky.dfe.proto2api.ResolveLink.DirectPurchase directPurchase = this.directPurchase;
            if (directPurchase != null) {
                output.writeMessageLite(4, directPurchase);
            }
            if ((this.bitField0_ & 4096) != 0) {
                output.writeString(5, this.homeUrl_);
            }
            com.google.wireless.android.finsky.dfe.proto2api.ResolveLink.RedeemGiftCard redeemGiftCard = this.redeemGiftCard;
            if (redeemGiftCard != null) {
                output.writeMessageLite(6, redeemGiftCard);
            }
            if ((this.bitField0_ & 67108864) != 0) {
                output.writeBytes(7, this.serverLogsCookie_);
            }
            Common.Docid docid = this.docid;
            if (docid != null) {
                output.writeMessageLite(8, docid);
            }
            if ((this.bitField0_ & 16) != 0) {
                output.writeString(9, this.wishlistUrl_);
            }
            if ((this.bitField0_ & 134217728) != 0 && (num2 = this.backend_) != null) {
                output.writeInt32(10, num2.intValue());
            }
            if ((this.bitField0_ & 536870912) != 0) {
                output.writeString(11, this.query_);
            }
            if ((this.bitField0_ & 32) != 0) {
                output.writeString(12, this.myAccountUrl_);
            }
            if ((this.bitField0_ & 2) != 0) {
                output.writeString(15, this.inlineDetailsUrl_);
            }
            if ((this.bitField0_ & 64) != 0) {
                output.writeString(16, this.paymentMethodsPageUrl_);
            }
            if ((this.bitField0_ & 128) != 0) {
                output.writeString(17, this.orderHistoryPageUrl_);
            }
            if ((this.bitField0_ & 256) != 0) {
                output.writeString(18, this.rewardsPageUrl_);
            }
            if ((this.bitField0_ & NotificationCompat.FLAG_GROUP_SUMMARY) != 0) {
                output.writeString(19, this.subscriptionsPageUrl_);
            }
            if ((this.bitField0_ & 1024) != 0) {
                output.writeString(20, this.updateSubscriptionInstrumentUrl_);
            }
            if ((this.bitField0_ & FragmentTransaction.TRANSIT_EXIT_MASK) != 0) {
                output.writeString(21, this.entertainmentStoryUrl_);
            }
            com.google.wireless.android.finsky.dfe.proto2api.ResolveLink.FamilyCreation familyCreation = this.familyCreation;
            if (familyCreation != null) {
                output.writeMessageLite(22, familyCreation);
            }
            com.google.wireless.android.finsky.dfe.proto2api.ResolveLink.FamilyManagement familyManagement = this.familyManagement;
            if (familyManagement != null) {
                output.writeMessageLite(23, familyManagement);
            }
            com.google.wireless.android.finsky.dfe.proto2api.ResolveLink.FamilyRemoteEscalation familyRemoteEscalation = this.familyRemoteEscalation;
            if (familyRemoteEscalation != null) {
                output.writeMessageLite(24, familyRemoteEscalation);
            }
            com.google.wireless.android.finsky.dfe.proto2api.ResolveLink.PlayPassBenefits playPassBenefits = this.playpassBenefits;
            if (playPassBenefits != null) {
                output.writeMessageLite(26, playPassBenefits);
            }
            com.google.wireless.android.finsky.dfe.proto2api.ResolveLink.UpdateContactEmail updateContactEmail = this.updateContactEmail;
            if (updateContactEmail != null) {
                output.writeMessageLite(28, updateContactEmail);
            }
            if ((this.bitField0_ & 16384) != 0) {
                output.writeString(29, this.familyLibraryUrl_);
            }
            if ((this.bitField0_ & 32768) != 0) {
                output.writeString(30, this.playPassBenefitsUrl_);
            }
            if ((this.bitField0_ & 1073741824) != 0) {
                output.writeInt32(31, this.searchBehavior_);
            }
            ResolvedLink resolvedLink = this.deeplinkUpLink;
            if (resolvedLink != null) {
                output.writeMessage(32, resolvedLink);
            }
            com.google.wireless.android.finsky.dfe.proto2api.ResolveLink.UninstallManagerDestination uninstallManagerDestination = this.uninstallManagerDestination;
            if (uninstallManagerDestination != null) {
                output.writeMessageLite(33, uninstallManagerDestination);
            }
            if ((this.bitField0_ & 2048) != 0) {
                output.writeString(34, this.subscriptionPriceChangeUrl_);
            }
            com.google.wireless.android.finsky.dfe.proto2api.ResolveLink.MyAppsLink myAppsLink = this.myAppsLink;
            if (myAppsLink != null) {
                output.writeMessageLite(35, myAppsLink);
            }
            if ((this.bitField0_ & 65536) != 0) {
                output.writeString(36, this.myAppsUrl_);
            }
            if ((this.bitField0_ & 131072) != 0) {
                output.writeString(37, this.subscriptionsCenterUrl_);
            }
            com.google.wireless.android.finsky.dfe.proto2api.ResolveLink.ReactivateSubscription reactivateSubscription = this.reactivateSubscription;
            if (reactivateSubscription != null) {
                output.writeMessageLite(38, reactivateSubscription);
            }
            com.google.wireless.android.finsky.dfe.proto2api.ResolveLink.CancelSubscription cancelSubscription = this.cancelSubscription;
            if (cancelSubscription != null) {
                output.writeMessageLite(39, cancelSubscription);
            }
            com.google.wireless.android.finsky.dfe.proto2api.ResolveLink.ConfirmSubscriptionPriceChange confirmSubscriptionPriceChange = this.confirmSubscriptionPriceChange;
            if (confirmSubscriptionPriceChange != null) {
                output.writeMessageLite(40, confirmSubscriptionPriceChange);
            }
            if ((this.bitField0_ & 262144) != 0) {
                output.writeString(41, this.directInstallInlineDetailsUrl_);
            }
            com.google.wireless.android.finsky.dfe.proto2api.ResolveLink.UpdateSubscriptionInstrument updateSubscriptionInstrument = this.updateSubscriptionInstrument;
            if (updateSubscriptionInstrument != null) {
                output.writeMessageLite(42, updateSubscriptionInstrument);
            }
            if ((this.bitField0_ & 524288) != 0) {
                output.writeString(43, this.manageSubscriptionUrl_);
            }
            com.google.wireless.android.finsky.dfe.proto2api.ResolveLink.SettingsLink settingsLink = this.settingsLink;
            if (settingsLink != null) {
                output.writeMessageLite(44, settingsLink);
            }
            com.google.wireless.android.finsky.dfe.proto2api.ResolveLink.LoyaltyHome loyaltyHome = this.loyaltyHome;
            if (loyaltyHome != null) {
                output.writeMessageLite(45, loyaltyHome);
            }
            if ((this.bitField0_ & 1048576) != 0) {
                output.writeString(46, this.loyaltyTiersUrl_);
            }
            InitiateAcquire initiateAcquire = this.initiateAcquire;
            if (initiateAcquire != null) {
                output.writeMessageLite(47, initiateAcquire);
            }
            InitiateBillingDialogFlow initiateBillingDialogFlow = this.initiateBillingDialogFlow;
            if (initiateBillingDialogFlow != null) {
                output.writeMessageLite(48, initiateBillingDialogFlow);
            }
            com.google.wireless.android.finsky.dfe.proto2api.ResolveLink.AndroidChurnEligibleDevicesLink androidChurnEligibleDevicesLink = this.androidChurnEligibleDevicesLink;
            if (androidChurnEligibleDevicesLink != null) {
                output.writeMessageLite(49, androidChurnEligibleDevicesLink);
            }
            com.google.wireless.android.finsky.dfe.proto2api.ResolveLink.LoyaltyPointsHistory loyaltyPointsHistory = this.loyaltyPointsHistory;
            if (loyaltyPointsHistory != null) {
                output.writeMessageLite(50, loyaltyPointsHistory);
            }
            if ((this.bitField0_ & 2097152) != 0) {
                output.writeString(51, this.allReviewsUrl_);
            }
            if ((this.bitField0_ & 4194304) != 0) {
                output.writeString(52, this.singleAppLiveOpsUrl_);
            }
            PromotionCampaignRewardDetail promotionCampaignRewardDetail = this.campaignRewardDetail;
            if (promotionCampaignRewardDetail != null) {
                output.writeMessageLite(53, promotionCampaignRewardDetail);
            }
            if ((this.bitField0_ & 8388608) != 0) {
                output.writeString(54, this.playPassPaywallUrl_);
            }
            if ((this.bitField0_ & 268435456) != 0 && (num = this.linkBackend_) != null) {
                output.writeInt32(55, num.intValue());
            }
            if ((this.bitField0_ & 16777216) != 0) {
                output.writeString(56, this.playPassSetupPageUrl_);
            }
            com.google.wireless.android.finsky.dfe.proto2api.ResolveLink.LoyaltyRewardPackagePage loyaltyRewardPackagePage = this.loyaltyRewardPackagePage;
            if (loyaltyRewardPackagePage != null) {
                output.writeMessageLite(57, loyaltyRewardPackagePage);
            }
            if ((this.bitField0_ & 33554432) != 0) {
                output.writeString(58, this.myReviewsPageUrl_);
            }
            PhoneskyItemIdWithVariant.ItemIdWithVariant itemIdWithVariant = this.itemIdWithVariant;
            if (itemIdWithVariant != null) {
                output.writeMessageLite(59, itemIdWithVariant);
            }
            PhoneskyLink.PlayPassPreviewHome playPassPreviewHome = this.playPassPreviewHome;
            if (playPassPreviewHome != null) {
                output.writeMessageLite(60, playPassPreviewHome);
            }
            PhoneskyLink.AddFormOfPaymentLink addFormOfPaymentLink = this.addFormOfPaymentLink;
            if (addFormOfPaymentLink != null) {
                output.writeMessageLite(61, addFormOfPaymentLink);
            }
            PhoneskyLink.VideoCriticReviewsLink videoCriticReviewsLink = this.videoCriticReviewsLink;
            if (videoCriticReviewsLink != null) {
                output.writeMessageLite(62, videoCriticReviewsLink);
            }
            PhoneskyLink.AdClickPing adClickPing = this.adClickPing;
            if (adClickPing != null) {
                output.writeMessageLite(63, adClickPing);
            }
            super.writeTo(output);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.protobuf.nano.ExtendableMessageNano, com.google.protobuf.nano.MessageNano
        public int computeSerializedSize() {
            Integer num;
            Integer num2;
            int computeSerializedSize = super.computeSerializedSize();
            if ((this.bitField0_ & 1) != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeStringSize(1, this.detailsUrl_);
            }
            if ((this.bitField0_ & 4) != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeStringSize(2, this.browseUrl_);
            }
            if ((this.bitField0_ & 8) != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeStringSize(3, this.searchUrl_);
            }
            com.google.wireless.android.finsky.dfe.proto2api.ResolveLink.DirectPurchase directPurchase = this.directPurchase;
            if (directPurchase != null) {
                computeSerializedSize += CodedOutputStream.computeMessageSize(4, directPurchase);
            }
            if ((this.bitField0_ & 4096) != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeStringSize(5, this.homeUrl_);
            }
            com.google.wireless.android.finsky.dfe.proto2api.ResolveLink.RedeemGiftCard redeemGiftCard = this.redeemGiftCard;
            if (redeemGiftCard != null) {
                computeSerializedSize += CodedOutputStream.computeMessageSize(6, redeemGiftCard);
            }
            if ((this.bitField0_ & 67108864) != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeBytesSize(7, this.serverLogsCookie_);
            }
            Common.Docid docid = this.docid;
            if (docid != null) {
                computeSerializedSize += CodedOutputStream.computeMessageSize(8, docid);
            }
            if ((this.bitField0_ & 16) != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeStringSize(9, this.wishlistUrl_);
            }
            if ((this.bitField0_ & 134217728) != 0 && (num2 = this.backend_) != null) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(10, num2.intValue());
            }
            if ((this.bitField0_ & 536870912) != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeStringSize(11, this.query_);
            }
            if ((this.bitField0_ & 32) != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeStringSize(12, this.myAccountUrl_);
            }
            if ((this.bitField0_ & 2) != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeStringSize(15, this.inlineDetailsUrl_);
            }
            if ((this.bitField0_ & 64) != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeStringSize(16, this.paymentMethodsPageUrl_);
            }
            if ((this.bitField0_ & 128) != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeStringSize(17, this.orderHistoryPageUrl_);
            }
            if ((this.bitField0_ & 256) != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeStringSize(18, this.rewardsPageUrl_);
            }
            if ((this.bitField0_ & NotificationCompat.FLAG_GROUP_SUMMARY) != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeStringSize(19, this.subscriptionsPageUrl_);
            }
            if ((this.bitField0_ & 1024) != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeStringSize(20, this.updateSubscriptionInstrumentUrl_);
            }
            if ((this.bitField0_ & FragmentTransaction.TRANSIT_EXIT_MASK) != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeStringSize(21, this.entertainmentStoryUrl_);
            }
            com.google.wireless.android.finsky.dfe.proto2api.ResolveLink.FamilyCreation familyCreation = this.familyCreation;
            if (familyCreation != null) {
                computeSerializedSize += CodedOutputStream.computeMessageSize(22, familyCreation);
            }
            com.google.wireless.android.finsky.dfe.proto2api.ResolveLink.FamilyManagement familyManagement = this.familyManagement;
            if (familyManagement != null) {
                computeSerializedSize += CodedOutputStream.computeMessageSize(23, familyManagement);
            }
            com.google.wireless.android.finsky.dfe.proto2api.ResolveLink.FamilyRemoteEscalation familyRemoteEscalation = this.familyRemoteEscalation;
            if (familyRemoteEscalation != null) {
                computeSerializedSize += CodedOutputStream.computeMessageSize(24, familyRemoteEscalation);
            }
            com.google.wireless.android.finsky.dfe.proto2api.ResolveLink.PlayPassBenefits playPassBenefits = this.playpassBenefits;
            if (playPassBenefits != null) {
                computeSerializedSize += CodedOutputStream.computeMessageSize(26, playPassBenefits);
            }
            com.google.wireless.android.finsky.dfe.proto2api.ResolveLink.UpdateContactEmail updateContactEmail = this.updateContactEmail;
            if (updateContactEmail != null) {
                computeSerializedSize += CodedOutputStream.computeMessageSize(28, updateContactEmail);
            }
            if ((this.bitField0_ & 16384) != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeStringSize(29, this.familyLibraryUrl_);
            }
            if ((this.bitField0_ & 32768) != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeStringSize(30, this.playPassBenefitsUrl_);
            }
            if ((this.bitField0_ & 1073741824) != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(31, this.searchBehavior_);
            }
            ResolvedLink resolvedLink = this.deeplinkUpLink;
            if (resolvedLink != null) {
                computeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(32, resolvedLink);
            }
            com.google.wireless.android.finsky.dfe.proto2api.ResolveLink.UninstallManagerDestination uninstallManagerDestination = this.uninstallManagerDestination;
            if (uninstallManagerDestination != null) {
                computeSerializedSize += CodedOutputStream.computeMessageSize(33, uninstallManagerDestination);
            }
            if ((this.bitField0_ & 2048) != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeStringSize(34, this.subscriptionPriceChangeUrl_);
            }
            com.google.wireless.android.finsky.dfe.proto2api.ResolveLink.MyAppsLink myAppsLink = this.myAppsLink;
            if (myAppsLink != null) {
                computeSerializedSize += CodedOutputStream.computeMessageSize(35, myAppsLink);
            }
            if ((this.bitField0_ & 65536) != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeStringSize(36, this.myAppsUrl_);
            }
            if ((this.bitField0_ & 131072) != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeStringSize(37, this.subscriptionsCenterUrl_);
            }
            com.google.wireless.android.finsky.dfe.proto2api.ResolveLink.ReactivateSubscription reactivateSubscription = this.reactivateSubscription;
            if (reactivateSubscription != null) {
                computeSerializedSize += CodedOutputStream.computeMessageSize(38, reactivateSubscription);
            }
            com.google.wireless.android.finsky.dfe.proto2api.ResolveLink.CancelSubscription cancelSubscription = this.cancelSubscription;
            if (cancelSubscription != null) {
                computeSerializedSize += CodedOutputStream.computeMessageSize(39, cancelSubscription);
            }
            com.google.wireless.android.finsky.dfe.proto2api.ResolveLink.ConfirmSubscriptionPriceChange confirmSubscriptionPriceChange = this.confirmSubscriptionPriceChange;
            if (confirmSubscriptionPriceChange != null) {
                computeSerializedSize += CodedOutputStream.computeMessageSize(40, confirmSubscriptionPriceChange);
            }
            if ((this.bitField0_ & 262144) != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeStringSize(41, this.directInstallInlineDetailsUrl_);
            }
            com.google.wireless.android.finsky.dfe.proto2api.ResolveLink.UpdateSubscriptionInstrument updateSubscriptionInstrument = this.updateSubscriptionInstrument;
            if (updateSubscriptionInstrument != null) {
                computeSerializedSize += CodedOutputStream.computeMessageSize(42, updateSubscriptionInstrument);
            }
            if ((this.bitField0_ & 524288) != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeStringSize(43, this.manageSubscriptionUrl_);
            }
            com.google.wireless.android.finsky.dfe.proto2api.ResolveLink.SettingsLink settingsLink = this.settingsLink;
            if (settingsLink != null) {
                computeSerializedSize += CodedOutputStream.computeMessageSize(44, settingsLink);
            }
            com.google.wireless.android.finsky.dfe.proto2api.ResolveLink.LoyaltyHome loyaltyHome = this.loyaltyHome;
            if (loyaltyHome != null) {
                computeSerializedSize += CodedOutputStream.computeMessageSize(45, loyaltyHome);
            }
            if ((this.bitField0_ & 1048576) != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeStringSize(46, this.loyaltyTiersUrl_);
            }
            InitiateAcquire initiateAcquire = this.initiateAcquire;
            if (initiateAcquire != null) {
                computeSerializedSize += CodedOutputStream.computeMessageSize(47, initiateAcquire);
            }
            InitiateBillingDialogFlow initiateBillingDialogFlow = this.initiateBillingDialogFlow;
            if (initiateBillingDialogFlow != null) {
                computeSerializedSize += CodedOutputStream.computeMessageSize(48, initiateBillingDialogFlow);
            }
            com.google.wireless.android.finsky.dfe.proto2api.ResolveLink.AndroidChurnEligibleDevicesLink androidChurnEligibleDevicesLink = this.androidChurnEligibleDevicesLink;
            if (androidChurnEligibleDevicesLink != null) {
                computeSerializedSize += CodedOutputStream.computeMessageSize(49, androidChurnEligibleDevicesLink);
            }
            com.google.wireless.android.finsky.dfe.proto2api.ResolveLink.LoyaltyPointsHistory loyaltyPointsHistory = this.loyaltyPointsHistory;
            if (loyaltyPointsHistory != null) {
                computeSerializedSize += CodedOutputStream.computeMessageSize(50, loyaltyPointsHistory);
            }
            if ((this.bitField0_ & 2097152) != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeStringSize(51, this.allReviewsUrl_);
            }
            if ((this.bitField0_ & 4194304) != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeStringSize(52, this.singleAppLiveOpsUrl_);
            }
            PromotionCampaignRewardDetail promotionCampaignRewardDetail = this.campaignRewardDetail;
            if (promotionCampaignRewardDetail != null) {
                computeSerializedSize += CodedOutputStream.computeMessageSize(53, promotionCampaignRewardDetail);
            }
            if ((this.bitField0_ & 8388608) != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeStringSize(54, this.playPassPaywallUrl_);
            }
            if ((this.bitField0_ & 268435456) != 0 && (num = this.linkBackend_) != null) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(55, num.intValue());
            }
            if ((this.bitField0_ & 16777216) != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeStringSize(56, this.playPassSetupPageUrl_);
            }
            com.google.wireless.android.finsky.dfe.proto2api.ResolveLink.LoyaltyRewardPackagePage loyaltyRewardPackagePage = this.loyaltyRewardPackagePage;
            if (loyaltyRewardPackagePage != null) {
                computeSerializedSize += CodedOutputStream.computeMessageSize(57, loyaltyRewardPackagePage);
            }
            if ((this.bitField0_ & 33554432) != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeStringSize(58, this.myReviewsPageUrl_);
            }
            PhoneskyItemIdWithVariant.ItemIdWithVariant itemIdWithVariant = this.itemIdWithVariant;
            if (itemIdWithVariant != null) {
                computeSerializedSize += CodedOutputStream.computeMessageSize(59, itemIdWithVariant);
            }
            PhoneskyLink.PlayPassPreviewHome playPassPreviewHome = this.playPassPreviewHome;
            if (playPassPreviewHome != null) {
                computeSerializedSize += CodedOutputStream.computeMessageSize(60, playPassPreviewHome);
            }
            PhoneskyLink.AddFormOfPaymentLink addFormOfPaymentLink = this.addFormOfPaymentLink;
            if (addFormOfPaymentLink != null) {
                computeSerializedSize += CodedOutputStream.computeMessageSize(61, addFormOfPaymentLink);
            }
            PhoneskyLink.VideoCriticReviewsLink videoCriticReviewsLink = this.videoCriticReviewsLink;
            if (videoCriticReviewsLink != null) {
                computeSerializedSize += CodedOutputStream.computeMessageSize(62, videoCriticReviewsLink);
            }
            PhoneskyLink.AdClickPing adClickPing = this.adClickPing;
            if (adClickPing != null) {
                return computeSerializedSize + CodedOutputStream.computeMessageSize(63, adClickPing);
            }
            return computeSerializedSize;
        }

        @Override // com.google.protobuf.nano.MessageNano
        public ResolvedLink mergeFrom(CodedInputByteBufferNano input) throws IOException {
            while (true) {
                int readTag = input.readTag();
                switch (readTag) {
                    case 0:
                        return this;
                    case 10:
                        this.detailsUrl_ = input.readString();
                        this.bitField0_ |= 1;
                        break;
                    case 18:
                        this.browseUrl_ = input.readString();
                        this.bitField0_ |= 4;
                        break;
                    case 26:
                        this.searchUrl_ = input.readString();
                        this.bitField0_ |= 8;
                        break;
                    case 34:
                        com.google.wireless.android.finsky.dfe.proto2api.ResolveLink.DirectPurchase directPurchase = (com.google.wireless.android.finsky.dfe.proto2api.ResolveLink.DirectPurchase) input.readMessageLite(com.google.wireless.android.finsky.dfe.proto2api.ResolveLink.DirectPurchase.parser());
                        com.google.wireless.android.finsky.dfe.proto2api.ResolveLink.DirectPurchase directPurchase2 = this.directPurchase;
                        if (directPurchase2 != null) {
                            directPurchase = directPurchase2.toBuilder().mergeFrom((com.google.wireless.android.finsky.dfe.proto2api.ResolveLink.DirectPurchase.Builder) directPurchase).build();
                        }
                        this.directPurchase = directPurchase;
                        break;
                    case 42:
                        this.homeUrl_ = input.readString();
                        this.bitField0_ |= 4096;
                        break;
                    case 50:
                        com.google.wireless.android.finsky.dfe.proto2api.ResolveLink.RedeemGiftCard redeemGiftCard = (com.google.wireless.android.finsky.dfe.proto2api.ResolveLink.RedeemGiftCard) input.readMessageLite(com.google.wireless.android.finsky.dfe.proto2api.ResolveLink.RedeemGiftCard.parser());
                        com.google.wireless.android.finsky.dfe.proto2api.ResolveLink.RedeemGiftCard redeemGiftCard2 = this.redeemGiftCard;
                        if (redeemGiftCard2 != null) {
                            redeemGiftCard = redeemGiftCard2.toBuilder().mergeFrom((com.google.wireless.android.finsky.dfe.proto2api.ResolveLink.RedeemGiftCard.Builder) redeemGiftCard).build();
                        }
                        this.redeemGiftCard = redeemGiftCard;
                        break;
                    case 58:
                        this.serverLogsCookie_ = input.readBytes();
                        this.bitField0_ |= 67108864;
                        break;
                    case 66:
                        Common.Docid docid = (Common.Docid) input.readMessageLite(Common.Docid.parser());
                        Common.Docid docid2 = this.docid;
                        if (docid2 != null) {
                            docid = docid2.toBuilder().mergeFrom((Common.Docid.Builder) docid).build();
                        }
                        this.docid = docid;
                        break;
                    case 74:
                        this.wishlistUrl_ = input.readString();
                        this.bitField0_ |= 16;
                        break;
                    case 80:
                        this.bitField0_ |= 134217728;
                        int position = input.getPosition();
                        int readInt32 = input.readInt32();
                        switch (readInt32) {
                            case 0:
                            case 1:
                            case 2:
                            case 3:
                            case 4:
                            case 5:
                            case 6:
                            case 7:
                            case 9:
                            case 10:
                            case 11:
                            case 12:
                            case 13:
                            case 14:
                            case 15:
                            case 16:
                            case 17:
                            case 18:
                                this.backend_ = Integer.valueOf(readInt32);
                                this.bitField0_ |= 134217728;
                                continue;
                            case 8:
                            default:
                                input.rewindToPosition(position);
                                storeUnknownField(input, readTag);
                                continue;
                        }
                    case 90:
                        this.query_ = input.readString();
                        this.bitField0_ |= 536870912;
                        break;
                    case 98:
                        this.myAccountUrl_ = input.readString();
                        this.bitField0_ |= 32;
                        break;
                    case 122:
                        this.inlineDetailsUrl_ = input.readString();
                        this.bitField0_ |= 2;
                        break;
                    case 130:
                        this.paymentMethodsPageUrl_ = input.readString();
                        this.bitField0_ |= 64;
                        break;
                    case 138:
                        this.orderHistoryPageUrl_ = input.readString();
                        this.bitField0_ |= 128;
                        break;
                    case 146:
                        this.rewardsPageUrl_ = input.readString();
                        this.bitField0_ |= 256;
                        break;
                    case 154:
                        this.subscriptionsPageUrl_ = input.readString();
                        this.bitField0_ |= NotificationCompat.FLAG_GROUP_SUMMARY;
                        break;
                    case 162:
                        this.updateSubscriptionInstrumentUrl_ = input.readString();
                        this.bitField0_ |= 1024;
                        break;
                    case 170:
                        this.entertainmentStoryUrl_ = input.readString();
                        this.bitField0_ |= FragmentTransaction.TRANSIT_EXIT_MASK;
                        break;
                    case 178:
                        com.google.wireless.android.finsky.dfe.proto2api.ResolveLink.FamilyCreation familyCreation = (com.google.wireless.android.finsky.dfe.proto2api.ResolveLink.FamilyCreation) input.readMessageLite(com.google.wireless.android.finsky.dfe.proto2api.ResolveLink.FamilyCreation.parser());
                        com.google.wireless.android.finsky.dfe.proto2api.ResolveLink.FamilyCreation familyCreation2 = this.familyCreation;
                        if (familyCreation2 != null) {
                            familyCreation = familyCreation2.toBuilder().mergeFrom((com.google.wireless.android.finsky.dfe.proto2api.ResolveLink.FamilyCreation.Builder) familyCreation).build();
                        }
                        this.familyCreation = familyCreation;
                        break;
                    case 186:
                        com.google.wireless.android.finsky.dfe.proto2api.ResolveLink.FamilyManagement familyManagement = (com.google.wireless.android.finsky.dfe.proto2api.ResolveLink.FamilyManagement) input.readMessageLite(com.google.wireless.android.finsky.dfe.proto2api.ResolveLink.FamilyManagement.parser());
                        com.google.wireless.android.finsky.dfe.proto2api.ResolveLink.FamilyManagement familyManagement2 = this.familyManagement;
                        if (familyManagement2 != null) {
                            familyManagement = familyManagement2.toBuilder().mergeFrom((com.google.wireless.android.finsky.dfe.proto2api.ResolveLink.FamilyManagement.Builder) familyManagement).build();
                        }
                        this.familyManagement = familyManagement;
                        break;
                    case 194:
                        com.google.wireless.android.finsky.dfe.proto2api.ResolveLink.FamilyRemoteEscalation familyRemoteEscalation = (com.google.wireless.android.finsky.dfe.proto2api.ResolveLink.FamilyRemoteEscalation) input.readMessageLite(com.google.wireless.android.finsky.dfe.proto2api.ResolveLink.FamilyRemoteEscalation.parser());
                        com.google.wireless.android.finsky.dfe.proto2api.ResolveLink.FamilyRemoteEscalation familyRemoteEscalation2 = this.familyRemoteEscalation;
                        if (familyRemoteEscalation2 != null) {
                            familyRemoteEscalation = familyRemoteEscalation2.toBuilder().mergeFrom((com.google.wireless.android.finsky.dfe.proto2api.ResolveLink.FamilyRemoteEscalation.Builder) familyRemoteEscalation).build();
                        }
                        this.familyRemoteEscalation = familyRemoteEscalation;
                        break;
                    case 210:
                        com.google.wireless.android.finsky.dfe.proto2api.ResolveLink.PlayPassBenefits playPassBenefits = (com.google.wireless.android.finsky.dfe.proto2api.ResolveLink.PlayPassBenefits) input.readMessageLite(com.google.wireless.android.finsky.dfe.proto2api.ResolveLink.PlayPassBenefits.parser());
                        com.google.wireless.android.finsky.dfe.proto2api.ResolveLink.PlayPassBenefits playPassBenefits2 = this.playpassBenefits;
                        if (playPassBenefits2 != null) {
                            playPassBenefits = playPassBenefits2.toBuilder().mergeFrom((com.google.wireless.android.finsky.dfe.proto2api.ResolveLink.PlayPassBenefits.Builder) playPassBenefits).build();
                        }
                        this.playpassBenefits = playPassBenefits;
                        break;
                    case 226:
                        com.google.wireless.android.finsky.dfe.proto2api.ResolveLink.UpdateContactEmail updateContactEmail = (com.google.wireless.android.finsky.dfe.proto2api.ResolveLink.UpdateContactEmail) input.readMessageLite(com.google.wireless.android.finsky.dfe.proto2api.ResolveLink.UpdateContactEmail.parser());
                        com.google.wireless.android.finsky.dfe.proto2api.ResolveLink.UpdateContactEmail updateContactEmail2 = this.updateContactEmail;
                        if (updateContactEmail2 != null) {
                            updateContactEmail = updateContactEmail2.toBuilder().mergeFrom((com.google.wireless.android.finsky.dfe.proto2api.ResolveLink.UpdateContactEmail.Builder) updateContactEmail).build();
                        }
                        this.updateContactEmail = updateContactEmail;
                        break;
                    case 234:
                        this.familyLibraryUrl_ = input.readString();
                        this.bitField0_ |= 16384;
                        break;
                    case 242:
                        this.playPassBenefitsUrl_ = input.readString();
                        this.bitField0_ |= 32768;
                        break;
                    case 248:
                        this.bitField0_ |= 1073741824;
                        int position2 = input.getPosition();
                        try {
                            this.searchBehavior_ = SearchBehaviorProto.SearchBehavior.checkIdOrThrow(input.readInt32());
                            this.bitField0_ = 1073741824 | this.bitField0_;
                            break;
                        } catch (IllegalArgumentException e) {
                            input.rewindToPosition(position2);
                            storeUnknownField(input, readTag);
                            break;
                        }
                    case 258:
                        if (this.deeplinkUpLink == null) {
                            this.deeplinkUpLink = new ResolvedLink();
                        }
                        input.readMessage(this.deeplinkUpLink);
                        break;
                    case 266:
                        com.google.wireless.android.finsky.dfe.proto2api.ResolveLink.UninstallManagerDestination uninstallManagerDestination = (com.google.wireless.android.finsky.dfe.proto2api.ResolveLink.UninstallManagerDestination) input.readMessageLite(com.google.wireless.android.finsky.dfe.proto2api.ResolveLink.UninstallManagerDestination.parser());
                        com.google.wireless.android.finsky.dfe.proto2api.ResolveLink.UninstallManagerDestination uninstallManagerDestination2 = this.uninstallManagerDestination;
                        if (uninstallManagerDestination2 != null) {
                            uninstallManagerDestination = uninstallManagerDestination2.toBuilder().mergeFrom((com.google.wireless.android.finsky.dfe.proto2api.ResolveLink.UninstallManagerDestination.Builder) uninstallManagerDestination).build();
                        }
                        this.uninstallManagerDestination = uninstallManagerDestination;
                        break;
                    case 274:
                        this.subscriptionPriceChangeUrl_ = input.readString();
                        this.bitField0_ |= 2048;
                        break;
                    case 282:
                        com.google.wireless.android.finsky.dfe.proto2api.ResolveLink.MyAppsLink myAppsLink = (com.google.wireless.android.finsky.dfe.proto2api.ResolveLink.MyAppsLink) input.readMessageLite(com.google.wireless.android.finsky.dfe.proto2api.ResolveLink.MyAppsLink.parser());
                        com.google.wireless.android.finsky.dfe.proto2api.ResolveLink.MyAppsLink myAppsLink2 = this.myAppsLink;
                        if (myAppsLink2 != null) {
                            myAppsLink = myAppsLink2.toBuilder().mergeFrom((com.google.wireless.android.finsky.dfe.proto2api.ResolveLink.MyAppsLink.Builder) myAppsLink).build();
                        }
                        this.myAppsLink = myAppsLink;
                        break;
                    case 290:
                        this.myAppsUrl_ = input.readString();
                        this.bitField0_ |= 65536;
                        break;
                    case 298:
                        this.subscriptionsCenterUrl_ = input.readString();
                        this.bitField0_ |= 131072;
                        break;
                    case 306:
                        com.google.wireless.android.finsky.dfe.proto2api.ResolveLink.ReactivateSubscription reactivateSubscription = (com.google.wireless.android.finsky.dfe.proto2api.ResolveLink.ReactivateSubscription) input.readMessageLite(com.google.wireless.android.finsky.dfe.proto2api.ResolveLink.ReactivateSubscription.parser());
                        com.google.wireless.android.finsky.dfe.proto2api.ResolveLink.ReactivateSubscription reactivateSubscription2 = this.reactivateSubscription;
                        if (reactivateSubscription2 != null) {
                            reactivateSubscription = reactivateSubscription2.toBuilder().mergeFrom((com.google.wireless.android.finsky.dfe.proto2api.ResolveLink.ReactivateSubscription.Builder) reactivateSubscription).build();
                        }
                        this.reactivateSubscription = reactivateSubscription;
                        break;
                    case 314:
                        com.google.wireless.android.finsky.dfe.proto2api.ResolveLink.CancelSubscription cancelSubscription = (com.google.wireless.android.finsky.dfe.proto2api.ResolveLink.CancelSubscription) input.readMessageLite(com.google.wireless.android.finsky.dfe.proto2api.ResolveLink.CancelSubscription.parser());
                        com.google.wireless.android.finsky.dfe.proto2api.ResolveLink.CancelSubscription cancelSubscription2 = this.cancelSubscription;
                        if (cancelSubscription2 != null) {
                            cancelSubscription = cancelSubscription2.toBuilder().mergeFrom((com.google.wireless.android.finsky.dfe.proto2api.ResolveLink.CancelSubscription.Builder) cancelSubscription).build();
                        }
                        this.cancelSubscription = cancelSubscription;
                        break;
                    case 322:
                        com.google.wireless.android.finsky.dfe.proto2api.ResolveLink.ConfirmSubscriptionPriceChange confirmSubscriptionPriceChange = (com.google.wireless.android.finsky.dfe.proto2api.ResolveLink.ConfirmSubscriptionPriceChange) input.readMessageLite(com.google.wireless.android.finsky.dfe.proto2api.ResolveLink.ConfirmSubscriptionPriceChange.parser());
                        com.google.wireless.android.finsky.dfe.proto2api.ResolveLink.ConfirmSubscriptionPriceChange confirmSubscriptionPriceChange2 = this.confirmSubscriptionPriceChange;
                        if (confirmSubscriptionPriceChange2 != null) {
                            confirmSubscriptionPriceChange = confirmSubscriptionPriceChange2.toBuilder().mergeFrom((com.google.wireless.android.finsky.dfe.proto2api.ResolveLink.ConfirmSubscriptionPriceChange.Builder) confirmSubscriptionPriceChange).build();
                        }
                        this.confirmSubscriptionPriceChange = confirmSubscriptionPriceChange;
                        break;
                    case 330:
                        this.directInstallInlineDetailsUrl_ = input.readString();
                        this.bitField0_ |= 262144;
                        break;
                    case 338:
                        com.google.wireless.android.finsky.dfe.proto2api.ResolveLink.UpdateSubscriptionInstrument updateSubscriptionInstrument = (com.google.wireless.android.finsky.dfe.proto2api.ResolveLink.UpdateSubscriptionInstrument) input.readMessageLite(com.google.wireless.android.finsky.dfe.proto2api.ResolveLink.UpdateSubscriptionInstrument.parser());
                        com.google.wireless.android.finsky.dfe.proto2api.ResolveLink.UpdateSubscriptionInstrument updateSubscriptionInstrument2 = this.updateSubscriptionInstrument;
                        if (updateSubscriptionInstrument2 != null) {
                            updateSubscriptionInstrument = updateSubscriptionInstrument2.toBuilder().mergeFrom((com.google.wireless.android.finsky.dfe.proto2api.ResolveLink.UpdateSubscriptionInstrument.Builder) updateSubscriptionInstrument).build();
                        }
                        this.updateSubscriptionInstrument = updateSubscriptionInstrument;
                        break;
                    case 346:
                        this.manageSubscriptionUrl_ = input.readString();
                        this.bitField0_ |= 524288;
                        break;
                    case 354:
                        com.google.wireless.android.finsky.dfe.proto2api.ResolveLink.SettingsLink settingsLink = (com.google.wireless.android.finsky.dfe.proto2api.ResolveLink.SettingsLink) input.readMessageLite(com.google.wireless.android.finsky.dfe.proto2api.ResolveLink.SettingsLink.parser());
                        com.google.wireless.android.finsky.dfe.proto2api.ResolveLink.SettingsLink settingsLink2 = this.settingsLink;
                        if (settingsLink2 != null) {
                            settingsLink = settingsLink2.toBuilder().mergeFrom((com.google.wireless.android.finsky.dfe.proto2api.ResolveLink.SettingsLink.Builder) settingsLink).build();
                        }
                        this.settingsLink = settingsLink;
                        break;
                    case 362:
                        com.google.wireless.android.finsky.dfe.proto2api.ResolveLink.LoyaltyHome loyaltyHome = (com.google.wireless.android.finsky.dfe.proto2api.ResolveLink.LoyaltyHome) input.readMessageLite(com.google.wireless.android.finsky.dfe.proto2api.ResolveLink.LoyaltyHome.parser());
                        com.google.wireless.android.finsky.dfe.proto2api.ResolveLink.LoyaltyHome loyaltyHome2 = this.loyaltyHome;
                        if (loyaltyHome2 != null) {
                            loyaltyHome = loyaltyHome2.toBuilder().mergeFrom((com.google.wireless.android.finsky.dfe.proto2api.ResolveLink.LoyaltyHome.Builder) loyaltyHome).build();
                        }
                        this.loyaltyHome = loyaltyHome;
                        break;
                    case 370:
                        this.loyaltyTiersUrl_ = input.readString();
                        this.bitField0_ |= 1048576;
                        break;
                    case 378:
                        InitiateAcquire initiateAcquire = (InitiateAcquire) input.readMessageLite(InitiateAcquire.parser());
                        InitiateAcquire initiateAcquire2 = this.initiateAcquire;
                        if (initiateAcquire2 != null) {
                            initiateAcquire = initiateAcquire2.toBuilder().mergeFrom((InitiateAcquire.Builder) initiateAcquire).build();
                        }
                        this.initiateAcquire = initiateAcquire;
                        break;
                    case 386:
                        InitiateBillingDialogFlow initiateBillingDialogFlow = (InitiateBillingDialogFlow) input.readMessageLite(InitiateBillingDialogFlow.parser());
                        InitiateBillingDialogFlow initiateBillingDialogFlow2 = this.initiateBillingDialogFlow;
                        if (initiateBillingDialogFlow2 != null) {
                            initiateBillingDialogFlow = initiateBillingDialogFlow2.toBuilder().mergeFrom((InitiateBillingDialogFlow.Builder) initiateBillingDialogFlow).build();
                        }
                        this.initiateBillingDialogFlow = initiateBillingDialogFlow;
                        break;
                    case 394:
                        com.google.wireless.android.finsky.dfe.proto2api.ResolveLink.AndroidChurnEligibleDevicesLink androidChurnEligibleDevicesLink = (com.google.wireless.android.finsky.dfe.proto2api.ResolveLink.AndroidChurnEligibleDevicesLink) input.readMessageLite(com.google.wireless.android.finsky.dfe.proto2api.ResolveLink.AndroidChurnEligibleDevicesLink.parser());
                        com.google.wireless.android.finsky.dfe.proto2api.ResolveLink.AndroidChurnEligibleDevicesLink androidChurnEligibleDevicesLink2 = this.androidChurnEligibleDevicesLink;
                        if (androidChurnEligibleDevicesLink2 != null) {
                            androidChurnEligibleDevicesLink = androidChurnEligibleDevicesLink2.toBuilder().mergeFrom((com.google.wireless.android.finsky.dfe.proto2api.ResolveLink.AndroidChurnEligibleDevicesLink.Builder) androidChurnEligibleDevicesLink).build();
                        }
                        this.androidChurnEligibleDevicesLink = androidChurnEligibleDevicesLink;
                        break;
                    case 402:
                        com.google.wireless.android.finsky.dfe.proto2api.ResolveLink.LoyaltyPointsHistory loyaltyPointsHistory = (com.google.wireless.android.finsky.dfe.proto2api.ResolveLink.LoyaltyPointsHistory) input.readMessageLite(com.google.wireless.android.finsky.dfe.proto2api.ResolveLink.LoyaltyPointsHistory.parser());
                        com.google.wireless.android.finsky.dfe.proto2api.ResolveLink.LoyaltyPointsHistory loyaltyPointsHistory2 = this.loyaltyPointsHistory;
                        if (loyaltyPointsHistory2 != null) {
                            loyaltyPointsHistory = loyaltyPointsHistory2.toBuilder().mergeFrom((com.google.wireless.android.finsky.dfe.proto2api.ResolveLink.LoyaltyPointsHistory.Builder) loyaltyPointsHistory).build();
                        }
                        this.loyaltyPointsHistory = loyaltyPointsHistory;
                        break;
                    case 410:
                        this.allReviewsUrl_ = input.readString();
                        this.bitField0_ |= 2097152;
                        break;
                    case 418:
                        this.singleAppLiveOpsUrl_ = input.readString();
                        this.bitField0_ |= 4194304;
                        break;
                    case 426:
                        PromotionCampaignRewardDetail promotionCampaignRewardDetail = (PromotionCampaignRewardDetail) input.readMessageLite(PromotionCampaignRewardDetail.parser());
                        PromotionCampaignRewardDetail promotionCampaignRewardDetail2 = this.campaignRewardDetail;
                        if (promotionCampaignRewardDetail2 != null) {
                            promotionCampaignRewardDetail = promotionCampaignRewardDetail2.toBuilder().mergeFrom((PromotionCampaignRewardDetail.Builder) promotionCampaignRewardDetail).build();
                        }
                        this.campaignRewardDetail = promotionCampaignRewardDetail;
                        break;
                    case 434:
                        this.playPassPaywallUrl_ = input.readString();
                        this.bitField0_ |= 8388608;
                        break;
                    case 440:
                        this.bitField0_ |= 268435456;
                        int position3 = input.getPosition();
                        int readInt322 = input.readInt32();
                        switch (readInt322) {
                            case 0:
                            case 1:
                            case 2:
                            case 3:
                            case 4:
                            case 5:
                            case 6:
                            case 7:
                                this.linkBackend_ = Integer.valueOf(readInt322);
                                this.bitField0_ |= 268435456;
                                continue;
                            default:
                                input.rewindToPosition(position3);
                                storeUnknownField(input, readTag);
                                continue;
                        }
                    case 450:
                        this.playPassSetupPageUrl_ = input.readString();
                        this.bitField0_ |= 16777216;
                        break;
                    case 458:
                        com.google.wireless.android.finsky.dfe.proto2api.ResolveLink.LoyaltyRewardPackagePage loyaltyRewardPackagePage = (com.google.wireless.android.finsky.dfe.proto2api.ResolveLink.LoyaltyRewardPackagePage) input.readMessageLite(com.google.wireless.android.finsky.dfe.proto2api.ResolveLink.LoyaltyRewardPackagePage.parser());
                        com.google.wireless.android.finsky.dfe.proto2api.ResolveLink.LoyaltyRewardPackagePage loyaltyRewardPackagePage2 = this.loyaltyRewardPackagePage;
                        if (loyaltyRewardPackagePage2 != null) {
                            loyaltyRewardPackagePage = loyaltyRewardPackagePage2.toBuilder().mergeFrom((com.google.wireless.android.finsky.dfe.proto2api.ResolveLink.LoyaltyRewardPackagePage.Builder) loyaltyRewardPackagePage).build();
                        }
                        this.loyaltyRewardPackagePage = loyaltyRewardPackagePage;
                        break;
                    case 466:
                        this.myReviewsPageUrl_ = input.readString();
                        this.bitField0_ |= 33554432;
                        break;
                    case 474:
                        PhoneskyItemIdWithVariant.ItemIdWithVariant itemIdWithVariant = (PhoneskyItemIdWithVariant.ItemIdWithVariant) input.readMessageLite(PhoneskyItemIdWithVariant.ItemIdWithVariant.parser());
                        PhoneskyItemIdWithVariant.ItemIdWithVariant itemIdWithVariant2 = this.itemIdWithVariant;
                        if (itemIdWithVariant2 != null) {
                            itemIdWithVariant = itemIdWithVariant2.toBuilder().mergeFrom((PhoneskyItemIdWithVariant.ItemIdWithVariant.Builder) itemIdWithVariant).build();
                        }
                        this.itemIdWithVariant = itemIdWithVariant;
                        break;
                    case 482:
                        PhoneskyLink.PlayPassPreviewHome playPassPreviewHome = (PhoneskyLink.PlayPassPreviewHome) input.readMessageLite(PhoneskyLink.PlayPassPreviewHome.parser());
                        PhoneskyLink.PlayPassPreviewHome playPassPreviewHome2 = this.playPassPreviewHome;
                        if (playPassPreviewHome2 != null) {
                            playPassPreviewHome = playPassPreviewHome2.toBuilder().mergeFrom((PhoneskyLink.PlayPassPreviewHome.Builder) playPassPreviewHome).build();
                        }
                        this.playPassPreviewHome = playPassPreviewHome;
                        break;
                    case 490:
                        PhoneskyLink.AddFormOfPaymentLink addFormOfPaymentLink = (PhoneskyLink.AddFormOfPaymentLink) input.readMessageLite(PhoneskyLink.AddFormOfPaymentLink.parser());
                        PhoneskyLink.AddFormOfPaymentLink addFormOfPaymentLink2 = this.addFormOfPaymentLink;
                        if (addFormOfPaymentLink2 != null) {
                            addFormOfPaymentLink = addFormOfPaymentLink2.toBuilder().mergeFrom((PhoneskyLink.AddFormOfPaymentLink.Builder) addFormOfPaymentLink).build();
                        }
                        this.addFormOfPaymentLink = addFormOfPaymentLink;
                        break;
                    case 498:
                        PhoneskyLink.VideoCriticReviewsLink videoCriticReviewsLink = (PhoneskyLink.VideoCriticReviewsLink) input.readMessageLite(PhoneskyLink.VideoCriticReviewsLink.parser());
                        PhoneskyLink.VideoCriticReviewsLink videoCriticReviewsLink2 = this.videoCriticReviewsLink;
                        if (videoCriticReviewsLink2 != null) {
                            videoCriticReviewsLink = videoCriticReviewsLink2.toBuilder().mergeFrom((PhoneskyLink.VideoCriticReviewsLink.Builder) videoCriticReviewsLink).build();
                        }
                        this.videoCriticReviewsLink = videoCriticReviewsLink;
                        break;
                    case 506:
                        PhoneskyLink.AdClickPing adClickPing = (PhoneskyLink.AdClickPing) input.readMessageLite(PhoneskyLink.AdClickPing.parser());
                        PhoneskyLink.AdClickPing adClickPing2 = this.adClickPing;
                        if (adClickPing2 != null) {
                            adClickPing = adClickPing2.toBuilder().mergeFrom((PhoneskyLink.AdClickPing.Builder) adClickPing).build();
                        }
                        this.adClickPing = adClickPing;
                        break;
                    default:
                        if (super.storeUnknownField(input, readTag)) {
                            break;
                        } else {
                            return this;
                        }
                }
            }
        }
    }
}
