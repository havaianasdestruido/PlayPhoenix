package org.codehaus.jackson.io;

/* loaded from: classes2.dex */
public final class NumberInput {
    static final String MIN_LONG_STR_NO_SIGN = String.valueOf(Long.MIN_VALUE).substring(1);
    static final String MAX_LONG_STR = String.valueOf(Long.MAX_VALUE);

    public static final int parseInt(char[] cArr, int i, int i2) {
        int i3 = 0;
        int i4 = cArr[i] - '0';
        int i5 = i2 + i;
        int i6 = i + 1;
        if (i6 < i5) {
            int i7 = (i4 * 10) + (cArr[i6] - '0');
            int i8 = i6 + 1;
            if (i8 < i5) {
                int i9 = (i7 * 10) + (cArr[i8] - '0');
                int i10 = i8 + 1;
                if (i10 < i5) {
                    int i11 = (i9 * 10) + (cArr[i10] - '0');
                    int i12 = i10 + 1;
                    if (i12 < i5) {
                        int i13 = (i11 * 10) + (cArr[i12] - '0');
                        int i14 = i12 + 1;
                        if (i14 < i5) {
                            int i15 = (i13 * 10) + (cArr[i14] - '0');
                            int i16 = i14 + 1;
                            if (i16 < i5) {
                                int i17 = (i15 * 10) + (cArr[i16] - '0');
                                int i18 = i16 + 1;
                                if (i18 < i5) {
                                    int i19 = (i17 * 10) + (cArr[i18] - '0');
                                    if (i18 + 1 < i5) {
                                        return (i19 * 10) + (cArr[i3] - '0');
                                    }
                                    return i19;
                                }
                                return i17;
                            }
                            return i15;
                        }
                        return i13;
                    }
                    return i11;
                }
                return i9;
            }
            return i7;
        }
        return i4;
    }

    public static final long parseLong(char[] cArr, int i, int i2) {
        int i3 = i2 - 9;
        return (parseInt(cArr, i, i3) * 1000000000) + parseInt(cArr, i + i3, 9);
    }

    public static final boolean inLongRange(char[] cArr, int i, int i2, boolean z) {
        String str = z ? MIN_LONG_STR_NO_SIGN : MAX_LONG_STR;
        int length = str.length();
        if (i2 < length) {
            return true;
        }
        if (i2 > length) {
            return false;
        }
        for (int i3 = 0; i3 < length; i3++) {
            int charAt = cArr[i + i3] - str.charAt(i3);
            if (charAt != 0) {
                return charAt < 0;
            }
        }
        return true;
    }

    public static int parseAsInt(String str, int i) {
        if (str == null) {
            return i;
        }
        String trim = str.trim();
        int length = trim.length();
        if (length == 0) {
            return i;
        }
        int i2 = 0;
        if (length > 0) {
            char charAt = trim.charAt(0);
            if (charAt == '+') {
                trim = trim.substring(1);
                length = trim.length();
            } else if (charAt == '-') {
                i2 = 1;
            }
        }
        while (i2 < length) {
            char charAt2 = trim.charAt(i2);
            if (charAt2 <= '9' && charAt2 >= '0') {
                i2++;
            } else {
                try {
                    return (int) parseDouble(trim);
                } catch (NumberFormatException e) {
                    return i;
                }
            }
        }
        try {
            return Integer.parseInt(trim);
        } catch (NumberFormatException e2) {
            return i;
        }
    }

    public static long parseAsLong(String str, long j) {
        if (str == null) {
            return j;
        }
        String trim = str.trim();
        int length = trim.length();
        if (length == 0) {
            return j;
        }
        int i = 0;
        if (length > 0) {
            char charAt = trim.charAt(0);
            if (charAt == '+') {
                trim = trim.substring(1);
                length = trim.length();
            } else if (charAt == '-') {
                i = 1;
            }
        }
        while (i < length) {
            char charAt2 = trim.charAt(i);
            if (charAt2 <= '9' && charAt2 >= '0') {
                i++;
            } else {
                try {
                    return (long) parseDouble(trim);
                } catch (NumberFormatException e) {
                    return j;
                }
            }
        }
        try {
            return Long.parseLong(trim);
        } catch (NumberFormatException e2) {
            return j;
        }
    }

    public static double parseAsDouble(String str, double d) {
        if (str == null) {
            return d;
        }
        String trim = str.trim();
        if (trim.length() == 0) {
            return d;
        }
        try {
            return parseDouble(trim);
        } catch (NumberFormatException e) {
            return d;
        }
    }

    public static final double parseDouble(String str) throws NumberFormatException {
        if ("2.2250738585072012e-308".equals(str)) {
            return Double.MIN_NORMAL;
        }
        return Double.parseDouble(str);
    }
}
