package com.google.protobuf;

import com.google.protobuf.MapEntryLite;
import com.google.protobuf.WireFormat;
import com.google.protobuf.Writer;
import java.io.IOException;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes2.dex */
public final class CodedOutputStreamWriter implements Writer {
    private final CodedOutputStream output;

    public static CodedOutputStreamWriter forCodedOutput(CodedOutputStream output) {
        if (output.wrapper != null) {
            return output.wrapper;
        }
        return new CodedOutputStreamWriter(output);
    }

    private CodedOutputStreamWriter(CodedOutputStream output) {
        CodedOutputStream codedOutputStream = (CodedOutputStream) Internal.checkNotNull(output, "output");
        this.output = codedOutputStream;
        codedOutputStream.wrapper = this;
    }

    @Override // com.google.protobuf.Writer
    public Writer.FieldOrder fieldOrder() {
        return Writer.FieldOrder.ASCENDING;
    }

    @Override // com.google.protobuf.Writer
    public void writeSFixed32(int fieldNumber, int value) throws IOException {
        this.output.writeSFixed32(fieldNumber, value);
    }

    @Override // com.google.protobuf.Writer
    public void writeInt64(int fieldNumber, long value) throws IOException {
        this.output.writeInt64(fieldNumber, value);
    }

    @Override // com.google.protobuf.Writer
    public void writeSFixed64(int fieldNumber, long value) throws IOException {
        this.output.writeSFixed64(fieldNumber, value);
    }

    @Override // com.google.protobuf.Writer
    public void writeFloat(int fieldNumber, float value) throws IOException {
        this.output.writeFloat(fieldNumber, value);
    }

    @Override // com.google.protobuf.Writer
    public void writeDouble(int fieldNumber, double value) throws IOException {
        this.output.writeDouble(fieldNumber, value);
    }

    @Override // com.google.protobuf.Writer
    public void writeEnum(int fieldNumber, int value) throws IOException {
        this.output.writeEnum(fieldNumber, value);
    }

    @Override // com.google.protobuf.Writer
    public void writeUInt64(int fieldNumber, long value) throws IOException {
        this.output.writeUInt64(fieldNumber, value);
    }

    @Override // com.google.protobuf.Writer
    public void writeInt32(int fieldNumber, int value) throws IOException {
        this.output.writeInt32(fieldNumber, value);
    }

    @Override // com.google.protobuf.Writer
    public void writeFixed64(int fieldNumber, long value) throws IOException {
        this.output.writeFixed64(fieldNumber, value);
    }

    @Override // com.google.protobuf.Writer
    public void writeFixed32(int fieldNumber, int value) throws IOException {
        this.output.writeFixed32(fieldNumber, value);
    }

    @Override // com.google.protobuf.Writer
    public void writeBool(int fieldNumber, boolean value) throws IOException {
        this.output.writeBool(fieldNumber, value);
    }

    @Override // com.google.protobuf.Writer
    public void writeString(int fieldNumber, String value) throws IOException {
        this.output.writeString(fieldNumber, value);
    }

    @Override // com.google.protobuf.Writer
    public void writeBytes(int fieldNumber, ByteString value) throws IOException {
        this.output.writeBytes(fieldNumber, value);
    }

    @Override // com.google.protobuf.Writer
    public void writeUInt32(int fieldNumber, int value) throws IOException {
        this.output.writeUInt32(fieldNumber, value);
    }

    @Override // com.google.protobuf.Writer
    public void writeSInt32(int fieldNumber, int value) throws IOException {
        this.output.writeSInt32(fieldNumber, value);
    }

    @Override // com.google.protobuf.Writer
    public void writeSInt64(int fieldNumber, long value) throws IOException {
        this.output.writeSInt64(fieldNumber, value);
    }

    @Override // com.google.protobuf.Writer
    public void writeMessage(int fieldNumber, Object value, Schema schema) throws IOException {
        this.output.writeMessage(fieldNumber, (MessageLite) value, schema);
    }

