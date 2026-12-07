package com.google.android.exoplayer.util;

import android.util.Log;
import java.nio.ByteBuffer;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class NalUnitUtil {
    public static final byte[] NAL_START_CODE = {0, 0, 0, 1};
    public static final float[] ASPECT_RATIO_IDC_VALUES = {1.0f, 1.0f, 1.0909091f, 0.90909094f, 1.4545455f, 1.2121212f, 2.1818182f, 1.8181819f, 2.909091f, 2.4242425f, 1.6363636f, 1.3636364f, 1.939394f, 1.6161616f, 1.3333334f, 1.5f, 2.0f};
    private static final Object scratchEscapePositionsLock = new Object();
    private static int[] scratchEscapePositions = new int[10];

    /* loaded from: classes.dex */
    public static final class SpsData {
        public final boolean deltaPicOrderAlwaysZeroFlag;
        public final boolean frameMbsOnlyFlag;
        public final int frameNumLength;
        public final int height;
        public final int picOrderCntLsbLength;
        public final int picOrderCountType;
        public final float pixelWidthAspectRatio;
        public final boolean separateColorPlaneFlag;
        public final int seqParameterSetId;
        public final int width;

        public SpsData(int seqParameterSetId, int width, int height, float pixelWidthAspectRatio, boolean separateColorPlaneFlag, boolean frameMbsOnlyFlag, int frameNumLength, int picOrderCountType, int picOrderCntLsbLength, boolean deltaPicOrderAlwaysZeroFlag) {
            this.seqParameterSetId = seqParameterSetId;
            this.width = width;
            this.height = height;
            this.pixelWidthAspectRatio = pixelWidthAspectRatio;
            this.separateColorPlaneFlag = separateColorPlaneFlag;
            this.frameMbsOnlyFlag = frameMbsOnlyFlag;
            this.frameNumLength = frameNumLength;
            this.picOrderCountType = picOrderCountType;
            this.picOrderCntLsbLength = picOrderCntLsbLength;
            this.deltaPicOrderAlwaysZeroFlag = deltaPicOrderAlwaysZeroFlag;
        }
    }

    /* loaded from: classes.dex */
    public static final class PpsData {
        public final boolean bottomFieldPicOrderInFramePresentFlag;
        public final int picParameterSetId;
        public final int seqParameterSetId;

        public PpsData(int picParameterSetId, int seqParameterSetId, boolean bottomFieldPicOrderInFramePresentFlag) {
            this.picParameterSetId = picParameterSetId;
            this.seqParameterSetId = seqParameterSetId;
            this.bottomFieldPicOrderInFramePresentFlag = bottomFieldPicOrderInFramePresentFlag;
        }
    }

    public static int unescapeStream(byte[] data, int limit) {
        int i;
        synchronized (scratchEscapePositionsLock) {
            int i2 = 0;
            int i3 = 0;
            while (i2 < limit) {
                try {
                    i2 = findNextUnescapeIndex(data, i2, limit);
                    if (i2 < limit) {
                        if (scratchEscapePositions.length <= i3) {
                            scratchEscapePositions = Arrays.copyOf(scratchEscapePositions, scratchEscapePositions.length * 2);
                        }
                        scratchEscapePositions[i3] = i2;
                        i2 += 3;
                        i3++;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            i = limit - i3;
            int i4 = 0;
            int i5 = 0;
            for (int i6 = 0; i6 < i3; i6++) {
                int i7 = scratchEscapePositions[i6] - i5;
                System.arraycopy(data, i5, data, i4, i7);
                int i8 = i4 + i7;
                int i9 = i8 + 1;
                data[i8] = 0;
                i4 = i9 + 1;
                data[i9] = 0;
                i5 += i7 + 3;
            }
            System.arraycopy(data, i5, data, i4, i - i4);
        }
        return i;
    }

    public static void discardToSps(ByteBuffer data) {
        int position = data.position();
        int i = 0;
        int i2 = 0;
        while (true) {
            int i3 = i + 1;
            if (i3 < position) {
                int i4 = data.get(i) & 255;
                if (i2 == 3) {
                    if (i4 == 1 && (data.get(i3) & 31) == 7) {
                        ByteBuffer duplicate = data.duplicate();
                        duplicate.position(i - 3);
                        duplicate.limit(position);
                        data.position(0);
                        data.put(duplicate);
                        return;
                    }
                } else if (i4 == 0) {
                    i2++;
                }
                if (i4 != 0) {
                    i2 = 0;
                }
                i = i3;
            } else {
                data.clear();
                return;
            }
        }
    }

    public static byte[] parseChildNalUnit(ParsableByteArray atom) {
        int readUnsignedShort = atom.readUnsignedShort();
        int position = atom.getPosition();
        atom.skipBytes(readUnsignedShort);
        return CodecSpecificDataUtil.buildNalUnit(atom.data, position, readUnsignedShort);
    }

    public static int getNalUnitType(byte[] data, int offset) {
        return data[offset + 3] & 31;
    }

    public static int getH265NalUnitType(byte[] data, int offset) {
        return (data[offset + 3] & 126) >> 1;
    }

    public static SpsData parseSpsNalUnit(ParsableBitArray data) {
        int readUnsignedExpGolombCodedInt;
        boolean z;
        boolean z2;
        int i;
        int i2;
        boolean z3;
        int i3;
        int i4;
        float f = 0.0f;
        int i5;
        int i6;
        int readBits = data.readBits(8);
        data.skipBits(16);
        int readUnsignedExpGolombCodedInt2 = data.readUnsignedExpGolombCodedInt();
        if (readBits == 100 || readBits == 110 || readBits == 122 || readBits == 244 || readBits == 44 || readBits == 83 || readBits == 86 || readBits == 118 || readBits == 128 || readBits == 138) {
            readUnsignedExpGolombCodedInt = data.readUnsignedExpGolombCodedInt();
            if (readUnsignedExpGolombCodedInt != 3) {
                z = false;
            } else {
                z = data.readBit();
            }
            data.readUnsignedExpGolombCodedInt();
            data.readUnsignedExpGolombCodedInt();
            data.skipBits(1);
            if (data.readBit()) {
                int i7 = readUnsignedExpGolombCodedInt != 3 ? 8 : 12;
                int i8 = 0;
                while (i8 < i7) {
                    if (data.readBit()) {
                        skipScalingList(data, i8 < 6 ? 16 : 64);
                    }
                    i8++;
                }
            }
            z2 = z;
        } else {
            readUnsignedExpGolombCodedInt = 1;
            z2 = false;
        }
        int readUnsignedExpGolombCodedInt3 = data.readUnsignedExpGolombCodedInt() + 4;
        int readUnsignedExpGolombCodedInt4 = data.readUnsignedExpGolombCodedInt();
        if (readUnsignedExpGolombCodedInt4 == 0) {
            i = readUnsignedExpGolombCodedInt2;
            i2 = data.readUnsignedExpGolombCodedInt() + 4;
            z3 = false;
        } else if (readUnsignedExpGolombCodedInt4 != 1) {
            i = readUnsignedExpGolombCodedInt2;
            i2 = 0;
            z3 = false;
        } else {
            boolean readBit = data.readBit();
            data.readSignedExpGolombCodedInt();
            data.readSignedExpGolombCodedInt();
            long readUnsignedExpGolombCodedInt5 = data.readUnsignedExpGolombCodedInt();
            int i9 = 0;
            while (true) {
                i = readUnsignedExpGolombCodedInt2;
                if (i9 >= readUnsignedExpGolombCodedInt5) {
                    break;
                }
                data.readUnsignedExpGolombCodedInt();
                i9++;
                readUnsignedExpGolombCodedInt2 = i;
            }
            z3 = readBit;
            i2 = 0;
        }
        data.readUnsignedExpGolombCodedInt();
        data.skipBits(1);
        int readUnsignedExpGolombCodedInt6 = data.readUnsignedExpGolombCodedInt() + 1;
        boolean readBit2 = data.readBit();
        int readUnsignedExpGolombCodedInt7 = (2 - (readBit2 ? 1 : 0)) * (data.readUnsignedExpGolombCodedInt() + 1);
        if (!readBit2) {
            data.skipBits(1);
        }
        data.skipBits(1);
        int i10 = readUnsignedExpGolombCodedInt6 * 16;
        int i11 = readUnsignedExpGolombCodedInt7 * 16;
        if (!data.readBit()) {
            i3 = i10;
            i4 = i11;
        } else {
            int readUnsignedExpGolombCodedInt8 = data.readUnsignedExpGolombCodedInt();
            int readUnsignedExpGolombCodedInt9 = data.readUnsignedExpGolombCodedInt();
            int readUnsignedExpGolombCodedInt10 = data.readUnsignedExpGolombCodedInt();
            int readUnsignedExpGolombCodedInt11 = data.readUnsignedExpGolombCodedInt();
            if (readUnsignedExpGolombCodedInt == 0) {
                i6 = 2 - (readBit2 ? 1 : 0);
                i5 = 1;
            } else {
                i5 = readUnsignedExpGolombCodedInt == 3 ? 1 : 2;
                i6 = (2 - (readBit2 ? 1 : 0)) * (readUnsignedExpGolombCodedInt == 1 ? 2 : 1);
            }
            i3 = i10 - ((readUnsignedExpGolombCodedInt8 + readUnsignedExpGolombCodedInt9) * i5);
            i4 = i11 - ((readUnsignedExpGolombCodedInt10 + readUnsignedExpGolombCodedInt11) * i6);
        }
        float f2 = 1.0f;
        if (data.readBit() && data.readBit()) {
            int readBits2 = data.readBits(8);
            if (readBits2 == 255) {
                int readBits3 = data.readBits(16);
                int readBits4 = data.readBits(16);
                if (readBits3 != 0 && readBits4 != 0) {
                    f2 = readBits3 / readBits4;
                }
                f = f2;
            } else {
                float[] fArr = ASPECT_RATIO_IDC_VALUES;
                if (readBits2 < fArr.length) {
                    f = fArr[readBits2];
                } else {
                    StringBuilder sb = new StringBuilder(46);
                    sb.append("Unexpected aspect_ratio_idc value: ");
                    sb.append(readBits2);
                    Log.w("NalUnitUtil", sb.toString());
                }
            }
            return new SpsData(i, i3, i4, f, z2, readBit2, readUnsignedExpGolombCodedInt3, readUnsignedExpGolombCodedInt4, i2, z3);
        }
        f = 1.0f;
        return new SpsData(i, i3, i4, f, z2, readBit2, readUnsignedExpGolombCodedInt3, readUnsignedExpGolombCodedInt4, i2, z3);
    }

    public static PpsData parsePpsNalUnit(ParsableBitArray data) {
        int readUnsignedExpGolombCodedInt = data.readUnsignedExpGolombCodedInt();
        int readUnsignedExpGolombCodedInt2 = data.readUnsignedExpGolombCodedInt();
        data.skipBits(1);
        return new PpsData(readUnsignedExpGolombCodedInt, readUnsignedExpGolombCodedInt2, data.readBit());
    }

    public static int findNalUnit(byte[] data, int startOffset, int endOffset, boolean[] prefixFlags) {
        boolean z;
        boolean z2;
        int i = endOffset - startOffset;
        Assertions.checkState(i >= 0);
        if (i == 0) {
            return endOffset;
        }
        if (prefixFlags != null) {
            if (prefixFlags[0]) {
                clearPrefixFlags(prefixFlags);
                return startOffset - 3;
            } else if (i > 1 && prefixFlags[1] && data[startOffset] == 1) {
                clearPrefixFlags(prefixFlags);
                return startOffset - 2;
            } else if (i > 2 && prefixFlags[2] && data[startOffset] == 0 && data[startOffset + 1] == 1) {
                clearPrefixFlags(prefixFlags);
                return startOffset - 1;
            }
        }
        int i2 = endOffset - 1;
        int i3 = startOffset + 2;
        while (i3 < i2) {
            if ((data[i3] & 254) == 0) {
                int i4 = i3 - 2;
                if (data[i4] == 0 && data[i3 - 1] == 0 && data[i3] == 1) {
                    if (prefixFlags != null) {
                        clearPrefixFlags(prefixFlags);
                    }
                    return i4;
                }
                i3 -= 2;
            }
            i3 += 3;
        }
        if (prefixFlags != null) {
            if (i > 2) {
                z = data[endOffset + (-3)] == 0 && data[endOffset + (-2)] == 0 && data[i2] == 1;
            } else if (i == 2) {
                z = prefixFlags[2] && data[endOffset + (-2)] == 0 && data[i2] == 1;
            } else {
                z = prefixFlags[1] && data[i2] == 1;
            }
            prefixFlags[0] = z;
            if (i > 1) {
                z2 = data[endOffset + (-2)] == 0 && data[i2] == 0;
            } else {
                z2 = prefixFlags[2] && data[i2] == 0;
            }
            prefixFlags[1] = z2;
            prefixFlags[2] = data[i2] == 0;
        }
        return endOffset;
    }

    public static void clearPrefixFlags(boolean[] prefixFlags) {
        prefixFlags[0] = false;
        prefixFlags[1] = false;
        prefixFlags[2] = false;
    }

    private static int findNextUnescapeIndex(byte[] bytes, int offset, int limit) {
        while (offset < limit - 2) {
            if (bytes[offset] != 0 || bytes[offset + 1] != 0 || bytes[offset + 2] != 3) {
                offset++;
            } else {
                return offset;
            }
        }
        return limit;
    }

    private static void skipScalingList(ParsableBitArray bitArray, int size) {
        int i = 8;
        int i2 = 8;
        for (int i3 = 0; i3 < size; i3++) {
            if (i != 0) {
                i = ((bitArray.readSignedExpGolombCodedInt() + i2) + 256) % 256;
            }
            if (i != 0) {
                i2 = i;
            }
        }
    }
}
