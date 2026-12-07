package com.google.android.finsky.protos.nano;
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
import java.io.IOException;

/* loaded from: classes.dex */
public abstract class Common {
    private static volatile Offer[] _emptyArray;

    /* loaded from: classes.dex */
    public static final class Offer extends ExtendableMessageNano<Offer> {

        public java.lang.String buyButtonLabel_;

        public com.google.wireless.android.finsky.proto2api.Common.Offer[] convertedPrice;

        public java.lang.String currencyCode;

        public java.lang.String formattedAmount_;

        public java.lang.String formattedDescription_;

        public java.lang.String formattedExpirationMessage_;

        public java.lang.String formattedFullAmount_;

        public java.lang.String formattedName_;

        public com.google.wireless.android.finsky.proto2api.Common.LicenseTerms licenseTerms;

        public java.lang.Integer licensedOfferType_;

        public java.lang.String offerId_;

        public com.google.wireless.android.finsky.proto2api.Common.OfferPayment[] offerPayment;

        public java.lang.Integer offerType_;

        public java.lang.String[] promotionLabel;

        public com.google.wireless.android.finsky.proto2api.Common.RentalTerms rentalTerms;

        public com.google.wireless.android.finsky.proto2api.Common.SubscriptionContentTerms subscriptionContentTerms;

        public com.google.wireless.android.finsky.proto2api.Common.SubscriptionTerms subscriptionTerms;

        public com.google.protobuf.nano.FieldArray unknownFieldData;

        public com.google.wireless.android.finsky.proto2api.Common.VoucherOfferTerms voucherTerms;


        public int bitField0_;


        public int cachedSize;

        public boolean checkoutFlowRequired_;



        public long expirationDateMsec_;






        public long fullPriceMicros_;

        public boolean giftable_;

        public long lastRecurringPriceChangeTimestampMsec_;



        public long micros;




        public int onSaleDateDisplayTimeZoneOffsetMsec_;

        public long onSaleDate_;

        public long preorderFulfillmentDisplayDate_;

        public boolean preorder_;


        public boolean readyToDeliver_;


        public boolean repeatLastPayment_;



        public boolean temporarilyFree_;






        public static Offer[] emptyArray() {
            if (_emptyArray == null) {
                synchronized (InternalNano.LAZY_INIT_LOCK) {
                    if (_emptyArray == null) {
                        _emptyArray = new Offer[0];
                    }
                }
            }
        }

        public Offer() {
            clear();
        }

        public Offer clear() {
            this.bitField0_ = 0;
            this.offerPayment = new com.google.wireless.android.finsky.proto2api.Common.OfferPayment[0];
            this.repeatLastPayment_ = false;
            this.micros = 0L;
            this.currencyCode = "";
            this.formattedAmount_ = "";
            this.formattedName_ = "";
            this.formattedDescription_ = "";
            this.buyButtonLabel_ = "";
            this.fullPriceMicros_ = 0L;
            this.formattedFullAmount_ = "";
            this.convertedPrice = emptyArray();
            this.checkoutFlowRequired_ = false;
            this.temporarilyFree_ = false;
            this.offerType_ = com.google.wireless.android.finsky.proto2api.Common.OfferType.Id.PURCHASE == null ? null : Integer.valueOf(com.google.wireless.android.finsky.proto2api.Common.OfferType.Id.PURCHASE.getNumber());
            this.licensedOfferType_ = com.google.wireless.android.finsky.proto2api.Common.OfferType.Id.PURCHASE == null ? null : Integer.valueOf(com.google.wireless.android.finsky.proto2api.Common.OfferType.Id.PURCHASE.getNumber());
            this.licenseTerms = null;
            this.rentalTerms = null;
            this.subscriptionTerms = null;
            this.subscriptionContentTerms = null;
            this.voucherTerms = null;
            this.preorder_ = false;
            this.preorderFulfillmentDisplayDate_ = 0L;
            this.onSaleDate_ = 0L;
            this.onSaleDateDisplayTimeZoneOffsetMsec_ = 0;
            this.readyToDeliver_ = true;
            this.promotionLabel = WireFormatNano.EMPTY_STRING_ARRAY;
            this.offerId_ = "";
            this.giftable_ = false;
            this.expirationDateMsec_ = 0L;
            this.formattedExpirationMessage_ = "";
            this.lastRecurringPriceChangeTimestampMsec_ = 0L;
            this.unknownFieldData = null;
            this.cachedSize = -1;
            return this;
        }

