package com.google.android.music.io;

import java.io.IOException;

/* loaded from: classes2.dex */
public interface ChunkedInputStream {
    int availableBytes() throws IOException;

    void close() throws IOException;

    int getChunkSize();

    int read(byte[] buffer, int offset, int length) throws IOException;

    long skipChunks(long chunkCount) throws IOException;
}
