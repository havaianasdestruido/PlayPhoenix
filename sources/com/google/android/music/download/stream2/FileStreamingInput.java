package com.google.android.music.download.stream2;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.RandomAccessFile;

/* loaded from: classes2.dex */
class FileStreamingInput implements StreamingInput {
    private final RandomAccessFile mFile;

    /* JADX INFO: Access modifiers changed from: package-private */
    public FileStreamingInput(RandomAccessFile file) throws FileNotFoundException {
        this.mFile = file;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.mFile.close();
    }

    @Override // com.google.android.music.download.stream2.StreamingInput
    public int read(byte[] buffer, int offset, int length) throws IOException {
        return this.mFile.read(buffer, offset, length);
    }
}
