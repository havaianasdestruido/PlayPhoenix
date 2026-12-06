package com.google.android.music.download.stream2;

import java.io.IOException;
import java.io.InputStream;

/* loaded from: classes2.dex */
class StreamingInputAdapter implements StreamingInput {
    private final InputStream mStream;

    /* JADX INFO: Access modifiers changed from: package-private */
    public StreamingInputAdapter(InputStream stream) {
        this.mStream = stream;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.mStream.close();
    }

    @Override // com.google.android.music.download.stream2.StreamingInput
    public int read(byte[] buffer, int offset, int length) throws IOException {
        return this.mStream.read(buffer, offset, length);
    }
}
