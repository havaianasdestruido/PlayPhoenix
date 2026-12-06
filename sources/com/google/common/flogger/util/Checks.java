package com.google.common.flogger.util;

/* loaded from: classes2.dex */
public class Checks {
    public static <T> T checkNotNull(T value, String name) {
        if (value == null) {
            throw new NullPointerException(String.valueOf(name).concat(" must not be null"));
        }
        return value;
    }

    public static void checkArgument(boolean condition, String message) {
        if (!condition) {
            throw new IllegalArgumentException(message);
        }
    }

    public static String checkMetadataIdentifier(String s) {
        if (s.isEmpty()) {
            throw new IllegalArgumentException("identifier must not be empty");
        }
        if (!isLetter(s.charAt(0))) {
            String valueOf = String.valueOf(s);
            throw new IllegalArgumentException(valueOf.length() != 0 ? "identifier must start with an ASCII letter: ".concat(valueOf) : new String("identifier must start with an ASCII letter: "));
        }
        for (int i = 1; i < s.length(); i++) {
            char charAt = s.charAt(i);
            if (!isLetter(charAt) && ((charAt < '0' || charAt > '9') && charAt != '_')) {
                String valueOf2 = String.valueOf(s);
                throw new IllegalArgumentException(valueOf2.length() != 0 ? "identifier must contain only ASCII letters, digits or underscore: ".concat(valueOf2) : new String("identifier must contain only ASCII letters, digits or underscore: "));
            }
        }
        return s;
    }

    private static boolean isLetter(char c) {
        return ('a' <= c && c <= 'z') || ('A' <= c && c <= 'Z');
    }
}
