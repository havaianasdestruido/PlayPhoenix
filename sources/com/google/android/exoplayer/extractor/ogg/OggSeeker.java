package com.google.android.exoplayer.extractor.ogg;

import com.google.android.exoplayer.extractor.ExtractorInput;
import com.google.android.exoplayer.extractor.ogg.OggUtil;
import com.google.android.exoplayer.util.Assertions;
import com.google.android.exoplayer.util.ParsableByteArray;
import java.io.IOException;

/* loaded from: classes.dex */
final class OggSeeker {
    private long totalSamples;
    private final OggUtil.PageHeader pageHeader = new OggUtil.PageHeader();
    private final ParsableByteArray headerArray = new ParsableByteArray(282);
    private long audioDataLength = -1;

    public void setup(long audioDataLength, long totalSamples) {
        Assertions.checkArgument(audioDataLength > 0 && totalSamples > 0);
        this.audioDataLength = audioDataLength;
        this.totalSamples = totalSamples;
    }

    public long getNextSeekPosition(long targetGranule, ExtractorInput input) throws IOException, InterruptedException {
        Assertions.checkState((this.audioDataLength == -1 || this.totalSamples == 0) ? false : true);
        OggUtil.populatePageHeader(input, this.pageHeader, this.headerArray, false);
        long j = targetGranule - this.pageHeader.granulePosition;
        if (j <= 0 || j > 72000) {
            return (input.getPosition() - ((this.pageHeader.bodySize + this.pageHeader.headerSize) * (j <= 0 ? 2 : 1))) + ((j * this.audioDataLength) / this.totalSamples);
        }
        input.resetPeekPosition();
        return -1L;
    }
}
