package com.google.android.finsky.protos.nano;

import com.google.protobuf.nano.CodedInputByteBufferNano;
import com.google.protobuf.nano.CodedOutputByteBufferNano;
import com.google.protobuf.nano.ExtendableMessageNano;
import com.google.protobuf.nano.InternalNano;
import com.google.protobuf.nano.WireFormatNano;
import java.io.IOException;

/* loaded from: classes.dex */
public final class SubscriptionDetailsContainer extends ExtendableMessageNano<SubscriptionDetailsContainer> {
    public com.google.android.finsky.protos.nano.SubscriptionDetail[] details;

    public com.google.protobuf.nano.FieldArray unknownFieldData;

    public int cachedSize;






    public SubscriptionDetailsContainer() {
        clear();
    }

    public SubscriptionDetailsContainer clear() {
        this.details = SubscriptionDetail.emptyArray();
        this.unknownFieldData = null;
        this.cachedSize = -1;
        return this;
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (o instanceof SubscriptionDetailsContainer) {
            SubscriptionDetailsContainer subscriptionDetailsContainer = (SubscriptionDetailsContainer) o;
            if (InternalNano.equals(this.details, subscriptionDetailsContainer.details)) {
                if (this.unknownFieldData == null || this.unknownFieldData.isEmpty()) {
                    return subscriptionDetailsContainer.unknownFieldData == null || subscriptionDetailsContainer.unknownFieldData.isEmpty();
                }
                return this.unknownFieldData.equals(subscriptionDetailsContainer.unknownFieldData);
            }
            return false;
        }
        return false;
    }

    public int hashCode() {
        int i;
        int hashCode = (((527 + getClass().getName().hashCode()) * 31) + InternalNano.hashCode(this.details)) * 31;
        if (this.unknownFieldData == null || this.unknownFieldData.isEmpty()) {
            i = 0;
        } else {
            i = this.unknownFieldData.hashCode();
        }
        return hashCode + i;
    }

    @Override // com.google.protobuf.nano.ExtendableMessageNano, com.google.protobuf.nano.MessageNano
    public void writeTo(CodedOutputByteBufferNano output) throws IOException {
        SubscriptionDetail[] subscriptionDetailArr = this.details;
        if (subscriptionDetailArr != null && subscriptionDetailArr.length > 0) {
            int i = 0;
            while (true) {
                SubscriptionDetail[] subscriptionDetailArr2 = this.details;
                if (i >= subscriptionDetailArr2.length) {
                    break;
                }
                SubscriptionDetail subscriptionDetail = subscriptionDetailArr2[i];
                if (subscriptionDetail != null) {
                    output.writeMessage(1, subscriptionDetail);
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
        SubscriptionDetail[] subscriptionDetailArr = this.details;
        if (subscriptionDetailArr != null && subscriptionDetailArr.length > 0) {
            int i = 0;
            while (true) {
                SubscriptionDetail[] subscriptionDetailArr2 = this.details;
                if (i >= subscriptionDetailArr2.length) {
                    break;
                }
                SubscriptionDetail subscriptionDetail = subscriptionDetailArr2[i];
                if (subscriptionDetail != null) {
                    computeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(1, subscriptionDetail);
                }
                i++;
            }
        }
        return computeSerializedSize;
    }

    @Override // com.google.protobuf.nano.MessageNano
    public SubscriptionDetailsContainer mergeFrom(CodedInputByteBufferNano input) throws IOException {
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
                SubscriptionDetail[] subscriptionDetailArr = this.details;
                int length = subscriptionDetailArr == null ? 0 : subscriptionDetailArr.length;
                int i = repeatedFieldArrayLength + length;
                SubscriptionDetail[] subscriptionDetailArr2 = new SubscriptionDetail[i];
                if (length != 0) {
                    System.arraycopy(this.details, 0, subscriptionDetailArr2, 0, length);
                }
                while (length < i - 1) {
                    subscriptionDetailArr2[length] = new SubscriptionDetail();
                    input.readMessage(subscriptionDetailArr2[length]);
                    input.readTag();
                    length++;
                }
                subscriptionDetailArr2[length] = new SubscriptionDetail();
                input.readMessage(subscriptionDetailArr2[length]);
                this.details = subscriptionDetailArr2;
            }
        }
    }
}
