package repackaged.com.google.api.client.escape;

/* loaded from: classes2.dex */
public abstract class UnicodeEscaper extends Escaper {
    protected abstract char[] escape(final int p0);

    protected abstract int nextEscapeIndex(final CharSequence p0, final int p1, final int p2);

    /* JADX INFO: Access modifiers changed from: protected */
    public final String escapeSlow(final String s, int index) {
        int i;
        int length = s.length();
        char[] charBufferFromThreadLocal = Platform.charBufferFromThreadLocal();
        int i2 = 0;
        int i3 = 0;
        while (index < length) {
            int codePointAt = codePointAt(s, index, length);
            if (codePointAt < 0) {
                throw new IllegalArgumentException("Trailing high surrogate at end of input");
            }
            char[] escape = escape(codePointAt);
            int i4 = (Character.isSupplementaryCodePoint(codePointAt) ? 2 : 1) + index;
            if (escape != null) {
                int i5 = index - i2;
                int i6 = i3 + i5;
                int length2 = escape.length + i6;
                if (charBufferFromThreadLocal.length < length2) {
                    charBufferFromThreadLocal = growBuffer(charBufferFromThreadLocal, i3, length2 + (length - index) + 32);
                }
                if (i5 > 0) {
                    s.getChars(i2, index, charBufferFromThreadLocal, i3);
                    i3 = i6;
                }
                if (escape.length > 0) {
                    System.arraycopy(escape, 0, charBufferFromThreadLocal, i3, escape.length);
                    i3 += escape.length;
                }
                i2 = i4;
            }
            index = nextEscapeIndex(s, i4, length);
        }
        int i7 = length - i2;
        if (i7 <= 0) {
            i = i3;
        } else {
            i = i7 + i3;
            if (charBufferFromThreadLocal.length < i) {
                charBufferFromThreadLocal = growBuffer(charBufferFromThreadLocal, i3, i);
            }
            s.getChars(i2, length, charBufferFromThreadLocal, i3);
        }
        return new String(charBufferFromThreadLocal, 0, i);
    }

    protected static int codePointAt(final CharSequence seq, int index, final int end) {
        if (index >= end) {
            throw new IndexOutOfBoundsException("Index exceeds specified range");
        }
        int i = index + 1;
        char charAt = seq.charAt(index);
        if (charAt < 55296 || charAt > 57343) {
            return charAt;
        }
        if (charAt > 56319) {
            StringBuilder sb = new StringBuilder(82);
            sb.append("Unexpected low surrogate character '");
            sb.append(charAt);
            sb.append("' with value ");
            sb.append((int) charAt);
            sb.append(" at index ");
            sb.append(i - 1);
            throw new IllegalArgumentException(sb.toString());
        } else if (i == end) {
            return -charAt;
        } else {
            char charAt2 = seq.charAt(i);
            if (Character.isLowSurrogate(charAt2)) {
                return Character.toCodePoint(charAt, charAt2);
            }
            StringBuilder sb2 = new StringBuilder(83);
            sb2.append("Expected low surrogate but got char '");
            sb2.append(charAt2);
            sb2.append("' with value ");
            sb2.append((int) charAt2);
            sb2.append(" at index ");
            sb2.append(i);
            throw new IllegalArgumentException(sb2.toString());
        }
    }

    private static char[] growBuffer(final char[] dest, final int index, final int size) {
        char[] cArr = new char[size];
        if (index > 0) {
            System.arraycopy(dest, 0, cArr, 0, index);
        }
        return cArr;
    }
}
