package com.google.android.exoplayer.extractor;

import android.support.v4.app.FragmentTransaction;
import com.google.android.exoplayer.upstream.DataSource;
import java.io.EOFException;
import java.io.IOException;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class DefaultExtractorInput implements ExtractorInput {
    private final DataSource dataSource;
    private int peekBufferLength;
    private int peekBufferPosition;
    private long position;
    private final long streamLength;
    private byte[] peekBuffer = new byte[FragmentTransaction.TRANSIT_EXIT_MASK];
    private final byte[] scratchSpace = new byte[4096];

    public DefaultExtractorInput(DataSource dataSource, long position, long length) {
        this.dataSource = dataSource;
        this.position = position;
        this.streamLength = length;
    }

    @Override // com.google.android.exoplayer.extractor.ExtractorInput
    public int read(byte[] target, int offset, int length) throws IOException, InterruptedException {
        int readFromPeekBuffer = readFromPeekBuffer(target, offset, length);
        if (readFromPeekBuffer == 0) {
            readFromPeekBuffer = readFromDataSource(target, offset, length, 0, true);
        }
        commitBytesRead(readFromPeekBuffer);
        return readFromPeekBuffer;
    }

    @Override // com.google.android.exoplayer.extractor.ExtractorInput
    public boolean readFully(byte[] target, int offset, int length, boolean allowEndOfInput) throws IOException, InterruptedException {
        int readFromPeekBuffer = readFromPeekBuffer(target, offset, length);
        while (readFromPeekBuffer < length && readFromPeekBuffer != -1) {
            readFromPeekBuffer = readFromDataSource(target, offset, length, readFromPeekBuffer, allowEndOfInput);
        }
        commitBytesRead(readFromPeekBuffer);
        return readFromPeekBuffer != -1;
    }

    @Override // com.google.android.exoplayer.extractor.ExtractorInput
    public void readFully(byte[] target, int offset, int length) throws IOException, InterruptedException {
        readFully(target, offset, length, false);
    }

    @Override // com.google.android.exoplayer.extractor.ExtractorInput
    public int skip(int length) throws IOException, InterruptedException {
        int skipFromPeekBuffer = skipFromPeekBuffer(length);
        if (skipFromPeekBuffer == 0) {
            byte[] bArr = this.scratchSpace;
            skipFromPeekBuffer = readFromDataSource(bArr, 0, Math.min(length, bArr.length), 0, true);
        }
        commitBytesRead(skipFromPeekBuffer);
        return skipFromPeekBuffer;
    }

    public boolean skipFully(int length, boolean allowEndOfInput) throws IOException, InterruptedException {
        int skipFromPeekBuffer = skipFromPeekBuffer(length);
        while (skipFromPeekBuffer < length && skipFromPeekBuffer != -1) {
            skipFromPeekBuffer = readFromDataSource(this.scratchSpace, -skipFromPeekBuffer, Math.min(length, this.scratchSpace.length + skipFromPeekBuffer), skipFromPeekBuffer, allowEndOfInput);
        }
        commitBytesRead(skipFromPeekBuffer);
        return skipFromPeekBuffer != -1;
    }

    @Override // com.google.android.exoplayer.extractor.ExtractorInput
    public void skipFully(int length) throws IOException, InterruptedException {
        skipFully(length, false);
    }

    @Override // com.google.android.exoplayer.extractor.ExtractorInput
    public boolean peekFully(byte[] target, int offset, int length, boolean allowEndOfInput) throws IOException, InterruptedException {
        if (!advancePeekPosition(length, allowEndOfInput)) {
            return false;
        }
        System.arraycopy(this.peekBuffer, this.peekBufferPosition - length, target, offset, length);
        return true;
    }

    @Override // com.google.android.exoplayer.extractor.ExtractorInput
    public void peekFully(byte[] target, int offset, int length) throws IOException, InterruptedException {
        peekFully(target, offset, length, false);
    }

    public boolean advancePeekPosition(int length, boolean allowEndOfInput) throws IOException, InterruptedException {
        ensureSpaceForPeek(length);
        int min = Math.min(this.peekBufferLength - this.peekBufferPosition, length);
        while (min < length) {
            min = readFromDataSource(this.peekBuffer, this.peekBufferPosition, length, min, allowEndOfInput);
            if (min == -1) {
                return false;
            }
        }
        int i = this.peekBufferPosition + length;
        this.peekBufferPosition = i;
        this.peekBufferLength = Math.max(this.peekBufferLength, i);
        return true;
    }

    @Override // com.google.android.exoplayer.extractor.ExtractorInput
    public void advancePeekPosition(int length) throws IOException, InterruptedException {
        advancePeekPosition(length, false);
    }

    @Override // com.google.android.exoplayer.extractor.ExtractorInput
    public void resetPeekPosition() {
        this.peekBufferPosition = 0;
    }

    @Override // com.google.android.exoplayer.extractor.ExtractorInput
    public long getPeekPosition() {
        return this.position + this.peekBufferPosition;
    }

    @Override // com.google.android.exoplayer.extractor.ExtractorInput
    public long getPosition() {
        return this.position;
    }

    @Override // com.google.android.exoplayer.extractor.ExtractorInput
    public long getLength() {
        return this.streamLength;
    }

    private void ensureSpaceForPeek(int length) {
        int i = this.peekBufferPosition + length;
        byte[] bArr = this.peekBuffer;
        if (i > bArr.length) {
            this.peekBuffer = Arrays.copyOf(bArr, Math.max(bArr.length * 2, i));
        }
    }

    private int skipFromPeekBuffer(int length) {
        int min = Math.min(this.peekBufferLength, length);
        updatePeekBuffer(min);
        return min;
    }

    private int readFromPeekBuffer(byte[] target, int offset, int length) {
        int i = this.peekBufferLength;
        if (i == 0) {
            return 0;
        }
        int min = Math.min(i, length);
        System.arraycopy(this.peekBuffer, 0, target, offset, min);
        updatePeekBuffer(min);
        return min;
    }

    private void updatePeekBuffer(int bytesConsumed) {
        int i = this.peekBufferLength - bytesConsumed;
        this.peekBufferLength = i;
        this.peekBufferPosition = 0;
        byte[] bArr = this.peekBuffer;
        System.arraycopy(bArr, bytesConsumed, bArr, 0, i);
    }

    private int readFromDataSource(byte[] target, int offset, int length, int bytesAlreadyRead, boolean allowEndOfInput) throws InterruptedException, IOException {
        if (Thread.interrupted()) {
            throw new InterruptedException();
        }
        int read = this.dataSource.read(target, offset + bytesAlreadyRead, length - bytesAlreadyRead);
        if (read == -1) {
            if (bytesAlreadyRead == 0 && allowEndOfInput) {
                return -1;
            }
            throw new EOFException();
        }
        return bytesAlreadyRead + read;
    }

    private void commitBytesRead(int bytesRead) {
        if (bytesRead != -1) {
            this.position += bytesRead;
        }
    }
}
