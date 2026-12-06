package com.google.common.flogger.backend;

import java.util.logging.Level;

/* loaded from: classes2.dex */
public abstract class LoggerBackend {
    public abstract String getLoggerName();

    public abstract void handleError(RuntimeException error, LogData badData);

    public abstract boolean isLoggable(Level lvl);

    public abstract void log(LogData data);
}
