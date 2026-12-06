package com.google.android.music.log;

import com.google.android.music.utils.DebugUtils;
import java.io.File;
import java.io.IOException;
import java.util.logging.FileHandler;
import java.util.logging.Level;
import java.util.logging.LogRecord;
import java.util.logging.Logger;

/* loaded from: classes2.dex */
public class LogFile {
    private static final boolean LOGV = DebugUtils.isLoggable(DebugUtils.MusicTag.LOG_FILE);
    private File mLogDir;
    private String mLogFileName;
    private LogRecord mLogRecord = new LogRecord(Level.INFO, "");
    private Logger mLogger;

    public LogFile(String name, File dir, String fileName) {
        if (dir == null || !dir.exists() || fileName == null) {
            android.util.Log.w("LogFile", "Invalid configuration provided");
            throw new IllegalArgumentException();
        }
        this.mLogDir = dir;
        this.mLogFileName = fileName;
        File file = new File(this.mLogDir, this.mLogFileName);
        this.mLogger = Logger.getLogger(name);
        try {
            FileHandler fileHandler = new FileHandler(file.getAbsolutePath(), 1048576, 2, true);
            if (LOGV) {
                String valueOf = String.valueOf(file.getAbsolutePath());
                android.util.Log.d("LogFile", valueOf.length() != 0 ? "path=".concat(valueOf) : new String("path="));
            }
            fileHandler.setFormatter(new CustomFormatter());
            this.mLogger.setUseParentHandlers(false);
            this.mLogger.addHandler(fileHandler);
            this.mLogger.setLevel(Level.ALL);
        } catch (IOException e) {
            android.util.Log.e("LogFile", "Exception: ", e);
        }
    }

    public void d(String tag, String msg) {
        log(Level.FINE, tag, msg);
    }

    public void i(String tag, String msg) {
        log(Level.INFO, tag, msg);
    }

    public void w(String tag, String msg) {
        log(Level.WARNING, tag, msg);
    }

    public void e(String tag, String msg, Throwable t) {
        log(Level.SEVERE, tag, msg, t);
    }

    public synchronized void log(LogData logData) {
        if (this.mLogger == null) {
            android.util.Log.w("LogFile", "File logger not configured");
            return;
        }
        this.mLogRecord.setMillis(logData.timestamp().longValue());
        this.mLogRecord.setLevel(logData.level());
        this.mLogRecord.setMessage(logData.msg());
        this.mLogRecord.setThrown(logData.throwable());
        this.mLogger.log(this.mLogRecord);
    }

    private synchronized void log(Level level, String tag, String msg) {
        if (this.mLogger == null) {
            android.util.Log.w("LogFile", "File logger not configured");
            return;
        }
        this.mLogRecord.setMillis(System.currentTimeMillis());
        this.mLogRecord.setLevel(level);
        this.mLogRecord.setMessage(String.format("%s: %s", tag, msg));
        this.mLogRecord.setThrown(null);
        this.mLogger.log(this.mLogRecord);
    }

    private synchronized void log(Level level, String tag, String msg, Throwable t) {
        if (this.mLogger == null) {
            android.util.Log.w("LogFile", "File logger not configured");
            return;
        }
        this.mLogRecord.setMillis(System.currentTimeMillis());
        this.mLogRecord.setLevel(level);
        this.mLogRecord.setMessage(String.format("%s: %s", tag, msg));
        this.mLogRecord.setThrown(t);
        this.mLogger.log(this.mLogRecord);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public static abstract class LogData {
        /* JADX INFO: Access modifiers changed from: package-private */
        public abstract Level level();

        /* JADX INFO: Access modifiers changed from: package-private */
        public abstract String msg();

        /* JADX INFO: Access modifiers changed from: package-private */
        public abstract Throwable throwable();

        /* JADX INFO: Access modifiers changed from: package-private */
        public abstract Long timestamp();

        public static LogData create(Level level, String msg, long timestamp, Throwable throwable) {
            return new AutoValue_LogFile_LogData(level, msg, Long.valueOf(timestamp), throwable);
        }
    }
}
