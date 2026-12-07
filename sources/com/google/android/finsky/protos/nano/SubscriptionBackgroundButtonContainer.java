package com.google.android.finsky.protos.nano;

import com.google.protobuf.nano.CodedInputByteBufferNano;
import com.google.protobuf.nano.CodedOutputByteBufferNano;
import com.google.protobuf.nano.ExtendableMessageNano;
import java.io.IOException;

/* loaded from: classes.dex */
public final class SubscriptionBackgroundButtonContainer extends ExtendableMessageNano<SubscriptionBackgroundButtonContainer> {
    public com.google.android.finsky.protos.nano.SubscriptionButton button;

    public com.google.protobuf.nano.FieldArray unknownFieldData;


    public int cachedSize;





    public SubscriptionBackgroundButtonContainer() {
        clear();
    }

    public SubscriptionBackgroundButtonContainer clear() {
        this.button = null;
        this.unknownFieldData = null;
        this.cachedSize = -1;
        return this;
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (o instanceof SubscriptionBackgroundButtonContainer) {
            SubscriptionBackgroundButtonContainer subscriptionBackgroundButtonContainer = (SubscriptionBackgroundButtonContainer) o;
            SubscriptionButton subscriptionButton = this.button;
            if (subscriptionButton == null) {
                if (subscriptionBackgroundButtonContainer.button != null) {
                    return false;
                }
            } else if (!subscriptionButton.equals(subscriptionBackgroundButtonContainer.button)) {
                return false;
            }
            if (this.unknownFieldData == null || this.unknownFieldData.isEmpty()) {
                return subscriptionBackgroundButtonContainer.unknownFieldData == null || subscriptionBackgroundButtonContainer.unknownFieldData.isEmpty();
            }
            return this.unknownFieldData.equals(subscriptionBackgroundButtonContainer.unknownFieldData);
        }
        return false;
    }

    public int hashCode() {
        int hashCode = 527 + getClass().getName().hashCode();
        SubscriptionButton subscriptionButton = this.button;
        int i = 0;
        int hashCode2 = ((hashCode * 31) + (subscriptionButton == null ? 0 : subscriptionButton.hashCode())) * 31;
        if (this.unknownFieldData != null && !this.unknownFieldData.isEmpty()) {
            i = this.unknownFieldData.hashCode();
        }
        return hashCode2 + i;
    }

    @Override // com.google.protobuf.nano.ExtendableMessageNano, com.google.protobuf.nano.MessageNano
    public void writeTo(CodedOutputByteBufferNano output) throws IOException {
        SubscriptionButton subscriptionButton = this.button;
        if (subscriptionButton != null) {
            output.writeMessage(1, subscriptionButton);
        }
        super.writeTo(output);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.protobuf.nano.ExtendableMessageNano, com.google.protobuf.nano.MessageNano
    public int computeSerializedSize() {
        int computeSerializedSize = super.computeSerializedSize();
        SubscriptionButton subscriptionButton = this.button;
        if (subscriptionButton != null) {
            return computeSerializedSize + CodedOutputByteBufferNano.computeMessageSize(1, subscriptionButton);
        }
        return computeSerializedSize;
    }

    @Override // com.google.protobuf.nano.MessageNano
    public SubscriptionBackgroundButtonContainer mergeFrom(CodedInputByteBufferNano input) throws IOException {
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
                if (this.button == null) {
                    this.button = new SubscriptionButton();
                }
                input.readMessage(this.button);
            }
        }
    }
}
