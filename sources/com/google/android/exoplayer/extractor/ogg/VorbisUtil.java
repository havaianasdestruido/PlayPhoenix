package com.google.android.exoplayer.extractor.ogg;

import android.util.Log;
import com.google.android.exoplayer.ParserException;
import com.google.android.exoplayer.util.ParsableByteArray;
import java.util.Arrays;

/* loaded from: classes.dex */
final class VorbisUtil {
    public static int iLog(int x) {
        int i = 0;
        while (x > 0) {
            i++;
            x >>>= 1;
        }
        return i;
    }

    public static VorbisIdHeader readVorbisIdentificationHeader(ParsableByteArray headerData) throws ParserException {
        verifyVorbisHeaderCapturePattern(1, headerData, false);
        long readLittleEndianUnsignedInt = headerData.readLittleEndianUnsignedInt();
        int readUnsignedByte = headerData.readUnsignedByte();
        long readLittleEndianUnsignedInt2 = headerData.readLittleEndianUnsignedInt();
        int readLittleEndianInt = headerData.readLittleEndianInt();
        int readLittleEndianInt2 = headerData.readLittleEndianInt();
        int readLittleEndianInt3 = headerData.readLittleEndianInt();
        int readUnsignedByte2 = headerData.readUnsignedByte();
        return new VorbisIdHeader(readLittleEndianUnsignedInt, readUnsignedByte, readLittleEndianUnsignedInt2, readLittleEndianInt, readLittleEndianInt2, readLittleEndianInt3, (int) Math.pow(2.0d, readUnsignedByte2 & 15), (int) Math.pow(2.0d, (readUnsignedByte2 & 240) >> 4), (headerData.readUnsignedByte() & 1) > 0, Arrays.copyOf(headerData.data, headerData.limit()));
    }

    public static CommentHeader readVorbisCommentHeader(ParsableByteArray headerData) throws ParserException {
        verifyVorbisHeaderCapturePattern(3, headerData, false);
        String readString = headerData.readString((int) headerData.readLittleEndianUnsignedInt());
        int length = 11 + readString.length();
        long readLittleEndianUnsignedInt = headerData.readLittleEndianUnsignedInt();
        String[] strArr = new String[(int) readLittleEndianUnsignedInt];
        int i = length + 4;
        for (int i2 = 0; i2 < readLittleEndianUnsignedInt; i2++) {
            strArr[i2] = headerData.readString((int) headerData.readLittleEndianUnsignedInt());
            i = i + 4 + strArr[i2].length();
        }
        if ((headerData.readUnsignedByte() & 1) == 0) {
            throw new ParserException("framing bit expected to be set");
        }
        return new CommentHeader(readString, strArr, i + 1);
    }

    public static boolean verifyVorbisHeaderCapturePattern(int headerType, ParsableByteArray header, boolean quite) throws ParserException {
        if (header.readUnsignedByte() != headerType) {
            if (quite) {
                return false;
            }
            String valueOf = String.valueOf(Integer.toHexString(headerType));
            throw new ParserException(valueOf.length() != 0 ? "expected header type ".concat(valueOf) : new String("expected header type "));
        } else if (header.readUnsignedByte() != 118 || header.readUnsignedByte() != 111 || header.readUnsignedByte() != 114 || header.readUnsignedByte() != 98 || header.readUnsignedByte() != 105 || header.readUnsignedByte() != 115) {
            if (quite) {
                return false;
            }
            throw new ParserException("expected characters 'vorbis'");
        } else {
            return true;
        }
    }

    public static Mode[] readVorbisModes(ParsableByteArray headerData, int channels) throws ParserException {
        verifyVorbisHeaderCapturePattern(5, headerData, false);
        int readUnsignedByte = headerData.readUnsignedByte() + 1;
        VorbisBitArray vorbisBitArray = new VorbisBitArray(headerData.data);
        vorbisBitArray.skipBits(headerData.getPosition() * 8);
        for (int i = 0; i < readUnsignedByte; i++) {
            readBook(vorbisBitArray);
        }
        int readBits = vorbisBitArray.readBits(6) + 1;
        for (int i2 = 0; i2 < readBits; i2++) {
            if (vorbisBitArray.readBits(16) != 0) {
                throw new ParserException("placeholder of time domain transforms not zeroed out");
            }
        }
        readFloors(vorbisBitArray);
        readResidues(vorbisBitArray);
        readMappings(channels, vorbisBitArray);
        Mode[] readModes = readModes(vorbisBitArray);
        if (!vorbisBitArray.readBit()) {
            throw new ParserException("framing bit after modes not set as expected");
        }
        return readModes;
    }

