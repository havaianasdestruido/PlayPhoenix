package com.google.android.music.download;

import com.google.android.music.download.DownloadState;
import java.io.IOException;
import java.io.InputStream;
import java.util.Arrays;

/* loaded from: classes.dex */
public class ID3v1FooterInputStream extends InputStream {
    private static final byte[] EMPTY_ID3V1_TAG = {84, 65, 71, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32};
    private final DownloadState mDownloadState;
    private final InputStream mWrappedStream;
    private final byte[] mLastBytes = new byte[128];
    private int mLastBytesIndex = 0;
    private boolean mEndingChecked = false;
    private byte[] mSingleByte = null;

    public ID3v1FooterInputStream(InputStream wrappedStream, DownloadState downloadState) {
        this.mWrappedStream = wrappedStream;
        this.mDownloadState = downloadState;
    }

    @Override // java.io.InputStream
    public int read() throws IOException {
        if (this.mSingleByte == null) {
            this.mSingleByte = new byte[1];
        }
        if (read(this.mSingleByte, 0, 1) == -1) {
            return -1;
        }
        return this.mSingleByte[0] & 255;
    }

    @Override // java.io.InputStream
    public int read(byte[] buffer, int offset, int length) throws IOException {
        int read = this.mWrappedStream.read(buffer, offset, length);
        int min = Math.min(this.mLastBytes.length, read);
        if (read == -1) {
            checkEndingBuffer();
        } else {
            byte[] bArr = this.mLastBytes;
            if (min == bArr.length) {
                System.arraycopy(buffer, (offset + read) - min, bArr, 0, min);
                this.mLastBytesIndex = this.mLastBytes.length;
            } else if (min > 0) {
                int i = this.mLastBytesIndex;
                if (min + i <= bArr.length) {
                    System.arraycopy(buffer, (offset + read) - min, bArr, i, min);
                    this.mLastBytesIndex += min;
                } else {
                    int length2 = (i + min) - bArr.length;
                    System.arraycopy(bArr, length2, bArr, 0, i - length2);
                    byte[] bArr2 = this.mLastBytes;
                    System.arraycopy(buffer, (offset + read) - min, bArr2, bArr2.length - min, min);
                    this.mLastBytesIndex = this.mLastBytes.length;
                }
            }
        }
        return read;
    }

    private void checkEndingBuffer() throws IOException {
        if (this.mEndingChecked) {
            return;
        }
        this.mEndingChecked = true;
        if (this.mDownloadState.getState() == DownloadState.State.FAILED) {
            return;
        }
        int i = this.mLastBytesIndex;
        byte[] bArr = this.mLastBytes;
        if (i != bArr.length) {
            throw new IOException("Footer bytes were never received");
        }
        if (!Arrays.equals(bArr, EMPTY_ID3V1_TAG)) {
            byte[] bArr2 = this.mLastBytes;
            int length = bArr2.length;
            byte b = bArr2[0];
            byte b2 = bArr2[1];
            byte b3 = bArr2[2];
            StringBuilder sb = new StringBuilder(96);
            sb.append("File did not have ID3V1 tag at the end.  Last ");
            sb.append(length);
            sb.append(" bytes start with: { ");
            sb.append((int) b);
            sb.append(", ");
            sb.append((int) b2);
            sb.append(", ");
            sb.append((int) b3);
            sb.append(" }");
            throw new IOException(sb.toString());
        }
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.mWrappedStream.close();
        checkEndingBuffer();
    }

    @Override // java.io.InputStream
    public long skip(long byteCount) throws IOException {
        throw new UnsupportedOperationException();
    }
}
