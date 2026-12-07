package com.google.android.finsky.protos.nano;
import com.google.wireless.android.finsky.dfe.proto2api.SubscriptionIconText;
import com.google.wireless.android.finsky.dfe.proto2api.SubscriptionSummaryContainer;

import com.google.protobuf.CodedOutputStream;
import com.google.protobuf.nano.CodedInputByteBufferNano;
import com.google.protobuf.nano.CodedOutputByteBufferNano;
import com.google.protobuf.nano.ExtendableMessageNano;
import java.io.IOException;

/* loaded from: classes.dex */
public final class SubscriptionSummaryContainer extends ExtendableMessageNano<SubscriptionSummaryContainer> {
    public java.lang.String alertMessageHtml_;

    public com.google.android.finsky.protos.nano.SubscriptionButton button;

    public java.lang.String contentMessageHtml_;

    public com.google.android.finsky.protos.nano.SubscriptionIcon icon;

    public com.google.wireless.android.finsky.dfe.proto2api.SubscriptionIconText iconMessage;

    public com.google.android.finsky.protos.nano.Link link;

    public com.google.android.finsky.protos.nano.SubscriptionButton secondaryButton;

    public java.lang.String subtitleHtml_;

    public java.lang.String titleHtml_;

    public com.google.protobuf.nano.FieldArray unknownFieldData;

    public java.lang.String unmanageableToast_;

    public java.lang.Integer warningRenderType_;


    public int bitField0_;


    public int cachedSize;














    public SubscriptionSummaryContainer() {
        clear();
    }

