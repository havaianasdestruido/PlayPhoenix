package com.google.common.flogger.backend;

import com.google.common.flogger.LogSite;
import java.util.logging.Level;

/* loaded from: classes2.dex */
public interface LogData {
    Object[] getArguments();

    Level getLevel();

    Object getLiteralArgument();

    LogSite getLogSite();

    Metadata getMetadata();

    TemplateContext getTemplateContext();

    long getTimestampNanos();

    boolean wasForced();
}
