package com.google.android.finsky.protos.nano;

import com.google.protobuf.nano.CodedInputByteBufferNano;
import com.google.protobuf.nano.CodedOutputByteBufferNano;
import com.google.protobuf.nano.ExtendableMessageNano;
import com.google.protobuf.nano.InternalNano;
import com.google.protobuf.nano.WireFormatNano;
import java.io.IOException;

/* loaded from: classes.dex */
public final class RecommendationsContainerWithHeader extends ExtendableMessageNano<RecommendationsContainerWithHeader> {
    public com.google.android.finsky.protos.nano.DocV2 primaryFace;

    public com.google.android.finsky.protos.nano.DocV2[] secondaryFace;

    public com.google.protobuf.nano.FieldArray unknownFieldData;

    public int cachedSize;







    public RecommendationsContainerWithHeader() {
        clear();
    }

    public RecommendationsContainerWithHeader clear() {
        this.primaryFace = null;
        this.secondaryFace = DocV2.emptyArray();
        this.unknownFieldData = null;
        this.cachedSize = -1;
        return this;
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (o instanceof RecommendationsContainerWithHeader) {
            RecommendationsContainerWithHeader recommendationsContainerWithHeader = (RecommendationsContainerWithHeader) o;
            DocV2 docV2 = this.primaryFace;
            if (docV2 == null) {
                if (recommendationsContainerWithHeader.primaryFace != null) {
                    return false;
                }
            } else if (!docV2.equals(recommendationsContainerWithHeader.primaryFace)) {
                return false;
            }
            if (InternalNano.equals(this.secondaryFace, recommendationsContainerWithHeader.secondaryFace)) {
                if (this.unknownFieldData == null || this.unknownFieldData.isEmpty()) {
                    return recommendationsContainerWithHeader.unknownFieldData == null || recommendationsContainerWithHeader.unknownFieldData.isEmpty();
                }
                return this.unknownFieldData.equals(recommendationsContainerWithHeader.unknownFieldData);
            }
            return false;
        }
        return false;
    }

    public int hashCode() {
        int hashCode = 527 + getClass().getName().hashCode();
        DocV2 docV2 = this.primaryFace;
        int i = 0;
        int hashCode2 = ((((hashCode * 31) + (docV2 == null ? 0 : docV2.hashCode())) * 31) + InternalNano.hashCode(this.secondaryFace)) * 31;
        if (this.unknownFieldData != null && !this.unknownFieldData.isEmpty()) {
            i = this.unknownFieldData.hashCode();
        }
        return hashCode2 + i;
    }

    @Override // com.google.protobuf.nano.ExtendableMessageNano, com.google.protobuf.nano.MessageNano
    public void writeTo(CodedOutputByteBufferNano output) throws IOException {
        DocV2 docV2 = this.primaryFace;
        if (docV2 != null) {
            output.writeMessage(1, docV2);
        }
        DocV2[] docV2Arr = this.secondaryFace;
        if (docV2Arr != null && docV2Arr.length > 0) {
            int i = 0;
            while (true) {
                DocV2[] docV2Arr2 = this.secondaryFace;
                if (i >= docV2Arr2.length) {
                    break;
                }
                DocV2 docV22 = docV2Arr2[i];
                if (docV22 != null) {
                    output.writeMessage(3, docV22);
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
        DocV2 docV2 = this.primaryFace;
        if (docV2 != null) {
            computeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(1, docV2);
        }
        DocV2[] docV2Arr = this.secondaryFace;
        if (docV2Arr != null && docV2Arr.length > 0) {
            int i = 0;
            while (true) {
                DocV2[] docV2Arr2 = this.secondaryFace;
                if (i >= docV2Arr2.length) {
                    break;
                }
                DocV2 docV22 = docV2Arr2[i];
                if (docV22 != null) {
                    computeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(3, docV22);
                }
                i++;
            }
        }
        return computeSerializedSize;
    }

    @Override // com.google.protobuf.nano.MessageNano
    public RecommendationsContainerWithHeader mergeFrom(CodedInputByteBufferNano input) throws IOException {
        while (true) {
            int readTag = input.readTag();
            if (readTag == 0) {
                return this;
            }
            if (readTag == 10) {
                if (this.primaryFace == null) {
                    this.primaryFace = new DocV2();
                }
                input.readMessage(this.primaryFace);
            } else if (readTag != 26) {
                if (!super.storeUnknownField(input, readTag)) {
                    return this;
                }
            } else {
                int repeatedFieldArrayLength = WireFormatNano.getRepeatedFieldArrayLength(input, 26);
                DocV2[] docV2Arr = this.secondaryFace;
                int length = docV2Arr == null ? 0 : docV2Arr.length;
                int i = repeatedFieldArrayLength + length;
                DocV2[] docV2Arr2 = new DocV2[i];
                if (length != 0) {
                    System.arraycopy(this.secondaryFace, 0, docV2Arr2, 0, length);
                }
                while (length < i - 1) {
                    docV2Arr2[length] = new DocV2();
                    input.readMessage(docV2Arr2[length]);
                    input.readTag();
                    length++;
                }
                docV2Arr2[length] = new DocV2();
                input.readMessage(docV2Arr2[length]);
                this.secondaryFace = docV2Arr2;
            }
        }
    }
}
