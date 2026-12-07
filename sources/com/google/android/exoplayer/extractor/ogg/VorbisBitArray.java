package com.google.android.exoplayer.extractor.ogg;

import com.google.android.exoplayer.util.Assertions;

/* loaded from: classes.dex */
final class VorbisBitArray {
    private int bitOffset;
    private int byteOffset;
    public final byte[] data;
    private int limit;

    public VorbisBitArray(byte[] data) {
        this(data, data.length);
    }

    public VorbisBitArray(byte[] data, int limit) {
        this.data = data;
        this.limit = limit * 8;
    }

    public boolean readBit() {
        return readBits(1) == 1;
    }

    public int readBits(int numBits) {
        int i;
        int i2;
        int i3 = 0;
        Assertions.checkState(getPosition() + numBits <= this.limit);
        if (numBits == 0) {
            return 0;
        }
        int i4 = this.bitOffset;
        if (i4 == 0) {
            i = 0;
            i2 = 0;
        } else {
            i = Math.min(numBits, 8 - i4);
            byte[] bArr = this.data;
            int i5 = this.byteOffset;
            byte b = bArr[i5];
            int i6 = this.bitOffset;
            i2 = (255 >>> (8 - i)) & (b >>> i6);
            int i7 = i6 + i;
            this.bitOffset = i7;
            if (i7 == 8) {
                this.byteOffset = i5 + 1;
                this.bitOffset = 0;
            }
        }
        int i8 = numBits - i;
        if (i8 > 7) {
            int i9 = i8 / 8;
            for (int i10 = 0; i10 < i9; i10++) {
                byte[] bArr2 = this.data;
                this.byteOffset = this.byteOffset + 1;
                i2 = (int) (i2 | ((bArr2[i3] & 255) << i));
                i += 8;
            }
        }
        if (numBits > i) {
            int i11 = numBits - i;
            int i12 = i2 | (((255 >>> (8 - i11)) & this.data[this.byteOffset]) << i);
            this.bitOffset += i11;
            return i12;
        }
        return i2;
    }

    public void skipBits(int numberOfBits) {
        Assertions.checkState(getPosition() + numberOfBits <= this.limit);
        int i = this.byteOffset + (numberOfBits / 8);
        this.byteOffset = i;
        int i2 = this.bitOffset + (numberOfBits % 8);
        this.bitOffset = i2;
        if (i2 > 7) {
            this.byteOffset = i + 1;
            this.bitOffset = i2 - 8;
        }
    }

    public int getPosition() {
        return (this.byteOffset * 8) + this.bitOffset;
    }
}
