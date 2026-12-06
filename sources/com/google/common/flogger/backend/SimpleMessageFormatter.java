package com.google.common.flogger.backend;

import com.google.common.flogger.LogContext;
import com.google.common.flogger.MetadataKey;
import java.util.Collections;
import java.util.Set;

/* loaded from: classes.dex */
public final class SimpleMessageFormatter {
    private static final LogMessageFormatter DEFAULT_FORMATTER;
    private static final MetadataHandler<MetadataKey.KeyValueHandler> DEFAULT_HANDLER;
    private static final Set<MetadataKey<?>> DEFAULT_KEYS_TO_IGNORE;

    static {
        Set<MetadataKey<?>> singleton = Collections.singleton(LogContext.Key.LOG_CAUSE);
        DEFAULT_KEYS_TO_IGNORE = singleton;
        DEFAULT_HANDLER = MetadataKeyValueHandlers.getDefaultHandler(singleton);
        DEFAULT_FORMATTER = new LogMessageFormatter() { // from class: com.google.common.flogger.backend.SimpleMessageFormatter.1
        };
    }

    public static StringBuilder appendContext(MetadataProcessor metadataProcessor, MetadataHandler<MetadataKey.KeyValueHandler> metadataHandler, StringBuilder sb) {
        KeyValueFormatter keyValueFormatter = new KeyValueFormatter("[CONTEXT ", " ]", sb);
        metadataProcessor.process(metadataHandler, keyValueFormatter);
        keyValueFormatter.done();
        return sb;
    }

    public static String getLiteralLogMessage(LogData logData) {
        return MessageUtils.safeToString(logData.getLiteralArgument());
    }

    public static boolean mustBeFormatted(LogData logData, MetadataProcessor metadataProcessor, Set<MetadataKey<?>> set) {
        return (logData.getTemplateContext() == null && metadataProcessor.keyCount() <= set.size() && set.containsAll(metadataProcessor.keySet())) ? false : true;
    }
}
