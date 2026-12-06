package com.google.android.exoplayer;

import java.io.IOException;

/* loaded from: classes.dex */
public interface SampleSource {

    /* loaded from: classes.dex */
    public interface SampleSourceReader {
        boolean continueBuffering(int track, long positionUs);

        void disable(int track);

        void enable(int track, long positionUs);

        long getBufferedPositionUs();

        MediaFormat getFormat(int track);

        int getTrackCount();

        void maybeThrowError() throws IOException;

        boolean prepare(long positionUs);

        int readData(int track, long positionUs, MediaFormatHolder formatHolder, SampleHolder sampleHolder);

        long readDiscontinuity(int track);

        void release();

        void seekToUs(long positionUs);
    }

    SampleSourceReader register();
}
