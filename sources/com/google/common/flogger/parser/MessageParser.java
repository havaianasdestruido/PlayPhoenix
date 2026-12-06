package com.google.common.flogger.parser;

/* loaded from: classes.dex */
public abstract class MessageParser {
    /* JADX INFO: Access modifiers changed from: protected */
    public abstract <T> void parseImpl(MessageBuilder<T> messageBuilder);

    public abstract void unescape(StringBuilder sb, String str, int i, int i2);
}
