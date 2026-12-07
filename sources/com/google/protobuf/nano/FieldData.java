package com.google.protobuf.nano;

import com.google.protobuf.MessageLite;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* loaded from: classes2.dex */
class FieldData implements Cloneable {
    private Extension<?, ?> cachedExtension;
    private List<UnknownFieldData> unknownFieldData = new ArrayList();
    private Object value;

    /* JADX INFO: Access modifiers changed from: package-private */
    public void addUnknownField(UnknownFieldData unknownField) throws IOException {
        Object valueFrom;
        List<UnknownFieldData> list = this.unknownFieldData;
        if (list != null) {
            list.add(unknownField);
            return;
        }
        Object obj = this.value;
        if (obj instanceof MessageNano) {
            byte[] bArr = unknownField.bytes;
            CodedInputByteBufferNano newInstance = CodedInputByteBufferNano.newInstance(bArr, 0, bArr.length);
            int readInt32 = newInstance.readInt32();
            if (readInt32 != bArr.length - CodedOutputByteBufferNano.computeInt32SizeNoTag(readInt32)) {
                throw InvalidProtocolBufferNanoException.truncatedMessage();
            }
            valueFrom = ((MessageNano) this.value).mergeFrom(newInstance);
        } else if (obj instanceof MessageNano[]) {
            MessageNano[] messageNanoArr = (MessageNano[]) this.cachedExtension.getValueFrom(Collections.singletonList(unknownField));
            MessageNano[] messageNanoArr2 = (MessageNano[]) this.value;
            Object obj2 = (MessageNano[]) Arrays.copyOf(messageNanoArr2, messageNanoArr2.length + messageNanoArr.length);
            System.arraycopy(messageNanoArr, 0, obj2, messageNanoArr2.length, messageNanoArr.length);
            valueFrom = obj2;
        } else if (obj instanceof MessageLite) {
            valueFrom = ((MessageLite) this.value).toBuilder().mergeFrom((MessageLite) this.cachedExtension.getValueFrom(Collections.singletonList(unknownField))).build();
        } else if (obj instanceof MessageLite[]) {
            MessageLite[] messageLiteArr = (MessageLite[]) this.cachedExtension.getValueFrom(Collections.singletonList(unknownField));
            MessageLite[] messageLiteArr2 = (MessageLite[]) this.value;
            Object obj3 = (MessageLite[]) Arrays.copyOf(messageLiteArr2, messageLiteArr2.length + messageLiteArr.length);
            System.arraycopy(messageLiteArr, 0, obj3, messageLiteArr2.length, messageLiteArr.length);
            valueFrom = obj3;
        } else {
            valueFrom = this.cachedExtension.getValueFrom(Collections.singletonList(unknownField));
        }
        setValue((Extension<?, Object>) this.cachedExtension, valueFrom);
    }

