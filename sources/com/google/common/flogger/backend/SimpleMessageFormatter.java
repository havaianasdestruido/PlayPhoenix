package com.google.common.flogger.backend;

import com.google.common.flogger.LogContext;
import com.google.common.flogger.LogSite;
import com.google.common.flogger.MetadataKey;
import com.google.common.flogger.parameter.DateTimeFormat;
import com.google.common.flogger.parameter.Parameter;
import com.google.common.flogger.parameter.ParameterVisitor;
import com.google.common.flogger.parser.MessageBuilder;
import com.google.common.flogger.util.Checks;
import java.io.IOException;
import java.math.BigInteger;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Date;
import java.util.Formattable;
import java.util.Formatter;
import java.util.Locale;
import java.util.logging.Level;

/* loaded from: classes2.dex */
public final class SimpleMessageFormatter extends MessageBuilder<StringBuilder> implements ParameterVisitor {
    private static final Locale FORMAT_LOCALE = Locale.ROOT;
    private final Object[] args;
    private int literalStart;
    private final StringBuilder out;

    /* loaded from: classes2.dex */
    public enum Option {
        DEFAULT,
        WITH_LOG_SITE
    }

    /* loaded from: classes2.dex */
    public interface SimpleLogHandler {
        void handleFormattedLogMessage(Level level, String message, Throwable thrown);
    }

