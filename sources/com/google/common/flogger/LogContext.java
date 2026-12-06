package com.google.common.flogger;

import com.google.common.flogger.AbstractLogger;
import com.google.common.flogger.LogSiteStats;
import com.google.common.flogger.LoggingApi;
import com.google.common.flogger.backend.LogData;
import com.google.common.flogger.backend.Metadata;
import com.google.common.flogger.backend.Platform;
import com.google.common.flogger.backend.Tags;
import com.google.common.flogger.backend.TemplateContext;
import com.google.common.flogger.parser.MessageParser;
import com.google.common.flogger.util.CallerFinder;
import com.google.common.flogger.util.Checks;
import java.util.Arrays;
import java.util.logging.Level;

/* loaded from: classes2.dex */
public abstract class LogContext<LOGGER extends AbstractLogger<API>, API extends LoggingApi<API>> implements LoggingApi<API>, LogData {
    private static final String LITERAL_VALUE_MESSAGE = new String();
    private Object[] args;
    private final Level level;
    private LogSite logSite;
    private MutableMetadata metadata;
    private TemplateContext templateContext;
    private final long timestampNanos;

    /* loaded from: classes2.dex */
    public static final class Key {
        public static final MetadataKey<Throwable> LOG_CAUSE = MetadataKey.single("cause", Throwable.class);
        public static final MetadataKey<Integer> LOG_EVERY_N = MetadataKey.single("ratelimit_count", Integer.class);
        public static final MetadataKey<LogSiteStats.RateLimitPeriod> LOG_AT_MOST_EVERY = MetadataKey.single("ratelimit_period", LogSiteStats.RateLimitPeriod.class);
        public static final MetadataKey<String> LOG_UNIQUE_KEY = MetadataKey.single("unique_key", String.class);
        public static final MetadataKey<Boolean> WAS_FORCED = MetadataKey.single("forced", Boolean.class);
        public static final MetadataKey<Tags> TAGS = MetadataKey.single("tags", Tags.class);
        public static final MetadataKey<StackSize> CONTEXT_STACK_SIZE = MetadataKey.single("stack_size", StackSize.class);
    }

    protected abstract API api();

    protected abstract LOGGER getLogger();

