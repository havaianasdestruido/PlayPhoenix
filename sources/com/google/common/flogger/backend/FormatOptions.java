package com.google.common.flogger.backend;

import com.google.common.flogger.parser.ParseException;

/* loaded from: classes2.dex */
public final class FormatOptions {
    private static final FormatOptions DEFAULT;
    private static final long ENCODED_FLAG_INDICES;
    private final int flags;
    private final int precision;
    private final int width;

    static {
        long j = 0;
        for (int i = 0; i < " #(+,-0".length(); i++) {
            j |= (i + 1) << ((int) ((" #(+,-0".charAt(i) - ' ') * 3));
        }
        ENCODED_FLAG_INDICES = j;
        DEFAULT = new FormatOptions(0, -1, -1);
    }

    private static int indexOfFlagCharacter(char c) {
        return ((int) ((ENCODED_FLAG_INDICES >>> ((c - ' ') * 3)) & 7)) - 1;
    }

    public static FormatOptions getDefault() {
        return DEFAULT;
    }

    public static FormatOptions parse(String message, int pos, int end, boolean isUpperCase) throws ParseException {
        if (pos == end && !isUpperCase) {
            return DEFAULT;
        }
        int i = isUpperCase ? 128 : 0;
        while (pos != end) {
            int i2 = pos + 1;
            char charAt = message.charAt(pos);
            if (charAt >= ' ' && charAt <= '0') {
                int indexOfFlagCharacter = indexOfFlagCharacter(charAt);
                if (indexOfFlagCharacter < 0) {
                    if (charAt == '.') {
                        return new FormatOptions(i, -1, parsePrecision(message, i2, end));
                    }
                    throw ParseException.atPosition("invalid flag", message, i2 - 1);
                }
                int i3 = 1 << indexOfFlagCharacter;
                if ((i & i3) != 0) {
                    throw ParseException.atPosition("repeated flag", message, i2 - 1);
                }
                i |= i3;
                pos = i2;
            } else {
                int i4 = i2 - 1;
                if (charAt > '9') {
                    throw ParseException.atPosition("invalid flag", message, i4);
                }
                int i5 = charAt - '0';
                while (i2 != end) {
                    int i6 = i2 + 1;
                    char charAt2 = message.charAt(i2);
                    if (charAt2 == '.') {
                        return new FormatOptions(i, i5, parsePrecision(message, i6, end));
                    }
                    char c = (char) (charAt2 - '0');
                    if (c >= '\n') {
                        throw ParseException.atPosition("invalid width character", message, i6 - 1);
                    }
                    i5 = (i5 * 10) + c;
                    if (i5 > 999999) {
                        throw ParseException.withBounds("width too large", message, i4, end);
                    }
                    i2 = i6;
                }
                return new FormatOptions(i, i5, -1);
            }
        }
        return new FormatOptions(i, -1, -1);
    }

    private static int parsePrecision(String message, int start, int end) throws ParseException {
        if (start == end) {
            throw ParseException.atPosition("missing precision", message, start - 1);
        }
        int i = 0;
        for (int i2 = start; i2 < end; i2++) {
            char charAt = (char) (message.charAt(i2) - '0');
            if (charAt >= '\n') {
                throw ParseException.atPosition("invalid precision character", message, i2);
            }
            i = (i * 10) + charAt;
            if (i > 999999) {
                throw ParseException.withBounds("precision too large", message, start, end);
            }
        }
        if (i == 0 && end != start + 1) {
            throw ParseException.withBounds("invalid precision", message, start, end);
        }
        return i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int parseValidFlags(String flagChars, boolean hasUpperVariant) {
        int i = hasUpperVariant ? 128 : 0;
        for (int i2 = 0; i2 < flagChars.length(); i2++) {
            int indexOfFlagCharacter = indexOfFlagCharacter(flagChars.charAt(i2));
            if (indexOfFlagCharacter < 0) {
                String valueOf = String.valueOf(flagChars);
                throw new IllegalArgumentException(valueOf.length() != 0 ? "invalid flags: ".concat(valueOf) : new String("invalid flags: "));
            }
            i |= 1 << indexOfFlagCharacter;
        }
        return i;
    }

    private FormatOptions(int flags, int width, int precision) {
        this.flags = flags;
        this.width = width;
        this.precision = precision;
    }

    public FormatOptions filter(int allowedFlags, boolean allowWidth, boolean allowPrecision) {
        if (isDefault()) {
            return this;
        }
        int i = allowedFlags & this.flags;
        int i2 = allowWidth ? this.width : -1;
        int i3 = allowPrecision ? this.precision : -1;
        if (i == 0 && i2 == -1 && i3 == -1) {
            return DEFAULT;
        }
        if (i == this.flags && i2 == this.width && i3 == this.precision) {
            return this;
        }
        return new FormatOptions(i, i2, i3);
    }

    public boolean isDefault() {
        return this == getDefault();
    }

    public int getWidth() {
        return this.width;
    }

    public int getPrecision() {
        return this.precision;
    }

    public boolean validate(int allowedFlags, boolean allowPrecision) {
        if (isDefault()) {
            return true;
        }
        if (((allowedFlags ^ (-1)) & this.flags) != 0) {
            return false;
        }
        if (allowPrecision || this.precision == -1) {
            return checkFlagConsistency(this.flags, getWidth() != -1);
        }
        return false;
    }

    static boolean checkFlagConsistency(int flags, boolean hasWidth) {
        int i;
        if ((flags & 9) == 9 || (i = flags & 96) == 96) {
            return false;
        }
        return i == 0 || hasWidth;
    }

    public boolean areValidFor(FormatChar formatChar) {
        return validate(formatChar.getAllowedFlags(), formatChar.getType().supportsPrecision());
    }

    public int getFlags() {
        return this.flags;
    }

    public boolean shouldUpperCase() {
        return (this.flags & 128) != 0;
    }

    public StringBuilder appendPrintfOptions(StringBuilder out) {
        if (!isDefault()) {
            int i = this.flags & (-129);
            int i2 = 0;
            while (true) {
                int i3 = 1 << i2;
                if (i3 > i) {
                    break;
                }
                if ((i3 & i) != 0) {
                    out.append(" #(+,-0".charAt(i2));
                }
                i2++;
            }
            int i4 = this.width;
            if (i4 != -1) {
                out.append(i4);
            }
            if (this.precision != -1) {
                out.append('.');
                out.append(this.precision);
            }
        }
        return out;
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (o instanceof FormatOptions) {
            FormatOptions formatOptions = (FormatOptions) o;
            return formatOptions.flags == this.flags && formatOptions.width == this.width && formatOptions.precision == this.precision;
        }
        return false;
    }

    public int hashCode() {
        return (((this.flags * 31) + this.width) * 31) + this.precision;
    }
}