    /* JADX WARN: Multi-variable type inference failed */
    <T> void setValue(Extension<?, T> extension, T newValue) {
        this.cachedExtension = extension;
        this.value = newValue;
        this.unknownFieldData = null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int computeSerializedSize() {
        Object obj = this.value;
        if (obj != null) {
            return this.cachedExtension.computeSerializedSize(obj);
        }
        int i = 0;
        for (UnknownFieldData unknownFieldData : this.unknownFieldData) {
            i += unknownFieldData.computeSerializedSize();
        }
        return i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void writeTo(CodedOutputByteBufferNano output) throws IOException {
        Object obj = this.value;
        if (obj != null) {
            this.cachedExtension.writeTo(obj, output);
            return;
        }
        for (UnknownFieldData unknownFieldData : this.unknownFieldData) {
            unknownFieldData.writeTo(output);
        }
    }

    public boolean equals(Object o) {
        List<UnknownFieldData> list;
        if (o == this) {
            return true;
        }
        if (o instanceof FieldData) {
            FieldData fieldData = (FieldData) o;
            if (this.value != null && fieldData.value != null) {
                Extension<?, ?> extension = this.cachedExtension;
                if (extension != fieldData.cachedExtension) {
                    return false;
                }
                if (!extension.clazz.isArray()) {
                    return this.value.equals(fieldData.value);
                }
                Object obj = this.value;
                if (obj instanceof byte[]) {
                    return Arrays.equals((byte[]) obj, (byte[]) fieldData.value);
                }
                if (obj instanceof int[]) {
                    return Arrays.equals((int[]) obj, (int[]) fieldData.value);
                }
                if (obj instanceof long[]) {
                    return Arrays.equals((long[]) obj, (long[]) fieldData.value);
                }
                if (obj instanceof float[]) {
                    return Arrays.equals((float[]) obj, (float[]) fieldData.value);
                }
                if (obj instanceof double[]) {
                    return Arrays.equals((double[]) obj, (double[]) fieldData.value);
                }
                if (obj instanceof boolean[]) {
                    return Arrays.equals((boolean[]) obj, (boolean[]) fieldData.value);
                }
                return Arrays.deepEquals((Object[]) obj, (Object[]) fieldData.value);
            }
            List<UnknownFieldData> list2 = this.unknownFieldData;
            if (list2 != null && (list = fieldData.unknownFieldData) != null) {
                return list2.equals(list);
            }
            try {
                return Arrays.equals(toByteArray(), fieldData.toByteArray());
            } catch (IOException e) {
                throw new IllegalStateException(e);
            }
        }
        return false;
    }

    public int hashCode() {
        try {
            return 527 + Arrays.hashCode(toByteArray());
        } catch (IOException e) {
            throw new IllegalStateException(e);
        }
    }

    private byte[] toByteArray() throws IOException {
        byte[] bArr = new byte[computeSerializedSize()];
        writeTo(CodedOutputByteBufferNano.newInstance(bArr));
        return bArr;
    }

    /* renamed from: clone */
    public final FieldData m13clone() {
        FieldData fieldData = new FieldData();
        try {
            fieldData.cachedExtension = this.cachedExtension;
            if (this.unknownFieldData == null) {
                fieldData.unknownFieldData = null;
            } else {
                fieldData.unknownFieldData.addAll(this.unknownFieldData);
            }
            if (this.value != null) {
                if (this.value instanceof MessageNano) {
                    fieldData.value = ((MessageNano) this.value).mo11clone();
                } else if (this.value instanceof byte[]) {
                    fieldData.value = ((byte[]) this.value).clone();
                } else {
                    int i = 0;
                    if (this.value instanceof byte[][]) {
                        byte[][] bArr = (byte[][]) this.value;
                        byte[][] bArr2 = new byte[bArr.length][];
                        fieldData.value = bArr2;
                        while (i < bArr.length) {
                            bArr2[i] = (byte[]) bArr[i].clone();
                            i++;
                        }
                    } else if (this.value instanceof boolean[]) {
                        fieldData.value = ((boolean[]) this.value).clone();
                    } else if (this.value instanceof int[]) {
                        fieldData.value = ((int[]) this.value).clone();
                    } else if (this.value instanceof long[]) {
                        fieldData.value = ((long[]) this.value).clone();
                    } else if (this.value instanceof float[]) {
                        fieldData.value = ((float[]) this.value).clone();
                    } else if (this.value instanceof double[]) {
                        fieldData.value = ((double[]) this.value).clone();
                    } else if (this.value instanceof MessageNano[]) {
                        MessageNano[] messageNanoArr = (MessageNano[]) this.value;
                        MessageNano[] messageNanoArr2 = new MessageNano[messageNanoArr.length];
                        fieldData.value = messageNanoArr2;
                        while (i < messageNanoArr.length) {
                            messageNanoArr2[i] = messageNanoArr[i].mo11clone();
                            i++;
                        }
                    }
                }
            }
            return fieldData;
        } catch (CloneNotSupportedException e) {
            throw new AssertionError(e);
        }
    }
}
