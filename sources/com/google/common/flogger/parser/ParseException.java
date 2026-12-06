package com.google.common.flogger.parser;

/* loaded from: classes2.dex */
public final class ParseException extends RuntimeException {
    public static ParseException withBounds(String errorMessage, String logMessage, int start, int end) {
        return new ParseException(msg(errorMessage, logMessage, start, end), logMessage);
    }

    public static ParseException atPosition(String errorMessage, String logMessage, int position) {
        return new ParseException(msg(errorMessage, logMessage, position, position + 1), logMessage);
    }

    public static ParseException withStartPosition(String errorMessage, String logMessage, int start) {
        return new ParseException(msg(errorMessage, logMessage, start, -1), logMessage);
    }

    public static ParseException generic(String errorMessage, String logMessage) {
        return new ParseException(errorMessage, logMessage);
    }

    private ParseException(String errorMessage, String logMessage) {
        super(errorMessage);
    }

    private static String msg(String errorMessage, String logMessage, int errorStart, int errorEnd) {
        if (errorEnd < 0) {
            errorEnd = logMessage.length();
        }
        StringBuilder sb = new StringBuilder(errorMessage);
        sb.append(": ");
        if (errorStart > "...".length() + 5) {
            sb.append("...");
            sb.append((CharSequence) logMessage, errorStart - 5, errorStart);
        } else {
            sb.append((CharSequence) logMessage, 0, errorStart);
        }
        sb.append('[');
        sb.append(logMessage.substring(errorStart, errorEnd));
        sb.append(']');
        if (logMessage.length() - errorEnd > "...".length() + 5) {
            sb.append((CharSequence) logMessage, errorEnd, errorEnd + 5);
            sb.append("...");
        } else {
            sb.append((CharSequence) logMessage, errorEnd, logMessage.length());
        }
        return sb.toString();
    }

    @Override // java.lang.Throwable
    public synchronized Throwable fillInStackTrace() {
        return this;
    }
}
