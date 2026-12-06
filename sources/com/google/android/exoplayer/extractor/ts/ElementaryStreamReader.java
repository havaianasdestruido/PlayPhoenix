package com.google.android.exoplayer.extractor.ts;

import com.google.android.exoplayer.extractor.TrackOutput;
import com.google.android.exoplayer.util.ParsableByteArray;

/* loaded from: classes.dex */
abstract class ElementaryStreamReader {
    protected final TrackOutput output;

    public abstract void consume(ParsableByteArray data);

    public abstract void packetFinished();

    public abstract void packetStarted(long pesTimeUs, boolean dataAlignmentIndicator);

    public abstract void seek();

    /* JADX INFO: Access modifiers changed from: protected */
    public ElementaryStreamReader(TrackOutput output) {
        this.output = output;
    }
}
