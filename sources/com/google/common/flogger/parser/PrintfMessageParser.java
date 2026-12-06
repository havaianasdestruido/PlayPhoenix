package com.google.common.flogger.parser;

/* loaded from: classes2.dex */
public abstract class PrintfMessageParser extends MessageParser {
    private static final String SYSTEM_NEWLINE = getSafeSystemNewline();

    abstract int parsePrintfTerm(MessageBuilder<?> builder, int index, String message, int termStart, int specStart, int formatStart) throws ParseException;

    static String getSafeSystemNewline() {
        try {
            String property = System.getProperty("line.separator");
            if (property.matches("\\n|\\r(?:\\n)?")) {
                return property;
            }
            return "\n";
        } catch (SecurityException e) {
            return "\n";
        }
    }

    @Override // com.google.common.flogger.parser.MessageParser
    public final void unescape(StringBuilder out, String message, int start, int end) {
        unescapePrintf(out, message, start, end);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.common.flogger.parser.MessageParser
    public final <T> void parseImpl(MessageBuilder<T> builder) throws ParseException {
        int i;
        int i2;
        int i3;
        int i4;
        String message = builder.getMessage();
        int nextPrintfTerm = nextPrintfTerm(message, 0);
        int i5 = 0;
        int i6 = -1;
        while (nextPrintfTerm >= 0) {
            int i7 = nextPrintfTerm + 1;
            int i8 = i7;
            int i9 = 0;
            while (i8 < message.length()) {
                int i10 = i8 + 1;
                char charAt = message.charAt(i8);
                char c = (char) (charAt - '0');
                if (c < '\n') {
                    i9 = (i9 * 10) + c;
                    if (i9 < 1000000) {
                        i8 = i10;
                    } else {
                        throw ParseException.withBounds("index too large", message, nextPrintfTerm, i10);
                    }
                } else {
                    if (charAt == '$') {
                        if ((i10 - 1) - i7 == 0) {
                            throw ParseException.withBounds("missing index", message, nextPrintfTerm, i10);
                        }
                        if (message.charAt(i7) == '0') {
                            throw ParseException.withBounds("index has leading zero", message, nextPrintfTerm, i10);
                        }
                        int i11 = i9 - 1;
                        if (i10 == message.length()) {
                            throw ParseException.withStartPosition("unterminated parameter", message, nextPrintfTerm);
                        }
                        i4 = i10 + 1;
                        message.charAt(i10);
                        i2 = i5;
                        i = i11;
                        i3 = i10;
                    } else if (charAt == '<') {
                        if (i6 == -1) {
                            throw ParseException.withBounds("invalid relative parameter", message, nextPrintfTerm, i10);
                        }
                        if (i10 == message.length()) {
                            throw ParseException.withStartPosition("unterminated parameter", message, nextPrintfTerm);
                        }
                        message.charAt(i10);
                        i2 = i5;
                        i = i6;
                        i4 = i10 + 1;
                        i3 = i10;
                    } else {
                        i = i5;
                        i2 = i5 + 1;
                        i3 = i7;
                        i4 = i10;
                    }
                    nextPrintfTerm = nextPrintfTerm(message, parsePrintfTerm(builder, i, message, nextPrintfTerm, i3, findFormatChar(message, nextPrintfTerm, i4 - 1)));
                    i6 = i;
                    i5 = i2;
                }
            }
            throw ParseException.withStartPosition("unterminated parameter", message, nextPrintfTerm);
        }
    }

    static int nextPrintfTerm(String message, int pos) throws ParseException {
        while (pos < message.length()) {
            int i = pos + 1;
            if (message.charAt(pos) != '%') {
                pos = i;
            } else if (i < message.length()) {
                char charAt = message.charAt(i);
                if (charAt == '%' || charAt == 'n') {
                    pos = i + 1;
                } else {
                    return i - 1;
                }
            } else {
                throw ParseException.withStartPosition("trailing unquoted '%' character", message, i - 1);
            }
        }
        return -1;
    }

    private static int findFormatChar(String message, int termStart, int pos) throws ParseException {
        while (pos < message.length()) {
            if (((char) ((message.charAt(pos) & 65503) - 65)) >= 26) {
                pos++;
            } else {
                return pos;
            }
        }
        throw ParseException.withStartPosition("unterminated parameter", message, termStart);
    }

    static void unescapePrintf(StringBuilder out, String message, int start, int end) {
        int i = start;
        while (start < end) {
            int i2 = start + 1;
            if (message.charAt(start) == '%') {
                if (i2 == end) {
                    break;
                }
                char charAt = message.charAt(i2);
                if (charAt == '%') {
                    out.append((CharSequence) message, i, i2);
                } else if (charAt == 'n') {
                    out.append((CharSequence) message, i, i2 - 1);
                    out.append(SYSTEM_NEWLINE);
                }
                i = i2 + 1;
                start = i;
            }
            start = i2;
        }
        if (i < end) {
            out.append((CharSequence) message, i, end);
        }
    }
}
