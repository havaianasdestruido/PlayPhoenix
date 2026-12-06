package com.google.common.flogger.parameter;

import com.google.common.flogger.backend.FormatChar;
import com.google.common.flogger.backend.FormatOptions;
import com.google.common.flogger.util.Checks;
import java.util.Collections;
import java.util.EnumMap;
import java.util.Map;

/* loaded from: classes2.dex */
public final class SimpleParameter extends Parameter {
    private static final Map<FormatChar, SimpleParameter[]> DEFAULT_PARAMETERS;
    private final FormatChar formatChar;
    private final String formatString;

    static {
        FormatChar[] values;
        EnumMap enumMap = new EnumMap(FormatChar.class);
        for (FormatChar formatChar : FormatChar.values()) {
            enumMap.put((EnumMap) formatChar, (FormatChar) createParameterArray(formatChar));
        }
        DEFAULT_PARAMETERS = Collections.unmodifiableMap(enumMap);
    }

    private static SimpleParameter[] createParameterArray(FormatChar formatChar) {
        SimpleParameter[] simpleParameterArr = new SimpleParameter[10];
        for (int i = 0; i < 10; i++) {
            simpleParameterArr[i] = new SimpleParameter(i, formatChar, FormatOptions.getDefault());
        }
        return simpleParameterArr;
    }

    public static SimpleParameter of(int index, FormatChar formatChar, FormatOptions options) {
        if (index < 10 && options.isDefault()) {
            return DEFAULT_PARAMETERS.get(formatChar)[index];
        }
        return new SimpleParameter(index, formatChar, options);
    }

    private SimpleParameter(int index, FormatChar formatChar, FormatOptions options) {
        super(options, index);
        String buildFormatString;
        this.formatChar = (FormatChar) Checks.checkNotNull(formatChar, "format char");
        if (options.isDefault()) {
            buildFormatString = formatChar.getDefaultFormatString();
        } else {
            buildFormatString = buildFormatString(options, formatChar);
        }
        this.formatString = buildFormatString;
    }

    static String buildFormatString(FormatOptions options, FormatChar formatChar) {
        char c = formatChar.getChar();
        if (options.shouldUpperCase()) {
            c = (char) (c & 65503);
        }
        StringBuilder appendPrintfOptions = options.appendPrintfOptions(new StringBuilder("%"));
        appendPrintfOptions.append(c);
        return appendPrintfOptions.toString();
    }

    @Override // com.google.common.flogger.parameter.Parameter
    protected void accept(ParameterVisitor visitor, Object value) {
        visitor.visit(value, this.formatChar, getFormatOptions());
    }
}
