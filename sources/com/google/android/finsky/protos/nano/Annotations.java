package com.google.android.finsky.protos.nano;
import com.google.wireless.android.finsky.dfe.proto2api.Advertisement;
import com.google.wireless.android.finsky.dfe.proto2api.AppsMdpDetails;
import com.google.wireless.android.finsky.dfe.proto2api.AppsModularMdpMetadata;
import com.google.wireless.android.finsky.dfe.proto2api.Badge;
import com.google.wireless.android.finsky.dfe.proto2api.BadgeContainer;
import com.google.wireless.android.finsky.dfe.proto2api.CardSubtitleOverrideAnnotations;
import com.google.wireless.android.finsky.dfe.proto2api.EditorialPageAppDetails;
import com.google.wireless.android.finsky.dfe.proto2api.EditorsChoiceV2CardMetadata;
import com.google.wireless.android.finsky.dfe.proto2api.EntertainmentStoryCard;
import com.google.wireless.android.finsky.dfe.proto2api.ExternalAppLinkDetails;
import com.google.wireless.android.finsky.dfe.proto2api.FloatingHighlightsRowBanner;
import com.google.wireless.android.finsky.dfe.proto2api.GameInfo;
import com.google.wireless.android.finsky.dfe.proto2api.ImmersiveVideoRowMetadata;
import com.google.wireless.android.finsky.dfe.proto2api.InlineStream;
import com.google.wireless.android.finsky.dfe.proto2api.InlineVideoCardMetadata;
import com.google.wireless.android.finsky.dfe.proto2api.InstantAppsInfo;
import com.google.wireless.android.finsky.dfe.proto2api.LiveOpsMetadata;
import com.google.wireless.android.finsky.dfe.proto2api.LoyaltySignupTierCard;
import com.google.wireless.android.finsky.dfe.proto2api.MembershipPromotion;
import com.google.wireless.android.finsky.dfe.proto2api.MembershipTierBenefit;
import com.google.wireless.android.finsky.dfe.proto2api.ModuloCardMetadata;
import com.google.wireless.android.finsky.dfe.proto2api.MoviesMdpDetails;
import com.google.wireless.android.finsky.dfe.proto2api.PiccardData;
import com.google.wireless.android.finsky.dfe.proto2api.PlayPassSpecialClusterCardMetadata;
import com.google.wireless.android.finsky.dfe.proto2api.PlusOneData;
import com.google.wireless.android.finsky.dfe.proto2api.PointsTransaction;
import com.google.wireless.android.finsky.dfe.proto2api.PromotedDoc;
import com.google.wireless.android.finsky.dfe.proto2api.ScreenshotsCardMetadata;
import com.google.wireless.android.finsky.dfe.proto2api.SectionMetadata;
import com.google.wireless.android.finsky.dfe.proto2api.SelectedChild;
import com.google.wireless.android.finsky.dfe.proto2api.Snippet;
import com.google.wireless.android.finsky.dfe.proto2api.SuggestionReasons;
import com.google.wireless.android.finsky.dfe.proto2api.TagLinkDocumentAnnotation;
import com.google.wireless.android.finsky.dfe.proto2api.UserVoteCard;
import com.google.wireless.android.finsky.dfe.proto2api.Warning;
import com.google.wireless.android.finsky.dfe.proto2api.WideCardInfoMetadataSection;
import com.google.wireless.android.finsky.dfe.proto2api.WideMediaMetadata;
import com.google.wireless.android.finsky.proto2api.Common;

import android.support.v4.app.FragmentTransaction;
import android.support.v4.app.NotificationCompat;
import com.google.protobuf.CodedOutputStream;
import com.google.protobuf.Parser;
import com.google.protobuf.nano.CodedInputByteBufferNano;
import com.google.protobuf.nano.CodedOutputByteBufferNano;
import com.google.protobuf.nano.ExtendableMessageNano;
import com.google.protobuf.nano.InternalNano;
import com.google.protobuf.nano.WireFormatNano;
import com.google.wireless.android.finsky.dfe.billing.nano.PurchaseHistoryDetails;
import com.google.wireless.android.finsky.dfe.video.proto2api.VideoAnnotations;
import java.io.IOException;

/* loaded from: classes.dex */
public final class Annotations extends ExtendableMessageNano<Annotations> {
    public com.google.wireless.android.finsky.dfe.proto2api.Advertisement advertisement;

    public java.lang.String applicableVoucherDescription_;

    public com.google.wireless.android.finsky.dfe.proto2api.AppsMdpDetails appsMdpDetails;

    public com.google.wireless.android.finsky.dfe.proto2api.AppsModularMdpMetadata appsModularMdpMetadata;

    public java.lang.String attributionHtml_;

    public com.google.wireless.android.finsky.dfe.proto2api.Badge[] badge;

    public com.google.wireless.android.finsky.dfe.proto2api.Badge badgeForContentRating;

    public com.google.wireless.android.finsky.dfe.proto2api.Badge[] badgeForCreator;

    public com.google.wireless.android.finsky.dfe.proto2api.Badge[] badgeForDoc;

    public com.google.wireless.android.finsky.dfe.proto2api.CardSubtitleOverrideAnnotations cardSubtitleOverrideAnnotations;

    public com.google.android.finsky.protos.nano.ComparableAppLinkingInfo comparableAppLinkingInfo;

    public com.google.android.finsky.protos.nano.DocV2 creatorDoc;

    public java.lang.String dEPRECATEDCardSubtitleOverride_;

    public com.google.android.finsky.protos.nano.DecideBadge[] decideBadge;

    public com.google.wireless.android.finsky.dfe.proto2api.SectionMetadata[] detailsPageCluster;

    public java.lang.String detailsPagePromotionUrl_;

    public com.google.android.finsky.protos.nano.DiscoverTag[] discoverTag;

    public java.lang.String displayOfferId_;

    public java.lang.Integer displayOfferType_;

    public com.google.wireless.android.finsky.dfe.proto2api.BadgeContainer[] docBadgeContainer;

    public com.google.wireless.android.finsky.dfe.proto2api.EditorialPageAppDetails editorialPageAppDetails;

    public com.google.wireless.android.finsky.dfe.proto2api.EditorsChoiceV2CardMetadata editorsChoiceV2CardMetadata;

    public com.google.wireless.android.finsky.dfe.proto2api.EntertainmentStoryCard entertainmentStoryCard;

    public com.google.android.finsky.protos.nano.Link externalAppLink;

    public com.google.wireless.android.finsky.dfe.proto2api.ExternalAppLinkDetails externalAppLinkDetails;

    public com.google.wireless.android.finsky.dfe.proto2api.Badge[] featureBadge;

    public com.google.wireless.android.finsky.dfe.proto2api.FloatingHighlightsRowBanner floatingHighlightsRowBanner;

    public com.google.wireless.android.finsky.dfe.proto2api.GameInfo gameInfo;

    public com.google.android.finsky.protos.nano.IapData iapData;

    public com.google.wireless.android.finsky.dfe.proto2api.InlineVideoCardMetadata inlineVideoCardMetadata;

    public com.google.wireless.android.finsky.dfe.proto2api.InstantAppsInfo instantAppsInfo;

    public com.google.wireless.android.finsky.dfe.proto2api.ImmersiveVideoRowMetadata ivrMetadata;

    public com.google.android.finsky.protos.nano.Link link;

    public com.google.android.finsky.protos.nano.LiveOpsV2Event liveOpsClusterCardData;

    public com.google.wireless.android.finsky.dfe.proto2api.LiveOpsMetadata liveOpsMetadata;

    public java.lang.String liveOpsUrl_;

    public java.lang.String localizedCategoryName_;

    public java.lang.String localizedPreorderAvailableDate_;

    public com.google.wireless.android.finsky.dfe.proto2api.LoyaltySignupTierCard loyaltySignupTierCard;

    public com.google.wireless.android.finsky.dfe.proto2api.MembershipPromotion membershipPromotion;

    public com.google.wireless.android.finsky.dfe.proto2api.MembershipTierBenefit membershipTierBenefit;

    public com.google.wireless.android.finsky.dfe.proto2api.ModuloCardMetadata moduloCardMetadata;

    public com.google.wireless.android.finsky.dfe.proto2api.MoviesMdpDetails moviesMdpDetails;

    public com.google.android.finsky.protos.nano.MyRewardDetails myRewardDetails;

    public com.google.android.finsky.protos.nano.MySubscriptionDetails mySubscriptionDetails;

    public java.lang.String offerNote_;

    public com.google.wireless.android.finsky.dfe.proto2api.Warning optimalDeviceClassWarning;

    public com.google.android.finsky.protos.nano.OverflowLink[] overflowLink;

    public com.google.wireless.android.finsky.dfe.proto2api.PiccardData piccardData;

    public java.lang.String piccardIntentUrl_;

    public com.google.wireless.android.finsky.dfe.proto2api.PlayPassSpecialClusterCardMetadata playPassSpecialClusterCardMetadata;

    public com.google.wireless.android.finsky.dfe.proto2api.PlusOneData plusOneData;

    public com.google.wireless.android.finsky.dfe.proto2api.PointsTransaction pointsTransaction;

    public com.google.wireless.android.finsky.dfe.proto2api.InlineStream postInstallInlineStream;

    public java.lang.String privacyPolicyUrl_;

    public com.google.wireless.android.finsky.dfe.proto2api.PromotedDoc[] promotedDoc;

    public java.lang.String purchaseDisambiguationMessage_;

    public com.google.wireless.android.finsky.dfe.billing.nano.PurchaseHistoryDetails purchaseHistoryDetails;

    public com.google.android.finsky.protos.nano.ReEngagementInfo reEngagementInfo;

    public com.google.android.finsky.protos.nano.Review review;

    public com.google.wireless.android.finsky.dfe.proto2api.ScreenshotsCardMetadata screenshotsCardMetadata;

    public com.google.wireless.android.finsky.dfe.proto2api.SectionMetadata sectionCoreContent;

    public com.google.wireless.android.finsky.dfe.proto2api.SectionMetadata sectionPurchaseCrossSell;

    public com.google.wireless.android.finsky.dfe.proto2api.SectionMetadata sectionSuggestForRating;

    public com.google.wireless.android.finsky.dfe.proto2api.SelectedChild selectedChild;

    public com.google.wireless.android.finsky.dfe.proto2api.Snippet snippet;

    public com.google.android.finsky.protos.nano.DocV2[] subscription;

    public com.google.wireless.android.finsky.dfe.proto2api.SuggestionReasons suggestionReasons;

    public com.google.wireless.android.finsky.dfe.proto2api.TagLinkDocumentAnnotation tagLinkDocumentAnnotation;

    public com.google.android.finsky.protos.nano.Template template;

    public com.google.android.finsky.protos.nano.TopChartRankingInfo topChartRankingInfo;

    public com.google.protobuf.nano.FieldArray unknownFieldData;

    public com.google.wireless.android.finsky.dfe.proto2api.UserVoteCard userVoteCard;

    public com.google.wireless.android.finsky.dfe.video.proto2api.VideoAnnotations videoAnnotations;

    public com.google.android.finsky.protos.nano.VoucherInfo[] voucherInfo;

    public com.google.wireless.android.finsky.dfe.proto2api.Warning[] warning;

    public com.google.wireless.android.finsky.dfe.proto2api.WideCardInfoMetadataSection wideCardInfoMetadataSection;

    public com.google.wireless.android.finsky.dfe.proto2api.WideMediaMetadata wideMediaMetadata;










    public int bitField0_;

    public int cachedSize;

























































    public boolean showExpirationInCard_;

















    public Annotations() {
        clear();
    }