    private static Mode[] readModes(VorbisBitArray bitArray) {
        int readBits = bitArray.readBits(6) + 1;
        Mode[] modeArr = new Mode[readBits];
        for (int i = 0; i < readBits; i++) {
            modeArr[i] = new Mode(bitArray.readBit(), bitArray.readBits(16), bitArray.readBits(16), bitArray.readBits(8));
        }
        return modeArr;
    }

    private static void readMappings(int channels, VorbisBitArray bitArray) throws ParserException {
        int i;
        int readBits = bitArray.readBits(6) + 1;
        for (int i2 = 0; i2 < readBits; i2++) {
            int readBits2 = bitArray.readBits(16);
            if (readBits2 == 0) {
                if (bitArray.readBit()) {
                    i = bitArray.readBits(4) + 1;
                } else {
                    i = 1;
                }
                if (bitArray.readBit()) {
                    int readBits3 = bitArray.readBits(8) + 1;
                    for (int i3 = 0; i3 < readBits3; i3++) {
                        int i4 = channels - 1;
                        bitArray.skipBits(iLog(i4));
                        bitArray.skipBits(iLog(i4));
                    }
                }
                if (bitArray.readBits(2) != 0) {
                    throw new ParserException("to reserved bits must be zero after mapping coupling steps");
                }
                if (i > 1) {
                    for (int i5 = 0; i5 < channels; i5++) {
                        bitArray.skipBits(4);
                    }
                }
                for (int i6 = 0; i6 < i; i6++) {
                    bitArray.skipBits(8);
                    bitArray.skipBits(8);
                    bitArray.skipBits(8);
                }
            } else {
                StringBuilder sb = new StringBuilder(52);
                sb.append("mapping type other than 0 not supported: ");
                sb.append(readBits2);
                Log.e("VorbisUtil", sb.toString());
            }
        }
    }

    private static void readResidues(VorbisBitArray bitArray) throws ParserException {
        int i;
        int readBits = bitArray.readBits(6) + 1;
        for (int i2 = 0; i2 < readBits; i2++) {
            if (bitArray.readBits(16) > 2) {
                throw new ParserException("residueType greater than 2 is not decodable");
            }
            bitArray.skipBits(24);
            bitArray.skipBits(24);
            bitArray.skipBits(24);
            int readBits2 = bitArray.readBits(6) + 1;
            bitArray.skipBits(8);
            int[] iArr = new int[readBits2];
            for (int i3 = 0; i3 < readBits2; i3++) {
                int readBits3 = bitArray.readBits(3);
                if (!bitArray.readBit()) {
                    i = 0;
                } else {
                    i = bitArray.readBits(5);
                }
                iArr[i3] = (i * 8) + readBits3;
            }
            for (int i4 = 0; i4 < readBits2; i4++) {
                for (int i5 = 0; i5 < 8; i5++) {
                    if ((iArr[i4] & (1 << i5)) != 0) {
                        bitArray.skipBits(8);
                    }
                }
            }
        }
    }

    private static void readFloors(VorbisBitArray bitArray) throws ParserException {
        int readBits = bitArray.readBits(6) + 1;
        for (int i = 0; i < readBits; i++) {
            int readBits2 = bitArray.readBits(16);
            if (readBits2 == 0) {
                bitArray.skipBits(8);
                bitArray.skipBits(16);
                bitArray.skipBits(16);
                bitArray.skipBits(6);
                bitArray.skipBits(8);
                int readBits3 = bitArray.readBits(4) + 1;
                for (int i2 = 0; i2 < readBits3; i2++) {
                    bitArray.skipBits(8);
                }
            } else if (readBits2 == 1) {
                int readBits4 = bitArray.readBits(5);
                int[] iArr = new int[readBits4];
                int i3 = -1;
                for (int i4 = 0; i4 < readBits4; i4++) {
                    iArr[i4] = bitArray.readBits(4);
                    if (iArr[i4] > i3) {
                        i3 = iArr[i4];
                    }
                }
                int i5 = i3 + 1;
                int[] iArr2 = new int[i5];
                for (int i6 = 0; i6 < i5; i6++) {
                    iArr2[i6] = bitArray.readBits(3) + 1;
                    int readBits5 = bitArray.readBits(2);
                    if (readBits5 > 0) {
                        bitArray.skipBits(8);
                    }
                    for (int i7 = 0; i7 < (1 << readBits5); i7++) {
                        bitArray.skipBits(8);
                    }
                }
                bitArray.skipBits(2);
                int readBits6 = bitArray.readBits(4);
                int i8 = 0;
                int i9 = 0;
                for (int i10 = 0; i10 < readBits4; i10++) {
                    i8 += iArr2[iArr[i10]];
                    while (i9 < i8) {
                        bitArray.skipBits(readBits6);
                        i9++;
                    }
                }
            } else {
                StringBuilder sb = new StringBuilder(52);
                sb.append("floor type greater than 1 not decodable: ");
                sb.append(readBits2);
                throw new ParserException(sb.toString());
            }
        }
    }

