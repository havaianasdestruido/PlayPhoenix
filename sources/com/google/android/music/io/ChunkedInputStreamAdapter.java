package com.google.android.music.io;

import java.io.IOException;
import java.io.InputStream;

/* loaded from: classes2.dex */
public class ChunkedInputStreamAdapter extends InputStream {
    final byte[] mBuffer;
    int mBufferEnd;
    final int mChunkSize;
    final ChunkedInputStream mInput;
    int mPosition;

    public ChunkedInputStreamAdapter(ChunkedInputStream chunkedInputStream) {
        this.mInput = chunkedInputStream;
        int chunkSize = chunkedInputStream.getChunkSize();
        this.mChunkSize = chunkSize;
        this.mBuffer = new byte[chunkSize];
        this.mPosition = 0;
        this.mBufferEnd = 0;
    }

    @Override // java.io.InputStream
    public int read() throws IOException {
        if (this.mPosition == this.mBufferEnd) {
            fillBuffer();
        }
        int i = this.mPosition;
        if (i == this.mBufferEnd) {
            return -1;
        }
        byte[] bArr = this.mBuffer;
        this.mPosition = i + 1;
        return bArr[i] & 255;
    }

    @Override // java.io.InputStream
    public int read(byte[] b) throws IOException {
        return read(b, 0, b.length);
    }

    @Override // java.io.InputStream
    public int read(byte[] b, int off, int len) throws IOException {
        if (len < 1) {
            return 0;
        }
        int min = Math.min(len, this.mBufferEnd - this.mPosition);
        System.arraycopy(this.mBuffer, this.mPosition, b, off, min);
        this.mPosition += min;
        int i = off + min;
        int i2 = min + 0;
        while (true) {
            len -= min;
            int i3 = this.mChunkSize;
            if (len >= i3) {
                min = this.mInput.read(b, i, i3);
                if (min == -1) {
                    if (i2 == 0) {
                        return -1;
                    }
                    return i2;
                }
                i += min;
                i2 += min;
            } else if (len > 0) {
                fillBuffer();
                int i4 = this.mPosition;
                int i5 = this.mBufferEnd;
                if (i4 == i5) {
                    if (i2 == 0) {
                        return -1;
                    }
                    return i2;
                }
                int min2 = Math.min(len, i5 - i4);
                System.arraycopy(this.mBuffer, this.mPosition, b, i, min2);
                this.mPosition += min2;
                return i2 + min2;
            } else {
                return i2;
            }
        }
    }

    @Override // java.io.InputStream
    public long skip(long n) throws IOException {
        if (n <= 0) {
            return 0L;
        }
        long min = Math.min(n, this.mBufferEnd - this.mPosition);
        long j = min + 0;
        this.mPosition = (int) (this.mPosition + min);
        long j2 = n - min;
        int i = this.mChunkSize;
        long j3 = j2 / i;
        if (j3 > 0) {
            long j4 = i * j3;
            long skipChunks = this.mInput.skipChunks(j3) * this.mChunkSize;
            j += skipChunks;
            j2 -= skipChunks;
            if (skipChunks != j4) {
                return j;
            }
        }
        if (j2 <= 0) {
            return j;
        }
        fillBuffer();
        long min2 = Math.min(j2, this.mBufferEnd - this.mPosition);
        long j5 = j + min2;
        this.mPosition = (int) (this.mPosition + min2);
        return j5;
    }

    @Override // java.io.InputStream
    public int available() throws IOException {
        return (this.mBufferEnd - this.mPosition) + this.mInput.availableBytes();
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.mInput.close();
    }

    private void fillBuffer() throws IOException {
        this.mPosition = 0;
        int read = this.mInput.read(this.mBuffer, 0, this.mChunkSize);
        if (read == -1) {
            this.mBufferEnd = 0;
        } else {
            this.mBufferEnd = read;
        }
    }
}
