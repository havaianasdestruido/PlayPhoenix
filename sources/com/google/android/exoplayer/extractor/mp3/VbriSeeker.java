package com.google.android.exoplayer.extractor.mp3;

import com.google.android.exoplayer.extractor.mp3.Mp3Extractor;
import com.google.android.exoplayer.util.MpegAudioHeader;
import com.google.android.exoplayer.util.ParsableByteArray;
import com.google.android.exoplayer.util.Util;

/* loaded from: classes.dex */
final class VbriSeeker implements Mp3Extractor.Seeker {
    private final long durationUs;
    private final long[] positions;
    private final long[] timesUs;

    public static VbriSeeker create(MpegAudioHeader mpegAudioHeader, ParsableByteArray frame, long position, long inputLength) {
        int readUnsignedByte;
        frame.skipBytes(10);
        int readInt = frame.readInt();
        VbriSeeker vbriSeeker = null;
        if (readInt <= 0) {
            return null;
        }
        int i = mpegAudioHeader.sampleRate;
        long scaleLargeTimestamp = Util.scaleLargeTimestamp(readInt, 1000000 * (i >= 32000 ? 1152 : 576), i);
        int readUnsignedShort = frame.readUnsignedShort();
        int readUnsignedShort2 = frame.readUnsignedShort();
        int readUnsignedShort3 = frame.readUnsignedShort();
        frame.skipBytes(2);
        long j = position + mpegAudioHeader.frameSize;
        int i2 = readUnsignedShort + 1;
        long[] jArr = new long[i2];
        long[] jArr2 = new long[i2];
        jArr[0] = 0;
        jArr2[0] = j;
        long j2 = j;
        int i3 = 1;
        while (i3 < i2) {
            if (readUnsignedShort3 != 1) {
                if (readUnsignedShort3 == 2) {
                    readUnsignedByte = frame.readUnsignedShort();
                } else if (readUnsignedShort3 == 3) {
                    readUnsignedByte = frame.readUnsignedInt24();
                } else if (readUnsignedShort3 == 4) {
                    readUnsignedByte = frame.readUnsignedIntToInt();
                } else {
                    return vbriSeeker;
                }
            } else {
                readUnsignedByte = frame.readUnsignedByte();
            }
            long j3 = scaleLargeTimestamp;
            long j4 = j2 + (readUnsignedByte * readUnsignedShort2);
            int i4 = i2;
            int i5 = readUnsignedShort2;
            jArr[i3] = (i3 * j3) / readUnsignedShort;
            jArr2[i3] = inputLength == -1 ? j4 : Math.min(inputLength, j4);
            i3++;
            i2 = i4;
            j2 = j4;
            readUnsignedShort2 = i5;
            scaleLargeTimestamp = j3;
            vbriSeeker = null;
        }
        return new VbriSeeker(jArr, jArr2, scaleLargeTimestamp);
    }

    private VbriSeeker(long[] timesUs, long[] positions, long durationUs) {
        this.timesUs = timesUs;
        this.positions = positions;
        this.durationUs = durationUs;
    }

    @Override // com.google.android.exoplayer.extractor.SeekMap
    public boolean isSeekable() {
        return true;
    }

    @Override // com.google.android.exoplayer.extractor.SeekMap
    public long getPosition(long timeUs) {
        return this.positions[Util.binarySearchFloor(this.timesUs, timeUs, true, true)];
    }

    @Override // com.google.android.exoplayer.extractor.mp3.Mp3Extractor.Seeker
    public long getTimeUs(long position) {
        return this.timesUs[Util.binarySearchFloor(this.positions, position, true, true)];
    }

    @Override // com.google.android.exoplayer.extractor.mp3.Mp3Extractor.Seeker
    public long getDurationUs() {
        return this.durationUs;
    }
}
