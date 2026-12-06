package com.google.android.exoplayer.extractor.mp3;

import android.util.Pair;
import com.google.android.exoplayer.extractor.ExtractorInput;
import com.google.android.exoplayer.extractor.GaplessInfo;
import com.google.android.exoplayer.util.ParsableByteArray;
import com.google.android.exoplayer.util.Util;
import java.io.IOException;
import java.nio.charset.Charset;

/* loaded from: classes.dex */
final class Id3Util {
    private static final int ID3_TAG = Util.getIntegerCodeForString("ID3");
    private static final Charset[] CHARSET_BY_ENCODING = {Charset.forName("ISO-8859-1"), Charset.forName("UTF-16LE"), Charset.forName("UTF-16BE"), Charset.forName("UTF-8")};

    public static GaplessInfo parseId3(ExtractorInput input) throws IOException, InterruptedException {
        ParsableByteArray parsableByteArray = new ParsableByteArray(10);
        GaplessInfo gaplessInfo = null;
        int i = 0;
        while (true) {
            input.peekFully(parsableByteArray.data, 0, 10);
            parsableByteArray.setPosition(0);
            if (parsableByteArray.readUnsignedInt24() == ID3_TAG) {
                int readUnsignedByte = parsableByteArray.readUnsignedByte();
                int readUnsignedByte2 = parsableByteArray.readUnsignedByte();
                int readUnsignedByte3 = parsableByteArray.readUnsignedByte();
                int readSynchSafeInt = parsableByteArray.readSynchSafeInt();
                if (gaplessInfo == null && canParseMetadata(readUnsignedByte, readUnsignedByte2, readUnsignedByte3, readSynchSafeInt)) {
                    byte[] bArr = new byte[readSynchSafeInt];
                    input.peekFully(bArr, 0, readSynchSafeInt);
                    gaplessInfo = parseGaplessInfo(new ParsableByteArray(bArr), readUnsignedByte, readUnsignedByte3);
                } else {
                    input.advancePeekPosition(readSynchSafeInt);
                }
                i += readSynchSafeInt + 10;
            } else {
                input.resetPeekPosition();
                input.advancePeekPosition(i);
                return gaplessInfo;
            }
        }
    }

    private static boolean canParseMetadata(int majorVersion, int minorVersion, int flags, int length) {
        return minorVersion != 255 && majorVersion >= 2 && majorVersion <= 4 && length <= 3145728 && (majorVersion != 2 || ((flags & 63) == 0 && (flags & 64) == 0)) && ((majorVersion != 3 || (flags & 31) == 0) && (majorVersion != 4 || (flags & 15) == 0));
    }

