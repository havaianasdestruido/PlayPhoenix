package com.google.android.finsky.protos.nano;

import com.google.protobuf.nano.CodedInputByteBufferNano;
import com.google.protobuf.nano.CodedOutputByteBufferNano;
import com.google.protobuf.nano.ExtendableMessageNano;
import java.io.IOException;

/* loaded from: classes.dex */
public final class SubscriptionAlertContainer extends ExtendableMessageNano<SubscriptionAlertContainer> {
    public com.google.android.finsky.protos.nano.SubscriptionButton button;

    public java.lang.String contentMessageHtml_;

    public com.google.android.finsky.protos.nano.SubscriptionIcon icon;

    public java.lang.String titleHtml_;

    public com.google.protobuf.nano.FieldArray unknownFieldData;

    public int bitField0_;


    public int cachedSize;








    public SubscriptionAlertContainer() {
        clear();
    }

    public SubscriptionAlertContainer clear() {
        this.bitField0_ = 0;
        this.icon = null;
        this.titleHtml_ = "";
        this.contentMessageHtml_ = "";
        this.button = null;
        this.unknownFieldData = null;
        this.cachedSize = -1;
        return this;
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (o instanceof SubscriptionAlertContainer) {
            SubscriptionAlertContainer subscriptionAlertContainer = (SubscriptionAlertContainer) o;
            SubscriptionIcon subscriptionIcon = this.icon;
            if (subscriptionIcon == null) {
                if (subscriptionAlertContainer.icon != null) {
                    return false;
                }
            } else if (!subscriptionIcon.equals(subscriptionAlertContainer.icon)) {
                return false;
            }
            if ((this.bitField0_ & 1) == (subscriptionAlertContainer.bitField0_ & 1) && this.titleHtml_.equals(subscriptionAlertContainer.titleHtml_) && (this.bitField0_ & 2) == (subscriptionAlertContainer.bitField0_ & 2) && this.contentMessageHtml_.equals(subscriptionAlertContainer.contentMessageHtml_)) {
                SubscriptionButton subscriptionButton = this.button;
                if (subscriptionButton == null) {
                    if (subscriptionAlertContainer.button != null) {
                        return false;
                    }
                } else if (!subscriptionButton.equals(subscriptionAlertContainer.button)) {
                    return false;
                }
                if (this.unknownFieldData == null || this.unknownFieldData.isEmpty()) {
                    return subscriptionAlertContainer.unknownFieldData == null || subscriptionAlertContainer.unknownFieldData.isEmpty();
                }
                return this.unknownFieldData.equals(subscriptionAlertContainer.unknownFieldData);
            }
            return false;
        }
        return false;
    }

    public int hashCode() {
        int hashCode = 527 + getClass().getName().hashCode();
        SubscriptionIcon subscriptionIcon = this.icon;
        int i = 0;
        int hashCode2 = (((((hashCode * 31) + (subscriptionIcon == null ? 0 : subscriptionIcon.hashCode())) * 31) + this.titleHtml_.hashCode()) * 31) + this.contentMessageHtml_.hashCode();
        SubscriptionButton subscriptionButton = this.button;
        int hashCode3 = ((hashCode2 * 31) + (subscriptionButton == null ? 0 : subscriptionButton.hashCode())) * 31;
        if (this.unknownFieldData != null && !this.unknownFieldData.isEmpty()) {
            i = this.unknownFieldData.hashCode();
        }
        return hashCode3 + i;
    }

    @Override // com.google.protobuf.nano.ExtendableMessageNano, com.google.protobuf.nano.MessageNano
    public void writeTo(CodedOutputByteBufferNano output) throws IOException {
        SubscriptionIcon subscriptionIcon = this.icon;
        if (subscriptionIcon != null) {
            output.writeMessage(1, subscriptionIcon);
        }
        if ((this.bitField0_ & 1) != 0) {
            output.writeString(2, this.titleHtml_);
        }
        if ((this.bitField0_ & 2) != 0) {
            output.writeString(3, this.contentMessageHtml_);
        }
        SubscriptionButton subscriptionButton = this.button;
        if (subscriptionButton != null) {
            output.writeMessage(4, subscriptionButton);
        }
        super.writeTo(output);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.protobuf.nano.ExtendableMessageNano, com.google.protobuf.nano.MessageNano
    public int computeSerializedSize() {
        int computeSerializedSize = super.computeSerializedSize();
        SubscriptionIcon subscriptionIcon = this.icon;
        if (subscriptionIcon != null) {
            computeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(1, subscriptionIcon);
        }
        if ((this.bitField0_ & 1) != 0) {
            computeSerializedSize += CodedOutputByteBufferNano.computeStringSize(2, this.titleHtml_);
        }
        if ((this.bitField0_ & 2) != 0) {
            computeSerializedSize += CodedOutputByteBufferNano.computeStringSize(3, this.contentMessageHtml_);
        }
        SubscriptionButton subscriptionButton = this.button;
        if (subscriptionButton != null) {
            return computeSerializedSize + CodedOutputByteBufferNano.computeMessageSize(4, subscriptionButton);
        }
        return computeSerializedSize;
    }

    @Override // com.google.protobuf.nano.MessageNano
    public SubscriptionAlertContainer mergeFrom(CodedInputByteBufferNano input) throws IOException {
        while (true) {
            int readTag = input.readTag();
            if (readTag == 0) {
                return this;
            }
            if (readTag == 10) {
                if (this.icon == null) {
                    this.icon = new SubscriptionIcon();
                }
                input.readMessage(this.icon);
            } else if (readTag == 18) {
                this.titleHtml_ = input.readString();
                this.bitField0_ |= 1;
            } else if (readTag == 26) {
                this.contentMessageHtml_ = input.readString();
                this.bitField0_ |= 2;
            } else if (readTag != 34) {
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