    public Annotations clear() {
        this.bitField0_ = 0;
        this.detailsPageCluster = new SectionMetadata[0];
        this.sectionCoreContent = null;
        this.sectionSuggestForRating = null;
        this.sectionPurchaseCrossSell = null;
        this.plusOneData = null;
        this.warning = new Warning[0];
        this.optimalDeviceClassWarning = null;
        this.link = null;
        this.template = null;
        this.badge = new Badge[0];
        this.discoverTag = DiscoverTag.emptyArray();
        this.decideBadge = DecideBadge.emptyArray();
        this.externalAppLink = null;
        this.externalAppLinkDetails = null;
        this.badgeForCreator = new Badge[0];
        this.badgeForDoc = new Badge[0];
        this.featureBadge = new Badge[0];
        this.docBadgeContainer = new BadgeContainer[0];
        this.badgeForContentRating = null;
        this.promotedDoc = new PromotedDoc[0];
        this.offerNote_ = "";
        this.localizedPreorderAvailableDate_ = "";
        this.subscription = DocV2.emptyArray();
        this.suggestionReasons = null;
        this.privacyPolicyUrl_ = "";
        this.overflowLink = OverflowLink.emptyArray();
        this.creatorDoc = null;
        this.attributionHtml_ = "";
        this.purchaseHistoryDetails = null;
        this.mySubscriptionDetails = null;
        this.myRewardDetails = null;
        this.voucherInfo = VoucherInfo.emptyArray();
        this.applicableVoucherDescription_ = "";
        this.videoAnnotations = null;
        this.selectedChild = null;
        this.snippet = null;
        this.displayOfferType_ = Common.OfferType.Id.PURCHASE == null ? null : Integer.valueOf(Common.OfferType.Id.PURCHASE.getNumber());
        this.displayOfferId_ = "";
        this.cardSubtitleOverrideAnnotations = null;
        this.moviesMdpDetails = null;
        this.appsMdpDetails = null;
        this.advertisement = null;
        this.entertainmentStoryCard = null;
        this.piccardData = null;
        this.gameInfo = null;
        this.iapData = null;
        this.tagLinkDocumentAnnotation = null;
        this.purchaseDisambiguationMessage_ = "";
        this.editorialPageAppDetails = null;
        this.liveOpsMetadata = null;
        this.editorsChoiceV2CardMetadata = null;
        this.screenshotsCardMetadata = null;
        this.postInstallInlineStream = null;
        this.topChartRankingInfo = null;
        this.localizedCategoryName_ = "";
        this.reEngagementInfo = null;
        this.floatingHighlightsRowBanner = null;
        this.comparableAppLinkingInfo = null;
        this.membershipPromotion = null;
        this.pointsTransaction = null;
        this.inlineVideoCardMetadata = null;
        this.loyaltySignupTierCard = null;
        this.liveOpsClusterCardData = null;
        this.dEPRECATEDCardSubtitleOverride_ = "";
        this.piccardIntentUrl_ = "";
        this.liveOpsUrl_ = "";
        this.appsModularMdpMetadata = null;
        this.showExpirationInCard_ = false;
        this.userVoteCard = null;
        this.membershipTierBenefit = null;
        this.detailsPagePromotionUrl_ = "";
        this.instantAppsInfo = null;
        this.playPassSpecialClusterCardMetadata = null;
        this.review = null;
        this.ivrMetadata = null;
        this.moduloCardMetadata = null;
        this.wideMediaMetadata = null;
        this.wideCardInfoMetadataSection = null;
        this.unknownFieldData = null;
        this.cachedSize = -1;
        return this;
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (o instanceof Annotations) {
            Annotations annotations = (Annotations) o;
            if (InternalNano.equals(this.detailsPageCluster, annotations.detailsPageCluster)) {
                SectionMetadata sectionMetadata = this.sectionCoreContent;
                if (sectionMetadata == null) {
                    if (annotations.sectionCoreContent != null) {
                        return false;
                    }
                } else if (!sectionMetadata.equals(annotations.sectionCoreContent)) {
                    return false;
                }
                SectionMetadata sectionMetadata2 = this.sectionSuggestForRating;
                if (sectionMetadata2 == null) {
                    if (annotations.sectionSuggestForRating != null) {
                        return false;
                    }
                } else if (!sectionMetadata2.equals(annotations.sectionSuggestForRating)) {
                    return false;
                }
                SectionMetadata sectionMetadata3 = this.sectionPurchaseCrossSell;
                if (sectionMetadata3 == null) {
                    if (annotations.sectionPurchaseCrossSell != null) {
                        return false;
                    }
                } else if (!sectionMetadata3.equals(annotations.sectionPurchaseCrossSell)) {
                    return false;
                }
                PlusOneData plusOneData = this.plusOneData;
                if (plusOneData == null) {
                    if (annotations.plusOneData != null) {
                        return false;
                    }
                } else if (!plusOneData.equals(annotations.plusOneData)) {
                    return false;
                }
                if (InternalNano.equals(this.warning, annotations.warning)) {
                    Warning warning = this.optimalDeviceClassWarning;
                    if (warning == null) {
                        if (annotations.optimalDeviceClassWarning != null) {
                            return false;
                        }
                    } else if (!warning.equals(annotations.optimalDeviceClassWarning)) {
                        return false;
                    }
                    Link link = this.link;
                    if (link == null) {
                        if (annotations.link != null) {
                            return false;
                        }
                    } else if (!link.equals(annotations.link)) {
                        return false;
                    }
                    Template template = this.template;
                    if (template == null) {
                        if (annotations.template != null) {
                            return false;
                        }
                    } else if (!template.equals(annotations.template)) {
                        return false;
                    }
                    if (InternalNano.equals(this.badge, annotations.badge) && InternalNano.equals(this.discoverTag, annotations.discoverTag) && InternalNano.equals(this.decideBadge, annotations.decideBadge)) {
                        Link link2 = this.externalAppLink;
                        if (link2 == null) {
                            if (annotations.externalAppLink != null) {
                                return false;
                            }
                        } else if (!link2.equals(annotations.externalAppLink)) {
                            return false;
                        }
                        ExternalAppLinkDetails externalAppLinkDetails = this.externalAppLinkDetails;
                        if (externalAppLinkDetails == null) {
                            if (annotations.externalAppLinkDetails != null) {
                                return false;
                            }
                        } else if (!externalAppLinkDetails.equals(annotations.externalAppLinkDetails)) {
                            return false;
                        }
                        if (InternalNano.equals(this.badgeForCreator, annotations.badgeForCreator) && InternalNano.equals(this.badgeForDoc, annotations.badgeForDoc) && InternalNano.equals(this.featureBadge, annotations.featureBadge) && InternalNano.equals(this.docBadgeContainer, annotations.docBadgeContainer)) {
                            Badge badge = this.badgeForContentRating;
                            if (badge == null) {
                                if (annotations.badgeForContentRating != null) {
                                    return false;
                                }
                            } else if (!badge.equals(annotations.badgeForContentRating)) {
                                return false;
                            }
                            if (InternalNano.equals(this.promotedDoc, annotations.promotedDoc) && (this.bitField0_ & 1) == (annotations.bitField0_ & 1) && this.offerNote_.equals(annotations.offerNote_) && (this.bitField0_ & 2) == (annotations.bitField0_ & 2) && this.localizedPreorderAvailableDate_.equals(annotations.localizedPreorderAvailableDate_) && InternalNano.equals(this.subscription, annotations.subscription)) {
                                SuggestionReasons suggestionReasons = this.suggestionReasons;
                                if (suggestionReasons == null) {
                                    if (annotations.suggestionReasons != null) {
                                        return false;
                                    }
                                } else if (!suggestionReasons.equals(annotations.suggestionReasons)) {
                                    return false;
                                }
                                if ((this.bitField0_ & 4) == (annotations.bitField0_ & 4) && this.privacyPolicyUrl_.equals(annotations.privacyPolicyUrl_) && InternalNano.equals(this.overflowLink, annotations.overflowLink)) {
                                    DocV2 docV2 = this.creatorDoc;
                                    if (docV2 == null) {
                                        if (annotations.creatorDoc != null) {
                                            return false;
                                        }
                                    } else if (!docV2.equals(annotations.creatorDoc)) {
                                        return false;
                                    }
                                    if ((this.bitField0_ & 8) == (annotations.bitField0_ & 8) && this.attributionHtml_.equals(annotations.attributionHtml_)) {
                                        PurchaseHistoryDetails purchaseHistoryDetails = this.purchaseHistoryDetails;
                                        if (purchaseHistoryDetails == null) {
                                            if (annotations.purchaseHistoryDetails != null) {
                                                return false;
                                            }
                                        } else if (!purchaseHistoryDetails.equals(annotations.purchaseHistoryDetails)) {
                                            return false;
                                        }
                                        MySubscriptionDetails mySubscriptionDetails = this.mySubscriptionDetails;
                                        if (mySubscriptionDetails == null) {
                                            if (annotations.mySubscriptionDetails != null) {
                                                return false;
                                            }
                                        } else if (!mySubscriptionDetails.equals(annotations.mySubscriptionDetails)) {
                                            return false;
                                        }
                                        MyRewardDetails myRewardDetails = this.myRewardDetails;
                                        if (myRewardDetails == null) {
                                            if (annotations.myRewardDetails != null) {
                                                return false;
                                            }
                                        } else if (!myRewardDetails.equals(annotations.myRewardDetails)) {
                                            return false;
                                        }
                                        if (InternalNano.equals(this.voucherInfo, annotations.voucherInfo) && (this.bitField0_ & 16) == (annotations.bitField0_ & 16) && this.applicableVoucherDescription_.equals(annotations.applicableVoucherDescription_)) {
                                            VideoAnnotations videoAnnotations = this.videoAnnotations;
                                            if (videoAnnotations == null) {
                                                if (annotations.videoAnnotations != null) {
                                                    return false;
                                                }
                                            } else if (!videoAnnotations.equals(annotations.videoAnnotations)) {
                                                return false;
                                            }
                                            SelectedChild selectedChild = this.selectedChild;
                                            if (selectedChild == null) {
                                                if (annotations.selectedChild != null) {
                                                    return false;
                                                }
                                            } else if (!selectedChild.equals(annotations.selectedChild)) {
                                                return false;
                                            }
                                            Snippet snippet = this.snippet;
                                            if (snippet == null) {
                                                if (annotations.snippet != null) {
                                                    return false;
                                                }
                                            } else if (!snippet.equals(annotations.snippet)) {
                                                return false;
                                            }
                                            int i = this.bitField0_;
                                            int i2 = i & 32;
                                            int i3 = annotations.bitField0_;
                                            if (i2 == (i3 & 32) && this.displayOfferType_ == annotations.displayOfferType_ && (i & 64) == (i3 & 64) && this.displayOfferId_.equals(annotations.displayOfferId_)) {
                                                CardSubtitleOverrideAnnotations cardSubtitleOverrideAnnotations = this.cardSubtitleOverrideAnnotations;
                                                if (cardSubtitleOverrideAnnotations == null) {
                                                    if (annotations.cardSubtitleOverrideAnnotations != null) {
                                                        return false;
                                                    }
                                                } else if (!cardSubtitleOverrideAnnotations.equals(annotations.cardSubtitleOverrideAnnotations)) {
                                                    return false;
                                                }
                                                MoviesMdpDetails moviesMdpDetails = this.moviesMdpDetails;
                                                if (moviesMdpDetails == null) {
                                                    if (annotations.moviesMdpDetails != null) {
                                                        return false;
                                                    }
                                                } else if (!moviesMdpDetails.equals(annotations.moviesMdpDetails)) {
                                                    return false;
                                                }
                                                AppsMdpDetails appsMdpDetails = this.appsMdpDetails;
                                                if (appsMdpDetails == null) {
                                                    if (annotations.appsMdpDetails != null) {
                                                        return false;
                                                    }
                                                } else if (!appsMdpDetails.equals(annotations.appsMdpDetails)) {
                                                    return false;
                                                }
                                                Advertisement advertisement = this.advertisement;
                                                if (advertisement == null) {
                                                    if (annotations.advertisement != null) {
                                                        return false;
                                                    }
                                                } else if (!advertisement.equals(annotations.advertisement)) {
                                                    return false;
                                                }
                                                EntertainmentStoryCard entertainmentStoryCard = this.entertainmentStoryCard;
                                                if (entertainmentStoryCard == null) {
                                                    if (annotations.entertainmentStoryCard != null) {
                                                        return false;
                                                    }
                                                } else if (!entertainmentStoryCard.equals(annotations.entertainmentStoryCard)) {
                                                    return false;
                                                }
                                                PiccardData piccardData = this.piccardData;
                                                if (piccardData == null) {
                                                    if (annotations.piccardData != null) {
                                                        return false;
                                                    }
                                                } else if (!piccardData.equals(annotations.piccardData)) {
                                                    return false;
                                                }
                                                GameInfo gameInfo = this.gameInfo;
                                                if (gameInfo == null) {
                                                    if (annotations.gameInfo != null) {
                                                        return false;
                                                    }
                                                } else if (!gameInfo.equals(annotations.gameInfo)) {
                                                    return false;
                                                }
                                                IapData iapData = this.iapData;
                                                if (iapData == null) {
                                                    if (annotations.iapData != null) {
                                                        return false;
                                                    }
                                                } else if (!iapData.equals(annotations.iapData)) {
                                                    return false;
                                                }
                                                TagLinkDocumentAnnotation tagLinkDocumentAnnotation = this.tagLinkDocumentAnnotation;
                                                if (tagLinkDocumentAnnotation == null) {
                                                    if (annotations.tagLinkDocumentAnnotation != null) {
                                                        return false;
                                                    }
                                                } else if (!tagLinkDocumentAnnotation.equals(annotations.tagLinkDocumentAnnotation)) {
                                                    return false;
                                                }
                                                if ((this.bitField0_ & 128) == (annotations.bitField0_ & 128) && this.purchaseDisambiguationMessage_.equals(annotations.purchaseDisambiguationMessage_)) {
                                                    EditorialPageAppDetails editorialPageAppDetails = this.editorialPageAppDetails;
                                                    if (editorialPageAppDetails == null) {
                                                        if (annotations.editorialPageAppDetails != null) {
                                                            return false;
                                                        }
                                                    } else if (!editorialPageAppDetails.equals(annotations.editorialPageAppDetails)) {
                                                        return false;
                                                    }
                                                    LiveOpsMetadata liveOpsMetadata = this.liveOpsMetadata;
                                                    if (liveOpsMetadata == null) {
                                                        if (annotations.liveOpsMetadata != null) {
                                                            return false;
                                                        }
                                                    } else if (!liveOpsMetadata.equals(annotations.liveOpsMetadata)) {
                                                        return false;
                                                    }
                                                    EditorsChoiceV2CardMetadata editorsChoiceV2CardMetadata = this.editorsChoiceV2CardMetadata;
                                                    if (editorsChoiceV2CardMetadata == null) {
                                                        if (annotations.editorsChoiceV2CardMetadata != null) {
                                                            return false;
                                                        }
                                                    } else if (!editorsChoiceV2CardMetadata.equals(annotations.editorsChoiceV2CardMetadata)) {
                                                        return false;
                                                    }
                                                    ScreenshotsCardMetadata screenshotsCardMetadata = this.screenshotsCardMetadata;
                                                    if (screenshotsCardMetadata == null) {
                                                        if (annotations.screenshotsCardMetadata != null) {
                                                            return false;
                                                        }
                                                    } else if (!screenshotsCardMetadata.equals(annotations.screenshotsCardMetadata)) {
                                                        return false;
                                                    }
                                                    InlineStream inlineStream = this.postInstallInlineStream;
                                                    if (inlineStream == null) {
                                                        if (annotations.postInstallInlineStream != null) {
                                                            return false;
                                                        }
                                                    } else if (!inlineStream.equals(annotations.postInstallInlineStream)) {
                                                        return false;
                                                    }
                                                    TopChartRankingInfo topChartRankingInfo = this.topChartRankingInfo;
                                                    if (topChartRankingInfo == null) {
                                                        if (annotations.topChartRankingInfo != null) {
                                                            return false;
                                                        }
                                                    } else if (!topChartRankingInfo.equals(annotations.topChartRankingInfo)) {
                                                        return false;
                                                    }
                                                    if ((this.bitField0_ & 256) == (annotations.bitField0_ & 256) && this.localizedCategoryName_.equals(annotations.localizedCategoryName_)) {
                                                        ReEngagementInfo reEngagementInfo = this.reEngagementInfo;
                                                        if (reEngagementInfo == null) {
                                                            if (annotations.reEngagementInfo != null) {
                                                                return false;
                                                            }
                                                        } else if (!reEngagementInfo.equals(annotations.reEngagementInfo)) {
                                                            return false;
                                                        }
                                                        FloatingHighlightsRowBanner floatingHighlightsRowBanner = this.floatingHighlightsRowBanner;
                                                        if (floatingHighlightsRowBanner == null) {
                                                            if (annotations.floatingHighlightsRowBanner != null) {
                                                                return false;
                                                            }
                                                        } else if (!floatingHighlightsRowBanner.equals(annotations.floatingHighlightsRowBanner)) {
                                                            return false;
                                                        }
                                                        ComparableAppLinkingInfo comparableAppLinkingInfo = this.comparableAppLinkingInfo;
                                                        if (comparableAppLinkingInfo == null) {
                                                            if (annotations.comparableAppLinkingInfo != null) {
                                                                return false;
                                                            }
                                                        } else if (!comparableAppLinkingInfo.equals(annotations.comparableAppLinkingInfo)) {
                                                            return false;
                                                        }
                                                        MembershipPromotion membershipPromotion = this.membershipPromotion;
                                                        if (membershipPromotion == null) {
                                                            if (annotations.membershipPromotion != null) {
                                                                return false;
                                                            }
                                                        } else if (!membershipPromotion.equals(annotations.membershipPromotion)) {
                                                            return false;
                                                        }
                                                        PointsTransaction pointsTransaction = this.pointsTransaction;
                                                        if (pointsTransaction == null) {
                                                            if (annotations.pointsTransaction != null) {
                                                                return false;
                                                            }
                                                        } else if (!pointsTransaction.equals(annotations.pointsTransaction)) {
                                                            return false;
                                                        }
                                                        InlineVideoCardMetadata inlineVideoCardMetadata = this.inlineVideoCardMetadata;
                                                        if (inlineVideoCardMetadata == null) {
                                                            if (annotations.inlineVideoCardMetadata != null) {
                                                                return false;
                                                            }
                                                        } else if (!inlineVideoCardMetadata.equals(annotations.inlineVideoCardMetadata)) {
                                                            return false;
                                                        }
                                                        LoyaltySignupTierCard loyaltySignupTierCard = this.loyaltySignupTierCard;
                                                        if (loyaltySignupTierCard == null) {
                                                            if (annotations.loyaltySignupTierCard != null) {
                                                                return false;
                                                            }
                                                        } else if (!loyaltySignupTierCard.equals(annotations.loyaltySignupTierCard)) {
                                                            return false;
                                                        }
                                                        LiveOpsV2Event liveOpsV2Event = this.liveOpsClusterCardData;
                                                        if (liveOpsV2Event == null) {
                                                            if (annotations.liveOpsClusterCardData != null) {
                                                                return false;
                                                            }
                                                        } else if (!liveOpsV2Event.equals(annotations.liveOpsClusterCardData)) {
                                                            return false;
                                                        }
                                                        if ((this.bitField0_ & NotificationCompat.FLAG_GROUP_SUMMARY) == (annotations.bitField0_ & NotificationCompat.FLAG_GROUP_SUMMARY) && this.dEPRECATEDCardSubtitleOverride_.equals(annotations.dEPRECATEDCardSubtitleOverride_) && (this.bitField0_ & 1024) == (annotations.bitField0_ & 1024) && this.piccardIntentUrl_.equals(annotations.piccardIntentUrl_) && (this.bitField0_ & 2048) == (annotations.bitField0_ & 2048) && this.liveOpsUrl_.equals(annotations.liveOpsUrl_)) {
                                                            AppsModularMdpMetadata appsModularMdpMetadata = this.appsModularMdpMetadata;
                                                            if (appsModularMdpMetadata == null) {
                                                                if (annotations.appsModularMdpMetadata != null) {
                                                                    return false;
                                                                }
                                                            } else if (!appsModularMdpMetadata.equals(annotations.appsModularMdpMetadata)) {
                                                                return false;
                                                            }
                                                            if ((this.bitField0_ & 4096) == (annotations.bitField0_ & 4096) && this.showExpirationInCard_ == annotations.showExpirationInCard_) {
                                                                UserVoteCard userVoteCard = this.userVoteCard;
                                                                if (userVoteCard == null) {
                                                                    if (annotations.userVoteCard != null) {
                                                                        return false;
                                                                    }
                                                                } else if (!userVoteCard.equals(annotations.userVoteCard)) {
                                                                    return false;
                                                                }
                                                                MembershipTierBenefit membershipTierBenefit = this.membershipTierBenefit;
                                                                if (membershipTierBenefit == null) {
                                                                    if (annotations.membershipTierBenefit != null) {
                                                                        return false;
                                                                    }
                                                                } else if (!membershipTierBenefit.equals(annotations.membershipTierBenefit)) {
                                                                    return false;
                                                                }
                                                                if ((this.bitField0_ & FragmentTransaction.TRANSIT_EXIT_MASK) == (annotations.bitField0_ & FragmentTransaction.TRANSIT_EXIT_MASK) && this.detailsPagePromotionUrl_.equals(annotations.detailsPagePromotionUrl_)) {
                                                                    InstantAppsInfo instantAppsInfo = this.instantAppsInfo;
                                                                    if (instantAppsInfo == null) {
                                                                        if (annotations.instantAppsInfo != null) {
                                                                            return false;
                                                                        }
                                                                    } else if (!instantAppsInfo.equals(annotations.instantAppsInfo)) {
                                                                        return false;
                                                                    }
                                                                    PlayPassSpecialClusterCardMetadata playPassSpecialClusterCardMetadata = this.playPassSpecialClusterCardMetadata;
                                                                    if (playPassSpecialClusterCardMetadata == null) {
                                                                        if (annotations.playPassSpecialClusterCardMetadata != null) {
                                                                            return false;
                                                                        }
                                                                    } else if (!playPassSpecialClusterCardMetadata.equals(annotations.playPassSpecialClusterCardMetadata)) {
                                                                        return false;
                                                                    }
                                                                    Review review = this.review;
                                                                    if (review == null) {
                                                                        if (annotations.review != null) {
                                                                            return false;
                                                                        }
                                                                    } else if (!review.equals(annotations.review)) {
                                                                        return false;
                                                                    }
                                                                    ImmersiveVideoRowMetadata immersiveVideoRowMetadata = this.ivrMetadata;
                                                                    if (immersiveVideoRowMetadata == null) {
                                                                        if (annotations.ivrMetadata != null) {
                                                                            return false;
                                                                        }
                                                                    } else if (!immersiveVideoRowMetadata.equals(annotations.ivrMetadata)) {
                                                                        return false;
                                                                    }
                                                                    ModuloCardMetadata moduloCardMetadata = this.moduloCardMetadata;
                                                                    if (moduloCardMetadata == null) {
                                                                        if (annotations.moduloCardMetadata != null) {
                                                                            return false;
                                                                        }
                                                                    } else if (!moduloCardMetadata.equals(annotations.moduloCardMetadata)) {
                                                                        return false;
                                                                    }
                                                                    WideMediaMetadata wideMediaMetadata = this.wideMediaMetadata;
                                                                    if (wideMediaMetadata == null) {
                                                                        if (annotations.wideMediaMetadata != null) {
                                                                            return false;
                                                                        }
                                                                    } else if (!wideMediaMetadata.equals(annotations.wideMediaMetadata)) {
                                                                        return false;
                                                                    }
                                                                    WideCardInfoMetadataSection wideCardInfoMetadataSection = this.wideCardInfoMetadataSection;
                                                                    if (wideCardInfoMetadataSection == null) {
                                                                        if (annotations.wideCardInfoMetadataSection != null) {
                                                                            return false;
                                                                        }
                                                                    } else if (!wideCardInfoMetadataSection.equals(annotations.wideCardInfoMetadataSection)) {
                                                                        return false;
                                                                    }
                                                                    if (this.unknownFieldData == null || this.unknownFieldData.isEmpty()) {
                                                                        return annotations.unknownFieldData == null || annotations.unknownFieldData.isEmpty();
                                                                    }
                                                                    return this.unknownFieldData.equals(annotations.unknownFieldData);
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
        int hashCode = ((527 + getClass().getName().hashCode()) * 31) + InternalNano.hashCode(this.detailsPageCluster);
        SectionMetadata sectionMetadata = this.sectionCoreContent;
        int i = 0;
        int hashCode2 = (hashCode * 31) + (sectionMetadata == null ? 0 : sectionMetadata.hashCode());
        SectionMetadata sectionMetadata2 = this.sectionSuggestForRating;
        int hashCode3 = (hashCode2 * 31) + (sectionMetadata2 == null ? 0 : sectionMetadata2.hashCode());
        SectionMetadata sectionMetadata3 = this.sectionPurchaseCrossSell;
        int hashCode4 = (hashCode3 * 31) + (sectionMetadata3 == null ? 0 : sectionMetadata3.hashCode());
        PlusOneData plusOneData = this.plusOneData;
        int hashCode5 = (((hashCode4 * 31) + (plusOneData == null ? 0 : plusOneData.hashCode())) * 31) + InternalNano.hashCode(this.warning);
        Warning warning = this.optimalDeviceClassWarning;
        int hashCode6 = (hashCode5 * 31) + (warning == null ? 0 : warning.hashCode());
        Link link = this.link;
        int hashCode7 = (hashCode6 * 31) + (link == null ? 0 : link.hashCode());
        Template template = this.template;
        int hashCode8 = (((((((hashCode7 * 31) + (template == null ? 0 : template.hashCode())) * 31) + InternalNano.hashCode(this.badge)) * 31) + InternalNano.hashCode(this.discoverTag)) * 31) + InternalNano.hashCode(this.decideBadge);
        Link link2 = this.externalAppLink;
        int hashCode9 = (hashCode8 * 31) + (link2 == null ? 0 : link2.hashCode());
        ExternalAppLinkDetails externalAppLinkDetails = this.externalAppLinkDetails;
        int hashCode10 = (((((((((hashCode9 * 31) + (externalAppLinkDetails == null ? 0 : externalAppLinkDetails.hashCode())) * 31) + InternalNano.hashCode(this.badgeForCreator)) * 31) + InternalNano.hashCode(this.badgeForDoc)) * 31) + InternalNano.hashCode(this.featureBadge)) * 31) + InternalNano.hashCode(this.docBadgeContainer);
        Badge badge = this.badgeForContentRating;
        int hashCode11 = (((((((((hashCode10 * 31) + (badge == null ? 0 : badge.hashCode())) * 31) + InternalNano.hashCode(this.promotedDoc)) * 31) + this.offerNote_.hashCode()) * 31) + this.localizedPreorderAvailableDate_.hashCode()) * 31) + InternalNano.hashCode(this.subscription);
        SuggestionReasons suggestionReasons = this.suggestionReasons;
        int hashCode12 = (((((hashCode11 * 31) + (suggestionReasons == null ? 0 : suggestionReasons.hashCode())) * 31) + this.privacyPolicyUrl_.hashCode()) * 31) + InternalNano.hashCode(this.overflowLink);
        DocV2 docV2 = this.creatorDoc;
        int hashCode13 = (((hashCode12 * 31) + (docV2 == null ? 0 : docV2.hashCode())) * 31) + this.attributionHtml_.hashCode();
        PurchaseHistoryDetails purchaseHistoryDetails = this.purchaseHistoryDetails;
        int hashCode14 = (hashCode13 * 31) + (purchaseHistoryDetails == null ? 0 : purchaseHistoryDetails.hashCode());
        MySubscriptionDetails mySubscriptionDetails = this.mySubscriptionDetails;
        int hashCode15 = (hashCode14 * 31) + (mySubscriptionDetails == null ? 0 : mySubscriptionDetails.hashCode());
        MyRewardDetails myRewardDetails = this.myRewardDetails;
        int hashCode16 = (((((hashCode15 * 31) + (myRewardDetails == null ? 0 : myRewardDetails.hashCode())) * 31) + InternalNano.hashCode(this.voucherInfo)) * 31) + this.applicableVoucherDescription_.hashCode();
        VideoAnnotations videoAnnotations = this.videoAnnotations;
        int hashCode17 = (hashCode16 * 31) + (videoAnnotations == null ? 0 : videoAnnotations.hashCode());
        SelectedChild selectedChild = this.selectedChild;
        int hashCode18 = (hashCode17 * 31) + (selectedChild == null ? 0 : selectedChild.hashCode());
        Snippet snippet = this.snippet;
        int hashCode19 = (hashCode18 * 31) + (snippet == null ? 0 : snippet.hashCode());
        Integer num = this.displayOfferType_;
        if (num != null) {
            hashCode19 = (hashCode19 * 31) + num.intValue();
        }
        int hashCode20 = (hashCode19 * 31) + this.displayOfferId_.hashCode();
        CardSubtitleOverrideAnnotations cardSubtitleOverrideAnnotations = this.cardSubtitleOverrideAnnotations;
        int hashCode21 = (hashCode20 * 31) + (cardSubtitleOverrideAnnotations == null ? 0 : cardSubtitleOverrideAnnotations.hashCode());
        MoviesMdpDetails moviesMdpDetails = this.moviesMdpDetails;
        int hashCode22 = (hashCode21 * 31) + (moviesMdpDetails == null ? 0 : moviesMdpDetails.hashCode());
        AppsMdpDetails appsMdpDetails = this.appsMdpDetails;
        int hashCode23 = (hashCode22 * 31) + (appsMdpDetails == null ? 0 : appsMdpDetails.hashCode());
        Advertisement advertisement = this.advertisement;
        int hashCode24 = (hashCode23 * 31) + (advertisement == null ? 0 : advertisement.hashCode());
        EntertainmentStoryCard entertainmentStoryCard = this.entertainmentStoryCard;
        int hashCode25 = (hashCode24 * 31) + (entertainmentStoryCard == null ? 0 : entertainmentStoryCard.hashCode());
        PiccardData piccardData = this.piccardData;
        int hashCode26 = (hashCode25 * 31) + (piccardData == null ? 0 : piccardData.hashCode());
        GameInfo gameInfo = this.gameInfo;
        int hashCode27 = (hashCode26 * 31) + (gameInfo == null ? 0 : gameInfo.hashCode());
        IapData iapData = this.iapData;
        int hashCode28 = (hashCode27 * 31) + (iapData == null ? 0 : iapData.hashCode());
        TagLinkDocumentAnnotation tagLinkDocumentAnnotation = this.tagLinkDocumentAnnotation;
        int hashCode29 = (((hashCode28 * 31) + (tagLinkDocumentAnnotation == null ? 0 : tagLinkDocumentAnnotation.hashCode())) * 31) + this.purchaseDisambiguationMessage_.hashCode();
        EditorialPageAppDetails editorialPageAppDetails = this.editorialPageAppDetails;
        int hashCode30 = (hashCode29 * 31) + (editorialPageAppDetails == null ? 0 : editorialPageAppDetails.hashCode());
        LiveOpsMetadata liveOpsMetadata = this.liveOpsMetadata;
        int hashCode31 = (hashCode30 * 31) + (liveOpsMetadata == null ? 0 : liveOpsMetadata.hashCode());
        EditorsChoiceV2CardMetadata editorsChoiceV2CardMetadata = this.editorsChoiceV2CardMetadata;
        int hashCode32 = (hashCode31 * 31) + (editorsChoiceV2CardMetadata == null ? 0 : editorsChoiceV2CardMetadata.hashCode());
        ScreenshotsCardMetadata screenshotsCardMetadata = this.screenshotsCardMetadata;
        int hashCode33 = (hashCode32 * 31) + (screenshotsCardMetadata == null ? 0 : screenshotsCardMetadata.hashCode());
        InlineStream inlineStream = this.postInstallInlineStream;
        int hashCode34 = (hashCode33 * 31) + (inlineStream == null ? 0 : inlineStream.hashCode());
        TopChartRankingInfo topChartRankingInfo = this.topChartRankingInfo;
        int hashCode35 = (((hashCode34 * 31) + (topChartRankingInfo == null ? 0 : topChartRankingInfo.hashCode())) * 31) + this.localizedCategoryName_.hashCode();
        ReEngagementInfo reEngagementInfo = this.reEngagementInfo;
        int hashCode36 = (hashCode35 * 31) + (reEngagementInfo == null ? 0 : reEngagementInfo.hashCode());
        FloatingHighlightsRowBanner floatingHighlightsRowBanner = this.floatingHighlightsRowBanner;
        int hashCode37 = (hashCode36 * 31) + (floatingHighlightsRowBanner == null ? 0 : floatingHighlightsRowBanner.hashCode());
        ComparableAppLinkingInfo comparableAppLinkingInfo = this.comparableAppLinkingInfo;
        int hashCode38 = (hashCode37 * 31) + (comparableAppLinkingInfo == null ? 0 : comparableAppLinkingInfo.hashCode());
        MembershipPromotion membershipPromotion = this.membershipPromotion;
        int hashCode39 = (hashCode38 * 31) + (membershipPromotion == null ? 0 : membershipPromotion.hashCode());
        PointsTransaction pointsTransaction = this.pointsTransaction;
        int hashCode40 = (hashCode39 * 31) + (pointsTransaction == null ? 0 : pointsTransaction.hashCode());
        InlineVideoCardMetadata inlineVideoCardMetadata = this.inlineVideoCardMetadata;
        int hashCode41 = (hashCode40 * 31) + (inlineVideoCardMetadata == null ? 0 : inlineVideoCardMetadata.hashCode());
        LoyaltySignupTierCard loyaltySignupTierCard = this.loyaltySignupTierCard;
        int hashCode42 = (hashCode41 * 31) + (loyaltySignupTierCard == null ? 0 : loyaltySignupTierCard.hashCode());
        LiveOpsV2Event liveOpsV2Event = this.liveOpsClusterCardData;
        int hashCode43 = (((((((hashCode42 * 31) + (liveOpsV2Event == null ? 0 : liveOpsV2Event.hashCode())) * 31) + this.dEPRECATEDCardSubtitleOverride_.hashCode()) * 31) + this.piccardIntentUrl_.hashCode()) * 31) + this.liveOpsUrl_.hashCode();
        AppsModularMdpMetadata appsModularMdpMetadata = this.appsModularMdpMetadata;
        int hashCode44 = (((hashCode43 * 31) + (appsModularMdpMetadata == null ? 0 : appsModularMdpMetadata.hashCode())) * 31) + (this.showExpirationInCard_ ? 1231 : 1237);
        UserVoteCard userVoteCard = this.userVoteCard;
        int hashCode45 = (hashCode44 * 31) + (userVoteCard == null ? 0 : userVoteCard.hashCode());
        MembershipTierBenefit membershipTierBenefit = this.membershipTierBenefit;
        int hashCode46 = (((hashCode45 * 31) + (membershipTierBenefit == null ? 0 : membershipTierBenefit.hashCode())) * 31) + this.detailsPagePromotionUrl_.hashCode();
        InstantAppsInfo instantAppsInfo = this.instantAppsInfo;
        int hashCode47 = (hashCode46 * 31) + (instantAppsInfo == null ? 0 : instantAppsInfo.hashCode());
        PlayPassSpecialClusterCardMetadata playPassSpecialClusterCardMetadata = this.playPassSpecialClusterCardMetadata;
        int hashCode48 = (hashCode47 * 31) + (playPassSpecialClusterCardMetadata == null ? 0 : playPassSpecialClusterCardMetadata.hashCode());
        Review review = this.review;
        int hashCode49 = (hashCode48 * 31) + (review == null ? 0 : review.hashCode());
        ImmersiveVideoRowMetadata immersiveVideoRowMetadata = this.ivrMetadata;
        int hashCode50 = (hashCode49 * 31) + (immersiveVideoRowMetadata == null ? 0 : immersiveVideoRowMetadata.hashCode());
        ModuloCardMetadata moduloCardMetadata = this.moduloCardMetadata;
        int hashCode51 = (hashCode50 * 31) + (moduloCardMetadata == null ? 0 : moduloCardMetadata.hashCode());
        WideMediaMetadata wideMediaMetadata = this.wideMediaMetadata;
        int hashCode52 = (hashCode51 * 31) + (wideMediaMetadata == null ? 0 : wideMediaMetadata.hashCode());
        WideCardInfoMetadataSection wideCardInfoMetadataSection = this.wideCardInfoMetadataSection;
        int hashCode53 = ((hashCode52 * 31) + (wideCardInfoMetadataSection == null ? 0 : wideCardInfoMetadataSection.hashCode())) * 31;
        if (this.unknownFieldData != null && !this.unknownFieldData.isEmpty()) {
            i = this.unknownFieldData.hashCode();
        }
        return hashCode53 + i;
    }

    @Override // com.google.protobuf.nano.ExtendableMessageNano, com.google.protobuf.nano.MessageNano
    public void writeTo(CodedOutputByteBufferNano output) throws IOException {
        Integer num;
        PlusOneData plusOneData = this.plusOneData;
        if (plusOneData != null) {
            output.writeMessageLite(3, plusOneData);
        }
        Warning[] warningArr = this.warning;
        int i = 0;
        if (warningArr != null && warningArr.length > 0) {
            int i2 = 0;
            while (true) {
                Warning[] warningArr2 = this.warning;
                if (i2 >= warningArr2.length) {
                    break;
                }
                Warning warning = warningArr2[i2];
                if (warning != null) {
                    output.writeMessageLite(4, warning);
                }
                i2++;
            }
        }
        SectionMetadata sectionMetadata = this.sectionCoreContent;
        if (sectionMetadata != null) {
            output.writeMessageLite(6, sectionMetadata);
        }
        Template template = this.template;
        if (template != null) {
            output.writeMessage(7, template);
        }
        Badge[] badgeArr = this.badgeForCreator;
        if (badgeArr != null && badgeArr.length > 0) {
            int i3 = 0;
            while (true) {
                Badge[] badgeArr2 = this.badgeForCreator;
                if (i3 >= badgeArr2.length) {
                    break;
                }
                Badge badge = badgeArr2[i3];
                if (badge != null) {
                    output.writeMessageLite(8, badge);
                }
                i3++;
            }
        }
        Badge[] badgeArr3 = this.badgeForDoc;
        if (badgeArr3 != null && badgeArr3.length > 0) {
            int i4 = 0;
            while (true) {
                Badge[] badgeArr4 = this.badgeForDoc;
                if (i4 >= badgeArr4.length) {
                    break;
                }
                Badge badge2 = badgeArr4[i4];
                if (badge2 != null) {
                    output.writeMessageLite(9, badge2);
                }
                i4++;
            }
        }
        Link link = this.link;
        if (link != null) {
            output.writeMessage(10, link);
        }
        PromotedDoc[] promotedDocArr = this.promotedDoc;
        if (promotedDocArr != null && promotedDocArr.length > 0) {
            int i5 = 0;
            while (true) {
                PromotedDoc[] promotedDocArr2 = this.promotedDoc;
                if (i5 >= promotedDocArr2.length) {
                    break;
                }
                PromotedDoc promotedDoc = promotedDocArr2[i5];
                if (promotedDoc != null) {
                    output.writeMessageLite(13, promotedDoc);
                }
                i5++;
            }
        }
        if ((this.bitField0_ & 1) != 0) {
            output.writeString(14, this.offerNote_);
        }
        DocV2[] docV2Arr = this.subscription;
        if (docV2Arr != null && docV2Arr.length > 0) {
            int i6 = 0;
            while (true) {
                DocV2[] docV2Arr2 = this.subscription;
                if (i6 >= docV2Arr2.length) {
                    break;
                }
                DocV2 docV2 = docV2Arr2[i6];
                if (docV2 != null) {
                    output.writeMessage(16, docV2);
                }
                i6++;
            }
        }
        if ((this.bitField0_ & 4) != 0) {
            output.writeString(18, this.privacyPolicyUrl_);
        }
        SuggestionReasons suggestionReasons = this.suggestionReasons;
        if (suggestionReasons != null) {
            output.writeMessageLite(19, suggestionReasons);
        }
        Warning warning2 = this.optimalDeviceClassWarning;
        if (warning2 != null) {
            output.writeMessageLite(20, warning2);
        }
        BadgeContainer[] badgeContainerArr = this.docBadgeContainer;
        if (badgeContainerArr != null && badgeContainerArr.length > 0) {
            int i7 = 0;
            while (true) {
                BadgeContainer[] badgeContainerArr2 = this.docBadgeContainer;
                if (i7 >= badgeContainerArr2.length) {
                    break;
                }
                BadgeContainer badgeContainer = badgeContainerArr2[i7];
                if (badgeContainer != null) {
                    output.writeMessageLite(21, badgeContainer);
                }
                i7++;
            }
        }
        SectionMetadata sectionMetadata2 = this.sectionSuggestForRating;
        if (sectionMetadata2 != null) {
            output.writeMessageLite(22, sectionMetadata2);
        }
        SectionMetadata sectionMetadata3 = this.sectionPurchaseCrossSell;
        if (sectionMetadata3 != null) {
            output.writeMessageLite(24, sectionMetadata3);
        }
        OverflowLink[] overflowLinkArr = this.overflowLink;
        if (overflowLinkArr != null && overflowLinkArr.length > 0) {
            int i8 = 0;
            while (true) {
                OverflowLink[] overflowLinkArr2 = this.overflowLink;
                if (i8 >= overflowLinkArr2.length) {
                    break;
                }
                OverflowLink overflowLink = overflowLinkArr2[i8];
                if (overflowLink != null) {
                    output.writeMessage(25, overflowLink);
                }
                i8++;
            }
        }
        DocV2 docV22 = this.creatorDoc;
        if (docV22 != null) {
            output.writeMessage(26, docV22);
        }
        if ((this.bitField0_ & 8) != 0) {
            output.writeString(27, this.attributionHtml_);
        }
        PurchaseHistoryDetails purchaseHistoryDetails = this.purchaseHistoryDetails;
        if (purchaseHistoryDetails != null) {
            output.writeMessage(28, purchaseHistoryDetails);
        }
        Badge badge3 = this.badgeForContentRating;
        if (badge3 != null) {
            output.writeMessageLite(29, badge3);
        }
        VoucherInfo[] voucherInfoArr = this.voucherInfo;
        if (voucherInfoArr != null && voucherInfoArr.length > 0) {
            int i9 = 0;
            while (true) {
                VoucherInfo[] voucherInfoArr2 = this.voucherInfo;
                if (i9 >= voucherInfoArr2.length) {
                    break;
                }
                VoucherInfo voucherInfo = voucherInfoArr2[i9];
                if (voucherInfo != null) {
                    output.writeMessage(30, voucherInfo);
                }
                i9++;
            }
        }
        if ((this.bitField0_ & 16) != 0) {
            output.writeString(33, this.applicableVoucherDescription_);
        }
        SectionMetadata[] sectionMetadataArr = this.detailsPageCluster;
        if (sectionMetadataArr != null && sectionMetadataArr.length > 0) {
            int i10 = 0;
            while (true) {
                SectionMetadata[] sectionMetadataArr2 = this.detailsPageCluster;
                if (i10 >= sectionMetadataArr2.length) {
                    break;
                }
                SectionMetadata sectionMetadata4 = sectionMetadataArr2[i10];
                if (sectionMetadata4 != null) {
                    output.writeMessageLite(34, sectionMetadata4);
                }
                i10++;
            }
        }
        VideoAnnotations videoAnnotations = this.videoAnnotations;
        if (videoAnnotations != null) {
            output.writeMessageLite(35, videoAnnotations);
        }
        MySubscriptionDetails mySubscriptionDetails = this.mySubscriptionDetails;
        if (mySubscriptionDetails != null) {
            output.writeMessage(37, mySubscriptionDetails);
        }
        MyRewardDetails myRewardDetails = this.myRewardDetails;
        if (myRewardDetails != null) {
            output.writeMessage(38, myRewardDetails);
        }
        Badge[] badgeArr5 = this.featureBadge;
        if (badgeArr5 != null && badgeArr5.length > 0) {
            int i11 = 0;
            while (true) {
                Badge[] badgeArr6 = this.featureBadge;
                if (i11 >= badgeArr6.length) {
                    break;
                }
                Badge badge4 = badgeArr6[i11];
                if (badge4 != null) {
                    output.writeMessageLite(39, badge4);
                }
                i11++;
            }
        }
        SelectedChild selectedChild = this.selectedChild;
        if (selectedChild != null) {
            output.writeMessageLite(40, selectedChild);
        }
        Snippet snippet = this.snippet;
        if (snippet != null) {
            output.writeMessageLite(42, snippet);
        }
        if ((this.bitField0_ & 32) != 0 && (num = this.displayOfferType_) != null) {
            output.writeInt32(44, num.intValue());
        }
        if ((this.bitField0_ & NotificationCompat.FLAG_GROUP_SUMMARY) != 0) {
            output.writeString(45, this.dEPRECATEDCardSubtitleOverride_);
        }
        MoviesMdpDetails moviesMdpDetails = this.moviesMdpDetails;
        if (moviesMdpDetails != null) {
            output.writeMessageLite(46, moviesMdpDetails);
        }
        CardSubtitleOverrideAnnotations cardSubtitleOverrideAnnotations = this.cardSubtitleOverrideAnnotations;
        if (cardSubtitleOverrideAnnotations != null) {
            output.writeMessageLite(47, cardSubtitleOverrideAnnotations);
        }
        AppsMdpDetails appsMdpDetails = this.appsMdpDetails;
        if (appsMdpDetails != null) {
            output.writeMessageLite(48, appsMdpDetails);
        }
        if ((this.bitField0_ & 1024) != 0) {
            output.writeString(49, this.piccardIntentUrl_);
        }
        Advertisement advertisement = this.advertisement;
        if (advertisement != null) {
            output.writeMessageLite(50, advertisement);
        }
        EntertainmentStoryCard entertainmentStoryCard = this.entertainmentStoryCard;
        if (entertainmentStoryCard != null) {
            output.writeMessageLite(51, entertainmentStoryCard);
        }
        PiccardData piccardData = this.piccardData;
        if (piccardData != null) {
            output.writeMessageLite(52, piccardData);
        }
        GameInfo gameInfo = this.gameInfo;
        if (gameInfo != null) {
            output.writeMessageLite(53, gameInfo);
        }
        Badge[] badgeArr7 = this.badge;
        if (badgeArr7 != null && badgeArr7.length > 0) {
            int i12 = 0;
            while (true) {
                Badge[] badgeArr8 = this.badge;
                if (i12 >= badgeArr8.length) {
                    break;
                }
                Badge badge5 = badgeArr8[i12];
                if (badge5 != null) {
                    output.writeMessageLite(54, badge5);
                }
                i12++;
            }
        }
        IapData iapData = this.iapData;
        if (iapData != null) {
            output.writeMessage(55, iapData);
        }
        TagLinkDocumentAnnotation tagLinkDocumentAnnotation = this.tagLinkDocumentAnnotation;
        if (tagLinkDocumentAnnotation != null) {
            output.writeMessageLite(56, tagLinkDocumentAnnotation);
        }
        if ((this.bitField0_ & 128) != 0) {
            output.writeString(57, this.purchaseDisambiguationMessage_);
        }
        if ((this.bitField0_ & 64) != 0) {
            output.writeString(59, this.displayOfferId_);
        }
        EditorialPageAppDetails editorialPageAppDetails = this.editorialPageAppDetails;
        if (editorialPageAppDetails != null) {
            output.writeMessageLite(60, editorialPageAppDetails);
        }
        LiveOpsMetadata liveOpsMetadata = this.liveOpsMetadata;
        if (liveOpsMetadata != null) {
            output.writeMessageLite(61, liveOpsMetadata);
        }
        EditorsChoiceV2CardMetadata editorsChoiceV2CardMetadata = this.editorsChoiceV2CardMetadata;
        if (editorsChoiceV2CardMetadata != null) {
            output.writeMessageLite(62, editorsChoiceV2CardMetadata);
        }
        ScreenshotsCardMetadata screenshotsCardMetadata = this.screenshotsCardMetadata;
        if (screenshotsCardMetadata != null) {
            output.writeMessageLite(63, screenshotsCardMetadata);
        }
        InlineStream inlineStream = this.postInstallInlineStream;
        if (inlineStream != null) {
            output.writeMessageLite(64, inlineStream);
        }
        TopChartRankingInfo topChartRankingInfo = this.topChartRankingInfo;
        if (topChartRankingInfo != null) {
            output.writeMessage(65, topChartRankingInfo);
        }
        if ((this.bitField0_ & 256) != 0) {
            output.writeString(66, this.localizedCategoryName_);
        }
        ReEngagementInfo reEngagementInfo = this.reEngagementInfo;
        if (reEngagementInfo != null) {
            output.writeMessage(67, reEngagementInfo);
        }
        FloatingHighlightsRowBanner floatingHighlightsRowBanner = this.floatingHighlightsRowBanner;
        if (floatingHighlightsRowBanner != null) {
            output.writeMessageLite(68, floatingHighlightsRowBanner);
        }
        ComparableAppLinkingInfo comparableAppLinkingInfo = this.comparableAppLinkingInfo;
        if (comparableAppLinkingInfo != null) {
            output.writeMessage(70, comparableAppLinkingInfo);
        }
        DiscoverTag[] discoverTagArr = this.discoverTag;
        if (discoverTagArr != null && discoverTagArr.length > 0) {
            int i13 = 0;
            while (true) {
                DiscoverTag[] discoverTagArr2 = this.discoverTag;
                if (i13 >= discoverTagArr2.length) {
                    break;
                }
                DiscoverTag discoverTag = discoverTagArr2[i13];
                if (discoverTag != null) {
                    output.writeMessage(71, discoverTag);
                }
                i13++;
            }
        }
        DecideBadge[] decideBadgeArr = this.decideBadge;
        if (decideBadgeArr != null && decideBadgeArr.length > 0) {
            while (true) {
                DecideBadge[] decideBadgeArr2 = this.decideBadge;
                if (i >= decideBadgeArr2.length) {
                    break;
                }
                DecideBadge decideBadge = decideBadgeArr2[i];
                if (decideBadge != null) {
                    output.writeMessage(72, decideBadge);
                }
                i++;
            }
        }
        MembershipPromotion membershipPromotion = this.membershipPromotion;
        if (membershipPromotion != null) {
            output.writeMessageLite(73, membershipPromotion);
        }
        PointsTransaction pointsTransaction = this.pointsTransaction;
        if (pointsTransaction != null) {
            output.writeMessageLite(74, pointsTransaction);
        }
        Link link2 = this.externalAppLink;
        if (link2 != null) {
            output.writeMessage(75, link2);
        }
        ExternalAppLinkDetails externalAppLinkDetails = this.externalAppLinkDetails;
        if (externalAppLinkDetails != null) {
            output.writeMessageLite(76, externalAppLinkDetails);
        }
        InlineVideoCardMetadata inlineVideoCardMetadata = this.inlineVideoCardMetadata;
        if (inlineVideoCardMetadata != null) {
            output.writeMessageLite(77, inlineVideoCardMetadata);
        }
        LoyaltySignupTierCard loyaltySignupTierCard = this.loyaltySignupTierCard;
        if (loyaltySignupTierCard != null) {
            output.writeMessageLite(78, loyaltySignupTierCard);
        }
        LiveOpsV2Event liveOpsV2Event = this.liveOpsClusterCardData;
        if (liveOpsV2Event != null) {
            output.writeMessage(79, liveOpsV2Event);
        }
        if ((this.bitField0_ & 2048) != 0) {
            output.writeString(80, this.liveOpsUrl_);
        }
        AppsModularMdpMetadata appsModularMdpMetadata = this.appsModularMdpMetadata;
        if (appsModularMdpMetadata != null) {
            output.writeMessageLite(81, appsModularMdpMetadata);
        }
        if ((this.bitField0_ & 4096) != 0) {
            output.writeBool(82, this.showExpirationInCard_);
        }
        UserVoteCard userVoteCard = this.userVoteCard;
        if (userVoteCard != null) {
            output.writeMessageLite(83, userVoteCard);
        }
        MembershipTierBenefit membershipTierBenefit = this.membershipTierBenefit;
        if (membershipTierBenefit != null) {
            output.writeMessageLite(84, membershipTierBenefit);
        }
        if ((this.bitField0_ & FragmentTransaction.TRANSIT_EXIT_MASK) != 0) {
            output.writeString(85, this.detailsPagePromotionUrl_);
        }
        InstantAppsInfo instantAppsInfo = this.instantAppsInfo;
        if (instantAppsInfo != null) {
            output.writeMessageLite(86, instantAppsInfo);
        }
        PlayPassSpecialClusterCardMetadata playPassSpecialClusterCardMetadata = this.playPassSpecialClusterCardMetadata;
        if (playPassSpecialClusterCardMetadata != null) {
            output.writeMessageLite(87, playPassSpecialClusterCardMetadata);
        }
        if ((this.bitField0_ & 2) != 0) {
            output.writeString(88, this.localizedPreorderAvailableDate_);
        }
        Review review = this.review;
        if (review != null) {
            output.writeMessage(89, review);
        }
        ImmersiveVideoRowMetadata immersiveVideoRowMetadata = this.ivrMetadata;
        if (immersiveVideoRowMetadata != null) {
            output.writeMessageLite(90, immersiveVideoRowMetadata);
        }
        ModuloCardMetadata moduloCardMetadata = this.moduloCardMetadata;
        if (moduloCardMetadata != null) {
            output.writeMessageLite(91, moduloCardMetadata);
        }
        WideMediaMetadata wideMediaMetadata = this.wideMediaMetadata;
        if (wideMediaMetadata != null) {
            output.writeMessageLite(92, wideMediaMetadata);
        }
        WideCardInfoMetadataSection wideCardInfoMetadataSection = this.wideCardInfoMetadataSection;
        if (wideCardInfoMetadataSection != null) {
            output.writeMessageLite(93, wideCardInfoMetadataSection);
        }
        super.writeTo(output);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.protobuf.nano.ExtendableMessageNano, com.google.protobuf.nano.MessageNano
    public int computeSerializedSize() {
        Integer num;
        int computeSerializedSize = super.computeSerializedSize();
        PlusOneData plusOneData = this.plusOneData;
        if (plusOneData != null) {
            computeSerializedSize += CodedOutputStream.computeMessageSize(3, plusOneData);
        }
        Warning[] warningArr = this.warning;
        int i = 0;
        if (warningArr != null && warningArr.length > 0) {
            int i2 = computeSerializedSize;
            int i3 = 0;
            while (true) {
                Warning[] warningArr2 = this.warning;
                if (i3 >= warningArr2.length) {
                    break;
                }
                Warning warning = warningArr2[i3];
                if (warning != null) {
                    i2 += CodedOutputStream.computeMessageSize(4, warning);
                }
                i3++;
            }
            computeSerializedSize = i2;
        }
        SectionMetadata sectionMetadata = this.sectionCoreContent;
        if (sectionMetadata != null) {
            computeSerializedSize += CodedOutputStream.computeMessageSize(6, sectionMetadata);
        }
        Template template = this.template;
        if (template != null) {
            computeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(7, template);
        }
        Badge[] badgeArr = this.badgeForCreator;
        if (badgeArr != null && badgeArr.length > 0) {
            int i4 = computeSerializedSize;
            int i5 = 0;
            while (true) {
                Badge[] badgeArr2 = this.badgeForCreator;
                if (i5 >= badgeArr2.length) {
                    break;
                }
                Badge badge = badgeArr2[i5];
                if (badge != null) {
                    i4 += CodedOutputStream.computeMessageSize(8, badge);
                }
                i5++;
            }
            computeSerializedSize = i4;
        }
        Badge[] badgeArr3 = this.badgeForDoc;
        if (badgeArr3 != null && badgeArr3.length > 0) {
            int i6 = computeSerializedSize;
            int i7 = 0;
            while (true) {
                Badge[] badgeArr4 = this.badgeForDoc;
                if (i7 >= badgeArr4.length) {
                    break;
                }
                Badge badge2 = badgeArr4[i7];
                if (badge2 != null) {
                    i6 += CodedOutputStream.computeMessageSize(9, badge2);
                }
                i7++;
            }
            computeSerializedSize = i6;
        }
        Link link = this.link;
        if (link != null) {
            computeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(10, link);
        }
        PromotedDoc[] promotedDocArr = this.promotedDoc;
        if (promotedDocArr != null && promotedDocArr.length > 0) {
            int i8 = computeSerializedSize;
            int i9 = 0;
            while (true) {
                PromotedDoc[] promotedDocArr2 = this.promotedDoc;
                if (i9 >= promotedDocArr2.length) {
                    break;
                }
                PromotedDoc promotedDoc = promotedDocArr2[i9];
                if (promotedDoc != null) {
                    i8 += CodedOutputStream.computeMessageSize(13, promotedDoc);
                }
                i9++;
            }
            computeSerializedSize = i8;
        }
        if ((this.bitField0_ & 1) != 0) {
            computeSerializedSize += CodedOutputByteBufferNano.computeStringSize(14, this.offerNote_);
        }
        DocV2[] docV2Arr = this.subscription;
        if (docV2Arr != null && docV2Arr.length > 0) {
            int i10 = computeSerializedSize;
            int i11 = 0;
            while (true) {
                DocV2[] docV2Arr2 = this.subscription;
                if (i11 >= docV2Arr2.length) {
                    break;
                }
                DocV2 docV2 = docV2Arr2[i11];
                if (docV2 != null) {
                    i10 += CodedOutputByteBufferNano.computeMessageSize(16, docV2);
                }
                i11++;
            }
            computeSerializedSize = i10;
        }
        if ((this.bitField0_ & 4) != 0) {
            computeSerializedSize += CodedOutputByteBufferNano.computeStringSize(18, this.privacyPolicyUrl_);
        }
        SuggestionReasons suggestionReasons = this.suggestionReasons;
        if (suggestionReasons != null) {
            computeSerializedSize += CodedOutputStream.computeMessageSize(19, suggestionReasons);
        }
        Warning warning2 = this.optimalDeviceClassWarning;
        if (warning2 != null) {
            computeSerializedSize += CodedOutputStream.computeMessageSize(20, warning2);
        }
        BadgeContainer[] badgeContainerArr = this.docBadgeContainer;
        if (badgeContainerArr != null && badgeContainerArr.length > 0) {
            int i12 = computeSerializedSize;
            int i13 = 0;
            while (true) {
                BadgeContainer[] badgeContainerArr2 = this.docBadgeContainer;
                if (i13 >= badgeContainerArr2.length) {
                    break;
                }
                BadgeContainer badgeContainer = badgeContainerArr2[i13];
                if (badgeContainer != null) {
                    i12 += CodedOutputStream.computeMessageSize(21, badgeContainer);
                }
                i13++;
            }
            computeSerializedSize = i12;
        }
        SectionMetadata sectionMetadata2 = this.sectionSuggestForRating;
        if (sectionMetadata2 != null) {
            computeSerializedSize += CodedOutputStream.computeMessageSize(22, sectionMetadata2);
        }
        SectionMetadata sectionMetadata3 = this.sectionPurchaseCrossSell;
        if (sectionMetadata3 != null) {
            computeSerializedSize += CodedOutputStream.computeMessageSize(24, sectionMetadata3);
        }
        OverflowLink[] overflowLinkArr = this.overflowLink;
        if (overflowLinkArr != null && overflowLinkArr.length > 0) {
            int i14 = computeSerializedSize;
            int i15 = 0;
            while (true) {
                OverflowLink[] overflowLinkArr2 = this.overflowLink;
                if (i15 >= overflowLinkArr2.length) {
                    break;
                }
                OverflowLink overflowLink = overflowLinkArr2[i15];
                if (overflowLink != null) {
                    i14 += CodedOutputByteBufferNano.computeMessageSize(25, overflowLink);
                }
                i15++;
            }
            computeSerializedSize = i14;
        }
        DocV2 docV22 = this.creatorDoc;
        if (docV22 != null) {
            computeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(26, docV22);
        }
        if ((this.bitField0_ & 8) != 0) {
            computeSerializedSize += CodedOutputByteBufferNano.computeStringSize(27, this.attributionHtml_);
        }
        PurchaseHistoryDetails purchaseHistoryDetails = this.purchaseHistoryDetails;
        if (purchaseHistoryDetails != null) {
            computeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(28, purchaseHistoryDetails);
        }
        Badge badge3 = this.badgeForContentRating;
        if (badge3 != null) {
            computeSerializedSize += CodedOutputStream.computeMessageSize(29, badge3);
        }
        VoucherInfo[] voucherInfoArr = this.voucherInfo;
        if (voucherInfoArr != null && voucherInfoArr.length > 0) {
            int i16 = computeSerializedSize;
            int i17 = 0;
            while (true) {
                VoucherInfo[] voucherInfoArr2 = this.voucherInfo;
                if (i17 >= voucherInfoArr2.length) {
                    break;
                }
                VoucherInfo voucherInfo = voucherInfoArr2[i17];
                if (voucherInfo != null) {
                    i16 += CodedOutputByteBufferNano.computeMessageSize(30, voucherInfo);
                }
                i17++;
            }
            computeSerializedSize = i16;
        }
        if ((this.bitField0_ & 16) != 0) {
            computeSerializedSize += CodedOutputByteBufferNano.computeStringSize(33, this.applicableVoucherDescription_);
        }
        SectionMetadata[] sectionMetadataArr = this.detailsPageCluster;
        if (sectionMetadataArr != null && sectionMetadataArr.length > 0) {
            int i18 = computeSerializedSize;
            int i19 = 0;
            while (true) {
                SectionMetadata[] sectionMetadataArr2 = this.detailsPageCluster;
                if (i19 >= sectionMetadataArr2.length) {
                    break;
                }
                SectionMetadata sectionMetadata4 = sectionMetadataArr2[i19];
                if (sectionMetadata4 != null) {
                    i18 += CodedOutputStream.computeMessageSize(34, sectionMetadata4);
                }
                i19++;
            }
            computeSerializedSize = i18;
        }
        VideoAnnotations videoAnnotations = this.videoAnnotations;
        if (videoAnnotations != null) {
            computeSerializedSize += CodedOutputStream.computeMessageSize(35, videoAnnotations);
        }
        MySubscriptionDetails mySubscriptionDetails = this.mySubscriptionDetails;
        if (mySubscriptionDetails != null) {
            computeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(37, mySubscriptionDetails);
        }
        MyRewardDetails myRewardDetails = this.myRewardDetails;
        if (myRewardDetails != null) {
            computeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(38, myRewardDetails);
        }
        Badge[] badgeArr5 = this.featureBadge;
        if (badgeArr5 != null && badgeArr5.length > 0) {
            int i20 = computeSerializedSize;
            int i21 = 0;
            while (true) {
                Badge[] badgeArr6 = this.featureBadge;
                if (i21 >= badgeArr6.length) {
                    break;
                }
                Badge badge4 = badgeArr6[i21];
                if (badge4 != null) {
                    i20 += CodedOutputStream.computeMessageSize(39, badge4);
                }
                i21++;
            }
            computeSerializedSize = i20;
        }
        SelectedChild selectedChild = this.selectedChild;
        if (selectedChild != null) {
            computeSerializedSize += CodedOutputStream.computeMessageSize(40, selectedChild);
        }
        Snippet snippet = this.snippet;
        if (snippet != null) {
            computeSerializedSize += CodedOutputStream.computeMessageSize(42, snippet);
        }
        if ((this.bitField0_ & 32) != 0 && (num = this.displayOfferType_) != null) {
            computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(44, num.intValue());
        }
        if ((this.bitField0_ & NotificationCompat.FLAG_GROUP_SUMMARY) != 0) {
            computeSerializedSize += CodedOutputByteBufferNano.computeStringSize(45, this.dEPRECATEDCardSubtitleOverride_);
        }
        MoviesMdpDetails moviesMdpDetails = this.moviesMdpDetails;
        if (moviesMdpDetails != null) {
            computeSerializedSize += CodedOutputStream.computeMessageSize(46, moviesMdpDetails);
        }
        CardSubtitleOverrideAnnotations cardSubtitleOverrideAnnotations = this.cardSubtitleOverrideAnnotations;
        if (cardSubtitleOverrideAnnotations != null) {
            computeSerializedSize += CodedOutputStream.computeMessageSize(47, cardSubtitleOverrideAnnotations);
        }
        AppsMdpDetails appsMdpDetails = this.appsMdpDetails;
        if (appsMdpDetails != null) {
            computeSerializedSize += CodedOutputStream.computeMessageSize(48, appsMdpDetails);
        }
        if ((this.bitField0_ & 1024) != 0) {
            computeSerializedSize += CodedOutputByteBufferNano.computeStringSize(49, this.piccardIntentUrl_);
        }
        Advertisement advertisement = this.advertisement;
        if (advertisement != null) {
            computeSerializedSize += CodedOutputStream.computeMessageSize(50, advertisement);
        }
        EntertainmentStoryCard entertainmentStoryCard = this.entertainmentStoryCard;
        if (entertainmentStoryCard != null) {
            computeSerializedSize += CodedOutputStream.computeMessageSize(51, entertainmentStoryCard);
        }
        PiccardData piccardData = this.piccardData;
        if (piccardData != null) {
            computeSerializedSize += CodedOutputStream.computeMessageSize(52, piccardData);
        }
        GameInfo gameInfo = this.gameInfo;
        if (gameInfo != null) {
            computeSerializedSize += CodedOutputStream.computeMessageSize(53, gameInfo);
        }
        Badge[] badgeArr7 = this.badge;
        if (badgeArr7 != null && badgeArr7.length > 0) {
            int i22 = computeSerializedSize;
            int i23 = 0;
            while (true) {
                Badge[] badgeArr8 = this.badge;
                if (i23 >= badgeArr8.length) {
                    break;
                }
                Badge badge5 = badgeArr8[i23];
                if (badge5 != null) {
                    i22 += CodedOutputStream.computeMessageSize(54, badge5);
                }
                i23++;
            }
            computeSerializedSize = i22;
        }
        IapData iapData = this.iapData;
        if (iapData != null) {
            computeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(55, iapData);
        }
        TagLinkDocumentAnnotation tagLinkDocumentAnnotation = this.tagLinkDocumentAnnotation;
        if (tagLinkDocumentAnnotation != null) {
            computeSerializedSize += CodedOutputStream.computeMessageSize(56, tagLinkDocumentAnnotation);
        }
        if ((this.bitField0_ & 128) != 0) {
            computeSerializedSize += CodedOutputByteBufferNano.computeStringSize(57, this.purchaseDisambiguationMessage_);
        }
        if ((this.bitField0_ & 64) != 0) {
            computeSerializedSize += CodedOutputByteBufferNano.computeStringSize(59, this.displayOfferId_);
        }
        EditorialPageAppDetails editorialPageAppDetails = this.editorialPageAppDetails;
        if (editorialPageAppDetails != null) {
            computeSerializedSize += CodedOutputStream.computeMessageSize(60, editorialPageAppDetails);
        }
        LiveOpsMetadata liveOpsMetadata = this.liveOpsMetadata;
        if (liveOpsMetadata != null) {
            computeSerializedSize += CodedOutputStream.computeMessageSize(61, liveOpsMetadata);
        }
        EditorsChoiceV2CardMetadata editorsChoiceV2CardMetadata = this.editorsChoiceV2CardMetadata;
        if (editorsChoiceV2CardMetadata != null) {
            computeSerializedSize += CodedOutputStream.computeMessageSize(62, editorsChoiceV2CardMetadata);
        }
        ScreenshotsCardMetadata screenshotsCardMetadata = this.screenshotsCardMetadata;
        if (screenshotsCardMetadata != null) {
            computeSerializedSize += CodedOutputStream.computeMessageSize(63, screenshotsCardMetadata);
        }
        InlineStream inlineStream = this.postInstallInlineStream;
        if (inlineStream != null) {
            computeSerializedSize += CodedOutputStream.computeMessageSize(64, inlineStream);
        }
        TopChartRankingInfo topChartRankingInfo = this.topChartRankingInfo;
        if (topChartRankingInfo != null) {
            computeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(65, topChartRankingInfo);
        }
        if ((this.bitField0_ & 256) != 0) {
            computeSerializedSize += CodedOutputByteBufferNano.computeStringSize(66, this.localizedCategoryName_);
        }
        ReEngagementInfo reEngagementInfo = this.reEngagementInfo;
        if (reEngagementInfo != null) {
            computeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(67, reEngagementInfo);
        }
        FloatingHighlightsRowBanner floatingHighlightsRowBanner = this.floatingHighlightsRowBanner;
        if (floatingHighlightsRowBanner != null) {
            computeSerializedSize += CodedOutputStream.computeMessageSize(68, floatingHighlightsRowBanner);
        }
        ComparableAppLinkingInfo comparableAppLinkingInfo = this.comparableAppLinkingInfo;
        if (comparableAppLinkingInfo != null) {
            computeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(70, comparableAppLinkingInfo);
        }
        DiscoverTag[] discoverTagArr = this.discoverTag;
        if (discoverTagArr != null && discoverTagArr.length > 0) {
            int i24 = computeSerializedSize;
            int i25 = 0;
            while (true) {
                DiscoverTag[] discoverTagArr2 = this.discoverTag;
                if (i25 >= discoverTagArr2.length) {
                    break;
                }
                DiscoverTag discoverTag = discoverTagArr2[i25];
                if (discoverTag != null) {
                    i24 += CodedOutputByteBufferNano.computeMessageSize(71, discoverTag);
                }
                i25++;
            }
            computeSerializedSize = i24;
        }
        DecideBadge[] decideBadgeArr = this.decideBadge;
        if (decideBadgeArr != null && decideBadgeArr.length > 0) {
            while (true) {
                DecideBadge[] decideBadgeArr2 = this.decideBadge;
                if (i >= decideBadgeArr2.length) {
                    break;
                }
                DecideBadge decideBadge = decideBadgeArr2[i];
                if (decideBadge != null) {
                    computeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(72, decideBadge);
                }
                i++;
            }
        }
        MembershipPromotion membershipPromotion = this.membershipPromotion;
        if (membershipPromotion != null) {
            computeSerializedSize += CodedOutputStream.computeMessageSize(73, membershipPromotion);
        }
        PointsTransaction pointsTransaction = this.pointsTransaction;
        if (pointsTransaction != null) {
            computeSerializedSize += CodedOutputStream.computeMessageSize(74, pointsTransaction);
        }
        Link link2 = this.externalAppLink;
        if (link2 != null) {
            computeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(75, link2);
        }
        ExternalAppLinkDetails externalAppLinkDetails = this.externalAppLinkDetails;
        if (externalAppLinkDetails != null) {
            computeSerializedSize += CodedOutputStream.computeMessageSize(76, externalAppLinkDetails);
        }
        InlineVideoCardMetadata inlineVideoCardMetadata = this.inlineVideoCardMetadata;
        if (inlineVideoCardMetadata != null) {
            computeSerializedSize += CodedOutputStream.computeMessageSize(77, inlineVideoCardMetadata);
        }
        LoyaltySignupTierCard loyaltySignupTierCard = this.loyaltySignupTierCard;
        if (loyaltySignupTierCard != null) {
            computeSerializedSize += CodedOutputStream.computeMessageSize(78, loyaltySignupTierCard);
        }
        LiveOpsV2Event liveOpsV2Event = this.liveOpsClusterCardData;
        if (liveOpsV2Event != null) {
            computeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(79, liveOpsV2Event);
        }
        if ((this.bitField0_ & 2048) != 0) {
            computeSerializedSize += CodedOutputByteBufferNano.computeStringSize(80, this.liveOpsUrl_);
        }
        AppsModularMdpMetadata appsModularMdpMetadata = this.appsModularMdpMetadata;
        if (appsModularMdpMetadata != null) {
            computeSerializedSize += CodedOutputStream.computeMessageSize(81, appsModularMdpMetadata);
        }
        if ((this.bitField0_ & 4096) != 0) {
            computeSerializedSize += CodedOutputByteBufferNano.computeBoolSize(82, this.showExpirationInCard_);
        }
        UserVoteCard userVoteCard = this.userVoteCard;
        if (userVoteCard != null) {
            computeSerializedSize += CodedOutputStream.computeMessageSize(83, userVoteCard);
        }
        MembershipTierBenefit membershipTierBenefit = this.membershipTierBenefit;
        if (membershipTierBenefit != null) {
            computeSerializedSize += CodedOutputStream.computeMessageSize(84, membershipTierBenefit);
        }
        if ((this.bitField0_ & FragmentTransaction.TRANSIT_EXIT_MASK) != 0) {
            computeSerializedSize += CodedOutputByteBufferNano.computeStringSize(85, this.detailsPagePromotionUrl_);
        }
        InstantAppsInfo instantAppsInfo = this.instantAppsInfo;
        if (instantAppsInfo != null) {
            computeSerializedSize += CodedOutputStream.computeMessageSize(86, instantAppsInfo);
        }
        PlayPassSpecialClusterCardMetadata playPassSpecialClusterCardMetadata = this.playPassSpecialClusterCardMetadata;
        if (playPassSpecialClusterCardMetadata != null) {
            computeSerializedSize += CodedOutputStream.computeMessageSize(87, playPassSpecialClusterCardMetadata);
        }
        if ((this.bitField0_ & 2) != 0) {
            computeSerializedSize += CodedOutputByteBufferNano.computeStringSize(88, this.localizedPreorderAvailableDate_);
        }
        Review review = this.review;
        if (review != null) {
            computeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(89, review);
        }
        ImmersiveVideoRowMetadata immersiveVideoRowMetadata = this.ivrMetadata;
        if (immersiveVideoRowMetadata != null) {
            computeSerializedSize += CodedOutputStream.computeMessageSize(90, immersiveVideoRowMetadata);
        }
        ModuloCardMetadata moduloCardMetadata = this.moduloCardMetadata;
        if (moduloCardMetadata != null) {
            computeSerializedSize += CodedOutputStream.computeMessageSize(91, moduloCardMetadata);
        }
        WideMediaMetadata wideMediaMetadata = this.wideMediaMetadata;
        if (wideMediaMetadata != null) {
            computeSerializedSize += CodedOutputStream.computeMessageSize(92, wideMediaMetadata);
        }
        WideCardInfoMetadataSection wideCardInfoMetadataSection = this.wideCardInfoMetadataSection;
        if (wideCardInfoMetadataSection != null) {
            return computeSerializedSize + CodedOutputStream.computeMessageSize(93, wideCardInfoMetadataSection);
        }
        return computeSerializedSize;
    }

    @Override // com.google.protobuf.nano.MessageNano
    public Annotations mergeFrom(CodedInputByteBufferNano input) throws IOException {
        while (true) {
            int readTag = input.readTag();
            switch (readTag) {
                case 0:
                    return this;
                case 26:
                    PlusOneData plusOneData = (PlusOneData) input.readMessageLite(PlusOneData.parser());
                    PlusOneData plusOneData2 = this.plusOneData;
                    if (plusOneData2 != null) {
                        plusOneData = plusOneData2;
                    }
                    this.plusOneData = plusOneData;
                    break;
                case 34:
                    int repeatedFieldArrayLength = WireFormatNano.getRepeatedFieldArrayLength(input, 34);
                    Warning[] warningArr = this.warning;
                    int length = warningArr == null ? 0 : warningArr.length;
                    int i = repeatedFieldArrayLength + length;
                    Warning[] warningArr2 = new Warning[i];
                    if (length != 0) {
                        System.arraycopy(this.warning, 0, warningArr2, 0, length);
                    }
                    Parser<Warning> parser = Warning.parser();
                    while (length < i - 1) {
                        warningArr2[length] = (Warning) input.readMessageLite(parser);
                        input.readTag();
                        length++;
                    }
                    warningArr2[length] = (Warning) input.readMessageLite(parser);
                    this.warning = warningArr2;
                    break;
                case 50:
                    SectionMetadata sectionMetadata = (SectionMetadata) input.readMessageLite(SectionMetadata.parser());
                    SectionMetadata sectionMetadata2 = this.sectionCoreContent;
                    if (sectionMetadata2 != null) {
                        sectionMetadata = sectionMetadata2;
                    }
                    this.sectionCoreContent = sectionMetadata;
                    break;
                case 58:
                    if (this.template == null) {
                        this.template = new Template();
                    }
                    input.readMessage(this.template);
                    break;
                case 66:
                    int repeatedFieldArrayLength2 = WireFormatNano.getRepeatedFieldArrayLength(input, 66);
                    Badge[] badgeArr = this.badgeForCreator;
                    int length2 = badgeArr == null ? 0 : badgeArr.length;
                    int i2 = repeatedFieldArrayLength2 + length2;
                    Badge[] badgeArr2 = new Badge[i2];
                    if (length2 != 0) {
                        System.arraycopy(this.badgeForCreator, 0, badgeArr2, 0, length2);
                    }
                    Parser<Badge> parser2 = Badge.parser();
                    while (length2 < i2 - 1) {
                        badgeArr2[length2] = (Badge) input.readMessageLite(parser2);
                        input.readTag();
                        length2++;
                    }
                    badgeArr2[length2] = (Badge) input.readMessageLite(parser2);
                    this.badgeForCreator = badgeArr2;
                    break;
                case 74:
                    int repeatedFieldArrayLength3 = WireFormatNano.getRepeatedFieldArrayLength(input, 74);
                    Badge[] badgeArr3 = this.badgeForDoc;
                    int length3 = badgeArr3 == null ? 0 : badgeArr3.length;
                    int i3 = repeatedFieldArrayLength3 + length3;
                    Badge[] badgeArr4 = new Badge[i3];
                    if (length3 != 0) {
                        System.arraycopy(this.badgeForDoc, 0, badgeArr4, 0, length3);
                    }
                    Parser<Badge> parser3 = Badge.parser();
                    while (length3 < i3 - 1) {
                        badgeArr4[length3] = (Badge) input.readMessageLite(parser3);
                        input.readTag();
                        length3++;
                    }
                    badgeArr4[length3] = (Badge) input.readMessageLite(parser3);
                    this.badgeForDoc = badgeArr4;
                    break;
                case 82:
                    if (this.link == null) {
                        this.link = new Link();
                    }
                    input.readMessage(this.link);
                    break;
                case 106:
                    int repeatedFieldArrayLength4 = WireFormatNano.getRepeatedFieldArrayLength(input, 106);
                    PromotedDoc[] promotedDocArr = this.promotedDoc;
                    int length4 = promotedDocArr == null ? 0 : promotedDocArr.length;
                    int i4 = repeatedFieldArrayLength4 + length4;
                    PromotedDoc[] promotedDocArr2 = new PromotedDoc[i4];
                    if (length4 != 0) {
                        System.arraycopy(this.promotedDoc, 0, promotedDocArr2, 0, length4);
                    }
                    Parser<PromotedDoc> parser4 = PromotedDoc.parser();
                    while (length4 < i4 - 1) {
                        promotedDocArr2[length4] = (PromotedDoc) input.readMessageLite(parser4);
                        input.readTag();
                        length4++;
                    }
                    promotedDocArr2[length4] = (PromotedDoc) input.readMessageLite(parser4);
                    this.promotedDoc = promotedDocArr2;
                    break;
                case 114:
                    this.offerNote_ = input.readString();
                    this.bitField0_ |= 1;
                    break;
                case 130:
                    int repeatedFieldArrayLength5 = WireFormatNano.getRepeatedFieldArrayLength(input, 130);
                    DocV2[] docV2Arr = this.subscription;
                    int length5 = docV2Arr == null ? 0 : docV2Arr.length;
                    int i5 = repeatedFieldArrayLength5 + length5;
                    DocV2[] docV2Arr2 = new DocV2[i5];
                    if (length5 != 0) {
                        System.arraycopy(this.subscription, 0, docV2Arr2, 0, length5);
                    }
                    while (length5 < i5 - 1) {
                        docV2Arr2[length5] = new DocV2();
                        input.readMessage(docV2Arr2[length5]);
                        input.readTag();
                        length5++;
                    }
                    docV2Arr2[length5] = new DocV2();
                    input.readMessage(docV2Arr2[length5]);
                    this.subscription = docV2Arr2;
                    break;
                case 146:
                    this.privacyPolicyUrl_ = input.readString();
                    this.bitField0_ |= 4;
                    break;
                case 154:
                    SuggestionReasons suggestionReasons = (SuggestionReasons) input.readMessageLite(SuggestionReasons.parser());
                    SuggestionReasons suggestionReasons2 = this.suggestionReasons;
                    if (suggestionReasons2 != null) {
                        suggestionReasons = suggestionReasons2;
                    }
                    this.suggestionReasons = suggestionReasons;
                    break;
                case 162:
                    Warning warning = (Warning) input.readMessageLite(Warning.parser());
                    Warning warning2 = this.optimalDeviceClassWarning;
                    if (warning2 != null) {
                        warning = warning2;
                    }
                    this.optimalDeviceClassWarning = warning;
                    break;
                case 170:
                    int repeatedFieldArrayLength6 = WireFormatNano.getRepeatedFieldArrayLength(input, 170);
                    BadgeContainer[] badgeContainerArr = this.docBadgeContainer;
                    int length6 = badgeContainerArr == null ? 0 : badgeContainerArr.length;
                    int i6 = repeatedFieldArrayLength6 + length6;
                    BadgeContainer[] badgeContainerArr2 = new BadgeContainer[i6];
                    if (length6 != 0) {
                        System.arraycopy(this.docBadgeContainer, 0, badgeContainerArr2, 0, length6);
                    }
                    Parser<BadgeContainer> parser5 = BadgeContainer.parser();
                    while (length6 < i6 - 1) {
                        badgeContainerArr2[length6] = (BadgeContainer) input.readMessageLite(parser5);
                        input.readTag();
                        length6++;
                    }
                    badgeContainerArr2[length6] = (BadgeContainer) input.readMessageLite(parser5);
                    this.docBadgeContainer = badgeContainerArr2;
                    break;
                case 178:
                    SectionMetadata sectionMetadata3 = (SectionMetadata) input.readMessageLite(SectionMetadata.parser());
                    SectionMetadata sectionMetadata4 = this.sectionSuggestForRating;
                    if (sectionMetadata4 != null) {
                        sectionMetadata3 = sectionMetadata4;
                    }
                    this.sectionSuggestForRating = sectionMetadata3;
                    break;
                case 194:
                    SectionMetadata sectionMetadata5 = (SectionMetadata) input.readMessageLite(SectionMetadata.parser());
                    SectionMetadata sectionMetadata6 = this.sectionPurchaseCrossSell;
                    if (sectionMetadata6 != null) {
                        sectionMetadata5 = sectionMetadata6;
                    }
                    this.sectionPurchaseCrossSell = sectionMetadata5;
                    break;
                case 202:
                    int repeatedFieldArrayLength7 = WireFormatNano.getRepeatedFieldArrayLength(input, 202);
                    OverflowLink[] overflowLinkArr = this.overflowLink;
                    int length7 = overflowLinkArr == null ? 0 : overflowLinkArr.length;
                    int i7 = repeatedFieldArrayLength7 + length7;
                    OverflowLink[] overflowLinkArr2 = new OverflowLink[i7];
                    if (length7 != 0) {
                        System.arraycopy(this.overflowLink, 0, overflowLinkArr2, 0, length7);
                    }
                    while (length7 < i7 - 1) {
                        overflowLinkArr2[length7] = new OverflowLink();
                        input.readMessage(overflowLinkArr2[length7]);
                        input.readTag();
                        length7++;
                    }
                    overflowLinkArr2[length7] = new OverflowLink();
                    input.readMessage(overflowLinkArr2[length7]);
                    this.overflowLink = overflowLinkArr2;
                    break;
                case 210:
                    if (this.creatorDoc == null) {
                        this.creatorDoc = new DocV2();
                    }
                    input.readMessage(this.creatorDoc);
                    break;
                case 218:
                    this.attributionHtml_ = input.readString();
                    this.bitField0_ |= 8;
                    break;
                case 226:
                    if (this.purchaseHistoryDetails == null) {
                        this.purchaseHistoryDetails = new PurchaseHistoryDetails();
                    }
                    input.readMessage(this.purchaseHistoryDetails);
                    break;
                case 234:
                    Badge badge = (Badge) input.readMessageLite(Badge.parser());
                    Badge badge2 = this.badgeForContentRating;
                    if (badge2 != null) {
                        badge = badge2;
                    }
                    this.badgeForContentRating = badge;
                    break;
                case 242:
                    int repeatedFieldArrayLength8 = WireFormatNano.getRepeatedFieldArrayLength(input, 242);
                    VoucherInfo[] voucherInfoArr = this.voucherInfo;
                    int length8 = voucherInfoArr == null ? 0 : voucherInfoArr.length;
                    int i8 = repeatedFieldArrayLength8 + length8;
                    VoucherInfo[] voucherInfoArr2 = new VoucherInfo[i8];
                    if (length8 != 0) {
                        System.arraycopy(this.voucherInfo, 0, voucherInfoArr2, 0, length8);
                    }
                    while (length8 < i8 - 1) {
                        voucherInfoArr2[length8] = new VoucherInfo();
                        input.readMessage(voucherInfoArr2[length8]);
                        input.readTag();
                        length8++;
                    }
                    voucherInfoArr2[length8] = new VoucherInfo();
                    input.readMessage(voucherInfoArr2[length8]);
                    this.voucherInfo = voucherInfoArr2;
                    break;
                case 266:
                    this.applicableVoucherDescription_ = input.readString();
                    this.bitField0_ |= 16;
                    break;
                case 274:
                    int repeatedFieldArrayLength9 = WireFormatNano.getRepeatedFieldArrayLength(input, 274);
                    SectionMetadata[] sectionMetadataArr = this.detailsPageCluster;
                    int length9 = sectionMetadataArr == null ? 0 : sectionMetadataArr.length;
                    int i9 = repeatedFieldArrayLength9 + length9;
                    SectionMetadata[] sectionMetadataArr2 = new SectionMetadata[i9];
                    if (length9 != 0) {
                        System.arraycopy(this.detailsPageCluster, 0, sectionMetadataArr2, 0, length9);
                    }
                    Parser<SectionMetadata> parser6 = SectionMetadata.parser();
                    while (length9 < i9 - 1) {
                        sectionMetadataArr2[length9] = (SectionMetadata) input.readMessageLite(parser6);
                        input.readTag();
                        length9++;
                    }
                    sectionMetadataArr2[length9] = (SectionMetadata) input.readMessageLite(parser6);
                    this.detailsPageCluster = sectionMetadataArr2;
                    break;
                case 282:
                    VideoAnnotations videoAnnotations = (VideoAnnotations) input.readMessageLite(VideoAnnotations.parser());
                    VideoAnnotations videoAnnotations2 = this.videoAnnotations;
                    if (videoAnnotations2 != null) {
                        videoAnnotations = videoAnnotations2;
                    }
                    this.videoAnnotations = videoAnnotations;
                    break;
                case 298:
                    if (this.mySubscriptionDetails == null) {
                        this.mySubscriptionDetails = new MySubscriptionDetails();
                    }
                    input.readMessage(this.mySubscriptionDetails);
                    break;
                case 306:
                    if (this.myRewardDetails == null) {
                        this.myRewardDetails = new MyRewardDetails();
                    }
                    input.readMessage(this.myRewardDetails);
                    break;
                case 314:
                    int repeatedFieldArrayLength10 = WireFormatNano.getRepeatedFieldArrayLength(input, 314);
                    Badge[] badgeArr5 = this.featureBadge;
                    int length10 = badgeArr5 == null ? 0 : badgeArr5.length;
                    int i10 = repeatedFieldArrayLength10 + length10;
                    Badge[] badgeArr6 = new Badge[i10];
                    if (length10 != 0) {
                        System.arraycopy(this.featureBadge, 0, badgeArr6, 0, length10);
                    }
                    Parser<Badge> parser7 = Badge.parser();
                    while (length10 < i10 - 1) {
                        badgeArr6[length10] = (Badge) input.readMessageLite(parser7);
                        input.readTag();
                        length10++;
                    }
                    badgeArr6[length10] = (Badge) input.readMessageLite(parser7);
                    this.featureBadge = badgeArr6;
                    break;
                case 322:
                    SelectedChild selectedChild = (SelectedChild) input.readMessageLite(SelectedChild.parser());
                    SelectedChild selectedChild2 = this.selectedChild;
                    if (selectedChild2 != null) {
                        selectedChild = selectedChild2;
                    }
                    this.selectedChild = selectedChild;
                    break;
                case 338:
                    Snippet snippet = (Snippet) input.readMessageLite(Snippet.parser());
                    Snippet snippet2 = this.snippet;
                    if (snippet2 != null) {
                        snippet = snippet2;
                    }
                    this.snippet = snippet;
                    break;
                case 352:
                    this.bitField0_ |= 32;
                    int position = input.getPosition();
                    int readInt32 = input.readInt32();
                    switch (readInt32) {
                        case 0:
                        case 1:
                        case 2:
                        case 3:
                        case 4:
                        case 6:
                        case 7:
                        case 8:
                        case 9:
                        case 10:
                        case 11:
                        case 12:
                        case 13:
                        case 14:
                        case 15:
                        case 16:
                            this.displayOfferType_ = Integer.valueOf(readInt32);
                            this.bitField0_ |= 32;
                            continue;
                        case 5:
                        default:
                            input.rewindToPosition(position);
                            storeUnknownField(input, readTag);
                            continue;
                    }
                case 362:
                    this.dEPRECATEDCardSubtitleOverride_ = input.readString();
                    this.bitField0_ |= NotificationCompat.FLAG_GROUP_SUMMARY;
                    break;
                case 370:
                    MoviesMdpDetails moviesMdpDetails = (MoviesMdpDetails) input.readMessageLite(MoviesMdpDetails.parser());
                    MoviesMdpDetails moviesMdpDetails2 = this.moviesMdpDetails;
                    if (moviesMdpDetails2 != null) {
                        moviesMdpDetails = moviesMdpDetails2;
                    }
                    this.moviesMdpDetails = moviesMdpDetails;
                    break;
                case 378:
                    CardSubtitleOverrideAnnotations cardSubtitleOverrideAnnotations = (CardSubtitleOverrideAnnotations) input.readMessageLite(CardSubtitleOverrideAnnotations.parser());
                    CardSubtitleOverrideAnnotations cardSubtitleOverrideAnnotations2 = this.cardSubtitleOverrideAnnotations;
                    if (cardSubtitleOverrideAnnotations2 != null) {
                        cardSubtitleOverrideAnnotations = cardSubtitleOverrideAnnotations2;
                    }
                    this.cardSubtitleOverrideAnnotations = cardSubtitleOverrideAnnotations;
                    break;
                case 386:
                    AppsMdpDetails appsMdpDetails = (AppsMdpDetails) input.readMessageLite(AppsMdpDetails.parser());
                    AppsMdpDetails appsMdpDetails2 = this.appsMdpDetails;
                    if (appsMdpDetails2 != null) {
                        appsMdpDetails = appsMdpDetails2;
                    }
                    this.appsMdpDetails = appsMdpDetails;
                    break;
                case 394:
                    this.piccardIntentUrl_ = input.readString();
                    this.bitField0_ |= 1024;
                    break;
                case 402:
                    Advertisement advertisement = (Advertisement) input.readMessageLite(Advertisement.parser());
                    Advertisement advertisement2 = this.advertisement;
                    if (advertisement2 != null) {
                        advertisement = advertisement2;
                    }
                    this.advertisement = advertisement;
                    break;
                case 410:
                    EntertainmentStoryCard entertainmentStoryCard = (EntertainmentStoryCard) input.readMessageLite(EntertainmentStoryCard.parser());
                    EntertainmentStoryCard entertainmentStoryCard2 = this.entertainmentStoryCard;
                    if (entertainmentStoryCard2 != null) {
                        entertainmentStoryCard = entertainmentStoryCard2;
                    }
                    this.entertainmentStoryCard = entertainmentStoryCard;
                    break;
                case 418:
                    PiccardData piccardData = (PiccardData) input.readMessageLite(PiccardData.parser());
                    PiccardData piccardData2 = this.piccardData;
                    if (piccardData2 != null) {
                        piccardData = piccardData2;
                    }
                    this.piccardData = piccardData;
                    break;
                case 426:
                    GameInfo gameInfo = (GameInfo) input.readMessageLite(GameInfo.parser());
                    GameInfo gameInfo2 = this.gameInfo;
                    if (gameInfo2 != null) {
                        gameInfo = gameInfo2;
                    }
                    this.gameInfo = gameInfo;
                    break;
                case 434:
                    int repeatedFieldArrayLength11 = WireFormatNano.getRepeatedFieldArrayLength(input, 434);
                    Badge[] badgeArr7 = this.badge;
                    int length11 = badgeArr7 == null ? 0 : badgeArr7.length;
                    int i11 = repeatedFieldArrayLength11 + length11;
                    Badge[] badgeArr8 = new Badge[i11];
                    if (length11 != 0) {
                        System.arraycopy(this.badge, 0, badgeArr8, 0, length11);
                    }
                    Parser<Badge> parser8 = Badge.parser();
                    while (length11 < i11 - 1) {
                        badgeArr8[length11] = (Badge) input.readMessageLite(parser8);
                        input.readTag();
                        length11++;
                    }
                    badgeArr8[length11] = (Badge) input.readMessageLite(parser8);
                    this.badge = badgeArr8;
                    break;
                case 442:
                    if (this.iapData == null) {
                        this.iapData = new IapData();
                    }
                    input.readMessage(this.iapData);
                    break;
                case 450:
                    TagLinkDocumentAnnotation tagLinkDocumentAnnotation = (TagLinkDocumentAnnotation) input.readMessageLite(TagLinkDocumentAnnotation.parser());
                    TagLinkDocumentAnnotation tagLinkDocumentAnnotation2 = this.tagLinkDocumentAnnotation;
                    if (tagLinkDocumentAnnotation2 != null) {
                        tagLinkDocumentAnnotation = tagLinkDocumentAnnotation2;
                    }
                    this.tagLinkDocumentAnnotation = tagLinkDocumentAnnotation;
                    break;
                case 458:
                    this.purchaseDisambiguationMessage_ = input.readString();
                    this.bitField0_ |= 128;
                    break;
                case 474:
                    this.displayOfferId_ = input.readString();
                    this.bitField0_ |= 64;
                    break;
                case 482:
                    EditorialPageAppDetails editorialPageAppDetails = (EditorialPageAppDetails) input.readMessageLite(EditorialPageAppDetails.parser());
                    EditorialPageAppDetails editorialPageAppDetails2 = this.editorialPageAppDetails;
                    if (editorialPageAppDetails2 != null) {
                        editorialPageAppDetails = editorialPageAppDetails2;
                    }
                    this.editorialPageAppDetails = editorialPageAppDetails;
                    break;
                case 490:
                    LiveOpsMetadata liveOpsMetadata = (LiveOpsMetadata) input.readMessageLite(LiveOpsMetadata.parser());
                    LiveOpsMetadata liveOpsMetadata2 = this.liveOpsMetadata;
                    if (liveOpsMetadata2 != null) {
                        liveOpsMetadata = liveOpsMetadata2;
                    }
                    this.liveOpsMetadata = liveOpsMetadata;
                    break;
                case 498:
                    EditorsChoiceV2CardMetadata editorsChoiceV2CardMetadata = (EditorsChoiceV2CardMetadata) input.readMessageLite(EditorsChoiceV2CardMetadata.parser());
                    EditorsChoiceV2CardMetadata editorsChoiceV2CardMetadata2 = this.editorsChoiceV2CardMetadata;
                    if (editorsChoiceV2CardMetadata2 != null) {
                        editorsChoiceV2CardMetadata = editorsChoiceV2CardMetadata2;
                    }
                    this.editorsChoiceV2CardMetadata = editorsChoiceV2CardMetadata;
                    break;
                case 506:
                    ScreenshotsCardMetadata screenshotsCardMetadata = (ScreenshotsCardMetadata) input.readMessageLite(ScreenshotsCardMetadata.parser());
                    ScreenshotsCardMetadata screenshotsCardMetadata2 = this.screenshotsCardMetadata;
                    if (screenshotsCardMetadata2 != null) {
                        screenshotsCardMetadata = screenshotsCardMetadata2;
                    }
                    this.screenshotsCardMetadata = screenshotsCardMetadata;
                    break;
                case 514:
                    InlineStream inlineStream = (InlineStream) input.readMessageLite(InlineStream.parser());
                    InlineStream inlineStream2 = this.postInstallInlineStream;
                    if (inlineStream2 != null) {
                        inlineStream = inlineStream2;
                    }
                    this.postInstallInlineStream = inlineStream;
                    break;
                case 522:
                    if (this.topChartRankingInfo == null) {
                        this.topChartRankingInfo = new TopChartRankingInfo();
                    }
                    input.readMessage(this.topChartRankingInfo);
                    break;
                case 530:
                    this.localizedCategoryName_ = input.readString();
                    this.bitField0_ |= 256;
                    break;
                case 538:
                    if (this.reEngagementInfo == null) {
                        this.reEngagementInfo = new ReEngagementInfo();
                    }
                    input.readMessage(this.reEngagementInfo);
                    break;
                case 546:
                    FloatingHighlightsRowBanner floatingHighlightsRowBanner = (FloatingHighlightsRowBanner) input.readMessageLite(FloatingHighlightsRowBanner.parser());
                    FloatingHighlightsRowBanner floatingHighlightsRowBanner2 = this.floatingHighlightsRowBanner;
                    if (floatingHighlightsRowBanner2 != null) {
                        floatingHighlightsRowBanner = floatingHighlightsRowBanner2;
                    }
                    this.floatingHighlightsRowBanner = floatingHighlightsRowBanner;
                    break;
                case 562:
                    if (this.comparableAppLinkingInfo == null) {
                        this.comparableAppLinkingInfo = new ComparableAppLinkingInfo();
                    }
                    input.readMessage(this.comparableAppLinkingInfo);
                    break;
                case 570:
                    int repeatedFieldArrayLength12 = WireFormatNano.getRepeatedFieldArrayLength(input, 570);
                    DiscoverTag[] discoverTagArr = this.discoverTag;
                    int length12 = discoverTagArr == null ? 0 : discoverTagArr.length;
                    int i12 = repeatedFieldArrayLength12 + length12;
                    DiscoverTag[] discoverTagArr2 = new DiscoverTag[i12];
                    if (length12 != 0) {
                        System.arraycopy(this.discoverTag, 0, discoverTagArr2, 0, length12);
                    }
                    while (length12 < i12 - 1) {
                        discoverTagArr2[length12] = new DiscoverTag();
                        input.readMessage(discoverTagArr2[length12]);
                        input.readTag();
                        length12++;
                    }
                    discoverTagArr2[length12] = new DiscoverTag();
                    input.readMessage(discoverTagArr2[length12]);
                    this.discoverTag = discoverTagArr2;
                    break;
                case 578:
                    int repeatedFieldArrayLength13 = WireFormatNano.getRepeatedFieldArrayLength(input, 578);
                    DecideBadge[] decideBadgeArr = this.decideBadge;
                    int length13 = decideBadgeArr == null ? 0 : decideBadgeArr.length;
                    int i13 = repeatedFieldArrayLength13 + length13;
                    DecideBadge[] decideBadgeArr2 = new DecideBadge[i13];
                    if (length13 != 0) {
                        System.arraycopy(this.decideBadge, 0, decideBadgeArr2, 0, length13);
                    }
                    while (length13 < i13 - 1) {
                        decideBadgeArr2[length13] = new DecideBadge();
                        input.readMessage(decideBadgeArr2[length13]);
                        input.readTag();
                        length13++;
                    }
                    decideBadgeArr2[length13] = new DecideBadge();
                    input.readMessage(decideBadgeArr2[length13]);
                    this.decideBadge = decideBadgeArr2;
                    break;
                case 586:
                    MembershipPromotion membershipPromotion = (MembershipPromotion) input.readMessageLite(MembershipPromotion.parser());
                    MembershipPromotion membershipPromotion2 = this.membershipPromotion;
                    if (membershipPromotion2 != null) {
                        membershipPromotion = membershipPromotion2;
                    }
                    this.membershipPromotion = membershipPromotion;
                    break;
                case 594:
                    PointsTransaction pointsTransaction = (PointsTransaction) input.readMessageLite(PointsTransaction.parser());
                    PointsTransaction pointsTransaction2 = this.pointsTransaction;
                    if (pointsTransaction2 != null) {
                        pointsTransaction = pointsTransaction2;
                    }
                    this.pointsTransaction = pointsTransaction;
                    break;
                case 602:
                    if (this.externalAppLink == null) {
                        this.externalAppLink = new Link();
                    }
                    input.readMessage(this.externalAppLink);
                    break;
                case 610:
                    ExternalAppLinkDetails externalAppLinkDetails = (ExternalAppLinkDetails) input.readMessageLite(ExternalAppLinkDetails.parser());
                    ExternalAppLinkDetails externalAppLinkDetails2 = this.externalAppLinkDetails;
                    if (externalAppLinkDetails2 != null) {
                        externalAppLinkDetails = externalAppLinkDetails2;
                    }
                    this.externalAppLinkDetails = externalAppLinkDetails;
                    break;
                case 618:
                    InlineVideoCardMetadata inlineVideoCardMetadata = (InlineVideoCardMetadata) input.readMessageLite(InlineVideoCardMetadata.parser());
                    InlineVideoCardMetadata inlineVideoCardMetadata2 = this.inlineVideoCardMetadata;
                    if (inlineVideoCardMetadata2 != null) {
                        inlineVideoCardMetadata = inlineVideoCardMetadata2;
                    }
                    this.inlineVideoCardMetadata = inlineVideoCardMetadata;
                    break;
                case 626:
                    LoyaltySignupTierCard loyaltySignupTierCard = (LoyaltySignupTierCard) input.readMessageLite(LoyaltySignupTierCard.parser());
                    LoyaltySignupTierCard loyaltySignupTierCard2 = this.loyaltySignupTierCard;
                    if (loyaltySignupTierCard2 != null) {
                        loyaltySignupTierCard = loyaltySignupTierCard2;
                    }
                    this.loyaltySignupTierCard = loyaltySignupTierCard;
                    break;
                case 634:
                    if (this.liveOpsClusterCardData == null) {
                        this.liveOpsClusterCardData = new LiveOpsV2Event();
                    }
                    input.readMessage(this.liveOpsClusterCardData);
                    break;
                case 642:
                    this.liveOpsUrl_ = input.readString();
                    this.bitField0_ |= 2048;
                    break;
                case 650:
                    AppsModularMdpMetadata appsModularMdpMetadata = (AppsModularMdpMetadata) input.readMessageLite(AppsModularMdpMetadata.parser());
                    AppsModularMdpMetadata appsModularMdpMetadata2 = this.appsModularMdpMetadata;
                    if (appsModularMdpMetadata2 != null) {
                        appsModularMdpMetadata = appsModularMdpMetadata2;
                    }
                    this.appsModularMdpMetadata = appsModularMdpMetadata;
                    break;
                case 656:
                    this.showExpirationInCard_ = input.readBool();
                    this.bitField0_ |= 4096;
                    break;
                case 666:
                    UserVoteCard userVoteCard = (UserVoteCard) input.readMessageLite(UserVoteCard.parser());
                    UserVoteCard userVoteCard2 = this.userVoteCard;
                    if (userVoteCard2 != null) {
                        userVoteCard = userVoteCard2;
                    }
                    this.userVoteCard = userVoteCard;
                    break;
                case 674:
                    MembershipTierBenefit membershipTierBenefit = (MembershipTierBenefit) input.readMessageLite(MembershipTierBenefit.parser());
                    MembershipTierBenefit membershipTierBenefit2 = this.membershipTierBenefit;
                    if (membershipTierBenefit2 != null) {
                        membershipTierBenefit = membershipTierBenefit2;
                    }
                    this.membershipTierBenefit = membershipTierBenefit;
                    break;
                case 682:
                    this.detailsPagePromotionUrl_ = input.readString();
                    this.bitField0_ |= FragmentTransaction.TRANSIT_EXIT_MASK;
                    break;
                case 690:
                    InstantAppsInfo instantAppsInfo = (InstantAppsInfo) input.readMessageLite(InstantAppsInfo.parser());
                    InstantAppsInfo instantAppsInfo2 = this.instantAppsInfo;
                    if (instantAppsInfo2 != null) {
                        instantAppsInfo = instantAppsInfo2;
                    }
                    this.instantAppsInfo = instantAppsInfo;
                    break;
                case 698:
                    PlayPassSpecialClusterCardMetadata playPassSpecialClusterCardMetadata = (PlayPassSpecialClusterCardMetadata) input.readMessageLite(PlayPassSpecialClusterCardMetadata.parser());
                    PlayPassSpecialClusterCardMetadata playPassSpecialClusterCardMetadata2 = this.playPassSpecialClusterCardMetadata;
                    if (playPassSpecialClusterCardMetadata2 != null) {
                        playPassSpecialClusterCardMetadata = playPassSpecialClusterCardMetadata2;
                    }
                    this.playPassSpecialClusterCardMetadata = playPassSpecialClusterCardMetadata;
                    break;
                case 706:
                    this.localizedPreorderAvailableDate_ = input.readString();
                    this.bitField0_ |= 2;
                    break;
                case 714:
                    if (this.review == null) {
                        this.review = new Review();
                    }
                    input.readMessage(this.review);
                    break;
                case 722:
                    ImmersiveVideoRowMetadata immersiveVideoRowMetadata = (ImmersiveVideoRowMetadata) input.readMessageLite(ImmersiveVideoRowMetadata.parser());
                    ImmersiveVideoRowMetadata immersiveVideoRowMetadata2 = this.ivrMetadata;
                    if (immersiveVideoRowMetadata2 != null) {
                        immersiveVideoRowMetadata = immersiveVideoRowMetadata2;
                    }
                    this.ivrMetadata = immersiveVideoRowMetadata;
                    break;
                case 730:
                    ModuloCardMetadata moduloCardMetadata = (ModuloCardMetadata) input.readMessageLite(ModuloCardMetadata.parser());
                    ModuloCardMetadata moduloCardMetadata2 = this.moduloCardMetadata;
                    if (moduloCardMetadata2 != null) {
                        moduloCardMetadata = moduloCardMetadata2;
                    }
                    this.moduloCardMetadata = moduloCardMetadata;
                    break;
                case 738:
                    WideMediaMetadata wideMediaMetadata = (WideMediaMetadata) input.readMessageLite(WideMediaMetadata.parser());
                    WideMediaMetadata wideMediaMetadata2 = this.wideMediaMetadata;
                    if (wideMediaMetadata2 != null) {
                        wideMediaMetadata = wideMediaMetadata2;
                    }
                    this.wideMediaMetadata = wideMediaMetadata;
                    break;
                case 746:
                    WideCardInfoMetadataSection wideCardInfoMetadataSection = (WideCardInfoMetadataSection) input.readMessageLite(WideCardInfoMetadataSection.parser());
                    WideCardInfoMetadataSection wideCardInfoMetadataSection2 = this.wideCardInfoMetadataSection;
                    if (wideCardInfoMetadataSection2 != null) {
                        wideCardInfoMetadataSection = wideCardInfoMetadataSection2;
                    }
                    this.wideCardInfoMetadataSection = wideCardInfoMetadataSection;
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
