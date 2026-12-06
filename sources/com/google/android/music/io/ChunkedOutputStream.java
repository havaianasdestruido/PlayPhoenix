package com.google.android.music.io;

import java.io.IOException;

/* loaded from: classes2.dex */
public interface ChunkedOutputStream {
    void close() throws IOException;

    void flush() throws IOException;

    int getChunkSize();

    void write(byte[] buffer, int offset, int length) throws IOException;
}
