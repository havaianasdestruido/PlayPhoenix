package com.google.protobuf.nano;

/* loaded from: classes2.dex */
public final class FieldArray implements Cloneable {
    public com.google.protobuf.nano.FieldData[] mData;



    public int[] mFieldNumbers;

    public boolean mGarbage;

    public int mSize;


    private static final FieldData DELETED = new FieldData();

    /* JADX INFO: Access modifiers changed from: package-private */
    public FieldArray() {
        this(10);
    }

    FieldArray(int initialCapacity) {
        this.mGarbage = false;
        int idealIntArraySize = idealIntArraySize(initialCapacity);
        this.mFieldNumbers = new int[idealIntArraySize];
        this.mData = new FieldData[idealIntArraySize];
        this.mSize = 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public FieldData get(int fieldNumber) {
        int binarySearch = binarySearch(fieldNumber);
        if (binarySearch >= 0) {
            FieldData[] fieldDataArr = this.mData;
            if (fieldDataArr[binarySearch] == DELETED) {
                return null;
            }
            return fieldDataArr[binarySearch];
        }
        return null;
    }

    private void gc() {
        int i = this.mSize;
        int[] iArr = this.mFieldNumbers;
        FieldData[] fieldDataArr = this.mData;
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            FieldData fieldData = fieldDataArr[i3];
            if (fieldData != DELETED) {
                if (i3 != i2) {
                    iArr[i2] = iArr[i3];
                    fieldDataArr[i2] = fieldData;
                    fieldDataArr[i3] = null;
                }
                i2++;
            }
        }
        this.mGarbage = false;
        this.mSize = i2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void put(int fieldNumber, FieldData data) {
        int binarySearch = binarySearch(fieldNumber);
        if (binarySearch >= 0) {
            this.mData[binarySearch] = data;
            return;
        }
        int i = binarySearch ^ (-1);
        if (i < this.mSize) {
            FieldData[] fieldDataArr = this.mData;
            if (fieldDataArr[i] == DELETED) {
                this.mFieldNumbers[i] = fieldNumber;
                fieldDataArr[i] = data;
                return;
            }
        }
        if (this.mGarbage && this.mSize >= this.mFieldNumbers.length) {
            gc();
            i = binarySearch(fieldNumber) ^ (-1);
        }
        int i2 = this.mSize;
        if (i2 >= this.mFieldNumbers.length) {
            int idealIntArraySize = idealIntArraySize(i2 + 1);
            int[] iArr = new int[idealIntArraySize];
            FieldData[] fieldDataArr2 = new FieldData[idealIntArraySize];
            int[] iArr2 = this.mFieldNumbers;
            System.arraycopy(iArr2, 0, iArr, 0, iArr2.length);
            FieldData[] fieldDataArr3 = this.mData;
            System.arraycopy(fieldDataArr3, 0, fieldDataArr2, 0, fieldDataArr3.length);
            this.mFieldNumbers = iArr;
            this.mData = fieldDataArr2;
        }
        int i3 = this.mSize;
        if (i3 - i != 0) {
            int[] iArr3 = this.mFieldNumbers;
            int i4 = i + 1;
            System.arraycopy(iArr3, i, iArr3, i4, i3 - i);
            FieldData[] fieldDataArr4 = this.mData;
            System.arraycopy(fieldDataArr4, i, fieldDataArr4, i4, this.mSize - i);
        }
        this.mFieldNumbers[i] = fieldNumber;
        this.mData[i] = data;
        this.mSize++;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int size() {
        if (this.mGarbage) {
            gc();
        }
        return this.mSize;
    }

    public boolean isEmpty() {
        return size() == 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public FieldData dataAt(int index) {
        if (this.mGarbage) {
            gc();
        }
        return this.mData[index];
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (o instanceof FieldArray) {
            FieldArray fieldArray = (FieldArray) o;
            return size() == fieldArray.size() && arrayEquals(this.mFieldNumbers, fieldArray.mFieldNumbers, this.mSize) && arrayEquals(this.mData, fieldArray.mData, this.mSize);
        }
        return false;
    }

    public int hashCode() {
        if (this.mGarbage) {
            gc();
        }
        int i = 17;
        for (int i2 = 0; i2 < this.mSize; i2++) {
            i = (((i * 31) + this.mFieldNumbers[i2]) * 31) + this.mData[i2].hashCode();
        }
        return i;
    }

    private int idealIntArraySize(int need) {
        return idealByteArraySize(need * 4) / 4;
    }

    private int idealByteArraySize(int need) {
        for (int i = 4; i < 32; i++) {
            int i2 = (1 << i) - 12;
            if (need <= i2) {
                return i2;
            }
        }
        return need;
    }

    private int binarySearch(int value) {
        int i = this.mSize - 1;
        int i2 = 0;
        while (i2 <= i) {
            int i3 = (i2 + i) >>> 1;
            int i4 = this.mFieldNumbers[i3];
            if (i4 < value) {
                i2 = i3 + 1;
            } else if (i4 > value) {
                i = i3 - 1;
            } else {
                return i3;
            }
        }
        return i2 ^ (-1);
    }

    private boolean arrayEquals(int[] a2, int[] b, int size) {
        for (int i = 0; i < size; i++) {
            if (a2[i] != b[i]) {
                return false;
            }
        }
        return true;
    }

    private boolean arrayEquals(FieldData[] a2, FieldData[] b, int size) {
        for (int i = 0; i < size; i++) {
            if (!a2[i].equals(b[i])) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: clone */
    public final FieldArray m12clone() {
        int size = size();
        FieldArray fieldArray = new FieldArray(size);
        System.arraycopy(this.mFieldNumbers, 0, fieldArray.mFieldNumbers, 0, size);
        for (int i = 0; i < size; i++) {
            FieldData[] fieldDataArr = this.mData;
            if (fieldDataArr[i] != null) {
                fieldArray.mData[i] = fieldDataArr[i].m13clone();
            }
        }
        fieldArray.mSize = size;
        return fieldArray;
    }
}
