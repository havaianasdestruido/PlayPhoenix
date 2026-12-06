package com.google.common.flogger.parser;

import com.google.common.flogger.backend.FormatChar;
import com.google.common.flogger.backend.FormatOptions;
import com.google.common.flogger.parameter.DateTimeFormat;
import com.google.common.flogger.parameter.DateTimeParameter;
import com.google.common.flogger.parameter.Parameter;
import com.google.common.flogger.parameter.ParameterVisitor;
import com.google.common.flogger.parameter.SimpleParameter;

/* loaded from: classes2.dex */
public class DefaultPrintfMessageParser extends PrintfMessageParser {
    private static final PrintfMessageParser INSTANCE = new DefaultPrintfMessageParser();

    public static PrintfMessageParser getInstance() {
        return INSTANCE;
    }

    private DefaultPrintfMessageParser() {
    }

    @Override // com.google.common.flogger.parser.PrintfMessageParser
    public int parsePrintfTerm(MessageBuilder<?> builder, int index, String message, int termStart, int specStart, int formatStart) throws ParseException {
        Parameter of;
        int i = formatStart + 1;
        char charAt = message.charAt(formatStart);
        FormatOptions parse = FormatOptions.parse(message, specStart, formatStart, (charAt & ' ') == 0);
        FormatChar of2 = FormatChar.of(charAt);
        if (of2 != null) {
            if (!parse.areValidFor(of2)) {
                throw ParseException.withBounds("invalid format specifier", message, termStart, i);
            }
            of = SimpleParameter.of(index, of2, parse);
        } else if (charAt == 't' || charAt == 'T') {
            if (!parse.validate(160, false)) {
                throw ParseException.withBounds("invalid format specification", message, termStart, i);
            }
            int i2 = i + 1;
            if (i2 > message.length()) {
                throw ParseException.atPosition("truncated format specifier", message, termStart);
            }
            DateTimeFormat of3 = DateTimeFormat.of(message.charAt(i));
            if (of3 == null) {
                throw ParseException.atPosition("illegal date/time conversion", message, i);
            }
            of = DateTimeParameter.of(of3, parse, index);
            i = i2;
        } else if (charAt == 'h' || charAt == 'H') {
            if (!parse.validate(160, false)) {
                throw ParseException.withBounds("invalid format specification", message, termStart, i);
            }
            of = wrapHexParameter(parse, index);
        } else {
            throw ParseException.withBounds("invalid format specification", message, termStart, i);
        }
        builder.addParameter(termStart, i, of);
        return i;
    }

    private static Parameter wrapHexParameter(final FormatOptions options, int index) {
        return new Parameter(options, index) { // from class: com.google.common.flogger.parser.DefaultPrintfMessageParser.1
            @Override // com.google.common.flogger.parameter.Parameter
            protected void accept(ParameterVisitor visitor, Object value) {
                visitor.visit(Integer.valueOf(value.hashCode()), FormatChar.HEX, getFormatOptions());
            }
        };
    }
}
