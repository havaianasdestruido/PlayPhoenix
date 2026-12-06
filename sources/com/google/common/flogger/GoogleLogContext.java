package com.google.common.flogger;

import com.google.common.flogger.AbstractLogger;
import com.google.common.flogger.LogContext;
import com.google.common.flogger.backend.Metadata;
import com.google.common.flogger.parser.DefaultPrintfMessageParser;
import com.google.common.flogger.parser.MessageParser;
import java.util.logging.Level;

/* loaded from: classes.dex */
public abstract class GoogleLogContext<LOGGER extends AbstractLogger<API>, API> extends LogContext<LOGGER, API> implements LoggingApi<API> {
    /* JADX INFO: Access modifiers changed from: protected */
    public GoogleLogContext(Level level, boolean z) {
        super(level, z);
    }

    @Override // com.google.common.flogger.LogContext
    protected final MessageParser getMessageParser() {
        return DefaultPrintfMessageParser.getInstance();
    }

    @Override // com.google.common.flogger.LogContext
    protected boolean postProcess(LogSiteKey logSiteKey) {
        Metadata metadata = getMetadata();
        int size = metadata.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                break;
            } else if (metadata.getKey(i).getLabel() != "eye3tag") {
                i++;
            } else if (metadata.findValue(LogContext.Key.LOG_CAUSE) == null && metadata.findValue(LogContext.Key.CONTEXT_STACK_SIZE) == null) {
                addMetadata(LogContext.Key.CONTEXT_STACK_SIZE, StackSize.SMALL);
            }
        }
        return super.postProcess(logSiteKey);
    }
}