    private static CodeBook readBook(VorbisBitArray bitArray) throws ParserException {
        if (bitArray.readBits(24) != 5653314) {
            int position = bitArray.getPosition();
            StringBuilder sb = new StringBuilder(66);
            sb.append("expected code book to start with [0x56, 0x43, 0x42] at ");
            sb.append(position);
            throw new ParserException(sb.toString());
        }
        int readBits = bitArray.readBits(16);
        int readBits2 = bitArray.readBits(24);
        long[] jArr = new long[readBits2];
        boolean readBit = bitArray.readBit();
        long j = 0;
        if (!readBit) {
            boolean readBit2 = bitArray.readBit();
            for (int i = 0; i < readBits2; i++) {
                if (readBit2) {
                    if (bitArray.readBit()) {
                        jArr[i] = bitArray.readBits(5) + 1;
                    } else {
                        jArr[i] = 0;
                    }
                } else {
                    jArr[i] = bitArray.readBits(5) + 1;
                }
            }
        } else {
            int readBits3 = bitArray.readBits(5) + 1;
            int i2 = 0;
            while (i2 < readBits2) {
                int readBits4 = bitArray.readBits(iLog(readBits2 - i2));
                int i3 = i2;
                for (int i4 = 0; i4 < readBits4 && i3 < readBits2; i4++) {
                    jArr[i3] = readBits3;
                    i3++;
                }
                readBits3++;
                i2 = i3;
            }
        }
        int readBits5 = bitArray.readBits(4);
        if (readBits5 > 2) {
            StringBuilder sb2 = new StringBuilder(53);
            sb2.append("lookup type greater than 2 not decodable: ");
            sb2.append(readBits5);
            throw new ParserException(sb2.toString());
        }
        if (readBits5 == 1 || readBits5 == 2) {
            bitArray.skipBits(32);
            bitArray.skipBits(32);
            int readBits6 = bitArray.readBits(4) + 1;
            bitArray.skipBits(1);
            if (readBits5 == 1) {
                if (readBits != 0) {
                    j = mapType1QuantValues(readBits2, readBits);
                }
            } else {
                j = readBits2 * readBits;
            }
            bitArray.skipBits((int) (j * readBits6));
        }
        return new CodeBook(readBits, readBits2, jArr, readBits5, readBit);
    }

    private static long mapType1QuantValues(long entries, long dimension) {
        double d = dimension;
        Double.isNaN(d);
        return (long) Math.floor(Math.pow(entries, 1.0d / d));
    }

    /* loaded from: classes.dex */
    public static final class CodeBook {
        public final int dimensions;
        public final int entries;
        public final boolean isOrdered;
        public final long[] lengthMap;
        public final int lookupType;

        public CodeBook(int dimensions, int entries, long[] lengthMap, int lookupType, boolean isOrdered) {
            this.dimensions = dimensions;
            this.entries = entries;
            this.lengthMap = lengthMap;
            this.lookupType = lookupType;
            this.isOrdered = isOrdered;
        }
    }

    /* loaded from: classes.dex */
    public static final class CommentHeader {
        public final String[] comments;
        public final int length;
        public final String vendor;

        public CommentHeader(String vendor, String[] comments, int length) {
            this.vendor = vendor;
            this.comments = comments;
            this.length = length;
        }
    }

    /* loaded from: classes.dex */
    public static final class VorbisIdHeader {
        public final int bitrateMax;
        public final int bitrateMin;
        public final int bitrateNominal;
        public final int blockSize0;
        public final int blockSize1;
        public final int channels;
        public final byte[] data;
        public final boolean framingFlag;
        public final long sampleRate;
        public final long version;

        public VorbisIdHeader(long version, int channels, long sampleRate, int bitrateMax, int bitrateNominal, int bitrateMin, int blockSize0, int blockSize1, boolean framingFlag, byte[] data) {
            this.version = version;
            this.channels = channels;
            this.sampleRate = sampleRate;
            this.bitrateMax = bitrateMax;
            this.bitrateNominal = bitrateNominal;
            this.bitrateMin = bitrateMin;
            this.blockSize0 = blockSize0;
            this.blockSize1 = blockSize1;
            this.framingFlag = framingFlag;
            this.data = data;
        }
    }

    /* loaded from: classes.dex */
    public static final class Mode {
        public final boolean blockFlag;
        public final int mapping;
        public final int transformType;
        public final int windowType;

        public Mode(boolean blockFlag, int windowType, int transformType, int mapping) {
            this.blockFlag = blockFlag;
            this.windowType = windowType;
            this.transformType = transformType;
            this.mapping = mapping;
        }
    }
}
