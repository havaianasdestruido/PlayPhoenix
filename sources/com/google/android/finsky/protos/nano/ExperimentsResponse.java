package com.google.android.finsky.protos.nano;

import com.google.protobuf.nano.CodedInputByteBufferNano;
import com.google.protobuf.nano.CodedOutputByteBufferNano;
import com.google.protobuf.nano.ExtendableMessageNano;
import java.io.IOException;

/* loaded from: classes.dex */
public final class ExperimentsResponse extends ExtendableMessageNano<ExperimentsResponse> {
    public com.google.android.finsky.protos.nano.Targets targets;

    public com.google.protobuf.nano.FieldArray unknownFieldData;

    public int cachedSize;






    public ExperimentsResponse() {
        clear();
    }

    public ExperimentsResponse clear() {
        this.targets = null;
        this.unknownFieldData = null;
        this.cachedSize = -1;
        return this;
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (o instanceof ExperimentsResponse) {
            ExperimentsResponse experimentsResponse = (ExperimentsResponse) o;
            Targets targets = this.targets;
            if (targets == null) {
                if (experimentsResponse.targets != null) {
                    return false;
                }
            } else if (!targets.equals(experimentsResponse.targets)) {
                return false;
            }
            if (this.unknownFieldData == null || this.unknownFieldData.isEmpty()) {
                return experimentsResponse.unknownFieldData == null || experimentsResponse.unknownFieldData.isEmpty();
            }
            return this.unknownFieldData.equals(experimentsResponse.unknownFieldData);
        }
        return false;
    }

    public int hashCode() {
        int hashCode = 527 + getClass().getName().hashCode();
        Targets targets = this.targets;
        int i = 0;
        int hashCode2 = ((hashCode * 31) + (targets == null ? 0 : targets.hashCode())) * 31;
        if (this.unknownFieldData != null && !this.unknownFieldData.isEmpty()) {
            i = this.unknownFieldData.hashCode();
        }
        return hashCode2 + i;
    }

    @Override // com.google.protobuf.nano.ExtendableMessageNano, com.google.protobuf.nano.MessageNano
    public void writeTo(CodedOutputByteBufferNano output) throws IOException {
        Targets targets = this.targets;
        if (targets != null) {
            output.writeMessage(1, targets);
        }
        super.writeTo(output);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.protobuf.nano.ExtendableMessageNano, com.google.protobuf.nano.MessageNano
    public int computeSerializedSize() {
        int computeSerializedSize = super.computeSerializedSize();
        Targets targets = this.targets;
        if (targets != null) {
            return computeSerializedSize + CodedOutputByteBufferNano.computeMessageSize(1, targets);
        }
        return computeSerializedSize;
    }

    @Override // com.google.protobuf.nano.MessageNano
    public ExperimentsResponse mergeFrom(CodedInputByteBufferNano input) throws IOException {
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
                if (this.targets == null) {
                    this.targets = new Targets();
                }
                input.readMessage(this.targets);
            }
        }
    }
}