    private static GaplessInfo parseGaplessInfo(ParsableByteArray frame, int version, int flags) {
        int readSynchSafeInt;
        GaplessInfo createFromComment;
        int readUnsignedIntToInt;
        unescape(frame, version, flags);
        frame.setPosition(0);
        if (version == 3 && (flags & 64) != 0) {
            if (frame.bytesLeft() < 4 || (readUnsignedIntToInt = frame.readUnsignedIntToInt()) > frame.bytesLeft()) {
                return null;
            }
            if (readUnsignedIntToInt >= 6) {
                frame.skipBytes(2);
                int readUnsignedIntToInt2 = frame.readUnsignedIntToInt();
                frame.setPosition(4);
                frame.setLimit(frame.limit() - readUnsignedIntToInt2);
                if (frame.bytesLeft() < readUnsignedIntToInt) {
                    return null;
                }
            }
            frame.skipBytes(readUnsignedIntToInt);
        } else if (version == 4 && (flags & 64) != 0) {
            if (frame.bytesLeft() < 4 || (readSynchSafeInt = frame.readSynchSafeInt()) < 6 || readSynchSafeInt > frame.bytesLeft() + 4) {
                return null;
            }
            frame.setPosition(readSynchSafeInt);
        }
        while (true) {
            Pair<String, String> findNextComment = findNextComment(version, frame);
            if (findNextComment == null) {
                return null;
            }
            if (((String) findNextComment.first).length() > 3 && (createFromComment = GaplessInfo.createFromComment(((String) findNextComment.first).substring(3), (String) findNextComment.second)) != null) {
                return createFromComment;
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:58:0x00b5, code lost:
        return null;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static android.util.Pair<java.lang.String, java.lang.String> findNextComment(int r9, com.google.android.exoplayer.util.ParsableByteArray r10) {
        /*
        L0:
            r0 = 0
            r1 = 3
            java.lang.String r2 = "US-ASCII"
            r3 = 1
            r4 = 2
            r5 = 0
            if (r9 != r4) goto L3b
            int r6 = r10.bytesLeft()
            r7 = 6
            if (r6 >= r7) goto L11
            return r5
        L11:
            java.nio.charset.Charset r2 = java.nio.charset.Charset.forName(r2)
            java.lang.String r1 = r10.readString(r1, r2)
            java.lang.String r2 = "\u0000\u0000\u0000"
            boolean r2 = r1.equals(r2)
            if (r2 == 0) goto L22
            return r5
        L22:
            int r2 = r10.readUnsignedInt24()
            if (r2 == 0) goto L3a
            int r6 = r10.bytesLeft()
            if (r2 <= r6) goto L2f
            goto L3a
        L2f:
            java.lang.String r6 = "COM"
            boolean r1 = r1.equals(r6)
            if (r1 == 0) goto L38
            goto L89
        L38:
            goto Lb0
        L3a:
            return r5
        L3b:
            int r6 = r10.bytesLeft()
            r7 = 10
            if (r6 >= r7) goto L44
            return r5
        L44:
            java.nio.charset.Charset r2 = java.nio.charset.Charset.forName(r2)
            r6 = 4
            java.lang.String r2 = r10.readString(r6, r2)
            java.lang.String r7 = "\u0000\u0000\u0000\u0000"
            boolean r7 = r2.equals(r7)
            if (r7 == 0) goto L56
            return r5
        L56:
            if (r9 != r6) goto L5d
            int r7 = r10.readSynchSafeInt()
            goto L61
        L5d:
            int r7 = r10.readUnsignedIntToInt()
        L61:
            if (r7 == 0) goto Lb5
            int r8 = r10.bytesLeft()
            int r8 = r8 - r4
            if (r7 <= r8) goto L6b
            goto Lb5
        L6b:
            int r8 = r10.readUnsignedShort()
            if (r9 != r6) goto L75
            r6 = r8 & 12
            if (r6 != 0) goto L7b
        L75:
            if (r9 != r1) goto L7d
            r1 = r8 & 192(0xc0, float:2.69E-43)
            if (r1 == 0) goto L7d
        L7b:
            r1 = 1
            goto L7e
        L7d:
            r1 = 0
        L7e:
            if (r1 != 0) goto Laf
            java.lang.String r1 = "COMM"
            boolean r1 = r2.equals(r1)
            if (r1 == 0) goto Laf
            r2 = r7
        L89:
            int r9 = r10.readUnsignedByte()
            if (r9 < 0) goto Lae
            java.nio.charset.Charset[] r1 = com.google.android.exoplayer.extractor.mp3.Id3Util.CHARSET_BY_ENCODING
            int r6 = r1.length
            if (r9 < r6) goto L95
            goto Lae
        L95:
            r9 = r1[r9]
            int r2 = r2 - r3
            java.lang.String r9 = r10.readString(r2, r9)
            java.lang.String r10 = "\u0000"
            java.lang.String[] r9 = r9.split(r10)
            int r10 = r9.length
            if (r10 != r4) goto Lad
            r10 = r9[r0]
            r9 = r9[r3]
            android.util.Pair r5 = android.util.Pair.create(r10, r9)
        Lad:
            return r5
        Lae:
            return r5
        Laf:
            r2 = r7
        Lb0:
            r10.skipBytes(r2)
            goto L0
        Lb5:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer.extractor.mp3.Id3Util.findNextComment(int, com.google.android.exoplayer.util.ParsableByteArray):android.util.Pair");
    }

    private static boolean unescape(ParsableByteArray frame, int version, int flags) {
        int i = 0;
        if (version != 4) {
            if ((flags & 128) != 0) {
                byte[] bArr = frame.data;
                int length = bArr.length;
                while (true) {
                    int i2 = i + 1;
                    if (i2 >= length) {
                        break;
                    }
                    if ((bArr[i] & 255) == 255 && bArr[i2] == 0) {
                        System.arraycopy(bArr, i + 2, bArr, i2, (length - i) - 2);
                        length--;
                    }
                    i = i2;
                }
                frame.setLimit(length);
            }
        } else if (canUnescapeVersion4(frame, false)) {
            unescapeVersion4(frame, false);
        } else if (!canUnescapeVersion4(frame, true)) {
            return false;
        } else {
            unescapeVersion4(frame, true);
        }
        return true;
    }

    private static boolean canUnescapeVersion4(ParsableByteArray frame, boolean unsignedIntDataSizeHack) {
        frame.setPosition(0);
        while (frame.bytesLeft() >= 10 && frame.readInt() != 0) {
            long readUnsignedInt = frame.readUnsignedInt();
            if (!unsignedIntDataSizeHack) {
                if ((8421504 & readUnsignedInt) != 0) {
                    return false;
                }
                readUnsignedInt = (((readUnsignedInt >> 24) & 127) << 21) | (readUnsignedInt & 127) | (((readUnsignedInt >> 8) & 127) << 7) | (((readUnsignedInt >> 16) & 127) << 14);
            }
            if (readUnsignedInt > frame.bytesLeft() - 2) {
                return false;
            }
            if ((1 & frame.readUnsignedShort()) != 0 && frame.bytesLeft() < 4) {
                return false;
            }
            frame.skipBytes((int) readUnsignedInt);
        }
        return true;
    }

    private static void unescapeVersion4(ParsableByteArray frame, boolean unsignedIntDataSizeHack) {
        int i;
        frame.setPosition(0);
        byte[] bArr = frame.data;
        while (frame.bytesLeft() >= 10 && frame.readInt() != 0) {
            int readUnsignedIntToInt = unsignedIntDataSizeHack ? frame.readUnsignedIntToInt() : frame.readSynchSafeInt();
            int readUnsignedShort = frame.readUnsignedShort();
            if ((readUnsignedShort & 1) == 0) {
                i = readUnsignedShort;
            } else {
                int position = frame.getPosition();
                System.arraycopy(bArr, position + 4, bArr, position, frame.bytesLeft() - 4);
                readUnsignedIntToInt -= 4;
                i = readUnsignedShort & (-2);
                frame.setLimit(frame.limit() - 4);
            }
            if ((i & 2) != 0) {
                int position2 = frame.getPosition() + 1;
                int i2 = position2;
                int i3 = readUnsignedIntToInt;
                int i4 = 0;
                while (true) {
                    i4++;
                    if (i4 >= i3) {
                        break;
                    }
                    if ((bArr[position2 - 1] & 255) == 255 && bArr[position2] == 0) {
                        position2++;
                        i3--;
                    }
                    bArr[i2] = bArr[position2];
                    i2++;
                    position2++;
                }
                frame.setLimit(frame.limit() - (position2 - i2));
                System.arraycopy(bArr, position2, bArr, i2, frame.bytesLeft() - position2);
                i &= -3;
                readUnsignedIntToInt = i3;
            }
            if (i != readUnsignedShort || unsignedIntDataSizeHack) {
                int position3 = frame.getPosition() - 6;
                writeSyncSafeInteger(bArr, position3, readUnsignedIntToInt);
                bArr[position3 + 4] = (byte) (i >> 8);
                bArr[position3 + 5] = (byte) (i & 255);
            }
            frame.skipBytes(readUnsignedIntToInt);
        }
    }

    private static void writeSyncSafeInteger(byte[] bytes, int offset, int value) {
        bytes[offset] = (byte) ((value >> 21) & 127);
        bytes[offset + 1] = (byte) ((value >> 14) & 127);
        bytes[offset + 2] = (byte) ((value >> 7) & 127);
        bytes[offset + 3] = (byte) (value & 127);
    }
}
