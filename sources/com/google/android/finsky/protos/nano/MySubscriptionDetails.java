package com.google.android.finsky.protos.nano;
import com.google.wireless.android.finsky.proto2api.Common;

import com.google.protobuf.CodedOutputStream;
import com.google.protobuf.nano.CodedInputByteBufferNano;
import com.google.protobuf.nano.CodedOutputByteBufferNano;
import com.google.protobuf.nano.ExtendableMessageNano;
import com.google.protobuf.nano.InternalNano;
import com.google.protobuf.nano.WireFormatNano;
import java.io.IOException;

/* loaded from: classes.dex */
public final class MySubscriptionDetails extends ExtendableMessageNano<MySubscriptionDetails> {
    public java.lang.String formattedPrice_;

    public com.google.android.finsky.protos.nano.Link paymentDeclinedLearnMoreLink;

    public java.lang.String priceBylineHtml_;

    public com.google.android.finsky.protos.nano.SubscriptionAction[] subscriptionAction;

    public java.lang.String subscriptionStatusErrorHtml_;

    public java.lang.String subscriptionStatusHtml_;

    public java.lang.String titleBylineHtml_;

    public com.google.wireless.android.finsky.proto2api.Common.Image titleBylineIcon;

    public java.lang.String title_;

    public com.google.protobuf.nano.FieldArray unknownFieldData;

    public int bitField0_;

    public int cachedSize;

    public boolean cancelSubscription_;


    public boolean inTrialPeriod_;













    public MySubscriptionDetails() {
        clear();
    }

