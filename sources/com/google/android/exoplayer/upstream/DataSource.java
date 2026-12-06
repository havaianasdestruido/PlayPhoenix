package com.google.android.exoplayer.upstream;

import java.io.IOException;

/* loaded from: classes.dex */
public interface DataSource {
    void close() throws IOException;

    long open(DataSpec dataSpec) throws IOException;

    int read(byte[] buffer, int offset, int readLength) throws IOException;
}