    @Override // com.google.protobuf.Writer
    public void writeGroup(int fieldNumber, Object value, Schema schema) throws IOException {
        this.output.writeGroup(fieldNumber, (MessageLite) value, schema);
    }

    @Override // com.google.protobuf.Writer
    public void writeStartGroup(int fieldNumber) throws IOException {
        this.output.writeTag(fieldNumber, 3);
    }

    @Override // com.google.protobuf.Writer
    public void writeEndGroup(int fieldNumber) throws IOException {
        this.output.writeTag(fieldNumber, 4);
    }

    @Override // com.google.protobuf.Writer
    public final void writeMessageSetItem(int fieldNumber, Object value) throws IOException {
        if (value instanceof ByteString) {
            this.output.writeRawMessageSetExtension(fieldNumber, (ByteString) value);
        } else {
            this.output.writeMessageSetExtension(fieldNumber, (MessageLite) value);
        }
    }

    @Override // com.google.protobuf.Writer
    public void writeInt32List(int fieldNumber, List<Integer> value, boolean packed) throws IOException {
        int i = 0;
        if (packed) {
            this.output.writeTag(fieldNumber, 2);
            int i2 = 0;
            for (int i3 = 0; i3 < value.size(); i3++) {
                i2 += CodedOutputStream.computeInt32SizeNoTag(value.get(i3).intValue());
            }
            this.output.writeUInt32NoTag(i2);
            while (i < value.size()) {
                this.output.writeInt32NoTag(value.get(i).intValue());
                i++;
            }
            return;
        }
        while (i < value.size()) {
            this.output.writeInt32(fieldNumber, value.get(i).intValue());
            i++;
        }
    }

    @Override // com.google.protobuf.Writer
    public void writeFixed32List(int fieldNumber, List<Integer> value, boolean packed) throws IOException {
        int i = 0;
        if (packed) {
            this.output.writeTag(fieldNumber, 2);
            int i2 = 0;
            for (int i3 = 0; i3 < value.size(); i3++) {
                i2 += CodedOutputStream.computeFixed32SizeNoTag(value.get(i3).intValue());
            }
            this.output.writeUInt32NoTag(i2);
            while (i < value.size()) {
                this.output.writeFixed32NoTag(value.get(i).intValue());
                i++;
            }
            return;
        }
        while (i < value.size()) {
            this.output.writeFixed32(fieldNumber, value.get(i).intValue());
            i++;
        }
    }

    @Override // com.google.protobuf.Writer
    public void writeInt64List(int fieldNumber, List<Long> value, boolean packed) throws IOException {
        int i = 0;
        if (packed) {
            this.output.writeTag(fieldNumber, 2);
            int i2 = 0;
            for (int i3 = 0; i3 < value.size(); i3++) {
                i2 += CodedOutputStream.computeInt64SizeNoTag(value.get(i3).longValue());
            }
            this.output.writeUInt32NoTag(i2);
            while (i < value.size()) {
                this.output.writeInt64NoTag(value.get(i).longValue());
                i++;
            }
            return;
        }
        while (i < value.size()) {
            this.output.writeInt64(fieldNumber, value.get(i).longValue());
            i++;
        }
    }

    @Override // com.google.protobuf.Writer
    public void writeUInt64List(int fieldNumber, List<Long> value, boolean packed) throws IOException {
        int i = 0;
        if (packed) {
            this.output.writeTag(fieldNumber, 2);
            int i2 = 0;
            for (int i3 = 0; i3 < value.size(); i3++) {
                i2 += CodedOutputStream.computeUInt64SizeNoTag(value.get(i3).longValue());
            }
            this.output.writeUInt32NoTag(i2);
            while (i < value.size()) {
                this.output.writeUInt64NoTag(value.get(i).longValue());
                i++;
            }
            return;
        }
        while (i < value.size()) {
            this.output.writeUInt64(fieldNumber, value.get(i).longValue());
            i++;
        }
    }

