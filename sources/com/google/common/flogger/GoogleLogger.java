package com.google.common.flogger;

import com.google.common.flogger.GoogleLoggingApi;
import com.google.common.flogger.backend.LoggerBackend;
import com.google.common.flogger.backend.Platform;
import com.google.common.flogger.util.Checks;
import java.util.logging.Level;

/* loaded from: classes2.dex */
public final class GoogleLogger extends AbstractLogger<GoogleLogger.Api> {
    private static final NoOp NO_OP = new NoOp();

    /* loaded from: classes2.dex */
    public interface Api extends GoogleLoggingApi<Api> {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public static final class NoOp extends GoogleLoggingApi.NoOp<Api> implements Api {
        private NoOp() {
        }
    }

    @Deprecated
    public static GoogleLogger forInjectedClassName(String className) {
        Checks.checkArgument(!className.isEmpty(), "injected class name is empty");
        return new GoogleLogger(Platform.getBackend(className.replace('/', '.')));
    }

    GoogleLogger(LoggerBackend loggerBackend) {
        super(loggerBackend);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.google.common.flogger.AbstractLogger
    public Api at(Level level) {
        boolean isLoggable = isLoggable(level);
        boolean shouldForceLogging = Platform.shouldForceLogging(getName(), level, isLoggable);
        return (isLoggable || shouldForceLogging) ? new Context(level, shouldForceLogging) : NO_OP;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public final class Context extends GoogleLogContext<GoogleLogger, Api> implements Api {
        private Context(Level level, boolean isForced) {
            super(level, isForced);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.common.flogger.LogContext
        public GoogleLogger getLogger() {
            return GoogleLogger.this;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.common.flogger.LogContext
        public Api api() {
            return this;
        }
    }
}
