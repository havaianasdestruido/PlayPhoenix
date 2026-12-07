package com.google.android.finsky.protos.nano;

import com.google.protobuf.nano.CodedInputByteBufferNano;
import com.google.protobuf.nano.CodedOutputByteBufferNano;
import com.google.protobuf.nano.ExtendableMessageNano;
import com.google.protobuf.nano.InternalNano;
import java.io.IOException;

/* loaded from: classes.dex */
public final class IapItem extends ExtendableMessageNano<IapItem> {
    private static volatile IapItem[] _emptyArray;

    public com.google.android.finsky.protos.nano.DocV2 iapDoc;

    public com.google.protobuf.nano.FieldArray unknownFieldData;


    public int bitField0_;

    public int cachedSize;

    public boolean enablePurchaseFromStore_;






    public static IapItem[] emptyArray() {
        if (_emptyArray == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                if (_emptyArray == null) {
                    _emptyArray = new IapItem[0];
                }
            }
        }
    }

    public IapItem() {
        clear();
    }

    public IapItem clear() {
        this.bitField0_ = 0;
        this.iapDoc = null;
        this.enablePurchaseFromStore_ = false;
        this.unknownFieldData = null;
        this.cachedSize = -1;
        return this;
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (o instanceof IapItem) {
            IapItem iapItem = (IapItem) o;
            DocV2 docV2 = this.iapDoc;
            if (docV2 == null) {
                if (iapItem.iapDoc != null) {
                    return false;
                }
            } else if (!docV2.equals(iapItem.iapDoc)) {
                return false;
            }
            if ((this.bitField0_ & 1) == (iapItem.bitField0_ & 1) && this.enablePurchaseFromStore_ == iapItem.enablePurchaseFromStore_) {
                if (this.unknownFieldData == null || this.unknownFieldData.isEmpty()) {
                    return iapItem.unknownFieldData == null || iapItem.unknownFieldData.isEmpty();
                }
                return this.unknownFieldData.equals(iapItem.unknownFieldData);
            }
            return false;
        }
        return false;
    }

    public int hashCode() {
        int hashCode = 527 + getClass().getName().hashCode();
        DocV2 docV2 = this.iapDoc;
        int i = 0;
        int hashCode2 = ((((hashCode * 31) + (docV2 == null ? 0 : docV2.hashCode())) * 31) + (this.enablePurchaseFromStore_ ? 1231 : 1237)) * 31;
        if (this.unknownFieldData != null && !this.unknownFieldData.isEmpty()) {
            i = this.unknownFieldData.hashCode();
        }
        return hashCode2 + i;
    }

    @Override // com.google.protobuf.nano.ExtendableMessageNano, com.google.protobuf.nano.MessageNano
    public void writeTo(CodedOutputByteBufferNano output) throws IOException {
        DocV2 docV2 = this.iapDoc;
        if (docV2 != null) {
            output.writeMessage(1, docV2);
        }
        if ((this.bitField0_ & 1) != 0) {
            output.writeBool(2, this.enablePurchaseFromStore_);
        }
        super.writeTo(output);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.protobuf.nano.ExtendableMessageNano, com.google.protobuf.nano.MessageNano
    public int computeSerializedSize() {
        int computeSerializedSize = super.computeSerializedSize();
        DocV2 docV2 = this.iapDoc;
        if (docV2 != null) {
            computeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(1, docV2);
        }
        if ((this.bitField0_ & 1) != 0) {
            return computeSerializedSize + CodedOutputByteBufferNano.computeBoolSize(2, this.enablePurchaseFromStore_);
        }
        return computeSerializedSize;
    }

    @Override // com.google.protobuf.nano.MessageNano
    public IapItem mergeFrom(CodedInputByteBufferNano input) throws IOException {
        while (true) {
            int readTag = input.readTag();
            if (readTag == 0) {
                return this;
            }
            if (readTag == 10) {
                if (this.iapDoc == null) {
                    this.iapDoc = new DocV2();
                }
                input.readMessage(this.iapDoc);
            } else if (readTag != 16) {
                if (!super.storeUnknownField(input, readTag)) {
                    return this;
                }
            } else {
                this.enablePurchaseFromStore_ = input.readBool();
                this.bitField0_ |= 1;
            }
        }
    }
}
