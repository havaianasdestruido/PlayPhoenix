package repackaged.com.google.api.client.escape;

/* loaded from: classes2.dex */
public class PercentEscaper extends UnicodeEscaper {
    private final boolean plusForSpace;
    private final boolean[] safeOctets;
    private static final char[] URI_ESCAPED_SPACE = {'+'};
    private static final char[] UPPER_HEX_DIGITS = "0123456789ABCDEF".toCharArray();

    public PercentEscaper(final String safeChars, final boolean plusForSpace) {
        if (safeChars.matches(".*[0-9A-Za-z].*")) {
            throw new IllegalArgumentException("Alphanumeric characters are always 'safe' and should not be explicitly specified");
        }
        if (plusForSpace && safeChars.contains(" ")) {
            throw new IllegalArgumentException("plusForSpace cannot be specified when space is a 'safe' character");
        }
        if (safeChars.contains("%")) {
            throw new IllegalArgumentException("The '%' character cannot be specified as 'safe'");
        }
        this.plusForSpace = plusForSpace;
        this.safeOctets = createSafeOctets(safeChars);
    }

    private static boolean[] createSafeOctets(final String safeChars) {
        char[] charArray = safeChars.toCharArray();
        int i = 122;
        for (char c : charArray) {
            i = Math.max((int) c, i);
        }
        boolean[] zArr = new boolean[i + 1];
        for (int i2 = 48; i2 <= 57; i2++) {
            zArr[i2] = true;
        }
        for (int i3 = 65; i3 <= 90; i3++) {
            zArr[i3] = true;
        }
        for (int i4 = 97; i4 <= 122; i4++) {
            zArr[i4] = true;
        }
        for (char c2 : charArray) {
            zArr[c2] = true;
        }
        return zArr;
    }

    @Override // repackaged.com.google.api.client.escape.UnicodeEscaper
    protected int nextEscapeIndex(final CharSequence csq, int index, final int end) {
        while (index < end) {
            char charAt = csq.charAt(index);
            boolean[] zArr = this.safeOctets;
            if (charAt >= zArr.length || !zArr[charAt]) {
                break;
            }
            index++;
        }
        return index;
    }

    @Override // repackaged.com.google.api.client.escape.Escaper
    public String escape(final String s) {
        int length = s.length();
        for (int i = 0; i < length; i++) {
            char charAt = s.charAt(i);
            boolean[] zArr = this.safeOctets;
            if (charAt >= zArr.length || !zArr[charAt]) {
                return escapeSlow(s, i);
            }
        }
        return s;
    }

    @Override // repackaged.com.google.api.client.escape.UnicodeEscaper
    protected char[] escape(int cp) {
        boolean[] zArr = this.safeOctets;
        if (cp < zArr.length && zArr[cp]) {
            return null;
        }
        if (cp == 32 && this.plusForSpace) {
            return URI_ESCAPED_SPACE;
        }
        if (cp <= 127) {
            char[] cArr = UPPER_HEX_DIGITS;
            return new char[]{'%', cArr[cp >>> 4], cArr[cp & 15]};
        } else if (cp <= 2047) {
            char[] cArr2 = UPPER_HEX_DIGITS;
            char[] cArr3 = {'%', 0, 0, '%', 0, cArr2[cp & 15]};
            int i = cp >>> 4;
            cArr3[4] = cArr2[(i & 3) | 8];
            int i2 = i >>> 2;
            cArr3[2] = cArr2[i2 & 15];
            cArr3[1] = cArr2[(i2 >>> 4) | 12];
            return cArr3;
        } else if (cp <= 65535) {
            char[] cArr4 = UPPER_HEX_DIGITS;
            char[] cArr5 = {'%', 'E', 0, '%', 0, 0, '%', 0, cArr4[cp & 15]};
            int i3 = cp >>> 4;
            cArr5[7] = cArr4[(i3 & 3) | 8];
            int i4 = i3 >>> 2;
            cArr5[5] = cArr4[i4 & 15];
            int i5 = i4 >>> 4;
            cArr5[4] = cArr4[(i5 & 3) | 8];
            cArr5[2] = cArr4[i5 >>> 2];
            return cArr5;
        } else if (cp <= 1114111) {
            char[] cArr6 = UPPER_HEX_DIGITS;
            char[] cArr7 = {'%', 'F', 0, '%', 0, 0, '%', 0, 0, '%', 0, cArr6[cp & 15]};
            int i6 = cp >>> 4;
            cArr7[10] = cArr6[(i6 & 3) | 8];
            int i7 = i6 >>> 2;
            cArr7[8] = cArr6[i7 & 15];
            int i8 = i7 >>> 4;
            cArr7[7] = cArr6[(i8 & 3) | 8];
            int i9 = i8 >>> 2;
            cArr7[5] = cArr6[i9 & 15];
            int i10 = i9 >>> 4;
            cArr7[4] = cArr6[(i10 & 3) | 8];
            cArr7[2] = cArr6[(i10 >>> 2) & 7];
            return cArr7;
        } else {
            StringBuilder sb = new StringBuilder(43);
            sb.append("Invalid unicode character value ");
            sb.append(cp);
            throw new IllegalArgumentException(sb.toString());
        }
    }
}
