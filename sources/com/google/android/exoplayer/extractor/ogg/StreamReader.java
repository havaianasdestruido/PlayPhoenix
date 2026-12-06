package com.google.android.exoplayer.extractor.ogg;

import com.google.android.exoplayer.extractor.ExtractorInput;
import com.google.android.exoplayer.extractor.ExtractorOutput;
import com.google.android.exoplayer.extractor.PositionHolder;
import com.google.android.exoplayer.extractor.TrackOutput;
import com.google.android.exoplayer.util.ParsableByteArray;
import java.io.IOException;

/* loaded from: classes.dex */
abstract class StreamReader {
    protected ExtractorOutput extractorOutput;
    protected TrackOutput trackOutput;
    protected final ParsableByteArray scratch = new ParsableByteArray(new byte[65025], 0);
    protected final OggParser oggParser = new OggParser();

    /* JADX INFO: Access modifiers changed from: package-private */
    public abstract int read(ExtractorInput input, PositionHolder seekPosition) throws IOException, InterruptedException;

    /* JADX INFO: Access modifiers changed from: package-private */
    public void init(ExtractorOutput output, TrackOutput trackOutput) {
        this.extractorOutput = output;
        this.trackOutput = trackOutput;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void seek() {
        this.oggParser.reset();
        this.scratch.reset();
    }
}