    @Override // com.google.protobuf.Writer
    public void writeFixed64List(int fieldNumber, List<Long> value, boolean packed) throws IOException {
        int i = 0;
        if (packed) {
            this.output.writeTag(fieldNumber, 2);
            int i2 = 0;
            for (int i3 = 0; i3 < value.size(); i3++) {
                i2 += CodedOutputStream.computeFixed64SizeNoTag(value.get(i3).longValue());
            }
            this.output.writeUInt32NoTag(i2);
            while (i < value.size()) {
                this.output.writeFixed64NoTag(value.get(i).longValue());
                i++;
            }
            return;
        }
        while (i < value.size()) {
            this.output.writeFixed64(fieldNumber, value.get(i).longValue());
            i++;
        }
    }

    @Override // com.google.protobuf.Writer
    public void writeFloatList(int fieldNumber, List<Float> value, boolean packed) throws IOException {
        int i = 0;
        if (packed) {
            this.output.writeTag(fieldNumber, 2);
            int i2 = 0;
            for (int i3 = 0; i3 < value.size(); i3++) {
                i2 += CodedOutputStream.computeFloatSizeNoTag(value.get(i3).floatValue());
            }
            this.output.writeUInt32NoTag(i2);
            while (i < value.size()) {
                this.output.writeFloatNoTag(value.get(i).floatValue());
                i++;
            }
            return;
        }
        while (i < value.size()) {
            this.output.writeFloat(fieldNumber, value.get(i).floatValue());
            i++;
        }
    }

    @Override // com.google.protobuf.Writer
    public void writeDoubleList(int fieldNumber, List<Double> value, boolean packed) throws IOException {
        int i = 0;
        if (packed) {
            this.output.writeTag(fieldNumber, 2);
            int i2 = 0;
            for (int i3 = 0; i3 < value.size(); i3++) {
                i2 += CodedOutputStream.computeDoubleSizeNoTag(value.get(i3).doubleValue());
            }
            this.output.writeUInt32NoTag(i2);
            while (i < value.size()) {
                this.output.writeDoubleNoTag(value.get(i).doubleValue());
                i++;
            }
            return;
        }
        while (i < value.size()) {
            this.output.writeDouble(fieldNumber, value.get(i).doubleValue());
            i++;
        }
    }

    @Override // com.google.protobuf.Writer
    public void writeEnumList(int fieldNumber, List<Integer> value, boolean packed) throws IOException {
        int i = 0;
        if (packed) {
            this.output.writeTag(fieldNumber, 2);
            int i2 = 0;
            for (int i3 = 0; i3 < value.size(); i3++) {
                i2 += CodedOutputStream.computeEnumSizeNoTag(value.get(i3).intValue());
            }
            this.output.writeUInt32NoTag(i2);
            while (i < value.size()) {
                this.output.writeEnumNoTag(value.get(i).intValue());
                i++;
            }
            return;
        }
        while (i < value.size()) {
            this.output.writeEnum(fieldNumber, value.get(i).intValue());
            i++;
        }
    }

    @Override // com.google.protobuf.Writer
    public void writeBoolList(int fieldNumber, List<Boolean> value, boolean packed) throws IOException {
        int i = 0;
        if (packed) {
            this.output.writeTag(fieldNumber, 2);
            int i2 = 0;
            for (int i3 = 0; i3 < value.size(); i3++) {
                i2 += CodedOutputStream.computeBoolSizeNoTag(value.get(i3).booleanValue());
            }
            this.output.writeUInt32NoTag(i2);
            while (i < value.size()) {
                this.output.writeBoolNoTag(value.get(i).booleanValue());
                i++;
            }
            return;
        }
        while (i < value.size()) {
            this.output.writeBool(fieldNumber, value.get(i).booleanValue());
            i++;
        }
    }