    public MySubscriptionDetails clear() {
        this.bitField0_ = 0;
        this.subscriptionStatusHtml_ = "";
        this.subscriptionStatusErrorHtml_ = "";
        this.title_ = "";
        this.titleBylineHtml_ = "";
        this.formattedPrice_ = "";
        this.priceBylineHtml_ = "";
        this.titleBylineIcon = null;
        this.cancelSubscription_ = false;
        this.paymentDeclinedLearnMoreLink = null;
        this.inTrialPeriod_ = false;
        this.subscriptionAction = SubscriptionAction.emptyArray();
        this.unknownFieldData = null;
        this.cachedSize = -1;
        return this;
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (o instanceof MySubscriptionDetails) {
            MySubscriptionDetails mySubscriptionDetails = (MySubscriptionDetails) o;
            if ((this.bitField0_ & 1) == (mySubscriptionDetails.bitField0_ & 1) && this.subscriptionStatusHtml_.equals(mySubscriptionDetails.subscriptionStatusHtml_) && (this.bitField0_ & 2) == (mySubscriptionDetails.bitField0_ & 2) && this.subscriptionStatusErrorHtml_.equals(mySubscriptionDetails.subscriptionStatusErrorHtml_) && (this.bitField0_ & 4) == (mySubscriptionDetails.bitField0_ & 4) && this.title_.equals(mySubscriptionDetails.title_) && (this.bitField0_ & 8) == (mySubscriptionDetails.bitField0_ & 8) && this.titleBylineHtml_.equals(mySubscriptionDetails.titleBylineHtml_) && (this.bitField0_ & 16) == (mySubscriptionDetails.bitField0_ & 16) && this.formattedPrice_.equals(mySubscriptionDetails.formattedPrice_) && (this.bitField0_ & 32) == (mySubscriptionDetails.bitField0_ & 32) && this.priceBylineHtml_.equals(mySubscriptionDetails.priceBylineHtml_)) {
                Common.Image image = this.titleBylineIcon;
                if (image == null) {
                    if (mySubscriptionDetails.titleBylineIcon != null) {
                        return false;
                    }
                } else if (!image.equals(mySubscriptionDetails.titleBylineIcon)) {
                    return false;
                }
                if ((this.bitField0_ & 64) == (mySubscriptionDetails.bitField0_ & 64) && this.cancelSubscription_ == mySubscriptionDetails.cancelSubscription_) {
                    Link link = this.paymentDeclinedLearnMoreLink;
                    if (link == null) {
                        if (mySubscriptionDetails.paymentDeclinedLearnMoreLink != null) {
                            return false;
                        }
                    } else if (!link.equals(mySubscriptionDetails.paymentDeclinedLearnMoreLink)) {
                        return false;
                    }
                    if ((this.bitField0_ & 128) == (mySubscriptionDetails.bitField0_ & 128) && this.inTrialPeriod_ == mySubscriptionDetails.inTrialPeriod_ && InternalNano.equals(this.subscriptionAction, mySubscriptionDetails.subscriptionAction)) {
                        if (this.unknownFieldData == null || this.unknownFieldData.isEmpty()) {
                            return mySubscriptionDetails.unknownFieldData == null || mySubscriptionDetails.unknownFieldData.isEmpty();
                        }
                        return this.unknownFieldData.equals(mySubscriptionDetails.unknownFieldData);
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
        int hashCode = ((((((((((((527 + getClass().getName().hashCode()) * 31) + this.subscriptionStatusHtml_.hashCode()) * 31) + this.subscriptionStatusErrorHtml_.hashCode()) * 31) + this.title_.hashCode()) * 31) + this.titleBylineHtml_.hashCode()) * 31) + this.formattedPrice_.hashCode()) * 31) + this.priceBylineHtml_.hashCode();
        Common.Image image = this.titleBylineIcon;
        int i = 0;
        int hashCode2 = (((hashCode * 31) + (image == null ? 0 : image.hashCode())) * 31) + (this.cancelSubscription_ ? 1231 : 1237);
        Link link = this.paymentDeclinedLearnMoreLink;
        int hashCode3 = ((((((hashCode2 * 31) + (link == null ? 0 : link.hashCode())) * 31) + (this.inTrialPeriod_ ? 1231 : 1237)) * 31) + InternalNano.hashCode(this.subscriptionAction)) * 31;
        if (this.unknownFieldData != null && !this.unknownFieldData.isEmpty()) {
            i = this.unknownFieldData.hashCode();
        }
        return hashCode3 + i;
    }

    @Override // com.google.protobuf.nano.ExtendableMessageNano, com.google.protobuf.nano.MessageNano
    public void writeTo(CodedOutputByteBufferNano output) throws IOException {
        if ((this.bitField0_ & 1) != 0) {
            output.writeString(1, this.subscriptionStatusHtml_);
        }
        if ((this.bitField0_ & 4) != 0) {
            output.writeString(2, this.title_);
        }
        if ((this.bitField0_ & 8) != 0) {
            output.writeString(3, this.titleBylineHtml_);
        }
        if ((this.bitField0_ & 16) != 0) {
            output.writeString(4, this.formattedPrice_);
        }
        if ((this.bitField0_ & 32) != 0) {
            output.writeString(5, this.priceBylineHtml_);
        }
        if ((this.bitField0_ & 64) != 0) {
            output.writeBool(6, this.cancelSubscription_);
        }
        Link link = this.paymentDeclinedLearnMoreLink;
        if (link != null) {
            output.writeMessage(7, link);
        }
        if ((this.bitField0_ & 128) != 0) {
            output.writeBool(8, this.inTrialPeriod_);
        }
        Common.Image image = this.titleBylineIcon;
        if (image != null) {
            output.writeMessageLite(9, image);
        }
        SubscriptionAction[] subscriptionActionArr = this.subscriptionAction;
        if (subscriptionActionArr != null && subscriptionActionArr.length > 0) {
            int i = 0;
            while (true) {
                SubscriptionAction[] subscriptionActionArr2 = this.subscriptionAction;
                if (i >= subscriptionActionArr2.length) {
                    break;
                }
                SubscriptionAction subscriptionAction = subscriptionActionArr2[i];
                if (subscriptionAction != null) {
                    output.writeMessage(10, subscriptionAction);
                }
                i++;
            }
        }
        if ((this.bitField0_ & 2) != 0) {
            output.writeString(11, this.subscriptionStatusErrorHtml_);
        }
        super.writeTo(output);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.protobuf.nano.ExtendableMessageNano, com.google.protobuf.nano.MessageNano
    public int computeSerializedSize() {
        int computeSerializedSize = super.computeSerializedSize();
        if ((this.bitField0_ & 1) != 0) {
            computeSerializedSize += CodedOutputByteBufferNano.computeStringSize(1, this.subscriptionStatusHtml_);
        }
        if ((this.bitField0_ & 4) != 0) {
            computeSerializedSize += CodedOutputByteBufferNano.computeStringSize(2, this.title_);
        }
        if ((this.bitField0_ & 8) != 0) {
            computeSerializedSize += CodedOutputByteBufferNano.computeStringSize(3, this.titleBylineHtml_);
        }
        if ((this.bitField0_ & 16) != 0) {
            computeSerializedSize += CodedOutputByteBufferNano.computeStringSize(4, this.formattedPrice_);
        }
        if ((this.bitField0_ & 32) != 0) {
            computeSerializedSize += CodedOutputByteBufferNano.computeStringSize(5, this.priceBylineHtml_);
        }
        if ((this.bitField0_ & 64) != 0) {
            computeSerializedSize += CodedOutputByteBufferNano.computeBoolSize(6, this.cancelSubscription_);
        }
        Link link = this.paymentDeclinedLearnMoreLink;
        if (link != null) {
            computeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(7, link);
        }
        if ((this.bitField0_ & 128) != 0) {
            computeSerializedSize += CodedOutputByteBufferNano.computeBoolSize(8, this.inTrialPeriod_);
        }
        Common.Image image = this.titleBylineIcon;
        if (image != null) {
            computeSerializedSize += CodedOutputStream.computeMessageSize(9, image);
        }
        SubscriptionAction[] subscriptionActionArr = this.subscriptionAction;
        if (subscriptionActionArr != null && subscriptionActionArr.length > 0) {
            int i = 0;
            while (true) {
                SubscriptionAction[] subscriptionActionArr2 = this.subscriptionAction;
                if (i >= subscriptionActionArr2.length) {
                    break;
                }
                SubscriptionAction subscriptionAction = subscriptionActionArr2[i];
                if (subscriptionAction != null) {
                    computeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(10, subscriptionAction);
                }
                i++;
            }
        }
        if ((this.bitField0_ & 2) != 0) {
            return computeSerializedSize + CodedOutputByteBufferNano.computeStringSize(11, this.subscriptionStatusErrorHtml_);
        }
        return computeSerializedSize;
    }

    @Override // com.google.protobuf.nano.MessageNano
    public MySubscriptionDetails mergeFrom(CodedInputByteBufferNano input) throws IOException {
        while (true) {
            int readTag = input.readTag();
            switch (readTag) {
                case 0:
                    return this;
                case 10:
                    this.subscriptionStatusHtml_ = input.readString();
                    this.bitField0_ |= 1;
                    break;
                case 18:
                    this.title_ = input.readString();
                    this.bitField0_ |= 4;
                    break;
                case 26:
                    this.titleBylineHtml_ = input.readString();
                    this.bitField0_ |= 8;
                    break;
                case 34:
                    this.formattedPrice_ = input.readString();
                    this.bitField0_ |= 16;
                    break;
                case 42:
                    this.priceBylineHtml_ = input.readString();
                    this.bitField0_ |= 32;
                    break;
                case 48:
                    this.cancelSubscription_ = input.readBool();
                    this.bitField0_ |= 64;
                    break;
                case 58:
                    if (this.paymentDeclinedLearnMoreLink == null) {
                        this.paymentDeclinedLearnMoreLink = new Link();
                    }
                    input.readMessage(this.paymentDeclinedLearnMoreLink);
                    break;
                case 64:
                    this.inTrialPeriod_ = input.readBool();
                    this.bitField0_ |= 128;
                    break;
                case 74:
                    Common.Image image = (Common.Image) input.readMessageLite(Common.Image.parser());
                    Common.Image image2 = this.titleBylineIcon;
                    if (image2 != null) {
                        image = image2;
                    }
                    this.titleBylineIcon = image;
                    break;
                case 82:
                    int repeatedFieldArrayLength = WireFormatNano.getRepeatedFieldArrayLength(input, 82);
                    SubscriptionAction[] subscriptionActionArr = this.subscriptionAction;
                    int length = subscriptionActionArr == null ? 0 : subscriptionActionArr.length;
                    int i = repeatedFieldArrayLength + length;
                    SubscriptionAction[] subscriptionActionArr2 = new SubscriptionAction[i];
                    if (length != 0) {
                        System.arraycopy(this.subscriptionAction, 0, subscriptionActionArr2, 0, length);
                    }
                    while (length < i - 1) {
                        subscriptionActionArr2[length] = new SubscriptionAction();
                        input.readMessage(subscriptionActionArr2[length]);
                        input.readTag();
                        length++;
                    }
                    subscriptionActionArr2[length] = new SubscriptionAction();
                    input.readMessage(subscriptionActionArr2[length]);
                    this.subscriptionAction = subscriptionActionArr2;
                    break;
                case 90:
                    this.subscriptionStatusErrorHtml_ = input.readString();
                    this.bitField0_ |= 2;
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
