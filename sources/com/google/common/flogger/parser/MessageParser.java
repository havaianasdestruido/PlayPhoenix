package com.google.common.flogger.parser;

/* loaded from: classes2.dex */
public abstract class MessageParser {
    /* JADX INFO: Access modifiers changed from: protected */
    public abstract <T> void parseImpl(MessageBuilder<T> builder) throws ParseException;

    public abstract void unescape(StringBuilder out, String message, int start, int end);
}
