package com.google.android.exoplayer.extractor.webm;

import com.google.android.exoplayer.ParserException;
import com.google.android.exoplayer.extractor.ExtractorInput;
import java.io.IOException;

/* loaded from: classes.dex */
public interface EbmlReader {
    void init(EbmlReaderOutput output);

    boolean read(ExtractorInput input) throws ParserException, IOException, InterruptedException;

    void reset();
}
