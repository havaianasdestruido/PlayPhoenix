package com.google.android.finsky.protos.nano;

import com.google.protobuf.nano.CodedInputByteBufferNano;
import com.google.protobuf.nano.CodedOutputByteBufferNano;
import com.google.protobuf.nano.ExtendableMessageNano;
import com.google.protobuf.nano.InternalNano;
import java.io.IOException;

/* loaded from: classes.dex */
public final class SubscriptionDetail extends ExtendableMessageNano<SubscriptionDetail> {
    private static volatile SubscriptionDetail[] _emptyArray;

    public java.lang.String alertMessageHtml_;

    public com.google.android.finsky.protos.nano.SubscriptionButton button;

    public java.lang.String contentMessageHtml_;

    public java.lang.String disabledButtonToast_;

    public java.lang.String titleHtml_;

    public com.google.protobuf.nano.FieldArray unknownFieldData;



    public int bitField0_;


    public int cachedSize;








    public static SubscriptionDetail[] emptyArray() {
        if (_emptyArray == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                if (_emptyArray == null) {
                    _emptyArray = new SubscriptionDetail[0];
                }
            }
        }
    }

    public SubscriptionDetail() {
        clear();
    }

    public SubscriptionDetail clear() {
        this.bitField0_ = 0;
        this.titleHtml_ = "";
        this.contentMessageHtml_ = "";
        this.alertMessageHtml_ = "";
        this.button = null;
        this.disabledButtonToast_ = "";
        this.unknownFieldData = null;
        this.cachedSize = -1;
        return this;
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (o instanceof SubscriptionDetail) {
            SubscriptionDetail subscriptionDetail = (SubscriptionDetail) o;
            if ((this.bitField0_ & 1) == (subscriptionDetail.bitField0_ & 1) && this.titleHtml_.equals(subscriptionDetail.titleHtml_) && (this.bitField0_ & 2) == (subscriptionDetail.bitField0_ & 2) && this.contentMessageHtml_.equals(subscriptionDetail.contentMessageHtml_) && (this.bitField0_ & 4) == (subscriptionDetail.bitField0_ & 4) && this.alertMessageHtml_.equals(subscriptionDetail.alertMessageHtml_)) {
                SubscriptionButton subscriptionButton = this.button;
                if (subscriptionButton == null) {
                    if (subscriptionDetail.button != null) {
                        return false;
                    }
                } else if (!subscriptionButton.equals(subscriptionDetail.button)) {
                    return false;
                }
                if ((this.bitField0_ & 8) == (subscriptionDetail.bitField0_ & 8) && this.disabledButtonToast_.equals(subscriptionDetail.disabledButtonToast_)) {
                    if (this.unknownFieldData == null || this.unknownFieldData.isEmpty()) {
                        return subscriptionDetail.unknownFieldData == null || subscriptionDetail.unknownFieldData.isEmpty();
                    }
                    return this.unknownFieldData.equals(subscriptionDetail.unknownFieldData);
                }
                return false;
            }
            return false;
        }
        return false;
    }

    public int hashCode() {
        int hashCode = ((((((527 + getClass().getName().hashCode()) * 31) + this.titleHtml_.hashCode()) * 31) + this.contentMessageHtml_.hashCode()) * 31) + this.alertMessageHtml_.hashCode();
        SubscriptionButton subscriptionButton = this.button;
        int i = 0;
        int hashCode2 = ((((hashCode * 31) + (subscriptionButton == null ? 0 : subscriptionButton.hashCode())) * 31) + this.disabledButtonToast_.hashCode()) * 31;
        if (this.unknownFieldData != null && !this.unknownFieldData.isEmpty()) {
            i = this.unknownFieldData.hashCode();
        }
        return hashCode2 + i;
    }

    @Override // com.google.protobuf.nano.ExtendableMessageNano, com.google.protobuf.nano.MessageNano
    public void writeTo(CodedOutputByteBufferNano output) throws IOException {
        if ((this.bitField0_ & 1) != 0) {
            output.writeString(1, this.titleHtml_);
        }
        if ((this.bitField0_ & 2) != 0) {
            output.writeString(2, this.contentMessageHtml_);
        }
        if ((this.bitField0_ & 4) != 0) {
            output.writeString(3, this.alertMessageHtml_);
        }
        SubscriptionButton subscriptionButton = this.button;
        if (subscriptionButton != null) {
            output.writeMessage(4, subscriptionButton);
        }
        if ((this.bitField0_ & 8) != 0) {
            output.writeString(5, this.disabledButtonToast_);
        }
        super.writeTo(output);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.protobuf.nano.ExtendableMessageNano, com.google.protobuf.nano.MessageNano
    public int computeSerializedSize() {
        int computeSerializedSize = super.computeSerializedSize();
        if ((this.bitField0_ & 1) != 0) {
            computeSerializedSize += CodedOutputByteBufferNano.computeStringSize(1, this.titleHtml_);
        }
        if ((this.bitField0_ & 2) != 0) {
            computeSerializedSize += CodedOutputByteBufferNano.computeStringSize(2, this.contentMessageHtml_);
        }
        if ((this.bitField0_ & 4) != 0) {
            computeSerializedSize += CodedOutputByteBufferNano.computeStringSize(3, this.alertMessageHtml_);
        }
        SubscriptionButton subscriptionButton = this.button;
        if (subscriptionButton != null) {
            computeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(4, subscriptionButton);
        }
        if ((this.bitField0_ & 8) != 0) {
            return computeSerializedSize + CodedOutputByteBufferNano.computeStringSize(5, this.disabledButtonToast_);
        }
        return computeSerializedSize;
    }

    @Override // com.google.protobuf.nano.MessageNano
    public SubscriptionDetail mergeFrom(CodedInputByteBufferNano input) throws IOException {
        while (true) {
            int readTag = input.readTag();
            if (readTag == 0) {
                return this;
            }
            if (readTag == 10) {
                this.titleHtml_ = input.readString();
                this.bitField0_ |= 1;
            } else if (readTag == 18) {
                this.contentMessageHtml_ = input.readString();
                this.bitField0_ |= 2;
            } else if (readTag == 26) {
                this.alertMessageHtml_ = input.readString();
                this.bitField0_ |= 4;
            } else if (readTag == 34) {
                if (this.button == null) {
                    this.button = new SubscriptionButton();
                }
                input.readMessage(this.button);
            } else if (readTag != 42) {
                if (!super.storeUnknownField(input, readTag)) {
                    return this;
                }
            } else {
                this.disabledButtonToast_ = input.readString();
                this.bitField0_ |= 8;
            }
        }
    }
}
