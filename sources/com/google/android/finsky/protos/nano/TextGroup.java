package com.google.android.finsky.protos.nano;

import com.google.protobuf.nano.CodedInputByteBufferNano;
import com.google.protobuf.nano.CodedOutputByteBufferNano;
import com.google.protobuf.nano.ExtendableMessageNano;
import com.google.protobuf.nano.InternalNano;
import com.google.protobuf.nano.WireFormatNano;
import java.io.IOException;

/* loaded from: classes.dex */
public final class TextGroup extends ExtendableMessageNano<TextGroup> {
    public com.google.android.finsky.protos.nano.TextFragment[] textFragment;

    public com.google.protobuf.nano.FieldArray unknownFieldData;

    public int cachedSize;






    public TextGroup() {
        clear();
    }

    public TextGroup clear() {
        this.textFragment = TextFragment.emptyArray();
        this.unknownFieldData = null;
        this.cachedSize = -1;
        return this;
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (o instanceof TextGroup) {
            TextGroup textGroup = (TextGroup) o;
            if (InternalNano.equals(this.textFragment, textGroup.textFragment)) {
                if (this.unknownFieldData == null || this.unknownFieldData.isEmpty()) {
                    return textGroup.unknownFieldData == null || textGroup.unknownFieldData.isEmpty();
                }
                return this.unknownFieldData.equals(textGroup.unknownFieldData);
            }
            return false;
        }
        return false;
    }

    public int hashCode() {
        int i;
        int hashCode = (((527 + getClass().getName().hashCode()) * 31) + InternalNano.hashCode(this.textFragment)) * 31;
        if (this.unknownFieldData == null || this.unknownFieldData.isEmpty()) {
            i = 0;
        } else {
            i = this.unknownFieldData.hashCode();
        }
        return hashCode + i;
    }

    @Override // com.google.protobuf.nano.ExtendableMessageNano, com.google.protobuf.nano.MessageNano
    public void writeTo(CodedOutputByteBufferNano output) throws IOException {
        TextFragment[] textFragmentArr = this.textFragment;
        if (textFragmentArr != null && textFragmentArr.length > 0) {
            int i = 0;
            while (true) {
                TextFragment[] textFragmentArr2 = this.textFragment;
                if (i >= textFragmentArr2.length) {
                    break;
                }
                TextFragment textFragment = textFragmentArr2[i];
                if (textFragment != null) {
                    output.writeMessage(1, textFragment);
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
        TextFragment[] textFragmentArr = this.textFragment;
        if (textFragmentArr != null && textFragmentArr.length > 0) {
            int i = 0;
            while (true) {
                TextFragment[] textFragmentArr2 = this.textFragment;
                if (i >= textFragmentArr2.length) {
                    break;
                }
                TextFragment textFragment = textFragmentArr2[i];
                if (textFragment != null) {
                    computeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(1, textFragment);
                }
                i++;
            }
        }
        return computeSerializedSize;
    }

    @Override // com.google.protobuf.nano.MessageNano
    public TextGroup mergeFrom(CodedInputByteBufferNano input) throws IOException {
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
                int repeatedFieldArrayLength = WireFormatNano.getRepeatedFieldArrayLength(input, 10);
                TextFragment[] textFragmentArr = this.textFragment;
                int length = textFragmentArr == null ? 0 : textFragmentArr.length;
                int i = repeatedFieldArrayLength + length;
                TextFragment[] textFragmentArr2 = new TextFragment[i];
                if (length != 0) {
                    System.arraycopy(this.textFragment, 0, textFragmentArr2, 0, length);
                }
                while (length < i - 1) {
                    textFragmentArr2[length] = new TextFragment();
                    input.readMessage(textFragmentArr2[length]);
                    input.readTag();
                    length++;
                }
                textFragmentArr2[length] = new TextFragment();
                input.readMessage(textFragmentArr2[length]);
                this.textFragment = textFragmentArr2;
            }
        }
    }
}