    @Override // com.google.protobuf.Writer
    public void writeStringList(int fieldNumber, List<String> value) throws IOException {
        int i = 0;
        if (value instanceof LazyStringList) {
            LazyStringList lazyStringList = (LazyStringList) value;
            while (i < value.size()) {
                writeLazyString(fieldNumber, lazyStringList.getRaw(i));
                i++;
            }
            return;
        }
        while (i < value.size()) {
            this.output.writeString(fieldNumber, value.get(i));
            i++;
        }
    }

    private void writeLazyString(int fieldNumber, Object value) throws IOException {
        if (value instanceof String) {
            this.output.writeString(fieldNumber, (String) value);
        } else {
            this.output.writeBytes(fieldNumber, (ByteString) value);
        }
    }

    @Override // com.google.protobuf.Writer
    public void writeBytesList(int fieldNumber, List<ByteString> value) throws IOException {
        for (int i = 0; i < value.size(); i++) {
            this.output.writeBytes(fieldNumber, value.get(i));
        }
    }

    @Override // com.google.protobuf.Writer
    public void writeUInt32List(int fieldNumber, List<Integer> value, boolean packed) throws IOException {
        int i = 0;
        if (packed) {
            this.output.writeTag(fieldNumber, 2);
            int i2 = 0;
            for (int i3 = 0; i3 < value.size(); i3++) {
                i2 += CodedOutputStream.computeUInt32SizeNoTag(value.get(i3).intValue());
            }
            this.output.writeUInt32NoTag(i2);
            while (i < value.size()) {
                this.output.writeUInt32NoTag(value.get(i).intValue());
                i++;
            }
            return;
        }
        while (i < value.size()) {
            this.output.writeUInt32(fieldNumber, value.get(i).intValue());
            i++;
        }
    }

    @Override // com.google.protobuf.Writer
    public void writeSFixed32List(int fieldNumber, List<Integer> value, boolean packed) throws IOException {
        int i = 0;
        if (packed) {
            this.output.writeTag(fieldNumber, 2);
            int i2 = 0;
            for (int i3 = 0; i3 < value.size(); i3++) {
                i2 += CodedOutputStream.computeSFixed32SizeNoTag(value.get(i3).intValue());
            }
            this.output.writeUInt32NoTag(i2);
            while (i < value.size()) {
                this.output.writeSFixed32NoTag(value.get(i).intValue());
                i++;
            }
            return;
        }
        while (i < value.size()) {
            this.output.writeSFixed32(fieldNumber, value.get(i).intValue());
            i++;
        }
    }

    @Override // com.google.protobuf.Writer
    public void writeSFixed64List(int fieldNumber, List<Long> value, boolean packed) throws IOException {
        int i = 0;
        if (packed) {
            this.output.writeTag(fieldNumber, 2);
            int i2 = 0;
            for (int i3 = 0; i3 < value.size(); i3++) {
                i2 += CodedOutputStream.computeSFixed64SizeNoTag(value.get(i3).longValue());
            }
            this.output.writeUInt32NoTag(i2);
            while (i < value.size()) {
                this.output.writeSFixed64NoTag(value.get(i).longValue());
                i++;
            }
            return;
        }
        while (i < value.size()) {
            this.output.writeSFixed64(fieldNumber, value.get(i).longValue());
            i++;
        }
    }

    @Override // com.google.protobuf.Writer
    public void writeSInt32List(int fieldNumber, List<Integer> value, boolean packed) throws IOException {
        int i = 0;
        if (packed) {
            this.output.writeTag(fieldNumber, 2);
            int i2 = 0;
            for (int i3 = 0; i3 < value.size(); i3++) {
                i2 += CodedOutputStream.computeSInt32SizeNoTag(value.get(i3).intValue());
            }
            this.output.writeUInt32NoTag(i2);
            while (i < value.size()) {
                this.output.writeSInt32NoTag(value.get(i).intValue());
                i++;
            }
            return;
        }
        while (i < value.size()) {
            this.output.writeSInt32(fieldNumber, value.get(i).intValue());
            i++;
        }
    }

