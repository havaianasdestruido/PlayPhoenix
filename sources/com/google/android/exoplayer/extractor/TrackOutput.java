package com.google.android.exoplayer.extractor;

import com.google.android.exoplayer.MediaFormat;
import com.google.android.exoplayer.util.ParsableByteArray;
import java.io.IOException;

/* loaded from: classes.dex */
public interface TrackOutput {
    void format(MediaFormat format);

    int sampleData(ExtractorInput input, int length, boolean allowEndOfInput) throws IOException, InterruptedException;

    void sampleData(ParsableByteArray data, int length);

    void sampleMetadata(long timeUs, int flags, int size, int offset, byte[] encryptionKey);
}
