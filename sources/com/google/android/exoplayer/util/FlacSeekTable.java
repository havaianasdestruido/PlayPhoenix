package com.google.android.exoplayer.util;

import com.google.android.exoplayer.extractor.SeekMap;

/* loaded from: classes.dex */
public final class FlacSeekTable {
    private final long[] offsets;
    private final long[] sampleNumbers;

    public static FlacSeekTable parseSeekTable(ParsableByteArray data) {
        data.skipBytes(1);
        int readUnsignedInt24 = data.readUnsignedInt24() / 18;
        long[] jArr = new long[readUnsignedInt24];
        long[] jArr2 = new long[readUnsignedInt24];
        for (int i = 0; i < readUnsignedInt24; i++) {
            jArr[i] = data.readLong();
            jArr2[i] = data.readLong();
            data.skipBytes(2);
        }
        return new FlacSeekTable(jArr, jArr2);
    }

    private FlacSeekTable(long[] sampleNumbers, long[] offsets) {
        this.sampleNumbers = sampleNumbers;
        this.offsets = offsets;
    }

    public SeekMap createSeekMap(final long firstFrameOffset, final long sampleRate) {
        return new SeekMap() { // from class: com.google.android.exoplayer.util.FlacSeekTable.1
            @Override // com.google.android.exoplayer.extractor.SeekMap
            public boolean isSeekable() {
                return true;
            }

            @Override // com.google.android.exoplayer.extractor.SeekMap
            public long getPosition(long timeUs) {
                return firstFrameOffset + FlacSeekTable.this.offsets[Util.binarySearchFloor(FlacSeekTable.this.sampleNumbers, (timeUs * sampleRate) / 1000000, true, true)];
            }
        };
    }
}