    @Override // com.google.protobuf.Writer
    public void writeSInt64List(int fieldNumber, List<Long> value, boolean packed) throws IOException {
        int i = 0;
        if (packed) {
            this.output.writeTag(fieldNumber, 2);
            int i2 = 0;
            for (int i3 = 0; i3 < value.size(); i3++) {
                i2 += CodedOutputStream.computeSInt64SizeNoTag(value.get(i3).longValue());
            }
            this.output.writeUInt32NoTag(i2);
            while (i < value.size()) {
                this.output.writeSInt64NoTag(value.get(i).longValue());
                i++;
            }
            return;
        }
        while (i < value.size()) {
            this.output.writeSInt64(fieldNumber, value.get(i).longValue());
            i++;
        }
    }

    @Override // com.google.protobuf.Writer
    public void writeMessageList(int fieldNumber, List<?> value, Schema schema) throws IOException {
        for (int i = 0; i < value.size(); i++) {
            writeMessage(fieldNumber, value.get(i), schema);
        }
    }

    @Override // com.google.protobuf.Writer
    public void writeGroupList(int fieldNumber, List<?> value, Schema schema) throws IOException {
        for (int i = 0; i < value.size(); i++) {
            writeGroup(fieldNumber, value.get(i), schema);
        }
    }

