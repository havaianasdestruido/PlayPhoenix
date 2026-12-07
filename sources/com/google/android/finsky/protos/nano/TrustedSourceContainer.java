package com.google.android.finsky.protos.nano;

import com.google.protobuf.nano.CodedInputByteBufferNano;
import com.google.protobuf.nano.CodedOutputByteBufferNano;
import com.google.protobuf.nano.ExtendableMessageNano;
import java.io.IOException;

/* loaded from: classes.dex */
public final class TrustedSourceContainer extends ExtendableMessageNano<TrustedSourceContainer> {
    public com.google.android.finsky.protos.nano.DocV2 source;

    public com.google.protobuf.nano.FieldArray unknownFieldData;

    public int cachedSize;






    public TrustedSourceContainer() {
        clear();
    }

    public TrustedSourceContainer clear() {
        this.source = null;
        this.unknownFieldData = null;
        this.cachedSize = -1;
        return this;
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (o instanceof TrustedSourceContainer) {
            TrustedSourceContainer trustedSourceContainer = (TrustedSourceContainer) o;
            DocV2 docV2 = this.source;
            if (docV2 == null) {
                if (trustedSourceContainer.source != null) {
                    return false;
                }
            } else if (!docV2.equals(trustedSourceContainer.source)) {
                return false;
            }
            if (this.unknownFieldData == null || this.unknownFieldData.isEmpty()) {
                return trustedSourceContainer.unknownFieldData == null || trustedSourceContainer.unknownFieldData.isEmpty();
            }
            return this.unknownFieldData.equals(trustedSourceContainer.unknownFieldData);
        }
        return false;
    }

    public int hashCode() {
        int hashCode = 527 + getClass().getName().hashCode();
        DocV2 docV2 = this.source;
        int i = 0;
        int hashCode2 = ((hashCode * 31) + (docV2 == null ? 0 : docV2.hashCode())) * 31;
        if (this.unknownFieldData != null && !this.unknownFieldData.isEmpty()) {
            i = this.unknownFieldData.hashCode();
        }
        return hashCode2 + i;
    }

    @Override // com.google.protobuf.nano.ExtendableMessageNano, com.google.protobuf.nano.MessageNano
    public void writeTo(CodedOutputByteBufferNano output) throws IOException {
        DocV2 docV2 = this.source;
        if (docV2 != null) {
            output.writeMessage(1, docV2);
        }
        super.writeTo(output);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.protobuf.nano.ExtendableMessageNano, com.google.protobuf.nano.MessageNano
    public int computeSerializedSize() {
        int computeSerializedSize = super.computeSerializedSize();
        DocV2 docV2 = this.source;
        if (docV2 != null) {
            return computeSerializedSize + CodedOutputByteBufferNano.computeMessageSize(1, docV2);
        }
        return computeSerializedSize;
    }

    @Override // com.google.protobuf.nano.MessageNano
    public TrustedSourceContainer mergeFrom(CodedInputByteBufferNano input) throws IOException {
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
                if (this.source == null) {
                    this.source = new DocV2();
                }
                input.readMessage(this.source);
            }
        }
    }
}
