package com.google.android.finsky.protos.nano;

import com.google.protobuf.nano.CodedInputByteBufferNano;
import com.google.protobuf.nano.CodedOutputByteBufferNano;
import com.google.protobuf.nano.ExtendableMessageNano;
import com.google.protobuf.nano.InternalNano;
import com.google.protobuf.nano.WireFormatNano;
import java.io.IOException;

/* loaded from: classes.dex */
public final class SearchTextMessageContainer extends ExtendableMessageNano<SearchTextMessageContainer> {
    public com.google.android.finsky.protos.nano.TextLine[] textLine;

    public com.google.protobuf.nano.FieldArray unknownFieldData;

    public int cachedSize;






    public SearchTextMessageContainer() {
        clear();
    }

    public SearchTextMessageContainer clear() {
        this.textLine = TextLine.emptyArray();
        this.unknownFieldData = null;
        this.cachedSize = -1;
        return this;
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (o instanceof SearchTextMessageContainer) {
            SearchTextMessageContainer searchTextMessageContainer = (SearchTextMessageContainer) o;
            if (InternalNano.equals(this.textLine, searchTextMessageContainer.textLine)) {
                if (this.unknownFieldData == null || this.unknownFieldData.isEmpty()) {
                    return searchTextMessageContainer.unknownFieldData == null || searchTextMessageContainer.unknownFieldData.isEmpty();
                }
                return this.unknownFieldData.equals(searchTextMessageContainer.unknownFieldData);
            }
            return false;
        }
        return false;
    }

    public int hashCode() {
        int i;
        int hashCode = (((527 + getClass().getName().hashCode()) * 31) + InternalNano.hashCode(this.textLine)) * 31;
        if (this.unknownFieldData == null || this.unknownFieldData.isEmpty()) {
            i = 0;
        } else {
            i = this.unknownFieldData.hashCode();
        }
        return hashCode + i;
    }

    @Override // com.google.protobuf.nano.ExtendableMessageNano, com.google.protobuf.nano.MessageNano
    public void writeTo(CodedOutputByteBufferNano output) throws IOException {
        TextLine[] textLineArr = this.textLine;
        if (textLineArr != null && textLineArr.length > 0) {
            int i = 0;
            while (true) {
                TextLine[] textLineArr2 = this.textLine;
                if (i >= textLineArr2.length) {
                    break;
                }
                TextLine textLine = textLineArr2[i];
                if (textLine != null) {
                    output.writeMessage(1, textLine);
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
        TextLine[] textLineArr = this.textLine;
        if (textLineArr != null && textLineArr.length > 0) {
            int i = 0;
            while (true) {
                TextLine[] textLineArr2 = this.textLine;
                if (i >= textLineArr2.length) {
                    break;
                }
                TextLine textLine = textLineArr2[i];
                if (textLine != null) {
                    computeSerializedSize += CodedOutputByteBufferNano.computeMessageSize(1, textLine);
                }
                i++;
            }
        }
        return computeSerializedSize;
    }

    @Override // com.google.protobuf.nano.MessageNano
    public SearchTextMessageContainer mergeFrom(CodedInputByteBufferNano input) throws IOException {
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
                TextLine[] textLineArr = this.textLine;
                int length = textLineArr == null ? 0 : textLineArr.length;
                int i = repeatedFieldArrayLength + length;
                TextLine[] textLineArr2 = new TextLine[i];
                if (length != 0) {
                    System.arraycopy(this.textLine, 0, textLineArr2, 0, length);
                }
                while (length < i - 1) {
                    textLineArr2[length] = new TextLine();
                    input.readMessage(textLineArr2[length]);
                    input.readTag();
                    length++;
                }
                textLineArr2[length] = new TextLine();
                input.readMessage(textLineArr2[length]);
                this.textLine = textLineArr2;
            }
        }
    }
}
