package com.google.android.finsky.protos.nano;

import com.google.protobuf.nano.CodedInputByteBufferNano;
import com.google.protobuf.nano.CodedOutputByteBufferNano;
import com.google.protobuf.nano.ExtendableMessageNano;
import com.google.protobuf.nano.InternalNano;
import com.google.protobuf.nano.WireFormatNano;
import java.io.IOException;

/* loaded from: classes.dex */
public final class IapData extends ExtendableMessageNano<IapData> {
    public com.google.android.finsky.protos.nano.IapItem[] iapItems;

    public java.lang.String sectionTitle_;

    public com.google.protobuf.nano.FieldArray unknownFieldData;

    public int bitField0_;

    public int cachedSize;







    public IapData() {
        clear();
    }

    public IapData clear() {
        this.bitField0_ = 0;
        this.iapItems = IapItem.emptyArray();
        this.sectionTitle_ = "";
        this.unknownFieldData = null;
        this.cachedSize = -1;
        return this;
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (o instanceof IapData) {
            IapData iapData = (IapData) o;
            if (InternalNano.equals(this.iapItems, iapData.iapItems) && (this.bitField0_ & 1) == (iapData.bitField0_ & 1) && this.sectionTitle_.equals(iapData.sectionTitle_)) {
                if (this.unknownFieldData == null || this.unknownFieldData.isEmpty()) {
                    return iapData.unknownFieldData == null || iapData.unknownFieldData.isEmpty();
                }
                return this.unknownFieldData.equals(iapData.unknownFieldData);
            }
            return false;
        }
        return false;
    }

    public int hashCode() {
        int i;
        int hashCode = (((((527 + getClass().getName().hashCode()) * 31) + InternalNano.hashCode(this.iapItems)) * 31) + this.sectionTitle_.hashCode()) * 31;
        if (this.unknownFieldData == null || this.unknownFieldData.isEmpty()) {
            i = 0;
        } else {
            i = this.unknownFieldData.hashCode();
        }
        return hashCode + i;
    }

    @Override // com.google.protobuf.nano.ExtendableMessageNano, com.google.protobuf.nano.MessageNano
    public void writeTo(CodedOutputByteBufferNano output) throws IOException {
        IapItem[] iapItemArr = this.iapItems;
        if (iapItemArr != null && iapItemArr.length > 0) {
            int i = 0;
            while (true) {
                IapItem[] iapItemArr2 = this.iapItems;
                if (i >= iapItemArr2.length) {
                    break;
                }
                IapItem iapItem = iapItemArr2[i];
                if (iapItem != null) {
                    output.writeMessage(1, iapItem);
                }
                i++;
            }
        }
        if ((this.bitField0_ & 1) != 0) {
            output.writeString(2, this.sectionTitle_);
        }
        super.writeTo(output);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.protobuf.nano.ExtendableMessageNano, com.google.protobuf.nano.MessageNano
    public int computeSerializedSize() {
        int computeSerializedSize = super.computeSerializedSize();
        IapItem[] iapItemArr = this.iapItems;
        if (iapItemArr != null && iapItemArr.length > 0) {
            int i = 0;
            while (true) {
                IapItem[] iapItemArr2 = this.iapItems;
                if (i >= iapItemArr2.length) {
                    break;
                }
                IapItem iapItem = iapItemArr2[i];
                if (iapItem != null) {
                    computeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(1, iapItem);
                }
                i++;
            }
        }
        if ((this.bitField0_ & 1) != 0) {
            return computeSerializedSize + CodedOutputByteBufferNano.computeStringSize(2, this.sectionTitle_);
        }
        return computeSerializedSize;
    }

    @Override // com.google.protobuf.nano.MessageNano
    public IapData mergeFrom(CodedInputByteBufferNano input) throws IOException {
        while (true) {
            int readTag = input.readTag();
            if (readTag == 0) {
                return this;
            }
            if (readTag == 10) {
                int repeatedFieldArrayLength = WireFormatNano.getRepeatedFieldArrayLength(input, 10);
                IapItem[] iapItemArr = this.iapItems;
                int length = iapItemArr == null ? 0 : iapItemArr.length;
                int i = repeatedFieldArrayLength + length;
                IapItem[] iapItemArr2 = new IapItem[i];
                if (length != 0) {
                    System.arraycopy(this.iapItems, 0, iapItemArr2, 0, length);
                }
                while (length < i - 1) {
                    iapItemArr2[length] = new IapItem();
                    input.readMessage(iapItemArr2[length]);
                    input.readTag();
                    length++;
                }
                iapItemArr2[length] = new IapItem();
                input.readMessage(iapItemArr2[length]);
                this.iapItems = iapItemArr2;
            } else if (readTag != 18) {
                if (!super.storeUnknownField(input, readTag)) {
                    return this;
                }
            } else {
                this.sectionTitle_ = input.readString();
                this.bitField0_ |= 1;
            }
        }
    }
}
