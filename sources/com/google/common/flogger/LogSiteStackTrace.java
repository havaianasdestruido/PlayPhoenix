package com.google.common.flogger;

/* loaded from: classes2.dex */
public final class LogSiteStackTrace extends Exception {
    /* JADX INFO: Access modifiers changed from: package-private */
    public LogSiteStackTrace(Throwable cause, StackSize stackSize, StackTraceElement[] syntheticStackTrace) {
        super(stackSize.toString(), cause);
        setStackTrace(syntheticStackTrace);
    }

    @Override // java.lang.Throwable
    public Throwable fillInStackTrace() {
        return this;
    }
}