    public static void format(LogData logData, SimpleLogHandler receiver, Option option) {
        String sb;
        Metadata metadata = logData.getMetadata();
        Throwable th = (Throwable) metadata.findValue(LogContext.Key.LOG_CAUSE);
        boolean z = true;
        if (metadata.size() != 0 && (metadata.size() != 1 || th == null)) {
            z = false;
        }
        if (logData.getTemplateContext() == null) {
            sb = formatLiteralMessage(logData, option, z);
        } else {
            StringBuilder formatMessage = formatMessage(logData, option);
            if (!z) {
                appendContext(formatMessage, metadata);
            }
            sb = formatMessage.toString();
        }
        receiver.handleFormattedLogMessage(logData.getLevel(), sb, th);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v3, types: [java.lang.String] */
    public static String safeToString(Object value) {
        if (value != null) {
            try {
                value = toString(value);
                return (String) (value);
            } catch (RuntimeException e) {
                return getErrorString(value, e);
            }
        }
        return "null";
    }

    private static void safeFormatTo(Formattable value, StringBuilder out, FormatOptions options) {
        int flags = options.getFlags() & 162;
        if (flags != 0) {
            flags = ((flags & 32) != 0 ? 1 : 0) | ((flags & 128) != 0 ? 2 : 0) | ((flags & 2) != 0 ? 4 : 0);
        }
        int length = out.length();
        Formatter formatter = new Formatter(out, FORMAT_LOCALE);
        try {
            value.formatTo(formatter, flags, options.getWidth(), options.getPrecision());
        } catch (RuntimeException e) {
            out.setLength(length);
            try {
                formatter.out().append(getErrorString(value, e));
            } catch (IOException e2) {
            }
        }
    }

    private static String getErrorString(Object value, RuntimeException e) {
        String simpleName;
        try {
            simpleName = e.toString();
        } catch (RuntimeException e2) {
            simpleName = e2.getClass().getSimpleName();
        }
        String name = value.getClass().getName();
        int identityHashCode = System.identityHashCode(value);
        StringBuilder sb = new StringBuilder(String.valueOf(name).length() + 16 + String.valueOf(simpleName).length());
        sb.append("{");
        sb.append(name);
        sb.append("@");
        sb.append(identityHashCode);
        sb.append(": ");
        sb.append(simpleName);
        sb.append("}");
        return sb.toString();
    }

    private static StringBuilder formatMessage(LogData logData, Option option) {
        SimpleMessageFormatter simpleMessageFormatter = new SimpleMessageFormatter(logData.getTemplateContext(), logData.getArguments());
        StringBuilder build = simpleMessageFormatter.build();
        if (logData.getArguments().length > simpleMessageFormatter.getExpectedArgumentCount()) {
            build.append(" [ERROR: UNUSED LOG ARGUMENTS]");
        }
        if (option == Option.WITH_LOG_SITE) {
            prependLogSite(build, logData.getLogSite());
        }
        return build;
    }

    private static void appendContext(StringBuilder out, Metadata metadata) {
        KeyValueFormatter keyValueFormatter = new KeyValueFormatter("[CONTEXT ", " ]", out);
        Tags tags = null;
        for (int i = 0; i < metadata.size(); i++) {
            MetadataKey<?> key = metadata.getKey(i);
            if (!key.equals(LogContext.Key.LOG_CAUSE)) {
                if (key.equals(LogContext.Key.TAGS)) {
                    tags = LogContext.Key.TAGS.cast(metadata.getValue(i));
                } else {
                    key.emit(metadata.getValue(i), keyValueFormatter);
                }
            }
        }
        if (tags != null) {
            tags.emitAll(keyValueFormatter);
        }
        keyValueFormatter.done();
    }

    private SimpleMessageFormatter(TemplateContext context, Object[] args) {
        super(context);
        this.out = new StringBuilder();
        this.literalStart = 0;
        this.args = (Object[]) Checks.checkNotNull(args, "log arguments");
    }

    @Override // com.google.common.flogger.parser.MessageBuilder
    public void addParameterImpl(int termStart, int termEnd, Parameter param) {
        getParser().unescape(this.out, getMessage(), this.literalStart, termStart);
        param.accept((ParameterVisitor) this, this.args);
        this.literalStart = termEnd;
    }

    @Override // com.google.common.flogger.parser.MessageBuilder
    public StringBuilder buildImpl() {
        getParser().unescape(this.out, getMessage(), this.literalStart, getMessage().length());
        return this.out;
    }

    @Override // com.google.common.flogger.parameter.ParameterVisitor
    public void visit(Object value, FormatChar format, FormatOptions options) {
        if (format.getType().canFormat(value)) {
            appendFormatted(this.out, value, format, options);
        } else {
            appendInvalid(this.out, value, format.getDefaultFormatString());
        }
    }

    @Override // com.google.common.flogger.parameter.ParameterVisitor
    public void visitDateTime(Object value, DateTimeFormat format, FormatOptions options) {
        if ((value instanceof Date) || (value instanceof Calendar) || (value instanceof Long)) {
            StringBuilder appendPrintfOptions = options.appendPrintfOptions(new StringBuilder("%"));
            appendPrintfOptions.append(options.shouldUpperCase() ? 'T' : 't');
            appendPrintfOptions.append(format.getChar());
            this.out.append(String.format(FORMAT_LOCALE, appendPrintfOptions.toString(), value));
            return;
        }
        StringBuilder sb = this.out;
        char c = format.getChar();
        StringBuilder sb2 = new StringBuilder(3);
        sb2.append("%t");
        sb2.append(c);
        appendInvalid(sb, value, sb2.toString());
    }

    @Override // com.google.common.flogger.parameter.ParameterVisitor
    public void visitMissing() {
        this.out.append("[ERROR: MISSING LOG ARGUMENT]");
    }

    @Override // com.google.common.flogger.parameter.ParameterVisitor
    public void visitNull() {
        this.out.append("null");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.common.flogger.backend.SimpleMessageFormatter$1  reason: invalid class name */
    /* loaded from: classes2.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$google$common$flogger$backend$FormatChar;

        static {
            int[] iArr = new int[FormatChar.values().length];
            $SwitchMap$com$google$common$flogger$backend$FormatChar = iArr;
            try {
                iArr[FormatChar.STRING.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                $SwitchMap$com$google$common$flogger$backend$FormatChar[FormatChar.DECIMAL.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                $SwitchMap$com$google$common$flogger$backend$FormatChar[FormatChar.BOOLEAN.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            try {
                $SwitchMap$com$google$common$flogger$backend$FormatChar[FormatChar.HEX.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
            }
            try {
                $SwitchMap$com$google$common$flogger$backend$FormatChar[FormatChar.CHAR.ordinal()] = 5;
            } catch (NoSuchFieldError e5) {
            }
        }
    }

    private static void appendFormatted(StringBuilder out, Object value, FormatChar format, FormatOptions options) {
        int i = AnonymousClass1.$SwitchMap$com$google$common$flogger$backend$FormatChar[format.ordinal()];
        if (i != 1) {
            if (i == 2 || i == 3) {
                if (options.isDefault()) {
                    out.append(value);
                    return;
                }
            } else if (i == 4) {
                if (options.filter(128, false, false).equals(options)) {
                    appendHex(out, (Number) value, options);
                    return;
                }
            } else if (i == 5 && options.isDefault()) {
                if (value instanceof Character) {
                    out.append(value);
                    return;
                }
                int intValue = ((Number) value).intValue();
                if (Character.isBmpCodePoint(intValue)) {
                    out.append((char) intValue);
                    return;
                } else {
                    out.append(Character.toChars(intValue));
                    return;
                }
            }
        } else if (!(value instanceof Formattable)) {
            if (options.isDefault()) {
                out.append(safeToString(value));
                return;
            }
        } else {
            safeFormatTo((Formattable) value, out, options);
            return;
        }
        String defaultFormatString = format.getDefaultFormatString();
        if (!options.isDefault()) {
            char c = format.getChar();
            if (options.shouldUpperCase()) {
                c = (char) (c & 65503);
            }
            StringBuilder appendPrintfOptions = options.appendPrintfOptions(new StringBuilder("%"));
            appendPrintfOptions.append(c);
            defaultFormatString = appendPrintfOptions.toString();
        }
        out.append(String.format(FORMAT_LOCALE, defaultFormatString, value));
    }

    static void appendHex(StringBuilder out, Number number, FormatOptions options) {
        boolean shouldUpperCase = options.shouldUpperCase();
        long longValue = number.longValue();
        if (number instanceof Long) {
            appendHex(out, longValue, shouldUpperCase);
        } else if (number instanceof Integer) {
            appendHex(out, longValue & 4294967295L, shouldUpperCase);
        } else if (number instanceof Byte) {
            appendHex(out, longValue & 255, shouldUpperCase);
        } else if (number instanceof Short) {
            appendHex(out, longValue & 65535, shouldUpperCase);
        } else if (number instanceof BigInteger) {
            String bigInteger = ((BigInteger) number).toString(16);
            if (shouldUpperCase) {
                bigInteger = bigInteger.toUpperCase(FORMAT_LOCALE);
            }
            out.append(bigInteger);
        } else {
            String valueOf = String.valueOf(number.getClass());
            StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 25);
            sb.append("unsupported number type: ");
            sb.append(valueOf);
            throw new RuntimeException(sb.toString());
        }
    }

    private static void appendHex(StringBuilder out, long n, boolean isUpper) {
        if (n == 0) {
            out.append("0");
            return;
        }
        String str = isUpper ? "0123456789ABCDEF" : "0123456789abcdef";
        for (int numberOfLeadingZeros = (63 - Long.numberOfLeadingZeros(n)) & (-4); numberOfLeadingZeros >= 0; numberOfLeadingZeros -= 4) {
            out.append(str.charAt((int) ((n >>> numberOfLeadingZeros) & 15)));
        }
    }

    private static void appendInvalid(StringBuilder out, Object value, String formatString) {
        out.append("[INVALID: format=");
        out.append(formatString);
        out.append(", type=");
        out.append(value.getClass().getCanonicalName());
        out.append(", value=");
        out.append(safeToString(value));
        out.append("]");
    }

    private static String formatLiteralMessage(LogData logData, Option option, boolean hasOnlyKnownMetadata) {
        String safeToString = safeToString(logData.getLiteralArgument());
        if (option == Option.DEFAULT && hasOnlyKnownMetadata) {
            return safeToString;
        }
        StringBuilder sb = new StringBuilder(safeToString);
        if (option == Option.WITH_LOG_SITE) {
            prependLogSite(sb, logData.getLogSite());
        }
        if (!hasOnlyKnownMetadata) {
            appendContext(sb, logData.getMetadata());
        }
        return sb.toString();
    }

    private static void prependLogSite(StringBuilder out, LogSite logSite) {
        if (logSite == LogSite.INVALID) {
            return;
        }
        int length = out.length();
        out.insert(0, logSite.getClassName());
        out.insert(out.length() - length, '.');
        out.insert(out.length() - length, logSite.getMethodName());
        out.insert(out.length() - length, ':');
        out.insert(out.length() - length, logSite.getLineNumber());
        out.insert(out.length() - length, ' ');
    }

    static String toString(Object value) {
        if (!value.getClass().isArray()) {
            return String.valueOf(value);
        }
        if (value instanceof int[]) {
            return Arrays.toString((int[]) value);
        }
        if (value instanceof long[]) {
            return Arrays.toString((long[]) value);
        }
        if (value instanceof byte[]) {
            return Arrays.toString((byte[]) value);
        }
        if (value instanceof char[]) {
            return Arrays.toString((char[]) value);
        }
        if (value instanceof short[]) {
            return Arrays.toString((short[]) value);
        }
        if (value instanceof float[]) {
            return Arrays.toString((float[]) value);
        }
        if (value instanceof double[]) {
            return Arrays.toString((double[]) value);
        }
        if (value instanceof boolean[]) {
            return Arrays.toString((boolean[]) value);
        }
        return Arrays.toString((Object[]) value);
    }
}
