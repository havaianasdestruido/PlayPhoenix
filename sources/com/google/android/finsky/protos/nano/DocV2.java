package com.google.android.finsky.protos.nano;
import com.google.wireless.android.finsky.dfe.proto2api.AppStateStreamParams;
import com.google.wireless.android.finsky.dfe.proto2api.Containers;
import com.google.wireless.android.finsky.dfe.proto2api.CrossSellBundles;
import com.google.wireless.android.finsky.dfe.proto2api.DocDetails;
import com.google.wireless.android.finsky.dfe.proto2api.KidsQualityStatus;
import com.google.wireless.android.finsky.dfe.proto2api.PlayPassRibbon;
import com.google.wireless.android.finsky.dfe.proto2api.ReviewTip;
import com.google.wireless.android.finsky.proto2api.Rating;

import android.support.v4.app.FragmentTransaction;
import android.support.v4.app.NotificationCompat;
import com.google.android.finsky.protos.nano.DocDetails;
import com.google.android.finsky.protos.nano.FilterRules;
import com.google.android.finsky.protos.nano.SearchBehaviorProto;
import com.google.play.gateway.adapter.phonesky.proto.PhoneskyBackend;
import com.google.play.gateway.adapter.phonesky.proto.PhoneskyItemType;
import com.google.protobuf.CodedOutputStream;
import com.google.protobuf.Parser;
import com.google.protobuf.nano.CodedInputByteBufferNano;
import com.google.protobuf.nano.CodedOutputByteBufferNano;
import com.google.protobuf.nano.ExtendableMessageNano;
import com.google.protobuf.nano.InternalNano;
import com.google.protobuf.nano.WireFormatNano;
import java.io.IOException;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class DocV2 extends ExtendableMessageNano<DocV2> {
    private static volatile DocV2[] _emptyArray;

    public com.google.wireless.android.finsky.proto2api.Rating.AggregateRating aggregateRating;

    public com.google.android.finsky.protos.nano.Link allReviewsLink;

    public com.google.android.finsky.protos.nano.Annotations annotations;

    public com.google.wireless.android.finsky.dfe.proto2api.AppStateStreamParams[] appStateStreamParams;

    public java.lang.String autoTranslatedPromotionalDescription_;

    public com.google.android.finsky.protos.nano.FilterRules.Availability availability;

    public java.lang.String backendDocid_;

    public java.lang.Integer backendId_;

    public java.lang.String backendUrl_;

    public java.lang.Integer backend_;

    public com.google.android.finsky.protos.nano.DocV2[] child;

    public com.google.wireless.android.finsky.dfe.proto2api.Containers.ContainerMetadata containerMetadata;

    public java.lang.String creator_;

    public com.google.wireless.android.finsky.dfe.proto2api.CrossSellBundles crossSellBundles;

    public java.lang.String debugInfo_;

    public java.lang.String descriptionHtml_;

    public java.lang.String descriptionTitle_;

    public com.google.wireless.android.finsky.dfe.proto2api.DocDetails.DocumentDetails details;

    public java.lang.String detailsUrl_;

    public java.lang.Integer docType_;

    public java.lang.String docid_;

    public com.google.wireless.android.finsky.proto2api.Common.Image[] image;

    public java.lang.Integer itemType_;

    public com.google.wireless.android.finsky.dfe.proto2api.KidsQualityStatus kidsQualityStatus;

    public com.google.android.finsky.protos.nano.Common.Offer[] offer;

    public com.google.wireless.android.finsky.dfe.proto2api.PlayPassRibbon playPassRibbon;

    public com.google.wireless.android.finsky.dfe.proto2api.DocDetails.ProductDetails productDetails;

    public java.lang.String promotionalDescription_;

    public java.lang.String reviewQuestionsUrl_;

    public java.lang.String reviewSummaryUrl_;

    public java.lang.String reviewsUrl_;

    public java.lang.String shareUrl_;

    public java.lang.String snippetsUrl_;

    public java.lang.String subtitle_;

    public com.google.wireless.android.finsky.dfe.proto2api.ReviewTip[] tip;

    public java.lang.String title_;

    public java.lang.String translatedDescriptionHtml_;

    public com.google.protobuf.nano.FieldArray unknownFieldData;









    public boolean availableForPreregistration_;





    public int bitField0_;

    public int cachedSize;









    public boolean detailsReusable_;




    public boolean forceShareability_;




    public boolean mature_;








    public int searchBehaviorId_;

    public byte[] serverLogsCookie_;








    public boolean useWishlistAsPrimaryAction_;





    public static DocV2[] emptyArray() {
        if (_emptyArray == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                if (_emptyArray == null) {
                    _emptyArray = new DocV2[0];
                }
            }
        }
    }

    public String getTitle() {
        return this.title_;
    }

    public DocV2() {
        clear();
    }

    public DocV2 clear() {
        this.bitField0_ = 0;
        this.docid_ = "";
        this.backendDocid_ = "";
        this.docType_ = com.google.wireless.android.finsky.proto2api.Common.DocumentType.Id.ANDROID_APP == null ? null : Integer.valueOf(com.google.wireless.android.finsky.proto2api.Common.DocumentType.Id.ANDROID_APP.getNumber());
        this.itemType_ = PhoneskyItemType.ItemType.UNKNOWN_ITEM_TYPE == null ? null : Integer.valueOf(PhoneskyItemType.ItemType.UNKNOWN_ITEM_TYPE.getNumber());
        this.backendId_ = com.google.wireless.android.finsky.proto2api.Common.Backend.Id.MULTI_CONTAINER == null ? null : Integer.valueOf(com.google.wireless.android.finsky.proto2api.Common.Backend.Id.MULTI_CONTAINER.getNumber());
        this.backend_ = PhoneskyBackend.Backend.UNKNOWN_BACKEND == null ? null : Integer.valueOf(PhoneskyBackend.Backend.UNKNOWN_BACKEND.getNumber());
        this.title_ = "";
        this.subtitle_ = "";
        this.creator_ = "";
        this.descriptionTitle_ = "";
        this.descriptionHtml_ = "";
        this.translatedDescriptionHtml_ = "";
        this.promotionalDescription_ = "";
        this.autoTranslatedPromotionalDescription_ = "";
        this.offer = com.google.android.finsky.protos.nano.Common.Offer.emptyArray();
        this.availability = null;
        this.image = new com.google.wireless.android.finsky.proto2api.Common.Image[0];
        this.child = emptyArray();
        this.containerMetadata = null;
        this.details = null;
        this.productDetails = null;
        this.aggregateRating = null;
        this.annotations = null;
        this.detailsUrl_ = "";
        this.shareUrl_ = "";
        this.reviewsUrl_ = "";
        this.reviewQuestionsUrl_ = "";
        this.snippetsUrl_ = "";
        this.backendUrl_ = "";
        this.detailsReusable_ = false;
        this.serverLogsCookie_ = WireFormatNano.EMPTY_BYTES;
        this.mature_ = false;
        this.availableForPreregistration_ = false;
        this.tip = new ReviewTip[0];
        this.forceShareability_ = false;
        this.useWishlistAsPrimaryAction_ = false;
        this.debugInfo_ = "";
        this.searchBehaviorId_ = 0;
        this.appStateStreamParams = new AppStateStreamParams[0];
        this.reviewSummaryUrl_ = "";
        this.allReviewsLink = null;
        this.crossSellBundles = null;
        this.playPassRibbon = null;
        this.kidsQualityStatus = null;
        this.unknownFieldData = null;
        this.cachedSize = -1;
        return this;
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (o instanceof DocV2) {
            DocV2 docV2 = (DocV2) o;
            if ((this.bitField0_ & 1) == (docV2.bitField0_ & 1) && this.docid_.equals(docV2.docid_) && (this.bitField0_ & 2) == (docV2.bitField0_ & 2) && this.backendDocid_.equals(docV2.backendDocid_)) {
                int i = this.bitField0_;
                int i2 = i & 4;
                int i3 = docV2.bitField0_;
                if (i2 == (i3 & 4) && this.docType_ == docV2.docType_ && (i & 8) == (i3 & 8) && this.itemType_ == docV2.itemType_ && (i & 16) == (i3 & 16) && this.backendId_ == docV2.backendId_ && (i & 32) == (i3 & 32) && this.backend_ == docV2.backend_ && (i & 64) == (i3 & 64) && this.title_.equals(docV2.title_) && (this.bitField0_ & 128) == (docV2.bitField0_ & 128) && this.subtitle_.equals(docV2.subtitle_) && (this.bitField0_ & 256) == (docV2.bitField0_ & 256) && this.creator_.equals(docV2.creator_) && (this.bitField0_ & NotificationCompat.FLAG_GROUP_SUMMARY) == (docV2.bitField0_ & NotificationCompat.FLAG_GROUP_SUMMARY) && this.descriptionTitle_.equals(docV2.descriptionTitle_) && (this.bitField0_ & 1024) == (docV2.bitField0_ & 1024) && this.descriptionHtml_.equals(docV2.descriptionHtml_) && (this.bitField0_ & 2048) == (docV2.bitField0_ & 2048) && this.translatedDescriptionHtml_.equals(docV2.translatedDescriptionHtml_) && (this.bitField0_ & 4096) == (docV2.bitField0_ & 4096) && this.promotionalDescription_.equals(docV2.promotionalDescription_) && (this.bitField0_ & FragmentTransaction.TRANSIT_EXIT_MASK) == (docV2.bitField0_ & FragmentTransaction.TRANSIT_EXIT_MASK) && this.autoTranslatedPromotionalDescription_.equals(docV2.autoTranslatedPromotionalDescription_) && InternalNano.equals(this.offer, docV2.offer)) {
                    FilterRules.Availability availability = this.availability;
                    if (availability == null) {
                        if (docV2.availability != null) {
                            return false;
                        }
                    } else if (!availability.equals(docV2.availability)) {
                        return false;
                    }
                    if (InternalNano.equals(this.image, docV2.image) && InternalNano.equals(this.child, docV2.child)) {
                        Containers.ContainerMetadata containerMetadata = this.containerMetadata;
                        if (containerMetadata == null) {
                            if (docV2.containerMetadata != null) {
                                return false;
                            }
                        } else if (!containerMetadata.equals(docV2.containerMetadata)) {
                            return false;
                        }
                        com.google.wireless.android.finsky.dfe.proto2api.DocDetails.DocumentDetails documentDetails = this.details;
                        if (documentDetails == null) {
                            if (docV2.details != null) {
                                return false;
                            }
                        } else if (!documentDetails.equals(docV2.details)) {
                            return false;
                        }
                        com.google.wireless.android.finsky.dfe.proto2api.DocDetails.ProductDetails productDetails = this.productDetails;
                        if (productDetails == null) {
                            if (docV2.productDetails != null) {
                                return false;
                            }
                        } else if (!productDetails.equals(docV2.productDetails)) {
                            return false;
                        }
                        Rating.AggregateRating aggregateRating = this.aggregateRating;
                        if (aggregateRating == null) {
                            if (docV2.aggregateRating != null) {
                                return false;
                            }
                        } else if (!aggregateRating.equals(docV2.aggregateRating)) {
                            return false;
                        }
                        Annotations annotations = this.annotations;
                        if (annotations == null) {
                            if (docV2.annotations != null) {
                                return false;
                            }
                        } else if (!annotations.equals(docV2.annotations)) {
                            return false;
                        }
                        if ((this.bitField0_ & 16384) == (docV2.bitField0_ & 16384) && this.detailsUrl_.equals(docV2.detailsUrl_) && (this.bitField0_ & 32768) == (32768 & docV2.bitField0_) && this.shareUrl_.equals(docV2.shareUrl_) && (this.bitField0_ & 65536) == (65536 & docV2.bitField0_) && this.reviewsUrl_.equals(docV2.reviewsUrl_) && (this.bitField0_ & 131072) == (131072 & docV2.bitField0_) && this.reviewQuestionsUrl_.equals(docV2.reviewQuestionsUrl_) && (this.bitField0_ & 262144) == (262144 & docV2.bitField0_) && this.snippetsUrl_.equals(docV2.snippetsUrl_) && (this.bitField0_ & 524288) == (524288 & docV2.bitField0_) && this.backendUrl_.equals(docV2.backendUrl_)) {
                            int i4 = this.bitField0_;
                            int i5 = i4 & 1048576;
                            int i6 = docV2.bitField0_;
                            if (i5 == (1048576 & i6) && this.detailsReusable_ == docV2.detailsReusable_ && (i4 & 2097152) == (2097152 & i6) && Arrays.equals(this.serverLogsCookie_, docV2.serverLogsCookie_)) {
                                int i7 = this.bitField0_;
                                int i8 = 4194304 & i7;
                                int i9 = docV2.bitField0_;
                                if (i8 == (4194304 & i9) && this.mature_ == docV2.mature_ && (i7 & 8388608) == (8388608 & i9) && this.availableForPreregistration_ == docV2.availableForPreregistration_ && InternalNano.equals(this.tip, docV2.tip)) {
                                    int i10 = this.bitField0_;
                                    int i11 = 16777216 & i10;
                                    int i12 = docV2.bitField0_;
                                    if (i11 == (16777216 & i12) && this.forceShareability_ == docV2.forceShareability_ && (33554432 & i10) == (33554432 & i12) && this.useWishlistAsPrimaryAction_ == docV2.useWishlistAsPrimaryAction_ && (i10 & 67108864) == (67108864 & i12) && this.debugInfo_.equals(docV2.debugInfo_) && (this.bitField0_ & 134217728) == (docV2.bitField0_ & 134217728) && this.searchBehaviorId_ == docV2.searchBehaviorId_ && InternalNano.equals(this.appStateStreamParams, docV2.appStateStreamParams) && (this.bitField0_ & 268435456) == (docV2.bitField0_ & 268435456) && this.reviewSummaryUrl_.equals(docV2.reviewSummaryUrl_)) {
                                        Link link = this.allReviewsLink;
                                        if (link == null) {
                                            if (docV2.allReviewsLink != null) {
                                                return false;
                                            }
                                        } else if (!link.equals(docV2.allReviewsLink)) {
                                            return false;
                                        }
                                        CrossSellBundles crossSellBundles = this.crossSellBundles;
                                        if (crossSellBundles == null) {
                                            if (docV2.crossSellBundles != null) {
                                                return false;
                                            }
                                        } else if (!crossSellBundles.equals(docV2.crossSellBundles)) {
                                            return false;
                                        }
                                        PlayPassRibbon playPassRibbon = this.playPassRibbon;
                                        if (playPassRibbon == null) {
                                            if (docV2.playPassRibbon != null) {
                                                return false;
                                            }
                                        } else if (!playPassRibbon.equals(docV2.playPassRibbon)) {
                                            return false;
                                        }
                                        KidsQualityStatus kidsQualityStatus = this.kidsQualityStatus;
                                        if (kidsQualityStatus == null) {
                                            if (docV2.kidsQualityStatus != null) {
                                                return false;
                                            }
                                        } else if (!kidsQualityStatus.equals(docV2.kidsQualityStatus)) {
                                            return false;
                                        }
                                        if (this.unknownFieldData == null || this.unknownFieldData.isEmpty()) {
                                            return docV2.unknownFieldData == null || docV2.unknownFieldData.isEmpty();
                                        }
                                        return this.unknownFieldData.equals(docV2.unknownFieldData);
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
        int hashCode = ((((527 + getClass().getName().hashCode()) * 31) + this.docid_.hashCode()) * 31) + this.backendDocid_.hashCode();
        Integer num = this.docType_;
        if (num != null) {
            hashCode = (hashCode * 31) + num.intValue();
        }
        Integer num2 = this.itemType_;
        if (num2 != null) {
            hashCode = (hashCode * 31) + num2.intValue();
        }
        Integer num3 = this.backendId_;
        if (num3 != null) {
            hashCode = (hashCode * 31) + num3.intValue();
        }
        Integer num4 = this.backend_;
        if (num4 != null) {
            hashCode = (hashCode * 31) + num4.intValue();
        }
        int hashCode2 = (((((((((((((((((hashCode * 31) + this.title_.hashCode()) * 31) + this.subtitle_.hashCode()) * 31) + this.creator_.hashCode()) * 31) + this.descriptionTitle_.hashCode()) * 31) + this.descriptionHtml_.hashCode()) * 31) + this.translatedDescriptionHtml_.hashCode()) * 31) + this.promotionalDescription_.hashCode()) * 31) + this.autoTranslatedPromotionalDescription_.hashCode()) * 31) + InternalNano.hashCode(this.offer);
        FilterRules.Availability availability = this.availability;
        int i = 0;
        int hashCode3 = (((((hashCode2 * 31) + (availability == null ? 0 : availability.hashCode())) * 31) + InternalNano.hashCode(this.image)) * 31) + InternalNano.hashCode(this.child);
        Containers.ContainerMetadata containerMetadata = this.containerMetadata;
        int hashCode4 = (hashCode3 * 31) + (containerMetadata == null ? 0 : containerMetadata.hashCode());
        com.google.wireless.android.finsky.dfe.proto2api.DocDetails.DocumentDetails documentDetails = this.details;
        int hashCode5 = (hashCode4 * 31) + (documentDetails == null ? 0 : documentDetails.hashCode());
        com.google.wireless.android.finsky.dfe.proto2api.DocDetails.ProductDetails productDetails = this.productDetails;
        int hashCode6 = (hashCode5 * 31) + (productDetails == null ? 0 : productDetails.hashCode());
        Rating.AggregateRating aggregateRating = this.aggregateRating;
        int hashCode7 = (hashCode6 * 31) + (aggregateRating == null ? 0 : aggregateRating.hashCode());
        Annotations annotations = this.annotations;
        int hashCode8 = (((((((((((((((((((((((((((((((((((hashCode7 * 31) + (annotations == null ? 0 : annotations.hashCode())) * 31) + this.detailsUrl_.hashCode()) * 31) + this.shareUrl_.hashCode()) * 31) + this.reviewsUrl_.hashCode()) * 31) + this.reviewQuestionsUrl_.hashCode()) * 31) + this.snippetsUrl_.hashCode()) * 31) + this.backendUrl_.hashCode()) * 31) + (this.detailsReusable_ ? 1231 : 1237)) * 31) + Arrays.hashCode(this.serverLogsCookie_)) * 31) + (this.mature_ ? 1231 : 1237)) * 31) + (this.availableForPreregistration_ ? 1231 : 1237)) * 31) + InternalNano.hashCode(this.tip)) * 31) + (this.forceShareability_ ? 1231 : 1237)) * 31) + (this.useWishlistAsPrimaryAction_ ? 1231 : 1237)) * 31) + this.debugInfo_.hashCode()) * 31) + this.searchBehaviorId_) * 31) + InternalNano.hashCode(this.appStateStreamParams)) * 31) + this.reviewSummaryUrl_.hashCode();
        Link link = this.allReviewsLink;
        int hashCode9 = (hashCode8 * 31) + (link == null ? 0 : link.hashCode());
        CrossSellBundles crossSellBundles = this.crossSellBundles;
        int hashCode10 = (hashCode9 * 31) + (crossSellBundles == null ? 0 : crossSellBundles.hashCode());
        PlayPassRibbon playPassRibbon = this.playPassRibbon;
        int hashCode11 = (hashCode10 * 31) + (playPassRibbon == null ? 0 : playPassRibbon.hashCode());
        KidsQualityStatus kidsQualityStatus = this.kidsQualityStatus;
        int hashCode12 = ((hashCode11 * 31) + (kidsQualityStatus == null ? 0 : kidsQualityStatus.hashCode())) * 31;
        if (this.unknownFieldData != null && !this.unknownFieldData.isEmpty()) {
            i = this.unknownFieldData.hashCode();
        }
        return hashCode12 + i;
    }

    @Override // com.google.protobuf.nano.ExtendableMessageNano, com.google.protobuf.nano.MessageNano
    public void writeTo(CodedOutputByteBufferNano output) throws IOException {
        Integer num;
        Integer num2;
        Integer num3;
        Integer num4;
        if ((this.bitField0_ & 1) != 0) {
            output.writeString(1, this.docid_);
        }
        if ((this.bitField0_ & 2) != 0) {
            output.writeString(2, this.backendDocid_);
        }
        if ((this.bitField0_ & 4) != 0 && (num4 = this.docType_) != null) {
            output.writeInt32(3, num4.intValue());
        }
        if ((this.bitField0_ & 16) != 0 && (num3 = this.backendId_) != null) {
            output.writeInt32(4, num3.intValue());
        }
        if ((this.bitField0_ & 64) != 0) {
            output.writeString(5, this.title_);
        }
        if ((this.bitField0_ & 256) != 0) {
            output.writeString(6, this.creator_);
        }
        if ((this.bitField0_ & 1024) != 0) {
            output.writeString(7, this.descriptionHtml_);
        }
        com.google.android.finsky.protos.nano.Common.Offer[] offerArr = this.offer;
        int i = 0;
        if (offerArr != null && offerArr.length > 0) {
            int i2 = 0;
            while (true) {
                com.google.android.finsky.protos.nano.Common.Offer[] offerArr2 = this.offer;
                if (i2 >= offerArr2.length) {
                    break;
                }
                com.google.android.finsky.protos.nano.Common.Offer offer = offerArr2[i2];
                if (offer != null) {
                    output.writeMessage(8, offer);
                }
                i2++;
            }
        }
        FilterRules.Availability availability = this.availability;
        if (availability != null) {
            output.writeMessage(9, availability);
        }
        com.google.wireless.android.finsky.proto2api.Common.Image[] imageArr = this.image;
        if (imageArr != null && imageArr.length > 0) {
            int i3 = 0;
            while (true) {
                com.google.wireless.android.finsky.proto2api.Common.Image[] imageArr2 = this.image;
                if (i3 >= imageArr2.length) {
                    break;
                }
                com.google.wireless.android.finsky.proto2api.Common.Image image = imageArr2[i3];
                if (image != null) {
                    output.writeMessageLite(10, image);
                }
                i3++;
            }
        }
        DocV2[] docV2Arr = this.child;
        if (docV2Arr != null && docV2Arr.length > 0) {
            int i4 = 0;
            while (true) {
                DocV2[] docV2Arr2 = this.child;
                if (i4 >= docV2Arr2.length) {
                    break;
                }
                DocV2 docV2 = docV2Arr2[i4];
                if (docV2 != null) {
                    output.writeMessage(11, docV2);
                }
                i4++;
            }
        }
        Containers.ContainerMetadata containerMetadata = this.containerMetadata;
        if (containerMetadata != null) {
            output.writeMessageLite(12, containerMetadata);
        }
        com.google.wireless.android.finsky.dfe.proto2api.DocDetails.DocumentDetails documentDetails = this.details;
        if (documentDetails != null) {
            output.writeMessage(13, documentDetails);
        }
        Rating.AggregateRating aggregateRating = this.aggregateRating;
        if (aggregateRating != null) {
            output.writeMessageLite(14, aggregateRating);
        }
        Annotations annotations = this.annotations;
        if (annotations != null) {
            output.writeMessage(15, annotations);
        }
        if ((this.bitField0_ & 16384) != 0) {
            output.writeString(16, this.detailsUrl_);
        }
        if ((this.bitField0_ & 32768) != 0) {
            output.writeString(17, this.shareUrl_);
        }
        if ((this.bitField0_ & 65536) != 0) {
            output.writeString(18, this.reviewsUrl_);
        }
        if ((this.bitField0_ & 524288) != 0) {
            output.writeString(19, this.backendUrl_);
        }
        if ((this.bitField0_ & 1048576) != 0) {
            output.writeBool(21, this.detailsReusable_);
        }
        if ((this.bitField0_ & 128) != 0) {
            output.writeString(22, this.subtitle_);
        }
        if ((this.bitField0_ & 2048) != 0) {
            output.writeString(23, this.translatedDescriptionHtml_);
        }
        if ((this.bitField0_ & 2097152) != 0) {
            output.writeBytes(24, this.serverLogsCookie_);
        }
        com.google.wireless.android.finsky.dfe.proto2api.DocDetails.ProductDetails productDetails = this.productDetails;
        if (productDetails != null) {
            output.writeMessageLite(25, productDetails);
        }
        if ((this.bitField0_ & 4194304) != 0) {
            output.writeBool(26, this.mature_);
        }
        if ((this.bitField0_ & 4096) != 0) {
            output.writeString(27, this.promotionalDescription_);
        }
        if ((this.bitField0_ & 8388608) != 0) {
            output.writeBool(29, this.availableForPreregistration_);
        }
        ReviewTip[] reviewTipArr = this.tip;
        if (reviewTipArr != null && reviewTipArr.length > 0) {
            int i5 = 0;
            while (true) {
                ReviewTip[] reviewTipArr2 = this.tip;
                if (i5 >= reviewTipArr2.length) {
                    break;
                }
                ReviewTip reviewTip = reviewTipArr2[i5];
                if (reviewTip != null) {
                    output.writeMessageLite(30, reviewTip);
                }
                i5++;
            }
        }
        if ((this.bitField0_ & 262144) != 0) {
            output.writeString(31, this.snippetsUrl_);
        }
        if ((this.bitField0_ & 16777216) != 0) {
            output.writeBool(32, this.forceShareability_);
        }
        if ((this.bitField0_ & 33554432) != 0) {
            output.writeBool(33, this.useWishlistAsPrimaryAction_);
        }
        if ((this.bitField0_ & 131072) != 0) {
            output.writeString(34, this.reviewQuestionsUrl_);
        }
        if ((this.bitField0_ & 67108864) != 0) {
            output.writeString(35, this.debugInfo_);
        }
        if ((this.bitField0_ & FragmentTransaction.TRANSIT_EXIT_MASK) != 0) {
            output.writeString(36, this.autoTranslatedPromotionalDescription_);
        }
        if ((this.bitField0_ & 134217728) != 0) {
            output.writeInt32(37, this.searchBehaviorId_);
        }
        AppStateStreamParams[] appStateStreamParamsArr = this.appStateStreamParams;
        if (appStateStreamParamsArr != null && appStateStreamParamsArr.length > 0) {
            while (true) {
                AppStateStreamParams[] appStateStreamParamsArr2 = this.appStateStreamParams;
                if (i >= appStateStreamParamsArr2.length) {
                    break;
                }
                AppStateStreamParams appStateStreamParams = appStateStreamParamsArr2[i];
                if (appStateStreamParams != null) {
                    output.writeMessageLite(38, appStateStreamParams);
                }
                i++;
            }
        }
        if ((this.bitField0_ & 268435456) != 0) {
            output.writeString(39, this.reviewSummaryUrl_);
        }
        Link link = this.allReviewsLink;
        if (link != null) {
            output.writeMessage(40, link);
        }
        CrossSellBundles crossSellBundles = this.crossSellBundles;
        if (crossSellBundles != null) {
            output.writeMessageLite(41, crossSellBundles);
        }
        PlayPassRibbon playPassRibbon = this.playPassRibbon;
        if (playPassRibbon != null) {
            output.writeMessageLite(42, playPassRibbon);
        }
        if ((this.bitField0_ & 32) != 0 && (num2 = this.backend_) != null) {
            output.writeInt32(43, num2.intValue());
        }
        if ((this.bitField0_ & NotificationCompat.FLAG_GROUP_SUMMARY) != 0) {
            output.writeString(44, this.descriptionTitle_);
        }
        if ((this.bitField0_ & 8) != 0 && (num = this.itemType_) != null) {
            output.writeInt32(45, num.intValue());
        }
        KidsQualityStatus kidsQualityStatus = this.kidsQualityStatus;
        if (kidsQualityStatus != null) {
            output.writeMessageLite(46, kidsQualityStatus);
        }
        super.writeTo(output);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.protobuf.nano.ExtendableMessageNano, com.google.protobuf.nano.MessageNano
    public int computeSerializedSize() {
        Integer num;
        Integer num2;
        Integer num3;
        Integer num4;
        int computeSerializedSize = super.computeSerializedSize();
        if ((this.bitField0_ & 1) != 0) {
            computeSerializedSize += CodedOutputByteBufferNano.computeStringSize(1, this.docid_);
        }
        if ((this.bitField0_ & 2) != 0) {
            computeSerializedSize += CodedOutputByteBufferNano.computeStringSize(2, this.backendDocid_);
        }
        if ((this.bitField0_ & 4) != 0 && (num4 = this.docType_) != null) {
            computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(3, num4.intValue());
        }
        if ((this.bitField0_ & 16) != 0 && (num3 = this.backendId_) != null) {
            computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(4, num3.intValue());
        }
        if ((this.bitField0_ & 64) != 0) {
            computeSerializedSize += CodedOutputByteBufferNano.computeStringSize(5, this.title_);
        }
        if ((this.bitField0_ & 256) != 0) {
            computeSerializedSize += CodedOutputByteBufferNano.computeStringSize(6, this.creator_);
        }
        if ((this.bitField0_ & 1024) != 0) {
            computeSerializedSize += CodedOutputByteBufferNano.computeStringSize(7, this.descriptionHtml_);
        }
        com.google.android.finsky.protos.nano.Common.Offer[] offerArr = this.offer;
        int i = 0;
        if (offerArr != null && offerArr.length > 0) {
            int i2 = computeSerializedSize;
            int i3 = 0;
            while (true) {
                com.google.android.finsky.protos.nano.Common.Offer[] offerArr2 = this.offer;
                if (i3 >= offerArr2.length) {
                    break;
                }
                com.google.android.finsky.protos.nano.Common.Offer offer = offerArr2[i3];
                if (offer != null) {
                    i2 += CodedOutputByteBufferNano.computeMessageSize(8, offer);
                }
                i3++;
            }
            computeSerializedSize = i2;
        }
        FilterRules.Availability availability = this.availability;
        if (availability != null) {
            computeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(9, availability);
        }
        com.google.wireless.android.finsky.proto2api.Common.Image[] imageArr = this.image;
        if (imageArr != null && imageArr.length > 0) {
            int i4 = computeSerializedSize;
            int i5 = 0;
            while (true) {
                com.google.wireless.android.finsky.proto2api.Common.Image[] imageArr2 = this.image;
                if (i5 >= imageArr2.length) {
                    break;
                }
                com.google.wireless.android.finsky.proto2api.Common.Image image = imageArr2[i5];
                if (image != null) {
                    i4 += CodedOutputStream.computeMessageSize(10, image);
                }
                i5++;
            }
            computeSerializedSize = i4;
        }
        DocV2[] docV2Arr = this.child;
        if (docV2Arr != null && docV2Arr.length > 0) {
            int i6 = computeSerializedSize;
            int i7 = 0;
            while (true) {
                DocV2[] docV2Arr2 = this.child;
                if (i7 >= docV2Arr2.length) {
                    break;
                }
                DocV2 docV2 = docV2Arr2[i7];
                if (docV2 != null) {
                    i6 += CodedOutputByteBufferNano.computeMessageSize(11, docV2);
                }
                i7++;
            }
            computeSerializedSize = i6;
        }
        Containers.ContainerMetadata containerMetadata = this.containerMetadata;
        if (containerMetadata != null) {
            computeSerializedSize += CodedOutputStream.computeMessageSize(12, containerMetadata);
        }
        com.google.wireless.android.finsky.dfe.proto2api.DocDetails.DocumentDetails documentDetails = this.details;
        if (documentDetails != null) {
            computeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(13, documentDetails);
        }
        Rating.AggregateRating aggregateRating = this.aggregateRating;
        if (aggregateRating != null) {
            computeSerializedSize += CodedOutputStream.computeMessageSize(14, aggregateRating);
        }
        Annotations annotations = this.annotations;
        if (annotations != null) {
            computeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(15, annotations);
        }
        if ((this.bitField0_ & 16384) != 0) {
            computeSerializedSize += CodedOutputByteBufferNano.computeStringSize(16, this.detailsUrl_);
        }
        if ((this.bitField0_ & 32768) != 0) {
            computeSerializedSize += CodedOutputByteBufferNano.computeStringSize(17, this.shareUrl_);
        }
        if ((this.bitField0_ & 65536) != 0) {
            computeSerializedSize += CodedOutputByteBufferNano.computeStringSize(18, this.reviewsUrl_);
        }
        if ((this.bitField0_ & 524288) != 0) {
            computeSerializedSize += CodedOutputByteBufferNano.computeStringSize(19, this.backendUrl_);
        }
        if ((this.bitField0_ & 1048576) != 0) {
            computeSerializedSize += CodedOutputByteBufferNano.computeBoolSize(21, this.detailsReusable_);
        }
        if ((this.bitField0_ & 128) != 0) {
            computeSerializedSize += CodedOutputByteBufferNano.computeStringSize(22, this.subtitle_);
        }
        if ((this.bitField0_ & 2048) != 0) {
            computeSerializedSize += CodedOutputByteBufferNano.computeStringSize(23, this.translatedDescriptionHtml_);
        }
        if ((this.bitField0_ & 2097152) != 0) {
            computeSerializedSize += CodedOutputByteBufferNano.computeBytesSize(24, this.serverLogsCookie_);
        }
        com.google.wireless.android.finsky.dfe.proto2api.DocDetails.ProductDetails productDetails = this.productDetails;
        if (productDetails != null) {
            computeSerializedSize += CodedOutputStream.computeMessageSize(25, productDetails);
        }
        if ((this.bitField0_ & 4194304) != 0) {
            computeSerializedSize += CodedOutputByteBufferNano.computeBoolSize(26, this.mature_);
        }
        if ((this.bitField0_ & 4096) != 0) {
            computeSerializedSize += CodedOutputByteBufferNano.computeStringSize(27, this.promotionalDescription_);
        }
        if ((this.bitField0_ & 8388608) != 0) {
            computeSerializedSize += CodedOutputByteBufferNano.computeBoolSize(29, this.availableForPreregistration_);
        }
        ReviewTip[] reviewTipArr = this.tip;
        if (reviewTipArr != null && reviewTipArr.length > 0) {
            int i8 = computeSerializedSize;
            int i9 = 0;
            while (true) {
                ReviewTip[] reviewTipArr2 = this.tip;
                if (i9 >= reviewTipArr2.length) {
                    break;
                }
                ReviewTip reviewTip = reviewTipArr2[i9];
                if (reviewTip != null) {
                    i8 += CodedOutputStream.computeMessageSize(30, reviewTip);
                }
                i9++;
            }
            computeSerializedSize = i8;
        }
        if ((this.bitField0_ & 262144) != 0) {
            computeSerializedSize += CodedOutputByteBufferNano.computeStringSize(31, this.snippetsUrl_);
        }
        if ((this.bitField0_ & 16777216) != 0) {
            computeSerializedSize += CodedOutputByteBufferNano.computeBoolSize(32, this.forceShareability_);
        }
        if ((this.bitField0_ & 33554432) != 0) {
            computeSerializedSize += CodedOutputByteBufferNano.computeBoolSize(33, this.useWishlistAsPrimaryAction_);
        }
        if ((this.bitField0_ & 131072) != 0) {
            computeSerializedSize += CodedOutputByteBufferNano.computeStringSize(34, this.reviewQuestionsUrl_);
        }
        if ((this.bitField0_ & 67108864) != 0) {
            computeSerializedSize += CodedOutputByteBufferNano.computeStringSize(35, this.debugInfo_);
        }
        if ((this.bitField0_ & FragmentTransaction.TRANSIT_EXIT_MASK) != 0) {
            computeSerializedSize += CodedOutputByteBufferNano.computeStringSize(36, this.autoTranslatedPromotionalDescription_);
        }
        if ((this.bitField0_ & 134217728) != 0) {
            computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(37, this.searchBehaviorId_);
        }
        AppStateStreamParams[] appStateStreamParamsArr = this.appStateStreamParams;
        if (appStateStreamParamsArr != null && appStateStreamParamsArr.length > 0) {
            while (true) {
                AppStateStreamParams[] appStateStreamParamsArr2 = this.appStateStreamParams;
                if (i >= appStateStreamParamsArr2.length) {
                    break;
                }
                AppStateStreamParams appStateStreamParams = appStateStreamParamsArr2[i];
                if (appStateStreamParams != null) {
                    computeSerializedSize += CodedOutputStream.computeMessageSize(38, appStateStreamParams);
                }
                i++;
            }
        }
        if ((this.bitField0_ & 268435456) != 0) {
            computeSerializedSize += CodedOutputByteBufferNano.computeStringSize(39, this.reviewSummaryUrl_);
        }
        Link link = this.allReviewsLink;
        if (link != null) {
            computeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(40, link);
        }
        CrossSellBundles crossSellBundles = this.crossSellBundles;
        if (crossSellBundles != null) {
            computeSerializedSize += CodedOutputStream.computeMessageSize(41, crossSellBundles);
        }
        PlayPassRibbon playPassRibbon = this.playPassRibbon;
        if (playPassRibbon != null) {
            computeSerializedSize += CodedOutputStream.computeMessageSize(42, playPassRibbon);
        }
        if ((this.bitField0_ & 32) != 0 && (num2 = this.backend_) != null) {
            computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(43, num2.intValue());
        }
        if ((this.bitField0_ & NotificationCompat.FLAG_GROUP_SUMMARY) != 0) {
            computeSerializedSize += CodedOutputByteBufferNano.computeStringSize(44, this.descriptionTitle_);
        }
        if ((this.bitField0_ & 8) != 0 && (num = this.itemType_) != null) {
            computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(45, num.intValue());
        }
        KidsQualityStatus kidsQualityStatus = this.kidsQualityStatus;
        if (kidsQualityStatus != null) {
            return computeSerializedSize + CodedOutputStream.computeMessageSize(46, kidsQualityStatus);
        }
        return computeSerializedSize;
    }

    @Override // com.google.protobuf.nano.MessageNano
    public DocV2 mergeFrom(CodedInputByteBufferNano input) throws IOException {
        while (true) {
            int readTag = input.readTag();
            switch (readTag) {
                case 0:
                    return this;
                case 10:
                    this.docid_ = input.readString();
                    this.bitField0_ |= 1;
                    break;
                case 18:
                    this.backendDocid_ = input.readString();
                    this.bitField0_ |= 2;
                    break;
                case 24:
                    this.bitField0_ |= 4;
                    int position = input.getPosition();
                    int readInt32 = input.readInt32();
                    switch (readInt32) {
                        case 1:
                        case 2:
                        case 3:
                        case 4:
                        case 5:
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
                        case 17:
                        case 18:
                        case 19:
                        case 20:
                        case 21:
                        case 22:
                        case 23:
                        case 24:
                        case 25:
                        case 26:
                        case 27:
                        case 28:
                        case 29:
                        case 30:
                        case 31:
                        case 32:
                        case 33:
                        case 34:
                        case 35:
                        case 36:
                        case 37:
                        case 38:
                        case 39:
                        case 40:
                        case 41:
                        case 42:
                        case 43:
                        case 44:
                        case 45:
                        case 46:
                        case 47:
                        case 48:
                        case 49:
                        case 50:
                        case 51:
                        case 52:
                        case 53:
                        case 54:
                        case 55:
                        case 56:
                        case 57:
                        case 58:
                        case 59:
                        case 60:
                        case 61:
                        case 62:
                        case 63:
                        case 64:
                        case 65:
                        case 66:
                        case 67:
                        case 68:
                        case 69:
                        case 70:
                        case 71:
                        case 72:
                        case 73:
                        case 74:
                        case 75:
                        case 76:
                        case 77:
                        case 78:
                        case 79:
                        case 80:
                        case 81:
                        case 82:
                        case 83:
                        case 84:
                        case 85:
                        case 86:
                        case 87:
                        case 88:
                        case 89:
                        case 90:
                        case 91:
                        case 92:
                        case 93:
                        case 94:
                        case 95:
                        case 96:
                        case 97:
                        case 98:
                        case 99:
                        case 100:
                        case 101:
                        case 102:
                        case 103:
                        case 104:
                        case 105:
                        case 106:
                        case 107:
                        case 108:
                        case 109:
                        case 110:
                        case 111:
                        case 112:
                        case 113:
                        case 114:
                        case 115:
                        case 116:
                        case 117:
                        case 118:
                            this.docType_ = Integer.valueOf(readInt32);
                            this.bitField0_ |= 4;
                            continue;
                        default:
                            input.rewindToPosition(position);
                            storeUnknownField(input, readTag);
                            continue;
                    }
                case 32:
                    this.bitField0_ |= 16;
                    int position2 = input.getPosition();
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
                            this.backendId_ = Integer.valueOf(readInt322);
                            this.bitField0_ |= 16;
                            continue;
                        case 8:
                        default:
                            input.rewindToPosition(position2);
                            storeUnknownField(input, readTag);
                            continue;
                    }
                case 42:
                    this.title_ = input.readString();
                    this.bitField0_ |= 64;
                    break;
                case 50:
                    this.creator_ = input.readString();
                    this.bitField0_ |= 256;
                    break;
                case 58:
                    this.descriptionHtml_ = input.readString();
                    this.bitField0_ |= 1024;
                    break;
                case 66:
                    int repeatedFieldArrayLength = WireFormatNano.getRepeatedFieldArrayLength(input, 66);
                    com.google.android.finsky.protos.nano.Common.Offer[] offerArr = this.offer;
                    int length = offerArr == null ? 0 : offerArr.length;
                    int i = repeatedFieldArrayLength + length;
                    com.google.android.finsky.protos.nano.Common.Offer[] offerArr2 = new com.google.android.finsky.protos.nano.Common.Offer[i];
                    if (length != 0) {
                        System.arraycopy(this.offer, 0, offerArr2, 0, length);
                    }
                    while (length < i - 1) {
                        offerArr2[length] = new com.google.android.finsky.protos.nano.Common.Offer();
                        input.readMessage(offerArr2[length]);
                        input.readTag();
                        length++;
                    }
                    offerArr2[length] = new com.google.android.finsky.protos.nano.Common.Offer();
                    input.readMessage(offerArr2[length]);
                    this.offer = offerArr2;
                    break;
                case 74:
                    if (this.availability == null) {
                        this.availability = new FilterRules.Availability();
                    }
                    input.readMessage(this.availability);
                    break;
                case 82:
                    int repeatedFieldArrayLength2 = WireFormatNano.getRepeatedFieldArrayLength(input, 82);
                    com.google.wireless.android.finsky.proto2api.Common.Image[] imageArr = this.image;
                    int length2 = imageArr == null ? 0 : imageArr.length;
                    int i2 = repeatedFieldArrayLength2 + length2;
                    com.google.wireless.android.finsky.proto2api.Common.Image[] imageArr2 = new com.google.wireless.android.finsky.proto2api.Common.Image[i2];
                    if (length2 != 0) {
                        System.arraycopy(this.image, 0, imageArr2, 0, length2);
                    }
                    Parser<com.google.wireless.android.finsky.proto2api.Common.Image> parser = com.google.wireless.android.finsky.proto2api.Common.Image.parser();
                    while (length2 < i2 - 1) {
                        imageArr2[length2] = (com.google.wireless.android.finsky.proto2api.Common.Image) input.readMessageLite(parser);
                        input.readTag();
                        length2++;
                    }
                    imageArr2[length2] = (com.google.wireless.android.finsky.proto2api.Common.Image) input.readMessageLite(parser);
                    this.image = imageArr2;
                    break;
                case 90:
                    int repeatedFieldArrayLength3 = WireFormatNano.getRepeatedFieldArrayLength(input, 90);
                    DocV2[] docV2Arr = this.child;
                    int length3 = docV2Arr == null ? 0 : docV2Arr.length;
                    int i3 = repeatedFieldArrayLength3 + length3;
                    DocV2[] docV2Arr2 = new DocV2[i3];
                    if (length3 != 0) {
                        System.arraycopy(this.child, 0, docV2Arr2, 0, length3);
                    }
                    while (length3 < i3 - 1) {
                        docV2Arr2[length3] = new DocV2();
                        input.readMessage(docV2Arr2[length3]);
                        input.readTag();
                        length3++;
                    }
                    docV2Arr2[length3] = new DocV2();
                    input.readMessage(docV2Arr2[length3]);
                    this.child = docV2Arr2;
                    break;
                case 98:
                    Containers.ContainerMetadata containerMetadata = (Containers.ContainerMetadata) input.readMessageLite(Containers.ContainerMetadata.parser());
                    Containers.ContainerMetadata containerMetadata2 = this.containerMetadata;
                    if (containerMetadata2 != null) {
                        containerMetadata = containerMetadata2;
                    }
                    this.containerMetadata = containerMetadata;
                    break;
                case 106:
                    if (this.details == null) {
                        this.details = new com.google.wireless.android.finsky.dfe.proto2api.DocDetails.DocumentDetails();
                    }
                    input.readMessage(this.details);
                    break;
                case 114:
                    Rating.AggregateRating aggregateRating = (Rating.AggregateRating) input.readMessageLite(Rating.AggregateRating.parser());
                    Rating.AggregateRating aggregateRating2 = this.aggregateRating;
                    if (aggregateRating2 != null) {
                        aggregateRating = aggregateRating2;
                    }
                    this.aggregateRating = aggregateRating;
                    break;
                case 122:
                    if (this.annotations == null) {
                        this.annotations = new Annotations();
                    }
                    input.readMessage(this.annotations);
                    break;
                case 130:
                    this.detailsUrl_ = input.readString();
                    this.bitField0_ |= 16384;
                    break;
                case 138:
                    this.shareUrl_ = input.readString();
                    this.bitField0_ |= 32768;
                    break;
                case 146:
                    this.reviewsUrl_ = input.readString();
                    this.bitField0_ |= 65536;
                    break;
                case 154:
                    this.backendUrl_ = input.readString();
                    this.bitField0_ |= 524288;
                    break;
                case 168:
                    this.detailsReusable_ = input.readBool();
                    this.bitField0_ |= 1048576;
                    break;
                case 178:
                    this.subtitle_ = input.readString();
                    this.bitField0_ |= 128;
                    break;
                case 186:
                    this.translatedDescriptionHtml_ = input.readString();
                    this.bitField0_ |= 2048;
                    break;
                case 194:
                    this.serverLogsCookie_ = input.readBytes();
                    this.bitField0_ |= 2097152;
                    break;
                case 202:
                    com.google.wireless.android.finsky.dfe.proto2api.DocDetails.ProductDetails productDetails = (com.google.wireless.android.finsky.dfe.proto2api.DocDetails.ProductDetails) input.readMessageLite(com.google.wireless.android.finsky.dfe.proto2api.DocDetails.ProductDetails.parser());
                    com.google.wireless.android.finsky.dfe.proto2api.DocDetails.ProductDetails productDetails2 = this.productDetails;
                    if (productDetails2 != null) {
                        productDetails = productDetails2;
                    }
                    this.productDetails = productDetails;
                    break;
                case 208:
                    this.mature_ = input.readBool();
                    this.bitField0_ |= 4194304;
                    break;
                case 218:
                    this.promotionalDescription_ = input.readString();
                    this.bitField0_ |= 4096;
                    break;
                case 232:
                    this.availableForPreregistration_ = input.readBool();
                    this.bitField0_ |= 8388608;
                    break;
                case 242:
                    int repeatedFieldArrayLength4 = WireFormatNano.getRepeatedFieldArrayLength(input, 242);
                    ReviewTip[] reviewTipArr = this.tip;
                    int length4 = reviewTipArr == null ? 0 : reviewTipArr.length;
                    int i4 = repeatedFieldArrayLength4 + length4;
                    ReviewTip[] reviewTipArr2 = new ReviewTip[i4];
                    if (length4 != 0) {
                        System.arraycopy(this.tip, 0, reviewTipArr2, 0, length4);
                    }
                    Parser<ReviewTip> parser2 = ReviewTip.parser();
                    while (length4 < i4 - 1) {
                        reviewTipArr2[length4] = (ReviewTip) input.readMessageLite(parser2);
                        input.readTag();
                        length4++;
                    }
                    reviewTipArr2[length4] = (ReviewTip) input.readMessageLite(parser2);
                    this.tip = reviewTipArr2;
                    break;
                case 250:
                    this.snippetsUrl_ = input.readString();
                    this.bitField0_ |= 262144;
                    break;
                case 256:
                    this.forceShareability_ = input.readBool();
                    this.bitField0_ |= 16777216;
                    break;
                case 264:
                    this.useWishlistAsPrimaryAction_ = input.readBool();
                    this.bitField0_ |= 33554432;
                    break;
                case 274:
                    this.reviewQuestionsUrl_ = input.readString();
                    this.bitField0_ |= 131072;
                    break;
                case 282:
                    this.debugInfo_ = input.readString();
                    this.bitField0_ |= 67108864;
                    break;
                case 290:
                    this.autoTranslatedPromotionalDescription_ = input.readString();
                    this.bitField0_ |= FragmentTransaction.TRANSIT_EXIT_MASK;
                    break;
                case 296:
                    this.bitField0_ |= 134217728;
                    int position3 = input.getPosition();
                    try {
                        this.searchBehaviorId_ = SearchBehaviorProto.SearchBehavior.checkIdOrThrow(input.readInt32());
                        this.bitField0_ = 134217728 | this.bitField0_;
                        break;
                    } catch (IllegalArgumentException e) {
                        input.rewindToPosition(position3);
                        storeUnknownField(input, readTag);
                        break;
                    }
                case 306:
                    int repeatedFieldArrayLength5 = WireFormatNano.getRepeatedFieldArrayLength(input, 306);
                    AppStateStreamParams[] appStateStreamParamsArr = this.appStateStreamParams;
                    int length5 = appStateStreamParamsArr == null ? 0 : appStateStreamParamsArr.length;
                    int i5 = repeatedFieldArrayLength5 + length5;
                    AppStateStreamParams[] appStateStreamParamsArr2 = new AppStateStreamParams[i5];
                    if (length5 != 0) {
                        System.arraycopy(this.appStateStreamParams, 0, appStateStreamParamsArr2, 0, length5);
                    }
                    Parser<AppStateStreamParams> parser3 = AppStateStreamParams.parser();
                    while (length5 < i5 - 1) {
                        appStateStreamParamsArr2[length5] = (AppStateStreamParams) input.readMessageLite(parser3);
                        input.readTag();
                        length5++;
                    }
                    appStateStreamParamsArr2[length5] = (AppStateStreamParams) input.readMessageLite(parser3);
                    this.appStateStreamParams = appStateStreamParamsArr2;
                    break;
                case 314:
                    this.reviewSummaryUrl_ = input.readString();
                    this.bitField0_ |= 268435456;
                    break;
                case 322:
                    if (this.allReviewsLink == null) {
                        this.allReviewsLink = new Link();
                    }
                    input.readMessage(this.allReviewsLink);
                    break;
                case 330:
                    CrossSellBundles crossSellBundles = (CrossSellBundles) input.readMessageLite(CrossSellBundles.parser());
                    CrossSellBundles crossSellBundles2 = this.crossSellBundles;
                    if (crossSellBundles2 != null) {
                        crossSellBundles = crossSellBundles2;
                    }
                    this.crossSellBundles = crossSellBundles;
                    break;
                case 338:
                    PlayPassRibbon playPassRibbon = (PlayPassRibbon) input.readMessageLite(PlayPassRibbon.parser());
                    PlayPassRibbon playPassRibbon2 = this.playPassRibbon;
                    if (playPassRibbon2 != null) {
                        playPassRibbon = playPassRibbon2;
                    }
                    this.playPassRibbon = playPassRibbon;
                    break;
                case 344:
                    this.bitField0_ |= 32;
                    int position4 = input.getPosition();
                    int readInt323 = input.readInt32();
                    switch (readInt323) {
                        case 0:
                        case 1:
                        case 2:
                        case 3:
                        case 4:
                        case 5:
                        case 6:
                        case 7:
                            this.backend_ = Integer.valueOf(readInt323);
                            this.bitField0_ |= 32;
                            continue;
                        default:
                            input.rewindToPosition(position4);
                            storeUnknownField(input, readTag);
                            continue;
                    }
                case 354:
                    this.descriptionTitle_ = input.readString();
                    this.bitField0_ |= NotificationCompat.FLAG_GROUP_SUMMARY;
                    break;
                case 360:
                    this.bitField0_ |= 8;
                    int position5 = input.getPosition();
                    int readInt324 = input.readInt32();
                    switch (readInt324) {
                        case 0:
                        case 1:
                        case 2:
                        case 3:
                        case 4:
                        case 5:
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
                        case 17:
                        case 18:
                        case 19:
                        case 20:
                        case 21:
                        case 22:
                            this.itemType_ = Integer.valueOf(readInt324);
                            this.bitField0_ |= 8;
                            continue;
                        default:
                            input.rewindToPosition(position5);
                            storeUnknownField(input, readTag);
                            continue;
                    }
                case 370:
                    KidsQualityStatus kidsQualityStatus = (KidsQualityStatus) input.readMessageLite(KidsQualityStatus.parser());
                    KidsQualityStatus kidsQualityStatus2 = this.kidsQualityStatus;
                    if (kidsQualityStatus2 != null) {
                        kidsQualityStatus = kidsQualityStatus2;
                    }
                    this.kidsQualityStatus = kidsQualityStatus;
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
