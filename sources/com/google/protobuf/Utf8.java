package com.google.protobuf;

import java.nio.ByteBuffer;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes2.dex */
public final class Utf8 {
    private static final Processor processor;

    static {
        Processor safeProcessor;
        if (UnsafeProcessor.isAvailable() && !Android.isOnAndroidDevice()) {
            safeProcessor = new UnsafeProcessor();
        } else {
            safeProcessor = new SafeProcessor();
        }
        processor = safeProcessor;
    }

    public static boolean isValidUtf8(byte[] bytes) {
        return processor.isValidUtf8(bytes, 0, bytes.length);
    }

    public static boolean isValidUtf8(byte[] bytes, int index, int limit) {
        return processor.isValidUtf8(bytes, index, limit);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int incompleteStateFor(int byte1) {
        if (byte1 > -12) {
            return -1;
        }
        return byte1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int incompleteStateFor(int byte1, int byte2) {
        if (byte1 > -12 || byte2 > -65) {
            return -1;
        }
        return byte1 ^ (byte2 << 8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int incompleteStateFor(int byte1, int byte2, int byte3) {
        if (byte1 > -12 || byte2 > -65 || byte3 > -65) {
            return -1;
        }
        return (byte1 ^ (byte2 << 8)) ^ (byte3 << 16);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int incompleteStateFor(byte[] bytes, int index, int limit) {
        byte b = bytes[index - 1];
        int i = limit - index;
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    return incompleteStateFor(b, bytes[index], bytes[index + 1]);
                }
                throw new AssertionError();
            }
            return incompleteStateFor(b, bytes[index]);
        }
        return incompleteStateFor(b);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public static class UnpairedSurrogateException extends IllegalArgumentException {
        /* JADX WARN: Illegal instructions before constructor call */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        UnpairedSurrogateException(int r3, int r4) {
            /*
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                r1 = 54
                r0.<init>(r1)
                java.lang.String r1 = "Unpaired surrogate at index "
                r0.append(r1)
                r0.append(r3)
                java.lang.String r3 = " of "
                r0.append(r3)
                r0.append(r4)
                java.lang.String r3 = r0.toString()
                r2.<init>(r3)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.Utf8.UnpairedSurrogateException.<init>(int, int):void");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int encodedLength(CharSequence sequence) {
        int length = sequence.length();
        int i = 0;
        while (i < length && sequence.charAt(i) < 128) {
            i++;
        }
        int i2 = length;
        while (true) {
            if (i < length) {
                char charAt = sequence.charAt(i);
                if (charAt < 2048) {
                    i2 += (127 - charAt) >>> 31;
                    i++;
                } else {
                    i2 += encodedLengthGeneral(sequence, i);
                    break;
                }
            } else {
                break;
            }
        }
        if (i2 < length) {
            StringBuilder sb = new StringBuilder(54);
            sb.append("UTF-8 length does not fit in int: ");
            sb.append(i2 + 4294967296L);
            throw new IllegalArgumentException(sb.toString());
        }
        return i2;
    }

    private static int encodedLengthGeneral(CharSequence sequence, int start) {
        int length = sequence.length();
        int i = 0;
        while (start < length) {
            char charAt = sequence.charAt(start);
            if (charAt < 2048) {
                i += (127 - charAt) >>> 31;
            } else {
                i += 2;
                if (55296 <= charAt && charAt <= 57343) {
                    if (Character.codePointAt(sequence, start) < 65536) {
                        throw new UnpairedSurrogateException(start, length);
                    }
                    start++;
                }
            }
            start++;
        }
        return i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int encode(CharSequence in, byte[] out, int offset, int length) {
        return processor.encodeUtf8(in, out, offset, length);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static String decodeUtf8(byte[] bytes, int index, int size) throws InvalidProtocolBufferException {
        return processor.decodeUtf8(bytes, index, size);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void encodeUtf8(CharSequence in, ByteBuffer out) {
        processor.encodeUtf8(in, out);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public static abstract class Processor {
        abstract String decodeUtf8(byte[] bytes, int index, int size) throws InvalidProtocolBufferException;

        abstract int encodeUtf8(CharSequence in, byte[] out, int offset, int length);

        abstract void encodeUtf8Direct(CharSequence in, ByteBuffer out);

        abstract int partialIsValidUtf8(int state, byte[] bytes, int index, int limit);

        Processor() {
        }

        final boolean isValidUtf8(byte[] bytes, int index, int limit) {
            return partialIsValidUtf8(0, bytes, index, limit) == 0;
        }

        final void encodeUtf8(CharSequence in, ByteBuffer out) {
            if (out.hasArray()) {
                int arrayOffset = out.arrayOffset();
                out.position(Utf8.encode(in, out.array(), out.position() + arrayOffset, out.remaining()) - arrayOffset);
            } else if (out.isDirect()) {
                encodeUtf8Direct(in, out);
            } else {
                encodeUtf8Default(in, out);
            }
        }

        final void encodeUtf8Default(CharSequence in, ByteBuffer out) {
            int length = in.length();
            int position = out.position();
            int i = 0;
            while (i < length) {
                try {
                    char charAt = in.charAt(i);
                    if (charAt >= 128) {
                        break;
                    }
                    out.put(position + i, (byte) charAt);
                    i++;
                } catch (IndexOutOfBoundsException e) {
                    char charAt2 = in.charAt(i);
                    StringBuilder sb = new StringBuilder(37);
                    sb.append("Failed writing ");
                    sb.append(charAt2);
                    sb.append(" at index ");
                    sb.append(out.position() + Math.max(i, (position - out.position()) + 1));
                    throw new ArrayIndexOutOfBoundsException(sb.toString());
                }
            }
            if (i == length) {
                out.position(position + i);
                return;
            }
            position += i;
            while (i < length) {
                char charAt3 = in.charAt(i);
                if (charAt3 < 128) {
                    out.put(position, (byte) charAt3);
                } else if (charAt3 < 2048) {
                    int i2 = position + 1;
                    try {
                        out.put(position, (byte) ((charAt3 >>> 6) | 192));
                        out.put(i2, (byte) ((charAt3 & '?') | 128));
                        position = i2;
                    } catch (IndexOutOfBoundsException e2) {
                        position = i2;
                        char charAt22 = in.charAt(i);
                        StringBuilder sb2 = new StringBuilder(37);
                        sb2.append("Failed writing ");
                        sb2.append(charAt22);
                        sb2.append(" at index ");
                        sb2.append(out.position() + Math.max(i, (position - out.position()) + 1));
                        throw new ArrayIndexOutOfBoundsException(sb2.toString());
                    }
                } else if (charAt3 >= 55296 && 57343 >= charAt3) {
                    int i3 = i + 1;
                    if (i3 != length) {
                        try {
                            char charAt4 = in.charAt(i3);
                            if (Character.isSurrogatePair(charAt3, charAt4)) {
                                int codePoint = Character.toCodePoint(charAt3, charAt4);
                                int i4 = position + 1;
                                try {
                                    out.put(position, (byte) ((codePoint >>> 18) | 240));
                                    int i5 = i4 + 1;
                                    out.put(i4, (byte) (((codePoint >>> 12) & 63) | 128));
                                    int i6 = i5 + 1;
                                    out.put(i5, (byte) (((codePoint >>> 6) & 63) | 128));
                                    out.put(i6, (byte) ((codePoint & 63) | 128));
                                    position = i6;
                                    i = i3;
                                } catch (IndexOutOfBoundsException e3) {
                                    position = i4;
                                    i = i3;
                                    char charAt222 = in.charAt(i);
                                    StringBuilder sb22 = new StringBuilder(37);
                                    sb22.append("Failed writing ");
                                    sb22.append(charAt222);
                                    sb22.append(" at index ");
                                    sb22.append(out.position() + Math.max(i, (position - out.position()) + 1));
                                    throw new ArrayIndexOutOfBoundsException(sb22.toString());
                                }
                            } else {
                                i = i3;
                            }
                        } catch (IndexOutOfBoundsException e4) {
                        }
                    }
                    throw new UnpairedSurrogateException(i, length);
                } else {
                    int i7 = position + 1;
                    out.put(position, (byte) ((charAt3 >>> '\f') | 224));
                    position = i7 + 1;
                    out.put(i7, (byte) (((charAt3 >>> 6) & 63) | 128));
                    out.put(position, (byte) ((charAt3 & '?') | 128));
                }
                i++;
                position++;
            }
            out.position(position);
        }
    }

    /* loaded from: classes2.dex */
    static final class SafeProcessor extends Processor {
        SafeProcessor() {
        }

        /* JADX WARN: Code restructure failed: missing block: B:10:0x0015, code lost:
            if (r8[r9] > (-65)) goto L13;
         */
        /* JADX WARN: Code restructure failed: missing block: B:29:0x0042, code lost:
            if (r8[r9] > (-65)) goto L32;
         */
        @Override // com.google.protobuf.Utf8.Processor
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        int partialIsValidUtf8(int r7, byte[] r8, int r9, int r10) {
            /*
                r6 = this;
                if (r7 == 0) goto L82
                if (r9 < r10) goto L5
                return r7
            L5:
                byte r0 = (byte) r7
                r1 = -32
                r2 = -1
                r3 = -65
                if (r0 >= r1) goto L18
                r7 = -62
                if (r0 < r7) goto L17
                int r7 = r9 + 1
                r9 = r8[r9]
                if (r9 <= r3) goto L83
            L17:
                return r2
            L18:
                r4 = -16
                if (r0 >= r4) goto L47
                int r7 = r7 >> 8
                r7 = r7 ^ r2
                byte r7 = (byte) r7
                if (r7 != 0) goto L30
                int r7 = r9 + 1
                r9 = r8[r9]
                if (r7 < r10) goto L2d
                int r7 = com.google.protobuf.Utf8.access$000(r0, r9)
                return r7
            L2d:
                r5 = r9
                r9 = r7
                r7 = r5
            L30:
                if (r7 > r3) goto L46
                r4 = -96
                if (r0 != r1) goto L38
                if (r7 < r4) goto L46
            L38:
                r1 = -19
                if (r0 != r1) goto L3e
                if (r7 >= r4) goto L46
            L3e:
                int r7 = r9 + 1
                r9 = r8[r9]
                if (r9 <= r3) goto L45
                goto L46
            L45:
                goto L83
            L46:
                return r2
            L47:
                int r1 = r7 >> 8
                r1 = r1 ^ r2
                byte r1 = (byte) r1
                r4 = 0
                if (r1 != 0) goto L59
                int r7 = r9 + 1
                r1 = r8[r9]
                if (r7 < r10) goto L5d
                int r7 = com.google.protobuf.Utf8.access$000(r0, r1)
                return r7
            L59:
                int r7 = r7 >> 16
                byte r4 = (byte) r7
                r7 = r9
            L5d:
                if (r4 != 0) goto L6b
                int r9 = r7 + 1
                r4 = r8[r7]
                if (r9 < r10) goto L6a
                int r7 = com.google.protobuf.Utf8.access$100(r0, r1, r4)
                return r7
            L6a:
                r7 = r9
            L6b:
                if (r1 > r3) goto L81
                int r9 = r0 << 28
                int r1 = r1 + 112
                int r9 = r9 + r1
                int r9 = r9 >> 30
                if (r9 != 0) goto L81
                if (r4 > r3) goto L81
                int r9 = r7 + 1
                r7 = r8[r7]
                if (r7 <= r3) goto L7f
                goto L81
            L7f:
                r7 = r9
                goto L83
            L81:
                return r2
            L82:
                r7 = r9
            L83:
                int r7 = partialIsValidUtf8(r8, r7, r10)
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.Utf8.SafeProcessor.partialIsValidUtf8(int, byte[], int, int):int");
        }

        @Override // com.google.protobuf.Utf8.Processor
        String decodeUtf8(byte[] bytes, int index, int size) throws InvalidProtocolBufferException {
            if ((index | size | ((bytes.length - index) - size)) < 0) {
                throw new ArrayIndexOutOfBoundsException(String.format("buffer length=%d, index=%d, size=%d", Integer.valueOf(bytes.length), Integer.valueOf(index), Integer.valueOf(size)));
            }
            int i = index + size;
            char[] cArr = new char[size];
            int i2 = 0;
            while (index < i) {
                byte b = bytes[index];
                if (!DecodeUtil.isOneByte(b)) {
                    break;
                }
                index++;
                DecodeUtil.handleOneByte(b, cArr, i2);
                i2++;
            }
            int i3 = i2;
            while (index < i) {
                int i4 = index + 1;
                byte b2 = bytes[index];
                if (DecodeUtil.isOneByte(b2)) {
                    int i5 = i3 + 1;
                    DecodeUtil.handleOneByte(b2, cArr, i3);
                    while (i4 < i) {
                        byte b3 = bytes[i4];
                        if (!DecodeUtil.isOneByte(b3)) {
                            break;
                        }
                        i4++;
                        DecodeUtil.handleOneByte(b3, cArr, i5);
                        i5++;
                    }
                    index = i4;
                    i3 = i5;
                } else if (DecodeUtil.isTwoBytes(b2)) {
                    if (i4 >= i) {
                        throw InvalidProtocolBufferException.invalidUtf8();
                    }
                    DecodeUtil.handleTwoBytes(b2, bytes[i4], cArr, i3);
                    index = i4 + 1;
                    i3++;
                } else if (DecodeUtil.isThreeBytes(b2)) {
                    if (i4 >= i - 1) {
                        throw InvalidProtocolBufferException.invalidUtf8();
                    }
                    int i6 = i4 + 1;
                    DecodeUtil.handleThreeBytes(b2, bytes[i4], bytes[i6], cArr, i3);
                    index = i6 + 1;
                    i3++;
                } else if (i4 >= i - 2) {
                    throw InvalidProtocolBufferException.invalidUtf8();
                } else {
                    int i7 = i4 + 1;
                    byte b4 = bytes[i4];
                    int i8 = i7 + 1;
                    DecodeUtil.handleFourBytes(b2, b4, bytes[i7], bytes[i8], cArr, i3);
                    index = i8 + 1;
                    i3 = i3 + 1 + 1;
                }
            }
            return new String(cArr, 0, i3);
        }

        /* JADX WARN: Code restructure failed: missing block: B:12:0x001f, code lost:
            return r10 + r0;
         */
        @Override // com.google.protobuf.Utf8.Processor
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        int encodeUtf8(java.lang.CharSequence r8, byte[] r9, int r10, int r11) {
            /*
                Method dump skipped, instructions count: 259
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.Utf8.SafeProcessor.encodeUtf8(java.lang.CharSequence, byte[], int, int):int");
        }

        @Override // com.google.protobuf.Utf8.Processor
        void encodeUtf8Direct(CharSequence in, ByteBuffer out) {
            encodeUtf8Default(in, out);
        }

        private static int partialIsValidUtf8(byte[] bytes, int index, int limit) {
            while (index < limit && bytes[index] >= 0) {
                index++;
            }
            if (index >= limit) {
                return 0;
            }
            return partialIsValidUtf8NonAscii(bytes, index, limit);
        }

        private static int partialIsValidUtf8NonAscii(byte[] bytes, int index, int limit) {
            while (index < limit) {
                int i = index + 1;
                byte b = bytes[index];
                if (b >= 0) {
                    index = i;
                } else if (b < -32) {
                    if (i >= limit) {
                        return b;
                    }
                    if (b >= -62) {
                        index = i + 1;
                        if (bytes[i] > -65) {
                        }
                    }
                    return -1;
                } else if (b < -16) {
                    if (i >= limit - 1) {
                        return Utf8.incompleteStateFor(bytes, i, limit);
                    }
                    int i2 = i + 1;
                    byte b2 = bytes[i];
                    if (b2 <= -65 && ((b != -32 || b2 >= -96) && (b != -19 || b2 < -96))) {
                        index = i2 + 1;
                        if (bytes[i2] > -65) {
                        }
                    }
                    return -1;
                } else if (i >= limit - 2) {
                    return Utf8.incompleteStateFor(bytes, i, limit);
                } else {
                    int i3 = i + 1;
                    byte b3 = bytes[i];
                    if (b3 <= -65 && (((b << 28) + (b3 + 112)) >> 30) == 0) {
                        int i4 = i3 + 1;
                        if (bytes[i3] <= -65) {
                            int i5 = i4 + 1;
                            if (bytes[i4] <= -65) {
                                index = i5;
                            }
                        }
                    }
                    return -1;
                }
            }
            return 0;
        }
    }

    /* loaded from: classes2.dex */
    static final class UnsafeProcessor extends Processor {
        UnsafeProcessor() {
        }

        static boolean isAvailable() {
            return UnsafeUtil.hasUnsafeArrayOperations() && UnsafeUtil.hasUnsafeByteBufferOperations();
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x0025, code lost:
            if (com.google.protobuf.UnsafeUtil.getByte(r13, r2) > (-65)) goto L17;
         */
        /* JADX WARN: Code restructure failed: missing block: B:33:0x0056, code lost:
            if (com.google.protobuf.UnsafeUtil.getByte(r13, r2) > (-65)) goto L36;
         */
        /* JADX WARN: Code restructure failed: missing block: B:56:0x009b, code lost:
            if (com.google.protobuf.UnsafeUtil.getByte(r13, r2) > (-65)) goto L56;
         */
        @Override // com.google.protobuf.Utf8.Processor
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        int partialIsValidUtf8(int r12, byte[] r13, final int r14, final int r15) {
            /*
                Method dump skipped, instructions count: 202
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.Utf8.UnsafeProcessor.partialIsValidUtf8(int, byte[], int, int):int");
        }

        @Override // com.google.protobuf.Utf8.Processor
        String decodeUtf8(byte[] bytes, int index, int size) throws InvalidProtocolBufferException {
            if ((index | size | ((bytes.length - index) - size)) < 0) {
                throw new ArrayIndexOutOfBoundsException(String.format("buffer length=%d, index=%d, size=%d", Integer.valueOf(bytes.length), Integer.valueOf(index), Integer.valueOf(size)));
            }
            int i = index + size;
            char[] cArr = new char[size];
            int i2 = 0;
            while (index < i) {
                byte b = UnsafeUtil.getByte(bytes, index);
                if (!DecodeUtil.isOneByte(b)) {
                    break;
                }
                index++;
                DecodeUtil.handleOneByte(b, cArr, i2);
                i2++;
            }
            int i3 = i2;
            while (index < i) {
                int i4 = index + 1;
                byte b2 = UnsafeUtil.getByte(bytes, index);
                if (DecodeUtil.isOneByte(b2)) {
                    int i5 = i3 + 1;
                    DecodeUtil.handleOneByte(b2, cArr, i3);
                    while (i4 < i) {
                        byte b3 = UnsafeUtil.getByte(bytes, i4);
                        if (!DecodeUtil.isOneByte(b3)) {
                            break;
                        }
                        i4++;
                        DecodeUtil.handleOneByte(b3, cArr, i5);
                        i5++;
                    }
                    index = i4;
                    i3 = i5;
                } else if (DecodeUtil.isTwoBytes(b2)) {
                    if (i4 >= i) {
                        throw InvalidProtocolBufferException.invalidUtf8();
                    }
                    DecodeUtil.handleTwoBytes(b2, UnsafeUtil.getByte(bytes, i4), cArr, i3);
                    index = i4 + 1;
                    i3++;
                } else if (DecodeUtil.isThreeBytes(b2)) {
                    if (i4 >= i - 1) {
                        throw InvalidProtocolBufferException.invalidUtf8();
                    }
                    int i6 = i4 + 1;
                    DecodeUtil.handleThreeBytes(b2, UnsafeUtil.getByte(bytes, i4), UnsafeUtil.getByte(bytes, i6), cArr, i3);
                    index = i6 + 1;
                    i3++;
                } else if (i4 >= i - 2) {
                    throw InvalidProtocolBufferException.invalidUtf8();
                } else {
                    int i7 = i4 + 1;
                    int i8 = i7 + 1;
                    DecodeUtil.handleFourBytes(b2, UnsafeUtil.getByte(bytes, i4), UnsafeUtil.getByte(bytes, i7), UnsafeUtil.getByte(bytes, i8), cArr, i3);
                    index = i8 + 1;
                    i3 = i3 + 1 + 1;
                }
            }
            return new String(cArr, 0, i3);
        }

        @Override // com.google.protobuf.Utf8.Processor
        int encodeUtf8(final CharSequence in, final byte[] out, final int offset, final int length) {
            char c;
            long j;
            long j2;
            long j3;
            int i;
            char charAt;
            long j4 = offset;
            long j5 = length + j4;
            int length2 = in.length();
            if (length2 > length || out.length - length < offset) {
                char charAt2 = in.charAt(length2 - 1);
                StringBuilder sb = new StringBuilder(37);
                sb.append("Failed writing ");
                sb.append(charAt2);
                sb.append(" at index ");
                sb.append(offset + length);
                throw new ArrayIndexOutOfBoundsException(sb.toString());
            }
            int i2 = 0;
            while (true) {
                c = 128;
                j = 1;
                if (i2 >= length2 || (charAt = in.charAt(i2)) >= 128) {
                    break;
                }
                UnsafeUtil.putByte(out, j4, (byte) charAt);
                i2++;
                j4 = 1 + j4;
            }
            if (i2 == length2) {
                return (int) j4;
            }
            while (i2 < length2) {
                char charAt3 = in.charAt(i2);
                if (charAt3 < c && j4 < j5) {
                    long j6 = j4 + j;
                    UnsafeUtil.putByte(out, j4, (byte) charAt3);
                    j3 = j;
                    j2 = j6;
                } else if (charAt3 < 2048 && j4 <= j5 - 2) {
                    long j7 = j4 + j;
                    UnsafeUtil.putByte(out, j4, (byte) ((charAt3 >>> 6) | 960));
                    UnsafeUtil.putByte(out, j7, (byte) ((charAt3 & '?') | 128));
                    j2 = j7 + j;
                    j3 = j;
                } else if ((charAt3 < 55296 || 57343 < charAt3) && j4 <= j5 - 3) {
                    long j8 = j4 + j;
                    UnsafeUtil.putByte(out, j4, (byte) ((charAt3 >>> '\f') | 480));
                    long j9 = j8 + j;
                    UnsafeUtil.putByte(out, j8, (byte) (((charAt3 >>> 6) & 63) | 128));
                    UnsafeUtil.putByte(out, j9, (byte) ((charAt3 & '?') | 128));
                    j2 = j9 + 1;
                    j3 = 1;
                } else if (j4 <= j5 - 4) {
                    int i3 = i2 + 1;
                    if (i3 != length2) {
                        char charAt4 = in.charAt(i3);
                        if (!Character.isSurrogatePair(charAt3, charAt4)) {
                            i2 = i3;
                        } else {
                            int codePoint = Character.toCodePoint(charAt3, charAt4);
                            long j10 = j4 + 1;
                            UnsafeUtil.putByte(out, j4, (byte) ((codePoint >>> 18) | 240));
                            long j11 = j10 + 1;
                            UnsafeUtil.putByte(out, j10, (byte) (((codePoint >>> 12) & 63) | 128));
                            long j12 = j11 + 1;
                            UnsafeUtil.putByte(out, j11, (byte) (((codePoint >>> 6) & 63) | 128));
                            j3 = 1;
                            j2 = j12 + 1;
                            UnsafeUtil.putByte(out, j12, (byte) ((codePoint & 63) | 128));
                            i2 = i3;
                        }
                    }
                    throw new UnpairedSurrogateException(i2 - 1, length2);
                } else if (55296 > charAt3 || charAt3 > 57343 || ((i = i2 + 1) != length2 && Character.isSurrogatePair(charAt3, in.charAt(i)))) {
                    StringBuilder sb2 = new StringBuilder(46);
                    sb2.append("Failed writing ");
                    sb2.append(charAt3);
                    sb2.append(" at index ");
                    sb2.append(j4);
                    throw new ArrayIndexOutOfBoundsException(sb2.toString());
                } else {
                    throw new UnpairedSurrogateException(i2, length2);
                }
                i2++;
                c = 128;
                long j13 = j3;
                j4 = j2;
                j = j13;
            }
            return (int) j4;
        }

        @Override // com.google.protobuf.Utf8.Processor
        void encodeUtf8Direct(CharSequence in, ByteBuffer out) {
            char c;
            long j;
            int i;
            char charAt;
            long addressOffset = UnsafeUtil.addressOffset(out);
            long position = out.position() + addressOffset;
            long limit = out.limit() + addressOffset;
            int length = in.length();
            if (length > limit - position) {
                char charAt2 = in.charAt(length - 1);
                int limit2 = out.limit();
                StringBuilder sb = new StringBuilder(37);
                sb.append("Failed writing ");
                sb.append(charAt2);
                sb.append(" at index ");
                sb.append(limit2);
                throw new ArrayIndexOutOfBoundsException(sb.toString());
            }
            int i2 = 0;
            while (true) {
                c = 128;
                if (i2 >= length || (charAt = in.charAt(i2)) >= 128) {
                    break;
                }
                UnsafeUtil.putByte(position, (byte) charAt);
                i2++;
                position = 1 + position;
            }
            if (i2 == length) {
                out.position((int) (position - addressOffset));
                return;
            }
            while (i2 < length) {
                char charAt3 = in.charAt(i2);
                if (charAt3 < c && position < limit) {
                    UnsafeUtil.putByte(position, (byte) charAt3);
                    position++;
                    j = addressOffset;
                } else if (charAt3 >= 2048 || position > limit - 2) {
                    j = addressOffset;
                    if ((charAt3 < 55296 || 57343 < charAt3) && position <= limit - 3) {
                        long j2 = position + 1;
                        UnsafeUtil.putByte(position, (byte) ((charAt3 >>> '\f') | 480));
                        long j3 = j2 + 1;
                        UnsafeUtil.putByte(j2, (byte) (((charAt3 >>> 6) & 63) | 128));
                        UnsafeUtil.putByte(j3, (byte) ((charAt3 & '?') | 128));
                        position = j3 + 1;
                    } else if (position <= limit - 4) {
                        int i3 = i2 + 1;
                        if (i3 != length) {
                            char charAt4 = in.charAt(i3);
                            if (Character.isSurrogatePair(charAt3, charAt4)) {
                                int codePoint = Character.toCodePoint(charAt3, charAt4);
                                long j4 = position + 1;
                                UnsafeUtil.putByte(position, (byte) ((codePoint >>> 18) | 240));
                                long j5 = j4 + 1;
                                UnsafeUtil.putByte(j4, (byte) (((codePoint >>> 12) & 63) | 128));
                                long j6 = j5 + 1;
                                UnsafeUtil.putByte(j5, (byte) (((codePoint >>> 6) & 63) | 128));
                                long j7 = j6 + 1;
                                UnsafeUtil.putByte(j6, (byte) ((codePoint & 63) | 128));
                                i2 = i3;
                                position = j7;
                            }
                        } else {
                            i3 = i2;
                        }
                        throw new UnpairedSurrogateException(i3 - 1, length);
                    } else if (55296 <= charAt3 && charAt3 <= 57343 && ((i = i2 + 1) == length || !Character.isSurrogatePair(charAt3, in.charAt(i)))) {
                        throw new UnpairedSurrogateException(i2, length);
                    } else {
                        StringBuilder sb2 = new StringBuilder(46);
                        sb2.append("Failed writing ");
                        sb2.append(charAt3);
                        sb2.append(" at index ");
                        sb2.append(position);
                        throw new ArrayIndexOutOfBoundsException(sb2.toString());
                    }
                } else {
                    j = addressOffset;
                    long j8 = position + 1;
                    UnsafeUtil.putByte(position, (byte) ((charAt3 >>> 6) | 960));
                    UnsafeUtil.putByte(j8, (byte) ((charAt3 & '?') | 128));
                    position = j8 + 1;
                }
                i2++;
                addressOffset = j;
                c = 128;
            }
            out.position((int) (position - addressOffset));
        }

        private static int unsafeEstimateConsecutiveAscii(byte[] bytes, long offset, final int maxChars) {
            int i = 0;
            if (maxChars < 16) {
                return 0;
            }
            while (i < maxChars) {
                long j = 1 + offset;
                if (UnsafeUtil.getByte(bytes, offset) >= 0) {
                    i++;
                    offset = j;
                } else {
                    return i;
                }
            }
            return maxChars;
        }

        /* JADX WARN: Code restructure failed: missing block: B:22:0x0039, code lost:
            return -1;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        private static int partialIsValidUtf8(final byte[] r8, long r9, int r11) {
            /*
                int r0 = unsafeEstimateConsecutiveAscii(r8, r9, r11)
                int r11 = r11 - r0
                long r0 = (long) r0
                long r9 = r9 + r0
            L7:
                r0 = 0
                r1 = 0
            L9:
                r2 = 1
                if (r11 <= 0) goto L1a
                long r4 = r9 + r2
                byte r1 = com.google.protobuf.UnsafeUtil.getByte(r8, r9)
                if (r1 < 0) goto L19
                int r11 = r11 + (-1)
                r9 = r4
                goto L9
            L19:
                r9 = r4
            L1a:
                if (r11 != 0) goto L1d
                return r0
            L1d:
                int r11 = r11 + (-1)
                r0 = -32
                r4 = -65
                r5 = -1
                if (r1 >= r0) goto L3a
                if (r11 != 0) goto L29
                return r1
            L29:
                int r11 = r11 + (-1)
                r0 = -62
                if (r1 < r0) goto L39
                long r2 = r2 + r9
                byte r9 = com.google.protobuf.UnsafeUtil.getByte(r8, r9)
                if (r9 <= r4) goto L37
                goto L39
            L37:
                r9 = r2
                goto L93
            L39:
                return r5
            L3a:
                r6 = -16
                if (r1 >= r6) goto L67
                r6 = 2
                if (r11 >= r6) goto L46
                int r8 = unsafeIncompleteStateFor(r8, r1, r9, r11)
                return r8
            L46:
                int r11 = r11 + (-2)
                long r6 = r9 + r2
                byte r9 = com.google.protobuf.UnsafeUtil.getByte(r8, r9)
                if (r9 > r4) goto L66
                r10 = -96
                if (r1 != r0) goto L56
                if (r9 < r10) goto L66
            L56:
                r0 = -19
                if (r1 != r0) goto L5c
                if (r9 >= r10) goto L66
            L5c:
                long r2 = r2 + r6
                byte r9 = com.google.protobuf.UnsafeUtil.getByte(r8, r6)
                if (r9 <= r4) goto L64
                goto L66
            L64:
                r9 = r2
                goto L93
            L66:
                return r5
            L67:
                r0 = 3
                if (r11 >= r0) goto L6f
                int r8 = unsafeIncompleteStateFor(r8, r1, r9, r11)
                return r8
            L6f:
                int r11 = r11 + (-3)
                long r6 = r9 + r2
                byte r9 = com.google.protobuf.UnsafeUtil.getByte(r8, r9)
                if (r9 > r4) goto L95
                int r10 = r1 << 28
                int r9 = r9 + 112
                int r10 = r10 + r9
                int r9 = r10 >> 30
                if (r9 != 0) goto L95
                long r9 = r6 + r2
                byte r0 = com.google.protobuf.UnsafeUtil.getByte(r8, r6)
                if (r0 > r4) goto L95
                long r2 = r2 + r9
                byte r9 = com.google.protobuf.UnsafeUtil.getByte(r8, r9)
                if (r9 <= r4) goto L92
                goto L95
            L92:
                r9 = r2
            L93:
                goto L7
            L95:
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.Utf8.UnsafeProcessor.partialIsValidUtf8(byte[], long, int):int");
        }

        private static int unsafeIncompleteStateFor(byte[] bytes, int byte1, long offset, int remaining) {
            if (remaining != 0) {
                if (remaining != 1) {
                    if (remaining == 2) {
                        return Utf8.incompleteStateFor(byte1, UnsafeUtil.getByte(bytes, offset), UnsafeUtil.getByte(bytes, offset + 1));
                    }
                    throw new AssertionError();
                }
                return Utf8.incompleteStateFor(byte1, UnsafeUtil.getByte(bytes, offset));
            }
            return Utf8.incompleteStateFor(byte1);
        }
    }

    /* loaded from: classes2.dex */
    private static class DecodeUtil {
        /* JADX INFO: Access modifiers changed from: private */
        public static boolean isOneByte(byte b) {
            return b >= 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static boolean isTwoBytes(byte b) {
            return b < -32;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static boolean isThreeBytes(byte b) {
            return b < -16;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static void handleOneByte(byte byte1, char[] resultArr, int resultPos) {
            resultArr[resultPos] = (char) byte1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static void handleTwoBytes(byte byte1, byte byte2, char[] resultArr, int resultPos) throws InvalidProtocolBufferException {
            if (byte1 < -62 || isNotTrailingByte(byte2)) {
                throw InvalidProtocolBufferException.invalidUtf8();
            }
            resultArr[resultPos] = (char) (((byte1 & 31) << 6) | trailingByteValue(byte2));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static void handleThreeBytes(byte byte1, byte byte2, byte byte3, char[] resultArr, int resultPos) throws InvalidProtocolBufferException {
            if (isNotTrailingByte(byte2) || ((byte1 == -32 && byte2 < -96) || ((byte1 == -19 && byte2 >= -96) || isNotTrailingByte(byte3)))) {
                throw InvalidProtocolBufferException.invalidUtf8();
            }
            resultArr[resultPos] = (char) (((byte1 & 15) << 12) | (trailingByteValue(byte2) << 6) | trailingByteValue(byte3));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static void handleFourBytes(byte byte1, byte byte2, byte byte3, byte byte4, char[] resultArr, int resultPos) throws InvalidProtocolBufferException {
            if (isNotTrailingByte(byte2) || (((byte1 << 28) + (byte2 + 112)) >> 30) != 0 || isNotTrailingByte(byte3) || isNotTrailingByte(byte4)) {
                throw InvalidProtocolBufferException.invalidUtf8();
            }
            int trailingByteValue = ((byte1 & 7) << 18) | (trailingByteValue(byte2) << 12) | (trailingByteValue(byte3) << 6) | trailingByteValue(byte4);
            resultArr[resultPos] = highSurrogate(trailingByteValue);
            resultArr[resultPos + 1] = lowSurrogate(trailingByteValue);
        }

        private static boolean isNotTrailingByte(byte b) {
            return b > -65;
        }

        private static int trailingByteValue(byte b) {
            return b & 63;
        }

        private static char highSurrogate(int codePoint) {
            return (char) ((codePoint >>> 10) + 55232);
        }

        private static char lowSurrogate(int codePoint) {
            return (char) ((codePoint & 1023) + 56320);
        }
    }
}
