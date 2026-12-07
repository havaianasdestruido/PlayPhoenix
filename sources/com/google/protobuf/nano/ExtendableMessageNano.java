package com.google.protobuf.nano;

import com.google.protobuf.nano.ExtendableMessageNano;
import java.io.IOException;

/* loaded from: classes.dex */
public abstract class ExtendableMessageNano<M extends ExtendableMessageNano<M>> extends MessageNano {
    public com.google.protobuf.nano.FieldArray unknownFieldData;





    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.protobuf.nano.MessageNano
    public int computeSerializedSize() {
        if (this.unknownFieldData == null) {
            return 0;
        }
        int i = 0;
        for (int i2 = 0; i2 < this.unknownFieldData.size(); i2++) {
            i += this.unknownFieldData.dataAt(i2).computeSerializedSize();
        }
        return i;
    }

    @Override // com.google.protobuf.nano.MessageNano
    public void writeTo(CodedOutputByteBufferNano output) throws IOException {
        if (this.unknownFieldData == null) {
            return;
        }
        for (int i = 0; i < this.unknownFieldData.size(); i++) {
            this.unknownFieldData.dataAt(i).writeTo(output);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final boolean storeUnknownField(CodedInputByteBufferNano input, int tag) throws IOException {
        int position = input.getPosition();
        if (!input.skipField(tag)) {
            return false;
        }
        storeUnknownFieldData(WireFormatNano.getTagFieldNumber(tag), new UnknownFieldData(tag, input.getData(position, input.getPosition() - position)));
        return true;
    }

    private void storeUnknownFieldData(int fieldNumber, UnknownFieldData unknownField) throws IOException {
        FieldData fieldData;
        FieldArray fieldArray = this.unknownFieldData;
        if (fieldArray == null) {
            this.unknownFieldData = new FieldArray();
            fieldData = null;
        } else {
            fieldData = fieldArray.get(fieldNumber);
        }
        if (fieldData == null) {
            fieldData = new FieldData();
            this.unknownFieldData.put(fieldNumber, fieldData);
        }
        fieldData.addUnknownField(unknownField);
    }

    @Override // com.google.protobuf.nano.MessageNano
    /* renamed from: clone */
    public M mo11clone() throws CloneNotSupportedException {
        M m = (M) super.mo11clone();
        InternalNano.cloneUnknownFieldData(this, m);
        return m;
    }
}
