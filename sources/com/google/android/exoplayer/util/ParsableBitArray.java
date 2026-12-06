package com.google.android.exoplayer.util;

/* loaded from: classes.dex */
public final class ParsableBitArray {
    private int bitOffset;
    private int byteLimit;
    private int byteOffset;
    public byte[] data;

    public ParsableBitArray() {
    }

    public ParsableBitArray(byte[] data) {
        this(data, data.length);
    }

    public ParsableBitArray(byte[] data, int limit) {
        this.data = data;
        this.byteLimit = limit;
    }

    public void reset(byte[] data) {
        reset(data, data.length);
    }

    public void reset(byte[] data, int limit) {
        this.data = data;
        this.byteOffset = 0;
        this.bitOffset = 0;
        this.byteLimit = limit;
    }

    public int bitsLeft() {
        return ((this.byteLimit - this.byteOffset) * 8) - this.bitOffset;
    }

    public void setPosition(int position) {
        int i = position / 8;
        this.byteOffset = i;
        this.bitOffset = position - (i * 8);
        assertValidOffset();
    }

    public void skipBits(int n) {
        int i = this.byteOffset + (n / 8);
        this.byteOffset = i;
        int i2 = this.bitOffset + (n % 8);
        this.bitOffset = i2;
        if (i2 > 7) {
            this.byteOffset = i + 1;
            this.bitOffset = i2 - 8;
        }
        assertValidOffset();
    }

    public boolean readBit() {
        return readBits(1) == 1;
    }

    public int readBits(int numBits) {
        int i;
        if (numBits == 0) {
            return 0;
        }
        int i2 = numBits / 8;
        int i3 = 0;
        for (int i4 = 0; i4 < i2; i4++) {
            int i5 = this.bitOffset;
            if (i5 != 0) {
                byte[] bArr = this.data;
                int i6 = this.byteOffset;
                i = ((bArr[i6 + 1] & 255) >>> (8 - i5)) | ((bArr[i6] & 255) << i5);
            } else {
                i = this.data[this.byteOffset];
            }
            numBits -= 8;
            i3 |= (255 & i) << numBits;
            this.byteOffset++;
        }
        if (numBits > 0) {
            int i7 = this.bitOffset + numBits;
            byte b = (byte) (255 >> (8 - numBits));
            if (i7 > 8) {
                byte[] bArr2 = this.data;
                int i8 = this.byteOffset;
                int i9 = (bArr2[i8] & 255) << (i7 - 8);
                this.byteOffset = i8 + 1;
                i3 = (b & (((bArr2[i8 + 1] & 255) >> (16 - i7)) | i9)) | i3;
            } else {
                byte[] bArr3 = this.data;
                int i10 = this.byteOffset;
                int i11 = (b & ((bArr3[i10] & 255) >> (8 - i7))) | i3;
                if (i7 == 8) {
                    this.byteOffset = i10 + 1;
                }
                i3 = i11;
            }
            this.bitOffset = i7 % 8;
        }
        assertValidOffset();
        return i3;
    }

    public boolean canReadExpGolombCodedNum() {
        int i = this.byteOffset;
        int i2 = this.bitOffset;
        int i3 = 0;
        while (this.byteOffset < this.byteLimit && !readBit()) {
            i3++;
        }
        boolean z = this.byteOffset == this.byteLimit;
        this.byteOffset = i;
        this.bitOffset = i2;
        return !z && bitsLeft() >= (i3 * 2) + 1;
    }

    public int readUnsignedExpGolombCodedInt() {
        return readExpGolombCodeNum();
    }

    public int readSignedExpGolombCodedInt() {
        int readExpGolombCodeNum = readExpGolombCodeNum();
        return (readExpGolombCodeNum % 2 == 0 ? -1 : 1) * ((readExpGolombCodeNum + 1) / 2);
    }

    private int readExpGolombCodeNum() {
        int i = 0;
        while (!readBit()) {
            i++;
        }
        return ((1 << i) - 1) + (i > 0 ? readBits(i) : 0);
    }

    private void assertValidOffset() {
        int i;
        int i2;
        int i3 = this.byteOffset;
        Assertions.checkState(i3 >= 0 && (i = this.bitOffset) >= 0 && i < 8 && (i3 < (i2 = this.byteLimit) || (i3 == i2 && i == 0)));
    }
}
