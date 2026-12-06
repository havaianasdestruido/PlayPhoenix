package com.google.android.music.download.stream2;

import java.io.Closeable;
import java.io.IOException;

/* loaded from: classes2.dex */
public interface StreamingInput extends Closeable {
    int read(byte[] buffer, int offset, int length) throws IOException;
}
