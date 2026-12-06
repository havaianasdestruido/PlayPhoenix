package org.codehaus.jackson.io;

import java.lang.ref.SoftReference;
import org.codehaus.jackson.util.BufferRecycler;
import org.codehaus.jackson.util.ByteArrayBuilder;
import org.codehaus.jackson.util.CharTypes;
import org.codehaus.jackson.util.TextBuffer;

/* loaded from: classes2.dex */
public final class JsonStringEncoder {
    protected ByteArrayBuilder _byteBuilder;
    protected final char[] _quoteBuffer;
    protected TextBuffer _textBuffer;
    private static final char[] HEX_CHARS = CharTypes.copyHexChars();
    private static final byte[] HEX_BYTES = CharTypes.copyHexBytes();
    protected static final ThreadLocal<SoftReference<JsonStringEncoder>> _threadEncoder = new ThreadLocal<>();

    public JsonStringEncoder() {
        this._quoteBuffer = r0;
        char[] cArr = {'\\', 0, '0', '0'};
    }

    public static JsonStringEncoder getInstance() {
        SoftReference<JsonStringEncoder> softReference = _threadEncoder.get();
        JsonStringEncoder jsonStringEncoder = softReference == null ? null : softReference.get();
        if (jsonStringEncoder == null) {
            JsonStringEncoder jsonStringEncoder2 = new JsonStringEncoder();
            _threadEncoder.set(new SoftReference<>(jsonStringEncoder2));
            return jsonStringEncoder2;
        }
        return jsonStringEncoder;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x002b, code lost:
        r8 = r1 + 1;
        r1 = _appendSingleEscape(r2[r12.charAt(r1)], r11._quoteBuffer);
        r9 = r7 + r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x003c, code lost:
        if (r9 <= r6.length) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x003e, code lost:
        r9 = r6.length - r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0040, code lost:
        if (r9 <= 0) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0042, code lost:
        java.lang.System.arraycopy(r11._quoteBuffer, 0, r6, r7, r9);
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0047, code lost:
        r6 = r0.finishCurrentSegment();
        r1 = r1 - r9;
        java.lang.System.arraycopy(r11._quoteBuffer, r9, r6, r7, r1);
        r7 = r7 + r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0053, code lost:
        java.lang.System.arraycopy(r11._quoteBuffer, 0, r6, r7, r1);
        r7 = r9;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public char[] quoteAsString(java.lang.String r12) {
        /*
            r11 = this;
            org.codehaus.jackson.util.TextBuffer r0 = r11._textBuffer
            if (r0 != 0) goto Lc
            org.codehaus.jackson.util.TextBuffer r0 = new org.codehaus.jackson.util.TextBuffer
            r1 = 0
            r0.<init>(r1)
            r11._textBuffer = r0
        Lc:
            char[] r1 = r0.emptyAndGetCurrentSegment()
            int[] r2 = org.codehaus.jackson.util.CharTypes.get7BitOutputEscapes()
            int r3 = r2.length
            int r4 = r12.length()
            r5 = 0
            r6 = r1
            r1 = 0
            r7 = 0
        L1e:
            if (r1 >= r4) goto L6f
        L20:
            char r8 = r12.charAt(r1)
            if (r8 >= r3) goto L5b
            r9 = r2[r8]
            if (r9 == 0) goto L5b
        L2b:
            int r8 = r1 + 1
            char r1 = r12.charAt(r1)
            r1 = r2[r1]
            char[] r9 = r11._quoteBuffer
            int r1 = r11._appendSingleEscape(r1, r9)
            int r9 = r7 + r1
            int r10 = r6.length
            if (r9 <= r10) goto L53
            int r9 = r6.length
            int r9 = r9 - r7
            if (r9 <= 0) goto L47
            char[] r10 = r11._quoteBuffer
            java.lang.System.arraycopy(r10, r5, r6, r7, r9)
        L47:
            char[] r6 = r0.finishCurrentSegment()
            int r1 = r1 - r9
            char[] r10 = r11._quoteBuffer
            java.lang.System.arraycopy(r10, r9, r6, r7, r1)
            int r7 = r7 + r1
            goto L59
        L53:
            char[] r10 = r11._quoteBuffer
            java.lang.System.arraycopy(r10, r5, r6, r7, r1)
            r7 = r9
        L59:
            r1 = r8
            goto L1e
        L5b:
            int r9 = r6.length
            if (r7 < r9) goto L63
            char[] r6 = r0.finishCurrentSegment()
            r7 = 0
        L63:
            int r9 = r7 + 1
            r6[r7] = r8
            int r1 = r1 + 1
            if (r1 < r4) goto L6d
            r7 = r9
            goto L6f
        L6d:
            r7 = r9
            goto L20
        L6f:
            r0.setCurrentLength(r7)
            char[] r12 = r0.contentsAsArray()
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: org.codehaus.jackson.io.JsonStringEncoder.quoteAsString(java.lang.String):char[]");
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0045, code lost:
        if (r4 < r5.length) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0047, code lost:
        r5 = r0.finishCurrentSegment();
        r4 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x004c, code lost:
        r7 = r2 + 1;
        r2 = r12.charAt(r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0052, code lost:
        if (r2 > 127) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0054, code lost:
        r4 = _appendByteEscape(r2, r6[r2], r0, r4);
        r5 = r0.getCurrentSegment();
        r2 = r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0062, code lost:
        if (r2 > 2047) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0064, code lost:
        r5[r4] = (byte) ((r2 >> 6) | 192);
        r4 = r4 + 1;
        r6 = (r2 & '?') | 128;
        r2 = r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0079, code lost:
        if (r2 < 55296) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x007e, code lost:
        if (r2 <= 57343) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0084, code lost:
        if (r2 <= 56319) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0086, code lost:
        _throwIllegalSurrogate(r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0089, code lost:
        if (r7 < r1) goto L47;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x008b, code lost:
        _throwIllegalSurrogate(r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x008e, code lost:
        r6 = r7 + 1;
        r2 = _convertSurrogate(r2, r12.charAt(r7));
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x009b, code lost:
        if (r2 <= 1114111) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x009d, code lost:
        _throwIllegalSurrogate(r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00a0, code lost:
        r7 = r4 + 1;
        r5[r4] = (byte) ((r2 >> 18) | 240);
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00aa, code lost:
        if (r7 < r5.length) goto L53;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00ac, code lost:
        r5 = r0.finishCurrentSegment();
        r7 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00b1, code lost:
        r4 = r7 + 1;
        r5[r7] = (byte) (((r2 >> 12) & 63) | 128);
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00bd, code lost:
        if (r4 < r5.length) goto L56;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00bf, code lost:
        r5 = r0.finishCurrentSegment();
        r4 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00c5, code lost:
        r5[r4] = (byte) (((r2 >> 6) & 63) | 128);
        r4 = r4 + 1;
        r6 = (r2 & 63) | 128;
        r2 = r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x00d9, code lost:
        r6 = r4 + 1;
        r5[r4] = (byte) ((r2 >> '\f') | 224);
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00e3, code lost:
        if (r6 < r5.length) goto L60;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00e5, code lost:
        r5 = r0.finishCurrentSegment();
        r6 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x00ea, code lost:
        r4 = r6 + 1;
        r5[r6] = (byte) (((r2 >> 6) & 63) | 128);
        r6 = (r2 & '?') | 128;
        r2 = r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x00fc, code lost:
        if (r4 < r5.length) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x00fe, code lost:
        r5 = r0.finishCurrentSegment();
        r4 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x0104, code lost:
        r5[r4] = (byte) r6;
        r4 = r4 + 1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public byte[] quoteAsUTF8(java.lang.String r12) {
        /*
            Method dump skipped, instructions count: 275
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: org.codehaus.jackson.io.JsonStringEncoder.quoteAsUTF8(java.lang.String):byte[]");
    }

    public byte[] encodeAsUTF8(String str) {
        int i;
        char c;
        ByteArrayBuilder byteArrayBuilder = this._byteBuilder;
        if (byteArrayBuilder == null) {
            byteArrayBuilder = new ByteArrayBuilder((BufferRecycler) null);
            this._byteBuilder = byteArrayBuilder;
        }
        int length = str.length();
        byte[] resetAndGetFirstSegment = byteArrayBuilder.resetAndGetFirstSegment();
        byte[] bArr = resetAndGetFirstSegment;
        int length2 = resetAndGetFirstSegment.length;
        int i2 = 0;
        int i3 = 0;
        loop0: while (true) {
            if (i2 >= length) {
                break;
            }
            int i4 = i2 + 1;
            char charAt = str.charAt(i2);
            while (charAt <= 127) {
                if (i3 >= length2) {
                    byte[] finishCurrentSegment = byteArrayBuilder.finishCurrentSegment();
                    length2 = finishCurrentSegment.length;
                    bArr = finishCurrentSegment;
                    i3 = 0;
                }
                int i5 = i3 + 1;
                bArr[i3] = (byte) charAt;
                if (i4 >= length) {
                    i3 = i5;
                    break loop0;
                }
                char charAt2 = str.charAt(i4);
                i4++;
                charAt = charAt2;
                i3 = i5;
            }
            if (i3 >= length2) {
                bArr = byteArrayBuilder.finishCurrentSegment();
                length2 = bArr.length;
                i3 = 0;
            }
            if (charAt < 2048) {
                bArr[i3] = (byte) ((charAt >> 6) | 192);
                i = i3 + 1;
                int i6 = i4;
                c = charAt;
                i2 = i6;
            } else if (charAt < 55296 || charAt > 57343) {
                int i7 = i3 + 1;
                bArr[i3] = (byte) ((charAt >> '\f') | 224);
                if (i7 >= length2) {
                    bArr = byteArrayBuilder.finishCurrentSegment();
                    length2 = bArr.length;
                    i7 = 0;
                }
                i = i7 + 1;
                bArr[i7] = (byte) (((charAt >> 6) & 63) | 128);
                int i8 = i4;
                c = charAt;
                i2 = i8;
            } else {
                if (charAt > 56319) {
                    _throwIllegalSurrogate(charAt);
                }
                if (i4 >= length) {
                    _throwIllegalSurrogate(charAt);
                }
                int i9 = i4 + 1;
                int _convertSurrogate = _convertSurrogate(charAt, str.charAt(i4));
                if (_convertSurrogate > 1114111) {
                    _throwIllegalSurrogate(_convertSurrogate);
                }
                int i10 = i3 + 1;
                bArr[i3] = (byte) ((_convertSurrogate >> 18) | 240);
                if (i10 >= length2) {
                    bArr = byteArrayBuilder.finishCurrentSegment();
                    length2 = bArr.length;
                    i10 = 0;
                }
                int i11 = i10 + 1;
                bArr[i10] = (byte) (((_convertSurrogate >> 12) & 63) | 128);
                if (i11 >= length2) {
                    byte[] finishCurrentSegment2 = byteArrayBuilder.finishCurrentSegment();
                    length2 = finishCurrentSegment2.length;
                    bArr = finishCurrentSegment2;
                    i11 = 0;
                }
                bArr[i11] = (byte) (((_convertSurrogate >> 6) & 63) | 128);
                i = i11 + 1;
                c = _convertSurrogate;
                i2 = i9;
            }
            if (i >= length2) {
                byte[] finishCurrentSegment3 = byteArrayBuilder.finishCurrentSegment();
                length2 = finishCurrentSegment3.length;
                bArr = finishCurrentSegment3;
                i = 0;
            }
            bArr[i] = (byte) ((c & '?') | 128);
            i3 = i + 1;
        }
        return this._byteBuilder.completeAndCoalesce(i3);
    }

    private int _appendSingleEscape(int i, char[] cArr) {
        if (i >= 0) {
            cArr[1] = (char) i;
            return 2;
        }
        int i2 = -(i + 1);
        cArr[1] = 'u';
        char[] cArr2 = HEX_CHARS;
        cArr[4] = cArr2[i2 >> 4];
        cArr[5] = cArr2[i2 & 15];
        return 6;
    }

    private int _appendByteEscape(int i, int i2, ByteArrayBuilder byteArrayBuilder, int i3) {
        byteArrayBuilder.setCurrentSegmentLength(i3);
        byteArrayBuilder.append(92);
        if (i2 < 0) {
            byteArrayBuilder.append(117);
            if (i > 255) {
                int i4 = i >> 8;
                byteArrayBuilder.append(HEX_BYTES[i4 >> 4]);
                byteArrayBuilder.append(HEX_BYTES[i4 & 15]);
                i &= 255;
            } else {
                byteArrayBuilder.append(48);
                byteArrayBuilder.append(48);
            }
            byteArrayBuilder.append(HEX_BYTES[i >> 4]);
            byteArrayBuilder.append(HEX_BYTES[i & 15]);
        } else {
            byteArrayBuilder.append((byte) i2);
        }
        return byteArrayBuilder.getCurrentSegmentLength();
    }

    private int _convertSurrogate(int i, int i2) {
        if (i2 >= 56320 && i2 <= 57343) {
            return ((i - 55296) << 10) + 65536 + (i2 - 56320);
        }
        throw new IllegalArgumentException("Broken surrogate pair: first char 0x" + Integer.toHexString(i) + ", second 0x" + Integer.toHexString(i2) + "; illegal combination");
    }

    private void _throwIllegalSurrogate(int i) {
        if (i > 1114111) {
            throw new IllegalArgumentException("Illegal character point (0x" + Integer.toHexString(i) + ") to output; max is 0x10FFFF as per RFC 4627");
        } else if (i < 55296) {
            throw new IllegalArgumentException("Illegal character point (0x" + Integer.toHexString(i) + ") to output");
        } else if (i <= 56319) {
            throw new IllegalArgumentException("Unmatched first part of surrogate pair (0x" + Integer.toHexString(i) + ")");
        } else {
            throw new IllegalArgumentException("Unmatched second part of surrogate pair (0x" + Integer.toHexString(i) + ")");
        }
    }
}
