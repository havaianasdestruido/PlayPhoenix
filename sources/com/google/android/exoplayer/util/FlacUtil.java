package com.google.android.exoplayer.util;

/* loaded from: classes.dex */
public final class FlacUtil {
    public static long extractSampleTimestamp(FlacStreamInfo streamInfo, ParsableByteArray frameData) {
        frameData.skipBytes(4);
        long readUTF8EncodedLong = frameData.readUTF8EncodedLong();
        if (streamInfo.minBlockSize == streamInfo.maxBlockSize) {
            readUTF8EncodedLong *= streamInfo.minBlockSize;
        }
        return (readUTF8EncodedLong * 1000000) / streamInfo.sampleRate;
    }
}
