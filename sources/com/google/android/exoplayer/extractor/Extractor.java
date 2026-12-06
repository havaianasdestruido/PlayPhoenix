package com.google.android.exoplayer.extractor;

import java.io.IOException;

/* loaded from: classes.dex */
public interface Extractor {
    void init(ExtractorOutput output);

    int read(ExtractorInput input, PositionHolder seekPosition) throws IOException, InterruptedException;

    void release();

    void seek();

    boolean sniff(ExtractorInput input) throws IOException, InterruptedException;
}
