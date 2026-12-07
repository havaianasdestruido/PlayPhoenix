package com.google.android.finsky.protos.nano;

import com.google.protobuf.nano.CodedInputByteBufferNano;
import com.google.protobuf.nano.CodedOutputByteBufferNano;
import com.google.protobuf.nano.ExtendableMessageNano;
import com.google.protobuf.nano.InternalNano;
import com.google.protobuf.nano.WireFormatNano;
import java.io.IOException;

/* loaded from: classes.dex */
public final class SubscriptionButtonsContainer extends ExtendableMessageNano<SubscriptionButtonsContainer> {
    public com.google.android.finsky.protos.nano.SubscriptionButton[] button;

    public com.google.protobuf.nano.FieldArray unknownFieldData;


    public int cachedSize;





    public SubscriptionButtonsContainer() {
        clear();
    }

    public SubscriptionButtonsContainer clear() {
        this.button = SubscriptionButton.emptyArray();
        this.unknownFieldData = null;
        this.cachedSize = -1;
        return this;
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (o instanceof SubscriptionButtonsContainer) {
            SubscriptionButtonsContainer subscriptionButtonsContainer = (SubscriptionButtonsContainer) o;
            if (InternalNano.equals(this.button, subscriptionButtonsContainer.button)) {
                if (this.unknownFieldData == null || this.unknownFieldData.isEmpty()) {
                    return subscriptionButtonsContainer.unknownFieldData == null || subscriptionButtonsContainer.unknownFieldData.isEmpty();
                }
                return this.unknownFieldData.equals(subscriptionButtonsContainer.unknownFieldData);
            }
            return false;
        }
        return false;
    }

    public int hashCode() {
        int i;
        int hashCode = (((527 + getClass().getName().hashCode()) * 31) + InternalNano.hashCode(this.button)) * 31;
        if (this.unknownFieldData == null || this.unknownFieldData.isEmpty()) {
            i = 0;
        } else {
            i = this.unknownFieldData.hashCode();
        }
        return hashCode + i;
    }

    @Override // com.google.protobuf.nano.ExtendableMessageNano, com.google.protobuf.nano.MessageNano
    public void writeTo(CodedOutputByteBufferNano output) throws IOException {
        SubscriptionButton[] subscriptionButtonArr = this.button;
        if (subscriptionButtonArr != null && subscriptionButtonArr.length > 0) {
            int i = 0;
            while (true) {
                SubscriptionButton[] subscriptionButtonArr2 = this.button;
                if (i >= subscriptionButtonArr2.length) {
                    break;
                }
                SubscriptionButton subscriptionButton = subscriptionButtonArr2[i];
                if (subscriptionButton != null) {
                    output.writeMessage(1, subscriptionButton);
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
        SubscriptionButton[] subscriptionButtonArr = this.button;
        if (subscriptionButtonArr != null && subscriptionButtonArr.length > 0) {
            int i = 0;
            while (true) {
                SubscriptionButton[] subscriptionButtonArr2 = this.button;
                if (i >= subscriptionButtonArr2.length) {
                    break;
                }
                SubscriptionButton subscriptionButton = subscriptionButtonArr2[i];
                if (subscriptionButton != null) {
                    computeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(1, subscriptionButton);
                }
                i++;
            }
        }
        return computeSerializedSize;
    }

    @Override // com.google.protobuf.nano.MessageNano
    public SubscriptionButtonsContainer mergeFrom(CodedInputByteBufferNano input) throws IOException {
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
                SubscriptionButton[] subscriptionButtonArr = this.button;
                int length = subscriptionButtonArr == null ? 0 : subscriptionButtonArr.length;
                int i = repeatedFieldArrayLength + length;
                SubscriptionButton[] subscriptionButtonArr2 = new SubscriptionButton[i];
                if (length != 0) {
                    System.arraycopy(this.button, 0, subscriptionButtonArr2, 0, length);
                }
                while (length < i - 1) {
                    subscriptionButtonArr2[length] = new SubscriptionButton();
                    input.readMessage(subscriptionButtonArr2[length]);
                    input.readTag();
                    length++;
                }
                subscriptionButtonArr2[length] = new SubscriptionButton();
                input.readMessage(subscriptionButtonArr2[length]);
                this.button = subscriptionButtonArr2;
            }
        }
    }
}
