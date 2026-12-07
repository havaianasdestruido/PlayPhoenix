package com.google.android.finsky.protos.nano;
import com.google.wireless.android.finsky.dfe.proto2api.PromotionCampaignStep;
import com.google.wireless.android.finsky.proto2api.Common;

import com.google.protobuf.CodedOutputStream;
import com.google.protobuf.nano.CodedInputByteBufferNano;
import com.google.protobuf.nano.CodedOutputByteBufferNano;
import com.google.protobuf.nano.ExtendableMessageNano;
import com.google.protobuf.nano.InternalNano;
import java.io.IOException;

/* loaded from: classes.dex */
public final class PromotionCampaignStep extends ExtendableMessageNano<PromotionCampaignStep> {
    private static volatile PromotionCampaignStep[] _emptyArray;

    public com.google.android.finsky.protos.nano.PromotionCampaignStepButton button;

    public java.lang.Integer completionStage_;

    public java.lang.String contentHtml_;

    public com.google.wireless.android.finsky.proto2api.Common.Image image;

    public java.lang.String subtitle_;

    public java.lang.String title_;

    public com.google.protobuf.nano.FieldArray unknownFieldData;


    public int bitField0_;


    public int cachedSize;










    public static PromotionCampaignStep[] emptyArray() {
        if (_emptyArray == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                if (_emptyArray == null) {
                    _emptyArray = new PromotionCampaignStep[0];
                }
            }
        }
    }

    public PromotionCampaignStep() {
        clear();
    }

    public PromotionCampaignStep clear() {
        this.bitField0_ = 0;
        this.title_ = "";
        this.subtitle_ = "";
        this.contentHtml_ = "";
        this.image = null;
        this.button = null;
        this.completionStage_ = PromotionCampaignStep.CompletionStage.UNKNOWN_COMPLETION_STAGE == null ? null : Integer.valueOf(PromotionCampaignStep.CompletionStage.UNKNOWN_COMPLETION_STAGE.getNumber());
        this.unknownFieldData = null;
        this.cachedSize = -1;
        return this;
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (o instanceof PromotionCampaignStep) {
            PromotionCampaignStep promotionCampaignStep = (PromotionCampaignStep) o;
            if ((this.bitField0_ & 1) == (promotionCampaignStep.bitField0_ & 1) && this.title_.equals(promotionCampaignStep.title_) && (this.bitField0_ & 2) == (promotionCampaignStep.bitField0_ & 2) && this.subtitle_.equals(promotionCampaignStep.subtitle_) && (this.bitField0_ & 4) == (promotionCampaignStep.bitField0_ & 4) && this.contentHtml_.equals(promotionCampaignStep.contentHtml_)) {
                Common.Image image = this.image;
                if (image == null) {
                    if (promotionCampaignStep.image != null) {
                        return false;
                    }
                } else if (!image.equals(promotionCampaignStep.image)) {
                    return false;
                }
                PromotionCampaignStepButton promotionCampaignStepButton = this.button;
                if (promotionCampaignStepButton == null) {
                    if (promotionCampaignStep.button != null) {
                        return false;
                    }
                } else if (!promotionCampaignStepButton.equals(promotionCampaignStep.button)) {
                    return false;
                }
                if ((this.bitField0_ & 8) == (promotionCampaignStep.bitField0_ & 8) && this.completionStage_ == promotionCampaignStep.completionStage_) {
                    if (this.unknownFieldData == null || this.unknownFieldData.isEmpty()) {
                        return promotionCampaignStep.unknownFieldData == null || promotionCampaignStep.unknownFieldData.isEmpty();
                    }
                    return this.unknownFieldData.equals(promotionCampaignStep.unknownFieldData);
                }
                return false;
            }
            return false;
        }
        return false;
    }

    public int hashCode() {
        int hashCode = ((((((527 + getClass().getName().hashCode()) * 31) + this.title_.hashCode()) * 31) + this.subtitle_.hashCode()) * 31) + this.contentHtml_.hashCode();
        Common.Image image = this.image;
        int i = 0;
        int hashCode2 = (hashCode * 31) + (image == null ? 0 : image.hashCode());
        PromotionCampaignStepButton promotionCampaignStepButton = this.button;
        int hashCode3 = (hashCode2 * 31) + (promotionCampaignStepButton == null ? 0 : promotionCampaignStepButton.hashCode());
        Integer num = this.completionStage_;
        if (num != null) {
            hashCode3 = (hashCode3 * 31) + num.intValue();
        }
        int i2 = hashCode3 * 31;
        if (this.unknownFieldData != null && !this.unknownFieldData.isEmpty()) {
            i = this.unknownFieldData.hashCode();
        }
        return i2 + i;
    }

    @Override // com.google.protobuf.nano.ExtendableMessageNano, com.google.protobuf.nano.MessageNano
    public void writeTo(CodedOutputByteBufferNano output) throws IOException {
        Integer num;
        if ((this.bitField0_ & 1) != 0) {
            output.writeString(1, this.title_);
        }
        if ((this.bitField0_ & 2) != 0) {
            output.writeString(2, this.subtitle_);
        }
        if ((this.bitField0_ & 4) != 0) {
            output.writeString(3, this.contentHtml_);
        }
        Common.Image image = this.image;
        if (image != null) {
            output.writeMessageLite(4, image);
        }
        PromotionCampaignStepButton promotionCampaignStepButton = this.button;
        if (promotionCampaignStepButton != null) {
            output.writeMessage(6, promotionCampaignStepButton);
        }
        if ((this.bitField0_ & 8) != 0 && (num = this.completionStage_) != null) {
            output.writeInt32(7, num.intValue());
        }
        super.writeTo(output);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.protobuf.nano.ExtendableMessageNano, com.google.protobuf.nano.MessageNano
    public int computeSerializedSize() {
        Integer num;
        int computeSerializedSize = super.computeSerializedSize();
        if ((this.bitField0_ & 1) != 0) {
            computeSerializedSize += CodedOutputByteBufferNano.computeStringSize(1, this.title_);
        }
        if ((this.bitField0_ & 2) != 0) {
            computeSerializedSize += CodedOutputByteBufferNano.computeStringSize(2, this.subtitle_);
        }
        if ((this.bitField0_ & 4) != 0) {
            computeSerializedSize += CodedOutputByteBufferNano.computeStringSize(3, this.contentHtml_);
        }
        Common.Image image = this.image;
        if (image != null) {
            computeSerializedSize += CodedOutputStream.computeMessageSize(4, image);
        }
        PromotionCampaignStepButton promotionCampaignStepButton = this.button;
        if (promotionCampaignStepButton != null) {
            computeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(6, promotionCampaignStepButton);
        }
        if ((this.bitField0_ & 8) != 0 && (num = this.completionStage_) != null) {
            return computeSerializedSize + CodedOutputByteBufferNano.computeInt32Size(7, num.intValue());
        }
        return computeSerializedSize;
    }

    @Override // com.google.protobuf.nano.MessageNano
    public PromotionCampaignStep mergeFrom(CodedInputByteBufferNano input) throws IOException {
        while (true) {
            int readTag = input.readTag();
            if (readTag == 0) {
                return this;
            }
            if (readTag == 10) {
                this.title_ = input.readString();
                this.bitField0_ |= 1;
            } else if (readTag == 18) {
                this.subtitle_ = input.readString();
                this.bitField0_ |= 2;
            } else if (readTag == 26) {
                this.contentHtml_ = input.readString();
                this.bitField0_ |= 4;
            } else if (readTag == 34) {
                Common.Image image = (Common.Image) input.readMessageLite(Common.Image.parser());
                Common.Image image2 = this.image;
                if (image2 != null) {
                    image = image2;
                }
                this.image = image;
            } else if (readTag == 50) {
                if (this.button == null) {
                    this.button = new PromotionCampaignStepButton();
                }
                input.readMessage(this.button);
            } else if (readTag != 56) {
                if (!super.storeUnknownField(input, readTag)) {
                    return this;
                }
            } else {
                this.bitField0_ |= 8;
                int position = input.getPosition();
                int readInt32 = input.readInt32();
                if (readInt32 == 0 || readInt32 == 1 || readInt32 == 2 || readInt32 == 3) {
                    this.completionStage_ = Integer.valueOf(readInt32);
                    this.bitField0_ |= 8;
                } else {
                    input.rewindToPosition(position);
                    storeUnknownField(input, readTag);
                }
            }
        }
    }
    public static final class CompletionStage {
        public static final CompletionStage UNKNOWN_COMPLETION_STAGE = new CompletionStage();
        public int getNumber() {
            return 0;
        }
    }
}
