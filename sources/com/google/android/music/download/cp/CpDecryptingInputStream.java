package com.google.android.music.download.cp;

import com.google.android.music.io.ChunkedInputStream;
import com.google.common.base.Preconditions;
import java.io.IOException;
import java.io.InputStream;
import java.security.GeneralSecurityException;
import javax.crypto.Cipher;
import javax.crypto.ShortBufferException;
import javax.crypto.spec.SecretKeySpec;

/* loaded from: classes2.dex */
public class CpDecryptingInputStream implements ChunkedInputStream {
    private final Cipher mCipher;
    private boolean mEOF;
    private boolean mReadShortBlock;
    private final InputStream mSource;
    private final byte[] mBuffer = new byte[2048];
    private final byte[] mIvBuffer = new byte[2016];
    private final byte[] mEncryptedIvBuffer = new byte[2016];

    public CpDecryptingInputStream(InputStream source, byte[] secretKey) throws IOException, GeneralSecurityException, UnrecognizedDataCpException {
        this.mSource = (InputStream) Preconditions.checkNotNull(source);
        Cipher cipher = Cipher.getInstance("AES/ECB/NoPadding");
        this.mCipher = cipher;
        cipher.init(1, new SecretKeySpec(secretKey, "AES"));
        CpUtils.readAndCheckMagicNumber(source);
    }

    @Override // com.google.android.music.io.ChunkedInputStream
    public int getChunkSize() {
        return 2016;
    }

    @Override // com.google.android.music.io.ChunkedInputStream
    public int availableBytes() throws IOException {
        return (int) CpUtils.getDecryptedSize(this.mSource.available());
    }

    @Override // com.google.android.music.io.ChunkedInputStream
    public long skipChunks(long chunkCount) throws IOException {
        return this.mSource.skip((chunkCount * 1024) * 2) / 2048;
    }

    @Override // com.google.android.music.io.ChunkedInputStream
    public int read(byte[] buffer, int offset, int length) throws IOException {
        if (this.mEOF) {
            return -1;
        }
        Preconditions.checkState(!this.mReadShortBlock);
        if (length == 0) {
            return 0;
        }
        Preconditions.checkArgument(length <= getChunkSize());
        int readIntoBuffer = readIntoBuffer(length);
        if (readIntoBuffer == 0) {
            return -1;
        }
        try {
            populateIvBuffer();
            for (int i = 0; i < readIntoBuffer; i++) {
                buffer[offset + i] = (byte) (this.mBuffer[(((i / 1008) + 1) * 16) + i] ^ this.mEncryptedIvBuffer[i]);
            }
            this.mReadShortBlock = readIntoBuffer < getChunkSize();
            return readIntoBuffer;
        } catch (ShortBufferException e) {
            throw new IOException("Problem with cipher", e);
        }
    }

    @Override // com.google.android.music.io.ChunkedInputStream
    public void close() throws IOException {
        this.mSource.close();
    }

    private void populateIvBuffer() throws ShortBufferException {
        int i;
        System.arraycopy(this.mBuffer, 0, this.mIvBuffer, 0, 16);
        for (int i2 = 16; i2 < 1008; i2 += 16) {
            byte[] bArr = this.mIvBuffer;
            System.arraycopy(bArr, i2 - 16, bArr, i2, 16);
            incrementBigEndianly(this.mIvBuffer, i2, 16);
        }
        int i3 = 1;
        while (i3 < 2) {
            byte[] bArr2 = this.mIvBuffer;
            int i4 = i3 * 1008;
            System.arraycopy(bArr2, (i3 - 1) * 1008, bArr2, i4, 16);
            incrementLittleEndianly(this.mIvBuffer, i4, 16);
            int i5 = i4 + 16;
            while (true) {
                i = i3 + 1;
                if (i5 < i * 1008) {
                    byte[] bArr3 = this.mIvBuffer;
                    System.arraycopy(bArr3, i5 - 16, bArr3, i5, 16);
                    incrementBigEndianly(this.mIvBuffer, i5, 16);
                    i5 += 16;
                } else {
                    break;
                }
            }
            i3 = i;
        }
        Cipher cipher = this.mCipher;
        byte[] bArr4 = this.mIvBuffer;
        cipher.update(bArr4, 0, bArr4.length, this.mEncryptedIvBuffer);
    }

    private int readIntoBuffer(int payloadSize) throws IOException {
        int headerSize = payloadSize + getHeaderSize(payloadSize);
        int i = 0;
        while (true) {
            if (headerSize <= 0) {
                break;
            }
            int read = this.mSource.read(this.mBuffer, i, headerSize);
            if (read == -1) {
                this.mEOF = true;
                if (i <= 16) {
                    return 0;
                }
            } else {
                i += read;
                headerSize -= read;
            }
        }
        return getPayloadSize(i);
    }

    private static void incrementBigEndianly(byte[] buffer, int offset, int length) {
        for (int i = (length + offset) - 1; i > offset; i--) {
            byte b = (byte) (buffer[i] + 1);
            buffer[i] = b;
            if (b != 0) {
                return;
            }
        }
    }

    private static void incrementLittleEndianly(byte[] buffer, int offset, int length) {
        for (int i = offset; i < offset + length; i++) {
            byte b = (byte) (buffer[i] + 1);
            buffer[i] = b;
            if (b != 0) {
                return;
            }
        }
    }

    private static int getHeaderSize(int payloadSize) {
        return divideAndRoundUp(payloadSize, 1008) * 16;
    }

    private static int getPayloadSize(int totalSize) {
        return totalSize - (divideAndRoundUp(totalSize, 1024) * 16);
    }

    private static int divideAndRoundUp(int numerator, int denominator) {
        if (numerator == 0) {
            return 0;
        }
        return ((numerator - 1) / denominator) + 1;
    }
}
