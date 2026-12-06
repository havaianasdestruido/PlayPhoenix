package com.google.android.music.io;

import java.io.IOException;
import java.io.OutputStream;

/* loaded from: classes2.dex */
public class ChunkedOutputStreamAdapter extends OutputStream {
    final byte[] mBuffer;
    final int mChunkSize;
    final ChunkedOutputStream mOutput;
    int mPosition;
    boolean mWroteShort;

    public ChunkedOutputStreamAdapter(ChunkedOutputStream chunkedOutputStream) {
        this.mOutput = chunkedOutputStream;
        int chunkSize = chunkedOutputStream.getChunkSize();
        this.mChunkSize = chunkSize;
        this.mBuffer = new byte[chunkSize];
        this.mPosition = 0;
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        flushBuffer();
        this.mOutput.close();
    }

    @Override // java.io.OutputStream, java.io.Flushable
    public void flush() throws IOException {
        flushBuffer();
        this.mOutput.flush();
    }

    @Override // java.io.OutputStream
    public void write(int oneByte) throws IOException {
        byte[] bArr = this.mBuffer;
        int i = this.mPosition;
        int i2 = i + 1;
        this.mPosition = i2;
        bArr[i] = (byte) oneByte;
        if (i2 == this.mChunkSize) {
            flushBuffer();
        }
    }

    @Override // java.io.OutputStream
    public void write(byte[] b) throws IOException {
        write(b, 0, b.length);
    }

    @Override // java.io.OutputStream
    public void write(byte[] b, int offset, int length) throws IOException {
        while (length > 0) {
            int min = Math.min(length, this.mChunkSize - this.mPosition);
            if (min == this.mChunkSize) {
                this.mOutput.write(b, offset, min);
            } else {
                System.arraycopy(b, offset, this.mBuffer, this.mPosition, min);
                int i = this.mPosition + min;
                this.mPosition = i;
                if (i == this.mChunkSize) {
                    flushBuffer();
                }
            }
            offset += min;
            length -= min;
        }
    }

    private void flushBuffer() throws IOException {
        int i = this.mPosition;
        if (i == 0) {
            return;
        }
        if (this.mWroteShort) {
            throw new IllegalStateException("Can't write anything after a short block has been written.");
        }
        this.mWroteShort = i < this.mChunkSize;
        this.mOutput.write(this.mBuffer, 0, this.mPosition);
        this.mPosition = 0;
    }
}
