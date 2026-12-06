package com.google.android.exoplayer;

import com.google.android.exoplayer.MediaCodecUtil;
import com.google.android.exoplayer.SampleSource;
import java.io.IOException;
import java.util.Arrays;

/* loaded from: classes.dex */
public abstract class SampleSourceTrackRenderer extends TrackRenderer {
    private long durationUs;
    private SampleSource.SampleSourceReader enabledSource;
    private int enabledSourceTrackIndex;
    private int[] handledSourceIndices;
    private int[] handledSourceTrackIndices;
    private final SampleSource.SampleSourceReader[] sources;

    protected abstract void doSomeWork(long positionUs, long elapsedRealtimeUs, boolean sourceIsReady) throws ExoPlaybackException;

    protected abstract boolean handlesTrack(MediaFormat mediaFormat) throws MediaCodecUtil.DecoderQueryException;

    protected abstract void onDiscontinuity(long positionUs) throws ExoPlaybackException;

    public SampleSourceTrackRenderer(SampleSource... sources) {
        this.sources = new SampleSource.SampleSourceReader[sources.length];
        for (int i = 0; i < sources.length; i++) {
            this.sources[i] = sources[i].register();
        }
    }

    @Override // com.google.android.exoplayer.TrackRenderer
    protected final boolean doPrepare(long positionUs) throws ExoPlaybackException {
        SampleSource.SampleSourceReader[] sampleSourceReaderArr;
        int i = 0;
        boolean z = true;
        while (true) {
            SampleSource.SampleSourceReader[] sampleSourceReaderArr2 = this.sources;
            if (i >= sampleSourceReaderArr2.length) {
                break;
            }
            z &= sampleSourceReaderArr2[i].prepare(positionUs);
            i++;
        }
        if (!z) {
            return false;
        }
        int i2 = 0;
        int i3 = 0;
        while (true) {
            sampleSourceReaderArr = this.sources;
            if (i2 >= sampleSourceReaderArr.length) {
                break;
            }
            i3 += sampleSourceReaderArr[i2].getTrackCount();
            i2++;
        }
        int[] iArr = new int[i3];
        int[] iArr2 = new int[i3];
        int length = sampleSourceReaderArr.length;
        long j = 0;
        int i4 = 0;
        int i5 = 0;
        while (i4 < length) {
            SampleSource.SampleSourceReader sampleSourceReader = this.sources[i4];
            int trackCount = sampleSourceReader.getTrackCount();
            int i6 = i5;
            long j2 = j;
            for (int i7 = 0; i7 < trackCount; i7++) {
                MediaFormat format = sampleSourceReader.getFormat(i7);
                try {
                    if (handlesTrack(format)) {
                        iArr[i6] = i4;
                        iArr2[i6] = i7;
                        i6++;
                        if (j2 != -1) {
                            long j3 = format.durationUs;
                            if (j3 == -1) {
                                j2 = -1;
                            } else if (j3 != -2) {
                                j2 = Math.max(j2, j3);
                            }
                        }
                    }
                } catch (MediaCodecUtil.DecoderQueryException e) {
                    throw new ExoPlaybackException(e);
                }
            }
            i4++;
            j = j2;
            i5 = i6;
        }
        this.durationUs = j;
        this.handledSourceIndices = Arrays.copyOf(iArr, i5);
        this.handledSourceTrackIndices = Arrays.copyOf(iArr2, i5);
        return true;
    }

    @Override // com.google.android.exoplayer.TrackRenderer
    protected void onEnabled(int track, long positionUs, boolean joining) throws ExoPlaybackException {
        long shiftInputPosition = shiftInputPosition(positionUs);
        SampleSource.SampleSourceReader sampleSourceReader = this.sources[this.handledSourceIndices[track]];
        this.enabledSource = sampleSourceReader;
        int i = this.handledSourceTrackIndices[track];
        this.enabledSourceTrackIndex = i;
        sampleSourceReader.enable(i, shiftInputPosition);
        onDiscontinuity(shiftInputPosition);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.exoplayer.TrackRenderer
    public void seekTo(long positionUs) throws ExoPlaybackException {
        long shiftInputPosition = shiftInputPosition(positionUs);
        this.enabledSource.seekToUs(shiftInputPosition);
        checkForDiscontinuity(shiftInputPosition);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.exoplayer.TrackRenderer
    public final void doSomeWork(long positionUs, long elapsedRealtimeUs) throws ExoPlaybackException {
        long shiftInputPosition = shiftInputPosition(positionUs);
        doSomeWork(checkForDiscontinuity(shiftInputPosition), elapsedRealtimeUs, this.enabledSource.continueBuffering(this.enabledSourceTrackIndex, shiftInputPosition));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.exoplayer.TrackRenderer
    public long getBufferedPositionUs() {
        return this.enabledSource.getBufferedPositionUs();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.exoplayer.TrackRenderer
    public long getDurationUs() {
        return this.durationUs;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.exoplayer.TrackRenderer
    public void maybeThrowError() throws ExoPlaybackException {
        SampleSource.SampleSourceReader sampleSourceReader = this.enabledSource;
        if (sampleSourceReader != null) {
            maybeThrowError(sampleSourceReader);
            return;
        }
        int length = this.sources.length;
        for (int i = 0; i < length; i++) {
            maybeThrowError(this.sources[i]);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.exoplayer.TrackRenderer
    public void onDisabled() throws ExoPlaybackException {
        this.enabledSource.disable(this.enabledSourceTrackIndex);
        this.enabledSource = null;
    }

    @Override // com.google.android.exoplayer.TrackRenderer
    protected void onReleased() throws ExoPlaybackException {
        int length = this.sources.length;
        for (int i = 0; i < length; i++) {
            this.sources[i].release();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.exoplayer.TrackRenderer
    public final int getTrackCount() {
        return this.handledSourceTrackIndices.length;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.exoplayer.TrackRenderer
    public final MediaFormat getFormat(int track) {
        return this.sources[this.handledSourceIndices[track]].getFormat(this.handledSourceTrackIndices[track]);
    }

    protected long shiftInputPosition(long positionUs) {
        return positionUs;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final int readSource(long positionUs, MediaFormatHolder formatHolder, SampleHolder sampleHolder) {
        return this.enabledSource.readData(this.enabledSourceTrackIndex, positionUs, formatHolder, sampleHolder);
    }

    private long checkForDiscontinuity(long positionUs) throws ExoPlaybackException {
        long readDiscontinuity = this.enabledSource.readDiscontinuity(this.enabledSourceTrackIndex);
        if (readDiscontinuity != Long.MIN_VALUE) {
            onDiscontinuity(readDiscontinuity);
            return readDiscontinuity;
        }
        return positionUs;
    }

    private void maybeThrowError(SampleSource.SampleSourceReader source) throws ExoPlaybackException {
        try {
            source.maybeThrowError();
        } catch (IOException e) {
            throw new ExoPlaybackException(e);
        }
    }
}
