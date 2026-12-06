package com.google.common.flogger;

import com.google.common.flogger.AbstractLogger;
import com.google.common.flogger.GoogleLoggingApi;
import com.google.common.flogger.parser.DefaultPrintfMessageParser;
import com.google.common.flogger.parser.MessageParser;
import java.util.logging.Level;

/* loaded from: classes2.dex */
public abstract class GoogleLogContext<LOGGER extends AbstractLogger<API>, API extends GoogleLoggingApi<API>> extends LogContext<LOGGER, API> implements GoogleLoggingApi<API> {
    /* JADX INFO: Access modifiers changed from: protected */
    public GoogleLogContext(Level level, boolean isForced) {
        super(level, isForced);
    }

    @Override // com.google.common.flogger.LogContext
    protected final MessageParser getMessageParser() {
        return DefaultPrintfMessageParser.getInstance();
    }
}
