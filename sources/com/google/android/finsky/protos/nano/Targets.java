package com.google.android.finsky.protos.nano;

import com.google.protobuf.nano.CodedInputByteBufferNano;
import com.google.protobuf.nano.CodedOutputByteBufferNano;
import com.google.protobuf.nano.ExtendableMessageNano;
import com.google.protobuf.nano.InternalNano;
import com.google.protobuf.nano.WireFormatNano;
import java.io.IOException;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class Targets extends ExtendableMessageNano<Targets> {
    public com.google.protobuf.nano.FieldArray unknownFieldData;

    public int bitField0_;

    public int cachedSize;

    public byte[] signature_;

    public long[] targetId;





    public Targets() {
        clear();
    }

    public Targets clear() {
        this.bitField0_ = 0;
        this.targetId = WireFormatNano.EMPTY_LONG_ARRAY;
        this.signature_ = WireFormatNano.EMPTY_BYTES;
        this.unknownFieldData = null;
        this.cachedSize = -1;
        return this;
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (o instanceof Targets) {
            Targets targets = (Targets) o;
            if (InternalNano.equals(this.targetId, targets.targetId) && (this.bitField0_ & 1) == (targets.bitField0_ & 1) && Arrays.equals(this.signature_, targets.signature_)) {
                if (this.unknownFieldData == null || this.unknownFieldData.isEmpty()) {
                    return targets.unknownFieldData == null || targets.unknownFieldData.isEmpty();
                }
                return this.unknownFieldData.equals(targets.unknownFieldData);
            }
            return false;
        }
        return false;
    }

    public int hashCode() {
        int i;
        int hashCode = (((((527 + getClass().getName().hashCode()) * 31) + InternalNano.hashCode(this.targetId)) * 31) + Arrays.hashCode(this.signature_)) * 31;
        if (this.unknownFieldData == null || this.unknownFieldData.isEmpty()) {
            i = 0;
        } else {
            i = this.unknownFieldData.hashCode();
        }
        return hashCode + i;
    }

    @Override // com.google.protobuf.nano.ExtendableMessageNano, com.google.protobuf.nano.MessageNano
    public void writeTo(CodedOutputByteBufferNano output) throws IOException {
        long[] jArr = this.targetId;
        if (jArr != null && jArr.length > 0) {
            int i = 0;
            while (true) {
                long[] jArr2 = this.targetId;
                if (i >= jArr2.length) {
                    break;
                }
                output.writeInt64(1, jArr2[i]);
                i++;
            }
        }
        if ((this.bitField0_ & 1) != 0) {
            output.writeBytes(2, this.signature_);
        }
        super.writeTo(output);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.protobuf.nano.ExtendableMessageNano, com.google.protobuf.nano.MessageNano
    public int computeSerializedSize() {
        long[] jArr;
        int computeSerializedSize = super.computeSerializedSize();
        long[] jArr2 = this.targetId;
        if (jArr2 != null && jArr2.length > 0) {
            int i = 0;
            int i2 = 0;
            while (true) {
                jArr = this.targetId;
                if (i >= jArr.length) {
                    break;
                }
                i2 += CodedOutputByteBufferNano.computeInt64SizeNoTag(jArr[i]);
                i++;
            }
            computeSerializedSize = computeSerializedSize + i2 + (jArr.length * 1);
        }
        if ((this.bitField0_ & 1) != 0) {
            return computeSerializedSize + CodedOutputByteBufferNano.computeBytesSize(2, this.signature_);
        }
        return computeSerializedSize;
    }

    @Override // com.google.protobuf.nano.MessageNano
    public Targets mergeFrom(CodedInputByteBufferNano input) throws IOException {
        while (true) {
            int readTag = input.readTag();
            if (readTag == 0) {
                return this;
            }
            if (readTag == 8) {
                int repeatedFieldArrayLength = WireFormatNano.getRepeatedFieldArrayLength(input, 8);
                long[] jArr = this.targetId;
                int length = jArr == null ? 0 : jArr.length;
                int i = repeatedFieldArrayLength + length;
                long[] jArr2 = new long[i];
                if (length != 0) {
                    System.arraycopy(this.targetId, 0, jArr2, 0, length);
                }
                while (length < i - 1) {
                    jArr2[length] = input.readInt64();
                    input.readTag();
                    length++;
                }
                jArr2[length] = input.readInt64();
                this.targetId = jArr2;
            } else if (readTag == 10) {
                int pushLimit = input.pushLimit(input.readRawVarint32());
                int position = input.getPosition();
                int i2 = 0;
                while (input.getBytesUntilLimit() > 0) {
                    input.readInt64();
                    i2++;
                }
                input.rewindToPosition(position);
                long[] jArr3 = this.targetId;
                int length2 = jArr3 == null ? 0 : jArr3.length;
                int i3 = i2 + length2;
                long[] jArr4 = new long[i3];
                if (length2 != 0) {
                    System.arraycopy(this.targetId, 0, jArr4, 0, length2);
                }
                while (length2 < i3) {
                    jArr4[length2] = input.readInt64();
                    length2++;
                }
                this.targetId = jArr4;
                input.popLimit(pushLimit);
            } else if (readTag != 18) {
                if (!super.storeUnknownField(input, readTag)) {
                    return this;
                }
            } else {
                this.signature_ = input.readBytes();
                this.bitField0_ |= 1;
            }
        }
    }
}
