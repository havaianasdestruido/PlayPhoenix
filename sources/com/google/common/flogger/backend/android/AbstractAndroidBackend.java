package com.google.common.flogger.backend.android;

import com.google.common.flogger.LogSite;
import com.google.common.flogger.backend.LogData;
import com.google.common.flogger.backend.LoggerBackend;
import com.google.common.flogger.backend.Metadata;
import com.google.common.flogger.backend.SimpleMessageFormatter;
import com.google.common.flogger.backend.TemplateContext;
import java.util.logging.Level;

/* loaded from: classes2.dex */
public abstract class AbstractAndroidBackend extends LoggerBackend {
    private final String name;

    /* JADX INFO: Access modifiers changed from: protected */
    public AbstractAndroidBackend(String name) {
        this.name = name;
    }

    @Override // com.google.common.flogger.backend.LoggerBackend
    public String getLoggerName() {
        return this.name;
    }

    @Override // com.google.common.flogger.backend.LoggerBackend
    public void handleError(RuntimeException error, LogData badData) {
        log(new ErrorLogData(error, badData));
    }

    /* loaded from: classes2.dex */
    private static final class ErrorLogData implements LogData {
        private final LogData data;
        private final String message;

        private static String createMessage(RuntimeException error, LogData data) {
            Object[] arguments;
            StringBuilder sb = new StringBuilder("LOGGING ERROR: ");
            sb.append(error.getMessage());
            sb.append("\n  original message: ");
            if (data.getTemplateContext() == null) {
                sb.append(data.getLiteralArgument());
            } else {
                sb.append(data.getTemplateContext().getMessage());
                sb.append("\n  original arguments:");
                for (Object obj : data.getArguments()) {
                    sb.append("\n    ");
                    sb.append(SimpleMessageFormatter.safeToString(obj));
                }
            }
            Metadata metadata = data.getMetadata();
            if (metadata.size() > 0) {
                sb.append("\n  metadata:");
                for (int i = 0; i < metadata.size(); i++) {
                    sb.append("\n    ");
                    sb.append(metadata.getKey(i));
                    sb.append(": ");
                    sb.append(metadata.getValue(i));
                }
            }
            sb.append("\n  level: ");
            sb.append(data.getLevel());
            sb.append("\n  timestamp (nanos): ");
            sb.append(data.getTimestampNanos());
            sb.append("\n  class: ");
            sb.append(data.getLogSite().getClassName());
            sb.append("\n  method: ");
            sb.append(data.getLogSite().getMethodName());
            sb.append("\n  line number: ");
            sb.append(data.getLogSite().getLineNumber());
            return sb.toString();
        }

        private ErrorLogData(RuntimeException error, LogData data) {
            this.message = createMessage(error, data);
            this.data = data;
        }

        @Override // com.google.common.flogger.backend.LogData
        public Level getLevel() {
            return this.data.getLevel().intValue() > Level.WARNING.intValue() ? this.data.getLevel() : Level.WARNING;
        }

        @Override // com.google.common.flogger.backend.LogData
        public long getTimestampNanos() {
            return this.data.getTimestampNanos();
        }

        @Override // com.google.common.flogger.backend.LogData
        public LogSite getLogSite() {
            return this.data.getLogSite();
        }

        @Override // com.google.common.flogger.backend.LogData
        public Metadata getMetadata() {
            return Metadata.empty();
        }

        @Override // com.google.common.flogger.backend.LogData
        public boolean wasForced() {
            return false;
        }

        @Override // com.google.common.flogger.backend.LogData
        public TemplateContext getTemplateContext() {
            return null;
        }

        @Override // com.google.common.flogger.backend.LogData
        public Object[] getArguments() {
            throw new IllegalStateException();
        }

        @Override // com.google.common.flogger.backend.LogData
        public Object getLiteralArgument() {
            return this.message;
        }
    }
}
