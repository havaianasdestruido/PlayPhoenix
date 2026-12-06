package com.google.android.exoplayer.extractor.mp3;

import com.google.android.exoplayer.extractor.mp3.Mp3Extractor;
import com.google.android.exoplayer.util.MpegAudioHeader;
import com.google.android.exoplayer.util.ParsableByteArray;
import com.google.android.exoplayer.util.Util;

/* loaded from: classes.dex */
final class XingSeeker implements Mp3Extractor.Seeker {
    private final long durationUs;
    private final long firstFramePosition;
    private final int headerSize;
    private final long inputLength;
    private final long sizeBytes;
    private final long[] tableOfContents;

    public static XingSeeker create(MpegAudioHeader mpegAudioHeader, ParsableByteArray frame, long position, long inputLength) {
        int readUnsignedIntToInt;
        int i = mpegAudioHeader.samplesPerFrame;
        int i2 = mpegAudioHeader.sampleRate;
        long j = position + mpegAudioHeader.frameSize;
        int readInt = frame.readInt();
        if ((readInt & 1) != 1 || (readUnsignedIntToInt = frame.readUnsignedIntToInt()) == 0) {
            return null;
        }
        long scaleLargeTimestamp = Util.scaleLargeTimestamp(readUnsignedIntToInt, i * 1000000, i2);
        if ((readInt & 6) != 6) {
            return new XingSeeker(j, scaleLargeTimestamp, inputLength);
        }
        long readUnsignedIntToInt2 = frame.readUnsignedIntToInt();
        frame.skipBytes(1);
        long[] jArr = new long[99];
        for (int i3 = 0; i3 < 99; i3++) {
            jArr[i3] = frame.readUnsignedByte();
        }
        return new XingSeeker(j, scaleLargeTimestamp, inputLength, jArr, readUnsignedIntToInt2, mpegAudioHeader.frameSize);
    }

    private XingSeeker(long firstFramePosition, long durationUs, long inputLength) {
        this(firstFramePosition, durationUs, inputLength, null, 0L, 0);
    }

    private XingSeeker(long firstFramePosition, long durationUs, long inputLength, long[] tableOfContents, long sizeBytes, int headerSize) {
        this.firstFramePosition = firstFramePosition;
        this.durationUs = durationUs;
        this.inputLength = inputLength;
        this.tableOfContents = tableOfContents;
        this.sizeBytes = sizeBytes;
        this.headerSize = headerSize;
    }

    @Override // com.google.android.exoplayer.extractor.SeekMap
    public boolean isSeekable() {
        return this.tableOfContents != null;
    }

    @Override // com.google.android.exoplayer.extractor.SeekMap
    public long getPosition(long timeUs) {
        if (!isSeekable()) {
            return this.firstFramePosition;
        }
        float f = (((float) timeUs) * 100.0f) / ((float) this.durationUs);
        float f2 = 256.0f;
        if (f <= 0.0f) {
            f2 = 0.0f;
        } else if (f < 100.0f) {
            int i = (int) f;
            float f3 = i != 0 ? (float) this.tableOfContents[i - 1] : 0.0f;
            if (i < 99) {
                f2 = (float) this.tableOfContents[i];
            }
            f2 = ((f2 - f3) * (f - i)) + f3;
        }
        double d = f2;
        Double.isNaN(d);
        double d2 = this.sizeBytes;
        Double.isNaN(d2);
        long round = Math.round(d * 0.00390625d * d2);
        long j = this.firstFramePosition;
        long j2 = round + j;
        long j3 = this.inputLength;
        return Math.min(j2, j3 != -1 ? j3 - 1 : ((j - this.headerSize) + this.sizeBytes) - 1);
    }

    @Override // com.google.android.exoplayer.extractor.mp3.Mp3Extractor.Seeker
    public long getTimeUs(long position) {
        long j = 0;
        if (isSeekable()) {
            long j2 = this.firstFramePosition;
            if (position >= j2) {
                double d = position - j2;
                Double.isNaN(d);
                double d2 = this.sizeBytes;
                Double.isNaN(d2);
                double d3 = (d * 256.0d) / d2;
                int binarySearchFloor = Util.binarySearchFloor(this.tableOfContents, (long) d3, true, false) + 1;
                long timeUsForTocPosition = getTimeUsForTocPosition(binarySearchFloor);
                long j3 = binarySearchFloor == 0 ? 0L : this.tableOfContents[binarySearchFloor - 1];
                long j4 = binarySearchFloor == 99 ? 256L : this.tableOfContents[binarySearchFloor];
                long timeUsForTocPosition2 = getTimeUsForTocPosition(binarySearchFloor + 1);
                if (j4 != j3) {
                    double d4 = timeUsForTocPosition2 - timeUsForTocPosition;
                    double d5 = j3;
                    Double.isNaN(d5);
                    Double.isNaN(d4);
                    double d6 = d4 * (d3 - d5);
                    double d7 = j4 - j3;
                    Double.isNaN(d7);
                    j = (long) (d6 / d7);
                }
                return timeUsForTocPosition + j;
            }
        }
        return 0L;
    }

    @Override // com.google.android.exoplayer.extractor.mp3.Mp3Extractor.Seeker
    public long getDurationUs() {
        return this.durationUs;
    }

    private long getTimeUsForTocPosition(int tocPosition) {
        return (this.durationUs * tocPosition) / 100;
    }
}
