package com.google.android.gms.common.util;

import android.text.TextUtils;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* loaded from: classes.dex */
public final class JsonUtils {
    private static final Pattern escapedJsonCharacterPattern = Pattern.compile("\\\\.");
    private static final Pattern unescapedJsonCharacterPattern = Pattern.compile("[\\\\\"/\b\f\n\r\t]");

    public static String escapeString(String str) {
        String str2;
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        Matcher matcher = unescapedJsonCharacterPattern.matcher(str);
        StringBuffer stringBuffer = null;
        while (matcher.find()) {
            if (stringBuffer == null) {
                stringBuffer = new StringBuffer();
            }
            switch (matcher.group().charAt(0)) {
                case '\b':
                    str2 = "\\\\b";
                    break;
                case '\t':
                    str2 = "\\\\t";
                    break;
                case '\n':
                    str2 = "\\\\n";
                    break;
                case '\f':
                    str2 = "\\\\f";
                    break;
                case '\r':
                    str2 = "\\\\r";
                    break;
                case '\"':
                    str2 = "\\\\\\\"";
                    break;
                case '/':
                    str2 = "\\\\/";
                    break;
                case '\\':
                    str2 = "\\\\\\\\";
                    break;
            }
            matcher.appendReplacement(stringBuffer, str2);
        }
        if (stringBuffer == null) {
            return str;
        }
        matcher.appendTail(stringBuffer);
        return stringBuffer.toString();
    }
}
