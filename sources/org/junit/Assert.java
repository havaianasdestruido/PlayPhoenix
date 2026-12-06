package org.junit;

/* loaded from: classes2.dex */
public class Assert {
    public static void fail(String message) {
        if (message == null) {
            throw new AssertionError();
        }
        throw new AssertionError(message);
    }

    public static void assertEquals(long expected, long actual) {
        assertEquals(null, expected, actual);
    }

    public static void assertEquals(String message, long expected, long actual) {
        if (expected != actual) {
            failNotEquals(message, Long.valueOf(expected), Long.valueOf(actual));
        }
    }

    private static void failNotEquals(String message, Object expected, Object actual) {
        fail(format(message, expected, actual));
    }

    static String format(String message, Object expected, Object actual) {
        String str = "";
        if (message != null && !message.equals("")) {
            str = String.valueOf(message).concat(" ");
        }
        String valueOf = String.valueOf(expected);
        String valueOf2 = String.valueOf(actual);
        if (valueOf.equals(valueOf2)) {
            String formatClassAndValue = formatClassAndValue(expected, valueOf);
            String formatClassAndValue2 = formatClassAndValue(actual, valueOf2);
            StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 20 + String.valueOf(formatClassAndValue).length() + String.valueOf(formatClassAndValue2).length());
            sb.append(str);
            sb.append("expected: ");
            sb.append(formatClassAndValue);
            sb.append(" but was: ");
            sb.append(formatClassAndValue2);
            return sb.toString();
        }
        StringBuilder sb2 = new StringBuilder(String.valueOf(str).length() + 22 + String.valueOf(valueOf).length() + String.valueOf(valueOf2).length());
        sb2.append(str);
        sb2.append("expected:<");
        sb2.append(valueOf);
        sb2.append("> but was:<");
        sb2.append(valueOf2);
        sb2.append(">");
        return sb2.toString();
    }

    private static String formatClassAndValue(Object value, String valueString) {
        String name = value == null ? "null" : value.getClass().getName();
        StringBuilder sb = new StringBuilder(String.valueOf(name).length() + 2 + String.valueOf(valueString).length());
        sb.append(name);
        sb.append("<");
        sb.append(valueString);
        sb.append(">");
        return sb.toString();
    }
}