        public boolean equals(Object o) {
            if (o == this) {
                return true;
            }
            if (o instanceof Offer) {
                Offer offer = (Offer) o;
                if (InternalNano.equals(this.offerPayment, offer.offerPayment) && (this.bitField0_ & 1) == (offer.bitField0_ & 1) && this.repeatLastPayment_ == offer.repeatLastPayment_ && this.micros == offer.micros) {
                    String str = this.currencyCode;
                    if (str == null) {
                        if (offer.currencyCode != null) {
                            return false;
                        }
                    } else if (!str.equals(offer.currencyCode)) {
                        return false;
                    }
                    if ((this.bitField0_ & 2) == (offer.bitField0_ & 2) && this.formattedAmount_.equals(offer.formattedAmount_) && (this.bitField0_ & 4) == (offer.bitField0_ & 4) && this.formattedName_.equals(offer.formattedName_) && (this.bitField0_ & 8) == (offer.bitField0_ & 8) && this.formattedDescription_.equals(offer.formattedDescription_) && (this.bitField0_ & 16) == (offer.bitField0_ & 16) && this.buyButtonLabel_.equals(offer.buyButtonLabel_)) {
                        int i = this.bitField0_;
                        int i2 = i & 32;
                        int i3 = offer.bitField0_;
                        if (i2 == (i3 & 32) && this.fullPriceMicros_ == offer.fullPriceMicros_ && (i & 64) == (i3 & 64) && this.formattedFullAmount_.equals(offer.formattedFullAmount_) && InternalNano.equals(this.convertedPrice, offer.convertedPrice)) {
                            int i4 = this.bitField0_;
                            int i5 = i4 & 128;
                            int i6 = offer.bitField0_;
                            if (i5 == (i6 & 128) && this.checkoutFlowRequired_ == offer.checkoutFlowRequired_ && (i4 & 256) == (i6 & 256) && this.temporarilyFree_ == offer.temporarilyFree_ && (i4 & NotificationCompat.FLAG_GROUP_SUMMARY) == (i6 & NotificationCompat.FLAG_GROUP_SUMMARY) && this.offerType_ == offer.offerType_ && (i4 & 1024) == (i6 & 1024) && this.licensedOfferType_ == offer.licensedOfferType_) {
                                com.google.wireless.android.finsky.proto2api.Common.LicenseTerms licenseTerms = this.licenseTerms;
                                if (licenseTerms == null) {
                                    if (offer.licenseTerms != null) {
                                        return false;
                                    }
                                } else if (!licenseTerms.equals(offer.licenseTerms)) {
                                    return false;
                                }
                                com.google.wireless.android.finsky.proto2api.Common.RentalTerms rentalTerms = this.rentalTerms;
                                if (rentalTerms == null) {
                                    if (offer.rentalTerms != null) {
                                        return false;
                                    }
                                } else if (!rentalTerms.equals(offer.rentalTerms)) {
                                    return false;
                                }
                                com.google.wireless.android.finsky.proto2api.Common.SubscriptionTerms subscriptionTerms = this.subscriptionTerms;
                                if (subscriptionTerms == null) {
                                    if (offer.subscriptionTerms != null) {
                                        return false;
                                    }
                                } else if (!subscriptionTerms.equals(offer.subscriptionTerms)) {
                                    return false;
                                }
                                com.google.wireless.android.finsky.proto2api.Common.SubscriptionContentTerms subscriptionContentTerms = this.subscriptionContentTerms;
                                if (subscriptionContentTerms == null) {
                                    if (offer.subscriptionContentTerms != null) {
                                        return false;
                                    }
                                } else if (!subscriptionContentTerms.equals(offer.subscriptionContentTerms)) {
                                    return false;
                                }
                                com.google.wireless.android.finsky.proto2api.Common.VoucherOfferTerms voucherOfferTerms = this.voucherTerms;
                                if (voucherOfferTerms == null) {
                                    if (offer.voucherTerms != null) {
                                        return false;
                                    }
                                } else if (!voucherOfferTerms.equals(offer.voucherTerms)) {
                                    return false;
                                }
                                int i7 = this.bitField0_;
                                int i8 = i7 & 2048;
                                int i9 = offer.bitField0_;
                                if (i8 == (i9 & 2048) && this.preorder_ == offer.preorder_ && (i7 & 4096) == (i9 & 4096) && this.preorderFulfillmentDisplayDate_ == offer.preorderFulfillmentDisplayDate_ && (i7 & FragmentTransaction.TRANSIT_EXIT_MASK) == (i9 & FragmentTransaction.TRANSIT_EXIT_MASK) && this.onSaleDate_ == offer.onSaleDate_ && (i7 & 16384) == (i9 & 16384) && this.onSaleDateDisplayTimeZoneOffsetMsec_ == offer.onSaleDateDisplayTimeZoneOffsetMsec_ && (i7 & 32768) == (32768 & i9) && this.readyToDeliver_ == offer.readyToDeliver_ && InternalNano.equals(this.promotionLabel, offer.promotionLabel) && (this.bitField0_ & 65536) == (65536 & offer.bitField0_) && this.offerId_.equals(offer.offerId_)) {
                                    int i10 = this.bitField0_;
                                    int i11 = i10 & 131072;
                                    int i12 = offer.bitField0_;
                                    if (i11 == (131072 & i12) && this.giftable_ == offer.giftable_ && (i10 & 262144) == (262144 & i12) && this.expirationDateMsec_ == offer.expirationDateMsec_ && (i10 & 524288) == (524288 & i12) && this.formattedExpirationMessage_.equals(offer.formattedExpirationMessage_) && (this.bitField0_ & 1048576) == (1048576 & offer.bitField0_) && this.lastRecurringPriceChangeTimestampMsec_ == offer.lastRecurringPriceChangeTimestampMsec_) {
                                        if (this.unknownFieldData == null || this.unknownFieldData.isEmpty()) {
                                            return offer.unknownFieldData == null || offer.unknownFieldData.isEmpty();
                                        }
                                        return this.unknownFieldData.equals(offer.unknownFieldData);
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
            int hashCode = (((527 + getClass().getName().hashCode()) * 31) + InternalNano.hashCode(this.offerPayment)) * 31;
            int i = this.repeatLastPayment_ ? 1231 : 1237;
            long j = this.micros;
            int i2 = (((hashCode + i) * 31) + ((int) (j ^ (j >>> 32)))) * 31;
            String str = this.currencyCode;
            int i3 = 0;
            int hashCode2 = ((((((i2 + (str == null ? 0 : str.hashCode())) * 31) + this.formattedAmount_.hashCode()) * 31) + this.formattedName_.hashCode()) * 31) + this.formattedDescription_.hashCode();
            long j2 = this.fullPriceMicros_;
            int hashCode3 = (((((((((((hashCode2 * 31) + this.buyButtonLabel_.hashCode()) * 31) + ((int) (j2 ^ (j2 >>> 32)))) * 31) + this.formattedFullAmount_.hashCode()) * 31) + InternalNano.hashCode(this.convertedPrice)) * 31) + (this.checkoutFlowRequired_ ? 1231 : 1237)) * 31) + (this.temporarilyFree_ ? 1231 : 1237);
            Integer num = this.offerType_;
            if (num != null) {
                hashCode3 = (hashCode3 * 31) + num.intValue();
            }
            Integer num2 = this.licensedOfferType_;
            if (num2 != null) {
                hashCode3 = (hashCode3 * 31) + num2.intValue();
            }
            com.google.wireless.android.finsky.proto2api.Common.LicenseTerms licenseTerms = this.licenseTerms;
            int hashCode4 = (hashCode3 * 31) + (licenseTerms == null ? 0 : licenseTerms.hashCode());
            com.google.wireless.android.finsky.proto2api.Common.RentalTerms rentalTerms = this.rentalTerms;
            int hashCode5 = (hashCode4 * 31) + (rentalTerms == null ? 0 : rentalTerms.hashCode());
            com.google.wireless.android.finsky.proto2api.Common.SubscriptionTerms subscriptionTerms = this.subscriptionTerms;
            int hashCode6 = (hashCode5 * 31) + (subscriptionTerms == null ? 0 : subscriptionTerms.hashCode());
            com.google.wireless.android.finsky.proto2api.Common.SubscriptionContentTerms subscriptionContentTerms = this.subscriptionContentTerms;
            int hashCode7 = (hashCode6 * 31) + (subscriptionContentTerms == null ? 0 : subscriptionContentTerms.hashCode());
            com.google.wireless.android.finsky.proto2api.Common.VoucherOfferTerms voucherOfferTerms = this.voucherTerms;
            int hashCode8 = ((hashCode7 * 31) + (voucherOfferTerms == null ? 0 : voucherOfferTerms.hashCode())) * 31;
            int i4 = this.preorder_ ? 1231 : 1237;
            long j3 = this.preorderFulfillmentDisplayDate_;
            long j4 = this.onSaleDate_;
            int hashCode9 = ((((((((((((((hashCode8 + i4) * 31) + ((int) (j3 ^ (j3 >>> 32)))) * 31) + ((int) (j4 ^ (j4 >>> 32)))) * 31) + this.onSaleDateDisplayTimeZoneOffsetMsec_) * 31) + (this.readyToDeliver_ ? 1231 : 1237)) * 31) + InternalNano.hashCode(this.promotionLabel)) * 31) + this.offerId_.hashCode()) * 31) + (this.giftable_ ? 1231 : 1237);
            long j5 = this.expirationDateMsec_;
            int hashCode10 = (((hashCode9 * 31) + ((int) (j5 ^ (j5 >>> 32)))) * 31) + this.formattedExpirationMessage_.hashCode();
            long j6 = this.lastRecurringPriceChangeTimestampMsec_;
            int i5 = ((hashCode10 * 31) + ((int) (j6 ^ (j6 >>> 32)))) * 31;
            if (this.unknownFieldData != null && !this.unknownFieldData.isEmpty()) {
                i3 = this.unknownFieldData.hashCode();
            }
            return i5 + i3;
        }

        @Override // com.google.protobuf.nano.ExtendableMessageNano, com.google.protobuf.nano.MessageNano
        public void writeTo(CodedOutputByteBufferNano output) throws IOException {
            Integer num;
            Integer num2;
            output.writeInt64(1, this.micros);
            output.writeString(2, this.currencyCode);
            if ((this.bitField0_ & 2) != 0) {
                output.writeString(3, this.formattedAmount_);
            }
            Offer[] offerArr = this.convertedPrice;
            int i = 0;
            if (offerArr != null && offerArr.length > 0) {
                int i2 = 0;
                while (true) {
                    Offer[] offerArr2 = this.convertedPrice;
                    if (i2 >= offerArr2.length) {
                        break;
                    }
                    Offer offer = offerArr2[i2];
                    if (offer != null) {
                        output.writeMessage(4, offer);
                    }
                    i2++;
                }
            }
            if ((this.bitField0_ & 128) != 0) {
                output.writeBool(5, this.checkoutFlowRequired_);
            }
            if ((this.bitField0_ & 32) != 0) {
                output.writeInt64(6, this.fullPriceMicros_);
            }
            if ((this.bitField0_ & 64) != 0) {
                output.writeString(7, this.formattedFullAmount_);
            }
            if ((this.bitField0_ & NotificationCompat.FLAG_GROUP_SUMMARY) != 0 && (num2 = this.offerType_) != null) {
                output.writeInt32(8, num2.intValue());
            }
            com.google.wireless.android.finsky.proto2api.Common.RentalTerms rentalTerms = this.rentalTerms;
            if (rentalTerms != null) {
                output.writeMessageLite(9, rentalTerms);
            }
            if ((this.bitField0_ & FragmentTransaction.TRANSIT_EXIT_MASK) != 0) {
                output.writeInt64(10, this.onSaleDate_);
            }
            String[] strArr = this.promotionLabel;
            if (strArr != null && strArr.length > 0) {
                int i3 = 0;
                while (true) {
                    String[] strArr2 = this.promotionLabel;
                    if (i3 >= strArr2.length) {
                        break;
                    }
                    String str = strArr2[i3];
                    if (str != null) {
                        output.writeString(11, str);
                    }
                    i3++;
                }
            }
            com.google.wireless.android.finsky.proto2api.Common.SubscriptionTerms subscriptionTerms = this.subscriptionTerms;
            if (subscriptionTerms != null) {
                output.writeMessageLite(12, subscriptionTerms);
            }
            if ((this.bitField0_ & 4) != 0) {
                output.writeString(13, this.formattedName_);
            }
            if ((this.bitField0_ & 8) != 0) {
                output.writeString(14, this.formattedDescription_);
            }
            if ((this.bitField0_ & 2048) != 0) {
                output.writeBool(15, this.preorder_);
            }
            if ((this.bitField0_ & 16384) != 0) {
                output.writeInt32(16, this.onSaleDateDisplayTimeZoneOffsetMsec_);
            }
            if ((this.bitField0_ & 1024) != 0 && (num = this.licensedOfferType_) != null) {
                output.writeInt32(17, num.intValue());
            }
            com.google.wireless.android.finsky.proto2api.Common.SubscriptionContentTerms subscriptionContentTerms = this.subscriptionContentTerms;
            if (subscriptionContentTerms != null) {
                output.writeMessageLite(18, subscriptionContentTerms);
            }
            if ((this.bitField0_ & 65536) != 0) {
                output.writeString(19, this.offerId_);
            }
            if ((this.bitField0_ & 4096) != 0) {
                output.writeInt64(20, this.preorderFulfillmentDisplayDate_);
            }
            com.google.wireless.android.finsky.proto2api.Common.LicenseTerms licenseTerms = this.licenseTerms;
            if (licenseTerms != null) {
                output.writeMessageLite(21, licenseTerms);
            }
            if ((this.bitField0_ & 256) != 0) {
                output.writeBool(22, this.temporarilyFree_);
            }
            com.google.wireless.android.finsky.proto2api.Common.VoucherOfferTerms voucherOfferTerms = this.voucherTerms;
            if (voucherOfferTerms != null) {
                output.writeMessageLite(23, voucherOfferTerms);
            }
            com.google.wireless.android.finsky.proto2api.Common.OfferPayment[] offerPaymentArr = this.offerPayment;
            if (offerPaymentArr != null && offerPaymentArr.length > 0) {
                while (true) {
                    com.google.wireless.android.finsky.proto2api.Common.OfferPayment[] offerPaymentArr2 = this.offerPayment;
                    if (i >= offerPaymentArr2.length) {
                        break;
                    }
                    com.google.wireless.android.finsky.proto2api.Common.OfferPayment offerPayment = offerPaymentArr2[i];
                    if (offerPayment != null) {
                        output.writeMessageLite(24, offerPayment);
                    }
                    i++;
                }
            }
            if ((this.bitField0_ & 1) != 0) {
                output.writeBool(25, this.repeatLastPayment_);
            }
            if ((this.bitField0_ & 16) != 0) {
                output.writeString(26, this.buyButtonLabel_);
            }
            if ((this.bitField0_ & 131072) != 0) {
                output.writeBool(29, this.giftable_);
            }
            if ((this.bitField0_ & 262144) != 0) {
                output.writeInt64(30, this.expirationDateMsec_);
            }
            if ((this.bitField0_ & 524288) != 0) {
                output.writeString(31, this.formattedExpirationMessage_);
            }
            if ((this.bitField0_ & 1048576) != 0) {
                output.writeInt64(32, this.lastRecurringPriceChangeTimestampMsec_);
            }
            if ((this.bitField0_ & 32768) != 0) {
                output.writeBool(33, this.readyToDeliver_);
            }
            super.writeTo(output);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.protobuf.nano.ExtendableMessageNano, com.google.protobuf.nano.MessageNano
        public int computeSerializedSize() {
            Integer num;
            Integer num2;
            int computeSerializedSize = super.computeSerializedSize() + CodedOutputByteBufferNano.computeInt64Size(1, this.micros) + CodedOutputByteBufferNano.computeStringSize(2, this.currencyCode);
            if ((this.bitField0_ & 2) != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeStringSize(3, this.formattedAmount_);
            }
            Offer[] offerArr = this.convertedPrice;
            int i = 0;
            if (offerArr != null && offerArr.length > 0) {
                int i2 = computeSerializedSize;
                int i3 = 0;
                while (true) {
                    Offer[] offerArr2 = this.convertedPrice;
                    if (i3 >= offerArr2.length) {
                        break;
                    }
                    Offer offer = offerArr2[i3];
                    if (offer != null) {
                        i2 += CodedOutputByteBufferNano.computeMessageSize(4, offer);
                    }
                    i3++;
                }
                computeSerializedSize = i2;
            }
            if ((this.bitField0_ & 128) != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeBoolSize(5, this.checkoutFlowRequired_);
            }
            if ((this.bitField0_ & 32) != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt64Size(6, this.fullPriceMicros_);
            }
            if ((this.bitField0_ & 64) != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeStringSize(7, this.formattedFullAmount_);
            }
            if ((this.bitField0_ & NotificationCompat.FLAG_GROUP_SUMMARY) != 0 && (num2 = this.offerType_) != null) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(8, num2.intValue());
            }
            com.google.wireless.android.finsky.proto2api.Common.RentalTerms rentalTerms = this.rentalTerms;
            if (rentalTerms != null) {
                computeSerializedSize += CodedOutputStream.computeMessageSize(9, rentalTerms);
            }
            if ((this.bitField0_ & FragmentTransaction.TRANSIT_EXIT_MASK) != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt64Size(10, this.onSaleDate_);
            }
            String[] strArr = this.promotionLabel;
            if (strArr != null && strArr.length > 0) {
                int i4 = 0;
                int i5 = 0;
                int i6 = 0;
                while (true) {
                    String[] strArr2 = this.promotionLabel;
                    if (i4 >= strArr2.length) {
                        break;
                    }
                    String str = strArr2[i4];
                    if (str != null) {
                        i6++;
                        i5 += CodedOutputByteBufferNano.computeStringSizeNoTag(str);
                    }
                    i4++;
                }
                computeSerializedSize = computeSerializedSize + i5 + (i6 * 1);
            }
            com.google.wireless.android.finsky.proto2api.Common.SubscriptionTerms subscriptionTerms = this.subscriptionTerms;
            if (subscriptionTerms != null) {
                computeSerializedSize += CodedOutputStream.computeMessageSize(12, subscriptionTerms);
            }
            if ((this.bitField0_ & 4) != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeStringSize(13, this.formattedName_);
            }
            if ((this.bitField0_ & 8) != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeStringSize(14, this.formattedDescription_);
            }
            if ((this.bitField0_ & 2048) != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeBoolSize(15, this.preorder_);
            }
            if ((this.bitField0_ & 16384) != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(16, this.onSaleDateDisplayTimeZoneOffsetMsec_);
            }
            if ((this.bitField0_ & 1024) != 0 && (num = this.licensedOfferType_) != null) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt32Size(17, num.intValue());
            }
            com.google.wireless.android.finsky.proto2api.Common.SubscriptionContentTerms subscriptionContentTerms = this.subscriptionContentTerms;
            if (subscriptionContentTerms != null) {
                computeSerializedSize += CodedOutputStream.computeMessageSize(18, subscriptionContentTerms);
            }
            if ((this.bitField0_ & 65536) != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeStringSize(19, this.offerId_);
            }
            if ((this.bitField0_ & 4096) != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt64Size(20, this.preorderFulfillmentDisplayDate_);
            }
            com.google.wireless.android.finsky.proto2api.Common.LicenseTerms licenseTerms = this.licenseTerms;
            if (licenseTerms != null) {
                computeSerializedSize += CodedOutputStream.computeMessageSize(21, licenseTerms);
            }
            if ((this.bitField0_ & 256) != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeBoolSize(22, this.temporarilyFree_);
            }
            com.google.wireless.android.finsky.proto2api.Common.VoucherOfferTerms voucherOfferTerms = this.voucherTerms;
            if (voucherOfferTerms != null) {
                computeSerializedSize += CodedOutputStream.computeMessageSize(23, voucherOfferTerms);
            }
            com.google.wireless.android.finsky.proto2api.Common.OfferPayment[] offerPaymentArr = this.offerPayment;
            if (offerPaymentArr != null && offerPaymentArr.length > 0) {
                while (true) {
                    com.google.wireless.android.finsky.proto2api.Common.OfferPayment[] offerPaymentArr2 = this.offerPayment;
                    if (i >= offerPaymentArr2.length) {
                        break;
                    }
                    com.google.wireless.android.finsky.proto2api.Common.OfferPayment offerPayment = offerPaymentArr2[i];
                    if (offerPayment != null) {
                        computeSerializedSize += CodedOutputStream.computeMessageSize(24, offerPayment);
                    }
                    i++;
                }
            }
            if ((this.bitField0_ & 1) != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeBoolSize(25, this.repeatLastPayment_);
            }
            if ((this.bitField0_ & 16) != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeStringSize(26, this.buyButtonLabel_);
            }
            if ((this.bitField0_ & 131072) != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeBoolSize(29, this.giftable_);
            }
            if ((this.bitField0_ & 262144) != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt64Size(30, this.expirationDateMsec_);
            }
            if ((this.bitField0_ & 524288) != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeStringSize(31, this.formattedExpirationMessage_);
            }
            if ((this.bitField0_ & 1048576) != 0) {
                computeSerializedSize += CodedOutputByteBufferNano.computeInt64Size(32, this.lastRecurringPriceChangeTimestampMsec_);
            }
            if ((this.bitField0_ & 32768) != 0) {
                return computeSerializedSize + CodedOutputByteBufferNano.computeBoolSize(33, this.readyToDeliver_);
            }
            return computeSerializedSize;
        }

        @Override // com.google.protobuf.nano.MessageNano
        public Offer mergeFrom(CodedInputByteBufferNano input) throws IOException {
            while (true) {
                int readTag = input.readTag();
                switch (readTag) {
                    case 0:
                        return this;
                    case 8:
                        this.micros = input.readInt64();
                        break;
                    case 18:
                        this.currencyCode = input.readString();
                        break;
                    case 26:
                        this.formattedAmount_ = input.readString();
                        this.bitField0_ |= 2;
                        break;
                    case 34:
                        int repeatedFieldArrayLength = WireFormatNano.getRepeatedFieldArrayLength(input, 34);
                        Offer[] offerArr = this.convertedPrice;
                        int length = offerArr == null ? 0 : offerArr.length;
                        int i = repeatedFieldArrayLength + length;
                        Offer[] offerArr2 = new Offer[i];
                        if (length != 0) {
                            System.arraycopy(this.convertedPrice, 0, offerArr2, 0, length);
                        }
                        while (length < i - 1) {
                            offerArr2[length] = new Offer();
                            input.readMessage(offerArr2[length]);
                            input.readTag();
                            length++;
                        }
                        offerArr2[length] = new Offer();
                        input.readMessage(offerArr2[length]);
                        this.convertedPrice = offerArr2;
                        break;
                    case 40:
                        this.checkoutFlowRequired_ = input.readBool();
                        this.bitField0_ |= 128;
                        break;
                    case 48:
                        this.fullPriceMicros_ = input.readInt64();
                        this.bitField0_ |= 32;
                        break;
                    case 58:
                        this.formattedFullAmount_ = input.readString();
                        this.bitField0_ |= 64;
                        break;
                    case 64:
                        this.bitField0_ |= NotificationCompat.FLAG_GROUP_SUMMARY;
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
                                this.offerType_ = Integer.valueOf(readInt32);
                                this.bitField0_ |= NotificationCompat.FLAG_GROUP_SUMMARY;
                                continue;
                            case 5:
                            default:
                                input.rewindToPosition(position);
                                storeUnknownField(input, readTag);
                                continue;
                        }
                    case 74:
                        com.google.wireless.android.finsky.proto2api.Common.RentalTerms rentalTerms = (com.google.wireless.android.finsky.proto2api.Common.RentalTerms) input.readMessageLite(com.google.wireless.android.finsky.proto2api.Common.RentalTerms.parser());
                        com.google.wireless.android.finsky.proto2api.Common.RentalTerms rentalTerms2 = this.rentalTerms;
                        if (rentalTerms2 != null) {
                            rentalTerms = rentalTerms2;
                        }
                        this.rentalTerms = rentalTerms;
                        break;
                    case 80:
                        this.onSaleDate_ = input.readInt64();
                        this.bitField0_ |= FragmentTransaction.TRANSIT_EXIT_MASK;
                        break;
                    case 90:
                        int repeatedFieldArrayLength2 = WireFormatNano.getRepeatedFieldArrayLength(input, 90);
                        String[] strArr = this.promotionLabel;
                        int length2 = strArr == null ? 0 : strArr.length;
                        int i2 = repeatedFieldArrayLength2 + length2;
                        String[] strArr2 = new String[i2];
                        if (length2 != 0) {
                            System.arraycopy(this.promotionLabel, 0, strArr2, 0, length2);
                        }
                        while (length2 < i2 - 1) {
                            strArr2[length2] = input.readString();
                            input.readTag();
                            length2++;
                        }
                        strArr2[length2] = input.readString();
                        this.promotionLabel = strArr2;
                        break;
                    case 98:
                        com.google.wireless.android.finsky.proto2api.Common.SubscriptionTerms subscriptionTerms = (com.google.wireless.android.finsky.proto2api.Common.SubscriptionTerms) input.readMessageLite(com.google.wireless.android.finsky.proto2api.Common.SubscriptionTerms.parser());
                        com.google.wireless.android.finsky.proto2api.Common.SubscriptionTerms subscriptionTerms2 = this.subscriptionTerms;
                        if (subscriptionTerms2 != null) {
                            subscriptionTerms = (com.google.wireless.android.finsky.proto2api.Common.SubscriptionTerms) ((com.google.wireless.android.finsky.proto2api.Common.SubscriptionTerms.Builder) ((com.google.wireless.android.finsky.proto2api.Common.SubscriptionTerms.Builder) subscriptionTerms2.toBuilder()).mergeFrom((com.google.wireless.android.finsky.proto2api.Common.SubscriptionTerms.Builder) subscriptionTerms)).build();
                        }
                        this.subscriptionTerms = subscriptionTerms;
                        break;
                    case 106:
                        this.formattedName_ = input.readString();
                        this.bitField0_ |= 4;
                        break;
                    case 114:
                        this.formattedDescription_ = input.readString();
                        this.bitField0_ |= 8;
                        break;
                    case 120:
                        this.preorder_ = input.readBool();
                        this.bitField0_ |= 2048;
                        break;
                    case 128:
                        this.onSaleDateDisplayTimeZoneOffsetMsec_ = input.readInt32();
                        this.bitField0_ |= 16384;
                        break;
                    case 136:
                        this.bitField0_ |= 1024;
                        int position2 = input.getPosition();
                        int readInt322 = input.readInt32();
                        switch (readInt322) {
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
                                this.licensedOfferType_ = Integer.valueOf(readInt322);
                                this.bitField0_ |= 1024;
                                continue;
                            case 5:
                            default:
                                input.rewindToPosition(position2);
                                storeUnknownField(input, readTag);
                                continue;
                        }
                    case 146:
                        com.google.wireless.android.finsky.proto2api.Common.SubscriptionContentTerms subscriptionContentTerms = (com.google.wireless.android.finsky.proto2api.Common.SubscriptionContentTerms) input.readMessageLite(com.google.wireless.android.finsky.proto2api.Common.SubscriptionContentTerms.parser());
                        com.google.wireless.android.finsky.proto2api.Common.SubscriptionContentTerms subscriptionContentTerms2 = this.subscriptionContentTerms;
                        if (subscriptionContentTerms2 != null) {
                            subscriptionContentTerms = subscriptionContentTerms2;
                        }
                        this.subscriptionContentTerms = subscriptionContentTerms;
                        break;
                    case 154:
                        this.offerId_ = input.readString();
                        this.bitField0_ |= 65536;
                        break;
                    case 160:
                        this.preorderFulfillmentDisplayDate_ = input.readInt64();
                        this.bitField0_ |= 4096;
                        break;
                    case 170:
                        com.google.wireless.android.finsky.proto2api.Common.LicenseTerms licenseTerms = (com.google.wireless.android.finsky.proto2api.Common.LicenseTerms) input.readMessageLite(com.google.wireless.android.finsky.proto2api.Common.LicenseTerms.parser());
                        com.google.wireless.android.finsky.proto2api.Common.LicenseTerms licenseTerms2 = this.licenseTerms;
                        if (licenseTerms2 != null) {
                            licenseTerms = licenseTerms2;
                        }
                        this.licenseTerms = licenseTerms;
                        break;
                    case 176:
                        this.temporarilyFree_ = input.readBool();
                        this.bitField0_ |= 256;
                        break;
                    case 186:
                        com.google.wireless.android.finsky.proto2api.Common.VoucherOfferTerms voucherOfferTerms = (com.google.wireless.android.finsky.proto2api.Common.VoucherOfferTerms) input.readMessageLite(com.google.wireless.android.finsky.proto2api.Common.VoucherOfferTerms.parser());
                        com.google.wireless.android.finsky.proto2api.Common.VoucherOfferTerms voucherOfferTerms2 = this.voucherTerms;
                        if (voucherOfferTerms2 != null) {
                            voucherOfferTerms = voucherOfferTerms2;
                        }
                        this.voucherTerms = voucherOfferTerms;
                        break;
                    case 194:
                        int repeatedFieldArrayLength3 = WireFormatNano.getRepeatedFieldArrayLength(input, 194);
                        com.google.wireless.android.finsky.proto2api.Common.OfferPayment[] offerPaymentArr = this.offerPayment;
                        int length3 = offerPaymentArr == null ? 0 : offerPaymentArr.length;
                        int i3 = repeatedFieldArrayLength3 + length3;
                        com.google.wireless.android.finsky.proto2api.Common.OfferPayment[] offerPaymentArr2 = new com.google.wireless.android.finsky.proto2api.Common.OfferPayment[i3];
                        if (length3 != 0) {
                            System.arraycopy(this.offerPayment, 0, offerPaymentArr2, 0, length3);
                        }
                        Parser<com.google.wireless.android.finsky.proto2api.Common.OfferPayment> parser = com.google.wireless.android.finsky.proto2api.Common.OfferPayment.parser();
                        while (length3 < i3 - 1) {
                            offerPaymentArr2[length3] = (com.google.wireless.android.finsky.proto2api.Common.OfferPayment) input.readMessageLite(parser);
                            input.readTag();
                            length3++;
                        }
                        offerPaymentArr2[length3] = (com.google.wireless.android.finsky.proto2api.Common.OfferPayment) input.readMessageLite(parser);
                        this.offerPayment = offerPaymentArr2;
                        break;
                    case 200:
                        this.repeatLastPayment_ = input.readBool();
                        this.bitField0_ |= 1;
                        break;
                    case 210:
                        this.buyButtonLabel_ = input.readString();
                        this.bitField0_ |= 16;
                        break;
                    case 232:
                        this.giftable_ = input.readBool();
                        this.bitField0_ |= 131072;
                        break;
                    case 240:
                        this.expirationDateMsec_ = input.readInt64();
                        this.bitField0_ |= 262144;
                        break;
                    case 250:
                        this.formattedExpirationMessage_ = input.readString();
                        this.bitField0_ |= 524288;
                        break;
                    case 256:
                        this.lastRecurringPriceChangeTimestampMsec_ = input.readInt64();
                        this.bitField0_ |= 1048576;
                        break;
                    case 264:
                        this.readyToDeliver_ = input.readBool();
                        this.bitField0_ |= 32768;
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
    /* Phase01: decompiler dropped this nested proto message; structural stub */
    public static final class SubscriptionTerms extends ExtendableMessageNano<SubscriptionTerms> {
        public SubscriptionTerms clear() {
            return this;
        }

        @Override
        public SubscriptionTerms mergeFrom(CodedInputByteBufferNano input) throws IOException {
            return this;
        }
        /* Phase01: decompiler dropped this nested proto message; structural stub */
        public static final class Builder extends ExtendableMessageNano<Builder> {
            public Builder clear() {
                return this;
            }

            @Override
            public Builder mergeFrom(CodedInputByteBufferNano input) throws IOException {
                return this;
            }
            }
        }
    /* Phase01: decompiler dropped this nested proto message; structural stub */
    public static final class RentalTerms extends ExtendableMessageNano<RentalTerms> {
        public RentalTerms clear() {
            return this;
        }

        @Override
        public RentalTerms mergeFrom(CodedInputByteBufferNano input) throws IOException {
            return this;
        }
        }
    /* Phase01: decompiler dropped this nested proto message; structural stub */
    public static final class Image extends ExtendableMessageNano<Image> {
        public Image clear() {
            return this;
        }

        @Override
        public Image mergeFrom(CodedInputByteBufferNano input) throws IOException {
            return this;
        }
        }
    /* Phase01: decompiler dropped this nested proto message; structural stub */
    public static final class SubscriptionContentTerms extends ExtendableMessageNano<SubscriptionContentTerms> {
        public SubscriptionContentTerms clear() {
            return this;
        }

        @Override
        public SubscriptionContentTerms mergeFrom(CodedInputByteBufferNano input) throws IOException {
            return this;
        }
        }
    /* Phase01: decompiler dropped this nested proto message; structural stub */
    public static final class VoucherOfferTerms extends ExtendableMessageNano<VoucherOfferTerms> {
        public VoucherOfferTerms clear() {
            return this;
        }

        @Override
        public VoucherOfferTerms mergeFrom(CodedInputByteBufferNano input) throws IOException {
            return this;
        }
        }
    /* Phase01: decompiler dropped this nested proto message; structural stub */
    public static final class OfferPayment extends ExtendableMessageNano<OfferPayment> {
        public OfferPayment clear() {
            return this;
        }

        @Override
        public OfferPayment mergeFrom(CodedInputByteBufferNano input) throws IOException {
            return this;
        }
        }
    /* Phase01: decompiler dropped this nested proto message; structural stub */
    public static final class LicenseTerms extends ExtendableMessageNano<LicenseTerms> {
        public LicenseTerms clear() {
            return this;
        }

        @Override
        public LicenseTerms mergeFrom(CodedInputByteBufferNano input) throws IOException {
            return this;
        }
        }
}
