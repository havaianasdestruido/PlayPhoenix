package com.google.protobuf.nano;

import com.google.protobuf.CodedOutputStream;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.MessageLite;
import com.google.protobuf.nano.ExtendableMessageNano;
import java.io.IOException;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes2.dex */
public class Extension<M extends ExtendableMessageNano<M>, T> {




    public boolean repeated;

    public int tag;

    public int type;



    public Class<T> clazz;

    protected final GeneratedMessageLite<?, ?> defaultInstance;

    public boolean equals(Object other) {
        this.defaultInstance = null;
        if (this == other) {
            return true;
        }
        if (other instanceof Extension) {
            Extension extension = (Extension) other;
            return this.type == extension.type && this.clazz == extension.clazz && this.tag == extension.tag && this.repeated == extension.repeated;
        }
        return false;
    }

    public int hashCode() {
        return ((((((1147 + this.type) * 31) + this.clazz.hashCode()) * 31) + this.tag) * 31) + (this.repeated ? 1 : 0);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final T getValueFrom(List<UnknownFieldData> unknownFields) {
        if (unknownFields == null) {
            return null;
        }
        return this.repeated ? getRepeatedValueFrom(unknownFields) : getSingularValueFrom(unknownFields);
    }

    private T getRepeatedValueFrom(List<UnknownFieldData> unknownFields) {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < unknownFields.size(); i++) {
            UnknownFieldData unknownFieldData = unknownFields.get(i);
            if (unknownFieldData.bytes.length != 0) {
                readDataInto(unknownFieldData, arrayList);
            }
        }
        int size = arrayList.size();
        if (size == 0) {
            return null;
        }
        Class<T> cls = this.clazz;
        T cast = cls.cast(Array.newInstance(cls.getComponentType(), size));
        for (int i2 = 0; i2 < size; i2++) {
            Array.set(cast, i2, arrayList.get(i2));
        }
        return cast;
    }

    private T getSingularValueFrom(List<UnknownFieldData> unknownFields) {
        if (unknownFields.isEmpty()) {
            return null;
        }
        return this.clazz.cast(readData(CodedInputByteBufferNano.newInstance(unknownFields.get(unknownFields.size() - 1).bytes)));
    }

    protected Object readData(CodedInputByteBufferNano input) {
        Class componentType = this.repeated ? this.clazz.getComponentType() : this.clazz;
        try {
            int i = this.type;
            if (i == 10) {
                if (this.defaultInstance != null) {
                    return input.readGroupLite(this.defaultInstance.getParserForType(), WireFormatNano.getTagFieldNumber(this.tag));
                }
                MessageNano messageNano = (MessageNano) componentType.newInstance();
                input.readGroup(messageNano, WireFormatNano.getTagFieldNumber(this.tag));
                return messageNano;
            } else if (i == 11) {
                if (this.defaultInstance != null) {
                    return input.readMessageLite(this.defaultInstance.getParserForType());
                }
                MessageNano messageNano2 = (MessageNano) componentType.newInstance();
                input.readMessage(messageNano2);
                return messageNano2;
            } else {
                int i2 = this.type;
                StringBuilder sb = new StringBuilder(24);
                sb.append("Unknown type ");
                sb.append(i2);
                throw new IllegalArgumentException(sb.toString());
            }
        } catch (IOException e) {
            throw new IllegalArgumentException("Error reading extension field", e);
        } catch (IllegalAccessException e2) {
            String valueOf = String.valueOf(componentType);
            StringBuilder sb2 = new StringBuilder(String.valueOf(valueOf).length() + 33);
            sb2.append("Error creating instance of class ");
            sb2.append(valueOf);
            throw new IllegalArgumentException(sb2.toString(), e2);
        } catch (InstantiationException e3) {
            String valueOf2 = String.valueOf(componentType);
            StringBuilder sb3 = new StringBuilder(String.valueOf(valueOf2).length() + 33);
            sb3.append("Error creating instance of class ");
            sb3.append(valueOf2);
            throw new IllegalArgumentException(sb3.toString(), e3);
        }
    }

    protected void readDataInto(UnknownFieldData data, List<Object> resultList) {
        resultList.add(readData(CodedInputByteBufferNano.newInstance(data.bytes)));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void writeTo(Object value, CodedOutputByteBufferNano output) throws IOException {
        if (this.repeated) {
            writeRepeatedData(value, output);
        } else {
            writeSingularData(value, output);
        }
    }

    protected void writeSingularData(Object value, CodedOutputByteBufferNano out) {
        try {
            out.writeRawVarint32(this.tag);
            int i = this.type;
            if (i == 10) {
                int tagFieldNumber = WireFormatNano.getTagFieldNumber(this.tag);
                if (this.defaultInstance == null) {
                    out.writeGroupNoTag((MessageNano) value);
                } else {
                    out.writeGroupNoTag((MessageLite) value);
                }
                out.writeTag(tagFieldNumber, 4);
            } else if (i == 11) {
                if (this.defaultInstance == null) {
                    out.writeMessageNoTag((MessageNano) value);
                } else {
                    out.writeMessageNoTag((MessageLite) value);
                }
            } else {
                int i2 = this.type;
                StringBuilder sb = new StringBuilder(24);
                sb.append("Unknown type ");
                sb.append(i2);
                throw new IllegalArgumentException(sb.toString());
            }
        } catch (IOException e) {
            throw new IllegalStateException(e);
        }
    }

    protected void writeRepeatedData(Object array, CodedOutputByteBufferNano output) {
        int length = Array.getLength(array);
        for (int i = 0; i < length; i++) {
            Object obj = Array.get(array, i);
            if (obj != null) {
                writeSingularData(obj, output);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int computeSerializedSize(Object value) {
        if (this.repeated) {
            return computeRepeatedSerializedSize(value);
        }
        return computeSingularSerializedSize(value);
    }

    protected int computeRepeatedSerializedSize(Object array) {
        int length = Array.getLength(array);
        int i = 0;
        for (int i2 = 0; i2 < length; i2++) {
            Object obj = Array.get(array, i2);
            if (obj != null) {
                i += computeSingularSerializedSize(obj);
            }
        }
        return i;
    }

    protected int computeSingularSerializedSize(Object value) {
        int tagFieldNumber = WireFormatNano.getTagFieldNumber(this.tag);
        int i = this.type;
        if (i == 10) {
            if (this.defaultInstance == null) {
                return CodedOutputByteBufferNano.computeGroupSize(tagFieldNumber, (MessageNano) value);
            }
            return CodedOutputStream.computeGroupSize(tagFieldNumber, (MessageLite) value);
        } else if (i == 11) {
            if (this.defaultInstance == null) {
                return CodedOutputByteBufferNano.computeMessageSize(tagFieldNumber, (MessageNano) value);
            }
            return CodedOutputStream.computeMessageSize(tagFieldNumber, (MessageLite) value);
        } else {
            int i2 = this.type;
            StringBuilder sb = new StringBuilder(24);
            sb.append("Unknown type ");
            sb.append(i2);
            throw new IllegalArgumentException(sb.toString());
        }
    }
}
