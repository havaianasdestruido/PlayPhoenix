package com.google.common.io;

import android.support.v4.app.FragmentTransaction;
import com.google.common.base.Preconditions;
import com.google.common.math.IntMath;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Deque;

/* loaded from: classes2.dex */
public final class ByteStreams {
    private static final OutputStream NULL_OUTPUT_STREAM = new OutputStream() { // from class: com.google.common.io.ByteStreams.1
        @Override // java.io.OutputStream
        public void write(int b) {
        }

        @Override // java.io.OutputStream
        public void write(byte[] b) {
            Preconditions.checkNotNull(b);
        }

        @Override // java.io.OutputStream
        public void write(byte[] b, int off, int len) {
            Preconditions.checkNotNull(b);
        }

        public String toString() {
            return "ByteStreams.nullOutputStream()";
        }
    };

    static byte[] createBuffer() {
        return new byte[FragmentTransaction.TRANSIT_EXIT_MASK];
    }

    public static long copy(InputStream from, OutputStream to) throws IOException {
        Preconditions.checkNotNull(from);
        Preconditions.checkNotNull(to);
        byte[] createBuffer = createBuffer();
        long j = 0;
        while (true) {
            int read = from.read(createBuffer);
            if (read != -1) {
                to.write(createBuffer, 0, read);
                j += read;
            } else {
                return j;
            }
        }
    }

    private static byte[] toByteArrayInternal(InputStream in, Deque<byte[]> bufs, int totalLen) throws IOException {
        int i = FragmentTransaction.TRANSIT_EXIT_MASK;
        while (totalLen < 2147483639) {
            int min = Math.min(i, 2147483639 - totalLen);
            byte[] bArr = new byte[min];
            bufs.add(bArr);
            int i2 = 0;
            while (i2 < min) {
                int read = in.read(bArr, i2, min - i2);
                if (read == -1) {
                    return combineBuffers(bufs, totalLen);
                }
                i2 += read;
                totalLen += read;
            }
            i = IntMath.saturatedMultiply(i, 2);
        }
        if (in.read() == -1) {
            return combineBuffers(bufs, 2147483639);
        }
        throw new OutOfMemoryError("input is too large to fit in a byte array");
    }

    private static byte[] combineBuffers(Deque<byte[]> bufs, int totalLen) {
        byte[] bArr = new byte[totalLen];
        int i = totalLen;
        while (i > 0) {
            byte[] removeFirst = bufs.removeFirst();
            int min = Math.min(i, removeFirst.length);
            System.arraycopy(removeFirst, 0, bArr, totalLen - i, min);
            i -= min;
        }
        return bArr;
    }

    public static byte[] toByteArray(InputStream in) throws IOException {
        Preconditions.checkNotNull(in);
        return toByteArrayInternal(in, new ArrayDeque(20), 0);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static byte[] toByteArray(InputStream in, long expectedSize) throws IOException {
        Preconditions.checkArgument(expectedSize >= 0, "expectedSize (%s) must be non-negative", expectedSize);
        if (expectedSize > 2147483639) {
            StringBuilder sb = new StringBuilder(62);
            sb.append(expectedSize);
            sb.append(" bytes is too large to fit in a byte array");
            throw new OutOfMemoryError(sb.toString());
        }
        int i = (int) expectedSize;
        byte[] bArr = new byte[i];
        int i2 = i;
        while (i2 > 0) {
            int i3 = i - i2;
            int read = in.read(bArr, i3, i2);
            if (read == -1) {
                return Arrays.copyOf(bArr, i3);
            }
            i2 -= read;
        }
        int read2 = in.read();
        if (read2 == -1) {
            return bArr;
        }
        ArrayDeque arrayDeque = new ArrayDeque(22);
        arrayDeque.add(bArr);
        arrayDeque.add(new byte[]{(byte) read2});
        return toByteArrayInternal(in, arrayDeque, i + 1);
    }

    public static void readFully(InputStream in, byte[] b) throws IOException {
        readFully(in, b, 0, b.length);
    }

    public static void readFully(InputStream in, byte[] b, int off, int len) throws IOException {
        int read = read(in, b, off, len);
        if (read != len) {
            StringBuilder sb = new StringBuilder(81);
            sb.append("reached end of stream after reading ");
            sb.append(read);
            sb.append(" bytes; ");
            sb.append(len);
            sb.append(" bytes expected");
            throw new EOFException(sb.toString());
        }
    }

    public static int read(InputStream in, byte[] b, int off, int len) throws IOException {
        Preconditions.checkNotNull(in);
        Preconditions.checkNotNull(b);
        if (len < 0) {
            throw new IndexOutOfBoundsException("len is negative");
        }
        int i = 0;
        while (i < len) {
            int read = in.read(b, off + i, len - i);
            if (read == -1) {
                break;
            }
            i += read;
        }
        return i;
    }
}
