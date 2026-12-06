package com.google.protobuf.nano;

import java.lang.reflect.Array;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* loaded from: classes2.dex */
public final class MessageNanoPrinter {
    private MessageNanoPrinter() {
    }

    public static <T extends MessageNano> String print(T message) {
        if (message == null) {
            return "";
        }
        StringBuffer stringBuffer = new StringBuffer();
        try {
            print(null, message, new StringBuffer(), stringBuffer);
            return stringBuffer.toString();
        } catch (IllegalAccessException e) {
            String valueOf = String.valueOf(e.getMessage());
            return valueOf.length() != 0 ? "Error printing proto: ".concat(valueOf) : new String("Error printing proto: ");
        } catch (InvocationTargetException e2) {
            String valueOf2 = String.valueOf(e2.getMessage());
            return valueOf2.length() != 0 ? "Error printing proto: ".concat(valueOf2) : new String("Error printing proto: ");
        }
    }

    private static void print(String identifier, Object object, StringBuffer indentBuf, StringBuffer buf) throws IllegalAccessException, InvocationTargetException {
        Field[] fields;
        if (object != null) {
            if (object instanceof MessageNano) {
                int length = indentBuf.length();
                if (identifier != null) {
                    buf.append(indentBuf);
                    buf.append(deCamelCaseify(identifier));
                    buf.append(" <\n");
                    indentBuf.append("  ");
                }
                Class<?> cls = object.getClass();
                for (Field field : cls.getFields()) {
                    int modifiers = field.getModifiers();
                    String name = field.getName();
                    if (!"cachedSize".equals(name) && (modifiers & 1) == 1 && (modifiers & 8) != 8 && !name.startsWith("_") && !name.endsWith("_")) {
                        Class<?> type = field.getType();
                        Object obj = field.get(object);
                        if (type.isArray()) {
                            if (type.getComponentType() == Byte.TYPE) {
                                print(name, obj, indentBuf, buf);
                            } else {
                                int length2 = obj == null ? 0 : Array.getLength(obj);
                                for (int i = 0; i < length2; i++) {
                                    print(name, Array.get(obj, i), indentBuf, buf);
                                }
                            }
                        } else {
                            print(name, obj, indentBuf, buf);
                        }
                    }
                }
                for (Method method : cls.getMethods()) {
                    String name2 = method.getName();
                    if (name2.startsWith("set")) {
                        String substring = name2.substring(3);
                        try {
                            String valueOf = String.valueOf(substring);
                            if (((Boolean) cls.getMethod(valueOf.length() != 0 ? "has".concat(valueOf) : new String("has"), new Class[0]).invoke(object, new Object[0])).booleanValue()) {
                                try {
                                    String valueOf2 = String.valueOf(substring);
                                    print(substring, cls.getMethod(valueOf2.length() != 0 ? "get".concat(valueOf2) : new String("get"), new Class[0]).invoke(object, new Object[0]), indentBuf, buf);
                                } catch (NoSuchMethodException e) {
                                }
                            }
                        } catch (NoSuchMethodException e2) {
                        }
                    }
                }
                if (identifier != null) {
                    indentBuf.setLength(length);
                    buf.append(indentBuf);
                    buf.append(">\n");
                    return;
                }
                return;
            }
            String deCamelCaseify = deCamelCaseify(identifier);
            buf.append(indentBuf);
            buf.append(deCamelCaseify);
            buf.append(": ");
            if (object instanceof String) {
                String sanitizeString = sanitizeString((String) object);
                buf.append("\"");
                buf.append(sanitizeString);
                buf.append("\"");
            } else if (object instanceof byte[]) {
                appendQuotedBytes((byte[]) object, buf);
            } else {
                buf.append(object);
            }
            buf.append("\n");
        }
    }

    private static String deCamelCaseify(String identifier) {
        StringBuffer stringBuffer = new StringBuffer();
        for (int i = 0; i < identifier.length(); i++) {
            char charAt = identifier.charAt(i);
            if (i == 0) {
                stringBuffer.append(Character.toLowerCase(charAt));
            } else if (Character.isUpperCase(charAt)) {
                stringBuffer.append('_');
                stringBuffer.append(Character.toLowerCase(charAt));
            } else {
                stringBuffer.append(charAt);
            }
        }
        return stringBuffer.toString();
    }

    private static String sanitizeString(String str) {
        if (!str.startsWith("http") && str.length() > 200) {
            str = String.valueOf(str.substring(0, 200)).concat("[...]");
        }
        return escapeString(str);
    }

    private static String escapeString(String str) {
        int length = str.length();
        StringBuilder sb = new StringBuilder(length);
        for (int i = 0; i < length; i++) {
            char charAt = str.charAt(i);
            if (charAt < ' ' || charAt > '~' || charAt == '\"' || charAt == '\'') {
                sb.append(String.format("\\u%04x", Integer.valueOf(charAt)));
            } else {
                sb.append(charAt);
            }
        }
        return sb.toString();
    }

    private static void appendQuotedBytes(byte[] bytes, StringBuffer builder) {
        if (bytes == null) {
            builder.append("\"\"");
            return;
        }
        builder.append('\"');
        for (byte b : bytes) {
            int i = b & 255;
            if (i == 92 || i == 34) {
                builder.append('\\');
                builder.append((char) i);
            } else if (i < 32 || i >= 127) {
                builder.append(String.format("\\%03o", Integer.valueOf(i)));
            } else {
                builder.append((char) i);
            }
        }
        builder.append('\"');
    }
}