    protected abstract MessageParser getMessageParser();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public static final class MutableMetadata extends Metadata {
        private Object[] keyValuePairs = new Object[8];
        private int keyValueCount = 0;

        MutableMetadata() {
        }

        @Override // com.google.common.flogger.backend.Metadata
        public int size() {
            return this.keyValueCount;
        }

        @Override // com.google.common.flogger.backend.Metadata
        public MetadataKey<?> getKey(int n) {
            if (n >= this.keyValueCount) {
                throw new IndexOutOfBoundsException();
            }
            return (MetadataKey) this.keyValuePairs[n * 2];
        }

        @Override // com.google.common.flogger.backend.Metadata
        public Object getValue(int n) {
            if (n >= this.keyValueCount) {
                throw new IndexOutOfBoundsException();
            }
            return this.keyValuePairs[(n * 2) + 1];
        }

        private int indexOf(MetadataKey<?> key) {
            for (int i = 0; i < this.keyValueCount; i++) {
                if (this.keyValuePairs[i * 2].equals(key)) {
                    return i;
                }
            }
            return -1;
        }

        @Override // com.google.common.flogger.backend.Metadata
        public <T> T findValue(MetadataKey<T> key) {
            int indexOf = indexOf(key);
            if (indexOf != -1) {
                return key.cast(this.keyValuePairs[(indexOf * 2) + 1]);
            }
            return null;
        }

        <T> void addValue(MetadataKey<T> key, T value) {
            int indexOf;
            if (!key.canRepeat() && (indexOf = indexOf(key)) != -1) {
                this.keyValuePairs[(indexOf * 2) + 1] = Checks.checkNotNull(value, "metadata value");
                return;
            }
            int i = (this.keyValueCount + 1) * 2;
            Object[] objArr = this.keyValuePairs;
            if (i > objArr.length) {
                this.keyValuePairs = Arrays.copyOf(objArr, objArr.length * 2);
            }
            this.keyValuePairs[this.keyValueCount * 2] = Checks.checkNotNull(key, "metadata key");
            this.keyValuePairs[(this.keyValueCount * 2) + 1] = Checks.checkNotNull(value, "metadata value");
            this.keyValueCount++;
        }

        void removeAllValues(MetadataKey<?> key) {
            int i;
            int indexOf = indexOf(key);
            if (indexOf >= 0) {
                int i2 = indexOf * 2;
                int i3 = i2 + 2;
                while (true) {
                    i = this.keyValueCount;
                    if (i3 >= i * 2) {
                        break;
                    }
                    Object obj = this.keyValuePairs[i3];
                    if (!obj.equals(key)) {
                        Object[] objArr = this.keyValuePairs;
                        objArr[i2] = obj;
                        objArr[i2 + 1] = objArr[i3 + 1];
                        i2 += 2;
                    }
                    i3 += 2;
                }
                this.keyValueCount = i - ((i3 - i2) >> 1);
                while (i2 < i3) {
                    this.keyValuePairs[i2] = null;
                    i2++;
                }
            }
        }

        public String toString() {
            StringBuilder sb = new StringBuilder("Metadata{");
            for (int i = 0; i < size(); i++) {
                sb.append(" '");
                sb.append(getKey(i));
                sb.append("': ");
                sb.append(getValue(i));
            }
            sb.append(" }");
            return sb.toString();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public static final class SpecializedLogSiteKey implements LogSiteKey {
        private final String extraKey;
        private final LogSite logSite;

        private SpecializedLogSiteKey(LogSite logSite, String extraKey) {
            this.logSite = (LogSite) Checks.checkNotNull(logSite, "log site");
            this.extraKey = (String) Checks.checkNotNull(extraKey, "log site key");
        }

        public boolean equals(Object obj) {
            if (obj instanceof SpecializedLogSiteKey) {
                SpecializedLogSiteKey specializedLogSiteKey = (SpecializedLogSiteKey) obj;
                return this.logSite.equals(specializedLogSiteKey.logSite) && this.extraKey.equals(specializedLogSiteKey.extraKey);
            }
            return false;
        }

        public int hashCode() {
            return this.logSite.hashCode() ^ this.extraKey.hashCode();
        }

        public String toString() {
            String valueOf = String.valueOf(this.logSite);
            String str = this.extraKey;
            StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 46 + String.valueOf(str).length());
            sb.append("SpecializedLogSiteKey{ logSite=");
            sb.append(valueOf);
            sb.append(", extraKey='");
            sb.append(str);
            sb.append("' }");
            return sb.toString();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public LogContext(Level level, boolean isForced) {
        this(level, isForced, Platform.getCurrentTimeNanos());
    }

    protected LogContext(Level level, boolean isForced, long timestampNanos) {
        this.metadata = null;
        this.logSite = null;
        this.templateContext = null;
        this.args = null;
        this.level = (Level) Checks.checkNotNull(level, "level");
        this.timestampNanos = timestampNanos;
        if (isForced) {
            addMetadata(Key.WAS_FORCED, Boolean.TRUE);
        }
    }

    @Override // com.google.common.flogger.backend.LogData
    public final Level getLevel() {
        return this.level;
    }

    @Override // com.google.common.flogger.backend.LogData
    public final long getTimestampNanos() {
        return this.timestampNanos;
    }

    @Override // com.google.common.flogger.backend.LogData
    public final LogSite getLogSite() {
        LogSite logSite = this.logSite;
        if (logSite == null) {
            throw new IllegalStateException("cannot request log site information prior to postProcess()");
        }
        return logSite;
    }

    @Override // com.google.common.flogger.backend.LogData
    public final TemplateContext getTemplateContext() {
        return this.templateContext;
    }

    @Override // com.google.common.flogger.backend.LogData
    public final Object[] getArguments() {
        if (this.templateContext == null) {
            throw new IllegalStateException("cannot get arguments unless a template context exists");
        }
        return this.args;
    }

    @Override // com.google.common.flogger.backend.LogData
    public final Object getLiteralArgument() {
        if (this.templateContext != null) {
            throw new IllegalStateException("cannot get literal argument if a template context exists");
        }
        return this.args[0];
    }

    @Override // com.google.common.flogger.backend.LogData
    public final boolean wasForced() {
        return this.metadata != null && Boolean.TRUE.equals(this.metadata.findValue(Key.WAS_FORCED));
    }

    @Override // com.google.common.flogger.backend.LogData
    public final Metadata getMetadata() {
        MutableMetadata mutableMetadata = this.metadata;
        return mutableMetadata != null ? mutableMetadata : Metadata.empty();
    }

    protected final <T> void addMetadata(MetadataKey<T> key, T value) {
        if (this.metadata == null) {
            this.metadata = new MutableMetadata();
        }
        this.metadata.addValue(key, value);
    }

    protected final void removeMetadata(MetadataKey<?> key) {
        MutableMetadata mutableMetadata = this.metadata;
        if (mutableMetadata != null) {
            mutableMetadata.removeAllValues(key);
        }
    }

    protected boolean postProcess(LogSiteKey logSiteKey) {
        MutableMetadata mutableMetadata = this.metadata;
        if (mutableMetadata != null && logSiteKey != null) {
            Integer num = (Integer) mutableMetadata.findValue(Key.LOG_EVERY_N);
            LogSiteStats.RateLimitPeriod rateLimitPeriod = (LogSiteStats.RateLimitPeriod) this.metadata.findValue(Key.LOG_AT_MOST_EVERY);
            LogSiteStats statsForKey = LogSiteStats.getStatsForKey(logSiteKey);
            if (num != null && !statsForKey.incrementAndCheckInvocationCount(num.intValue())) {
                return false;
            }
            if (rateLimitPeriod != null && !statsForKey.checkLastTimestamp(getTimestampNanos(), rateLimitPeriod)) {
                return false;
            }
        }
        StackSize stackSize = (StackSize) getMetadata().findValue(Key.CONTEXT_STACK_SIZE);
        if (stackSize != null) {
            removeMetadata(Key.CONTEXT_STACK_SIZE);
            addMetadata(Key.LOG_CAUSE, new LogSiteStackTrace((Throwable) getMetadata().findValue(Key.LOG_CAUSE), stackSize, CallerFinder.getStackForCallerOf(LogContext.class, new Throwable(), stackSize.getMaxDepth())));
            return true;
        }
        return true;
    }

    private boolean shouldLog() {
        LogSiteKey logSiteKey;
        if (this.logSite == null) {
            this.logSite = (LogSite) Checks.checkNotNull(Platform.getCallerFinder().findLogSite(LogContext.class, 1), "logger backend must not return a null LogSite");
        }
        if (this.logSite == LogSite.INVALID) {
            logSiteKey = null;
        } else {
            logSiteKey = this.logSite;
            String str = (String) getMetadata().findValue(Key.LOG_UNIQUE_KEY);
            if (str != null) {
                logSiteKey = new SpecializedLogSiteKey(this.logSite, str);
            }
        }
        if (!postProcess(logSiteKey)) {
            return false;
        }
        Tags injectedTags = Platform.getInjectedTags();
        if (!injectedTags.isEmpty()) {
            addMetadata(Key.TAGS, injectedTags);
        }
        return true;
    }

    private void logImpl(String message, Object... args) {
        this.args = args;
        for (int i = 0; i < args.length; i++) {
            if (args[i] instanceof LazyArg) {
                args[i] = ((LazyArg) args[i]).evaluate();
            }
        }
        if (message != LITERAL_VALUE_MESSAGE) {
            this.templateContext = new TemplateContext(getMessageParser(), message);
        }
        getLogger().write(this);
    }

    public final API withInjectedLogSite(LogSite logSite) {
        if (this.logSite == null) {
            this.logSite = (LogSite) Checks.checkNotNull(logSite, "log site");
        }
        return api();
    }

    @Override // com.google.common.flogger.LoggingApi
    public final API withInjectedLogSite(String internalClassName, String methodName, int encodedLineNumber, String sourceFileName) {
        return withInjectedLogSite(LogSite.injectedLogSite(internalClassName, methodName, encodedLineNumber, sourceFileName));
    }

    @Override // com.google.common.flogger.LoggingApi
    public final void log(String message, Object p1, Object p2) {
        if (shouldLog()) {
            logImpl(message, p1, p2);
        }
    }
}
