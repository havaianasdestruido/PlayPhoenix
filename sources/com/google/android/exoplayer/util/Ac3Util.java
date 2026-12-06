package com.google.android.exoplayer.util;

import android.support.v4.app.NotificationCompat;
import com.google.android.exoplayer.MediaFormat;
import java.nio.ByteBuffer;

/* loaded from: classes.dex */
public final class Ac3Util {
    private static final int[] BLOCKS_PER_SYNCFRAME_BY_NUMBLKSCOD = {1, 2, 3, 6};
    private static final int[] SAMPLE_RATE_BY_FSCOD = {48000, 44100, 32000};
    private static final int[] SAMPLE_RATE_BY_FSCOD2 = {24000, 22050, 16000};
    private static final int[] CHANNEL_COUNT_BY_ACMOD = {2, 1, 2, 3, 3, 4, 4, 5};
    private static final int[] BITRATE_BY_HALF_FRMSIZECOD = {32, 40, 48, 56, 64, 80, 96, 112, 128, 160, 192, 224, 256, 320, 384, 448, NotificationCompat.FLAG_GROUP_SUMMARY, 576, 640};
    private static final int[] SYNCFRAME_SIZE_WORDS_BY_HALF_FRMSIZECOD_44_1 = {69, 87, 104, 121, 139, 174, 208, 243, 278, 348, 417, 487, 557, 696, 835, 975, 1114, 1253, 1393};

    public static MediaFormat parseAc3AnnexFFormat(ParsableByteArray data, String trackId, long durationUs, String language) {
        int i;
        int i2 = SAMPLE_RATE_BY_FSCOD[(data.readUnsignedByte() & 192) >> 6];
        int readUnsignedByte = data.readUnsignedByte();
        int i3 = CHANNEL_COUNT_BY_ACMOD[(readUnsignedByte & 56) >> 3];
        if ((readUnsignedByte & 4) == 0) {
            i = i3;
        } else {
            i = i3 + 1;
        }
        return MediaFormat.createAudioFormat(trackId, "audio/ac3", -1, -1, durationUs, i, i2, null, language);
    }

    public static MediaFormat parseEAc3AnnexFFormat(ParsableByteArray data, String trackId, long durationUs, String language) {
        int i;
        data.skipBytes(2);
        int i2 = SAMPLE_RATE_BY_FSCOD[(data.readUnsignedByte() & 192) >> 6];
        int readUnsignedByte = data.readUnsignedByte();
        int i3 = CHANNEL_COUNT_BY_ACMOD[(readUnsignedByte & 14) >> 1];
        if ((readUnsignedByte & 1) == 0) {
            i = i3;
        } else {
            i = i3 + 1;
        }
        return MediaFormat.createAudioFormat(trackId, "audio/eac3", -1, -1, durationUs, i, i2, null, language);
    }

    public static MediaFormat parseAc3SyncframeFormat(ParsableBitArray data, String trackId, long durationUs, String language) {
        data.skipBits(32);
        int readBits = data.readBits(2);
        data.skipBits(14);
        int readBits2 = data.readBits(3);
        if ((readBits2 & 1) != 0 && readBits2 != 1) {
            data.skipBits(2);
        }
        if ((readBits2 & 4) != 0) {
            data.skipBits(2);
        }
        if (readBits2 == 2) {
            data.skipBits(2);
        }
        return MediaFormat.createAudioFormat(trackId, "audio/ac3", -1, -1, durationUs, CHANNEL_COUNT_BY_ACMOD[readBits2] + (data.readBit() ? 1 : 0), SAMPLE_RATE_BY_FSCOD[readBits], null, language);
    }

    public static MediaFormat parseEac3SyncframeFormat(ParsableBitArray data, String trackId, long durationUs, String language) {
        int i;
        data.skipBits(32);
        int readBits = data.readBits(2);
        if (readBits == 3) {
            i = SAMPLE_RATE_BY_FSCOD2[data.readBits(2)];
        } else {
            data.skipBits(2);
            i = SAMPLE_RATE_BY_FSCOD[readBits];
        }
        return MediaFormat.createAudioFormat(trackId, "audio/eac3", -1, -1, durationUs, CHANNEL_COUNT_BY_ACMOD[data.readBits(3)] + (data.readBit() ? 1 : 0), i, null, language);
    }

    public static int parseAc3SyncframeSize(byte[] data) {
        return getAc3SyncframeSize((data[4] & 192) >> 6, data[4] & 63);
    }

    public static int parseEAc3SyncframeSize(byte[] data) {
        return (((data[2] & 7) << 8) + (data[3] & 255) + 1) * 2;
    }

    public static int getAc3SyncframeAudioSampleCount() {
        return 1536;
    }

    public static int parseEAc3SyncframeAudioSampleCount(byte[] data) {
        return (((data[4] & 192) >> 6) != 3 ? BLOCKS_PER_SYNCFRAME_BY_NUMBLKSCOD[(data[4] & 48) >> 4] : 6) * 256;
    }

    public static int parseEAc3SyncframeAudioSampleCount(ByteBuffer buffer) {
        return (((buffer.get(buffer.position() + 4) & 192) >> 6) != 3 ? BLOCKS_PER_SYNCFRAME_BY_NUMBLKSCOD[(buffer.get(buffer.position() + 4) & 48) >> 4] : 6) * 256;
    }

    private static int getAc3SyncframeSize(int fscod, int frmsizecod) {
        int i = SAMPLE_RATE_BY_FSCOD[fscod];
        if (i == 44100) {
            return (SYNCFRAME_SIZE_WORDS_BY_HALF_FRMSIZECOD_44_1[frmsizecod / 2] + (frmsizecod % 2)) * 2;
        }
        int i2 = BITRATE_BY_HALF_FRMSIZECOD[frmsizecod / 2];
        if (i == 32000) {
            return i2 * 6;
        }
        return i2 * 4;
    }
}
