package com.google.android.finsky.protos.nano;

import com.google.protobuf.nano.CodedInputByteBufferNano;
import com.google.protobuf.nano.CodedOutputByteBufferNano;
import com.google.protobuf.nano.ExtendableMessageNano;
import com.google.protobuf.nano.InternalNano;
import com.google.protobuf.nano.WireFormatNano;
import java.io.IOException;

/* loaded from: classes.dex */
public final class PromotionCampaignStepsContainer extends ExtendableMessageNano<PromotionCampaignStepsContainer> {
    public com.google.android.finsky.protos.nano.PromotionCampaignStep[] step;

    public com.google.protobuf.nano.FieldArray unknownFieldData;

    public int cachedSize;






    public PromotionCampaignStepsContainer() {
        clear();
    }

    public PromotionCampaignStepsContainer clear() {
        this.step = PromotionCampaignStep.emptyArray();
        this.unknownFieldData = null;
        this.cachedSize = -1;
        return this;
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (o instanceof PromotionCampaignStepsContainer) {
            PromotionCampaignStepsContainer promotionCampaignStepsContainer = (PromotionCampaignStepsContainer) o;
            if (InternalNano.equals(this.step, promotionCampaignStepsContainer.step)) {
                if (this.unknownFieldData == null || this.unknownFieldData.isEmpty()) {
                    return promotionCampaignStepsContainer.unknownFieldData == null || promotionCampaignStepsContainer.unknownFieldData.isEmpty();
                }
                return this.unknownFieldData.equals(promotionCampaignStepsContainer.unknownFieldData);
            }
            return false;
        }
        return false;
    }

    public int hashCode() {
        int i;
        int hashCode = (((527 + getClass().getName().hashCode()) * 31) + InternalNano.hashCode(this.step)) * 31;
        if (this.unknownFieldData == null || this.unknownFieldData.isEmpty()) {
            i = 0;
        } else {
            i = this.unknownFieldData.hashCode();
        }
        return hashCode + i;
    }

    @Override // com.google.protobuf.nano.ExtendableMessageNano, com.google.protobuf.nano.MessageNano
    public void writeTo(CodedOutputByteBufferNano output) throws IOException {
        PromotionCampaignStep[] promotionCampaignStepArr = this.step;
        if (promotionCampaignStepArr != null && promotionCampaignStepArr.length > 0) {
            int i = 0;
            while (true) {
                PromotionCampaignStep[] promotionCampaignStepArr2 = this.step;
                if (i >= promotionCampaignStepArr2.length) {
                    break;
                }
                PromotionCampaignStep promotionCampaignStep = promotionCampaignStepArr2[i];
                if (promotionCampaignStep != null) {
                    output.writeMessage(1, promotionCampaignStep);
                }
                i++;
            }
        }
        super.writeTo(output);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.protobuf.nano.ExtendableMessageNano, com.google.protobuf.nano.MessageNano
    public int computeSerializedSize() {
        int computeSerializedSize = super.computeSerializedSize();
        PromotionCampaignStep[] promotionCampaignStepArr = this.step;
        if (promotionCampaignStepArr != null && promotionCampaignStepArr.length > 0) {
            int i = 0;
            while (true) {
                PromotionCampaignStep[] promotionCampaignStepArr2 = this.step;
                if (i >= promotionCampaignStepArr2.length) {
                    break;
                }
                PromotionCampaignStep promotionCampaignStep = promotionCampaignStepArr2[i];
                if (promotionCampaignStep != null) {
                    computeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(1, promotionCampaignStep);
                }
                i++;
            }
        }
        return computeSerializedSize;
    }

    @Override // com.google.protobuf.nano.MessageNano
    public PromotionCampaignStepsContainer mergeFrom(CodedInputByteBufferNano input) throws IOException {
        while (true) {
            int readTag = input.readTag();
            if (readTag == 0) {
                return this;
            }
            if (readTag != 10) {
                if (!super.storeUnknownField(input, readTag)) {
                    return this;
                }
            } else {
                int repeatedFieldArrayLength = WireFormatNano.getRepeatedFieldArrayLength(input, 10);
                PromotionCampaignStep[] promotionCampaignStepArr = this.step;
                int length = promotionCampaignStepArr == null ? 0 : promotionCampaignStepArr.length;
                int i = repeatedFieldArrayLength + length;
                PromotionCampaignStep[] promotionCampaignStepArr2 = new PromotionCampaignStep[i];
                if (length != 0) {
                    System.arraycopy(this.step, 0, promotionCampaignStepArr2, 0, length);
                }
                while (length < i - 1) {
                    promotionCampaignStepArr2[length] = new PromotionCampaignStep();
                    input.readMessage(promotionCampaignStepArr2[length]);
                    input.readTag();
                    length++;
                }
                promotionCampaignStepArr2[length] = new PromotionCampaignStep();
                input.readMessage(promotionCampaignStepArr2[length]);
                this.step = promotionCampaignStepArr2;
            }
        }
    }
}
