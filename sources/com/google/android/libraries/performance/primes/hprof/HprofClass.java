package com.google.android.libraries.performance.primes.hprof;

import com.google.android.libraries.performance.primes.hprof.collect.IntIntMap;
import com.google.android.libraries.performance.primes.hprof.collect.IntObjectMap;
import com.google.android.libraries.stitch.util.Preconditions;
import java.nio.ByteBuffer;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class HprofClass extends HprofObject {
    private static HprofClass javaLangClass;
    private final int classNamePosition;
    private int[] fieldNamePositions;
    private int fieldsCount;
    private int instanceSize;
    private int[] offsets;
    private int[] staticFieldNamePositions;
    private int staticFieldsSize;
    private int[] staticValueIds;
    private HprofClass superClass;
    private int totalOffset;

    public static void setJavaLangClass(HprofClass javaLangClass2) {
        javaLangClass = javaLangClass2;
    }

    public HprofClass(int position, int classNamePosition) {
        super(position);
        this.fieldsCount = -1;
        this.classNamePosition = classNamePosition;
    }

    public int getFieldsCount() {
        return this.fieldsCount;
    }

    public int getInstanceSize() {
        return this.instanceSize;
    }

    @Override // com.google.android.libraries.performance.primes.hprof.HprofObject
    public int getChildCount(ParseContext parseContext) {
        return this.staticValueIds.length;
    }

    @Override // com.google.android.libraries.performance.primes.hprof.HprofObject
    public int getChildValue(ParseContext parseContext, int index) {
        return this.staticValueIds[index];
    }

    @Override // com.google.android.libraries.performance.primes.hprof.HprofObject
    public String getChildName(ParseContext parseContext, int index) {
        return parseContext.readString(this.staticFieldNamePositions[index]);
    }

    @Override // com.google.android.libraries.performance.primes.hprof.HprofObject
    public String buildLeakSegment(ParseContext parseContext, int fieldIndex) {
        if (fieldIndex >= 0 && fieldIndex < this.staticValueIds.length) {
            String className = getClassName(parseContext);
            String childName = getChildName(parseContext, fieldIndex);
            StringBuilder sb = new StringBuilder(String.valueOf(className).length() + 8 + String.valueOf(childName).length());
            sb.append("static ");
            sb.append(className);
            sb.append("#");
            sb.append(childName);
            return sb.toString();
        }
        String valueOf = String.valueOf(getClassName(parseContext));
        return valueOf.length() != 0 ? "static ".concat(valueOf) : new String("static ");
    }

    @Override // com.google.android.libraries.performance.primes.hprof.HprofObject
    public int computeShallowSize(ParseContext parseContext) {
        return this.staticFieldsSize + javaLangClass.instanceSize;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public String getFieldName(ParseContext parseContext, int index) {
        Preconditions.checkElementIndex(index, this.fieldsCount);
        int[] iArr = this.fieldNamePositions;
        if (index < iArr.length) {
            return parseContext.readString(iArr[index]);
        }
        return this.superClass.getFieldName(parseContext, index - iArr.length);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public HprofClass getDeclaringClassForField(int fieldIndex) {
        Preconditions.checkElementIndex(fieldIndex, this.fieldsCount);
        int[] iArr = this.fieldNamePositions;
        if (fieldIndex < iArr.length) {
            return this;
        }
        return this.superClass.getDeclaringClassForField(fieldIndex - iArr.length);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void resolveSuperClasses() {
        if (this.fieldsCount == -1) {
            this.fieldsCount = this.fieldNamePositions.length;
            HprofClass hprofClass = this.superClass;
            if (hprofClass != null) {
                hprofClass.resolveSuperClasses();
                int i = this.fieldsCount;
                HprofClass hprofClass2 = this.superClass;
                this.fieldsCount = i + hprofClass2.fieldsCount;
                if ((hprofClass2.flags & 2) != 0) {
                    this.flags |= 2;
                }
            }
        }
    }

    public String getClassName(ParseContext parseContext) {
        return parseContext.readString(this.classNamePosition);
    }

    public int getFieldValue(ParseContext parseContext, HprofClassInstance instance, int index) {
        Preconditions.checkElementIndex(index, this.fieldsCount);
        return getFieldValueInternal(parseContext, instance.position + parseContext.getIdSize() + 4 + parseContext.getIdSize() + 4, index);
    }

    private int getFieldValueInternal(ParseContext parseContext, int initialPosition, int index) {
        int[] iArr = this.fieldNamePositions;
        if (index < iArr.length) {
            return parseContext.readId(initialPosition + this.offsets[index]);
        }
        return this.superClass.getFieldValueInternal(parseContext, initialPosition + this.totalOffset, index - iArr.length);
    }

    public void parse(ParseContext parseContext, IntObjectMap<HprofClass> classes, IntIntMap stringPositions) {
        ByteBuffer buffer = parseContext.getBuffer();
        this.position = buffer.position() - parseContext.getIdSize();
        buffer.getInt();
        this.superClass = classes.get(parseContext.readId());
        parseContext.skipBytes(parseContext.getIdSize() * 5);
        this.instanceSize = buffer.getInt();
        skipClassConstants(parseContext);
        parseStaticFields(parseContext, stringPositions);
        parseFields(parseContext, stringPositions);
    }

    public void skip(ParseContext parseContext, IntObjectMap<HprofClass> classes) {
        ByteBuffer buffer = parseContext.getBuffer();
        this.position = buffer.position() - parseContext.getIdSize();
        buffer.getInt();
        this.superClass = classes.get(parseContext.readId());
        parseContext.skipBytes(parseContext.getIdSize() * 5);
        this.instanceSize = buffer.getInt();
        skipClassConstants(parseContext);
        skipStaticFields(parseContext);
        skipFields(parseContext);
    }

    private void skipClassConstants(ParseContext parseContext) {
        ByteBuffer buffer = parseContext.getBuffer();
        int i = buffer.getShort() & 65535;
        for (int i2 = 0; i2 < i; i2++) {
            buffer.getShort();
            parseContext.skipBytes(parseContext.getTypeSize(buffer.get()));
        }
    }

    private void parseStaticFields(ParseContext parseContext, IntIntMap stringPositions) {
        ByteBuffer buffer = parseContext.getBuffer();
        int i = buffer.getShort() & 65535;
        this.staticValueIds = new int[i];
        this.staticFieldNamePositions = new int[i];
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            int readId = parseContext.readId();
            byte b = buffer.get();
            this.staticFieldsSize += parseContext.getTypeSize(b);
            if (parseContext.isObjectType(b)) {
                int readId2 = parseContext.readId();
                if (readId2 != 0) {
                    this.staticValueIds[i2] = readId2;
                    this.staticFieldNamePositions[i2] = stringPositions.get(readId);
                    i2++;
                }
            } else {
                parseContext.skipBytes(parseContext.getTypeSize(b));
            }
        }
        this.staticValueIds = i2 == i ? this.staticValueIds : Arrays.copyOf(this.staticValueIds, i2);
        this.staticFieldNamePositions = i2 == i ? this.staticFieldNamePositions : Arrays.copyOf(this.staticFieldNamePositions, i2);
    }

    private void skipStaticFields(ParseContext parseContext) {
        ByteBuffer buffer = parseContext.getBuffer();
        int i = buffer.getShort() & 65535;
        for (int i2 = 0; i2 < i; i2++) {
            parseContext.readId();
            parseContext.skipBytes(parseContext.getTypeSize(buffer.get()));
        }
        this.staticValueIds = new int[0];
        this.staticFieldNamePositions = new int[0];
    }

    private void parseFields(ParseContext parseContext, IntIntMap stringPositions) {
        ByteBuffer buffer = parseContext.getBuffer();
        int i = buffer.getShort() & 65535;
        this.fieldNamePositions = new int[i];
        this.offsets = new int[i];
        this.totalOffset = 0;
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            int readId = parseContext.readId();
            byte b = buffer.get();
            if (parseContext.isObjectType(b)) {
                this.fieldNamePositions[i2] = stringPositions.get(readId);
                this.offsets[i2] = this.totalOffset;
                i2++;
            }
            this.totalOffset += parseContext.getTypeSize(b);
        }
        this.fieldNamePositions = i2 == i ? this.fieldNamePositions : Arrays.copyOf(this.fieldNamePositions, i2);
        this.offsets = i2 == i ? this.offsets : Arrays.copyOf(this.offsets, i2);
    }

    private void skipFields(ParseContext parseContext) {
        ByteBuffer buffer = parseContext.getBuffer();
        int i = buffer.getShort() & 65535;
        this.totalOffset = 0;
        for (int i2 = 0; i2 < i; i2++) {
            parseContext.readId();
            this.totalOffset += parseContext.getTypeSize(buffer.get());
        }
        this.fieldNamePositions = new int[0];
        this.offsets = new int[0];
    }
}
