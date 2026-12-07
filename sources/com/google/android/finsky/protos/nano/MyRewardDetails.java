package com.google.android.finsky.protos.nano;

import com.google.protobuf.nano.CodedInputByteBufferNano;
import com.google.protobuf.nano.CodedOutputByteBufferNano;
import com.google.protobuf.nano.ExtendableMessageNano;
import java.io.IOException;

/* loaded from: classes.dex */
public final class MyRewardDetails extends ExtendableMessageNano<MyRewardDetails> {
    public java.lang.String buttonLabel_;

    public java.lang.String expirationDescription_;

    public com.google.android.finsky.protos.nano.Link linkAction;

    public com.google.android.finsky.protos.nano.DocV2 purchaseDoc;

    public java.lang.String remainingRewardDescription_;

    public com.google.protobuf.nano.FieldArray unknownFieldData;

    public int bitField0_;


    public int cachedSize;


    public long expirationTimeMillis_;








    public MyRewardDetails() {
        clear();
    }

    public MyRewardDetails clear() {
        this.bitField0_ = 0;
        this.expirationTimeMillis_ = 0L;
        this.expirationDescription_ = "";
        this.buttonLabel_ = "";
        this.linkAction = null;
        this.purchaseDoc = null;
        this.remainingRewardDescription_ = "";
        this.unknownFieldData = null;
        this.cachedSize = -1;
        return this;
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (o instanceof MyRewardDetails) {
            MyRewardDetails myRewardDetails = (MyRewardDetails) o;
            int i = this.bitField0_;
            int i2 = i & 1;
            int i3 = myRewardDetails.bitField0_;
            if (i2 == (i3 & 1) && this.expirationTimeMillis_ == myRewardDetails.expirationTimeMillis_ && (i & 2) == (i3 & 2) && this.expirationDescription_.equals(myRewardDetails.expirationDescription_) && (this.bitField0_ & 4) == (myRewardDetails.bitField0_ & 4) && this.buttonLabel_.equals(myRewardDetails.buttonLabel_)) {
                Link link = this.linkAction;
                if (link == null) {
                    if (myRewardDetails.linkAction != null) {
                        return false;
                    }
                } else if (!link.equals(myRewardDetails.linkAction)) {
                    return false;
                }
                DocV2 docV2 = this.purchaseDoc;
                if (docV2 == null) {
                    if (myRewardDetails.purchaseDoc != null) {
                        return false;
                    }
                } else if (!docV2.equals(myRewardDetails.purchaseDoc)) {
                    return false;
                }
                if ((this.bitField0_ & 8) == (myRewardDetails.bitField0_ & 8) && this.remainingRewardDescription_.equals(myRewardDetails.remainingRewardDescription_)) {
                    if (this.unknownFieldData == null || this.unknownFieldData.isEmpty()) {
                        return myRewardDetails.unknownFieldData == null || myRewardDetails.unknownFieldData.isEmpty();
                    }
                    return this.unknownFieldData.equals(myRewardDetails.unknownFieldData);
                }
                return false;
            }
            return false;
        }
        return false;
    }

    public int hashCode() {
        long j = this.expirationTimeMillis_;
        int hashCode = ((((((527 + getClass().getName().hashCode()) * 31) + ((int) (j ^ (j >>> 32)))) * 31) + this.expirationDescription_.hashCode()) * 31) + this.buttonLabel_.hashCode();
        Link link = this.linkAction;
        int i = 0;
        int hashCode2 = (hashCode * 31) + (link == null ? 0 : link.hashCode());
        DocV2 docV2 = this.purchaseDoc;
        int hashCode3 = ((((hashCode2 * 31) + (docV2 == null ? 0 : docV2.hashCode())) * 31) + this.remainingRewardDescription_.hashCode()) * 31;
        if (this.unknownFieldData != null && !this.unknownFieldData.isEmpty()) {
            i = this.unknownFieldData.hashCode();
        }
        return hashCode3 + i;
    }

    @Override // com.google.protobuf.nano.ExtendableMessageNano, com.google.protobuf.nano.MessageNano
    public void writeTo(CodedOutputByteBufferNano output) throws IOException {
        if ((this.bitField0_ & 1) != 0) {
            output.writeInt64(1, this.expirationTimeMillis_);
        }
        if ((this.bitField0_ & 2) != 0) {
            output.writeString(2, this.expirationDescription_);
        }
        if ((this.bitField0_ & 4) != 0) {
            output.writeString(3, this.buttonLabel_);
        }
        Link link = this.linkAction;
        if (link != null) {
            output.writeMessage(4, link);
        }
        DocV2 docV2 = this.purchaseDoc;
        if (docV2 != null) {
            output.writeMessage(5, docV2);
        }
        if ((this.bitField0_ & 8) != 0) {
            output.writeString(6, this.remainingRewardDescription_);
        }
        super.writeTo(output);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.protobuf.nano.ExtendableMessageNano, com.google.protobuf.nano.MessageNano
    public int computeSerializedSize() {
        int computeSerializedSize = super.computeSerializedSize();
        if ((this.bitField0_ & 1) != 0) {
            computeSerializedSize += CodedOutputByteBufferNano.computeInt64Size(1, this.expirationTimeMillis_);
        }
        if ((this.bitField0_ & 2) != 0) {
            computeSerializedSize += CodedOutputByteBufferNano.computeStringSize(2, this.expirationDescription_);
        }
        if ((this.bitField0_ & 4) != 0) {
            computeSerializedSize += CodedOutputByteBufferNano.computeStringSize(3, this.buttonLabel_);
        }
        Link link = this.linkAction;
        if (link != null) {
            computeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(4, link);
        }
        DocV2 docV2 = this.purchaseDoc;
        if (docV2 != null) {
            computeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(5, docV2);
        }
        if ((this.bitField0_ & 8) != 0) {
            return computeSerializedSize + CodedOutputByteBufferNano.computeStringSize(6, this.remainingRewardDescription_);
        }
        return computeSerializedSize;
    }

    @Override // com.google.protobuf.nano.MessageNano
    public MyRewardDetails mergeFrom(CodedInputByteBufferNano input) throws IOException {
        while (true) {
            int readTag = input.readTag();
            if (readTag == 0) {
                return this;
            }
            if (readTag == 8) {
                this.expirationTimeMillis_ = input.readInt64();
                this.bitField0_ |= 1;
            } else if (readTag == 18) {
                this.expirationDescription_ = input.readString();
                this.bitField0_ |= 2;
            } else if (readTag == 26) {
                this.buttonLabel_ = input.readString();
                this.bitField0_ |= 4;
            } else if (readTag == 34) {
                if (this.linkAction == null) {
                    this.linkAction = new Link();
                }
                input.readMessage(this.linkAction);
            } else if (readTag == 42) {
                if (this.purchaseDoc == null) {
                    this.purchaseDoc = new DocV2();
                }
                input.readMessage(this.purchaseDoc);
            } else if (readTag != 50) {
                if (!super.storeUnknownField(input, readTag)) {
                    return this;
                }
            } else {
                this.remainingRewardDescription_ = input.readString();
                this.bitField0_ |= 8;
            }
        }
    }
}
