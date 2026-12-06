package com.google.android.exoplayer.util;

import android.support.v4.app.NotificationCompat;
import com.google.android.exoplayer.MediaFormat;
import java.nio.ByteBuffer;

/* loaded from: classes.dex */
public final class DtsUtil {
    private static final int[] CHANNELS_BY_AMODE = {1, 2, 2, 2, 2, 3, 3, 4, 4, 5, 6, 6, 6, 7, 8, 8};
    private static final int[] SAMPLE_RATE_BY_SFREQ = {-1, 8000, 16000, 32000, -1, -1, 11025, 22050, 44100, -1, -1, 12000, 24000, 48000, -1, -1};
    private static final int[] TWICE_BITRATE_KBPS_BY_RATE = {64, 112, 128, 192, 224, 256, 384, 448, NotificationCompat.FLAG_GROUP_SUMMARY, 640, 768, 896, 1024, 1152, 1280, 1536, 1920, 2048, 2304, 2560, 2688, 2816, 2823, 2944, 3072, 3840, 4096, 6144, 7680};
    private static final ParsableBitArray SCRATCH_BITS = new ParsableBitArray();

    public static MediaFormat parseDtsFormat(byte[] frame, String trackId, long durationUs, String language) {
        ParsableBitArray parsableBitArray = SCRATCH_BITS;
        parsableBitArray.reset(frame);
        parsableBitArray.skipBits(60);
        int i = CHANNELS_BY_AMODE[parsableBitArray.readBits(6)];
        int i2 = SAMPLE_RATE_BY_SFREQ[parsableBitArray.readBits(4)];
        int readBits = parsableBitArray.readBits(5);
        int[] iArr = TWICE_BITRATE_KBPS_BY_RATE;
        int i3 = readBits >= iArr.length ? -1 : (iArr[readBits] * 1000) / 2;
        parsableBitArray.skipBits(10);
        return MediaFormat.createAudioFormat(trackId, "audio/vnd.dts", i3, -1, durationUs, i + (parsableBitArray.readBits(2) > 0 ? 1 : 0), i2, null, language);
    }

    public static int parseDtsAudioSampleCount(byte[] data) {
        return ((((data[5] & 252) >> 2) | ((data[4] & 1) << 6)) + 1) * 32;
    }

    public static int parseDtsAudioSampleCount(ByteBuffer data) {
        int position = data.position();
        return ((((data.get(position + 5) & 252) >> 2) | ((data.get(position + 4) & 1) << 6)) + 1) * 32;
    }

    public static int getDtsFrameSize(byte[] data) {
        return (((data[7] & 240) >> 4) | ((data[5] & 2) << 12) | ((data[6] & 255) << 4)) + 1;
    }
}
