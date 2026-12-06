package com.google.android.exoplayer.util;

/* loaded from: classes.dex */
public final class MpegAudioHeader {
    public int bitrate;
    public int channels;
    public int frameSize;
    public String mimeType;
    public int sampleRate;
    public int samplesPerFrame;
    public int version;
    private static final String[] MIME_TYPE_BY_LAYER = {"audio/mpeg-L1", "audio/mpeg-L2", "audio/mpeg"};
    private static final int[] SAMPLING_RATE_V1 = {44100, 48000, 32000};
    private static final int[] BITRATE_V1_L1 = {32, 64, 96, 128, 160, 192, 224, 256, 288, 320, 352, 384, 416, 448};
    private static final int[] BITRATE_V2_L1 = {32, 48, 56, 64, 80, 96, 112, 128, 144, 160, 176, 192, 224, 256};
    private static final int[] BITRATE_V1_L2 = {32, 48, 56, 64, 80, 96, 112, 128, 160, 192, 224, 256, 320, 384};
    private static final int[] BITRATE_V1_L3 = {32, 40, 48, 56, 64, 80, 96, 112, 128, 160, 192, 224, 256, 320};
    private static final int[] BITRATE_V2 = {8, 16, 24, 32, 40, 48, 56, 64, 80, 96, 112, 128, 144, 160};

    public static int getFrameSize(int header) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        if ((header & (-2097152)) != -2097152 || (i = (header >>> 19) & 3) == 1 || (i2 = (header >>> 17) & 3) == 0 || (i3 = (header >>> 12) & 15) == 0 || i3 == 15 || (i4 = (header >>> 10) & 3) == 3) {
            return -1;
        }
        int i6 = SAMPLING_RATE_V1[i4];
        if (i == 2) {
            i6 /= 2;
        } else if (i == 0) {
            i6 /= 4;
        }
        int i7 = (header >>> 9) & 1;
        if (i2 == 3) {
            return ((((i == 3 ? BITRATE_V1_L1[i3 - 1] : BITRATE_V2_L1[i3 - 1]) * 12000) / i6) + i7) * 4;
        }
        if (i != 3) {
            i5 = BITRATE_V2[i3 - 1];
        } else {
            i5 = i2 == 2 ? BITRATE_V1_L2[i3 - 1] : BITRATE_V1_L3[i3 - 1];
        }
        if (i == 3) {
            return ((i5 * 144000) / i6) + i7;
        }
        return (((i2 == 1 ? 72000 : 144000) * i5) / i6) + i7;
    }

    public static boolean populateHeader(int headerData, MpegAudioHeader header) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        if ((headerData & (-2097152)) != -2097152 || (i = (headerData >>> 19) & 3) == 1 || (i2 = (headerData >>> 17) & 3) == 0 || (i3 = (headerData >>> 12) & 15) == 0 || i3 == 15 || (i4 = (headerData >>> 10) & 3) == 3) {
            return false;
        }
        int i9 = SAMPLING_RATE_V1[i4];
        if (i == 2) {
            i5 = i9 / 2;
        } else if (i != 0) {
            i5 = i9;
        } else {
            i5 = i9 / 4;
        }
        int i10 = (headerData >>> 9) & 1;
        if (i2 == 3) {
            i6 = i == 3 ? BITRATE_V1_L1[i3 - 1] : BITRATE_V2_L1[i3 - 1];
            i7 = (((i6 * 12000) / i5) + i10) * 4;
            i8 = 384;
        } else {
            if (i != 3) {
                i6 = BITRATE_V2[i3 - 1];
                int i11 = i2 == 1 ? 576 : 1152;
                i7 = (((i2 == 1 ? 72000 : 144000) * i6) / i5) + i10;
                i8 = i11;
            } else {
                i6 = i2 == 2 ? BITRATE_V1_L2[i3 - 1] : BITRATE_V1_L3[i3 - 1];
                i7 = ((144000 * i6) / i5) + i10;
                i8 = 1152;
            }
        }
        header.setValues(i, MIME_TYPE_BY_LAYER[3 - i2], i7, i5, ((headerData >> 6) & 3) == 3 ? 1 : 2, i6 * 1000, i8);
        return true;
    }

    private void setValues(int version, String mimeType, int frameSize, int sampleRate, int channels, int bitrate, int samplesPerFrame) {
        this.version = version;
        this.mimeType = mimeType;
        this.frameSize = frameSize;
        this.sampleRate = sampleRate;
        this.channels = channels;
        this.bitrate = bitrate;
        this.samplesPerFrame = samplesPerFrame;
    }
}
