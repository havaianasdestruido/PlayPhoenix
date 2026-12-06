package com.google.common.flogger.backend;

import com.google.common.flogger.parser.MessageParser;
import com.google.common.flogger.util.Checks;

/* loaded from: classes2.dex */
public final class TemplateContext {
    private final String message;
    private final MessageParser parser;

    public TemplateContext(MessageParser parser, String message) {
        this.parser = (MessageParser) Checks.checkNotNull(parser, "parser");
        this.message = (String) Checks.checkNotNull(message, "message");
    }

    public MessageParser getParser() {
        return this.parser;
    }

    public String getMessage() {
        return this.message;
    }

    public boolean equals(Object obj) {
        if (obj instanceof TemplateContext) {
            TemplateContext templateContext = (TemplateContext) obj;
            return this.parser.equals(templateContext.parser) && this.message.equals(templateContext.message);
        }
        return false;
    }

    public int hashCode() {
        return this.parser.hashCode() ^ this.message.hashCode();
    }
}
