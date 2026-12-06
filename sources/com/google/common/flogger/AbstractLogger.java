package com.google.common.flogger;

import com.google.common.flogger.LoggingApi;
import com.google.common.flogger.backend.LogData;
import com.google.common.flogger.backend.LoggerBackend;
import com.google.common.flogger.backend.LoggingException;
import com.google.common.flogger.util.Checks;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import java.io.PrintStream;
import java.util.logging.Level;

/* loaded from: classes2.dex */
public abstract class AbstractLogger<API extends LoggingApi<API>> {
    private final LoggerBackend backend;

    public abstract API at(Level level);

    /* JADX INFO: Access modifiers changed from: protected */
    public AbstractLogger(LoggerBackend backend) {
        this.backend = (LoggerBackend) Checks.checkNotNull(backend, "backend");
    }

    public final API atSevere() {
        return at(Level.SEVERE);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public String getName() {
        return this.backend.getLoggerName();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final boolean isLoggable(Level level) {
        return this.backend.isLoggable(level);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void write(LogData data) {
        Checks.checkNotNull(data, "data");
        try {
            this.backend.log(data);
        } catch (RuntimeException e) {
            try {
                this.backend.handleError(e, data);
            } catch (LoggingException e2) {
                throw e2;
            } catch (RuntimeException e3) {
                PrintStream printStream = System.err;
                String valueOf = String.valueOf(e3.getMessage());
                printStream.println(valueOf.length() != 0 ? "logging error: ".concat(valueOf) : new String("logging error: "));
                ThrowableExtension.printStackTrace(e3, System.err);
            }
        }
    }
}