    @Override // com.google.protobuf.Writer
    public <K, V> void writeMap(int fieldNumber, MapEntryLite.Metadata<K, V> metadata, Map<K, V> map) throws IOException {
        if (this.output.isSerializationDeterministic()) {
            writeDeterministicMap(fieldNumber, metadata, map);
            return;
        }
        for (Map.Entry<K, V> entry : map.entrySet()) {
            this.output.writeTag(fieldNumber, 2);
            this.output.writeUInt32NoTag(MapEntryLite.computeSerializedSize(metadata, entry.getKey(), entry.getValue()));
            MapEntryLite.writeTo(this.output, metadata, entry.getKey(), entry.getValue());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.protobuf.CodedOutputStreamWriter$1  reason: invalid class name */
    /* loaded from: classes2.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$google$protobuf$WireFormat$FieldType;

        static {
            int[] iArr = new int[WireFormat.FieldType.values().length];
            $SwitchMap$com$google$protobuf$WireFormat$FieldType = iArr;
            try {
                iArr[WireFormat.FieldType.BOOL.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.FIXED32.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.INT32.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.SFIXED32.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.SINT32.ordinal()] = 5;
            } catch (NoSuchFieldError e5) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.UINT32.ordinal()] = 6;
            } catch (NoSuchFieldError e6) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.FIXED64.ordinal()] = 7;
            } catch (NoSuchFieldError e7) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.INT64.ordinal()] = 8;
            } catch (NoSuchFieldError e8) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.SFIXED64.ordinal()] = 9;
            } catch (NoSuchFieldError e9) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.SINT64.ordinal()] = 10;
            } catch (NoSuchFieldError e10) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.UINT64.ordinal()] = 11;
            } catch (NoSuchFieldError e11) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.STRING.ordinal()] = 12;
            } catch (NoSuchFieldError e12) {
            }
        }
    }

    private <K, V> void writeDeterministicMap(int fieldNumber, MapEntryLite.Metadata<K, V> metadata, Map<K, V> map) throws IOException {
        switch (AnonymousClass1.$SwitchMap$com$google$protobuf$WireFormat$FieldType[metadata.keyType.ordinal()]) {
            case 1:
                V v = map.get(Boolean.FALSE);
                if (v != null) {
                    writeDeterministicBooleanMapEntry(fieldNumber, false, v, (MapEntryLite.Metadata<Boolean, V>) metadata);
                }
                V v2 = map.get(Boolean.TRUE);
                if (v2 != null) {
                    writeDeterministicBooleanMapEntry(fieldNumber, true, v2, (MapEntryLite.Metadata<Boolean, V>) metadata);
                    return;
                }
                return;
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
                writeDeterministicIntegerMap(fieldNumber, (MapEntryLite.Metadata<Integer, V>) metadata, (Map<Integer, V>) map);
                return;
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
                writeDeterministicLongMap(fieldNumber, (MapEntryLite.Metadata<Long, V>) metadata, (Map<Long, V>) map);
                return;
            case 12:
                writeDeterministicStringMap(fieldNumber, (MapEntryLite.Metadata<String, V>) metadata, (Map<String, V>) map);
                return;
            default:
                String valueOf = String.valueOf(metadata.keyType);
                StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 27);
                sb.append("does not support key type: ");
                sb.append(valueOf);
                throw new IllegalArgumentException(sb.toString());
        }
    }

    private <V> void writeDeterministicBooleanMapEntry(int fieldNumber, boolean key, V value, MapEntryLite.Metadata<Boolean, V> metadata) throws IOException {
        this.output.writeTag(fieldNumber, 2);
        this.output.writeUInt32NoTag(MapEntryLite.computeSerializedSize(metadata, Boolean.valueOf(key), value));
        MapEntryLite.writeTo(this.output, metadata, Boolean.valueOf(key), value);
    }

    private <V> void writeDeterministicIntegerMap(int fieldNumber, MapEntryLite.Metadata<Integer, V> metadata, Map<Integer, V> map) throws IOException {
        int size = map.size();
        int[] iArr = new int[size];
        int i = 0;
        for (Integer num : map.keySet()) {
            iArr[i] = num.intValue();
            i++;
        }
        Arrays.sort(iArr);
        for (int i2 = 0; i2 < size; i2++) {
            int i3 = iArr[i2];
            V v = map.get(Integer.valueOf(i3));
            this.output.writeTag(fieldNumber, 2);
            this.output.writeUInt32NoTag(MapEntryLite.computeSerializedSize(metadata, Integer.valueOf(i3), v));
            MapEntryLite.writeTo(this.output, metadata, Integer.valueOf(i3), v);
        }
    }

    private <V> void writeDeterministicLongMap(int fieldNumber, MapEntryLite.Metadata<Long, V> metadata, Map<Long, V> map) throws IOException {
        int size = map.size();
        long[] jArr = new long[size];
        int i = 0;
        for (Long l : map.keySet()) {
            jArr[i] = l.longValue();
            i++;
        }
        Arrays.sort(jArr);
        for (int i2 = 0; i2 < size; i2++) {
            long j = jArr[i2];
            V v = map.get(Long.valueOf(j));
            this.output.writeTag(fieldNumber, 2);
            this.output.writeUInt32NoTag(MapEntryLite.computeSerializedSize(metadata, Long.valueOf(j), v));
            MapEntryLite.writeTo(this.output, metadata, Long.valueOf(j), v);
        }
    }

    private <V> void writeDeterministicStringMap(int fieldNumber, MapEntryLite.Metadata<String, V> metadata, Map<String, V> map) throws IOException {
        int size = map.size();
        String[] strArr = new String[size];
        int i = 0;
        for (String str : map.keySet()) {
            strArr[i] = str;
            i++;
        }
        Arrays.sort(strArr);
        for (int i2 = 0; i2 < size; i2++) {
            String str2 = strArr[i2];
            V v = map.get(str2);
            this.output.writeTag(fieldNumber, 2);
            this.output.writeUInt32NoTag(MapEntryLite.computeSerializedSize(metadata, str2, v));
            MapEntryLite.writeTo(this.output, metadata, str2, v);
        }
    }
}
