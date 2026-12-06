package com.google.common.flogger.backend.android;

import android.os.Build;
import android.util.Log;
import com.google.common.flogger.backend.LogData;
import com.google.common.flogger.backend.SimpleMessageFormatter;
import java.util.logging.Level;

/* loaded from: classes2.dex */
public final class SimpleAndroidLoggerBackend extends AbstractAndroidBackend implements SimpleMessageFormatter.SimpleLogHandler {
    private final Boolean prependLogSite;
    private final String tagName;

    public SimpleAndroidLoggerBackend(String prefix, String name, boolean alwaysTruncate) {
        this(prefix, name, alwaysTruncate, false);
    }

    private SimpleAndroidLoggerBackend(String prefix, String name, boolean alwaysTruncate, boolean prependLogSite) {
        super(name);
        String addPrefixAndTruncate;
        if (prefix.length() + name.length() <= 23) {
            String valueOf = String.valueOf(prefix);
            String valueOf2 = String.valueOf(name);
            this.tagName = valueOf2.length() != 0 ? valueOf.concat(valueOf2) : new String(valueOf);
        } else {
            String replace = name.replace('$', '.');
            String substring = replace.substring(replace.lastIndexOf(46) + 1);
            if (alwaysTruncate || Build.VERSION.SDK_INT < 26) {
                addPrefixAndTruncate = addPrefixAndTruncate(prefix, substring);
            } else {
                String valueOf3 = String.valueOf(prefix);
                String valueOf4 = String.valueOf(substring);
                addPrefixAndTruncate = valueOf4.length() != 0 ? valueOf3.concat(valueOf4) : new String(valueOf3);
            }
            this.tagName = addPrefixAndTruncate;
        }
        this.prependLogSite = Boolean.valueOf(prependLogSite);
    }

    @Override // com.google.common.flogger.backend.LoggerBackend
    public boolean isLoggable(Level lvl) {
        return Log.isLoggable(this.tagName, getAndroidLevel(lvl)) || Log.isLoggable("all", getAndroidLevel(lvl));
    }

    @Override // com.google.common.flogger.backend.LoggerBackend
    public void log(LogData logData) {
        SimpleMessageFormatter.format(logData, this, this.prependLogSite.booleanValue() ? SimpleMessageFormatter.Option.WITH_LOG_SITE : SimpleMessageFormatter.Option.DEFAULT);
    }

    static int getAndroidLevel(Level level) {
        int intValue = level.intValue();
        if (intValue >= 1000) {
            return 6;
        }
        if (intValue >= 900) {
            return 5;
        }
        if (intValue >= 800) {
            return 4;
        }
        if (intValue >= 700) {
            return 3;
        }
        return 2;
    }

    @Override // com.google.common.flogger.backend.SimpleMessageFormatter.SimpleLogHandler
    public void handleFormattedLogMessage(Level level, String message, Throwable thrown) {
        int androidLevel = getAndroidLevel(level);
        if (androidLevel == 2) {
            Log.v(this.tagName, message, thrown);
        } else if (androidLevel == 3) {
            Log.d(this.tagName, message, thrown);
        } else if (androidLevel == 4) {
            Log.i(this.tagName, message, thrown);
        } else if (androidLevel == 5) {
            Log.w(this.tagName, message, thrown);
        } else if (androidLevel == 6) {
            Log.e(this.tagName, message, thrown);
        } else {
            Log.wtf(this.tagName, String.format("Level \"%d\" is not a valid level", Integer.valueOf(level.intValue())));
        }
    }

    static final String addPrefixAndTruncate(String prefix, String name) {
        String valueOf = String.valueOf(prefix);
        String valueOf2 = String.valueOf(name);
        String concat = valueOf2.length() != 0 ? valueOf.concat(valueOf2) : new String(valueOf);
        return concat.substring(0, Math.min(concat.length(), 23));
    }
}
