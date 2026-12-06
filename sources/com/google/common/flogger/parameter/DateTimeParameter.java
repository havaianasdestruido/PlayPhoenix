package com.google.common.flogger.parameter;

import com.google.common.flogger.backend.FormatOptions;

/* loaded from: classes2.dex */
public final class DateTimeParameter extends Parameter {
    private final DateTimeFormat format;
    private final String formatString;

    public static Parameter of(DateTimeFormat format, FormatOptions options, int index) {
        return new DateTimeParameter(options, index, format);
    }

    private DateTimeParameter(FormatOptions options, int index, DateTimeFormat format) {
        super(options, index);
        this.format = format;
        StringBuilder appendPrintfOptions = options.appendPrintfOptions(new StringBuilder("%"));
        appendPrintfOptions.append(options.shouldUpperCase() ? 'T' : 't');
        appendPrintfOptions.append(format.getChar());
        this.formatString = appendPrintfOptions.toString();
    }

    @Override // com.google.common.flogger.parameter.Parameter
    protected void accept(ParameterVisitor visitor, Object value) {
        visitor.visitDateTime(value, this.format, getFormatOptions());
    }
}
