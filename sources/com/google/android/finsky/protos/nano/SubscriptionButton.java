package com.google.android.finsky.protos.nano;

import com.google.protobuf.nano.CodedInputByteBufferNano;
import com.google.protobuf.nano.CodedOutputByteBufferNano;
import com.google.protobuf.nano.ExtendableMessageNano;
import com.google.protobuf.nano.InternalNano;
import com.google.protobuf.nano.WireFormatNano;
import java.io.IOException;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class SubscriptionButton extends ExtendableMessageNano<SubscriptionButton> {
    private static volatile SubscriptionButton[] _emptyArray;

    public java.lang.String contentDescription_;

    public java.lang.String disabledMessage_;

    public com.google.android.finsky.protos.nano.Link link;

    public java.lang.String text_;

    public com.google.protobuf.nano.FieldArray unknownFieldData;


    public int bitField0_;

    public int cachedSize;




    public byte[] serverLogsCookie_;






    public static SubscriptionButton[] emptyArray() {
        if (_emptyArray == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                if (_emptyArray == null) {
                    _emptyArray = new SubscriptionButton[0];
                }
            }
        }
    }

    public SubscriptionButton() {
        clear();
    }

    public SubscriptionButton clear() {
        this.bitField0_ = 0;
        this.text_ = "";
        this.link = null;
        this.contentDescription_ = "";
        this.serverLogsCookie_ = WireFormatNano.EMPTY_BYTES;
        this.disabledMessage_ = "";
        this.unknownFieldData = null;
        this.cachedSize = -1;
        return this;
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (o instanceof SubscriptionButton) {
            SubscriptionButton subscriptionButton = (SubscriptionButton) o;
            if ((this.bitField0_ & 1) == (subscriptionButton.bitField0_ & 1) && this.text_.equals(subscriptionButton.text_)) {
                Link link = this.link;
                if (link == null) {
                    if (subscriptionButton.link != null) {
                        return false;
                    }
                } else if (!link.equals(subscriptionButton.link)) {
                    return false;
                }
                if ((this.bitField0_ & 2) == (subscriptionButton.bitField0_ & 2) && this.contentDescription_.equals(subscriptionButton.contentDescription_) && (this.bitField0_ & 4) == (subscriptionButton.bitField0_ & 4) && Arrays.equals(this.serverLogsCookie_, subscriptionButton.serverLogsCookie_) && (this.bitField0_ & 8) == (subscriptionButton.bitField0_ & 8) && this.disabledMessage_.equals(subscriptionButton.disabledMessage_)) {
                    if (this.unknownFieldData == null || this.unknownFieldData.isEmpty()) {
                        return subscriptionButton.unknownFieldData == null || subscriptionButton.unknownFieldData.isEmpty();
                    }
                    return this.unknownFieldData.equals(subscriptionButton.unknownFieldData);
                }
                return false;
            }
            return false;
        }
        return false;
    }

    public int hashCode() {
        int hashCode = ((527 + getClass().getName().hashCode()) * 31) + this.text_.hashCode();
        Link link = this.link;
        int i = 0;
        int hashCode2 = ((((((((hashCode * 31) + (link == null ? 0 : link.hashCode())) * 31) + this.contentDescription_.hashCode()) * 31) + Arrays.hashCode(this.serverLogsCookie_)) * 31) + this.disabledMessage_.hashCode()) * 31;
        if (this.unknownFieldData != null && !this.unknownFieldData.isEmpty()) {
            i = this.unknownFieldData.hashCode();
        }
        return hashCode2 + i;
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
        if ((this.bitField0_ & 2) != 0) {
            output.writeString(3, this.contentDescription_);
        }
        if ((this.bitField0_ & 4) != 0) {
            output.writeBytes(4, this.serverLogsCookie_);
        }
        if ((this.bitField0_ & 8) != 0) {
            output.writeString(5, this.disabledMessage_);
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
        if ((this.bitField0_ & 2) != 0) {
            computeSerializedSize += CodedOutputByteBufferNano.computeStringSize(3, this.contentDescription_);
        }
        if ((this.bitField0_ & 4) != 0) {
            computeSerializedSize += CodedOutputByteBufferNano.computeBytesSize(4, this.serverLogsCookie_);
        }
        if ((this.bitField0_ & 8) != 0) {
            return computeSerializedSize + CodedOutputByteBufferNano.computeStringSize(5, this.disabledMessage_);
        }
        return computeSerializedSize;
    }

    @Override // com.google.protobuf.nano.MessageNano
    public SubscriptionButton mergeFrom(CodedInputByteBufferNano input) throws IOException {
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
            } else if (readTag == 26) {
                this.contentDescription_ = input.readString();
                this.bitField0_ |= 2;
            } else if (readTag == 34) {
                this.serverLogsCookie_ = input.readBytes();
                this.bitField0_ |= 4;
            } else if (readTag != 42) {
                if (!super.storeUnknownField(input, readTag)) {
                    return this;
                }
            } else {
                this.disabledMessage_ = input.readString();
                this.bitField0_ |= 8;
            }
        }
    }
}
