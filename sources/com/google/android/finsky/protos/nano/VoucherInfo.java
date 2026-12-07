package com.google.android.finsky.protos.nano;

import com.google.android.finsky.protos.nano.Common;
import com.google.protobuf.nano.CodedInputByteBufferNano;
import com.google.protobuf.nano.CodedOutputByteBufferNano;
import com.google.protobuf.nano.ExtendableMessageNano;
import com.google.protobuf.nano.InternalNano;
import com.google.protobuf.nano.WireFormatNano;
import java.io.IOException;

/* loaded from: classes.dex */
public final class VoucherInfo extends ExtendableMessageNano<VoucherInfo> {
    private static volatile VoucherInfo[] _emptyArray;

    public com.google.android.finsky.protos.nano.DocV2 doc;

    public com.google.android.finsky.protos.nano.Common.Offer[] offer;

    public com.google.protobuf.nano.FieldArray unknownFieldData;


    public int cachedSize;







    public static VoucherInfo[] emptyArray() {
        if (_emptyArray == null) {
            synchronized (InternalNano.LAZY_INIT_LOCK) {
                if (_emptyArray == null) {
                    _emptyArray = new VoucherInfo[0];
                }
            }
        }
    }

    public VoucherInfo() {
        clear();
    }

    public VoucherInfo clear() {
        this.doc = null;
        this.offer = Common.Offer.emptyArray();
        this.unknownFieldData = null;
        this.cachedSize = -1;
        return this;
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (o instanceof VoucherInfo) {
            VoucherInfo voucherInfo = (VoucherInfo) o;
            DocV2 docV2 = this.doc;
            if (docV2 == null) {
                if (voucherInfo.doc != null) {
                    return false;
                }
            } else if (!docV2.equals(voucherInfo.doc)) {
                return false;
            }
            if (InternalNano.equals(this.offer, voucherInfo.offer)) {
                if (this.unknownFieldData == null || this.unknownFieldData.isEmpty()) {
                    return voucherInfo.unknownFieldData == null || voucherInfo.unknownFieldData.isEmpty();
                }
                return this.unknownFieldData.equals(voucherInfo.unknownFieldData);
            }
            return false;
        }
        return false;
    }

    public int hashCode() {
        int hashCode = 527 + getClass().getName().hashCode();
        DocV2 docV2 = this.doc;
        int i = 0;
        int hashCode2 = ((((hashCode * 31) + (docV2 == null ? 0 : docV2.hashCode())) * 31) + InternalNano.hashCode(this.offer)) * 31;
        if (this.unknownFieldData != null && !this.unknownFieldData.isEmpty()) {
            i = this.unknownFieldData.hashCode();
        }
        return hashCode2 + i;
    }

    @Override // com.google.protobuf.nano.ExtendableMessageNano, com.google.protobuf.nano.MessageNano
    public void writeTo(CodedOutputByteBufferNano output) throws IOException {
        DocV2 docV2 = this.doc;
        if (docV2 != null) {
            output.writeMessage(1, docV2);
        }
        Common.Offer[] offerArr = this.offer;
        if (offerArr != null && offerArr.length > 0) {
            int i = 0;
            while (true) {
                Common.Offer[] offerArr2 = this.offer;
                if (i >= offerArr2.length) {
                    break;
                }
                Common.Offer offer = offerArr2[i];
                if (offer != null) {
                    output.writeMessage(2, offer);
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
        DocV2 docV2 = this.doc;
        if (docV2 != null) {
            computeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(1, docV2);
        }
        Common.Offer[] offerArr = this.offer;
        if (offerArr != null && offerArr.length > 0) {
            int i = 0;
            while (true) {
                Common.Offer[] offerArr2 = this.offer;
                if (i >= offerArr2.length) {
                    break;
                }
                Common.Offer offer = offerArr2[i];
                if (offer != null) {
                    computeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(2, offer);
                }
                i++;
            }
        }
        return computeSerializedSize;
    }

    @Override // com.google.protobuf.nano.MessageNano
    public VoucherInfo mergeFrom(CodedInputByteBufferNano input) throws IOException {
        while (true) {
            int readTag = input.readTag();
            if (readTag == 0) {
                return this;
            }
            if (readTag == 10) {
                if (this.doc == null) {
                    this.doc = new DocV2();
                }
                input.readMessage(this.doc);
            } else if (readTag != 18) {
                if (!super.storeUnknownField(input, readTag)) {
                    return this;
                }
            } else {
                int repeatedFieldArrayLength = WireFormatNano.getRepeatedFieldArrayLength(input, 18);
                Common.Offer[] offerArr = this.offer;
                int length = offerArr == null ? 0 : offerArr.length;
                int i = repeatedFieldArrayLength + length;
                Common.Offer[] offerArr2 = new Common.Offer[i];
                if (length != 0) {
                    System.arraycopy(this.offer, 0, offerArr2, 0, length);
                }
                while (length < i - 1) {
                    offerArr2[length] = new Common.Offer();
                    input.readMessage(offerArr2[length]);
                    input.readTag();
                    length++;
                }
                offerArr2[length] = new Common.Offer();
                input.readMessage(offerArr2[length]);
                this.offer = offerArr2;
            }
        }
    }
}
