package com.google.android.finsky.protos.nano;
import com.google.wireless.android.finsky.dfe.proto2api.PromotionCampaignButtonStyle;

import com.google.protobuf.CodedOutputStream;
import com.google.protobuf.nano.CodedInputByteBufferNano;
import com.google.protobuf.nano.CodedOutputByteBufferNano;
import com.google.protobuf.nano.ExtendableMessageNano;
import java.io.IOException;

/* loaded from: classes.dex */
public final class PromotionCampaignButton extends ExtendableMessageNano<PromotionCampaignButton> {
    public com.google.android.finsky.protos.nano.Link link;

    public com.google.wireless.android.finsky.dfe.proto2api.PromotionCampaignButtonStyle style;

    public java.lang.String text_;

    public com.google.protobuf.nano.FieldArray unknownFieldData;

    public int bitField0_;

    public int cachedSize;








    public PromotionCampaignButton() {
        clear();
    }

    public PromotionCampaignButton clear() {
        this.bitField0_ = 0;
        this.text_ = "";
        this.link = null;
        this.style = null;
        this.unknownFieldData = null;
        this.cachedSize = -1;
        return this;
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (o instanceof PromotionCampaignButton) {
            PromotionCampaignButton promotionCampaignButton = (PromotionCampaignButton) o;
            if ((this.bitField0_ & 1) == (promotionCampaignButton.bitField0_ & 1) && this.text_.equals(promotionCampaignButton.text_)) {
                Link link = this.link;
                if (link == null) {
                    if (promotionCampaignButton.link != null) {
                        return false;
                    }
                } else if (!link.equals(promotionCampaignButton.link)) {
                    return false;
                }
                PromotionCampaignButtonStyle promotionCampaignButtonStyle = this.style;
                if (promotionCampaignButtonStyle == null) {
                    if (promotionCampaignButton.style != null) {
                        return false;
                    }
                } else if (!promotionCampaignButtonStyle.equals(promotionCampaignButton.style)) {
                    return false;
                }
                if (this.unknownFieldData == null || this.unknownFieldData.isEmpty()) {
                    return promotionCampaignButton.unknownFieldData == null || promotionCampaignButton.unknownFieldData.isEmpty();
                }
                return this.unknownFieldData.equals(promotionCampaignButton.unknownFieldData);
            }
            return false;
        }
        return false;
    }

    public int hashCode() {
        int hashCode = ((527 + getClass().getName().hashCode()) * 31) + this.text_.hashCode();
        Link link = this.link;
        int i = 0;
        int hashCode2 = (hashCode * 31) + (link == null ? 0 : link.hashCode());
        PromotionCampaignButtonStyle promotionCampaignButtonStyle = this.style;
        int hashCode3 = ((hashCode2 * 31) + (promotionCampaignButtonStyle == null ? 0 : promotionCampaignButtonStyle.hashCode())) * 31;
        if (this.unknownFieldData != null && !this.unknownFieldData.isEmpty()) {
            i = this.unknownFieldData.hashCode();
        }
        return hashCode3 + i;
    }

    @Override // com.google.protobuf.nano.ExtendableMessageNano, com.google.protobuf.nano.MessageNano
    public void writeTo(CodedOutputByteBufferNano output) throws IOException {
        if ((this.bitField0_ & 1) != 0) {
            output.writeString(1, this.text_);
        }
        Link link = this.link;
        if (link != null) {
            output.writeMessage(2, link);
        }
        PromotionCampaignButtonStyle promotionCampaignButtonStyle = this.style;
        if (promotionCampaignButtonStyle != null) {
            output.writeMessageLite(3, promotionCampaignButtonStyle);
        }
        super.writeTo(output);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.protobuf.nano.ExtendableMessageNano, com.google.protobuf.nano.MessageNano
    public int computeSerializedSize() {
        int computeSerializedSize = super.computeSerializedSize();
        if ((this.bitField0_ & 1) != 0) {
            computeSerializedSize += CodedOutputByteBufferNano.computeStringSize(1, this.text_);
        }
        Link link = this.link;
        if (link != null) {
            computeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(2, link);
        }
        PromotionCampaignButtonStyle promotionCampaignButtonStyle = this.style;
        if (promotionCampaignButtonStyle != null) {
            return computeSerializedSize + CodedOutputStream.computeMessageSize(3, promotionCampaignButtonStyle);
        }
        return computeSerializedSize;
    }

    @Override // com.google.protobuf.nano.MessageNano
    public PromotionCampaignButton mergeFrom(CodedInputByteBufferNano input) throws IOException {
        while (true) {
            int readTag = input.readTag();
            if (readTag == 0) {
                return this;
            }
            if (readTag == 10) {
                this.text_ = input.readString();
                this.bitField0_ |= 1;
            } else if (readTag == 18) {
                if (this.link == null) {
                    this.link = new Link();
                }
                input.readMessage(this.link);
            } else if (readTag != 26) {
                if (!super.storeUnknownField(input, readTag)) {
                    return this;
                }
            } else {
                PromotionCampaignButtonStyle promotionCampaignButtonStyle = (PromotionCampaignButtonStyle) input.readMessageLite(PromotionCampaignButtonStyle.parser());
                PromotionCampaignButtonStyle promotionCampaignButtonStyle2 = this.style;
                if (promotionCampaignButtonStyle2 != null) {
                    promotionCampaignButtonStyle = promotionCampaignButtonStyle2;
                }
                this.style = promotionCampaignButtonStyle;
            }
        }
    }
}
