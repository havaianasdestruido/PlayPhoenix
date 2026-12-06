package com.google.common.flogger.backend.android;

import com.google.common.flogger.backend.LogData;
import com.google.common.flogger.backend.LoggerBackend;
import java.util.logging.Level;

/* loaded from: classes2.dex */
public final class AlwaysLogBackend extends AbstractAndroidBackend {
    private final SimpleAndroidLoggerBackend loggerBackend;

    AlwaysLogBackend(String prefix, String name, boolean alwaysTruncate) {
        super(name);
        this.loggerBackend = new SimpleAndroidLoggerBackend(prefix, name, alwaysTruncate);
    }

    /* loaded from: classes2.dex */
    public static final class Factory implements AndroidBackendFactory {
        private final boolean alwaysTruncate;
        private final String prefix;

        private Factory(String prefix, boolean alwaysTruncate) {
            this.prefix = prefix;
            this.alwaysTruncate = alwaysTruncate;
        }

        public Factory() {
            this("", true);
        }

        @Override // com.google.common.flogger.backend.android.AndroidBackendFactory
        public LoggerBackend create(String loggingClass) {
            return new AlwaysLogBackend(this.prefix, loggingClass, this.alwaysTruncate);
        }
    }

    @Override // com.google.common.flogger.backend.LoggerBackend
    public boolean isLoggable(Level lvl) {
        return true;
    }

    @Override // com.google.common.flogger.backend.LoggerBackend
    public void log(LogData data) {
        this.loggerBackend.log(data);
    }
}
