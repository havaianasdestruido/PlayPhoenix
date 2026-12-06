package com.google.android.music.download;

import java.io.IOException;
import java.io.InputStream;
import org.apache.http.client.methods.AbortableHttpRequest;

/* loaded from: classes.dex */
public class AbortRequestOnCloseInputStream extends InputStream {
    private AbortableHttpRequest mAbortable;
    private boolean mEofReached = false;
    private InputStream mWrappedStream;

    public AbortRequestOnCloseInputStream(InputStream wrappedStream, AbortableHttpRequest abortable) {
        if (wrappedStream == null || abortable == null) {
            throw new NullPointerException(String.valueOf(wrappedStream == null ? "wrappedStream" : "abortable").concat(" was null"));
        }
        this.mWrappedStream = wrappedStream;
        this.mAbortable = abortable;
    }

    @Override // java.io.InputStream
    public int read() throws IOException {
        int read = this.mWrappedStream.read();
        if (read == -1) {
            this.mEofReached = true;
        }
        return read;
    }

    @Override // java.io.InputStream
    public int read(byte[] buffer, int offset, int length) throws IOException {
        int read = this.mWrappedStream.read(buffer, offset, length);
        if (read == -1) {
            this.mEofReached = true;
        }
        return read;
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        try {
            if (!this.mEofReached) {
                this.mAbortable.abort();
            }
        } finally {
            this.mWrappedStream.close();
        }
    }

    @Override // java.io.InputStream
    public int available() throws IOException {
        return this.mWrappedStream.available();
    }

    @Override // java.io.InputStream
    public void mark(int readlimit) {
        this.mWrappedStream.mark(readlimit);
    }

    @Override // java.io.InputStream
    public boolean markSupported() {
        return this.mWrappedStream.markSupported();
    }

    @Override // java.io.InputStream
    public void reset() throws IOException {
        this.mWrappedStream.read();
    }

    @Override // java.io.InputStream
    public long skip(long byteCount) throws IOException {
        return this.mWrappedStream.skip(byteCount);
    }
}