    public SubscriptionSummaryContainer clear() {
        this.bitField0_ = 0;
        this.icon = null;
        this.titleHtml_ = "";
        this.subtitleHtml_ = "";
        this.contentMessageHtml_ = "";
        this.iconMessage = null;
        this.alertMessageHtml_ = "";
        this.button = null;
        this.secondaryButton = null;
        this.link = null;
        this.unmanageableToast_ = "";
        this.warningRenderType_ = SubscriptionSummaryContainer.WarningRenderType.UNKNOWN_WARNING_RENDER_TYPE == null ? null : Integer.valueOf(SubscriptionSummaryContainer.WarningRenderType.UNKNOWN_WARNING_RENDER_TYPE.getNumber());
        this.unknownFieldData = null;
        this.cachedSize = -1;
        return this;
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (o instanceof SubscriptionSummaryContainer) {
            SubscriptionSummaryContainer subscriptionSummaryContainer = (SubscriptionSummaryContainer) o;
            SubscriptionIcon subscriptionIcon = this.icon;
            if (subscriptionIcon == null) {
                if (subscriptionSummaryContainer.icon != null) {
                    return false;
                }
            } else if (!subscriptionIcon.equals(subscriptionSummaryContainer.icon)) {
                return false;
            }
            if ((this.bitField0_ & 1) == (subscriptionSummaryContainer.bitField0_ & 1) && this.titleHtml_.equals(subscriptionSummaryContainer.titleHtml_) && (this.bitField0_ & 2) == (subscriptionSummaryContainer.bitField0_ & 2) && this.subtitleHtml_.equals(subscriptionSummaryContainer.subtitleHtml_) && (this.bitField0_ & 4) == (subscriptionSummaryContainer.bitField0_ & 4) && this.contentMessageHtml_.equals(subscriptionSummaryContainer.contentMessageHtml_)) {
                SubscriptionIconText subscriptionIconText = this.iconMessage;
                if (subscriptionIconText == null) {
                    if (subscriptionSummaryContainer.iconMessage != null) {
                        return false;
                    }
                } else if (!subscriptionIconText.equals(subscriptionSummaryContainer.iconMessage)) {
                    return false;
                }
                if ((this.bitField0_ & 8) == (subscriptionSummaryContainer.bitField0_ & 8) && this.alertMessageHtml_.equals(subscriptionSummaryContainer.alertMessageHtml_)) {
                    SubscriptionButton subscriptionButton = this.button;
                    if (subscriptionButton == null) {
                        if (subscriptionSummaryContainer.button != null) {
                            return false;
                        }
                    } else if (!subscriptionButton.equals(subscriptionSummaryContainer.button)) {
                        return false;
                    }
                    SubscriptionButton subscriptionButton2 = this.secondaryButton;
                    if (subscriptionButton2 == null) {
                        if (subscriptionSummaryContainer.secondaryButton != null) {
                            return false;
                        }
                    } else if (!subscriptionButton2.equals(subscriptionSummaryContainer.secondaryButton)) {
                        return false;
                    }
                    Link link = this.link;
                    if (link == null) {
                        if (subscriptionSummaryContainer.link != null) {
                            return false;
                        }
                    } else if (!link.equals(subscriptionSummaryContainer.link)) {
                        return false;
                    }
                    if ((this.bitField0_ & 16) == (subscriptionSummaryContainer.bitField0_ & 16) && this.unmanageableToast_.equals(subscriptionSummaryContainer.unmanageableToast_) && (this.bitField0_ & 32) == (subscriptionSummaryContainer.bitField0_ & 32) && this.warningRenderType_ == subscriptionSummaryContainer.warningRenderType_) {
                        if (this.unknownFieldData == null || this.unknownFieldData.isEmpty()) {
                            return subscriptionSummaryContainer.unknownFieldData == null || subscriptionSummaryContainer.unknownFieldData.isEmpty();
                        }
                        return this.unknownFieldData.equals(subscriptionSummaryContainer.unknownFieldData);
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
        int hashCode = 527 + getClass().getName().hashCode();
        SubscriptionIcon subscriptionIcon = this.icon;
        int i = 0;
        int hashCode2 = (((((((hashCode * 31) + (subscriptionIcon == null ? 0 : subscriptionIcon.hashCode())) * 31) + this.titleHtml_.hashCode()) * 31) + this.subtitleHtml_.hashCode()) * 31) + this.contentMessageHtml_.hashCode();
        SubscriptionIconText subscriptionIconText = this.iconMessage;
        int hashCode3 = (((hashCode2 * 31) + (subscriptionIconText == null ? 0 : subscriptionIconText.hashCode())) * 31) + this.alertMessageHtml_.hashCode();
        SubscriptionButton subscriptionButton = this.button;
        int hashCode4 = (hashCode3 * 31) + (subscriptionButton == null ? 0 : subscriptionButton.hashCode());
        SubscriptionButton subscriptionButton2 = this.secondaryButton;
        int hashCode5 = (hashCode4 * 31) + (subscriptionButton2 == null ? 0 : subscriptionButton2.hashCode());
        Link link = this.link;
        int hashCode6 = (((hashCode5 * 31) + (link == null ? 0 : link.hashCode())) * 31) + this.unmanageableToast_.hashCode();
        Integer num = this.warningRenderType_;
        if (num != null) {
            hashCode6 = (hashCode6 * 31) + num.intValue();
        }
        int i2 = hashCode6 * 31;
        if (this.unknownFieldData != null && !this.unknownFieldData.isEmpty()) {
            i = this.unknownFieldData.hashCode();
        }
        return i2 + i;
    }

    @Override // com.google.protobuf.nano.ExtendableMessageNano, com.google.protobuf.nano.MessageNano
    public void writeTo(CodedOutputByteBufferNano output) throws IOException {
        Integer num;
        SubscriptionIcon subscriptionIcon = this.icon;
        if (subscriptionIcon != null) {
            output.writeMessage(1, subscriptionIcon);
        }
        if ((this.bitField0_ & 1) != 0) {
            output.writeString(2, this.titleHtml_);
        }
        if ((this.bitField0_ & 4) != 0) {
            output.writeString(3, this.contentMessageHtml_);
        }
        if ((this.bitField0_ & 8) != 0) {
            output.writeString(4, this.alertMessageHtml_);
        }
        SubscriptionButton subscriptionButton = this.button;
        if (subscriptionButton != null) {
            output.writeMessage(5, subscriptionButton);
        }
        Link link = this.link;
        if (link != null) {
            output.writeMessage(6, link);
        }
        if ((this.bitField0_ & 16) != 0) {
            output.writeString(7, this.unmanageableToast_);
        }
        SubscriptionIconText subscriptionIconText = this.iconMessage;
        if (subscriptionIconText != null) {
            output.writeMessageLite(8, subscriptionIconText);
        }
        SubscriptionButton subscriptionButton2 = this.secondaryButton;
        if (subscriptionButton2 != null) {
            output.writeMessage(9, subscriptionButton2);
        }
        if ((this.bitField0_ & 2) != 0) {
            output.writeString(10, this.subtitleHtml_);
        }
        if ((this.bitField0_ & 32) != 0 && (num = this.warningRenderType_) != null) {
            output.writeInt32(11, num.intValue());
        }
        super.writeTo(output);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.protobuf.nano.ExtendableMessageNano, com.google.protobuf.nano.MessageNano
    public int computeSerializedSize() {
        Integer num;
        int computeSerializedSize = super.computeSerializedSize();
        SubscriptionIcon subscriptionIcon = this.icon;
        if (subscriptionIcon != null) {
            computeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(1, subscriptionIcon);
        }
        if ((this.bitField0_ & 1) != 0) {
            computeSerializedSize += CodedOutputByteBufferNano.computeStringSize(2, this.titleHtml_);
        }
        if ((this.bitField0_ & 4) != 0) {
            computeSerializedSize += CodedOutputByteBufferNano.computeStringSize(3, this.contentMessageHtml_);
        }
        if ((this.bitField0_ & 8) != 0) {
            computeSerializedSize += CodedOutputByteBufferNano.computeStringSize(4, this.alertMessageHtml_);
        }
        SubscriptionButton subscriptionButton = this.button;
        if (subscriptionButton != null) {
            computeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(5, subscriptionButton);
        }
        Link link = this.link;
        if (link != null) {
            computeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(6, link);
        }
        if ((this.bitField0_ & 16) != 0) {
            computeSerializedSize += CodedOutputByteBufferNano.computeStringSize(7, this.unmanageableToast_);
        }
        SubscriptionIconText subscriptionIconText = this.iconMessage;
        if (subscriptionIconText != null) {
            computeSerializedSize += CodedOutputStream.computeMessageSize(8, subscriptionIconText);
        }
        SubscriptionButton subscriptionButton2 = this.secondaryButton;
        if (subscriptionButton2 != null) {
            computeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(9, subscriptionButton2);
        }
        if ((this.bitField0_ & 2) != 0) {
            computeSerializedSize += CodedOutputByteBufferNano.computeStringSize(10, this.subtitleHtml_);
        }
        if ((this.bitField0_ & 32) != 0 && (num = this.warningRenderType_) != null) {
            return computeSerializedSize + CodedOutputByteBufferNano.computeInt32Size(11, num.intValue());
        }
        return computeSerializedSize;
    }

    @Override // com.google.protobuf.nano.MessageNano
    public SubscriptionSummaryContainer mergeFrom(CodedInputByteBufferNano input) throws IOException {
        while (true) {
            int readTag = input.readTag();
            switch (readTag) {
                case 0:
                    return this;
                case 10:
                    if (this.icon == null) {
                        this.icon = new SubscriptionIcon();
                    }
                    input.readMessage(this.icon);
                    break;
                case 18:
                    this.titleHtml_ = input.readString();
                    this.bitField0_ |= 1;
                    break;
                case 26:
                    this.contentMessageHtml_ = input.readString();
                    this.bitField0_ |= 4;
                    break;
                case 34:
                    this.alertMessageHtml_ = input.readString();
                    this.bitField0_ |= 8;
                    break;
                case 42:
                    if (this.button == null) {
                        this.button = new SubscriptionButton();
                    }
                    input.readMessage(this.button);
                    break;
                case 50:
                    if (this.link == null) {
                        this.link = new Link();
                    }
                    input.readMessage(this.link);
                    break;
                case 58:
                    this.unmanageableToast_ = input.readString();
                    this.bitField0_ |= 16;
                    break;
                case 66:
                    SubscriptionIconText subscriptionIconText = (SubscriptionIconText) input.readMessageLite(SubscriptionIconText.parser());
                    SubscriptionIconText subscriptionIconText2 = this.iconMessage;
                    if (subscriptionIconText2 != null) {
                        subscriptionIconText = subscriptionIconText2;
                    }
                    this.iconMessage = subscriptionIconText;
                    break;
                case 74:
                    if (this.secondaryButton == null) {
                        this.secondaryButton = new SubscriptionButton();
                    }
                    input.readMessage(this.secondaryButton);
                    break;
                case 82:
                    this.subtitleHtml_ = input.readString();
                    this.bitField0_ |= 2;
                    break;
                case 88:
                    this.bitField0_ |= 32;
                    int position = input.getPosition();
                    int readInt32 = input.readInt32();
                    if (readInt32 == 0 || readInt32 == 1) {
                        this.warningRenderType_ = Integer.valueOf(readInt32);
                        this.bitField0_ |= 32;
                        break;
                    } else {
                        input.rewindToPosition(position);
                        storeUnknownField(input, readTag);
                        break;
                    }
                default:
                    if (super.storeUnknownField(input, readTag)) {
                        break;
                    } else {
                        return this;
                    }
            }
        }
    }
    public static final class WarningRenderType {
        public static final WarningRenderType UNKNOWN_WARNING_RENDER_TYPE = new WarningRenderType();
        public int getNumber() {
            return 0;
        }
    }
}
